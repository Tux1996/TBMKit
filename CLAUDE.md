# CLAUDE.md — permanent rules for working on TBMKit

TBMKit is TechByMoe's Android UI framework: it recreates the appearance,
animation and interaction of SwiftUI/iOS components natively in Jetpack
Compose, so Android apps can look and feel like iOS apps while keeping
full access to the Android SDK. Full spec: see the original project brief
kept in this session's history; the authoritative day-to-day checklist is
[TASKS.md](TASKS.md).

## Hard rules (never violate these)

1. **No Material dependency, anywhere, ever.** Not `com.google.android.material`,
   not `androidx.compose.material`, not `androidx.compose.material3`, not
   `MaterialTheme`, not Material icons. This is enforced by the
   `verifyNoMaterialDependency` Gradle task every module runs as part of
   `check` (see root `build.gradle.kts`) — if you add a dependency that
   fails it, fix the dependency, don't weaken the check.
2. **No Flutter, React Native, or WebView-based rendering.** Every
   component is Compose Foundation / Compose UI / Canvas / native Android
   SDK, full stop.
3. **Build components from scratch.** Don't reach for a rounded
   `Modifier.clip()` on a stock Android widget and call it done — redraw
   the thing (see `TBMContinuousRoundedCornerShape` for the standard this
   is held to).
4. **Every public component takes a `Modifier`** and exposes content slots
   where SwiftUI would. Prefer stateless, state-hoisted APIs; add a
   stateful convenience overload on top when it helps call sites.
5. **Components consume theme tokens, never literals.** No hardcoded
   `Color(...)`, raw `.sp`/`.dp` magic numbers for anything that already
   has a token (spacing, color, shape, typography), or inline animation
   specs that bypass `TBMTheme`'s `hapticsEnabled`/`animationsEnabled`/
   reduced-motion flags.
6. **No fake functionality.** Don't ship a component with a TODO body, a
   no-op callback, or a hardcoded return value standing in for real
   behavior. If a phase isn't implemented yet, the module simply has no
   source for it yet — see TASKS.md — rather than a stub pretending to be
   the real thing.
7. **Package namespace is `com.techbymoe.tbmkit`**, sub-packaged per
   module (e.g. `com.techbymoe.tbmkit.core.colors`). Every public
   component is prefixed `TBM`.

## Architecture

Multi-module Gradle project (Kotlin DSL), one Android library module per
`tbmkit-*` directory, aggregated by the public `:tbmkit` artifact; `:app`
is the Component Showcase. See [TASKS.md](TASKS.md) for what's
implemented in which module today.

- `tbmkit-core` — theme, colors, typography, spacing, shapes, modifiers,
  gestures, accessibility. Every other module depends on this one.
- `tbmkit-controls`, `-inputs`, `-navigation`, `-containers`,
  `-presentation`, `-indicators`, `-graphics`, `-effects`, `-animations`,
  `-icons` — one per component family from the spec's sections 4–19.
- `tbmkit-testing` — test utilities and fixtures other modules' tests (and
  consumer apps) can depend on.
- `tbmkit` — re-exports every feature module as `api`, so
  `implementation("com.techbymoe:tbmkit:1.0.0")` pulls in the whole
  library; feature modules also stay independently importable.

## Versions in use (and why)

AGP 8.13.2 / Kotlin 2.1.21 / Compose UI 1.7.6 / compileSdk & targetSdk 34 /
minSdk 26, all on JDK 17. These were chosen for a verified-working,
mutually compatible combination rather than the single newest version of
each — Android Lint flags newer releases of several of these (AGP 9.x,
Kotlin 2.5, Compose 1.13.x) as available. Bumping to them is worthwhile
future work, but is a deliberate, tested upgrade pass of its own — see
TASKS.md's "Deferred" section — not something to do incidentally while
building a component.

**Local build note:** the Gradle daemon must run on JDK 17 for AGP to
accept it (`export JAVA_HOME=$(/usr/libexec/java_home -v 17)` or point
directly at a JDK 17 install, e.g. Homebrew's `openjdk@17`, before
invoking `gradle`/`./gradlew` on this machine). This is a local toolchain
detail, not something to bake into `gradle.properties` — that file stays
portable across machines.

## Before you start a work session

1. Read [TASKS.md](TASKS.md) to see what phase is in progress and what's
   already done — don't re-derive it from the spec text.
2. `gradle check` must pass before you consider any phase's work finished:
   this runs Android Lint, the Material-dependency guard, and unit tests
   across every module.
3. For anything touching rendering (shapes, effects, animations,
   graphics), verify visually, not just "it compiles." A real bug in this
   codebase's first custom shape — a `NaN` from a float-precision edge
   case in `cos(π/2)` — compiled cleanly, passed no exception, and simply
   made the shape invisible. It was only caught by actually running the
   app on an emulator and looking at the screenshot. Compiling is not
   evidence of correctness for drawing code. Where practical, write a
   Robolectric test that exercises the real `createOutline`/draw path
   (see `TBMContinuousRoundedCornerShapeTest` as the template) so the
   next regression like this fails a unit test instead of needing an
   emulator to notice.

## After finishing a phase

1. Run `gradle check` (and `gradle :app:assembleDebug`) clean.
2. Update [TASKS.md](TASKS.md): check off what's done, note anything
   deferred and why.
3. Update [CHANGELOG.md](CHANGELOG.md).
4. Note any new platform limitation in [docs/limitations.md](docs/limitations.md)
   rather than leaving it only as a code comment.
5. Report what's left, same as this file's own "Deferred" pointers — don't
   silently drop scope from the original spec.
