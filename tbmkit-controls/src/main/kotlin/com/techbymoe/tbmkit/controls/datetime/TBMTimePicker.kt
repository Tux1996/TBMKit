package com.techbymoe.tbmkit.controls.datetime

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.controls.wheel.TBMWheelPicker
import com.techbymoe.tbmkit.core.text.TBMText
import java.time.LocalTime

/**
 * SwiftUI's wheel-style `DatePicker(.hourAndMinute)` — hour/minute wheels,
 * plus an AM/PM wheel unless [is24Hour].
 */
@Composable
fun TBMTimePicker(
    time: LocalTime,
    onTimeChange: (LocalTime) -> Unit,
    modifier: Modifier = Modifier,
    is24Hour: Boolean = false,
) {
    val minutes = remember { (0..59).toList() }

    if (is24Hour) {
        val hours = remember { (0..23).toList() }
        Row(modifier = modifier.fillMaxWidth()) {
            TBMWheelPicker(
                items = hours,
                selectedIndex = time.hour,
                onSelectedIndexChange = { onTimeChange(time.withHour(hours[it])) },
                modifier = Modifier.weight(1f),
            ) { hour -> TBMText(text = "%02d".format(hour), monospacedDigits = true) }
            TBMWheelPicker(
                items = minutes,
                selectedIndex = time.minute,
                onSelectedIndexChange = { onTimeChange(time.withMinute(minutes[it])) },
                modifier = Modifier.weight(1f),
            ) { minute -> TBMText(text = "%02d".format(minute), monospacedDigits = true) }
        }
    } else {
        val hours12 = remember { (1..12).toList() }
        val amPm = remember { listOf("AM", "PM") }
        val hour12Value = (time.hour % 12).let { if (it == 0) 12 else it }
        val isPm = time.hour >= 12

        Row(modifier = modifier.fillMaxWidth()) {
            TBMWheelPicker(
                items = hours12,
                selectedIndex = hour12Value - 1,
                onSelectedIndexChange = { index -> onTimeChange(time.withHour(tbmTo24Hour(hours12[index], isPm))) },
                modifier = Modifier.weight(1f),
            ) { hour -> TBMText(text = hour.toString(), monospacedDigits = true) }
            TBMWheelPicker(
                items = minutes,
                selectedIndex = time.minute,
                onSelectedIndexChange = { onTimeChange(time.withMinute(minutes[it])) },
                modifier = Modifier.weight(1f),
            ) { minute -> TBMText(text = "%02d".format(minute), monospacedDigits = true) }
            TBMWheelPicker(
                items = amPm,
                selectedIndex = if (isPm) 1 else 0,
                onSelectedIndexChange = { index -> onTimeChange(time.withHour(tbmTo24Hour(hour12Value, index == 1))) },
                modifier = Modifier.weight(1f),
            ) { meridiem -> TBMText(text = meridiem) }
        }
    }
}

internal fun tbmTo24Hour(hour12: Int, isPm: Boolean): Int {
    val h = hour12 % 12
    return if (isPm) h + 12 else h
}
