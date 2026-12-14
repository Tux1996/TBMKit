package com.techbymoe.tbmkit.containers.reorder

import androidx.compose.foundation.lazy.LazyListState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TBMReorderableListStateTest {

    private fun stateOf(itemCount: Int, onMove: (Int, Int) -> Unit) =
        TBMReorderableListState(
            lazyListState = LazyListState(),
            itemCount = { itemCount },
            onMove = onMove,
        )

    @Test
    fun `dragging down past half the row height swaps with the next row`() {
        val moves = mutableListOf<Pair<Int, Int>>()
        val state = stateOf(5) { from, to -> moves.add(from to to) }
        state.onDragStart(index = 1, itemHeightPx = 100f)

        state.onDrag(60f) // past the 50px midpoint

        assertEquals(listOf(1 to 2), moves)
        assertEquals(2, state.draggingItemIndex)
    }

    @Test
    fun `dragging up past half the row height swaps with the previous row`() {
        val moves = mutableListOf<Pair<Int, Int>>()
        val state = stateOf(5) { from, to -> moves.add(from to to) }
        state.onDragStart(index = 2, itemHeightPx = 100f)

        state.onDrag(-60f)

        assertEquals(listOf(2 to 1), moves)
        assertEquals(1, state.draggingItemIndex)
    }

    @Test
    fun `a single fast drag can swap across multiple rows in one call`() {
        val moves = mutableListOf<Pair<Int, Int>>()
        val state = stateOf(5) { from, to -> moves.add(from to to) }
        state.onDragStart(index = 0, itemHeightPx = 100f)

        state.onDrag(260f) // roughly three row-heights in one delta

        assertEquals(listOf(0 to 1, 1 to 2, 2 to 3), moves)
        assertEquals(3, state.draggingItemIndex)
    }

    @Test
    fun `a drag that stays under half a row height does not swap`() {
        val moves = mutableListOf<Pair<Int, Int>>()
        val state = stateOf(5) { from, to -> moves.add(from to to) }
        state.onDragStart(index = 2, itemHeightPx = 100f)

        state.onDrag(40f)

        assertEquals(emptyList<Pair<Int, Int>>(), moves)
        assertEquals(2, state.draggingItemIndex)
    }

    @Test
    fun `cannot swap past the first or last row`() {
        val moves = mutableListOf<Pair<Int, Int>>()
        val state = stateOf(3) { from, to -> moves.add(from to to) }
        state.onDragStart(index = 0, itemHeightPx = 100f)

        state.onDrag(-1000f) // tries to drag above the first row

        assertEquals(emptyList<Pair<Int, Int>>(), moves)
        assertEquals(0, state.draggingItemIndex)
    }

    @Test
    fun `onDragEnd clears the dragging state`() {
        val state = stateOf(5) { _, _ -> }
        state.onDragStart(index = 1, itemHeightPx = 100f)
        state.onDrag(60f)

        state.onDragEnd()

        assertNull(state.draggingItemIndex)
        assertEquals(0f, state.draggingItemOffsetY)
    }
}
