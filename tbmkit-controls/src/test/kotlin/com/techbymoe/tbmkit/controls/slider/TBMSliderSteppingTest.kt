package com.techbymoe.tbmkit.controls.slider

import org.junit.Assert.assertEquals
import org.junit.Test

class TBMSliderSteppingTest {

    @Test
    fun `fraction maps linearly across the range with no steps`() {
        assertEquals(0f, tbmSliderFractionToValue(0f, 0f..100f, steps = 0), 0.001f)
        assertEquals(50f, tbmSliderFractionToValue(0.5f, 0f..100f, steps = 0), 0.001f)
        assertEquals(100f, tbmSliderFractionToValue(1f, 0f..100f, steps = 0), 0.001f)
    }

    @Test
    fun `fraction is clamped into range even outside 0 to 1`() {
        assertEquals(0f, tbmSliderFractionToValue(-5f, 0f..100f, steps = 0), 0.001f)
        assertEquals(100f, tbmSliderFractionToValue(5f, 0f..100f, steps = 0), 0.001f)
    }

    @Test
    fun `positive steps quantize the value into that many even increments`() {
        // 3 steps across 0..100 => increments of 25 (0, 25, 50, 75, 100).
        assertEquals(0f, tbmSliderFractionToValue(0.05f, 0f..100f, steps = 3), 0.001f)
        assertEquals(25f, tbmSliderFractionToValue(0.2f, 0f..100f, steps = 3), 0.001f)
        assertEquals(50f, tbmSliderFractionToValue(0.5f, 0f..100f, steps = 3), 0.001f)
        assertEquals(100f, tbmSliderFractionToValue(0.97f, 0f..100f, steps = 3), 0.001f)
    }

    @Test
    fun `works over an offset non-zero-based range`() {
        assertEquals(20f, tbmSliderFractionToValue(0f, 20f..80f, steps = 0), 0.001f)
        assertEquals(80f, tbmSliderFractionToValue(1f, 20f..80f, steps = 0), 0.001f)
        assertEquals(50f, tbmSliderFractionToValue(0.5f, 20f..80f, steps = 0), 0.001f)
    }
}
