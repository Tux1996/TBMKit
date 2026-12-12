package com.techbymoe.tbmkit.core.typography

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * The eleven semantic text styles from Apple's Human Interface Guidelines
 * typography scale. Point sizes, weights and default line heights below are
 * HIG's documented iOS 18 reference values; letter spacing is left at the
 * platform default pending visual-comparison tuning (see
 * docs/limitations.md and the parity checklist in section 22 of the spec).
 */
data class TBMTypography(
    val largeTitle: TextStyle,
    val title1: TextStyle,
    val title2: TextStyle,
    val title3: TextStyle,
    val headline: TextStyle,
    val body: TextStyle,
    val callout: TextStyle,
    val subheadline: TextStyle,
    val footnote: TextStyle,
    val caption1: TextStyle,
    val caption2: TextStyle,
)

/**
 * Builds a [TBMTypography] from [fontFamily]. [boldTextEnabled] mirrors
 * iOS's "Bold Text" accessibility setting by stepping every style's weight
 * up a notch; [scale] applies an additional multiplier on top of the
 * system font-scale setting that `.sp` units already honor automatically,
 * for callers (such as the Playground tab) that need finer control than
 * the system setting alone.
 */
fun tbmTypography(
    fontFamily: FontFamily = TBMInterFontFamily,
    boldTextEnabled: Boolean = false,
    scale: Float = 1f,
): TBMTypography {
    fun style(size: Float, lineHeight: Float, weight: FontWeight) = TextStyle(
        fontFamily = fontFamily,
        fontSize = (size * scale).sp,
        lineHeight = (lineHeight * scale).sp,
        fontWeight = if (boldTextEnabled) weight.bumped() else weight,
    )

    return TBMTypography(
        largeTitle = style(34f, 41f, FontWeight.Normal),
        title1 = style(28f, 34f, FontWeight.Normal),
        title2 = style(22f, 28f, FontWeight.Normal),
        title3 = style(20f, 25f, FontWeight.Normal),
        headline = style(17f, 22f, FontWeight.SemiBold),
        body = style(17f, 22f, FontWeight.Normal),
        callout = style(16f, 21f, FontWeight.Normal),
        subheadline = style(15f, 20f, FontWeight.Normal),
        footnote = style(13f, 18f, FontWeight.Normal),
        caption1 = style(12f, 16f, FontWeight.Normal),
        caption2 = style(11f, 13f, FontWeight.Normal),
    )
}

/** Steps a weight up one notch, used to emulate iOS's "Bold Text" setting. */
private fun FontWeight.bumped(): FontWeight = when (this) {
    FontWeight.Normal -> FontWeight.SemiBold
    FontWeight.Medium -> FontWeight.SemiBold
    FontWeight.SemiBold -> FontWeight.Bold
    else -> FontWeight.Black
}

/** Tabular (monospaced) digits, for aligning numbers in columns — timers, prices, counters. */
fun TextStyle.withMonospacedDigits(): TextStyle = copy(
    fontFeatureSettings = "tnum",
)

val LocalTBMTypography = staticCompositionLocalOf { tbmTypography() }
