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

## Phase 2 — Core controls (not started)

- [ ] TBMButton (Automatic/Plain/Borderless/Bordered/Bordered prominent/
      Tinted/Destructive/Glass/Glass prominent styles; capsule/rounded
      rectangle/circle/automatic shapes; mini–extraLarge sizes)
- [ ] TBMIconButton
- [ ] TBMLabelButton
- [ ] TBMToggle
- [ ] TBMSlider
- [ ] TBMRangeSlider
- [ ] TBMStepper
- [ ] TBMPicker
- [ ] TBMWheelPicker
- [ ] TBMSegmentedControl
- [ ] TBMDatePicker
- [ ] TBMTimePicker
- [ ] TBMDateTimePicker
- [ ] TBMColorPicker
- [ ] TBMMenu
- [ ] TBMPullDownButton
- [ ] TBMPopUpButton
- [ ] TBMEditButton
- [ ] TBMShareButton
- [ ] TBMPasteButton
- [ ] TBMLink
- [ ] TBMText / TBMLabel (replaces `BasicText` in the showcase app)
- [ ] TBMTextField
- [ ] TBMSecureField
- [ ] TBMTextEditor
- [ ] TBMSearchBar
- [ ] TBMLabeledContent
- [ ] TBMFormattedText
- [ ] TBMNumberField
- [ ] TBMOTPField
- [ ] TBMPlaceholder
- [ ] TBMLinkText

## Phase 3 — Containers (not started)

- [ ] TBMVStack / TBMHStack / TBMZStack
- [ ] TBMLazyVStack / TBMLazyHStack / TBMLazyVGrid / TBMLazyHGrid
- [ ] TBMGrid / TBMGridRow
- [ ] TBMScrollView
- [ ] TBMSpacer / TBMDivider / TBMGroup / TBMGroupBox
- [ ] TBMGeometryReader / TBMViewThatFits / TBMAdaptiveLayout
- [ ] TBMCard
- [ ] TBMSafeArea
- [ ] TBMList / TBMListRow / TBMForm / TBMSection / TBMForEach
- [ ] TBMOutlineGroup / TBMDisclosureGroup
- [ ] TBMTable / TBMTableColumn
- [ ] TBMContentUnavailableView
- [ ] TBMSettingsRow / TBMSettingsGroup
- [ ] TBMSwipeActions / TBMRefreshControl / TBMReorderableList / TBMExpandableRow
- [ ] List styles: automatic/plain/grouped/inset/inset grouped/sidebar

## Phase 4 — Navigation (not started)

- [ ] TBMNavigationStack / TBMNavigationLink / TBMNavigationBar
- [ ] TBMNavigationSplitView / TBMLargeTitleNavigationBar
- [ ] TBMTabView / TBMTabBar / TBMTabItem
- [ ] TBMToolbar / TBMToolbarItem / TBMToolbarItemGroup
- [ ] TBMSidebar / TBMBackButton / TBMSearchNavigationBar
- [ ] TBMFloatingTabBar / TBMBreadcrumb
- [ ] Predictive back integration

## Phase 5 — Presentation (not started)

- [ ] TBMAlert / TBMConfirmationDialog / TBMActionSheet
- [ ] TBMSheet / TBMBottomSheet / TBMFullScreenCover / TBMPopover
- [ ] TBMContextMenu / TBMToast / TBMBanner
- [ ] TBMPresentationDetents / TBMPresentationDragIndicator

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
