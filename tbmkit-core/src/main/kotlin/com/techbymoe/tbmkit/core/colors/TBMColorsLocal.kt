package com.techbymoe.tbmkit.core.colors

import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Distributes the current [TBMColorScheme] down the composition. Provided
 * by `TBMTheme`; every component reads it through `TBMTheme.colors` rather
 * than consuming this local directly.
 */
val LocalTBMColorScheme = staticCompositionLocalOf { tbmLightColorScheme() }
