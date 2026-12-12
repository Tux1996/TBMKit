package com.techbymoe.tbmkit.controls.datetime

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.controls.wheel.TBMWheelPicker
import com.techbymoe.tbmkit.core.text.TBMText
import java.time.LocalDate
import java.time.Month
import java.time.YearMonth
import java.time.format.TextStyle as JavaTextStyle
import java.util.Locale

/**
 * SwiftUI's wheel-style `DatePicker` — three synchronized
 * [TBMWheelPicker]s (month, day, year). Changing the month or year clamps
 * the day wheel to that month's real length (so scrolling to February
 * never leaves a date sitting on the 30th), matching `Calendar`'s own
 * clamping behavior rather than allowing an invalid date to exist.
 */
@Composable
fun TBMDatePicker(
    date: LocalDate,
    onDateChange: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
    yearRange: IntRange = 1900..2100,
) {
    val months = remember { Month.values().toList() }
    val days = remember(date.month, date.year) { (1..date.lengthOfMonth()).toList() }
    val years = remember(yearRange) { yearRange.toList() }

    Row(modifier = modifier.fillMaxWidth()) {
        TBMWheelPicker(
            items = months,
            selectedIndex = date.monthValue - 1,
            onSelectedIndexChange = { index ->
                val newMonth = months[index]
                val clampedDay = date.dayOfMonth.coerceAtMost(YearMonth.of(date.year, newMonth).lengthOfMonth())
                onDateChange(date.withMonth(newMonth.value).withDayOfMonth(clampedDay))
            },
            modifier = Modifier.weight(2f),
        ) { month -> TBMText(text = month.getDisplayName(JavaTextStyle.FULL, Locale.getDefault())) }

        TBMWheelPicker(
            items = days,
            selectedIndex = date.dayOfMonth - 1,
            onSelectedIndexChange = { index -> onDateChange(date.withDayOfMonth(days[index])) },
            modifier = Modifier.weight(1f),
        ) { day -> TBMText(text = day.toString(), monospacedDigits = true) }

        TBMWheelPicker(
            items = years,
            selectedIndex = years.indexOf(date.year).coerceAtLeast(0),
            onSelectedIndexChange = { index ->
                val newYear = years[index]
                val clampedDay = date.dayOfMonth.coerceAtMost(YearMonth.of(newYear, date.month).lengthOfMonth())
                onDateChange(date.withYear(newYear).withDayOfMonth(clampedDay))
            },
            modifier = Modifier.weight(1.5f),
        ) { year -> TBMText(text = year.toString(), monospacedDigits = true) }
    }
}
