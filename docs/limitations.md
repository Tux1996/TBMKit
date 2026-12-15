# Known platform differences and limitations

This file tracks where TBMKit knowingly diverges from real iOS/SwiftUI
behavior, and why — so a gap found later during visual-parity testing
(section 22's checklist) can be checked against "known and deliberate"
before being treated as a bug.

## Typography

- **Font**: TBMKit ships Inter (SIL Open Font License 1.1) as its default
  typeface, not San Francisco — SF Pro isn't legally redistributable.
  Inter was picked because it's a similarly-proportioned grotesque
  humanist sans with a comparable x-height, not because it's metrically
  identical to SF Pro. Override `LocalTBMFontFamily` to supply a different
  family, including a properly licensed SF Pro build if an app has one.
  License text: `tbmkit-core/src/main/assets/licenses/inter_OFL.txt`.
- **Letter spacing (tracking)**: left at the platform default (`0`) for
  every style. HIG publishes specific tracking values per text style, but
  they weren't hand-verified for this pass, so no number was guessed.
  This is the first thing to tune once real iOS screenshots are available
  for comparison.
- **Line heights**: taken directly from HIG's published default
  line-height table, not derived.
- **Dynamic Type**: handled implicitly — every size is in `.sp`, which
  Android already scales with the system font-size setting. No separate
  "Dynamic Type" mechanism was built because Android's existing one
  covers the same need.

## Shapes

- **`TBMContinuousRoundedCornerShape`** approximates iOS's "continuous"
  corner curve (`UIBezierPath`'s `.continuous` corner style) using a
  sampled quarter-superellipse (Lamé curve, `(x/r)^n + (y/r)^n = 1`) per
  corner, not Apple's actual (private, unpublished) Bézier construction.
  It is visually closer to iOS than a plain circular-arc rounded rect, but
  it is a documented mathematical approximation, not a pixel-identical
  clone. The `smoothness` exponent is a tunable starting point pending
  comparison against real screenshots.
- **`TBMCapsuleShape`** uses true circular-arc semicircle caps (a stadium
  shape), which *is* exactly how iOS's capsule shape works — no
  approximation needed there.

## Colors

- The system color palette, label alpha values, separator colors and fill
  colors are iOS 18's publicly documented HIG reference values (or, for
  separators/fills, widely-cited community-verified approximations where
  Apple doesn't publish an exact number). They are **starting values**,
  explicitly called out as such in the original spec — "not a guarantee of
  parity with every iOS version." Expect to retune some of these once
  compared side-by-side with real screenshots.

## Accessibility

- **Reduced Transparency**: Android has no system-wide equivalent to iOS's
  "Reduce Transparency" toggle. `TBMTheme`'s `reducedTransparency` flag
  defaults to `false`; an app that wants this needs to wire its own
  setting (e.g. a toggle in its own Settings screen) into `TBMTheme`'s
  `reducedTransparency` parameter. The Phase 7 Settings tab is expected to
  be exactly that toggle for the showcase app itself.
- **Reduced Motion**: *is* read from a real system signal —
  `Settings.Global.ANIMATOR_DURATION_SCALE == 0f` — which is the closest
  Android equivalent and the standard way Android apps detect this.

## Icons (Phase 2 controls, pending `TBMIcons`)

- `TBMIcons` (the SF-Symbols-inspired icon library) is Phase 6 work and
  doesn't exist yet. Until then, the Phase 2 components that need a small
  glyph — `TBMTextField`'s clear button, `TBMSecureField`'s show/hide
  toggle, `TBMSearchBar`'s magnifier, `TBMPopUpButton`/`TBMPicker`'s caret,
  `TBMPullDownButton`'s sample ellipsis trigger in the showcase — use a
  plain Unicode character rather than a drawn icon. The *behavior* behind
  each (clearing the field, toggling `PasswordVisualTransformation`,
  opening the popup) is real and tested; only the glyph is a stand-in,
  swap it out once `TBMIcons` ships.

## `TBMWheelPicker` external-sync behavior

- `TBMWheelPicker` reconciles its own scroll-driven selection with an
  externally-changed `selectedIndex` (e.g. `TBMDatePicker`'s day wheel
  being clamped when the month wheel changes) by re-scrolling only when
  `selectedIndex` differs from what the wheel itself last reported — so a
  live user drag is never fought. This works well for the clamping case it
  was built for, but it means a caller driving the wheel open-loop (e.g.
  jumping straight to an arbitrary index from outside, unrelated to a
  clamp) will see it animate there, not snap instantly. Acceptable for
  Phase 2; revisit if a future use case needs an instant jump.

## Liquid Glass (Phase 2 button styles, pending the graphics engine)

- `TBMButtonStyle.Glass` and `.GlassProminent` approximate iOS 26's Liquid
  Glass with a flat translucent color overlay (`tbmButtonVisuals` in
  `tbmkit-controls`), not a real backdrop blur/refraction sample of what's
  behind the button. The real sampling engine (`TBMGlassEffect` and
  friends) is Phase 6 (`tbmkit-effects`); these two button styles should
  be revisited once it exists.

## Containers (Phase 3)

- **`TBMReorderableList`'s swap threshold assumes roughly uniform row
  heights.** It uses the dragged row's own measured height as the unit
  for every swap decision during that drag, so a list whose rows vary
  drastically in height (not just slightly, the way most real settings/
  list rows do) would see the swap point land a little off from where
  the dragged row visually overlaps its neighbor. See TASKS.md's Phase 3
  entry for the full account, including the real stuck-indicator race
  found in `TBMRefreshControl` while verifying it on-device and how it
  was fixed.
- **`TBMList`'s style treatment is a simplified approximation.** Real iOS
  inset-grouped lists merge every row of one section into a single
  continuous rounded card with internal dividers; `TBMList` instead gives
  each row its own small rounded corners with a gap, per style. The
  "merge rows of a section into one card" look is what `TBMSection`
  (used inside a `TBMForm`) already does correctly — reach for that
  when a real grouped-section layout is wanted, and treat `TBMList`'s
  style parameter as governing background/margins for a flat list only.
- **`TBMTable` always sizes its columns equally.** SwiftUI's `Table` is
  mainly an iPad/Mac control; this phone-first implementation keeps it
  simple. [`TBMGrid`](../tbmkit-containers/src/main/kotlin/com/techbymoe/tbmkit/containers/grid/TBMGrid.kt)
  is the one built for columns that should size to their own content.

## Navigation (Phase 4)

- **`TBMNavigationStack` keys per-route saved state on `route.toString()`,**
  not the route value itself — `rememberSaveableStateHolder`'s
  `SaveableStateProvider` requires a key type `Bundle` can store, and an
  arbitrary route object (a sealed-interface case, say) generally isn't
  one, while its `toString()` always is. A side effect: two *equal* route
  values pushed at different stack depths at the same time share one
  saved-state slot. Give a route type a distinct field (an incrementing
  id) if that case matters for it.
- **`TBMFloatingTabBar` now draws with real backdrop blur** via
  `Modifier.tbmGlassEffect`, not the flat color overlay it originally
  shipped with — see this file's Phase 6 section below for what using it
  correctly actually requires (an ancestor `TBMGlassContainer` whose
  `backdrop` is the content worth blurring). `TBMToolbar` still uses the
  flat-tint approximation.
- **`TBMNavigationSplitView` doesn't own navigation history** — on a
  compact (phone-width) screen it shows exactly one of `sidebar`/`detail`,
  picked by the caller's own `showingDetailOnCompact` flag, the same way
  the real `NavigationSplitView` leaves that to its bound selection rather
  than managing a back stack itself.

## Presentation (Phase 5)

- **`TBMSheet`'s top corners use a local `RoundedCornerShape` constant,**
  not a theme shape token — TBMKit has no "uneven rounded rectangle"
  primitive yet (rounding only the top two corners), so this is
  component-local chrome pending Phase 6's `TBMUnevenRoundedRectangle`.
- **`TBMPopover` and `TBMContextMenu` (via `TBMDropdownSurface`) use an
  opaque background, not real blur, and can't use `TBMGlassContainer` to
  get one.** Both render inside `androidx.compose.ui.window.Popup`, which
  draws into its own separate Android window — `TBMGlassContainer`'s
  `GraphicsLayer.record()` capture only reaches content within the same
  composition's window, so it has nothing to sample across that boundary.
  Real blur for these would need a different, window-level mechanism
  (e.g. `RenderEffect` applied to the host window itself, or a
  `PixelCopy` snapshot of the screen behind the popup), not just wiring
  up `Modifier.tbmGlassEffect` the way `TBMFloatingTabBar`/`TBMToolbar`
  were. See Phase 6 below.
- **`TBMToastHostState` serializes toasts with a `Mutex`,** so a second
  `show()` call waits for the first toast's full duration to elapse before
  it appears, rather than replacing it immediately or stacking them. This
  matches a single-slot iOS-style toast, not a notification queue.

## Graphics engine (Phase 6)

- **`TBMGlassEffect`'s real backdrop blur needs an ancestor
  `TBMGlassContainer`.** Unlike SwiftUI, where every view gets an implicit
  whole-window backdrop to sample, Android has no equivalent automatic
  capture — the container is the explicit, unavoidable stand-in for that.
  Using it correctly is more than swapping in `Modifier.tbmGlassEffect`:
  the container needs a `backdrop` slot that's actually the content worth
  blurring, which is why wiring `TBMFloatingTabBar` to this (2026-12-14)
  meant restructuring the showcase app's own shell so the bar floats as a
  `content`-slot overlay *over* each tab's screen, rather than sitting in
  its own opaque strip beside it — a flat-colored strip has nothing
  behind it worth blurring. **`TBMToolbar` (`tbmkit-navigation`, Phase 4)
  now uses this too (2026-12-14)**, wired and verified the same way (see
  TASKS.md's own entry on the tab bar for what doing this for real
  involves, and this phase's own TASKS.md entry for how `TBMToolbar`
  specifically was verified). `TBMPopover`/`TBMContextMenu`
  (`tbmkit-presentation`, Phase 5) remain on an opaque background — not
  "not yet wired" but architecturally blocked by rendering inside a
  separate `Popup` window; see the Presentation section above for why.
- **`TBMGlassContainer` shares one blur radius per container** across
  whatever `TBMGlassEffect` surfaces sample it in a given draw — each
  surface's own draw call sets and restores the radius around itself
  (see `TBMGlassBackdropState.drawBlurred`), so different thicknesses on
  different surfaces work correctly; what's not supported is two surfaces
  wanting genuinely different *backdrop content*, which needs two separate
  containers.
- **A reported duplicate-rendering bug in `TBMGlassContainer` (2026-12-14)
  was re-investigated the same day and could not be reproduced.** It was
  originally reported from a consuming app: wrapping a Material3
  `Scaffold` + Navigation-Compose `NavHost` in `TBMGlassContainer`'s
  `backdrop` slot, with a `TBMFloatingTabBar` as `content`, appeared to
  produce a ghost copy of the tab bar's own icons/labels above its correct
  position. A same-day reproduction attempt using a Material-free
  `SubcomposeLayout` stand-in (this project's showcase can't depend on
  Material3 at all) produced screenshots that *looked* like the same
  ghost, but cropping and zooming the actual PNG with PIL — rather than
  trusting the on-screen preview — showed the "ghost" rows were pure
  background with zero text: a display artifact, not a real one. That
  prompted re-testing the original report itself the same rigorous way:
  an isolated minimal case with the real trigger (genuine Material3
  `Scaffold` + Navigation-Compose `NavHost` + `TBMGlassContainer` +
  `TBMFloatingTabBar`, built in a separate throwaway project depending on
  both Material3 and TBMKit via `mavenLocal()`) and the original consuming
  app's own structure, re-wrapped in `TBMGlassContainer` directly. Neither
  reproduced the documented ghost shape across many static states and
  rapid tab-switch transitions, verified with real pixel crops. One
  unrelated, non-reproducible artifact (a flat colored strip at the
  screen edge, a different shape, gone on every repeat) is consistent
  with an `adb screencap` capture-timing fluke, not an app bug. The
  original report was very likely the same kind of unverified screenshot
  artifact. See TASKS.md's own Phase 6 entry for the full account; real
  glass has been re-enabled in that consuming app accordingly.
- **`TBMGlow` draws a single rounded rect**, not an arbitrary `Shape`'s own
  outline — most real uses (buttons, cards) are rounded rects, and
  rasterizing an arbitrary `Outline` into the blur mask wasn't warranted
  this pass.
- **`TBMHaptics` needs `android.permission.VIBRATE`** — unlike iOS, where
  haptics need no permission at all. `tbmkit-animations` declares it in its
  own manifest, which Gradle's manifest merger adds to any consuming app
  automatically, so in practice a dependent app doesn't need to remember
  this itself; `TBMHaptics.perform` also catches the resulting
  `SecurityException` as a last-resort guard (e.g. if a consumer's own
  manifest explicitly removes the permission via `tools:node="remove"`),
  so haptics degrade to a no-op rather than crashing the app.
- **`TBMMatchedGeometryLayout`/`Modifier.tbmMatchedGeometry`** are thin
  wrappers over Compose Animation's own `@ExperimentalSharedTransitionApi`
  (`SharedTransitionLayout`/`Modifier.sharedElement`) rather than a
  from-scratch cross-layout position/size interpolator — that experimental
  API already is the real mechanism SwiftUI's `matchedGeometryEffect` is,
  on Android's side. Being experimental upstream, its API surface may
  change in a future Compose release.
- **`TBMIcons` has 81 real icons across all 16 required categories, not
  the spec's 150+ target.** Every icon present genuinely renders (verified
  on-device, not just compiled); several categories just have fewer
  entries (3-6) than a deep icon set would. Adding more is purely
  additive — a new `TBMIconDrawer` val in an existing category object, or
  a new category object referenced from `TBMIcons` — and doesn't touch
  `TBMIcon`'s rendering pipeline.
- **`TBMRefraction` (optical lensing/displacement) wasn't built.** A
  convincing from-scratch refraction effect is substantially harder than
  this phase's other visual effects; `TBMGlow`/`TBMGradientBorder` cover
  the simpler "frosted edge highlight" look in the meantime.

## Minimum touch target

- iOS's HIG minimum is 44pt; Android's accessibility guidance calls for
  48dp. TBMKit follows the stricter Android number
  (`TBMMinimumTouchTarget` = 48dp) rather than the iOS one, since this is
  a native Android library and Android's own accessibility scanner checks
  against 48dp.

## Build environment

- compileSdk/targetSdk are pinned to 34 because newer SDK platforms (35+)
  weren't installed in the environment this was built in. This is a
  install-time gap, not a design decision — bump once the platform is
  available.
- **No automated screenshot regression testing yet.** Paparazzi (the
  standard JVM-only Android screenshot-testing library) was tried as a
  pilot in `tbmkit-controls` and reverted — both its current stable
  release and its newer alpha line fail identically against this
  project's Gradle 9.5.0 wrapper with a Gradle-internal test-reporting
  API mismatch (`TestResultsProvider.hasOutput`), confirmed by actually
  running the tests, not just reading compatibility notes. See TASKS.md's
  Phase 8 entry for the full account. Visual regressions are still
  caught the way every phase of this project has caught them so far:
  booting an emulator, screenshotting, and comparing by eye — not by an
  automated check in `gradle check`.
- **No performance benchmarks (navigation/scrolling/animation/glass
  frame timing) yet, and this one isn't a toolchain problem.** Jetpack
  Macrobenchmark is the right tool, and its own documentation is explicit
  that it "discourage[s] running the benchmarks on an emulator" and
  "returns errors when attempting to measure an emulator" by design —
  this environment has only an emulator available, no physical device.
  Setting it up here would mean either numbers Google itself says not to
  trust, or a benchmark that fails outright. Deferred until a physical
  device is available, not wired up for invalid emulator-only numbers.
  See TASKS.md's Phase 8 entry for the full account.
