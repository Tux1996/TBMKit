package com.techbymoe.tbmkit.core.colors

import androidx.compose.ui.graphics.Color

/**
 * The fully-resolved set of semantic colors for one appearance (light or
 * dark). Components must always read colors from here — by consuming
 * [androidx.compose.runtime.staticCompositionLocalOf] via
 * `TBMTheme.colors` — and must never hardcode a [Color] literal.
 */
data class TBMColorScheme(
    val isDark: Boolean,
    val accent: Color,

    val systemBlue: Color,
    val systemGreen: Color,
    val systemRed: Color,
    val systemOrange: Color,
    val systemYellow: Color,
    val systemPurple: Color,
    val systemPink: Color,
    val systemTeal: Color,
    val systemIndigo: Color,
    val systemGray: Color,
    val systemGray2: Color,
    val systemGray3: Color,
    val systemGray4: Color,
    val systemGray5: Color,
    val systemGray6: Color,

    val background: Color,
    val secondaryBackground: Color,
    val tertiaryBackground: Color,
    val groupedBackground: Color,
    val secondaryGroupedBackground: Color,
    val tertiaryGroupedBackground: Color,

    val label: Color,
    val secondaryLabel: Color,
    val tertiaryLabel: Color,
    val quaternaryLabel: Color,
    val placeholderText: Color,

    val separator: Color,
    val opaqueSeparator: Color,

    val systemFill: Color,
    val secondaryFill: Color,
    val tertiaryFill: Color,
    val quaternaryFill: Color,
)

/**
 * Builds the light or dark [TBMColorScheme] from [TBMColor]'s dynamic
 * tokens, substituting [accent] for the default system-blue accent.
 */
fun tbmColorScheme(isDark: Boolean, accent: TBMDynamicColor = TBMColor.SystemBlue): TBMColorScheme {
    fun TBMDynamicColor.r() = resolve(isDark)
    return TBMColorScheme(
        isDark = isDark,
        accent = accent.r(),
        systemBlue = TBMColor.SystemBlue.r(),
        systemGreen = TBMColor.SystemGreen.r(),
        systemRed = TBMColor.SystemRed.r(),
        systemOrange = TBMColor.SystemOrange.r(),
        systemYellow = TBMColor.SystemYellow.r(),
        systemPurple = TBMColor.SystemPurple.r(),
        systemPink = TBMColor.SystemPink.r(),
        systemTeal = TBMColor.SystemTeal.r(),
        systemIndigo = TBMColor.SystemIndigo.r(),
        systemGray = TBMColor.SystemGray.r(),
        systemGray2 = TBMColor.SystemGray2.r(),
        systemGray3 = TBMColor.SystemGray3.r(),
        systemGray4 = TBMColor.SystemGray4.r(),
        systemGray5 = TBMColor.SystemGray5.r(),
        systemGray6 = TBMColor.SystemGray6.r(),
        background = TBMColor.Background.r(),
        secondaryBackground = TBMColor.SecondaryBackground.r(),
        tertiaryBackground = TBMColor.TertiaryBackground.r(),
        groupedBackground = TBMColor.GroupedBackground.r(),
        secondaryGroupedBackground = TBMColor.SecondaryGroupedBackground.r(),
        tertiaryGroupedBackground = TBMColor.TertiaryGroupedBackground.r(),
        label = TBMColor.Label.r(),
        secondaryLabel = TBMColor.SecondaryLabel.r(),
        tertiaryLabel = TBMColor.TertiaryLabel.r(),
        quaternaryLabel = TBMColor.QuaternaryLabel.r(),
        placeholderText = TBMColor.PlaceholderText.r(),
        separator = TBMColor.Separator.r(),
        opaqueSeparator = TBMColor.OpaqueSeparator.r(),
        systemFill = TBMColor.SystemFill.r(),
        secondaryFill = TBMColor.SecondaryFill.r(),
        tertiaryFill = TBMColor.TertiaryFill.r(),
        quaternaryFill = TBMColor.QuaternaryFill.r(),
    )
}

fun tbmLightColorScheme(accent: TBMDynamicColor = TBMColor.SystemBlue): TBMColorScheme =
    tbmColorScheme(isDark = false, accent = accent)

fun tbmDarkColorScheme(accent: TBMDynamicColor = TBMColor.SystemBlue): TBMColorScheme =
    tbmColorScheme(isDark = true, accent = accent)
