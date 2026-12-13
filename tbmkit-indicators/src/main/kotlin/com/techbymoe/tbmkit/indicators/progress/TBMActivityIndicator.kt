package com.techbymoe.tbmkit.indicators.progress

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlin.math.cos
import kotlin.math.sin

/**
 * UIKit's `UIActivityIndicatorView` — the classic twelve-tick spinner,
 * distinct from [TBMCircularProgress]'s modern thin rotating-arc look.
 * Each tick's opacity steps around the circle and the whole ring rotates,
 * giving the same "chasing fade" reading as the real control. Drawn on
 * [Canvas] with real radial line segments, not a drawable animation.
 */
@Composable
fun TBMActivityIndicator(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    tintColor: Color = TBMTheme.colors.secondaryLabel,
    tickCount: Int = 12,
) {
    val rotation by rememberInfiniteTransition(label = "tbmActivityIndicator").animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing)),
        label = "tbmActivityIndicatorRotation",
    )

    Canvas(modifier = modifier.size(size)) {
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val outerRadius = this.size.minDimension / 2f
        val innerRadius = outerRadius * 0.5f
        val tickWidth = outerRadius * 0.14f

        for (i in 0 until tickCount) {
            val tickAngleDeg = (360f / tickCount) * i + rotation
            val angleRad = Math.toRadians(tickAngleDeg.toDouble())
            val cosA = cos(angleRad).toFloat()
            val sinA = sin(angleRad).toFloat()
            val start = Offset(center.x + innerRadius * cosA, center.y + innerRadius * sinA)
            val end = Offset(center.x + outerRadius * cosA, center.y + outerRadius * sinA)
            // Fade so the tick nearest angle 0 (the "lead" position) is fully opaque, trailing ticks dim.
            val fraction = (i.toFloat() / tickCount)
            val alpha = (0.15f + 0.85f * fraction).coerceIn(0.15f, 1f)
            drawLine(
                color = tintColor.copy(alpha = alpha),
                start = start,
                end = end,
                strokeWidth = tickWidth,
                cap = StrokeCap.Round,
            )
        }
    }
}
