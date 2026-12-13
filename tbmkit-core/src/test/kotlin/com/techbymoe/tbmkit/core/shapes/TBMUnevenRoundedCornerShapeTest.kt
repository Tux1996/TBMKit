package com.techbymoe.tbmkit.core.shapes

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/**
 * Per-corner analogue of [TBMContinuousRoundedCornerShapeTest]: same
 * NaN-at-zero-radius pitfall, but here each corner carries its own radius,
 * so a zero radius on just one corner must not degrade the others.
 */
@RunWith(RobolectricTestRunner::class)
class TBMUnevenRoundedCornerShapeTest {

    private val density = object : Density {
        override val density = 2f
        override val fontScale = 1f
    }

    @Test
    fun `all corners zero produces a plain rectangle outline`() {
        val shape = TBMUnevenRoundedCornerShape(0.dp, 0.dp, 0.dp, 0.dp)
        val outline = shape.createOutline(Size(100f, 100f), LayoutDirection.Ltr, density)
        assertTrue(outline is Outline.Rectangle)
    }

    @Test
    fun `only top corners rounded produces a generic path with no NaN and stays in bounds`() {
        val shape = TBMUnevenRoundedCornerShape(
            topLeading = 20.dp,
            topTrailing = 20.dp,
            bottomLeading = 0.dp,
            bottomTrailing = 0.dp,
        )
        val outline = shape.createOutline(Size(300f, 500f), LayoutDirection.Ltr, density)
        assertTrue(outline is Outline.Generic)

        val bounds = (outline as Outline.Generic).path.getBounds()
        assertFalse(bounds.left.isNaN())
        assertFalse(bounds.top.isNaN())
        assertFalse(bounds.right.isNaN())
        assertFalse(bounds.bottom.isNaN())
        assertTrue(bounds.left >= -0.01f)
        assertTrue(bounds.top >= -0.01f)
        assertTrue(bounds.right <= 300.01f)
        assertTrue(bounds.bottom <= 500.01f)
    }

    @Test
    fun `four different radii all produce finite, in-bounds geometry`() {
        val shape = TBMUnevenRoundedCornerShape(
            topLeading = 4.dp,
            topTrailing = 40.dp,
            bottomLeading = 16.dp,
            bottomTrailing = 0.dp,
        )
        val outline = shape.createOutline(Size(200f, 200f), LayoutDirection.Ltr, density)
        val bounds = (outline as Outline.Generic).path.getBounds()
        assertFalse(bounds.left.isNaN())
        assertFalse(bounds.right.isNaN())
        assertTrue(bounds.right <= 200.01f)
        assertTrue(bounds.bottom <= 200.01f)
    }

    @Test
    fun `an oversized radius is clamped, not left unbounded`() {
        val shape = TBMUnevenRoundedCornerShape(1000.dp, 1000.dp, 1000.dp, 1000.dp)
        val outline = shape.createOutline(Size(100f, 60f), LayoutDirection.Ltr, density)
        val bounds = (outline as Outline.Generic).path.getBounds()
        assertFalse(bounds.left.isNaN())
        assertTrue(bounds.right <= 100.01f)
        assertTrue(bounds.bottom <= 60.01f)
    }
}
