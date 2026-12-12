package com.techbymoe.tbmkit.core.spacing

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * The spacing scale used for padding, gaps and margins across TBMKit,
 * modeled on the 4pt-aligned rhythm visible throughout iOS system UI (list
 * row insets, form section spacing, toolbar padding).
 */
data class TBMSpacing(
    /** 2dp — hairline-adjacent gaps. */
    val xxs: Dp = 2.dp,
    /** 4dp — tightest common gap, e.g. icon-to-label. */
    val xs: Dp = 4.dp,
    /** 8dp — compact control internal padding. */
    val sm: Dp = 8.dp,
    /** 12dp — default gap between related controls. */
    val md: Dp = 12.dp,
    /** 16dp — standard screen/list-row horizontal margin. */
    val lg: Dp = 16.dp,
    /** 20dp — section spacing. */
    val xl: Dp = 20.dp,
    /** 24dp — generous section spacing. */
    val xxl: Dp = 24.dp,
    /** 32dp — large gaps between unrelated groups. */
    val xxxl: Dp = 32.dp,
)

val LocalTBMSpacing = staticCompositionLocalOf { TBMSpacing() }
