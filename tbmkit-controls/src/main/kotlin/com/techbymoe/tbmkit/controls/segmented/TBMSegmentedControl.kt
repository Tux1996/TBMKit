package com.techbymoe.tbmkit.controls.segmented

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlin.math.roundToInt

/**
 * SwiftUI's segmented `Picker` style — a sliding selection indicator behind
 * equal-width segments, animated with a spring (snapping under "Reduce
 * Motion"). Generic over [T] so callers can segment by enum, string, or any
 * other equatable value; [label] renders each segment's content.
 */
@Composable
fun <T> TBMSegmentedControl(
    items: List<T>,
    selected: T,
    onSelectedChange: (T) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: @Composable (T) -> Unit,
) {
    val colors = TBMTheme.colors
    val reducedMotion = LocalTBMReducedMotion.current
    val selectedIndex = items.indexOf(selected).coerceAtLeast(0)

    var containerWidthPx by remember { mutableStateOf(0f) }
    val segmentWidthPx = if (items.isNotEmpty() && containerWidthPx > 0f) containerWidthPx / items.size else 0f

    val indicatorOffsetPx by animateFloatAsState(
        targetValue = segmentWidthPx * selectedIndex,
        animationSpec = if (reducedMotion) {
            snap()
        } else {
            spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium)
        },
        label = "tbmSegmentedIndicator",
    )

    Box(
        modifier = modifier
            .height(32.dp)
            .fillMaxWidth()
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .onSizeChanged { containerWidthPx = it.width.toFloat() }
            .clip(TBMTheme.shapes.small)
            .background(colors.systemFill)
            .padding(2.dp),
    ) {
        if (segmentWidthPx > 0f) {
            val segmentWidthDp = with(LocalDensity.current) { segmentWidthPx.toDp() }
            Box(
                modifier = Modifier
                    .offset { IntOffset(indicatorOffsetPx.roundToInt(), 0) }
                    .width(segmentWidthDp)
                    .fillMaxHeight()
                    .shadow(elevation = 1.dp, shape = TBMTheme.shapes.extraSmall, clip = false)
                    .clip(TBMTheme.shapes.extraSmall)
                    .background(colors.background),
            )
        }
        Row(modifier = Modifier.fillMaxSize()) {
            items.forEach { item ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .tbmSemantics(
                            role = Role.Tab,
                            stateDescription = if (item == selected) "Selected" else null,
                            enabled = enabled,
                        )
                        .clickable(
                            enabled = enabled,
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                        ) { onSelectedChange(item) },
                    contentAlignment = Alignment.Center,
                ) {
                    label(item)
                }
            }
        }
    }
}
