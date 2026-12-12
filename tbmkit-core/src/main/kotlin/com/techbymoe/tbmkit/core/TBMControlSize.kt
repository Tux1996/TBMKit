package com.techbymoe.tbmkit.core

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * The five control sizes SwiftUI's `ControlSize` exposes, shared by every
 * sizeable TBMKit control (buttons, sliders, pickers, segmented controls).
 * [height] and [horizontalPadding] are starting reference metrics —
 * individual components may adjust them once compared against real iOS
 * screenshots, per the parity checklist.
 */
enum class TBMControlSize(val height: Dp, val horizontalPadding: Dp) {
    Mini(height = 28.dp, horizontalPadding = 8.dp),
    Small(height = 32.dp, horizontalPadding = 10.dp),
    Regular(height = 44.dp, horizontalPadding = 16.dp),
    Large(height = 50.dp, horizontalPadding = 20.dp),
    ExtraLarge(height = 56.dp, horizontalPadding = 24.dp),
}
