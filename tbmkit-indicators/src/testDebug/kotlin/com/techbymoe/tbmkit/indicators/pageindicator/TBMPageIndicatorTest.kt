package com.techbymoe.tbmkit.indicators.pageindicator

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import com.techbymoe.tbmkit.core.theme.TBMTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Part of Phase 8's accessibility sweep: before the fix, each dot was a
 * bare `clickable` with no content description and no selected-state
 * signal at all — this directly exercises the real semantics tree
 * (Compose's own testing API, not a screenshot) rather than leaving the
 * fix only manually checked via `uiautomator dump`.
 */
@RunWith(RobolectricTestRunner::class)
class TBMPageIndicatorTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun dotsReportDistinctLabelsAndSelectedStateMovesOnTap() {
        val currentPage = mutableStateOf(0)
        composeRule.setContent {
            TBMTheme {
                TBMPageIndicator(
                    pageCount = 3,
                    currentPage = currentPage.value,
                    onPageSelected = { currentPage.value = it },
                )
            }
        }

        composeRule.onNodeWithContentDescription("Page 1 of 3").assertIsSelected()
        composeRule.onNodeWithContentDescription("Page 2 of 3").assertIsNotSelected()
        composeRule.onNodeWithContentDescription("Page 3 of 3").assertIsNotSelected()

        composeRule.onNodeWithContentDescription("Page 2 of 3").performClick()

        composeRule.onNodeWithContentDescription("Page 2 of 3").assertIsSelected()
        composeRule.onNodeWithContentDescription("Page 1 of 3").assertIsNotSelected()
    }
}
