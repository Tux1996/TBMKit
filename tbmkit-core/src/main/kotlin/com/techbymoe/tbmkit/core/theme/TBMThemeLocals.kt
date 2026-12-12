package com.techbymoe.tbmkit.core.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.techbymoe.tbmkit.core.colors.TBMColor
import com.techbymoe.tbmkit.core.colors.TBMDynamicColor

val LocalTBMDesignStyle = staticCompositionLocalOf { TBMDesignStyle.Classic }
val LocalTBMAccentColor = staticCompositionLocalOf<TBMDynamicColor> { TBMColor.SystemBlue }
val LocalTBMHapticsEnabled = staticCompositionLocalOf { true }
val LocalTBMAnimationsEnabled = staticCompositionLocalOf { true }
