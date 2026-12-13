package com.techbymoe.tbmkit.effects.glass

import androidx.compose.foundation.background
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedTransparency
import com.techbymoe.tbmkit.effects.material.TBMMaterialThickness

/**
 * SwiftUI's `.glassEffect()`/material backgrounds — a real blurred sample
 * of whatever is drawn behind this modifier within the nearest ancestor
 * [TBMGlassContainer], clipped to [shape] and tinted by [thickness]. Must
 * be used inside a [TBMGlassContainer]; outside one (or under "Reduce
 * Transparency", or below API 31) it degrades to an opaque [tint] fill
 * with no blur — a documented fallback, not a silent no-op.
 */
fun Modifier.tbmGlassEffect(
    shape: Shape,
    thickness: TBMMaterialThickness = TBMMaterialThickness.Regular,
    tint: Color = Color.White,
): Modifier = composed {
    val backdrop = LocalTBMGlassBackdrop.current
    val containerCoordinatesProvider = LocalTBMGlassContainerCoordinates.current
    val reducedTransparency = LocalTBMReducedTransparency.current
    val density = LocalDensity.current
    var myCoordinates by remember { mutableStateOf<LayoutCoordinates?>(null) }

    val useRealBlur = backdrop != null && !reducedTransparency
    val blurRadiusPx = with(density) { thickness.blurRadius.toPx() }

    this
        .onGloballyPositioned { myCoordinates = it }
        .clip(shape)
        .then(
            if (useRealBlur) {
                Modifier.drawBehind {
                    val container = containerCoordinatesProvider()
                    val mine = myCoordinates
                    if (container != null && mine != null) {
                        val offset = container.localPositionOf(mine, Offset.Zero)
                        backdrop!!.drawBlurred(blurRadiusPx) { layer ->
                            translate(-offset.x, -offset.y) {
                                drawLayer(layer)
                            }
                        }
                    }
                }
            } else {
                Modifier
            },
        )
        .background(
            // When there's no real blur under this tint — no container,
            // below API 31, or Reduce Transparency — `thickness.tintAlpha`
            // (as low as 0.15 for UltraThin) is meant to sit *on top of* a
            // blurred backdrop, not stand alone: reusing it here left a
            // mostly-see-through surface standing in for what the KDoc
            // above promises is an "opaque" fallback. Reduce Transparency
            // exists so low-vision users get a solid, legible background
            // instead of a hard-to-read translucent one, so this path
            // needs its own near-opaque alpha, not the blur-companion one.
            if (useRealBlur) tint.copy(alpha = thickness.tintAlpha) else tint.copy(alpha = 0.96f),
        )
}
