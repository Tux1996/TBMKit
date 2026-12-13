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

> **Status: Phase 5 of 8 (Presentation) complete.** Phases 1 (Foundation),
> 2 (Core controls), 4 (Navigation) and 5 (Presentation) are done; Phase 3
> (Containers) is mostly done — pull-to-refresh and drag-to-reorder are
> its one open item, deferred for their own dedicated gesture-verification
> pass. Phase 5 shipped alerts, action sheets, a real drag-to-resize
> `TBMSheet` with detent snapping, a full-screen cover, a popover, a
> long-press context menu, a toast host and a banner — all built and
> verified interactively on an emulator (dragging the sheet between
> detents and past its dismiss threshold, long-pressing the context menu,
> watching the toast auto-dismiss). Glass effects, the animation/haptics
> engines and icons (Phase 6) haven't been built yet. See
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

## Getting started (once published)

```kotlin
dependencies {
    implementation("com.techbymoe:tbmkit:1.0.0")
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

Not published to Maven Central yet — local-build-and-depend-on-the-module
is the only path during Phase 1–7.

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

- [TASKS.md](TASKS.md) — the living component checklist and roadmap status
- [CLAUDE.md](CLAUDE.md) — permanent project rules for anyone (human or
  agent) working on this codebase
- [docs/limitations.md](docs/limitations.md) — known, deliberate platform
  differences from real iOS (fonts, corner geometry, color approximations)
- [CHANGELOG.md](CHANGELOG.md)

## License

Apache License 2.0 — see [LICENSE](LICENSE). TBMKit bundles the Inter
typeface (SIL Open Font License 1.1); its license text ships at
`tbmkit-core/src/main/assets/licenses/inter_OFL.txt`.
