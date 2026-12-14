package com.techbymoe.tbmkit.containers.reorder

import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.zIndex

/**
 * Hoisted drag state for [TBMReorderableList], separate from the
 * composable so the drag math (which row is being dragged, how far,
 * and when a swap has crossed far enough to actually reorder) can be
 * unit tested without a Compose test rule.
 *
 * The swap threshold assumes every row is roughly the same height —
 * [onDragStart] captures the dragged row's own measured height once
 * and uses it as the unit for every swap decision during that drag.
 * That's the same simplifying assumption real "uniform row height"
 * reorderable-list implementations make; a list whose rows vary
 * drastically in height (not just by a little, the way most real
 * settings/list rows do) would see the swap point land slightly off
 * from where the dragged row visually overlaps its neighbor.
 */
@Stable
class TBMReorderableListState internal constructor(
    val lazyListState: LazyListState,
    private val itemCount: () -> Int,
    private val onMove: (from: Int, to: Int) -> Unit,
) {
    var draggingItemIndex by mutableStateOf<Int?>(null)
        private set

    var draggingItemOffsetY by mutableFloatStateOf(0f)
        private set

    private var draggingItemHeight = 0f

    fun onDragStart(index: Int, itemHeightPx: Float) {
        draggingItemIndex = index
        draggingItemOffsetY = 0f
        draggingItemHeight = itemHeightPx
    }

    fun onDrag(deltaY: Float) {
        var index = draggingItemIndex ?: return
        draggingItemOffsetY += deltaY
        val height = draggingItemHeight
        if (height <= 0f) return

        while (draggingItemOffsetY > height / 2f && index < itemCount() - 1) {
            onMove(index, index + 1)
            index += 1
            draggingItemOffsetY -= height
        }
        while (draggingItemOffsetY < -height / 2f && index > 0) {
            onMove(index, index - 1)
            index -= 1
            draggingItemOffsetY += height
        }
        draggingItemIndex = index
    }

    fun onDragEnd() {
        draggingItemIndex = null
        draggingItemOffsetY = 0f
    }
}

@Composable
fun rememberTBMReorderableListState(
    itemCount: Int,
    onMove: (from: Int, to: Int) -> Unit,
    lazyListState: LazyListState = rememberLazyListState(),
): TBMReorderableListState {
    val currentItemCount = rememberUpdatedState(itemCount)
    val currentOnMove = rememberUpdatedState(onMove)
    return remember(lazyListState) {
        TBMReorderableListState(
            lazyListState = lazyListState,
            itemCount = { currentItemCount.value },
            onMove = { from, to -> currentOnMove.value(from, to) },
        )
    }
}

/**
 * SwiftUI's `List { ... }.onMove { ... }` / `EditMode`-driven drag
 * handles — long-press a row (or drag from a dedicated handle built
 * with [itemContent]'s own `dragHandleModifier`) to pick it up, drag it
 * past a neighbor's midpoint to swap, release to drop. [onMove] is
 * called once per adjacent swap as the drag crosses each threshold, the
 * same way SwiftUI's own `onMove(perform:)` reports one source/
 * destination pair at a time — reordering the backing [items] list is
 * the caller's job, exactly like `onMove` in SwiftUI.
 *
 * Every row also exposes "Move up"/"Move down" as real TalkBack custom
 * actions, not just the drag gesture — a long-press-then-drag has no
 * accessible equivalent (the same gap this library's own accessibility
 * audit found and fixed in `TBMSwipeActions`), so reordering without a
 * gesture has to be a first-class path here, not an afterthought.
 */
@Composable
fun <T> TBMReorderableList(
    items: List<T>,
    key: (T) -> Any,
    onMove: (from: Int, to: Int) -> Unit,
    modifier: Modifier = Modifier,
    state: TBMReorderableListState = rememberTBMReorderableListState(items.size, onMove),
    itemContent: @Composable (item: T, isDragging: Boolean, dragHandleModifier: Modifier) -> Unit,
) {
    LazyColumn(modifier = modifier, state = state.lazyListState) {
        itemsIndexed(items = items, key = { _, item -> key(item) }) { index, item ->
            val currentIndex by rememberUpdatedState(index)
            var measuredHeightPx by remember { mutableFloatStateOf(0f) }
            val isDragging = state.draggingItemIndex == index

            Box(
                modifier = Modifier
                    .animateItem()
                    .zIndex(if (isDragging) 1f else 0f)
                    .onSizeChanged { measuredHeightPx = it.height.toFloat() }
                    .graphicsLayer {
                        translationY = if (isDragging) state.draggingItemOffsetY else 0f
                        shadowElevation = if (isDragging) 8f else 0f
                        scaleX = if (isDragging) 1.02f else 1f
                        scaleY = if (isDragging) 1.02f else 1f
                    }
                    .semantics {
                        customActions = buildList {
                            if (index > 0) {
                                add(CustomAccessibilityAction("Move up") { onMove(index, index - 1); true })
                            }
                            if (index < items.lastIndex) {
                                add(CustomAccessibilityAction("Move down") { onMove(index, index + 1); true })
                            }
                        }
                    },
            ) {
                val dragHandleModifier = Modifier.pointerInput(key(item)) {
                    detectDragGesturesAfterLongPress(
                        onDragStart = { state.onDragStart(currentIndex, measuredHeightPx) },
                        onDrag = { change, dragAmount ->
                            change.consume()
                            state.onDrag(dragAmount.y)
                        },
                        onDragEnd = { state.onDragEnd() },
                        onDragCancel = { state.onDragEnd() },
                    )
                }
                itemContent(item, isDragging, dragHandleModifier)
            }
        }
    }
}
