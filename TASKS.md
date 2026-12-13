# TBMKit — task checklist

Status as of Phase 1. Check off items as they land; a checked item means
the component is functional, documented (KDoc + a usage example), and
covered by at least one test — not just that a file with that name exists.

## Phase 1 — Foundation ✅ (this session)

- [x] Multi-module Gradle project (Kotlin DSL), `com.techbymoe.tbmkit`
      namespace, version catalog (`gradle/libs.versions.toml`)
- [x] `verifyNoMaterialDependency` task wired into `check` for every module
- [x] Theme system (`TBMTheme`, `TBMAppearance`, `TBMDesignStyle`,
      `TBMTheme.colors`/`.typography`/`.spacing`/`.shapes` accessors)
- [x] Color system (`TBMColor` palette, `TBMColorScheme`, light/dark
      resolution, semantic fills/labels/separators)
- [x] Typography (`TBMTypography`, 11 HIG text styles, Inter font — see
      [docs/limitations.md](docs/limitations.md) on the SF Pro substitution,
      bold-text accessibility variant, monospaced digits)
- [x] Spacing scale (`TBMSpacing`)
- [x] Shapes: `TBMContinuousRoundedCornerShape` (superellipse corner
      approximation — see limitations doc), `TBMCapsuleShape`, `TBMShapes`
      token set
- [x] Accessibility foundation (`LocalTBMReducedMotion`,
      `LocalTBMReducedTransparency`, `LocalTBMBoldTextEnabled`,
      `tbmMinimumTouchTarget`, `tbmSemantics`)
- [x] Basic modifiers (`thenIf`, `Modifier.tbmPressable` shared press
      feedback) and gesture foundation (`rememberTBMPressed`)
- [x] `TBMControlSize` (mini/small/regular/large/extraLarge metrics)
- [x] Showcase app skeleton proving the above compiles and renders
      (`Phase1ShowcaseScreen`), in both light and dark mode, on an emulator
- [x] Unit tests for colors, typography, spacing, and the shape's real
      `createOutline` path (Robolectric) — the shape test is what would
      have caught the NaN bug found and fixed this phase

## Phase 2 — Core controls ✅

- [x] TBMText / TBMLabel / TBMPlaceholder / TBMFormattedText
      (`TBMFormattedNumber`/`TBMFormattedDate`) — landed in `tbmkit-core`
      (see "Architecture note" below), replacing `BasicText` in the
      Phase 2 showcase screen. `BasicText`-based.
- [x] TBMButton (Automatic/Plain/Borderless/Bordered/Bordered prominent/
      Tinted/Destructive/Glass/Glass prominent styles; capsule/rounded
      rectangle/circle/automatic shapes; mini–extraLarge sizes) — content-
      slot base plus a `text:` convenience overload, per the spec's own
      example
