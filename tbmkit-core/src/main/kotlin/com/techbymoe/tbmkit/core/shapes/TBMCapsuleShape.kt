package com.techbymoe.tbmkit.core.shapes

import androidx.compose.foundation.shape.RoundedCornerShape

/**
 * A stadium shape — a rectangle capped by true semicircles on its shorter
 * sides — matching the `.capsule` button and segmented-control shape on
 * iOS. Unlike [TBMContinuousRoundedCornerShape], capsule ends are plain
 * circular arcs, which is what a semicircular cap actually is on iOS too.
 */
val TBMCapsuleShape = RoundedCornerShape(percent = 50)
