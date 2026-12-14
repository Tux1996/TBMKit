#!/usr/bin/env python3
"""Generates TBMKit's TBMSymbols icon catalog from a local checkout of
Tabler Icons' outline/filled SVG sources.

First, get a checkout of Tabler Icons itself (not vendored into this
repo — only the generated Kotlin output this script produces is):

    curl -sL https://codeload.github.com/tabler/tabler-icons/tar.gz/refs/heads/main \\
        -o /tmp/tabler-icons.tar.gz
    tar -xzf /tmp/tabler-icons.tar.gz -C /tmp
    # extracts to /tmp/tabler-icons-main

Then run this script against it and this repo's tbmkit-icons module:

    python3 tools/generate_tbmsymbols.py /tmp/tabler-icons-main tbmkit-icons

Reads <repo>/icons/outline/*.svg and <repo>/icons/filled/*.svg, and emits:
  <module>/src/main/kotlin/com/techbymoe/tbmkit/icons/symbols/generated/TBMSymbolsData<Category>.kt
    — one file per Tabler category, each holding that category's icons as
      `internal val` TBMVectorIcon constants plus an `internal val all: List<TBMVectorIcon>`.
  <module>/src/main/kotlin/com/techbymoe/tbmkit/icons/TBMSymbols.kt
    — the public facade: one `val <PascalName>: TBMVectorIcon` delegate per
      icon (so `TBMSymbols.Heart` works), plus `byName` for the
      `TBMIcon("heart.fill")` string-literal lookup form.

This performs no SVG-path reparsing of its own: each icon's `d` path data
is copied verbatim (multiple <path> elements joined with a space) into a
Kotlin string constant, parsed just once at first use by Compose's own
public `androidx.compose.ui.graphics.vector.PathParser` — this script's
job is extracting and organizing that data, not reimplementing an SVG
path grammar.

Re-run this whenever Tabler Icons publishes new icons; it always
regenerates the full `symbols/generated/` directory from scratch rather
than patching it, so there's never generated output drifting from a
newer or older version of Tabler's source.
"""
import glob
import os
import re
import sys


def sanitize_pascal(kebab_name: str) -> str:
    words = re.split(r"[-]", kebab_name)
    return "".join(w.capitalize() for w in words if w)


def sanitize_category(category: str) -> str:
    words = re.findall(r"[A-Za-z0-9]+", category)
    return "".join(w.capitalize() for w in words)


def kotlin_string_literal(value: str) -> str:
    escaped = value.replace("\\", "\\\\").replace("\"", "\\\"").replace("$", "\\$")
    return f"\"{escaped}\""


def extract_paths(svg_content: str) -> str:
    return " ".join(re.findall(r'd="([^"]*)"', svg_content))


def extract_category(svg_content: str) -> str:
    m = re.search(r"category:\s*(.+)", svg_content)
    return m.group(1).strip() if m else "Uncategorized"


