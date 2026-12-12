package com.techbymoe.tbmkit.controls.button

import androidx.compose.ui.graphics.Color
import com.techbymoe.tbmkit.core.colors.tbmLightColorScheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class TBMButtonVisualsTest {

    private val colors = tbmLightColorScheme()

    @Test
    fun `bordered and automatic share the same subtle-fill visuals`() {
        val bordered = tbmButtonVisuals(TBMButtonStyle.Bordered, colors)
        val automatic = tbmButtonVisuals(TBMButtonStyle.Automatic, colors)
        assertEquals(bordered, automatic)
        assertEquals(colors.systemFill, bordered.background)
        assertEquals(colors.accent, bordered.content)
    }

    @Test
    fun `plain and borderless render with a transparent background`() {
        assertEquals(Color.Transparent, tbmButtonVisuals(TBMButtonStyle.Plain, colors).background)
        assertEquals(Color.Transparent, tbmButtonVisuals(TBMButtonStyle.Borderless, colors).background)
    }

    @Test
    fun `bordered prominent fills with the accent color and white content`() {
        val visuals = tbmButtonVisuals(TBMButtonStyle.BorderedProminent, colors)
        assertEquals(colors.accent, visuals.background)
        assertEquals(Color.White, visuals.content)
    }

    @Test
    fun `destructive uses system red, not the accent color`() {
        val visuals = tbmButtonVisuals(TBMButtonStyle.Destructive, colors)
        assertEquals(colors.systemRed, visuals.content)
        assertNotEquals(colors.accent, visuals.content)
    }

    @Test
    fun `tinted keeps the accent as its content color over a translucent fill`() {
        val visuals = tbmButtonVisuals(TBMButtonStyle.Tinted, colors)
        assertEquals(colors.accent, visuals.content)
        assertEquals(0.15f, visuals.background.alpha, 0.001f)
    }

    @Test
    fun `glass styles stay translucent`() {
        val glass = tbmButtonVisuals(TBMButtonStyle.Glass, colors)
        val glassProminent = tbmButtonVisuals(TBMButtonStyle.GlassProminent, colors)
        assert(glass.background.alpha < 1f)
        assert(glassProminent.background.alpha < 1f)
    }
}