- [x] TBMIconButton (circular, content-description required — no default,
      so an icon-only button can't ship silently inaccessible)
- [x] TBMLabelButton (icon + text content)
- [x] TBMToggle (hand-drawn capsule track + circular thumb at real
      `UISwitch` metrics, spring-animated, "Reduce Motion" aware)
- [x] TBMSlider (Canvas-drawn track, tap-to-jump + drag-to-scrub, optional
      step quantization — stepping logic is a pure, unit-tested function)
- [x] TBMRangeSlider (two independent thumbs on one track)
- [x] TBMStepper (clamped −/+ control, optional leading label slot)
- [x] TBMSegmentedControl (generic over any equatable type, animated
      sliding selection indicator)
- [x] TBMPicker (compact/menu style, built on `TBMPopUpButton`)
- [x] TBMWheelPicker (snapping `LazyColumn`, center-fade rows, real
      `rememberSnapFlingBehavior` — not a recycled `NumberPicker` view)
- [x] TBMDatePicker (three synced `TBMWheelPicker`s — month/day/year —
      with real `java.time` day-of-month clamping across months/years)
- [x] TBMTimePicker (hour/minute, plus AM/PM unless `is24Hour`)
- [x] TBMDateTimePicker (composes the two above)
- [x] TBMColorPicker (preset grid + live RGB `TBMSlider`s in a popup)
- [x] TBMMenu (real `androidx.compose.ui.window.Popup`-based dropdown)
- [x] TBMPullDownButton (icon-trigger variant of the same dropdown)
- [x] TBMPopUpButton (persists the current selection in its own label)
- [x] TBMEditButton
- [x] TBMShareButton (launches the real `ACTION_SEND` chooser)
- [x] TBMPasteButton (reads the real system clipboard)
- [x] TBMLink (real `ACTION_VIEW` intent)
- [x] TBMTextField (`BasicTextField`-based, clear button, leading/trailing
      icon slots, real focus/keyboard handling)
- [x] TBMSecureField (`PasswordVisualTransformation`, reveal toggle)
- [x] TBMTextEditor (multiline `BasicTextField`)
- [x] TBMSearchBar (capsule field, clear button, optional Cancel)
- [x] TBMLabeledContent (in `tbmkit-inputs`)
- [x] TBMNumberField (real input filtering + range clamping, not just a
      numeric keyboard hint)
- [x] TBMOTPField (one real, visually-hidden `BasicTextField` driving
      segmented boxes — native keyboard/paste/SMS-autofill all work)
- [x] TBMLinkText (inline clickable spans via `onTextLayout` hit-testing,
      not the deprecated `ClickableText`)

**Architecture note:** `TBMText`/`TBMLabel`/`TBMPlaceholder`/
`TBMFormattedText` live in `tbmkit-core` (package `core.text`), not
`tbmkit-inputs`, even though section 5 of the spec groups them with text
input. Every button and form control needs a text renderer for its label,
and `tbmkit-controls` only depends on `tbmkit-core` (not `tbmkit-inputs`,
to avoid a cross-feature-module dependency) — so the primitive leaf `Text`
view, like SwiftUI's own, belongs at the root alongside typography/colors.
Also new in `tbmkit-core`: `LocalTBMContentColor`, an ambient
content-color `CompositionLocal` (TBMKit's own, not Material's) so a
container like `TBMButton` can tell the `TBMText` in its content slot what
color to render in.

Icon-dependent components (the text field clear button, the secure field
reveal toggle, the search bar's magnifier, the pop-up button's caret) use
plain Unicode glyphs as placeholders — there is no icon library yet
(`TBMIcons` is Phase 6). Swap these for real icons once that module
exists; see docs/limitations.md.

`TBMMenu`, `TBMPullDownButton`, `TBMPopUpButton` and `TBMColorPicker`'s
popup all build on `androidx.compose.ui.window.Popup` (pure Compose UI,
not a Material dropdown) through one shared internal row-list surface,
`TBMDropdownSurface`, so they look and behave identically. `TBMPicker`'s
compact style and `TBMDatePicker`/`TBMTimePicker` are built on
`TBMWheelPicker` and `TBMPopUpButton` rather than being separate
implementations — real composition, not three copies of similar code.

## Phase 3 — Containers (mostly done)

- [x] TBMVStack / TBMHStack / TBMZStack
- [x] TBMLazyVStack / TBMLazyHStack / TBMLazyVGrid / TBMLazyHGrid
- [x] TBMGrid / TBMGridRow (a genuine two-pass custom `Layout` — intrinsic
      cell sizes first, then shared column widths/row heights — not a
      `LazyVerticalGrid` with equal tracks)
- [x] TBMScrollView
- [x] TBMSpacer / TBMDivider / TBMGroup / TBMGroupBox
- [x] TBMGeometryReader (real `onGloballyPositioned` size, not just
      incoming constraints) / TBMViewThatFits (`SubcomposeLayout`,
      measures each candidate and places the first that fits) /
      TBMAdaptiveLayout (`BoxWithConstraints` breakpoint switch)
- [x] TBMCard
- [x] TBMSafeArea
- [x] TBMList / TBMListRow / TBMForm / TBMSection / TBMForEach
- [x] TBMOutlineGroup (recursive, independently-collapsible tree) /
      TBMDisclosureGroup
- [x] TBMTable / TBMTableColumn
- [x] TBMContentUnavailableView
- [x] TBMSettingsRow / TBMSettingsGroup
- [x] TBMSwipeActions (real horizontal drag reveal, snap-open/spring-closed)
- [ ] TBMRefreshControl / TBMReorderableList — deferred: both need careful
      `NestedScrollConnection`/drag-reorder gesture work that deserves its
      own dedicated verification pass rather than being rushed alongside
      everything else in this phase; see "Deferred" below.
- [x] TBMExpandableRow
- [x] List styles: automatic/plain/grouped/inset/inset grouped/sidebar
      (`TBMListStyle`, consumed by `TBMList`)

**Architecture note:** `TBMList`'s per-style treatment (background, row
corners/margins) is a simplified approximation — it does not merge every
row of one logical section into a single continuous rounded card the way
real iOS inset-grouped lists do; that full grouping behavior is what
`TBMSection` (inside a `TBMForm`) already provides, and is the one to
reach for when that look is what's wanted. `TBMTable` assumes equal-width
columns; reach for `TBMGrid` when columns need to size to their own
content instead.