def main() -> None:
    if len(sys.argv) != 3:
        print(__doc__)
        sys.exit(1)

    repo_root, module_root = sys.argv[1], sys.argv[2]
    outline_dir = os.path.join(repo_root, "icons", "outline")
    filled_dir = os.path.join(repo_root, "icons", "filled")

    filled_paths: dict[str, str] = {}
    for path in glob.glob(os.path.join(filled_dir, "*.svg")):
        name = os.path.basename(path)[:-4]
        filled_paths[name] = extract_paths(open(path, encoding="utf-8").read())

    # name -> (category, outline_d, filled_d_or_None)
    icons: dict[str, tuple[str, str, str | None]] = {}
    for path in sorted(glob.glob(os.path.join(outline_dir, "*.svg"))):
        name = os.path.basename(path)[:-4]
        content = open(path, encoding="utf-8").read()
        category = extract_category(content)
        outline_d = extract_paths(content)
        if not outline_d:
            continue
        icons[name] = (category, outline_d, filled_paths.get(name))

    by_category: dict[str, list[str]] = {}
    for name, (category, _, _) in icons.items():
        by_category.setdefault(category, []).append(name)

    generated_dir = os.path.join(
        module_root, "src", "main", "kotlin", "com", "techbymoe", "tbmkit", "icons", "symbols", "generated"
    )
    os.makedirs(generated_dir, exist_ok=True)
    for stale in glob.glob(os.path.join(generated_dir, "*.kt")):
        os.remove(stale)

    facade_entries: list[tuple[str, str, str]] = []  # (pascalName, categoryObject, memberName)
    category_object_names: list[str] = []

    for category in sorted(by_category.keys()):
        names = sorted(by_category[category])
        object_name = f"TBMSymbolsData{sanitize_category(category)}"
        category_object_names.append(object_name)

        seen_pascal: set[str] = set()
        lines = [
            "package com.techbymoe.tbmkit.icons.symbols.generated",
            "",
            "import com.techbymoe.tbmkit.icons.TBMVectorIcon",
            "",
            "// GENERATED FILE — do not edit by hand.",
            "// Produced by tools/generate_tbmsymbols.py from Tabler Icons",
            "// (https://github.com/tabler/tabler-icons), MIT License — see NOTICE.md.",
            f"// Category: {category} ({len(names)} icons)",
            "",
            f"internal object {object_name} {{",
        ]
        member_names: list[str] = []
        for name in names:
            _, outline_d, filled_d = icons[name]
            pascal = sanitize_pascal(name)
            # Zero collisions across the whole real Tabler set were confirmed
            # before writing this generator; this guard only protects
            # against a future Tabler release introducing one silently.
            unique_pascal = pascal
            suffix = 2
            while unique_pascal in seen_pascal:
                unique_pascal = f"{pascal}{suffix}"
                suffix += 1
            seen_pascal.add(unique_pascal)
            member_names.append(unique_pascal)

            filled_literal = kotlin_string_literal(filled_d) if filled_d else "null"
            lines.append(f"    val {unique_pascal} = TBMVectorIcon(")
            lines.append(f"        name = {kotlin_string_literal(name)},")
            lines.append(f"        outlinePathData = {kotlin_string_literal(outline_d)},")
            lines.append(f"        filledPathData = {filled_literal},")
            lines.append("    )")
            facade_entries.append((pascal, object_name, unique_pascal))

        lines.append("")
        lines.append("    internal val all: List<TBMVectorIcon> = listOf(")
        for member in member_names:
            lines.append(f"        {member},")
        lines.append("    )")
        lines.append("}")
        lines.append("")

        with open(os.path.join(generated_dir, f"{object_name}.kt"), "w", encoding="utf-8") as f:
            f.write("\n".join(lines))

    # Facade file. Guard against a (currently nonexistent, per generation-time
    # verification) PascalCase collision across different categories too.
    seen_facade: set[str] = set()
    facade_lines = [
        "package com.techbymoe.tbmkit.icons",
        "",
    ]
    for obj in category_object_names:
        facade_lines.append(f"import com.techbymoe.tbmkit.icons.symbols.generated.{obj}")
    facade_lines += [
        "",
        "/**",
        " * TBMKit's complete icon system, generated from Tabler Icons' real",
        " * vector path data (MIT licensed — see NOTICE.md), not a",
        " * hand-illustrated subset. `TBMSymbols.Heart` is a type-safe",
        " * reference; [TBMIcon] also accepts a SwiftUI-style string,",
        " * `TBMIcon(\"heart.fill\")`, resolved through [byName].",
        " *",
        " * GENERATED FILE — do not edit by hand. Produced by",
        " * tools/generate_tbmsymbols.py; the actual path data for every",
        " * icon below lives in `icons/symbols/generated/TBMSymbolsData*.kt`,",
        " * one file per Tabler category.",
        " */",
        "object TBMSymbols {",
    ]
    for pascal, obj, member in facade_entries:
        unique = pascal
        suffix = 2
        while unique in seen_facade:
            unique = f"{pascal}{suffix}"
            suffix += 1
        seen_facade.add(unique)
        facade_lines.append(f"    val {unique}: TBMVectorIcon get() = {obj}.{member}")

    facade_lines.append("")
    facade_lines.append("    /** Every symbol, keyed by its Tabler kebab-case name, for [TBMIcon]'s string-literal lookup form. */")
    facade_lines.append("    val byName: Map<String, TBMVectorIcon> by lazy {")
    sum_expr = " + ".join(f"{obj}.all" for obj in category_object_names)
    facade_lines.append(f"        ({sum_expr}).associateBy {{ it.name }}")
    facade_lines.append("    }")
    facade_lines.append("}")
    facade_lines.append("")

    facade_path = os.path.join(module_root, "src", "main", "kotlin", "com", "techbymoe", "tbmkit", "icons", "TBMSymbols.kt")
    with open(facade_path, "w", encoding="utf-8") as f:
        f.write("\n".join(facade_lines))

    total = len(icons)
    total_filled = sum(1 for _, (_, _, filled) in icons.items() if filled)
    print(f"Generated {total} icons across {len(by_category)} categories ({total_filled} with a filled variant).")
    print(f"Category data files: {generated_dir}")
    print(f"Facade: {facade_path}")


if __name__ == "__main__":
    main()
