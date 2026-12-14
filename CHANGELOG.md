# Changelog

All notable changes to TBMKit are documented here. Format loosely follows
[Keep a Changelog](https://keepachangelog.com/); this project doesn't have
a tagged release yet, so everything below is unreleased, in-progress work.

## [Unreleased] — TBMFloatingTabBar wired to the real glass engine

### Changed

`TBMFloatingTabBar` now draws via `Modifier.tbmGlassEffect` — a real
backdrop-blur sample of whatever is behind it — instead of the flat
color overlay it shipped with. Making this actually visible (not just
technically wired) required restructuring `TBMShowcaseApp`'s own shell:
`tbmGlassEffect` only does anything inside a `TBMGlassContainer` whose
`backdrop` slot is content worth blurring, so the floating bar is now a
`content`-slot overlay sitting over each tab's screen rather than docked
in its own opaque strip beneath it. `tbmkit-navigation` gained a new
dependency on `tbmkit-effects` for this (no circular risk: `tbmkit-effects`
only depends on `tbmkit-core`).

Verified on-device, not just compiled, given this project's own glass
container has crashed from incorrect wiring before: scrolled a long list
until real text passed under the pill and visibly softened compared to
crisp text above it (confirmed via a cropped screenshot), then toggled
"Reduce Transparency" and confirmed the pill correctly fell back to a
solid, legible fill — exercising both the blur path and its accessibility
fallback. No crashes across all five tabs.

`TBMToolbar`/`TBMPopover`/`TBMContextMenu` still use the flat-tint
approximation; wiring those is a separate follow-up.

## [Unreleased] — TBMSymbols: the complete Tabler Icons library

### Added

`TBMSymbols` — TBMKit's complete icon system, 5,579 real Tabler Icons
(MIT licensed, see [NOTICE.md](NOTICE.md)) across 41 categories, 1,373
with a distinct filled variant, generated from genuine SVG vector path
data rather than hand-illustrated or vendored as bitmaps/fonts. Both
type-safe (`TBMSymbols.Heart`) and SwiftUI-string
(`TBMIcon("heart.fill")`) lookup forms work, backed by the same
`TBMVectorIcon`, which implements the existing `TBMIconDrawer` interface
directly — a drop-in for `TBMIcon(icon = ...)` with zero changes to that
composable. `TBMIconWeight` grew from 4 to SF Symbols' full 9 steps
(UltraLight→Black) without changing the 4 original fractions.

[tools/generate_tbmsymbols.py](tools/generate_tbmsymbols.py) is the
requested development-time generator: given a local Tabler Icons
checkout, it regenerates the whole `icons/symbols/generated/` directory
and the `TBMSymbols` facade from scratch every run.

A searchable gallery (live search across all 5,579 names, a
size/weight/filled customization sheet, copy-to-clipboard generated
code) lives in the showcase app's Components tab, reachable from
TBMSymbols' own catalog entry. The Settings layout screen now mixes
TBMIcons and TBMSymbols icons side by side, demonstrating real
interoperability rather than a wholesale migration — TBMIcons (the
original 81 hand-drawn icons) was deliberately kept as its own, separate
catalog.

Verification here means: the rendering pipeline (PathParser-based,
confirmed against the actual compiled `ui-graphics` jar before writing
any generator code) was proven on a hand-picked pilot batch covering
simple lines, a complex multi-arc gear, multi-path icons, and an
outline/filled pair with different geometry — then spot-checked broadly
on-device afterward across a diverse real slice of the generated set,
not individually verified icon-by-icon across all 5,579.

### Fixed

`TBMSection` (and `TBMSettingsGroup`, `TBMForm`'s `Section` usage) now
insets its card with a real margin on both sides, matching iOS's actual
inset-grouped list style — it was rendering edge-to-edge, caught by
comparing directly against a real iOS Settings screenshot rather than
this project's own prior renders. The fix lives in `TBMSection` itself
(not each call site's surrounding list), so it's correct everywhere the
component is used, including the ad-hoc `LazyColumn`s several showcase
layout screens build instead of going through `TBMForm`.

`TBMListRow`'s minimum height grew from 44dp to 52dp, matching how a
real iOS Settings row (with its 29dp icon badge and surrounding padding)
actually renders rather than the bare HIG touch-target minimum —
`TBMSettingsRow` inherits this automatically, since it's built on
`TBMListRow`.

The showcase app's own bottom navigation now uses `TBMFloatingTabBar`
(spec section 7's floating glass tab bar) instead of `TBMTabView`'s
docked-flush `TBMTabBar`, inset from both screen edges in its own bottom
strip. `TBMFloatingTabBar` itself gained icon+label rendering (it was
icon-only before, which would have silently dropped every tab's text
label the moment the showcase switched to it) — a real gap worth fixing
regardless, since real iOS floating tab bars show labels too.

## [Unreleased] — Phase 3: TBMRefreshControl and TBMReorderableList

### Added

The two components deferred from Phase 3: `TBMRefreshControl` (SwiftUI's
`.refreshable`, a real `NestedScrollConnection`-based pull gesture, no
Material `PullToRefreshBox`) and `TBMReorderableList` (SwiftUI's
`List.onMove`, a from-scratch long-press-then-drag state machine, no
Material `ReorderableLazyColumn`). Both ship with real TalkBack
accessibility — `TBMReorderableList`'s rows expose "Move up"/"Move down"
custom actions from day one, the same gap this library's own audit found
and retrofitted onto `TBMSwipeActions` — and real tests: 6 unit tests for
the reorder swap math (extracted into a plain, Compose-rule-free
`TBMReorderableListState` class) and a Robolectric semantics test for the
custom actions, both proved genuine by a deliberate break-then-restore
check.

### Fixed

A real race in `TBMRefreshControl`, found only by testing the full pull
gesture on-device rather than trusting a green build: the live-drag
indicator shared a single `Animatable` with the post-release settle
animation, updated via fire-and-forget coroutines launched from
`onPreScroll`/`onPostScroll` (not suspend functions). A fling could
deliver enough scroll events in one burst that a stale coroutine's
`snapTo` landed after the retract-to-0 animation completed, leaving the
indicator stuck mid-spin forever after a successful refresh — reproduced
twice with repeated screenshots before being fixed by taking the
Animatable out of the live-drag path entirely.

## [Unreleased] — Phase 8: visual reference comparison workflow + parity checklist

### Added

`docs/component-parity.md`: the visual-reference comparison workflow and
per-component parity checklist spec section 22 asks for, kept
deliberately honest about current coverage rather than padded. An audit
of this project's actual history found exactly one core component
(`TBMLargeTitleNavigationBar`'s bold-title-weight fix) and two full
layout compositions (Smart Home dashboard, Notes) that have ever been
compared against a real iOS screenshot — documented as case studies,
along with the repeatable workflow they followed. Everything else in the
85+ component library is marked "built to spec" (HIG numbers, exercised
on-device) rather than claimed as independently verified, per the spec's
own instruction not to claim parity without real comparison. Cross-linked
from README and TASKS.md.

## Phase 8: performance benchmarks researched and honestly deferred

### Changed

Researched Jetpack Macrobenchmark before writing any code (the Paparazzi
lesson applied deliberately). Its Kotlin/AGP version requirements aren't
the problem — the blocker is this session's environment: Google's own
documentation states Macrobenchmark "discourage[s] running the
benchmarks on an emulator" and "returns errors when attempting to
measure an emulator" by design, and this environment has only an
emulator, no physical device. Documented honestly in TASKS.md and
`docs/limitations.md` and deferred until a physical device is available,
rather than wiring it up for numbers Google itself says not to trust.

## Phase 8: real tests for the customActions/onLongClick fixes

### Added

Closed a gap from the previous accessibility sweep: `uiautomator dump`
can't see a node's `customActions`/`onLongClick`, so those four fixes
were only confirmed by correct API usage, not independently verified.
Added real, permanent regression tests instead — `TBMPageIndicatorTest`,
`TBMLinkTextTest`, `TBMSwipeActionsTest`, `TBMContextMenuTest` — using
Compose's own semantics testing API under Robolectric (walks the real
`SemanticsNode` tree, invokes the action, asserts the callback fires).
Proved they actually catch regressions: temporarily reverted
`TBMLinkText.kt` to its pre-fix state, confirmed `TBMLinkTextTest` failed
with a real assertion error, then restored the fix and confirmed it
passed again.

### Fixed

`createComposeRule()` needs a real Activity, and Robolectric fails to
resolve one specifically under the `release` unit-test variant (a known
Robolectric/AGP manifest-merge quirk). Scoped the four new tests to
`src/testDebug/...`, which in turn left 3 modules' `src/test` genuinely
empty for the release variant — fixed by disabling
`failOnNoDiscoveredTests` for `testReleaseUnitTest` specifically, in the
root `build.gradle.kts`.

## Phase 8: library-level accessibility sweep

### Fixed

Swept every file in `tbmkit-controls`/`-inputs`/`-indicators`/
`-containers`/`-navigation`/`-presentation` for a raw gesture detector
with zero accessibility semantics anywhere in the file. Four real,
library-level bugs found and fixed (affecting every consumer, not one
showcase screen):

- `TBMPageIndicator`: dots had no content description or selected-state
  signal — added `contentDescription` + `Modifier.selectable`.
- `TBMLinkText`: had *zero* semantics exposing its links — a raw
  tap-position hit test has no accessible equivalent, so a screen-reader
  user could never discover or reach a link in the text. Added
  `customActions` exposing each link as a named TalkBack action.
- `TBMSwipeActions`: the revealed action buttons were already labeled,
  but TalkBack intercepts horizontal swipes for its own navigation, so
  they were never reachable in the first place. Added `customActions` on
  the row so each action is reachable without the swipe gesture.
- `TBMContextMenu`: its only trigger was a raw long-press gesture, which
  TalkBack's explore-by-touch model doesn't pass through — added a real
  `onLongClick` semantics action.

All four verified not to regress the original touch interaction. The
`contentDescription`/`checked`-based parts were independently confirmed
via `uiautomator dump`; the `customActions`/`onLongClick` parts are
correct standard API usage but weren't separately re-confirmed via a
live TalkBack session (not visible in a plain accessibility-tree dump) —
noted honestly as a remaining gap, not claimed as fully verified.

## Phase 8: local Maven publishing + GitHub Actions CI

### Added

- Real local Maven publishing for all 13 modules: AGP's own
  `android { publishing { singleVariant("release") } }` plus a
  `maven-publish` publication (`groupId = "com.techbymoe"`, version
  `0.1.0-SNAPSHOT`) wired through the root `build.gradle.kts`, the same
  `subprojects` pattern the Material-dependency guard already uses.
  `./gradlew publishToMavenLocal` produces real `.aar`/`.pom`/`.module`
  files. Verified end-to-end with a genuine throwaway consumer app
  (outside this repo) depending only on
  `implementation("com.techbymoe:tbmkit:0.1.0-SNAPSHOT")` — compiled
  clean using `TBMTheme`/`TBMButton` with no direct sub-module
  dependency, confirming the aggregator's `api` re-exports really work
  for an outside consumer.
- `.github/workflows/ci.yml`: runs `./gradlew check` on push/PR with
  JDK 17. Dormant until this repo has a real GitHub remote — the
  underlying command is verified, the workflow itself hasn't run on
  GitHub's own runners yet.

## Phase 8: Dokka API docs

### Added

- Dokka 2.x (`org.jetbrains.dokka` 2.3.1) applied to all 12 feature
  modules plus the `:tbmkit` aggregator, which combines every module's
  public API into one HTML site via `./gradlew :tbmkit:dokkaGenerate`
  (output: `tbmkit/build/dokka-html/index.html`). Verified by actually
  opening the generated site — all 12 modules listed, a `TBMButton` page
  shows its real cross-linked signature and full KDoc prose.
- Fixed six broken KDoc cross-references Dokka's build surfaced (a
  case/qualification mismatch, two unlinkable lambda-parameter names, a
  package reference used where a declaration link was needed, and one
  cross-module reference that's architecturally unresolvable since
  `tbmkit-controls` depends on `tbmkit-core`, never the reverse — see
  TASKS.md for the full account). Regenerating afterward showed zero
  "Couldn't resolve link" warnings.
- README now documents the `dokkaGenerate` command under its
  Documentation section.

## Phase 8: accessibility audit (started); Paparazzi tried and reverted

### Fixed

- `TBMMusicPlayerLayoutScreen`'s transport buttons all shared the
  identical content description "Transport control" — fixed to distinct,
  state-aware labels ("Previous track" / "Play"–"Pause" / "Next track").
- `TBMPhotosLayoutScreen`'s grid tiles had no accessibility semantics in
  multi-select mode — fixed with `Modifier.selectable` (real
  `checkable`/`checked` state) plus a per-tile content description.
- Both found via `adb shell uiautomator dump` reading the real
  accessibility-node tree TalkBack consumes, not a visual check. See
  TASKS.md's Phase 8 entry for the full account, including why neither
  was a `TBMIconButton`/library-level flaw.

### Investigated, not merged

- Tried wiring Paparazzi (JVM screenshot testing) into `tbmkit-controls`
  as a Phase 8 pilot. Both its current stable release and its newer
  alpha line fail identically against this project's Gradle 9.5.0
  wrapper with an internal Gradle test-reporting API mismatch. Cleanly
  reverted (plugin, test file, version-catalog entries) rather than
  landed half-working — see TASKS.md and docs/limitations.md.

## Phase 7d: remaining 8 Layouts screens (Phase 7 complete)

### Added

- The Layouts tab's remaining 8 screens from the spec are now real:
  Settings, Contacts, Photos, Music Player, Weather Dashboard, File
  Explorer, Login Screen, Financial Dashboard — all ten of the spec's
  named layouts are built. Each is reached from a flat "All layouts"
  catalog via the same `TBMNavigationStack` push as Components/Phase 7c.
  Notably: Photos' real multi-select mode, File Explorer's actually
  navigable `TBMBreadcrumb`-driven folder hierarchy with
  `TBMSwipeActions` delete, Music Player's live scrub slider and
  transport controls, and Financial Dashboard's hand-drawn Canvas trend
  line (per the spec's own Canvas guidance for graphical indicators).

### Fixed

- Settings layout's profile-row avatar used `CircleShape`; the user
  compared it against a real iOS Settings screenshot and found every
  other icon badge already matched (rounded squares) except this one.
  Fixed to `TBMContinuousRoundedCornerShape(14.dp)`.

## Phase 7f: real Playground tab; fix slider nested-scroll bug

### Added

- `TBMPlaygroundTabScreen`: a live property panel over a genuine preview,
  generating real, copyable Kotlin code from the current configuration.
  Covers every property the spec lists (width, height, corner radius,
  padding, font size, font weight, color, opacity, shadow, glass
  thickness, animation duration, spring stiffness, damping, component
  style), with a real spring/tween-driven "Animate" button, not a static
  demo. This was also the last Phase 7 tab, so the app's dev-only
  "placeholder" scaffolding (`TBMPendingTabScreen`) is now unused and has
  been removed entirely — every tab is real.

### Fixed

- **`TBMSlider` and `TBMRangeSlider` broke scrolling in any list that
  stacks them**: both used a raw, direction-agnostic `detectDragGestures`
  for their thumb drag, which consumes *every* pointer gesture starting
  on the slider's full-width hit area — including a vertical scroll
  attempt from a parent list. Found by building this tab (which stacks
  ~10 sliders in a scrollable column) and testing a vertical swipe that
  starts directly on a slider's track: before the fix, nothing happened;
  after, the list scrolled correctly and the slider's own value stayed
  unchanged. Fixed in both components with Compose Foundation's own
  orientation-aware `Modifier.draggable(..., orientation =
  Orientation.Horizontal)`, letting Compose's standard touch-slop
  arbitration tell a horizontal drag from a vertical scroll —
  `TBMRangeSlider`'s closest-thumb-on-touch-down logic preserved via
  `draggable`'s `onDragStarted(startedPosition)` callback.

## Phase 7e: real Effects tab

### Added

- `TBMEffectsTabScreen`: a curated tour organized by the spec's own
  bullet list — glass effects, background blur, refraction (noted as not
  yet implemented), gradients, shadows, transparency, spring animations
  & interactive transitions, haptic feedback — adapted from the
  already-verified Phase 6 dev-harness screens under a real large-title
  header.

### Fixed

- **Accessibility bug in `Modifier.tbmGlassEffect`** (affects every glass
  surface in the library, not just this tab): its own KDoc promised the
  Reduce-Transparency/no-container/pre-API-31 fallback degrades to an
  "opaque tint fill," but the code reused `thickness.tintAlpha` (as low
  as 0.15–0.45) for that fallback — the alpha meant to sit on top of a
  blur, not stand alone, so the fallback stayed mostly see-through.
  Found by building this tab's own live Reduce Transparency toggle and
  comparing before/after screenshot crops pixel-by-pixel — they were
  identical. Fixed in `tbmkit-effects/.../glass/TBMGlassEffect.kt`: the
  no-blur path now uses a distinct near-opaque alpha (0.96) instead of
  the blur-companion one.

## Phase 7c: real Layouts tab (Smart Home + Notes)

### Added

- `TBMLayoutsTabScreen`: a real browsable catalog, same `TBMNavigationStack`
  push pattern as the Components tab. Two of the spec's ten layouts are
  real now, both modeled directly on real iOS reference screenshots the
  user supplied, with the other eight listed as "Coming soon".
- `TBMSmartHomeLayoutScreen`: large title, status chips, and per-room
  accessory tiles with live on/off/no-response state.
- `TBMNotesLayoutScreen`: large title "Folders", a dismissible
  notification card, Shared/iCloud sections, and a `TBMBottomSheet`
  recreating the real app's "True Notes" folder menu.
- Three new icons filling genuine gaps surfaced by this work:
  `TBMIcons.SmartHome.Bolt`, `TBMIcons.Communication.People`,
  `TBMIcons.Productivity.Pin` (85 icons total now, up from 82).

## Phase 7b: real Components tab

### Added

- `TBMComponentsTabScreen` and the `com.techbymoe.tbmkit.showcase.components`
  package: a real browsable catalog of 37 TBMKit components across all 9
  catalog-eligible categories, pushed/popped via a genuine
  `TBMNavigationStack`. Each entry (`TBMComponentCatalogEntry`) renders a
  shared demo-page template: a live interactive preview in its own nested
  `TBMTheme` (so a Light/Dark/System toggle re-themes only the preview
  card), a description, a monospaced usage-code block with a working
  copy-to-clipboard button, and accessibility notes.

### Fixed

- A stale placeholder `TBMComponentsTabScreen()` in the top-level
  `com.techbymoe.tbmkit.showcase` package silently shadowed the real one
  in the new `.components` sub-package for unqualified calls from
  `TBMShowcaseApp.kt` — no compile error, just the old "Coming soon" copy
  still showing after a clean build. Caught by actually relaunching the
  app and looking, not by the build passing. Fixed by deleting the stale
  placeholder and importing the real screen explicitly.

## Phase 7a: real showcase shell + Settings tab

### Added

- `TBMShowcaseApp`: the real five-tab shell (`TBMTabView` with
  `TBMIcons`-drawn tab icons) replacing the per-phase dev harness as the
  default experience — the harness (`TBMDevHarnessRoot`) is kept, reachable
  from Settings → "Developer phase harness"
- `TBMSettingsTabScreen`: a real Settings tab wired into a hoisted
  `TBMShowcasePreferences`, which `MainActivity` feeds straight into the
  live `TBMTheme(...)` wrapping the whole app — appearance, design style,
  a 7-color accent picker, haptics/animations/reduced-transparency/
  bold-text toggles, and About

### Fixed

- `TBMLargeTitleNavigationBar`'s expanded title rendered at Regular weight
  — technically matching HIG's Dynamic Type table for the "Large Title"
  style, but not matching how a real iOS navigation bar's large title
  actually looks (`UINavigationBar`'s own `largeTitleTextAttributes`
  default to bold, a UIKit chrome convention distinct from the Dynamic
  Type style of the same name). Caught by the user from a screenshot, not
  by me. Fixed by bolding the title specifically in this component, not
  by changing the shared `largeTitle` typography token other call sites
  still rely on at Regular weight.

### Notes

- Verified on-device: toggling appearance (System/Light/Dark) or accent
  color in Settings re-themes the entire app immediately (background,
  text, toggles, and the tab bar's own tint), not just the Settings screen
  itself; the Developer phase harness toggle switches cleanly between the
  real app and the old per-phase screens in both directions.
- Components/Layouts/Effects/Playground tabs are placeholders for now —
  each says so explicitly on-screen rather than pretending to be finished
  — and land later in Phase 7's remaining sub-parts.

## [Unreleased] — Phase 6: Graphics engine ✅ (mostly complete)

### Added

- `tbmkit-graphics`: shape views (TBMRectangle/RoundedRectangle/
  UnevenRoundedRectangle/Circle/Ellipse/Capsule), TBMCanvas/TBMPath,
  gradient brushes (Linear/Radial/Angular, custom `ShaderBrush`s so
  fractional `TBMUnitPoint`s resolve against real draw size, not
  Compose's pixel-fixed defaults), TBMMeshGradient (bilinear-interpolated
  control-point grid, no Compose built-in exists for this), TBMImage/
  TBMSymbol, and TBMAsyncImage (real network loading via
  HttpURLConnection + coroutines + an in-memory LruCache — no
  third-party image-loading dependency)
- `tbmkit-core`: TBMUnevenRoundedCornerShape, a per-corner continuous
  (superellipse) rounding shape, with full Robolectric test coverage
- `tbmkit-effects`: TBMGlassContainer/TBMGlassEffect (real backdrop blur
  via Compose UI 1.7's GraphicsLayer capture, not a foreground blur
  standing in for it), TBMFrostedGlass/TBMGlassButton/TBMGlassCard/
  TBMGlassTabBar/TBMGlassToolbar, TBMMaterialThickness, TBMShadow/
  TBMGradientBorder, TBMGlow (real BlurMaskFilter, API 1+), TBMNoiseOverlay
  (procedural tiled grain), TBMVibrancy (real ColorMatrixColorFilter +
  saveLayer saturation boost), TBMReflection (flipped GraphicsLayer +
  BlendMode.DstIn fade mask)
- `tbmkit-animations`: TBMAnimation (named spring/easing specs),
  TBMTransition (fade/scale/slide/move/expandCollapse), TBMBlurFade,
  TBMMatchedGeometryLayout (Compose Animation's own experimental
  SharedTransitionLayout), TBMHaptics (real VibrationEffect
  amplitude/duration control across selection/light/medium/heavy/soft/
  rigid/success/warning/error)
- `tbmkit-indicators`: TBMLinearProgress/TBMCircularProgress/
  TBMProgressView/TBMSpinner/TBMActivityIndicator, TBMGauge/
  TBMCircularGauge/TBMLinearGauge, TBMBadge/TBMDotBadge,
  TBMPageIndicator, TBMSkeleton (real animated shimmer), TBMStatusIndicator
- `tbmkit-icons`: TBMIcon rendering pipeline (TBMIconWeight,
  outline/filled variants) plus 81 real vector icons across all 16
  required categories — not the full 150+ target yet, tracked honestly
  in TASKS.md

### Fixed

- A native SIGSEGV the instant a glass surface rendered: glass surfaces
  living inside the content being captured as the backdrop re-entered
  their own ancestor layer's recording. Fixed by making backdrop and
  content strictly separate TBMGlassContainer slots.
- A visible full-screen content duplication from recording the same
  backdrop into two separate GraphicsLayers (one always blurred, one not)
  once each per frame. Fixed by using one shared layer whose renderEffect
  toggles around each individual draw call instead.
- A missing-permission crash: Vibrator.vibrate throws SecurityException
  without android.permission.VIBRATE, which Android (unlike iOS) requires
  explicitly. Fixed by declaring the permission in tbmkit-animations' own
  manifest (merged automatically into consuming apps) and by catching the
  exception defensively in TBMHaptics.perform.
- TBMMeshGradient's cloud icons (CloudUpload/CloudDownload) originally drew
  three separately-stroked overlapping circles, which rendered as an
  illegible tangle rather than a cloud silhouette — fixed by tracing one
  continuous outline path instead.

### Notes

- A long "duplicate text rendering bug" investigation during this phase
  turned out to be a false alarm — an artifact of the image-viewer tool,
  not present in any actual screenshot file. No code or font was at fault.
- TBMRefraction wasn't built this phase (a convincing from-scratch optical
  effect is substantially harder than the others). TBMFloatingTabBar/
  TBMToolbar (Phase 4) and TBMPopover/TBMContextMenu (Phase 5) still use
  the earlier flat-tint approximation rather than this phase's real glass
  mechanism — wiring them together is a real follow-up, not forgotten.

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
