# Changelog

All notable changes to TBMKit are documented here. Format loosely follows
[Keep a Changelog](https://keepachangelog.com/); this project doesn't have
a tagged release yet, so everything below is unreleased, in-progress work.

## [Unreleased] — Phase 1: Foundation

### Added

- Multi-module Gradle project (Kotlin DSL): `app`, `tbmkit`,
  `tbmkit-core`, and one module per component family
  (`tbmkit-controls`, `-inputs`, `-navigation`, `-containers`,
  `-presentation`, `-indicators`, `-graphics`, `-effects`, `-animations`,
  `-icons`, `-testing`).
- `verifyNoMaterialDependency`: an automated Gradle task, run as part of
  `check` on every module, that fails the build if a Material Design 2 or
  3 dependency is resolved anywhere in the project.
- Theme system: `TBMTheme` composable + `TBMTheme` accessor object,
  `TBMAppearance` (System/Light/Dark), `TBMDesignStyle` (Classic/Glass).
- Color system: `TBMColor` (the full iOS-inspired semantic palette),
  `TBMColorScheme`, light/dark resolution via `TBMDynamicColor`.
- Typography: `TBMTypography` (all 11 HIG text styles), bundled Inter
  font (SIL OFL) as the default typeface, bold-text accessibility
  variant, monospaced-digits helper.
- Spacing scale: `TBMSpacing`.
- Shapes: `TBMContinuousRoundedCornerShape` (a superellipse-based
  approximation of iOS's continuous corner curve), `TBMCapsuleShape`,
  `TBMShapes` token set.
- Accessibility foundation: reduced-motion (backed by the real system
  animator-duration-scale setting), reduced-transparency and bold-text
  `CompositionLocal`s, `tbmMinimumTouchTarget`, `tbmSemantics`.
- Modifiers & gestures: `Modifier.thenIf`, `Modifier.tbmPressable` (the
  shared press-feedback modifier every future interactive control will
  build on), `rememberTBMPressed`.
- `TBMControlSize` (mini/small/regular/large/extraLarge).
- Showcase app (`:app`) with a Phase 1 proof-of-concept screen exercising
  the theme, colors, typography, spacing and the pressable shape.
- Unit tests for colors, typography, spacing, and a Robolectric test that
  exercises the shape's real `createOutline` path.

### Fixed

- `TBMContinuousRoundedCornerShape` produced an invisible (fully
  degenerate) outline for every corner: `cos(θ)` at `θ = π/2` rounds to a
  tiny *negative* `Float` due to precision loss, and raising a negative
  base to the shape's fractional exponent (`2/n`) evaluates to `NaN`,
  which Skia silently treats as an empty path. Caught by rendering the
  showcase app on an emulator (the build and lint were both clean) and
  fixed by clamping the `cos`/`sin` values to `[0, 1]` before the
  exponentiation. A regression test (`TBMContinuousRoundedCornerShapeTest`)
  now asserts the computed path bounds never contain `NaN`.
