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
- [x] TBMRefreshControl — SwiftUI's `.refreshable { await ... }`, built on
      a real `NestedScrollConnection` (no Material `PullToRefreshBox`).
      A genuine race surfaced only by testing the full gesture end-to-end
      on-device, not by compiling: the live-drag value was driven by a
      shared `Animatable`, updated via `scope.launch { snapTo(...) }`
      calls fired from `onPreScroll`/`onPostScroll` — plain (non-suspend)
      callbacks, so each scroll event queued its own uncoordinated
      coroutine. A fling can deliver several such events before
      `rememberUpdatedState`'s read of `isRefreshing` catches up to a
      change made moments earlier in `onPreFling`, so a stale queued
      `snapTo` could land after the retract-to-0 animation finished and
      silently undo it — the indicator stayed stuck mid-spin forever
      after a successful refresh. Confirmed with repeated screenshots
      (the spinner's position was frozen, not animating, yet never
      reached 0) before and after the fix. Fixed by removing the
      Animatable from the live-drag path entirely: a plain `pullDistance`
      state now drives the indicator directly (zero lag, no animation)
      while dragging, and the Animatable is reserved solely for the two
      moments nothing is actively being dragged — settling after
      release, and retracting once `isRefreshing` later turns false —
      removing the race rather than papering over its timing. Re-verified
      twice in a row afterward with the identical gesture; both runs
      incremented the refresh count and retracted cleanly.
- [x] TBMReorderableList — SwiftUI's `List.onMove`, built from scratch
      with its own drag state machine (no Material
      `ReorderableLazyColumn`); long-press-then-drag past a neighbor's
      midpoint swaps, `Modifier.animateItem()` handles the non-dragged
      rows' reflow animation for free. The swap math is pulled into a
      plain `TBMReorderableListState` class specifically so it's unit
      tested without a Compose rule (6 tests: single-row swaps in both
      directions, a multi-row swap in one fast drag, staying under the
      threshold, the first/last-row boundary, and `onDragEnd` clearing
      state) — the same "extract the pure function, test it directly"
      pattern as `TBMSlider`'s step-quantization test. Verified on an
      emulator with a real `adb shell input draganddrop` gesture (the
      only `adb input` primitive with an actual press-and-hold phase
      before moving, unlike `input swipe`'s immediate linear
      interpolation) — dragging "Alpha" down two rows landed it exactly
      between "Charlie" and "Delta" as shown in a cropped screenshot.
      Every row also exposes real "Move up"/"Move down" TalkBack custom
      actions from the start — a long-press-then-drag has no accessible
      equivalent, the same gap this library's own accessibility audit
      found in `TBMSwipeActions` — verified with a Robolectric semantics
      test, proved genuine the same way: temporarily removed the
      `customActions` modifier, watched the test fail with a real
      `AssertionError`, then restored it and confirmed the diff was
      clean before re-passing.
      **Known limitation, documented rather than silently assumed:** the
      swap threshold uses the dragged row's own measured height as the
      unit for every swap in that drag, so a list whose rows vary
      drastically in height (not just slightly, the way most real
      settings/list rows do) would see the swap point land a little off
      from where the dragged row visually overlaps its neighbor.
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

**Real bug caught by direct comparison to an actual iOS screenshot**
(not this project's own prior renders): `TBMSection`'s card was rendering
edge-to-edge, with no margin on either side, in every screen that used
it — `TBMList`'s own `Inset`/`InsetGrouped` styles already applied a
correct horizontal margin via their `LazyColumn`'s `contentPadding` (see
above), but `TBMSection` relied on whatever surrounding container it was
placed in to provide that margin, and nothing did. Fixed inside
`TBMSection` itself, not at each call site, so it's correct in `TBMForm`
and in the several showcase layout screens (Settings, Notes, Contacts,
...) that build their own `LazyColumn` of `TBMSection`s directly instead.

Separately, `TBMListRow`'s minimum height grew from 44dp (the bare HIG
touch-target minimum) to 52dp, matching how a real iOS Settings row with
its 29dp icon badge actually renders — `TBMSettingsRow` inherits this
for free, since it's built on `TBMListRow`.

The showcase app's own bottom navigation was switched from `TBMTabView`
(which hardcodes the docked-flush `TBMTabBar`) to `TBMFloatingTabBar`,
composed directly in its own inset bottom strip. Doing this surfaced a
real gap in `TBMFloatingTabBar` itself: it only rendered an icon, no
label, so switching to it would have silently dropped every tab's text —
fixed by adding icon+label rendering to the component, matching how real
iOS floating tab bars actually look, rather than leaving the showcase
with icon-only tabs to work around it.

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

## Phase 6 — Graphics engine ✅ (mostly complete)

- [x] TBMImage / TBMAsyncImage (real network loading via HttpURLConnection +
      coroutines, not a third-party dependency) / TBMSymbol
- [x] TBMRectangle / TBMRoundedRectangle / TBMUnevenRoundedRectangle /
      TBMCircle / TBMEllipse / TBMCapsule / TBMPath / TBMCanvas
- [x] TBMLinearGradient / TBMRadialGradient / TBMAngularGradient (custom
      `ShaderBrush`s resolving `TBMUnitPoint` fractions against real draw
      size) / TBMMeshGradient (bilinear-interpolated control-point grid,
      no Compose built-in for this)
- [x] TBMGlassEffect / TBMGlassContainer (real backdrop blur via Compose
      UI 1.7's `GraphicsLayer` capture — see Phase 6b's note below) /
      TBMGlassButton / TBMGlassCard / TBMGlassTabBar / TBMGlassToolbar
- [x] TBMFrostedGlass / TBMVibrancy (real `ColorMatrixColorFilter` +
      `saveLayer`) / TBMReflection (flipped `GraphicsLayer` + `BlendMode.DstIn`
      fade mask) / TBMShadow / TBMGlow (real `BlurMaskFilter`, API 1+) /
      TBMGradientBorder / TBMNoiseOverlay (procedural, tiled `BitmapShader`) /
      TBMVisualEffect
