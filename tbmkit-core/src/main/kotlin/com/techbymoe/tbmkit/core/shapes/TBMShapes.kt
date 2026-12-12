package com.techbymoe.tbmkit.core.shapes

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * The named corner-radius scale TBMKit components pull their default
 * shapes from — mirroring how small/medium/large rounded rects recur
 * across iOS chrome (buttons, cards, sheets, alerts).
 */
data class TBMShapes(
    val extraSmall: Shape = TBMContinuousRoundedCornerShape(cornerRadius = 6.dp),
    val small: Shape = TBMContinuousRoundedCornerShape(cornerRadius = 10.dp),
    val medium: Shape = TBMContinuousRoundedCornerShape(cornerRadius = 14.dp),
    val large: Shape = TBMContinuousRoundedCornerShape(cornerRadius = 20.dp),
    val extraLarge: Shape = TBMContinuousRoundedCornerShape(cornerRadius = 28.dp),
    val capsule: Shape = TBMCapsuleShape,
)

val LocalTBMShapes = staticCompositionLocalOf { TBMShapes() }
