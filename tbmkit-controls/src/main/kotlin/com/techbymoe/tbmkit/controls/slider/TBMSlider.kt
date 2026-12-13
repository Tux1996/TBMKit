package com.techbymoe.tbmkit.controls.slider

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlin.math.round
import kotlin.math.roundToInt

private val TrackHeight = 4.dp
private val ThumbDiameter = 28.dp

/**
 * SwiftUI's `Slider` — a hand-drawn track (Canvas, not a stock Android
 * seek bar) with a draggable circular thumb. Tapping anywhere on the track
 * jumps the value there; dragging the thumb tracks the finger. [steps],
 * when positive, quantizes the value into that many even increments across
 * [valueRange], matching SwiftUI's `step:`/`in:` pair.
 */
@Composable
fun TBMSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    steps: Int = 0,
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
    val fraction = if (span > 0f) ((value - valueRange.start) / span).coerceIn(0f, 1f) else 0f

    fun fractionToValue(f: Float): Float = tbmSliderFractionToValue(f, valueRange, steps)

    // A horizontal-only `draggable` (not a raw, direction-agnostic
    // `detectDragGestures`) so Compose's own touch-slop arbitration can
    // tell a deliberate drag of the thumb apart from a vertical scroll
    // gesture that merely starts on top of the slider — otherwise this
    // slider swallows every scroll attempt that begins over its full-width
    // hit area, which is fatal for any screen that stacks several sliders
    // inside a scrollable list (found building Phase 7f's Playground tab).
    val draggableState = rememberDraggableState { deltaPx ->
        if (trackWidthPx > 0f) {
            onValueChange(fractionToValue(fraction + deltaPx / trackWidthPx))
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(ThumbDiameter)
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .onSizeChanged { trackWidthPx = it.width.toFloat() }
            .pointerInput(enabled, trackWidthPx, valueRange, steps) {
                if (!enabled) return@pointerInput
                detectTapGestures(
                    onTap = { offset ->
                        onValueChange(fractionToValue(offset.x / trackWidthPx))
                        onValueChangeFinished?.invoke()
                    },
                )
            }
            .draggable(
                state = draggableState,
                orientation = Orientation.Horizontal,
                enabled = enabled,
                onDragStopped = { onValueChangeFinished?.invoke() },
            )
            .tbmSemantics(
                role = Role.Button,
                stateDescription = "${(fraction * 100).roundToInt()}%",
                enabled = enabled,
            ),
        contentAlignment = Alignment.CenterStart,
    ) {
        TrackCanvas(colors.systemFill, activeColor, fraction)
        val thumbOffsetPx = if (trackWidthPx > 0f) fraction * (trackWidthPx - thumbDiameterPx) else 0f
        Box(
            modifier = Modifier
                .offset { IntOffset(thumbOffsetPx.roundToInt(), 0) }
                .size(ThumbDiameter)
                .shadow(elevation = 2.dp, shape = CircleShape, clip = false)
                .clip(CircleShape)
                .background(Color.White),
        )
    }
}

@Composable
private fun BoxScope.TrackCanvas(trackColor: Color, activeColor: Color, fraction: Float) {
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
        if (fraction > 0f) {
            drawLine(
                color = activeColor,
                start = Offset(0f, centerY),
                end = Offset(size.width * fraction, centerY),
                strokeWidth = strokePx,
                cap = StrokeCap.Round,
            )
        }
    }
}

/**
 * Maps a drag/tap fraction (0f..1f across the track) to a value in
 * [valueRange], quantized to [steps] even increments when positive —
 * pulled out of the composable above so it's a plain, Compose-free
 * function the unit tests in src/test can exercise directly.
 */
internal fun tbmSliderFractionToValue(
    fraction: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int,
): Float {
    val span = valueRange.endInclusive - valueRange.start
    val raw = valueRange.start + fraction.coerceIn(0f, 1f) * span
    if (steps <= 0 || span <= 0f) return raw.coerceIn(valueRange.start, valueRange.endInclusive)
    val stepSize = span / (steps + 1)
    val stepped = round(raw / stepSize) * stepSize
    return stepped.coerceIn(valueRange.start, valueRange.endInclusive)
}
