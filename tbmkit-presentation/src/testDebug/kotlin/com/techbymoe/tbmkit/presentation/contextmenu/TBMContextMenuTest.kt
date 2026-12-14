package com.techbymoe.tbmkit.presentation.contextmenu

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import com.techbymoe.tbmkit.controls.menu.TBMMenuItem
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Part of Phase 8's accessibility sweep: the only trigger was a raw
 * `detectTapGestures(onLongPress = ...)`, which TalkBack's
 * explore-by-touch model doesn't pass through as a real long-press, so
 * the menu had no discoverable path for a screen-reader user at all. This
 * directly exercises the real `onLongClick` semantics action the fix
 * adds — not just that the original touch gesture still works.
 */
@RunWith(RobolectricTestRunner::class)
class TBMContextMenuTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun exposesAnOnLongClickActionThatActuallyOpensTheMenu() {
        composeRule.setContent {
            TBMTheme {
                TBMContextMenu(items = listOf(TBMMenuItem(label = "Delete") {})) {
                    TBMText("Row content")
                }
            }
        }

        val root = composeRule.onRoot().fetchSemanticsNode()
        val node = root.findWithLongClick()
        assertNotNull("Expected TBMContextMenu's content wrapper to expose an onLongClick semantics action", node)

        node!!.config.getOrNull(SemanticsActions.OnLongClick)!!.action?.invoke()

        composeRule.onNodeWithText("Delete").assertExists()
    }
}

private fun SemanticsNode.findWithLongClick(): SemanticsNode? {
    if (config.getOrNull(SemanticsActions.OnLongClick) != null) return this
    children.forEach { child -> child.findWithLongClick()?.let { return it } }
    return null
}