- [x] Material thickness levels (ultra thin → ultra thick) — `TBMMaterialThickness`
- [x] TBMAnimation engine (spring variants, easing curves, fade/scale/slide/
      move/expand-collapse transitions, `TBMBlurFade`, matched-geometry via
      Compose Animation's own experimental `SharedTransitionLayout`)
- [x] TBMHaptics (selection/light/medium/heavy/soft/rigid/success/warning/error
      via real `VibrationEffect` amplitude/duration control)
- [x] TBMIcons — **81 hand-drawn icons** across all 16 required categories,
      real vector geometry (lines/arcs/paths on `Canvas`, not bitmaps).
      Kept as-is alongside TBMSymbols below, not superseded by it.
- [x] **TBMSymbols — the complete Tabler Icons library, 5,579 icons across
      41 categories (1,373 with a distinct filled variant), MIT licensed
      (see [NOTICE.md](NOTICE.md)).** Real vector path data, not a
      bitmap/font asset and not a hand-illustrated subset: each icon's raw
      SVG `d` path data is baked into a generated Kotlin string constant,
      parsed exactly once at first use by Compose UI's own public
      `androidx.compose.ui.graphics.vector.PathParser` (confirmed via a
      disassembled `ui-graphics` jar before committing to this design —
      no reimplementation of the SVG path grammar was needed, including
      its elliptical-arc command, which Tabler's rounder shapes lean on
      heavily). `TBMVectorIcon` implements the existing `TBMIconDrawer`
      interface directly, so it's a drop-in anywhere `TBMIcon(icon = ...)`
      already works, with zero changes to that composable.
    - Type-safe (`TBMSymbols.Heart`) and SwiftUI-string
      (`TBMIcon("heart.fill")`) lookup both resolve to the same
      `TBMVectorIcon`, backed by a `byName` map.
    - `TBMIconWeight` expanded from 4 to SF Symbols' full 9 steps
      (UltraLight→Black) — the 4 original fractions are unchanged, so
      no existing hand-drawn icon's rendering shifted.
    - [tools/generate_tbmsymbols.py](tools/generate_tbmsymbols.py) is the
      requested "development-time generator for future Tabler updates":
      given a local Tabler Icons checkout, it regenerates
      `icons/symbols/generated/TBMSymbolsData*.kt` (one file per Tabler
      category) and the `TBMSymbols` facade from scratch every run, so
      generated output never drifts from whatever Tabler version it was
      last pointed at.
    - A searchable gallery (spec section 21's own ask) lives in the
      showcase app's Components tab — live search across all 5,579 names,
      a live size/weight/filled customization sheet, and a real
      clipboard-copy of the generated `TBMIcon(...)` call, confirmed via
      Android's own clipboard-preview popup, not just "the button exists."
    - **Honest verification scope:** the generator's correctness was
      proven on a hand-picked pilot batch first (simple lines, a
      multi-arc gear, multi-path icons, an outline/filled pair with
      different geometry) before running it on the real, full 6,952-file
      Tabler source — then spot-checked broadly on-device afterward
      (an alphabetically-first slice, a `search`-filtered brand logo, a
      settings screen using both TBMIcons and TBMSymbols side by side).
      That is not the same as having looked at all 5,579 generated icons
      individually; nothing here claims otherwise.
    - Compile time for the full generated catalog: 15s for
      `:tbmkit-icons:compileDebugKotlin` alone, measured directly rather
      than assumed, since a few thousand generated declarations was a
      real, open compile-time question before this was attempted.
    - TBMIcons (the original 81) was deliberately left as its own,
      separate catalog rather than merged into or replaced by TBMSymbols
      — both exist, and both work through the same `TBMIcon` composable.
- [x] TBMProgressView / TBMLinearProgress / TBMCircularProgress / TBMSpinner /
      TBMActivityIndicator (the classic twelve-tick UIKit spinner, visually
      distinct from TBMSpinner's modern thin-arc look)
- [x] TBMGauge / TBMCircularGauge / TBMLinearGauge
- [x] TBMBadge / TBMDotBadge / TBMPageIndicator / TBMSkeleton (real
      animated-gradient shimmer) / TBMStatusIndicator

**Architecture note (Phase 6b):** real backdrop blur needs an explicit
`TBMGlassContainer` ancestor, since Android has no automatic whole-window
backdrop capture the way SwiftUI's materials get for free. The container
records its backdrop once per frame into a single `GraphicsLayer`
(Compose UI 1.7's layer-capture API) and draws it plainly itself;
`TBMGlassEffect` elsewhere re-draws that same layer, translated to its own
position and clipped to its own shape, with a `BlurEffect` toggled on just
for that draw. Falls back to an opaque tint with no blur below API 31 or
under Reduce Transparency.

**Two real bugs caught by actually running this on an emulator, not by it
compiling:** (1) a native SIGSEGV the instant a glass surface rendered,
because glass surfaces living inside the captured backdrop content
re-entered their own ancestor layer's recording — fixed by making backdrop
and content strictly separate `TBMGlassContainer` slots; (2) a visible
full-screen content duplication from recording the same backdrop into two
separate `GraphicsLayer`s (one always blurred, one not) once each per
frame — fixed by using one shared layer whose `renderEffect` toggles
on/off around each individual draw call instead. Full account in the
Phase 6b/6c commit message.

**A missing-permission crash (Phase 6d):** `Vibrator.vibrate` throws
`SecurityException` without `android.permission.VIBRATE` — unlike iOS,
Android haptics need an explicit permission. Fixed at the library level:
`tbmkit-animations` now declares the permission in its own manifest
(merged automatically into any consuming app), and `TBMHaptics.perform`
also catches the exception defensively so a still-missing permission
degrades to "no haptics" rather than crashing the host app.

**A render-verify catch worth recording (Phase 6f):** the first
`CloudUpload`/`CloudDownload` icon drew its cloud shape as three
separately-stroked overlapping circles — compiled fine, but rendered as an
illegible tangle, since stroking overlapping circles leaves every internal
intersection line visible instead of a clean silhouette. Fixed by tracing
the cloud as one continuous outline path instead. Caught only by actually
rendering the icon grid, exactly the kind of bug CLAUDE.md's render-verify
rule exists for.

**A false alarm worth recording so it isn't repeated:** a long investigation
into an apparent "duplicate text" rendering bug during this phase's
verification (emulator reboots, composable bisection, blaming the bundled
Inter font) turned out to not exist in any actual screenshot file at all —
it was an artifact of the image-viewer tool showing something not present
in the PNG bytes, confirmed by cropping the raw file directly. No code or
font was at fault; nothing here needed fixing. See
`feedback_screenshot_verification` in project memory.

## Phase 7 — Showcase (done)

- [x] Five-tab shell: `TBMShowcaseApp` (`TBMTabView`, real `TBMIcons` per
      tab) replaces the per-phase dev harness as the default experience —
      the harness itself is kept, reachable from Settings → "Developer
      phase harness", not deleted
- [x] Settings tab — real, not mocked: appearance (System/Light/Dark),
      design style (Classic/Glass), a 7-color accent swatch picker,
      haptics/animations/reduced-transparency/bold-text toggles, and an
      About section, all wired straight into the live `TBMTheme(...)`
      wrapping the whole app via a hoisted `TBMShowcasePreferences` —
      verified on-device that toggling appearance or accent re-themes
      every screen (tab bar included) immediately, not just Settings
      itself
- [x] Components tab: a real browsable catalog (`TBMComponentsTabScreen`,
      `com.techbymoe.tbmkit.showcase.components` package), pushed/popped
      via a genuine `TBMNavigationStack` rather than a `when` switch — 37
      entries across all 9 catalog-eligible categories (Controls, Inputs,
      Containers, Navigation, Presentation, Indicators, Graphics, Effects,
      Animations; a representative, honestly-scoped slice of the library's
      150+ components, not an exhaustive one). Each demo page has: a live,
      genuinely interactive preview (not a static screenshot) wrapped in
      its own nested `TBMTheme` so a Light/Dark/System toggle re-themes
      only that card; a description; a real usage-code block in monospace
      with a working copy-to-clipboard button (`LocalClipboardManager`);
      and accessibility notes. Verified on-device: tapped a live
      `TBMButton` preview and watched its own state update, confirmed the
      nested preview theme toggle genuinely re-themes just that card while
      the rest of the screen stays dark, copied `TBMButton`'s usage code
      and saw Android's own system clipboard-preview popup confirm the
      write, popped back via the real nav stack, and opened `TBMGlassCard`
      specifically to confirm its preview (nested inside its own
      `TBMGlassContainer` + `TBMMeshGradient` backdrop) shows a genuinely
      blurred/tinted sample of the gradient behind it, not a flat overlay.
      **A real bug caught before it shipped:** the new screen's
      `TBMComponentsTabScreen()` lived in a `.components` sub-package,
      while an old placeholder of the identical name remained in the
      top-level `com.techbymoe.tbmkit.showcase` package; since
      `TBMShowcaseApp.kt` calls it unqualified from that same top-level
      package, Kotlin silently resolved to the *old* placeholder with no
      compile error — the app kept showing "Coming soon" after a clean
      build until this was caught by actually relaunching and looking,
      not by the build passing. Fixed by deleting the stale placeholder
      and importing the real one explicitly.
- [x] Layouts tab: real, browsable (`TBMLayoutsTabScreen`, pushed via a
      `TBMNavigationStack` like the Components tab). Two of the spec's ten
      layouts are built so far, both modeled directly on real iOS
      reference screenshots the user supplied (section 22's "allow
      developers to supply actual reference screenshots" in practice, not
      just in principle):
      - **Smart Home Dashboard** (`TBMSmartHomeLayoutScreen`): large title,
        a row of status chips (Lights/Speakers & TVs/Energy), and per-room
        accessory tiles (`AccessoryTile`) that tint themselves by on/off
        state and show a "No Response" tile in `systemOrange`, matching
        the reference's muted/warning look. Verified interactively: tapped
        the Back Door and Living Room lamp tiles and watched their active
        tint and subtitle genuinely toggle, confirmed by a direct PIL crop
        of the screenshot file, not just the Read tool's view.
      - **Notes** (`TBMNotesLayoutScreen`): large title "Folders", a
        dismissible notification card (bell icon, two-line message, a
        real "Go to Settings" `TBMButton`, dismiss ✕) built from
        `TBMCard`/`TBMIcon`/`TBMButton` rather than reused as-is from
        `TBMBanner`, since the reference's layout doesn't match that
        component's single-row shape; `TBMSection`/`TBMListRow` for
        Shared/iCloud with real counts and chevrons; tapping the Notes row
        opens a `TBMBottomSheet` recreating the real app's folder-menu
        sheet (titled "True Notes", matching the reference's own wording),
        with All Notes/Favorites/Pinned/Locked/Recently Deleted plus a
        Settings row. Verified interactively: opened the sheet, confirmed
        its drag indicator and background dim, and dismissed it by
        tapping a row.
      - Filling these two in surfaced three real gaps in `TBMIcons`' then-82-icon
        set — no bolt/energy, people/shared, or pin glyph existed — so
        `TBMIcons.SmartHome.Bolt`, `TBMIcons.Communication.People` and
        `TBMIcons.Productivity.Pin` were added (85 icons total now),
        rather than reaching for a stand-in shape mid-screen.
      - The other 8 layouts (Settings, Contacts, Photos, Music player,
        Weather dashboard, File explorer, Login screen, Financial
        dashboard) are listed in a disabled "Coming soon" section rather
        than silently absent — same honesty-about-coverage practice as
        `TBMIcons`' own count.
- [x] Effects tab: real (`TBMEffectsTabScreen`), a curated tour organized
      by the spec's own bullet list — glass effects, background blur,
      refraction (honestly noted as not yet implemented, not silently
      skipped), gradients (all 4 brushes side by side), shadows (shadow /
      gradient border / glow trio), transparency, spring animations &
      interactive transitions, haptic feedback. Content is adapted from
      the already-verified Phase 6 dev-harness screens, not rebuilt from
      scratch, now under a real large-title header and grouped by what
      each effect demonstrates.
      **A real accessibility bug found building this, not before:** the
      Transparency section's own live toggle (`LocalTBMReducedTransparency`)
      showed no visible difference when flipped on — direct PIL crops of
      the same region before/after were pixel-identical. Root cause:
      `Modifier.tbmGlassEffect`'s KDoc promised the Reduce-Transparency
      fallback degrades to an "opaque tint fill," but the code reused
      `thickness.tintAlpha` (as low as 0.15 for UltraThin, 0.45 for
      Regular) for that fallback too — the same low alpha meant to sit
      *on top of* a blur, not stand alone. Reduce Transparency exists so
      low-vision users get a solid, legible surface instead of a
      translucent one, so a 45%-opaque tint over a colorful backdrop
      defeated the feature's whole point. Fixed in
      `tbmkit-effects/.../glass/TBMGlassEffect.kt`: the no-blur fallback
      path (no container, below API 31, or Reduce Transparency) now uses
      a distinct near-opaque alpha (0.96) instead of reusing the
      blur-companion one. Re-verified on-device: the same crop comparison
      now shows a genuinely solid card. This affects every glass surface
      in the library, not just this demo.
- [x] Playground tab: real (`TBMPlaygroundTabScreen`), a live property
      panel over a genuine preview, generating real, copyable Kotlin code
      from the current configuration rather than a static sample. Covers
      every property the spec lists — width, height, corner radius,
      padding, font size, font weight, color, opacity, shadow, glass
      thickness, animation duration, spring stiffness, damping, component
      style (Card / Button / Glass Card) — with an "Animate" button that
      runs a real spring/tween animation using the current stiffness,
      damping and duration values, not just a static demo. Glass thickness
      is intentionally not exposed as a separate free-standing "blur
      radius" number, since the library ties blur radius to a thickness
      level (`TBMMaterialThickness`) — the panel says so honestly rather
      than faking an independent slider. Verified on-device: dragged the
      Width slider and watched the live preview widen in real time, and
      confirmed Copy Code genuinely writes the full generated snippet to
      the clipboard (Android's own clipboard-preview popup confirmed it).
      **A real, broadly-impactful bug found building this, not demoed
      away:** `TBMSlider` (and `TBMRangeSlider`) used a raw,
      direction-agnostic `detectDragGestures` for their thumb drag, which
      consumes *every* pointer gesture starting anywhere on the slider's
      full-width hit area — including a vertical scroll attempt from a
      parent list. Confirmed on-device: swiping vertically starting
      directly on a slider's track did nothing (the list didn't scroll,
      the slider's value didn't change either) before the fix, and
      correctly scrolled the list afterward with the slider's value
      genuinely unchanged. This broke scrolling on any screen that stacks
      several sliders in a scrollable column — exactly what this tab
      does, and what any consumer app's own settings/config screen
      reasonably might too. Fixed in both components by switching to
      Compose Foundation's own orientation-aware `Modifier.draggable(...,
      orientation = Orientation.Horizontal)`, which lets Compose's
      standard touch-slop arbitration decide whether a gesture is a
      horizontal drag (claimed by the slider) or a vertical scroll
      (passed to the ancestor scrollable) — the same mechanism a real
      Android or SwiftUI slider relies on. `TBMRangeSlider`'s
      closest-thumb-on-touch-down logic was preserved via `draggable`'s
      own `onDragStarted(startedPosition)` callback.
- [x] Layouts tab complete: the remaining 8 of the spec's ten layouts are
      now real (Settings, Contacts, Photos, Music Player, Weather
      Dashboard, File Explorer, Login Screen, Financial Dashboard) — the
      catalog from Phase 7c's two is now a flat "All layouts" list of all
      ten, each reached via the same `TBMNavigationStack` push. Built
      entirely from existing TBMKit components, no new ones needed except
      per-screen demo content:
      - **Settings**: `TBMSettingsRow`/`TBMSettingsGroup`, colored
        rounded-square icon badges matching real iOS, a profile row with
        a toggle and value rows.
      - **Contacts**: `TBMSearchBar` live-filtering an alphabetically
        `TBMSection`-grouped list with colored initials avatars.
      - **Photos**: `TBMLazyVGrid` grouped by date with a real multi-select
        mode (a "Select"/"Done" toggle, tap-to-select checkmarks, a live
        "N selected" count) — gradient tiles stand in for real photo
        content.
      - **Music Player**: a mesh-gradient "album art", a real scrub
        `TBMSlider` with live elapsed/remaining time text, working
        play/pause/skip transport controls, a volume slider.
      - **Weather Dashboard**: current conditions, an hourly `LazyRow`
        and a daily forecast list, with small local Canvas-drawn
        sun/cloud/rain glyphs rather than adding one-off icons to the
        shared `TBMIcons` library for a single demo screen.
      - **File Explorer**: a real `TBMBreadcrumb`-driven folder hierarchy
        (tapping a folder actually navigates deeper, tapping a breadcrumb
        segment jumps back) with `TBMSwipeActions` swipe-to-delete rows.
      - **Login Screen**: `TBMTextField`/`TBMSecureField`, a working
        "Sign In" that reports back the entered email, divider-separated
        social login buttons.
      - **Financial Dashboard**: a gradient balance card, a
        `TBMSegmentedControl` time-range picker, and a hand-drawn Canvas
        trend line — per the spec's own "use Canvas for accurate
        rendering" guidance for graphical indicators, not a charting
        library — plus a color-coded transaction list.
      Three real gaps in `TBMIcons` surfaced building these (no
      bolt/energy, people/shared, or pin glyph existed, found in Phase
      7c) are not repeated here — these 8 screens needed no further icon
      additions, reusing the existing 85-icon set.
      **A real design bug the user caught by eye, not me:** comparing the
      Settings screen against a real iOS screenshot, the per-row icon
      badges were already correct rounded squares, but the top profile
      row's avatar was still a plain circle (`CircleShape`) — real iOS
      renders that avatar as a rounded square too. Fixed by switching it
      to `TBMContinuousRoundedCornerShape(14.dp)`, matching the reference
      exactly.
- [ ] Real TechByMoe branding + app icon — Phase 1's placeholder launcher
      icon is unchanged; a real designed icon asset is outside what this
      session can produce (no image-generation tool), tracked honestly
      rather than left unmentioned

**A real typography bug the user caught by eye, not me:** `TBMLargeTitleNavigationBar`
rendered its expanded title at Regular weight (`TBMTheme.typography.largeTitle`
as-is) — technically matching HIG's own typography table, which documents
the *Large Title* Dynamic Type style as Regular for general body use, but
not matching what a real iOS navigation bar's large title actually looks
like: `UINavigationBar`'s `largeTitleTextAttributes` default to a **bold**
system font, a UIKit chrome default distinct from the Dynamic Type style
of the same name. Fixed by bolding the title specifically inside
`TBMLargeTitleNavigationBar` (`.copy(fontWeight = FontWeight.Bold)`), not
by changing the shared `largeTitle` token itself, since other call sites
using that token for general body content should stay HIG-Regular. The
inline/collapsed title (both in this component and in the plain
`TBMNavigationBar`) already used `headline` (Semibold), which was already
correct — only the expanded large title needed the change.

## Phase 8 — Quality assurance (ongoing, not a single pass; started 2026-12-13)

- [x] Visual reference comparison workflow + parity checklist — see
      [docs/component-parity.md](docs/component-parity.md). Kept
      deliberately honest rather than padded: an audit of this project's
      actual history found exactly one core component
      (`TBMLargeTitleNavigationBar`, the bold-title-weight fix) and two
      full layout compositions (Smart Home dashboard, Notes) that have
      ever been compared against a real iOS screenshot — everything else
      in the 85+ component library is "built to spec" (real HIG numbers,
      exercised on-device) but not independently checked against an
      actual reference photo, and the checklist says so plainly rather
      than implying broader coverage. Documents the repeatable workflow
      the three real comparisons actually followed, so expanding coverage
      doesn't depend on remembering how it was done ad hoc.
- [blocked] Screenshot regression tests — tried and reverted, not silently
      skipped. Attempted wiring Paparazzi (Cash App's JVM-only Android
      screenshot-testing library) into `tbmkit-controls` as a pilot:
      applied the plugin, wrote real `TBMButton` screenshot tests
      (styles/shapes/light/dark), and ran them. Both the latest stable
      release (1.3.5) and the newer alpha line aimed at modern tooling
      (2.0.0-alpha02) failed identically:
      `'boolean ...TestResultsProvider.hasOutput(long, ...$Destination)'`
      — a Gradle-internal test-reporting API that changed between major
      Gradle versions. This project's Gradle wrapper is 9.5.0; Paparazzi
      1.3.5 was built against the Gradle 8.x era, and neither it nor the
      2.0.0-alpha line (which needs Java 21 by alpha04+, incompatible
      with this project's JDK 17 pin) has a release that bridges both
      constraints as of this check. Confirmed by actually running both
      versions, not by reading changelogs alone. Fixing this properly
      means a deliberate Gradle-version bump — exactly the kind of
      toolchain change CLAUDE.md says to do as its own tested pass, not
      incidentally while building a feature — so the plugin, test file,
      and version-catalog entries were cleanly reverted (`git status`
      confirmed no leftover state) rather than left half-wired or merged
      with a broken `check`. Revisit once the project's own planned
      AGP/Kotlin/Gradle upgrade (see "Deferred" below) lands, or if a
      Paparazzi release explicitly adds Gradle 9.x support under JDK 17.
- [partial] Accessibility verification pass — started with a real,
      device-driven audit, not yet a full pass across all 85+ components.
      Method: `adb shell uiautomator dump` reads the same
      `AccessibilityNodeInfo` tree TalkBack itself consumes
      (`content-desc`, `checkable`/`checked`, touch-target `bounds`), so
      inspecting it is a genuine (if silent) accessibility check, not a
      visual-only one. Audited the Phase 7 showcase screens most likely
      to have icon-only controls (Music Player, Photos) plus the core
      `TBMIconButton`/`TBMIcon` components' own semantics design.
      **Two real bugs found and fixed:**
      1. `TBMMusicPlayerLayoutScreen`'s private `TransportButton` gave
         all three transport buttons (Previous/Play-Pause/Next) the
         identical hardcoded description `"Transport control"` — a
         TalkBack user would hear "Transport control, button" three
         times with no way to tell them apart, and the play/pause
         button's label never changed to reflect its own state. Fixed by
         requiring a distinct `contentDescription` per call site (no
         default, mirroring `TBMIconButton`'s own established pattern —
         see below) and making the play/pause one read "Play"/"Pause"
         dynamically. Verified via `uiautomator dump`: each button now
         reports its own distinct description, and the play/pause one's
         description flips after tapping it.
      2. `TBMPhotosLayoutScreen`'s grid tiles had no accessibility
         semantics at all in multi-select mode — a plain `clickable`
         with no `contentDescription` and no selected-state signal, so a
         TalkBack user couldn't tell one photo from another or know
         whether it was selected. Fixed with `Modifier.selectable` (sets
         real `checkable`/`checked` semantics, not just a label) plus a
         `contentDescription` identifying each tile ("Photo 3,
         Yesterday"). Verified via `uiautomator dump`:
         `checkable="true" checked="false"` before tapping,
         `checked="true"` after.
      **Not a library design flaw**: `TBMIconButton` (the general-purpose
      icon-only button every consumer app would reach for) already
      requires `contentDescription` with no default, specifically so a
      caller can't ship a silently inaccessible icon button — confirmed
      by reading its source. Both bugs were in ad hoc showcase-screen
      code that hand-rolled its own pressable instead of reusing that
      established, safer pattern; the fix brought the screen code up to
      the same discipline, not a library-level change.
      **Second pass, this time at the library level, not showcase
      screens**: swept every `.kt` file in `tbmkit-controls`, `-inputs`,
      `-indicators`, `-containers`, `-navigation`, `-presentation` for a
      raw gesture detector (`pointerInput`, `detectDragGestures`,
      `detectTapGestures`, `draggable`, `detectHorizontalDragGestures`)
      with zero `tbmSemantics`/`.semantics{}`/`tbmPressable` anywhere in
      the file — a real Canvas-drawn interactive control gets *no*
      accessibility exposure unless something explicitly adds it, unlike
      a stock widget that gets it for free. **Four more real, library-level
      bugs found and fixed** (these affect every consumer, not one
      showcase screen):
      1. `TBMPageIndicator`'s dots had a bare `clickable(role = Button)`
         with no `contentDescription` and no selected-state — fixed with
         `contentDescription = "Page N of M"` plus `Modifier.selectable`
         for real `checked` semantics. Verified via `uiautomator dump`:
         each dot reports its own "Page N of M" label, `checked` moves to
         whichever page is tapped.
      2. `TBMLinkText` — by far the most serious of the four — had *zero*
         semantics exposing its links at all. Its hit-testing is a raw
         tap-position lookup (`getOffsetForPosition`), which has no
         accessible equivalent: TalkBack activates a focused node at its
         own synthetic point, not wherever a sighted user last touched, so
         a screen-reader user would have heard the whole paragraph as
         plain text with no way to discover or reach "Terms" or "Privacy
         Policy" at all. Fixed with `customActions` semantics exposing
         each link as a named, directly-activatable TalkBack action.
      3. `TBMSwipeActions` — the revealed action buttons themselves were
         already properly labeled (`tbmPressable`), but nothing made them
         *reachable*: TalkBack intercepts horizontal swipes for its own
         navigation, so a screen-reader user can never perform the reveal
         gesture in the first place. Fixed the same way as real swipe-to-
         reveal patterns elsewhere (e.g. Gmail's archive/delete): added
         `customActions` on the row's content so each action is reachable
         without the swipe.
      4. `TBMContextMenu`'s only trigger was a raw
         `detectTapGestures(onLongPress = ...)`, which TalkBack's
         explore-by-touch model doesn't pass through as a real long-press
         — so the context menu had no discoverable, triggerable path for
         a screen-reader user at all. Fixed with a real `onLongClick`
         semantics action, which TalkBack surfaces as an explicit,
         announced action distinct from the raw gesture.
      All four verified not to regress the original sighted/touch
      interaction (tapped a page dot, performed the real swipe and tapped
      the real revealed "Delete" button, performed the real long-press —
      all still worked exactly as before).
      **The `uiautomator`-gap closed with real, permanent tests, not left
      as "trust the API usage":** `adb shell uiautomator dump` can't see a
      node's `customActions`/`onLongClick` the way it sees `content-desc`,
      so these four fixes got genuine automated regression tests instead —
      `TBMPageIndicatorTest`, `TBMLinkTextTest`, `TBMSwipeActionsTest`,
      `TBMContextMenuTest`, one per affected module, using Compose's own
      semantics testing API (`createComposeRule()` + walking the real
      `SemanticsNode` tree for `SemanticsActions.CustomActions`/
      `OnLongClick`) under Robolectric — already proven to work in this
      project, unlike Paparazzi. Each test doesn't just check the action
      exists; it *invokes* it and asserts the real callback fires, so a
      future regression that silently drops the semantics (not just one
      that changes a label) would be caught too.
      **Proved the tests actually catch what they claim to, not just that
      they pass against the current code**: temporarily reverted
      `TBMLinkText.kt` to its pre-fix version and re-ran
      `TBMLinkTextTest` — it failed with a real `AssertionError`, not a
      false positive — then restored the fix and confirmed it passed
      again, both via `git diff` showing zero drift from the committed
      version.
      **A real, if minor, test-infrastructure bug surfaced building
      these, fixed in the same pass**: `createComposeRule()` needs a real
      hosted `Activity`, and Robolectric fails to resolve one specifically
      under the `release` unit-test variant (a known Robolectric/AGP
      manifest-merge quirk, not a flaw in the test or the fix) — so these
      four tests live in `src/testDebug/...`, debug-only, the standard way
      to scope a test to one build type. That in turn left 3 modules'
      `src/test` genuinely empty for the release variant, which Gradle's
      `failOnNoDiscoveredTests` default treats as a hard failure rather
      than the legitimate "nothing to test here" state it actually is —
      fixed by disabling that check specifically for `testReleaseUnitTest`
      across the project, in the root `build.gradle.kts`'s existing
      `subprojects` pattern, rather than four separate special cases.
      Full TalkBack verification across every remaining component is
      still open — this is real progress, not the whole pass.
- [blocked] Performance benchmarks (navigation, scrolling, animation,
      glass) — researched before writing any code, not attempted blind
      after the Paparazzi lesson. Jetpack Macrobenchmark
      (`androidx.benchmark.macro`) is the real tool for exactly this —
      frame timing for navigation transitions, scroll jank, glass blur
      cost — and its Kotlin/AGP version floors (KGP 2.0+, which 2.1.21
      satisfies) aren't the blocker here. **The blocker is this session's
      environment, not a toolchain incompatibility**: Google's own
      Macrobenchmark documentation states plainly that it "discourage[s]
      running the benchmarks on an emulator, as they don't produce
      performance numbers representative of the end-user experience," and
      that it "returns errors when attempting to measure an emulator"
      outright unless that check is explicitly suppressed. This
      environment has only an Android emulator, no physical device — so
      setting up Macrobenchmark here would either produce numbers Google
      itself says not to trust, or fail by design. Deferred until a
      physical device is available to run it on, rather than wiring it up
      for emulator-only numbers and presenting them as real performance
      data.
      Not substituted with a same-session workaround: a JVM/emulator-safe
      *micro*benchmark (`androidx.benchmark:benchmark-junit4`, measuring
      isolated function cost rather than real frame timing) could
      validate hot-path Kotlin code like the shape geometry math, but it
      wouldn't actually answer this item's own question — navigation/
      scroll/animation/glass performance is a rendering-pipeline question,
      not a pure-function one — so it isn't claimed as a partial
      substitute here.
- [x] Dokka API docs — real, generated, verified, not just wired up and
      left untested. Applied the Dokka 2.x Gradle plugin
      (`org.jetbrains.dokka`, 2.3.1 — Dokka's new "DGP v2" declarative
      model, a real rewrite from the 1.x `dokkaHtmlMultiModule` approach)
      to all 12 feature modules plus the `:tbmkit` aggregator, which
      collects every module's public API into one combined HTML site via
      `dependencies { dokka(project(":tbmkit-core")) ... }` entries (one
      per module, `tbmkit-testing` included even though it isn't
      re-exported by the main artifact, since its API is still
      public-facing) and `./gradlew :tbmkit:dokkaGenerate`. Verified by
      actually opening the generated site in a browser, not just trusting
      a successful build: the root page lists all 12 modules, and a
      `TBMButton` page shows its real signature with every parameter
      cross-linked to its own type (`TBMButtonStyle`, `TBMButtonShape`,
      `TBMControlSize`) plus the full KDoc prose, exactly as a real
      consumer would need to browse the library.
      **Six broken KDoc cross-references found and fixed** (all
      `[Name]`-style doc links Dokka reported as unresolvable, confirmed
      clean by regenerating after the fix — zero warnings): a capitalized
      `[Glass]` that needed to be `[TBMButtonStyle.Glass]`; two
      lambda/function-parameter names (`[size]`, `[filled]`) that can't
      be link targets at all, converted to plain prose; a case-mismatched
      `[TBMGlassEffect]` where the real declaration is the lowercase
      extension function `tbmGlassEffect`, converted to backtick code;
      `[com.techbymoe.tbmkit.icons]`, a package reference (Dokka's `[]`
      syntax only resolves declarations, not packages); and a genuinely
      unresolvable cross-module reference from `tbmkit-core` to
      `tbmkit-controls.TBMButton` — `tbmkit-controls` *depends on*
      `tbmkit-core`, never the reverse, so no amount of link-syntax
      fixing could make that resolve; rewritten as plain prose explaining
      exactly why, rather than leaving a silently broken link or deleting
      the cross-reference's useful context.
- [x] Local Maven publishing — real, verified end-to-end, not just a
      green `publishToMavenLocal`. Used AGP's own declarative
      `android { publishing { singleVariant("release") } }` API (not the
      older, more fragile manual `components["release"]` + nested
      `afterEvaluate` hookup — caught and fixed that mistake in my own
      first draft of the root `build.gradle.kts` wiring before it shipped)
      in all 13 publishable modules, plus a `subprojects` block (same
      pattern as the existing `verifyNoMaterialDependency` check) that
      applies `maven-publish` and registers a `release` publication with
      `groupId = "com.techbymoe"`, `artifactId = <module name>`, and
      `version = "0.1.0-SNAPSHOT"` — not `1.0.0`, the spec's own example
      version, because that number should mean the library is actually
      done, and Phase 8 isn't finished yet.
      `./gradlew publishToMavenLocal` produces real `.aar`/`.pom`/
      `.module` files under `~/.m2/repository/com/techbymoe/` for all 13
      modules. Verified beyond that with a genuine end-to-end smoke test:
      built a completely separate, throwaway Android app project (outside
      this repo) whose only TBMKit dependency is
      `implementation("com.techbymoe:tbmkit:0.1.0-SNAPSHOT")` — the exact
      line the README's own usage example gives, resolved only against
      `mavenLocal()` — with real Kotlin code calling `TBMTheme`/
      `TBMButton`/`TBMButtonStyle` with no direct dependency on any
      sub-module. It compiled clean, confirming the `:tbmkit` aggregator's
      `api` re-exports genuinely work for an outside consumer, not just
      within this multi-module build where everything is already on the
      same classpath.
      GitHub Packages/Maven Central publishing isn't configured — there's
      no real repository or credentials to publish to yet; the spec's own
      format is honored today via `mavenLocal()`, and adding a remote
      `repositories { maven { ... } }` target is the only change needed
      once a real destination exists.
- [x] GitHub Actions CI — a real workflow file
      (`.github/workflows/ci.yml`) that runs `./gradlew check` (Android
      Lint, the Material-dependency guard, every module's unit tests) on
      every push to `main` and every pull request, with JDK 17 (matching
      this project's pin) and a lint/test-report upload on failure.
      **Honest limitation**: this repo has no GitHub remote yet (`git
      remote -v` is empty), so the workflow has never actually run on
      GitHub's own runners — only the underlying `./gradlew check`
      command it invokes has been verified, repeatedly, on this machine.
      The workflow is dormant groundwork, not a verified-green CI run,
      until this project is pushed to a real GitHub repository.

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
- **TBMIcons (the hand-drawn set) is at 81 icons, not the spec's 150+
  target** — though the spec's own 150+ target is now covered many times
  over by TBMSymbols' 5,579 real Tabler icons, added after this note was
  first written. Extending TBMIcons itself is still additive and
  low-risk whenever a hand-drawn glyph specifically is wanted (it doesn't
  touch `TBMIcon`'s rendering pipeline or the `TBMIcons` object's shape,
  just adds another `TBMIconDrawer` val and a line in `TBMIcons`), but
  isn't the icon-coverage gap it once was.
- **TBMRefraction** (section 12's optical light-bending effect) wasn't
  built this phase — a convincing from-scratch refraction effect (lensing/
  displacement of what's behind a surface) is substantially harder than
  the other visual effects and didn't fit this pass; `TBMGlow`/
  `TBMGradientBorder` cover the simpler "frosted edge highlight" look in
  the meantime.
- [x] **`TBMFloatingTabBar` wired to the real Phase 6 glass engine**
      (2026-12-14) — it now draws via `Modifier.tbmGlassEffect`, a real
      backdrop-blur sample of whatever is behind it, not the flat-tint
      approximation it shipped with. This needed more than swapping one
      modifier: `tbmGlassEffect` only does anything inside a
      `TBMGlassContainer` whose `backdrop` slot is the content actually
      worth blurring, which meant restructuring the showcase app's own
      shell (`TBMShowcaseApp.kt`) so the floating bar is a `content`-slot
      overlay sitting *over* each tab's screen (the `backdrop`), instead
      of docked in its own opaque strip beneath it — a flat-colored strip
      has nothing behind it worth blurring, so wiring the modifier alone
      without this restructuring would have changed nothing visible.
      `tbmkit-navigation` gained a new `implementation(tbmkit-effects)`
      dependency for this (checked first for a cycle: `tbmkit-effects`
      only depends on `tbmkit-core`, so none existed).
      **Verified for real, not just compiled**, since this project's own
      glass container has crashed from a wrong wiring before (see Phase
      6's own TASKS.md entry on `TBMGlassContainer`): scrolled a long
      list until real screen text passed underneath the pill and visibly
      softened compared to the crisp text above it (cropped screenshot
      confirms this, not assumed), then toggled the showcase's own
      "Reduce Transparency" setting and confirmed the pill correctly
      fell back to a solid, legible fill with crisp text behind it —
      exercising both the real-blur path and its accessibility fallback,
      not just one of them. No crash in `adb logcat` across all five
      tabs. `TBMFloatingTabBar`'s own content now genuinely floats over
      scrollable content rather than content stopping short of it, which
      is also what makes the blur have anything to show in the first
      place — an intentional trade-off, not an oversight: a list's very
      last row can end up transiently under the bar at full scroll,
      mitigated by the bar's own translucency, the same trade-off real
      iOS apps accept for this exact pattern.
- [x] **`TBMToolbar` wired to the real Phase 6 glass engine** (2026-12-14)
      — same mechanism and same restructuring as `TBMFloatingTabBar`
      above: `TBMToolbar` itself now draws via `Modifier.tbmGlassEffect`
      (flat `RectangleShape`, not the tab bar's capsule, since a bottom
      toolbar is flush with the screen edges), and the showcase's Phase 4
      demo screen (`Phase4ShowcaseScreen.kt`) was restructured so the
      toolbar floats as a `TBMGlassContainer` `content`-slot overlay over
      its scrollable body (the `backdrop`), instead of docking in its own
      opaque strip below it. **Verified the same two-state way as the tab
      bar**: scrolled filler rows until they passed under the toolbar and
      were visibly dimmed/softened compared to the crisp rows above it
      (confirmed via a cropped screenshot, not assumed), then toggled
      "Reduce Transparency" and confirmed the toolbar fell back to a
      fully solid fill that completely hid the row behind it (vs. merely
      dimmed before) — exercising both the real-blur path and its
      accessibility fallback. No crash in `adb logcat`.
- **`TBMPopover`/`TBMContextMenu` (Phase 5) remain on an opaque
  background — not a "not yet wired" gap, an architectural one.** Both
  render inside `androidx.compose.ui.window.Popup`, a separate Android
  window; `TBMGlassContainer`'s same-composition `GraphicsLayer.record()`
  capture has no way to reach across that window boundary to sample what
  a popover's own window is floating over. Giving these real blur would
  need a different mechanism entirely (e.g. a window-level `RenderEffect`
  on the host window, or a `PixelCopy` snapshot) — not simply applying
  `Modifier.tbmGlassEffect` the way the tab bar and toolbar were. Real
  follow-up work, not forgotten (see docs/limitations.md).
- **A real `TBMGlassContainer` bug surfaced using TBMKit from an actual
  consumer app (2026-12-14), not from this project's own showcase.**
  Wiring a separate Android app's `TBMFloatingTabBar` to real glass the
  same way worked above produced a reproducible ghost duplicate of the
  tab bar's own icons/labels when the container wrapped that app's
  Material3 `Scaffold` + Navigation-Compose `NavHost`. Isolated with a
  controlled on/off comparison (removing `TBMGlassContainer`, keeping
  everything else identical, made the ghost disappear) and confirmed via
  `uiautomator dump` that it's a draw-layer artifact, not a duplicate
  composable. Not yet root-caused or fixed — see docs/limitations.md's
  Phase 6 section for the full account and the leading theory
  (`Scaffold`'s `SubcomposeLayout` possibly running its content block an
  extra time that `GraphicsLayer.record()` catches). The consumer app
  shipped without real glass on its tab bar as a result (a plain
  translucent tint instead) rather than forcing a broken render; this is
  real follow-up work for TBMKit itself, not forgotten.
- **A Material-free reproduction attempt (2026-12-14) did not reproduce
  the bug above, and the near-miss it produced is its own documented
  lesson.** Since TBMKit's own showcase can't depend on Material3 at all
  (this project's own hard rule), the bug's exact trigger — a Material3
  `Scaffold` + Navigation-Compose `NavHost` — can't be built here
  directly; the attempt instead tried the theory in isolation with a
  plain `SubcomposeLayout`-based two-pass layout (measure a "chrome" slot
  first, then size a "body" slot to the remainder, the same shape
  `Scaffold` uses internally) as a `TBMGlassContainer` backdrop, with
  both a `LazyColumn` and a plain scrolling `Column` tried in the body.
  Screenshots of both looked like they showed the exact ghost — faint
  duplicate row text offset from the real rows — closely resembling the
  original report. **Re-checked by cropping and zooming the actual PNG
  with PIL instead of trusting the on-screen preview (a standing lesson
  in this project's own memory, confirmed again here): the "ghost" rows
  were pure, uniform background with zero text in the real pixel data.**
  It was an artifact of how the image was rendered back for viewing, not
  present in the screenshot at all. (One thing in those same screenshots
  *was* real and pixel-confirmed: the test's own "chrome bar" overlapping
  the status bar clock — but that was just the test's own missing
  `statusBarsPadding()`, unrelated to glass rendering.) So this attempt
  neither reproduced nor ruled out the original bug; it only rules out
  "any SubcomposeLayout-based backdrop, regardless of Material" as a
  sufficient trigger on its own, since this one didn't ghost. No code
  change resulted from this attempt, and none was kept. Still real
  follow-up work: reproduce with a case that includes Material3's actual
  `Scaffold` (e.g. in a throwaway consumer project, not this one), then
  fix at the source.
