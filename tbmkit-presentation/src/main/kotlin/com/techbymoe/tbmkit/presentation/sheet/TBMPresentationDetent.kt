package com.techbymoe.tbmkit.presentation.sheet

/** SwiftUI's `PresentationDetent` — the heights a [TBMSheet] can rest at, as a fraction of the screen's height. */
sealed class TBMPresentationDetent {
    data object Medium : TBMPresentationDetent()
    data object Large : TBMPresentationDetent()
    data class Fraction(val value: Float) : TBMPresentationDetent()

    internal fun toFraction(): Float = when (this) {
        Medium -> 0.5f
        Large -> 0.92f
        is Fraction -> value.coerceIn(0.05f, 1f)
    }
}
