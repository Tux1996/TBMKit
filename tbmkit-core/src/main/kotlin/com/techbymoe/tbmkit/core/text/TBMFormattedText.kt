package com.techbymoe.tbmkit.core.text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.techbymoe.tbmkit.core.theme.TBMTheme
import java.text.DateFormat
import java.text.NumberFormat
import java.util.Date
import java.util.Locale

/** Mirrors SwiftUI's built-in `FormatStyle`s for `Text(_:format:)` with numbers. */
enum class TBMNumberFormatStyle { Decimal, Percent, Currency }

/**
 * SwiftUI's `Text(value, format: .number/.percent/.currency)` — renders
 * [value] through the platform's real locale-aware [NumberFormat], not a
 * hand-rolled string template, so grouping separators, decimal marks and
 * currency symbols follow the device's locale like they would on iOS.
 */
@Composable
fun TBMFormattedNumber(
    value: Double,
    modifier: Modifier = Modifier,
    style: TBMNumberFormatStyle = TBMNumberFormatStyle.Decimal,
    locale: Locale = Locale.getDefault(),
    textStyle: TextStyle = TBMTheme.typography.body,
    color: Color = Color.Unspecified,
    monospacedDigits: Boolean = true,
) {
    val formatted = remember(value, style, locale) {
        when (style) {
            TBMNumberFormatStyle.Decimal -> NumberFormat.getNumberInstance(locale).format(value)
            TBMNumberFormatStyle.Percent -> NumberFormat.getPercentInstance(locale).format(value)
            TBMNumberFormatStyle.Currency -> NumberFormat.getCurrencyInstance(locale).format(value)
        }
    }
    TBMText(
        text = formatted,
        modifier = modifier,
        style = textStyle,
        color = color,
        monospacedDigits = monospacedDigits,
    )
}

/**
 * SwiftUI's `Text(date, style: .date)` — renders [date] through the
 * platform's real locale-aware [DateFormat].
 */
@Composable
fun TBMFormattedDate(
    date: Date,
    modifier: Modifier = Modifier,
    dateStyle: Int = DateFormat.MEDIUM,
    locale: Locale = Locale.getDefault(),
    textStyle: TextStyle = TBMTheme.typography.body,
    color: Color = Color.Unspecified,
) {
    val formatted = remember(date, dateStyle, locale) {
        DateFormat.getDateInstance(dateStyle, locale).format(date)
    }
    TBMText(text = formatted, modifier = modifier, style = textStyle, color = color)
}