## Phase 4 — Navigation ✅

- [x] TBMNavigationStack (real push/pop, `AnimatedContent` slide
      transitions, per-route state preservation via
      `rememberSaveableStateHolder`) / TBMNavigationLink / TBMNavigationBar
- [x] TBMNavigationSplitView (collapses to one pane below its breakpoint,
      matching real `NavigationSplitView` phone behavior) /
      TBMLargeTitleNavigationBar (real collapse driven by scroll offset)
- [x] TBMTabView / TBMTabBar / TBMTabItem
- [x] TBMToolbar / TBMToolbarItem / TBMToolbarItemGroup
- [x] TBMSidebar / TBMBackButton / TBMSearchNavigationBar
- [x] TBMFloatingTabBar / TBMBreadcrumb
- [x] Predictive back integration — `PredictiveBackHandler` (the real
      Android/Compose API for it, not a bare `BackHandler`), with a live
      slide+scale preview driven by the gesture's own progress stream

**Architecture note:** `tbmkit-navigation` depends on `tbmkit-containers`
(for `TBMListRow`/`TBMDivider` inside nav bars and links) and
`tbmkit-inputs` (for `TBMSearchBar` inside `TBMSearchNavigationBar`), the
same cross-feature-module pattern used elsewhere — both as
`implementation`, not `api`, so navigation doesn't leak their types
through its own public surface.

**A real bug caught by emulator interaction, not compiling:**
`TBMNavigationStack`'s first version crashed immediately
(`IllegalArgumentException: Type of the key Root is not supported`) the
moment a route was pushed, because `rememberSaveableStateHolder`'s
`SaveableStateProvider` requires a `Bundle`-storable key and a route value
(a `data object`/sealed interface instance) isn't one. Fixed by keying on
`route.toString()` instead. A second, quieter issue surfaced only by
actually navigating back and forth in the emulator: without that
`SaveableStateProvider` wrapper at all, `AnimatedContent` disposes
off-screen content, so a route's `rememberSaveable` state (scroll
position, for instance) silently reset on every pop — confirmed fixed by
scrolling the root screen, pushing a detail screen, popping back, and
watching the scroll position hold.

## Phase 5 — Presentation ✅

- [x] TBMAlert / TBMConfirmationDialog / TBMActionSheet (`Dialog`-based;
      `TBMConfirmationDialog` delegates straight to `TBMActionSheet` since
      the two have identical visual structure)
- [x] TBMSheet / TBMBottomSheet / TBMFullScreenCover / TBMPopover
- [x] TBMContextMenu / TBMToastHost / TBMBanner
- [x] TBMPresentationDetent (Medium / Large / Fraction) /
      TBMPresentationDragIndicator

**Architecture note:** `tbmkit-presentation` depends on `tbmkit-containers`
(for `TBMDivider`) and `tbmkit-controls` (for `TBMDropdownSurface`/
`TBMMenuItem`, reused by `TBMContextMenu`), both as `implementation`. This
required making `TBMDropdownSurface` (previously `internal`) public in
`tbmkit-controls`, documented in its KDoc as shared across modules.

**`TBMSheet` — the highest-risk component this phase**, built from scratch
with `Animatable<Float>` driving its height fraction, `BoxWithConstraints`
for real pixel dimensions, and `detectVerticalDragGestures` for the drag
handle: dragging resizes it live, releasing snaps to the nearest detent
(`spring`-animated), and dragging past the smallest detent triggers
dismiss. Entrance/exit are awaited (`animateTo` completes before the
`Dialog` is actually removed), so dismissal animates out instead of
vanishing. Verified interactively on-device: dragged from Medium up to
Large and watched it snap, then dragged past the bottom threshold and
watched it animate closed cleanly back to the underlying screen — not just
screenshotted at rest.

**Also verified interactively, not just visually:** the alert's and action
sheet's button callbacks actually fire (`Last action:` label updated on
tap); the full-screen cover's slide/fade entrance and its Dismiss button;
the popover's anchored position and tap-outside dismissal; the context
menu's long-press trigger positioning the dropdown at the touch point and
its Copy/Delete callbacks firing; the toast's entrance, auto-dismiss after
its duration, and that showing one correctly cancels/replaces the
`TBMSheet` interaction sequence around it; and the banner's dismiss button
actually removing it and collapsing the layout.

