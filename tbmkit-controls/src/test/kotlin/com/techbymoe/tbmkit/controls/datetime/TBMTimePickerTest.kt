package com.techbymoe.tbmkit.controls.datetime

import org.junit.Assert.assertEquals
import org.junit.Test

class TBMTimePickerTest {

    @Test
    fun `12am maps to hour 0`() {
        assertEquals(0, tbmTo24Hour(hour12 = 12, isPm = false))
    }

    @Test
    fun `12pm maps to hour 12 (noon)`() {
        assertEquals(12, tbmTo24Hour(hour12 = 12, isPm = true))
    }

    @Test
    fun `morning hours map directly`() {
        assertEquals(1, tbmTo24Hour(hour12 = 1, isPm = false))
        assertEquals(11, tbmTo24Hour(hour12 = 11, isPm = false))
    }

    @Test
    fun `afternoon hours add twelve`() {
        assertEquals(13, tbmTo24Hour(hour12 = 1, isPm = true))
        assertEquals(23, tbmTo24Hour(hour12 = 11, isPm = true))
    }
}
