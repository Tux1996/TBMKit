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
 * Exercises the actual `createOutline` Path construction — this is what
 * caught the original bug: a float-rounding edge case made `cos(π/2)`
 * evaluate as a tiny *negative* number, and raising a negative base to a
 * fractional exponent produced `NaN`, silently making every corner (and so
 * the whole shape) invisible. Runs on Robolectric because the real
 * `androidx.compose.ui.graphics.Path` backing this shape needs a Path
 * implementation, which a plain JVM unit test doesn't have.
 */
@RunWith(RobolectricTestRunner::class)
class TBMContinuousRoundedCornerShapeTest {

    private val density = object : Density {
        override val density = 2f
        override val fontScale = 1f
    }

    @Test
    fun `zero radius produces a plain rectangle outline`() {
        val shape = TBMContinuousRoundedCornerShape(cornerRadius = 0.dp)
        val outline = shape.createOutline(Size(100f, 100f), LayoutDirection.Ltr, density)
        assertTrue(outline is Outline.Rectangle)
    }

    @Test
    fun `positive radius produces a generic path with no NaN in its bounds`() {
        val shape = TBMContinuousRoundedCornerShape(cornerRadius = 20.dp)
        val outline = shape.createOutline(Size(200f, 200f), LayoutDirection.Ltr, density)
        assertTrue(outline is Outline.Generic)

        val bounds = (outline as Outline.Generic).path.getBounds()
        assertFalse("left was NaN", bounds.left.isNaN())
        assertFalse("top was NaN", bounds.top.isNaN())
        assertFalse("right was NaN", bounds.right.isNaN())
        assertFalse("bottom was NaN", bounds.bottom.isNaN())

        // The path must stay within the box it was asked to fill.
        assertTrue(bounds.left >= -0.01f)
        assertTrue(bounds.top >= -0.01f)
        assertTrue(bounds.right <= 200.01f)
        assertTrue(bounds.bottom <= 200.01f)
    }

    @Test
    fun `an oversized radius is clamped to half the shortest side, not left unbounded`() {
        val shape = TBMContinuousRoundedCornerShape(cornerRadius = 1000.dp)
        val outline = shape.createOutline(Size(100f, 60f), LayoutDirection.Ltr, density)
        val bounds = (outline as Outline.Generic).path.getBounds()
        assertFalse(bounds.left.isNaN())
        assertTrue(bounds.right <= 100.01f)
        assertTrue(bounds.bottom <= 60.01f)
    }
}
