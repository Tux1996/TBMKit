package com.techbymoe.tbmkit.navigation.stack

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TBMNavigationStackStateTest {

    private fun stateOf(root: String) = TBMNavigationStackState(root)

    @Test
    fun `starts at the root with nothing to pop`() {
        val state = stateOf("root")
        assertEquals("root", state.current)
        assertFalse(state.canGoBack)
        assertEquals(1, state.depth)
    }

    @Test
    fun `push adds to the top of the stack`() {
        val state = stateOf("root")
        state.push("detail")
        assertEquals("detail", state.current)
        assertTrue(state.canGoBack)
        assertEquals(2, state.depth)
    }

    @Test
    fun `pop returns to the previous screen`() {
        val state = stateOf("root")
        state.push("detail")
        val popped = state.pop()
        assertTrue(popped)
        assertEquals("root", state.current)
        assertFalse(state.canGoBack)
    }

    @Test
    fun `pop at the root does nothing and reports false`() {
        val state = stateOf("root")
        val popped = state.pop()
        assertFalse(popped)
        assertEquals("root", state.current)
    }

    @Test
    fun `popToRoot clears every pushed screen`() {
        val state = stateOf("root")
        state.push("a")
        state.push("b")
        state.push("c")
        state.popToRoot()
        assertEquals("root", state.current)
        assertEquals(1, state.depth)
    }
}
