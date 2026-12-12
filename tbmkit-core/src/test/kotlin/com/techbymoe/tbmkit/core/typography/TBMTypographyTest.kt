package com.techbymoe.tbmkit.core.typography

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.junit.Assert.assertEquals
import org.junit.Test

class TBMTypographyTest {

    @Test
    fun `reference sizes match the HIG typography scale`() {
        val t = tbmTypography()
        assertEquals(34.sp, t.largeTitle.fontSize)
        assertEquals(28.sp, t.title1.fontSize)
        assertEquals(22.sp, t.title2.fontSize)
        assertEquals(20.sp, t.title3.fontSize)
        assertEquals(17.sp, t.headline.fontSize)
        assertEquals(17.sp, t.body.fontSize)
        assertEquals(16.sp, t.callout.fontSize)
        assertEquals(15.sp, t.subheadline.fontSize)
        assertEquals(13.sp, t.footnote.fontSize)
        assertEquals(12.sp, t.caption1.fontSize)
        assertEquals(11.sp, t.caption2.fontSize)
    }

    @Test
    fun `only headline is semibold by default, the rest are regular`() {
        val t = tbmTypography()
        assertEquals(FontWeight.SemiBold, t.headline.fontWeight)
        assertEquals(FontWeight.Normal, t.body.fontWeight)
        assertEquals(FontWeight.Normal, t.largeTitle.fontWeight)
        assertEquals(FontWeight.Normal, t.caption2.fontWeight)
    }

    @Test
    fun `bold text accessibility setting steps every weight up a notch`() {
        val t = tbmTypography(boldTextEnabled = true)
        assertEquals(FontWeight.SemiBold, t.body.fontWeight)
        assertEquals(FontWeight.Bold, t.headline.fontWeight)
    }

    @Test
    fun `scale multiplies both font size and line height together`() {
        val t = tbmTypography(scale = 2f)
        assertEquals(34.sp, t.body.fontSize)
        assertEquals(44.sp, t.body.lineHeight)
    }

    @Test
    fun `monospaced digits sets tabular figure feature settings`() {
        val style = tbmTypography().body.withMonospacedDigits()
        assertEquals("tnum", style.fontFeatureSettings)
    }
}
