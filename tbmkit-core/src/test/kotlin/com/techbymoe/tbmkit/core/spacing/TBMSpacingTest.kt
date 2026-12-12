package com.techbymoe.tbmkit.core.spacing

import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TBMSpacingTest {

    @Test
    fun `default scale matches the documented reference values`() {
        val spacing = TBMSpacing()
        assertEquals(2.dp, spacing.xxs)
        assertEquals(4.dp, spacing.xs)
        assertEquals(8.dp, spacing.sm)
        assertEquals(12.dp, spacing.md)
        assertEquals(16.dp, spacing.lg)
        assertEquals(20.dp, spacing.xl)
        assertEquals(24.dp, spacing.xxl)
        assertEquals(32.dp, spacing.xxxl)
    }

    @Test
    fun `scale is strictly increasing`() {
        val s = TBMSpacing()
        val ordered = listOf(s.xxs, s.xs, s.sm, s.md, s.lg, s.xl, s.xxl, s.xxxl)
        for (i in 1 until ordered.size) {
            assertTrue("${ordered[i - 1]} should be < ${ordered[i]}", ordered[i - 1] < ordered[i])
        }
    }
}
