package com.techbymoe.tbmkit.indicators.progress

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `ProgressView` in its linear style — a determinate track when
 * [progress] is given (`0f..1f`), or a sweeping indeterminate bar when
 * `null`. Drawn on [Canvas], not a stock `ProgressBar`.
 */
@Composable
fun TBMLinearProgress(
    progress: Float?,
    modifier: Modifier = Modifier,
    trackColor: Color = TBMTheme.colors.systemFill,
    tintColor: Color = TBMTheme.colors.accent,
    height: Dp = 4.dp,
) {
    val infinitePhase by rememberInfiniteTransition(label = "tbmLinearProgress").animateFloat(
        initialValue = -0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1100, easing = LinearEasing), RepeatMode.Restart),
        label = "tbmLinearProgressPhase",
    )

    Canvas(modifier = modifier.fillMaxWidth().height(height)) {
        val radius = CornerRadius(size.height / 2f, size.height / 2f)
        drawRoundRect(color = trackColor, cornerRadius = radius)
        if (progress != null) {
            val width = size.width * progress.coerceIn(0f, 1f)
            if (width > 0f) {
                drawRoundRect(color = tintColor, size = Size(width, size.height), cornerRadius = radius)
            }
        } else {
            clipRect {
                val barWidth = size.width * 0.35f
                val x = infinitePhase * (size.width + barWidth) - barWidth
                drawRoundRect(
                    color = tintColor,
                    topLeft = Offset(x, 0f),
                    size = Size(barWidth, size.height),
                    cornerRadius = radius,
                )
            }
        }
    }
}
