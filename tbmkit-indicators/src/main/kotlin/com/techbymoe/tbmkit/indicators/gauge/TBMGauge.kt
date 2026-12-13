package com.techbymoe.tbmkit.indicators.gauge

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Gauge` — a [value] shown as a fraction of [range], rendered
 * as a ~270° arc (watchOS's gauge sweep) with an optional centered label.
 * Drawn on [Canvas], the real gauge primitive this component's spec
 * section asks for, not a repurposed progress bar.
 */
@Composable
fun TBMCircularGauge(
    value: Float,
    range: ClosedFloatingPointRange<Float> = 0f..1f,
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    strokeWidth: Dp = 6.dp,
    trackColor: Color = TBMTheme.colors.systemFill,
    tintColor: Color = TBMTheme.colors.accent,
    label: String? = null,
) {
    val fraction = ((value - range.start) / (range.endInclusive - range.start)).coerceIn(0f, 1f)
    val sweep = 270f

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(size)) {
            val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            val inset = stroke.width / 2f
            val arcSize = Size(this.size.width - stroke.width, this.size.height - stroke.width)
            val topLeft = Offset(inset, inset)
            val startAngle = 135f

            drawArc(color = trackColor, startAngle = startAngle, sweepAngle = sweep, useCenter = false, topLeft = topLeft, size = arcSize, style = stroke)
            drawArc(color = tintColor, startAngle = startAngle, sweepAngle = sweep * fraction, useCenter = false, topLeft = topLeft, size = arcSize, style = stroke)
        }
        if (label != null) {
            TBMText(label, style = TBMTheme.typography.footnote)
        }
    }
}

/** SwiftUI's `Gauge(.linearCapacity)` style — a horizontal fill bar, the gauge counterpart to [TBMCircularGauge]. */
@Composable
fun TBMLinearGauge(
    value: Float,
    range: ClosedFloatingPointRange<Float> = 0f..1f,
    modifier: Modifier = Modifier,
    height: Dp = 10.dp,
    trackColor: Color = TBMTheme.colors.systemFill,
    tintColor: Color = TBMTheme.colors.accent,
) {
    val fraction = ((value - range.start) / (range.endInclusive - range.start)).coerceIn(0f, 1f)
    Canvas(modifier = modifier.fillMaxWidth().height(height)) {
        val radius = CornerRadius(size.height / 2f, size.height / 2f)
        drawRoundRect(color = trackColor, cornerRadius = radius)
        val width = size.width * fraction
        if (width > 0f) {
            drawRoundRect(color = tintColor, size = Size(width, size.height), cornerRadius = radius)
        }
    }
}

/** SwiftUI's generic `Gauge` — defaults to the circular (watch-style) presentation. */
@Composable
fun TBMGauge(
    value: Float,
    range: ClosedFloatingPointRange<Float> = 0f..1f,
    modifier: Modifier = Modifier,
    label: String? = null,
) = TBMCircularGauge(value = value, range = range, modifier = modifier, label = label)
