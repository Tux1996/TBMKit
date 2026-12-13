package com.techbymoe.tbmkit.effects.material

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * SwiftUI's material thickness levels (`.ultraThinMaterial` through
 * `.thickMaterial`) — how strongly a glass surface blurs and tints what's
 * behind it. Thicker materials blur more and let less of the backdrop's
 * own color show through.
 */
enum class TBMMaterialThickness(val blurRadius: Dp, val tintAlpha: Float) {
    UltraThin(blurRadius = 12.dp, tintAlpha = 0.15f),
    Thin(blurRadius = 18.dp, tintAlpha = 0.28f),
    Regular(blurRadius = 24.dp, tintAlpha = 0.45f),
    Thick(blurRadius = 32.dp, tintAlpha = 0.62f),
    UltraThick(blurRadius = 40.dp, tintAlpha = 0.78f),
}
