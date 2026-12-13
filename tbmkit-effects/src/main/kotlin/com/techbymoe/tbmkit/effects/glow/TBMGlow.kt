package com.techbymoe.tbmkit.effects.glow

import android.graphics.BlurMaskFilter
import android.graphics.Paint
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * SwiftUI has no direct `.glow()` modifier, but the effect — a soft colored
 * halo behind a view — is common in its Liquid Glass-era chrome. Built with
 * [BlurMaskFilter], a real software/GPU blur primitive available since API
 * 1 (unlike [android.graphics.RenderEffect], which needs API 31), so this
 * works identically on every supported Android version rather than
 * degrading on older ones.
 *
 * Draws a single rounded rect behind the content — a deliberate
 * simplification versus an arbitrary [androidx.compose.ui.graphics.Shape];
 * most real uses (buttons, cards) are rounded rects, and a shape-generic
 * version would need to rasterize the shape's own [androidx.compose.ui.graphics.Outline]
 * into the blur mask, which wasn't warranted for this phase.
 */
fun Modifier.tbmGlow(
    color: Color,
    radius: Dp,
    cornerRadius: Dp = 0.dp,
    alpha: Float = 0.6f,
): Modifier = composed {
    val density = LocalDensity.current
    val radiusPx = with(density) { radius.toPx() }
    val cornerRadiusPx = with(density) { cornerRadius.toPx() }

    this.drawBehind {
        val paint = Paint().apply {
            this.color = color.copy(alpha = alpha).toArgb()
            isAntiAlias = true
            if (radiusPx > 0f) {
                maskFilter = BlurMaskFilter(radiusPx, BlurMaskFilter.Blur.NORMAL)
            }
        }
        drawContext.canvas.nativeCanvas.drawRoundRect(
            0f,
            0f,
            size.width,
            size.height,
            cornerRadiusPx,
            cornerRadiusPx,
            paint,
        )
    }
}
