package com.techbymoe.tbmkit.core.typography

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.techbymoe.tbmkit.core.R

/**
 * TBMKit's default typeface: Inter (SIL Open Font License 1.1), chosen as a
 * legally distributable stand-in for San Francisco. Both are grotesque,
 * humanist sans-serifs with similar x-height and spacing, but this is not a
 * claim of pixel-perfect metric parity with SF Pro — see
 * docs/limitations.md. The license text ships at
 * `assets/licenses/inter_OFL.txt`.
 *
 * Override [LocalTBMFontFamily] to supply a different family — including a
 * properly licensed SF Pro build, where one is available to the app.
 */
val TBMInterFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
)

/** The font family every [TBMTypography] style is built from, unless overridden. */
val LocalTBMFontFamily = staticCompositionLocalOf { TBMInterFontFamily }
