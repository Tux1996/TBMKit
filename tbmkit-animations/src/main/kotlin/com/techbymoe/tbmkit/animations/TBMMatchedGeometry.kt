package com.techbymoe.tbmkit.animations

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed

/**
 * SwiftUI's `matchedGeometryEffect` — a view that animates its size and
 * position as it moves between two places in the layout tree, the
 * mechanism behind navigation transitions where an element appears to
 * "fly" from a list row into a detail screen. Built directly on Compose
 * Animation's own `SharedTransitionLayout`/`Modifier.sharedElement`
 * (`@ExperimentalSharedTransitionApi` in this Compose version), which
 * already is that mechanism on Android, rather than a from-scratch
 * reimplementation of cross-layout position/size interpolation.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun TBMMatchedGeometryLayout(content: @Composable SharedTransitionScope.() -> Unit) {
    SharedTransitionLayout {
        content()
    }
}

/** Marks a composable as one endpoint of a [TBMMatchedGeometryLayout] animation, keyed by [key]. Call inside a [SharedTransitionScope] with an [AnimatedVisibilityScope] (e.g. from `AnimatedContent`/`AnimatedVisibility`) in scope. */
@OptIn(ExperimentalSharedTransitionApi::class)
fun Modifier.tbmMatchedGeometry(
    key: Any,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
): Modifier = composed {
    with(sharedTransitionScope) {
        this@composed.sharedElement(
            state = rememberSharedContentState(key = key),
            animatedVisibilityScope = animatedVisibilityScope,
        )
    }
}
