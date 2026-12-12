package com.techbymoe.tbmkit.core.accessibility

import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Mirrors iOS's "Reduce Motion" accessibility setting. Animation specs
 * throughout TBMKit should check this (via `TBMTheme`'s exposed flag, which
 * reads this local) and fall back to a simple cross-fade or no animation
 * at all. Defaults to `false`; `TBMTheme` wires it to
 * `Settings.Global.ANIMATOR_DURATION_SCALE == 0f` when the caller doesn't
 * override it explicitly.
 */
val LocalTBMReducedMotion = staticCompositionLocalOf { false }

/**
 * Mirrors iOS's "Reduce Transparency" setting. Glass/blur effects should
 * check this and substitute a solid fill at an equivalent luminance.
 * Android exposes no system-wide equivalent, so this is `false` unless an
 * app wires it to its own setting.
 */
val LocalTBMReducedTransparency = staticCompositionLocalOf { false }

/**
 * Mirrors iOS's "Bold Text" setting — see
 * [com.techbymoe.tbmkit.core.typography.tbmTypography]'s `boldTextEnabled`
 * parameter, which this normally feeds.
 */
val LocalTBMBoldTextEnabled = staticCompositionLocalOf { false }

/**
 * The smallest touch target Android's accessibility guidance calls for
 * (48dp — larger than iOS's 44pt HIG minimum). Controls whose visible
 * size is smaller should still reserve this much tappable area; apply via
 * [Modifier.tbmMinimumTouchTarget].
 */
val TBMMinimumTouchTarget = 48.dp

/** Pads the layout, without affecting its visual size, to at least [TBMMinimumTouchTarget]. */
fun Modifier.tbmMinimumTouchTarget(): Modifier = this.defaultMinSize(
    minWidth = TBMMinimumTouchTarget,
    minHeight = TBMMinimumTouchTarget,
)
