package com.techbymoe.tbmkit.core.colors

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TBMColorSchemeTest {

    @Test
    fun `light scheme reports isDark false and dark scheme reports true`() {
        assertEquals(false, tbmLightColorScheme().isDark)
        assertEquals(true, tbmDarkColorScheme().isDark)
    }

    @Test
    fun `light and dark background are inverted black and white`() {
        val light = tbmLightColorScheme()
        val dark = tbmDarkColorScheme()
        assertEquals(TBMColor.Background.light, light.background)
        assertEquals(TBMColor.Background.dark, dark.background)
        assertNotEquals(light.background, dark.background)
    }

    @Test
    fun `accent defaults to system blue for the resolved appearance`() {
        val light = tbmLightColorScheme()
        val dark = tbmDarkColorScheme()
        assertEquals(TBMColor.SystemBlue.light, light.accent)
        assertEquals(TBMColor.SystemBlue.dark, dark.accent)
    }

    @Test
    fun `a custom accent color overrides the default without touching other tokens`() {
        val scheme = tbmColorScheme(isDark = false, accent = TBMColor.SystemPurple)
        assertEquals(TBMColor.SystemPurple.light, scheme.accent)
        assertEquals(TBMColor.SystemBlue.light, scheme.systemBlue)
    }

    @Test
    fun `label is fully opaque while secondary and tertiary step down in alpha`() {
        val scheme = tbmLightColorScheme()
        assertEquals(1f, scheme.label.alpha)
        assertTrue(scheme.secondaryLabel.alpha < scheme.label.alpha)
        assertTrue(scheme.tertiaryLabel.alpha < scheme.secondaryLabel.alpha)
        assertTrue(scheme.quaternaryLabel.alpha < scheme.tertiaryLabel.alpha)
    }

    @Test
    fun `system gray is identical in light and dark per the HIG reference table`() {
        assertEquals(TBMColor.SystemGray.light, TBMColor.SystemGray.dark)
    }
}
