package com.techbymoe.tbmkit.controls.datetime

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.theme.TBMTheme
import java.time.LocalDateTime

/** Combines [TBMDatePicker] and [TBMTimePicker] into one value, SwiftUI's `DatePicker(.dateAndTime)`. */
@Composable
fun TBMDateTimePicker(
    dateTime: LocalDateTime,
    onDateTimeChange: (LocalDateTime) -> Unit,
    modifier: Modifier = Modifier,
    is24Hour: Boolean = false,
    yearRange: IntRange = 1900..2100,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
        TBMDatePicker(
            date = dateTime.toLocalDate(),
            onDateChange = { onDateTimeChange(LocalDateTime.of(it, dateTime.toLocalTime())) },
            yearRange = yearRange,
        )
        TBMTimePicker(
            time = dateTime.toLocalTime(),
            onTimeChange = { onDateTimeChange(LocalDateTime.of(dateTime.toLocalDate(), it)) },
            is24Hour = is24Hour,
        )
    }
}
