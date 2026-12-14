package com.techbymoe.tbmkit.containers.reorder

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Part of Phase 8's accessibility sweep: long-press-then-drag has no
 * TalkBack equivalent, the same gap this library's own audit found and
 * fixed in TBMSwipeActions, so every row also exposes real "Move up"/
 * "Move down" custom accessibility actions that call onMove directly —
 * verified here since uiautomator dump can't see a node's customActions
 * on its own.
 */
@RunWith(RobolectricTestRunner::class)
class TBMReorderableListTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun exposesMoveUpAndMoveDownAsCustomAccessibilityActionsPerRow() {
        val moves = mutableListOf<Pair<Int, Int>>()
        val items = listOf("Alpha", "Bravo", "Charlie")
        composeRule.setContent {
            TBMTheme {
                TBMReorderableList(
                    items = items,
                    key = { it },
                    onMove = { from, to -> moves.add(from to to) },
                ) { item, _, dragHandleModifier ->
                    TBMText(item, modifier = dragHandleModifier)
                }
            }
        }

        val root = composeRule.onRoot().fetchSemanticsNode()
        val rows = root.collectWithCustomActions()
        assertEquals(3, rows.size)

        // First row: only "Move down" — nothing above it to move up to.
        assertEquals(
            listOf("Move down"),
            rows[0].config.getOrNull(SemanticsActions.CustomActions)!!.map { it.label },
        )
        // Middle row: both directions are available.
        assertEquals(
            listOf("Move up", "Move down"),
            rows[1].config.getOrNull(SemanticsActions.CustomActions)!!.map { it.label },
        )
        // Last row: only "Move up".
        assertEquals(
            listOf("Move up"),
            rows[2].config.getOrNull(SemanticsActions.CustomActions)!!.map { it.label },
        )

        val middleRowMoveUp = rows[1].config.getOrNull(SemanticsActions.CustomActions)!!.first { it.label == "Move up" }
        middleRowMoveUp.action.invoke()
        assertTrue("Expected the middle row's Move up action to call onMove(1, 0)", moves.contains(1 to 0))
    }
}

private fun SemanticsNode.collectWithCustomActions(): List<SemanticsNode> {
    val result = mutableListOf<SemanticsNode>()
    if (config.getOrNull(SemanticsActions.CustomActions)?.isNotEmpty() == true) result.add(this)
    children.forEach { result.addAll(it.collectWithCustomActions()) }
    return result
}
