package com.techbymoe.tbmkit.containers.swipe

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlin.math.roundToInt

/** One action revealed by swiping a [TBMSwipeActions] row — SwiftUI's `.swipeActions` `Button`. */
data class TBMSwipeAction(val label: String, val backgroundColor: Color, val onTrigger: () -> Unit)

/**
 * SwiftUI's `.swipeActions` — dragging [content] left reveals a row of
 * [trailingActions] behind it (real horizontal drag tracking, not a
 * decorative overlay); releasing past the halfway point snaps it fully
 * open, otherwise it springs back closed.
 */
@Composable
fun TBMSwipeActions(
    modifier: Modifier = Modifier,
    trailingActions: List<TBMSwipeAction> = emptyList(),
    content: @Composable () -> Unit,
) {
    val density = LocalDensity.current
    val actionWidth = 80.dp
    val actionWidthPx = with(density) { actionWidth.toPx() }
    val maxOffsetPx = -actionWidthPx * trailingActions.size
    var offsetX by remember { mutableStateOf(0f) }
    val animatedOffset by animateFloatAsState(targetValue = offsetX, label = "tbmSwipeOffset")

    Box(modifier = modifier.fillMaxWidth()) {
        Row(
            // matchParentSize (not fillMaxHeight/fillMaxWidth) so this row is
            // sized to match whatever the foreground `content` ends up being,
            // without itself contributing to the Box's own size calculation —
            // Compose measures Box children independently in one pass, so a
            // plain fillMaxHeight here would see an unbounded constraint and
            // collapse to zero height instead of matching the row above it.
            modifier = Modifier.matchParentSize(),
            horizontalArrangement = Arrangement.End,
        ) {
            trailingActions.forEach { action ->
                Box(
                    modifier = Modifier
                        .width(actionWidth)
                        .fillMaxHeight()
                        .background(action.backgroundColor)
                        .tbmPressable(contentDescription = action.label, onClick = {
                            action.onTrigger()
                            offsetX = 0f
                        }),
                    contentAlignment = Alignment.Center,
                ) {
                    TBMText(text = action.label, color = Color.White, style = TBMTheme.typography.footnote)
                }
            }
        }
        Box(
            modifier = Modifier
                .offset { IntOffset(animatedOffset.roundToInt(), 0) }
                .background(TBMTheme.colors.background)
                // TalkBack intercepts horizontal swipes for its own
                // navigation, so a screen-reader user can never perform
                // the drag gesture below to reveal the actions — without
                // this, they'd be reachable by sighted/touch users only.
                // Custom accessibility actions expose each one directly.
                .semantics {
                    customActions = trailingActions.map { action ->
                        CustomAccessibilityAction(label = action.label) {
                            action.onTrigger()
                            offsetX = 0f
                            true
                        }
                    }
                }
                .pointerInput(trailingActions) {
                    if (trailingActions.isEmpty()) return@pointerInput
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            offsetX = if (offsetX < maxOffsetPx / 2f) maxOffsetPx else 0f
                        },
                        onDragCancel = { offsetX = 0f },
                    ) { change, dragAmount ->
                        change.consume()
                        offsetX = (offsetX + dragAmount).coerceIn(maxOffsetPx, 0f)
                    }
                },
        ) {
            content()
        }
    }
}
