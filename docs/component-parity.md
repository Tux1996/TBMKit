# Visual reference comparison & component parity checklist

Spec section 22 asks for a visual reference comparison workflow and a
per-component parity checklist tracking visual, layout, color,
typography, animation, gesture, accessibility, light/dark/glass, and
performance accuracy — explicit that TBMKit must **never claim
pixel-perfect parity unless it's backed by an actual comparison against
a real iOS reference**, not just "we followed the HIG numbers."

This document is that checklist, kept honest on purpose: most of
TBMKit's 85+ components are built from Apple's publicly documented
Human Interface Guidelines values (the spacing/size/radius numbers in
each component's own KDoc), verified by running and interacting with
them on an emulator — but **not** independently checked against an
actual photo or screenshot of the real iOS control. That's a
real, important distinction this document exists to keep visible rather
than blur.

## What "Verified" actually means here

A row below is marked **Verified** only when someone supplied a genuine
screenshot of the real iOS/macOS app or control, and it was compared
side-by-side against TBMKit's own render — differences found that way,
and the fixes that followed, are what counts, not "it looks about
right to me." Everything else is marked **Built to spec**: implemented
from HIG's documented numbers and Apple's own behavior descriptions,
exercised and interacted with on an emulator (so it's known to actually
work, not just compile), but never checked against a real reference
photo.

**Honest count as of Phase 8 (2026-12-14): two core components and two
full layout compositions have ever been through a real comparison.**
Everything else in the 85+ component library is "Built to spec." That's
not a failure — the spec's own roadmap always treated this as an
ongoing, incremental process ("Allow developers to supply actual SwiftUI
reference screenshots for side-by-side comparison") — but a checklist
that implied broader coverage than that would be exactly the kind of
unsupported parity claim section 22 says not to make.

## The real comparisons performed so far

### 1. `TBMLargeTitleNavigationBar` — title weight

The user supplied a real iOS Settings screenshot. Comparing it against
TBMKit's own large-title header showed the title reading visibly
lighter than the reference. Root cause: HIG's own Dynamic Type table
documents "Large Title" as Regular weight (correct for general body
text using that style, and what `TBMTheme.typography.largeTitle` still
provides as-is) — but a **real `UINavigationBar`'s own large title**
defaults to **bold** via `largeTitleTextAttributes`, a UIKit chrome
convention distinct from the Dynamic Type style sharing its name. A
literal reading of the spec's own typography table would never have
caught this; only the side-by-side comparison did. Fixed by bolding the
title specifically in `TBMLargeTitleNavigationBar`, not by changing the
shared `largeTitle` token other call sites rely on for its correct
HIG-Regular behavior.

### 2. `TBMSection` — edge-to-edge card instead of an inset margin

A real iOS Settings screenshot, supplied specifically to check this,
showed every grouped card with a visible margin on both sides against
the screen edge. TBMKit's own render had the same cards running
genuinely edge-to-edge, with no margin at all. Root cause: `TBMList`'s
own `Inset`/`InsetGrouped` styles already compute a correct horizontal
margin, but that logic lives in `TBMList`, not in `TBMSection` —
`TBMSection` relied on whatever surrounding `LazyColumn` placed it to
provide the margin via its own `contentPadding`, and none of its actual
call sites (several showcase layout screens' own ad-hoc `LazyColumn`s,
and `TBMForm`'s default `contentPadding`, which is vertical-only) ever
did. Fixed inside `TBMSection` itself rather than patching each call
site, so every screen using it — including ones not spot-checked here —
is correct by construction rather than by having remembered to add the
margin again. The same real screenshot separately prompted a look at row
height, raising `TBMListRow`'s minimum from the bare 44dp HIG touch
target to 52dp, closer to how a real Settings row with its icon badge
actually renders.

### 3. Smart Home dashboard layout

Built directly against a real Home app screenshot the user supplied
(status chips, room sections, accessory tiles, the exact "No Response"
muted-orange treatment) rather than from memory of what a smart-home
app "probably" looks like. This is a composition of several components
(`TBMLargeTitleNavigationBar`, custom tile layout, `TBMIcons`), not a
single component in isolation, so it's tracked here as a layout-level
case study rather than a row in the table below.

### 4. Notes layout + its "True Notes" folder-menu sheet

Same approach, against two real Notes app screenshots (the Folders root
screen and its folder-context-menu sheet) — including matching the
reference's own exact wording ("True Notes") rather than a generic
placeholder title. Also surfaced that `TBMBanner` (an existing
component) didn't match the reference's notification-card layout
closely enough to reuse as-is, so a purpose-built card was used instead
rather than forcing the existing component to fit.

A fifth, smaller case — the Settings layout's profile-row avatar shape
(circle vs. the real iOS rounded square) — was also user-caught from a
real screenshot and fixed, but is folded into case study 4's spirit
rather than broken out separately.

## How to add a real verification

This is the repeatable version of what happened in all three cases
above, written down so it doesn't depend on remembering how it was done
ad hoc:

1. Get a real screenshot of the iOS/macOS control or screen (a device
   screenshot, not a mockup or a description).
2. Build or open the equivalent TBMKit screen in the showcase app, run
   it on an emulator, and screenshot it at a comparable size/state.
3. Compare directly — the reference and TBMKit's render — for each
   dimension the table below tracks: shape/spacing/sizing (Visual,
   Layout), exact colors (Color), font weight/size/leading
   (Typography), spring/transition feel (Animation), touch/swipe/
   long-press behavior (Gesture), TalkBack semantics (Accessibility, see
   also TASKS.md's own accessibility-audit entries), and both appearance
   modes plus Liquid Glass where applicable (Light/Dark/Glass).
4. Fix what's actually wrong — scoped to the specific component that's
   wrong, the way the `TBMLargeTitleNavigationBar` fix didn't touch the
   shared `largeTitle` token other call sites correctly rely on.
5. Update this file: move the row from "Built to spec" to "Verified",
   and add a one-paragraph case study like the three above — what was
   compared, what was found, what was fixed, and why it wasn't obvious
   from the spec's own numbers alone.

Performance accuracy isn't part of this workflow yet: see TASKS.md's own
Performance benchmarks entry — Macrobenchmark (the real tool for
frame-timing comparisons) is blocked in this environment by Google's own
guidance against trusting emulator-only benchmark numbers, independent
of this visual-comparison workflow.

## Checklist

Legend: **✓** verified against a real reference · **•** built to spec,
not independently compared · **—** not applicable to this component.

| Component | Visual | Layout | Color | Typography | Animation/Gesture | Accessibility | Light/Dark | Glass |
|---|---|---|---|---|---|---|---|---|
| `TBMLargeTitleNavigationBar` | ✓ | • | • | **✓** | • | • | • | — |
| `TBMNavigationBar` | • | • | • | • | • | • | • | — |
| `TBMButton` | • | • | • | • | • | • | • | • |
| `TBMToggle` | • | • | • | — | • | • | • | — |
| `TBMSlider` / `TBMRangeSlider` | • | • | • | — | • | ✓¹ | • | — |
| `TBMSegmentedControl` | • | • | • | • | • | • | • | — |
| `TBMStepper` | • | • | • | • | • | • | • | — |
| `TBMMenu` / `TBMContextMenu` | • | • | • | • | • | ✓¹ | • | — |
| `TBMTextField` / `TBMSecureField` | • | • | • | • | • | • | • | — |
| `TBMSearchBar` | • | • | • | • | • | • | • | — |
| `TBMOTPField` | • | • | • | • | • | • | • | — |
| `TBMLinkText` | • | • | • | • | • | ✓¹ | • | — |
| `TBMTabBar` / `TBMFloatingTabBar` | • | • | • | • | • | • | • | • |
| `TBMBreadcrumb` | • | • | • | • | • | • | • | — |
| `TBMCard` / `TBMGroupBox` | • | • | • | — | — | • | • | — |
| `TBMListRow` / `TBMSection` | • | ✓ | • | • | • | • | • | — |
| `TBMSwipeActions` | • | • | • | • | • | ✓¹ | • | — |
| `TBMRefreshControl` | • | • | • | — | • | • | • | — |
| `TBMReorderableList` | • | • | • | • | • | ✓¹ | • | — |
| `TBMAlert` / `TBMActionSheet` | • | • | • | • | • | • | • | — |
| `TBMSheet` / `TBMBottomSheet` | • | • | • | — | • | • | • | — |
| `TBMToastHost` / `TBMBanner` | • | • | • | • | • | • | • | — |
| `TBMLinearProgress` / `TBMCircularProgress` | • | • | • | — | • | • | • | — |
| `TBMGauge` | • | • | • | • | • | • | • | — |
| `TBMBadge` / `TBMPageIndicator` | • | • | • | • | • | ✓¹ | • | — |
| `TBMSkeleton` | • | • | • | — | • | — | • | — |
| `TBMRoundedRectangle` / gradients | • | • | • | — | — | — | • | — |
| `TBMAsyncImage` | • | • | — | — | • | • | • | — |
| `TBMGlassCard` / `TBMGlassContainer` | • | • | • | — | • | • | • | • |
| `TBMShadow` / `TBMGlow` / `TBMNoiseOverlay` | • | — | • | — | — | — | • | — |
| `TBMVibrancy` / `TBMReflection` | • | — | • | — | • | — | • | • |
| `TBMBlurFade` / named transitions | • | — | — | — | • | — | • | — |
| `TBMHaptics` | — | — | — | — | ✓² | — | — | — |
| `TBMIcons` (85 hand-drawn) | • | • | • | — | — | • | • | — |
| `TBMSymbols` (5,579 real Tabler icons) | • | • | • | — | — | • | • | — |

¹ Accessibility semantics (content description, selected/checked state,
or custom actions) independently confirmed via `uiautomator dump` or a
real Compose semantics test, per TASKS.md's accessibility-audit
entries — a different, narrower kind of "verified" than a visual
reference comparison, called out here rather than conflated with it.

² Haptic *feel* can't be screenshot-compared; "verified" here means the
real `VibrationEffect` styles were confirmed to actually fire on-device
(Phase 6), not that they were compared against a real iPhone's haptics.

This table covers a representative ~30 components, not all 85+ — the
same honesty-about-coverage practice this project already applies to
`TBMIcons`' own count. Expanding it (new rows, or moving existing rows
from "Built to spec" to "Verified" with a real reference) is ongoing
work, not a single pass, consistent with how TASKS.md frames the whole
of Phase 8.
