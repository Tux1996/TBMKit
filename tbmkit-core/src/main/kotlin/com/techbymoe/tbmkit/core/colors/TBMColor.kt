package com.techbymoe.tbmkit.core.colors

import androidx.compose.ui.graphics.Color

/**
 * A color that resolves to one value in light appearance and another in dark
 * appearance, mirroring the dynamic `UIColor`/SwiftUI `Color` tokens iOS
 * exposes. [resolve] is normally called indirectly through [TBMColorScheme];
 * reach for it directly only when a [TBMDynamicColor] is used outside a
 * `TBMTheme` (for example as a default parameter value).
 */
data class TBMDynamicColor(
    val light: Color,
    val dark: Color,
) {
    fun resolve(isDark: Boolean): Color = if (isDark) dark else light
}

/**
 * The iOS-inspired system color palette. Values are the public reference
 * colors from Apple's Human Interface Guidelines for iOS 18. They are
 * starting points, not a guarantee of parity with every iOS version — see
 * the component parity checklist (section 22 of the TBMKit spec) for the
 * visual-comparison process that refines them over time.
 */
object TBMColor {
    val SystemBlue = TBMDynamicColor(Color(0xFF007AFF), Color(0xFF0A84FF))
    val SystemGreen = TBMDynamicColor(Color(0xFF34C759), Color(0xFF30D158))
    val SystemRed = TBMDynamicColor(Color(0xFFFF3B30), Color(0xFFFF453A))
    val SystemOrange = TBMDynamicColor(Color(0xFFFF9500), Color(0xFFFF9F0A))
    val SystemYellow = TBMDynamicColor(Color(0xFFFFCC00), Color(0xFFFFD60A))
    val SystemPurple = TBMDynamicColor(Color(0xFFAF52DE), Color(0xFFBF5AF2))
    val SystemPink = TBMDynamicColor(Color(0xFFFF2D55), Color(0xFFFF375F))
    val SystemTeal = TBMDynamicColor(Color(0xFF30B0C7), Color(0xFF40C8E0))
    val SystemIndigo = TBMDynamicColor(Color(0xFF5856D6), Color(0xFF5E5CE6))

    val SystemGray = TBMDynamicColor(Color(0xFF8E8E93), Color(0xFF8E8E93))
    val SystemGray2 = TBMDynamicColor(Color(0xFFAEAEB2), Color(0xFF636366))
    val SystemGray3 = TBMDynamicColor(Color(0xFFC7C7CC), Color(0xFF48484A))
    val SystemGray4 = TBMDynamicColor(Color(0xFFD1D1D6), Color(0xFF3A3A3C))
    val SystemGray5 = TBMDynamicColor(Color(0xFFE5E5EA), Color(0xFF2C2C2E))
    val SystemGray6 = TBMDynamicColor(Color(0xFFF2F2F7), Color(0xFF1C1C1E))

    val Background = TBMDynamicColor(Color(0xFFFFFFFF), Color(0xFF000000))
    val SecondaryBackground = TBMDynamicColor(Color(0xFFF2F2F7), Color(0xFF1C1C1E))
    val TertiaryBackground = TBMDynamicColor(Color(0xFFFFFFFF), Color(0xFF2C2C2E))

    val GroupedBackground = TBMDynamicColor(Color(0xFFF2F2F7), Color(0xFF000000))
    val SecondaryGroupedBackground = TBMDynamicColor(Color(0xFFFFFFFF), Color(0xFF1C1C1E))
    val TertiaryGroupedBackground = TBMDynamicColor(Color(0xFFF2F2F7), Color(0xFF2C2C2E))

    // Labels are alpha-blended black/white, matching UIKit's documented
    // approach rather than solid colors, so they still read correctly over
    // a tinted or translucent background.
    val Label = TBMDynamicColor(Color.Black, Color.White)
    val SecondaryLabel = TBMDynamicColor(Color.Black.copy(alpha = 0.60f), Color.White.copy(alpha = 0.60f))
    val TertiaryLabel = TBMDynamicColor(Color.Black.copy(alpha = 0.30f), Color.White.copy(alpha = 0.30f))
    val QuaternaryLabel = TBMDynamicColor(Color.Black.copy(alpha = 0.18f), Color.White.copy(alpha = 0.16f))
    val PlaceholderText = TBMDynamicColor(Color.Black.copy(alpha = 0.30f), Color.White.copy(alpha = 0.30f))

    val Separator = TBMDynamicColor(Color(0xFF3C3C43).copy(alpha = 0.29f), Color(0xFF545458).copy(alpha = 0.65f))
    val OpaqueSeparator = TBMDynamicColor(Color(0xFFC6C6C8), Color(0xFF38383A))

    val SystemFill = TBMDynamicColor(Color(0xFF787880).copy(alpha = 0.20f), Color(0xFF787880).copy(alpha = 0.36f))
    val SecondaryFill = TBMDynamicColor(Color(0xFF787880).copy(alpha = 0.16f), Color(0xFF787880).copy(alpha = 0.32f))
    val TertiaryFill = TBMDynamicColor(Color(0xFF767680).copy(alpha = 0.12f), Color(0xFF767680).copy(alpha = 0.24f))
    val QuaternaryFill = TBMDynamicColor(Color(0xFF747480).copy(alpha = 0.08f), Color(0xFF747480).copy(alpha = 0.18f))
}
