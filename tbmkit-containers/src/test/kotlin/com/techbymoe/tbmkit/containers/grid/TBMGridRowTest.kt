package com.techbymoe.tbmkit.containers.grid

import androidx.compose.runtime.Composable
import org.junit.Assert.assertEquals
import org.junit.Test

class TBMGridRowTest {

    @Test
    fun `collects one cell per call`() {
        val noop: @Composable () -> Unit = {}
        val row = TBMGridRow {
            cell(noop)
            cell(noop)
            cell(noop)
        }
        assertEquals(3, row.size)
    }

    @Test
    fun `an empty block yields no cells`() {
        val row = TBMGridRow { }
        assertEquals(0, row.size)
    }
}
