# Changelog

All notable changes to TBMKit are documented here. Format loosely follows
[Keep a Changelog](https://keepachangelog.com/); this project doesn't have
a tagged release yet, so everything below is unreleased, in-progress work.

## [Unreleased] — Phase 5: Presentation ✅

### Added

- `tbmkit-presentation`: `TBMAlert`/`TBMActionSheet`/`TBMConfirmationDialog`
  (`Dialog`-based; Confirmation delegates to ActionSheet), `TBMSheet`/
  `TBMBottomSheet` (real drag-to-resize between detents via
  `Animatable<Float>` + `detectVerticalDragGestures`, snap-on-release,
  drag-past-smallest-detent dismiss, awaited enter/exit animation so
  dismissal animates out rather than vanishing), `TBMFullScreenCover`
  (animated slide+fade `Dialog`), `TBMPopover` (anchored `Popup`),
  `TBMContextMenu` (long-press-triggered, reuses `TBMDropdownSurface`),
  `TBMToastHostState`/`TBMToastHost` (serialized via `Mutex` so a second
  `show()` waits its turn), `TBMBanner`, `TBMPresentationDetent`
  (Medium/Large/Fraction), `TBMPresentationDragIndicator`.
- Made `TBMDropdownSurface` (`tbmkit-controls`) public so
  `TBMContextMenu` could reuse it instead of duplicating its layout.
- `Phase5ShowcaseScreen`, verified interactively on an emulator: triggered
  every alert/action-sheet/sheet/cover/popover/toast/context-menu/banner,
  confirmed each one's callback actually fires (not just that it opens),
  dragged the sheet between its Medium and Large detents and past its
  dismiss threshold, long-pressed the context menu at an arbitrary point
  and confirmed the dropdown anchors there, and watched the toast
  auto-dismiss on its own timer.

### Notes

- `TBMSheet`'s top corners use a local `RoundedCornerShape` constant
  rather than a shape token — no "uneven rounded rectangle" primitive
  exists yet (that's Phase 6's `TBMUnevenRoundedRectangle`). See
  docs/limitations.md.
- `TBMRefreshControl` and `TBMReorderableList` (Phase 3) remain the only
  deferred items from earlier phases.

## [Unreleased] — Phase 4: Navigation ✅

### Added

- `tbmkit-navigation`: `TBMNavigationStack` (real push/pop via
  `PredictiveBackHandler` — Android's actual predictive-back API — with a
  live slide+scale preview as the gesture progresses, `AnimatedContent`
  slide transitions direction-aware for push vs. pop, and per-route state
  preservation via `rememberSaveableStateHolder`), `TBMNavigationLink`,
  `TBMBackButton`, `TBMNavigationBar`, `TBMLargeTitleNavigationBar` (a
  real large-title-to-inline collapse driven by scroll offset, plus
  `rememberTBMLargeTitleCollapseFraction`), `TBMSearchNavigationBar`,
  `TBMToolbar`/`TBMToolbarItem`/`TBMToolbarItemGroup`, `TBMTabView`/
  `TBMTabBar`/`TBMTabItem`, `TBMFloatingTabBar`, `TBMBreadcrumb`,
  `TBMNavigationSplitView`/`TBMSidebar`.
- Two showcase screens (`Phase4ShowcaseScreen`, `Phase4bShowcaseScreen`)
  verified on an emulator: pushed and popped a real detail screen via
  `TBMNavigationLink`/`TBMBackButton`, popped via a genuine edge-swipe
  predictive-back gesture, watched the large title collapse on scroll,
  confirmed the toolbar/breadcrumb actions fire, switched `TBMTabView` and
  `TBMFloatingTabBar` tabs independently, typed into
  `TBMSearchNavigationBar`, and confirmed `TBMSidebar`'s selection drives
  `TBMNavigationSplitView`'s detail pane.
- `TBMNavigationStackStateTest` (push/pop/popToRoot/canGoBack/depth).

### Fixed

- A real crash, caught only by actually pushing a route on the emulator
  (not by compiling): `TBMNavigationStack` passed the route value itself
  as `SaveableStateProvider`'s key, which throws
  `IllegalArgumentException` for any key type `Bundle` can't store — which
  a route object generally isn't. Fixed by keying on `route.toString()`.
  A second issue, found by actually navigating back and forth rather than
  trusting the first fix: without wrapping each route in
  `SaveableStateProvider` at all, `AnimatedContent` disposes off-screen
  content, silently resetting a route's `rememberSaveable` state (scroll
  position, say) on every pop. Confirmed fixed by scrolling, pushing,
  popping, and watching the scroll position hold.

### Notes

- `TBMRefreshControl` and `TBMReorderableList` (Phase 3) remain the only
  deferred items from earlier phases; see their notes above.
- `TBMFloatingTabBar`'s translucency and `TBMNavigationStack`'s
  `toString()`-keyed saved state are documented trade-offs — see
  docs/limitations.md.

## [Unreleased] — Fix: `TBMButton`'s default shape looked "squared off"

### Fixed

- `TBMButtonShape.Automatic` resolved to a fixed-radius rounded rectangle
  (the `TBMShapes` corner tokens — 14dp/20dp/etc.), which looks visibly
  "squared off" next to a real iOS button at the same height, where
  bordered/tinted/prominent buttons default to a full capsule with ends
  rounded to exactly half the button's height. Caught by comparing against
  a real iOS app screenshot (a full-width "Review" CTA button). Fixed by
  having `Automatic` resolve to `shapes.capsule` instead; `RoundedRectangle`
  stays available as an explicit opt-in for the squarer look. Verified on
  an emulator — every default-shape button (Bordered, Tinted, Destructive,
  Glass, Glass Prominent) now renders as a true pill.

