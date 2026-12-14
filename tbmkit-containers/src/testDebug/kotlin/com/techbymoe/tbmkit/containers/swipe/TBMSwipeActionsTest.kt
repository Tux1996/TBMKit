package com.techbymoe.tbmkit.containers.swipe

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Part of Phase 8's accessibility sweep: the revealed action buttons were
 * already properly labeled, but TalkBack intercepts horizontal swipes for
 * its own navigation, so a screen-reader user could never perform the
 * reveal gesture to reach them at all. This directly exercises the
 * alternate `customActions` path the fix adds, which `uiautomator dump`
 * can't see on its own.
 */
@RunWith(RobolectricTestRunner::class)
class TBMSwipeActionsTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun exposesTrailingActionsAsCustomAccessibilityActionsReachableWithoutTheSwipe() {
        var deleted = false
        composeRule.setContent {
            TBMTheme {
                TBMSwipeActions(
                    trailingActions = listOf(
                        TBMSwipeAction("Delete", Color.Red) { deleted = true },
                    ),
                ) {
                    TBMText("Row content")
                }
            }
        }

        val root = composeRule.onRoot().fetchSemanticsNode()
        val node = root.findWithCustomActions()
        assertNotNull("Expected TBMSwipeActions' content to expose its trailing actions as custom accessibility actions", node)

        val customActions = node!!.config.getOrNull(SemanticsActions.CustomActions)!!
        assertEquals(listOf("Delete"), customActions.map { it.label })

        customActions.first().action.invoke()
        assertTrue("Expected invoking the custom action to fire the same callback the revealed button would", deleted)
    }
}

private fun SemanticsNode.findWithCustomActions(): SemanticsNode? {
    if (config.getOrNull(SemanticsActions.CustomActions)?.isNotEmpty() == true) return this
    children.forEach { child -> child.findWithCustomActions()?.let { return it } }
    return null
}
