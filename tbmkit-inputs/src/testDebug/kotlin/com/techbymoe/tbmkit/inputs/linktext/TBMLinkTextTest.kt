package com.techbymoe.tbmkit.inputs.linktext

import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.techbymoe.tbmkit.core.theme.TBMTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Part of Phase 8's accessibility sweep: before the fix, `TBMLinkText`
 * exposed *no* semantics at all — its hit-testing is a raw tap-position
 * lookup with no accessible equivalent, so a screen-reader user couldn't
 * discover or reach a link in the text. This directly exercises the real
 * custom-actions semantics the fix adds — `adb shell uiautomator dump`
 * can't see a node's custom action list, only a live TalkBack session or
 * Compose's own testing API (used here) can confirm it.
 */
@RunWith(RobolectricTestRunner::class)
class TBMLinkTextTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun exposesEachLinkAsACustomAccessibilityActionAndInvokingOneFiresItsCallback() {
        var tapped = "—"
        composeRule.setContent {
            TBMTheme {
                TBMLinkText(
                    text = "By continuing, you agree to the Terms and Privacy Policy.",
                    links = mapOf(
                        "Terms" to { tapped = "Terms" },
                        "Privacy Policy" to { tapped = "Privacy Policy" },
                    ),
                )
            }
        }

        val root = composeRule.onRoot().fetchSemanticsNode()
        val node = root.findWithCustomActions()
        assertNotNull("Expected TBMLinkText to expose custom accessibility actions for its links", node)

        val customActions = node!!.config.getOrNull(SemanticsActions.CustomActions)!!
        assertEquals(setOf("Terms", "Privacy Policy"), customActions.map { it.label }.toSet())

        // Invoke through the semantics action itself — the way TalkBack
        // would — not the raw tap-position pointerInput this fix exists
        // specifically because that path has no accessible equivalent.
        customActions.first { it.label == "Terms" }.action.invoke()
        assertEquals("Terms", tapped)
    }
}

private fun SemanticsNode.findWithCustomActions(): SemanticsNode? {
    if (config.getOrNull(SemanticsActions.CustomActions)?.isNotEmpty() == true) return this
    children.forEach { child -> child.findWithCustomActions()?.let { return it } }
    return null
}
