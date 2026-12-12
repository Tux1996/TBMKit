# Changelog

All notable changes to TBMKit are documented here. Format loosely follows
[Keep a Changelog](https://keepachangelog.com/); this project doesn't have
a tagged release yet, so everything below is unreleased, in-progress work.

## [Unreleased] — Phase 2: Core controls (in progress)

### Added

- Text primitives in `tbmkit-core` (`core.text`): `TBMText` (the
  `BasicText`-backed leaf view every other component now renders labels
  through), `TBMLabel` (icon + text), `TBMPlaceholder`, `TBMFormattedNumber`/
  `TBMFormattedDate` (locale-aware `NumberFormat`/`DateFormat`-backed).
  `LocalTBMContentColor`, TBMKit's own ambient content-color
  `CompositionLocal`, lets a container like `TBMButton` tell its content
  slot's `TBMText` what color to render in.
- `tbmkit-controls`: `TBMButton` (all 9 styles × 4 shapes × 5 sizes),
  `TBMIconButton`, `TBMLabelButton`, `TBMToggle` (real `UISwitch` metrics,
  spring-animated), `TBMSlider`/`TBMRangeSlider` (Canvas-drawn,
  tap-to-jump + drag-to-scrub, optional step quantization), `TBMStepper`,
  `TBMSegmentedControl` (generic, animated sliding indicator), `TBMLink`
  (real `ACTION_VIEW`), `TBMShareButton` (real `ACTION_SEND` chooser),
  `TBMPasteButton` (real system clipboard read), `TBMEditButton`.
- `tbmkit-inputs`: `TBMTextField` (`BasicTextField`-backed, clear button,
  icon slots), `TBMSecureField` (`PasswordVisualTransformation` + reveal
  toggle), `TBMLabeledContent`.
- A Phase 2 showcase screen (`Phase2ShowcaseScreen`, switched to via a
  `TBMSegmentedControl` at the top of the showcase app) exercising every
  component above with live state, verified on an emulator in both light
  and dark mode: button styles, toggle on/off, segmented selection,
  slider/range-slider drag, stepper clamping, text field focus/typing/
  clear, and the real Android share sheet.
- Unit tests: `TBMButtonVisualsTest` (every style resolves to the right
  background/content colors) and `TBMSliderSteppingTest` (the slider's
  fraction-to-value quantization math, extracted to a plain testable
  function, `tbmSliderFractionToValue`).

### Notes

- `TBMPicker`, `TBMWheelPicker`, `TBMDatePicker`/`TBMTimePicker`/
  `TBMDateTimePicker`, `TBMColorPicker`, `TBMMenu`, `TBMPullDownButton`,
  `TBMPopUpButton`, `TBMTextEditor`, `TBMSearchBar`, `TBMNumberField`,
  `TBMOTPField` and `TBMLinkText` are the remaining Phase 2 items —
  deferred to a follow-up session rather than shipped shallow; see
  TASKS.md.
- Icon-dependent interactions (the text field clear button, the secure
  field reveal toggle) use plain Unicode glyphs pending `TBMIcons`
  (Phase 6) — see docs/limitations.md.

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
