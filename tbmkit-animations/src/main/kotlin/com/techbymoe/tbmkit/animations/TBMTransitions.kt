package com.techbymoe.tbmkit.animations

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically

/**
 * SwiftUI's named `AnyTransition` catalog (`.opacity`, `.scale`, `.slide`,
 * `.move(edge:)`, `.asymmetric`'s expand/collapse pairing) as matched
 * enter/exit pairs for `AnimatedVisibility`/`AnimatedContent`, built on
 * Compose Animation's own transition primitives.
 */
object TBMTransition {
    fun fade(durationMillis: Int = 250): Pair<EnterTransition, ExitTransition> =
        fadeIn(tween(durationMillis)) to fadeOut(tween(durationMillis))

    fun scale(durationMillis: Int = 250, initialScale: Float = 0.9f): Pair<EnterTransition, ExitTransition> =
        (fadeIn(tween(durationMillis)) + scaleIn(tween(durationMillis), initialScale = initialScale)) to
            (fadeOut(tween(durationMillis)) + scaleOut(tween(durationMillis), targetScale = initialScale))

    /** Slides in from the trailing edge and out to the leading edge — SwiftUI's `.slide`. */
    fun slide(durationMillis: Int = 300): Pair<EnterTransition, ExitTransition> =
        slideInHorizontally(tween(durationMillis)) { it } to slideOutHorizontally(tween(durationMillis)) { -it }

    /** A directional move, independent of [slide]'s fixed edge pairing — SwiftUI's `.move(edge:)`. */
    fun move(edge: TBMEdge, durationMillis: Int = 300): Pair<EnterTransition, ExitTransition> = when (edge) {
        TBMEdge.Top -> slideInVertically(tween(durationMillis)) { -it } to slideOutVertically(tween(durationMillis)) { -it }
        TBMEdge.Bottom -> slideInVertically(tween(durationMillis)) { it } to slideOutVertically(tween(durationMillis)) { it }
        TBMEdge.Leading -> slideInHorizontally(tween(durationMillis)) { -it } to slideOutHorizontally(tween(durationMillis)) { -it }
        TBMEdge.Trailing -> slideInHorizontally(tween(durationMillis)) { it } to slideOutHorizontally(tween(durationMillis)) { it }
    }

    /** SwiftUI's implicit expand/collapse when a view enters or leaves a layout — vertical by default, the common case (a disclosure group's body, say). */
    fun expandCollapse(durationMillis: Int = 300): Pair<EnterTransition, ExitTransition> =
        (expandVertically(tween(durationMillis)) + fadeIn(tween(durationMillis))) to
            (shrinkVertically(tween(durationMillis)) + fadeOut(tween(durationMillis)))
}

/** SwiftUI's `Edge` — which side a [TBMTransition.move] animates from/to. */
enum class TBMEdge { Top, Bottom, Leading, Trailing }
