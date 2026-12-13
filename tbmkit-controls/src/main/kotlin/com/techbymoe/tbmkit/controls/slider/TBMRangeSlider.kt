package com.techbymoe.tbmkit.controls.slider

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlin.math.abs
import kotlin.math.roundToInt

private val TrackHeight = 4.dp
private val ThumbDiameter = 28.dp

/**
 * A two-thumb variant of [TBMSlider] for picking a sub-range of
 * [valueRange] — SwiftUI has no single stock `RangeSlider`, but the pattern
 * (two draggable thumbs sharing one track, low never passing high) is
 * common across its sibling frameworks and listed explicitly in the spec.
 * Dragging grabs whichever thumb is currently closer to the touch point.
 */
@Composable
fun TBMRangeSlider(
    lowValue: Float,
    highValue: Float,
    onValueChange: (low: Float, high: Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    enabled: Boolean = true,
    tint: Color = Color.Unspecified,
    onValueChangeFinished: (() -> Unit)? = null,
) {
    val colors = TBMTheme.colors
    val activeColor = tint.takeOrElse { colors.accent }
    val density = LocalDensity.current
    val thumbDiameterPx = with(density) { ThumbDiameter.toPx() }

    var trackWidthPx by remember { mutableStateOf(0f) }
    val span = valueRange.endInclusive - valueRange.start
    val lowFraction = if (span > 0f) ((lowValue - valueRange.start) / span).coerceIn(0f, 1f) else 0f
    val highFraction = if (span > 0f) ((highValue - valueRange.start) / span).coerceIn(0f, 1f) else 1f

    fun fractionToValue(f: Float) = (valueRange.start + f.coerceIn(0f, 1f) * span)
        .coerceIn(valueRange.start, valueRange.endInclusive)

    var draggingLow by remember { mutableStateOf<Boolean?>(null) }

    // Orientation-constrained `draggable`, not a raw `detectDragGestures` —
    // see TBMSlider's own fix for why a direction-agnostic drag detector
    // swallows a vertical scroll gesture that merely starts on the slider,
    // breaking scrolling on any screen that stacks sliders in a list.
    val draggableState = rememberDraggableState { deltaPx ->
        if (trackWidthPx > 0f) {
            val deltaFraction = deltaPx / trackWidthPx
            if (draggingLow == true) {
                onValueChange(fractionToValue(lowFraction + deltaFraction).coerceAtMost(highValue), highValue)
            } else {
                onValueChange(lowValue, fractionToValue(highFraction + deltaFraction).coerceAtLeast(lowValue))
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(ThumbDiameter)
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .onSizeChanged { trackWidthPx = it.width.toFloat() }
            .draggable(
                state = draggableState,
                orientation = Orientation.Horizontal,
                enabled = enabled,
                onDragStarted = { startedPosition ->
                    val lowPx = lowFraction * trackWidthPx
                    val highPx = highFraction * trackWidthPx
                    draggingLow = abs(startedPosition.x - lowPx) <= abs(startedPosition.x - highPx)
                },
                onDragStopped = {
                    draggingLow = null
                    onValueChangeFinished?.invoke()
                },
            )
            .tbmSemantics(role = Role.Button, enabled = enabled),
        contentAlignment = Alignment.CenterStart,
    ) {
        RangeTrackCanvas(colors.systemFill, activeColor, lowFraction, highFraction)
        val lowOffsetPx = if (trackWidthPx > 0f) lowFraction * (trackWidthPx - thumbDiameterPx) else 0f
        val highOffsetPx = if (trackWidthPx > 0f) highFraction * (trackWidthPx - thumbDiameterPx) else 0f
        RangeThumb(lowOffsetPx)
        RangeThumb(highOffsetPx)
    }
}

@Composable
private fun BoxScope.RangeThumb(offsetPx: Float) {
    Box(
        modifier = Modifier
            .offset { IntOffset(offsetPx.roundToInt(), 0) }
            .size(ThumbDiameter)
            .shadow(elevation = 2.dp, shape = CircleShape, clip = false)
            .clip(CircleShape)
            .background(Color.White),
    )
}

@Composable
private fun BoxScope.RangeTrackCanvas(trackColor: Color, activeColor: Color, lowFraction: Float, highFraction: Float) {
    Canvas(modifier = Modifier.fillMaxWidth().align(Alignment.Center)) {
        val centerY = size.height / 2f
        val strokePx = TrackHeight.toPx()
        drawLine(
            color = trackColor,
            start = Offset(0f, centerY),
            end = Offset(size.width, centerY),
            strokeWidth = strokePx,
            cap = StrokeCap.Round,
        )
        if (highFraction > lowFraction) {
            drawLine(
                color = activeColor,
                start = Offset(size.width * lowFraction, centerY),
                end = Offset(size.width * highFraction, centerY),
                strokeWidth = strokePx,
                cap = StrokeCap.Round,
            )
        }
    }
}