The `TBMSheet`'s top corners use a local `RoundedCornerShape(topStart=20.dp,
topEnd=20.dp)` constant rather than a theme token, since no "uneven rounded
rectangle" shape primitive exists yet — that's Phase 6's
`TBMUnevenRoundedRectangle`. Tracked in docs/limitations.md, not just a
code comment.

## Phase 6 — Graphics engine (not started)

- [ ] TBMImage / TBMAsyncImage / TBMSymbol
- [ ] TBMRectangle / TBMRoundedRectangle / TBMUnevenRoundedRectangle /
      TBMCircle / TBMEllipse / TBMCapsule / TBMPath / TBMCanvas
- [ ] TBMLinearGradient / TBMRadialGradient / TBMAngularGradient / TBMMeshGradient
- [ ] TBMGlassEffect / TBMGlassContainer / TBMGlassButton / TBMGlassCard /
      TBMGlassTabBar / TBMGlassToolbar
- [ ] TBMFrostedGlass / TBMBackdropBlur / TBMVibrancy / TBMReflection /
      TBMRefraction / TBMShadow / TBMGlow / TBMGradientBorder /
      TBMNoiseOverlay / TBMVisualEffect
- [ ] Material thickness levels (ultra thin → ultra thick)
- [ ] TBMAnimation engine (spring variants, easing, fade/scale/slide/move/
      blur/expand/collapse, matched-geometry-style transitions)
- [ ] TBMHaptics (selection/light/medium/heavy/soft/rigid/success/warning/error)
- [ ] TBMIcons (150+ icons, weights, outline/filled, multicolor)
- [ ] TBMProgressView / TBMLinearProgress / TBMCircularProgress / TBMSpinner
- [ ] TBMGauge / TBMCircularGauge / TBMLinearGauge
- [ ] TBMBadge / TBMPageIndicator / TBMActivityIndicator / TBMSkeleton /
      TBMStatusIndicator

## Phase 7 — Showcase (not started beyond Phase 1's proof-of-concept)

- [ ] Five tabs: Components / Layouts / Effects / Playground / Settings
- [ ] Per-component demo pages (preview, description, variants, light/dark,
      usage code, copy button, config controls, accessibility info)
- [ ] Full layout demo screens (Settings, Contacts, Notes, Photos, Music,
      Weather, File explorer, Login, Financial dashboard, Smart home)
- [ ] Effects tab, Playground tab (live config → generated Kotlin code)
- [ ] Settings tab (appearance, design style, accent, haptics, animation,
      reduced transparency, typography, version, docs, about)
- [ ] Real TechByMoe branding + app icon (Phase 1 ships a placeholder)

## Phase 8 — Quality assurance (ongoing, not a single pass)

- [ ] Visual reference comparison workflow + parity checklist per component
- [ ] Screenshot regression tests
- [ ] Full accessibility verification pass (TalkBack end-to-end, not just
      semantics present)
- [ ] Performance benchmarks (navigation, scrolling, animation, glass)
- [ ] Dokka API docs, publishing to local Maven / GitHub Packages, GitHub
      Actions CI

## Deferred / known trade-offs (tracked, not forgotten)

- **Dependency versions**: AGP 8.13.2 / Kotlin 2.1.21 / Compose 1.7.6 were
  chosen as a verified-compatible set; newer stable releases exist (AGP
  9.x, Kotlin 2.5.x, Compose 1.13.x per Android Lint). Upgrading is a
  deliberate task of its own — rebuild, re-run `check`, re-verify the
  showcase on an emulator — not a drive-by bump.
- **compileSdk/targetSdk 34**: SDK 35/36 platforms aren't installed in
  this environment yet; bump once available and re-verify.
- **Font**: Inter (OFL), not SF Pro — see docs/limitations.md.
- **Typography letter-spacing**: left at platform default; HIG's exact
  tracking values weren't hand-verified, so no number was guessed.
- **`TBMContinuousRoundedCornerShape`**: a superellipse approximation of
  iOS's `.continuous` corner curve, not a reverse-engineered copy of
  Apple's private Bézier construction — see docs/limitations.md.
- **Reduced transparency**: no Android system-wide signal exists;
  `TBMTheme`'s flag defaults to `false` until an app wires its own
  setting to it.
