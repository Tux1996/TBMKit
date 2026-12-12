package com.techbymoe.tbmkit.containers.grid

import androidx.compose.ui.unit.Dp

/** Mirrors SwiftUI's `GridItem` sizing for [TBMLazyVGrid]/[TBMLazyHGrid]. */
sealed class TBMGridCells {
    /** A fixed number of equal-size tracks, like `GridItem(.fixed)` repeated. */
    data class Fixed(val count: Int) : TBMGridCells()

    /** As many tracks of at least [minSize] as fit, like `GridItem(.adaptive(minimum:))`. */
    data class Adaptive(val minSize: Dp) : TBMGridCells()
}