## [Unreleased] — Phase 3: Containers (mostly done)

### Added

- `tbmkit-containers`: `TBMVStack`/`TBMHStack`/`TBMZStack`, `TBMLazyVStack`/
  `TBMLazyHStack`, `TBMLazyVGrid`/`TBMLazyHGrid` (+ `TBMGridCells`),
  `TBMGrid`/`TBMGridRow` (a genuine two-pass custom `Layout` — real cells
  measured for their intrinsic size first, then column widths/row heights
  computed from that, not a `LazyVerticalGrid` with equal tracks),
  `TBMScrollView`, `TBMSpacer`, `TBMDivider`, `TBMGroup`, `TBMGroupBox`,
  `TBMCard`, `TBMSafeArea`, `TBMGeometryReader` (real
  `onGloballyPositioned` size), `TBMViewThatFits` (`SubcomposeLayout`),
  `TBMAdaptiveLayout`, `TBMContentUnavailableView`, `TBMListRow`,
  `TBMSection`, `TBMForm`, `TBMList` + `TBMListStyle`, `TBMForEach`,
  `TBMSettingsRow`/`TBMSettingsGroup`, `TBMDisclosureGroup`,
  `TBMExpandableRow`, `TBMOutlineGroup`, `TBMTable`/`TBMTableColumn`,
  `TBMSwipeActions` (real horizontal drag-to-reveal with
  snap-open/spring-closed).
- A Phase 3 showcase screen exercising every component above, verified on
  an emulator: the column-aligned `TBMGrid` lining up unequal cell widths
  correctly, `TBMSwipeActions`' drag reveal and delete action firing,
  `TBMOutlineGroup`'s expand/collapse, `TBMGeometryReader` reporting a
  real measured width, and `TBMSection`-inside-`TBMForm` rendering as one
  continuous grouped card.
- `TBMGridRowTest` (the row builder collects exactly the cells added).

### Notes

- `TBMRefreshControl` and `TBMReorderableList` are deferred — both need
  dedicated gesture-state work (a hand-built `NestedScrollConnection` for
  pull-to-refresh, long-press-then-drag for reordering) that's better
  verified on its own; see docs/limitations.md.
- `TBMList`'s per-style treatment and `TBMTable`'s equal-width columns are
  documented simplifications — see docs/limitations.md.

## [Unreleased] — Phase 2: Core controls ✅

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
  `TBMPasteButton` (real system clipboard read), `TBMEditButton`,
  `TBMMenu`/`TBMPullDownButton` (real `Popup`-based dropdowns sharing one
  `TBMDropdownSurface`), `TBMPopUpButton` (persists its selection),
  `TBMPicker` (compact/menu style, built on `TBMPopUpButton`),
  `TBMWheelPicker` (snapping `LazyColumn`, center-fade rows),
  `TBMDatePicker`/`TBMTimePicker`/`TBMDateTimePicker` (built on
  `TBMWheelPicker`, with real `java.time` day-of-month clamping),
  `TBMColorPicker` (preset grid + live RGB `TBMSlider`s in a popup).
- `tbmkit-inputs`: `TBMTextField` (`BasicTextField`-backed, clear button,
  icon slots), `TBMSecureField` (`PasswordVisualTransformation` + reveal
  toggle), `TBMLabeledContent`, `TBMTextEditor` (multiline), `TBMSearchBar`
  (capsule field + Cancel), `TBMNumberField` (real input filtering +
  range clamping), `TBMOTPField` (one real, visually-hidden
  `BasicTextField` driving segmented boxes — keyboard/paste/SMS-autofill
  all work), `TBMLinkText` (inline clickable spans via `onTextLayout`
  hit-testing, not the deprecated `ClickableText`).
- Two showcase screens (`Phase2ShowcaseScreen`, `Phase2bShowcaseScreen`,
  switched to via a `TBMSegmentedControl` at the top of the showcase app)
  exercising every Phase 2 component with live state, verified on an
  emulator in dark mode: button styles, toggle on/off, segmented
  selection, slider/range-slider drag, stepper clamping, text field
  focus/typing/clear, the real Android share sheet, menu/pop-up-button
  popups opening and reporting their selection, the wheel picker
  snapping on drag, the date/time pickers' three/two-wheel sync, the
  color picker's preset-tap and live RGB sliders, the OTP field's real
  keyboard-driven input, and the link text's tap-to-invoke hit-testing.
- Unit tests: `TBMButtonVisualsTest` (every style resolves to the right
  background/content colors), `TBMSliderSteppingTest` (the slider's
  fraction-to-value quantization math, extracted to a plain testable
  function, `tbmSliderFractionToValue`), `TBMTimePickerTest` (12-hour to
  24-hour conversion).

### Notes

- Icon-dependent interactions (the text field clear button, the secure
  field reveal toggle, the search bar magnifier, the pop-up button caret)
  use plain Unicode glyphs pending `TBMIcons` (Phase 6) — see
  docs/limitations.md.
- `TBMWheelPicker`'s external-sync behavior (how it reconciles a caller
  changing `selectedIndex` against an in-progress user drag) is a
  documented, deliberate trade-off — see docs/limitations.md.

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
