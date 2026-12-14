# TBMKit

**Apple-inspired design. Native Android performance.**

TBMKit is an Android UI component library, built by TechByMoe, that
recreates the appearance, animation and interaction of SwiftUI/iOS
components natively in Jetpack Compose — so an Android app can look and
feel like an iOS app while keeping full, unrestricted access to the
Android SDK.

It is a reusable library, not a themed sample app: every component is
built from Compose Foundation, Compose UI, Canvas and native Android
APIs, with **no Material Design dependency anywhere** (enforced by an
automated Gradle check — see [CLAUDE.md](CLAUDE.md)).

> **Status: Phase 6 of 8 (Graphics engine) mostly complete.** Phases 1
> (Foundation), 2 (Core controls), 4 (Navigation), 5 (Presentation) and 6
> (Graphics engine) are done; Phase 3 (Containers) is mostly done —
> pull-to-refresh and drag-to-reorder are its one open item. Phase 6
> shipped real backdrop-blur glass effects (built on Compose UI 1.7's
> `GraphicsLayer` capture, not a foreground-blur stand-in), shapes and
> gradients including a from-scratch mesh gradient, a real async image
> loader, shadow/glow/noise/vibrancy/reflection effects, a named
> animation/transition catalog plus matched-geometry transitions, a real
> haptics engine, 81 vector icons across all 16 required categories, and
> a full set of progress/gauge/badge/status indicators — all verified
> interactively on an emulator, including two real crashes (a native
> SIGSEGV and a missing-permission crash) found and fixed along the way.
> `TBMRefraction` and wiring Phase 4/5's older flat-tint glass
> approximations into Phase 6's real mechanism are open follow-ups. See
> [TASKS.md](TASKS.md) for the full, honest checklist and what's next.

## Why this exists

To let Android developers build apps with iOS's visual language and
interaction feel — spring animations, continuous corners, grouped
settings lists, frosted glass — without leaving Kotlin, Compose, or the
native Android platform.

## Requirements

- Android SDK 26+ (phones, tablets, foldables)
- JDK 17 to build
- Kotlin 2.1.21, Jetpack Compose 1.7.6, AGP 8.13.2 (see
  [CLAUDE.md](CLAUDE.md) for why these specific versions)

## Getting started

Not on Maven Central or GitHub Packages yet — only published locally so
far. Run `./gradlew publishToMavenLocal` from this repo, add `mavenLocal()`
to your own project's `dependencyResolutionManagement { repositories { } }`,
then depend on the pre-1.0 version actually published today:

```kotlin
dependencies {
    implementation("com.techbymoe:tbmkit:0.1.0-SNAPSHOT")
}
```

```kotlin
TBMTheme(
    appearance = TBMAppearance.System,
    designStyle = TBMDesignStyle.Classic,
    accentColor = TBMColor.SystemBlue,
) {
    // your screen
}
```

(`0.1.0-SNAPSHOT`, not the `1.0.0` the dependency coordinate format is
modeled on — that version is reserved for when Phase 8 is actually
finished. Verified end-to-end: a separate throwaway Android app with only
this dependency, resolved from `mavenLocal()`, compiled clean using
`TBMTheme`/`TBMButton`.)

## Building locally

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)   # AGP needs Gradle to run on JDK 17
./gradlew check            # lint + the Material-dependency guard + unit tests
./gradlew :app:assembleDebug
```

## Project layout

```
TBMKit/
├── app/                 Component showcase application
├── tbmkit/               Public library entry point (re-exports everything)
├── tbmkit-core/          Theme, colors, typography, spacing, shapes, modifiers, gestures, accessibility
├── tbmkit-controls/      Buttons, toggles, sliders, pickers… (Phase 2)
├── tbmkit-inputs/        Text fields, search, OTP… (Phase 2)
├── tbmkit-navigation/    Nav stack, tab bar, toolbar… (Phase 4)
├── tbmkit-containers/    Stacks, lists, forms, grids… (Phase 3)
├── tbmkit-presentation/  Alerts, sheets, popovers… (Phase 5)
├── tbmkit-indicators/    Progress, gauges, badges… (Phase 6)
├── tbmkit-graphics/      Shapes, gradients, canvas primitives (Phase 6)
├── tbmkit-effects/       Glass/blur/vibrancy effects (Phase 6)
├── tbmkit-animations/    The animation engine (Phase 6)
├── tbmkit-icons/         TBMIcons vector icon set (Phase 6)
├── tbmkit-testing/       Test utilities for consumers
└── docs/                 Design docs, limitations, migration guides
```

## Documentation

- **API docs**: `./gradlew :tbmkit:dokkaGenerate` builds a combined Dokka
  HTML site for every module's public API at
  `tbmkit/build/dokka-html/index.html` — open that file directly in a
  browser.
- [TASKS.md](TASKS.md) — the living component checklist and roadmap status
- [CLAUDE.md](CLAUDE.md) — permanent project rules for anyone (human or
  agent) working on this codebase
- [docs/limitations.md](docs/limitations.md) — known, deliberate platform
  differences from real iOS (fonts, corner geometry, color approximations)
- [docs/component-parity.md](docs/component-parity.md) — which components
  have actually been compared against a real iOS screenshot vs. built
  from HIG's documented numbers alone, and how to add more verifications
- [CHANGELOG.md](CHANGELOG.md)

## License

Apache License 2.0 — see [LICENSE](LICENSE). TBMKit bundles the Inter
typeface (SIL Open Font License 1.1); its license text ships at
`tbmkit-core/src/main/assets/licenses/inter_OFL.txt`.
