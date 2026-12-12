package com.techbymoe.tbmkit.navigation.stack

import androidx.activity.compose.PredictiveBackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import kotlinx.coroutines.CancellationException

/**
 * SwiftUI's `NavigationStack` — a push/pop content container with slide
 * transitions (`AnimatedContent`, direction driven by [state]'s last
 * push/pop) and real predictive-back support: dragging back from the
 * screen edge uses `PredictiveBackHandler` (Android's actual
 * predictive-back API, not a bare `BackHandler`) to slide and slightly
 * shrink the current screen live as the gesture progresses — the same
 * visual language as the system predictive-back animation — rather than
 * only reacting once the gesture completes.
 *
 * Each route's composition state (scroll position, any local `remember`)
 * is preserved across a pop and a later re-push of the same route value,
 * via a [rememberSaveableStateHolder] keyed on `route.toString()` —
 * `AnimatedContent` disposes off-screen content on its own, so without
 * this a screen's state would silently reset every time the user
 * navigated away and back. (The holder's key must be a type `Bundle` can
 * store, which a route value itself generally isn't — its `toString()`
 * always is, and for a `data class`/`enum`/`data object` route it already
 * reflects the route's full identity.) Two *equal* route values pushed at
 * different stack depths at the same time (e.g. the same data class pushed
 * twice in a row) share one saved-state slot; give each push a distinct
 * value (an incrementing id field, say) if that case matters for a
 * particular route type.
 */
@Composable
fun <T> TBMNavigationStack(
    state: TBMNavigationStackState<T>,
    modifier: Modifier = Modifier,
    content: @Composable (T) -> Unit,
) {
    val reducedMotion = LocalTBMReducedMotion.current
    val stateHolder = rememberSaveableStateHolder()

    PredictiveBackHandler(enabled = state.canGoBack) { progress ->
        try {
            progress.collect { event -> state.predictiveBackProgress = event.progress }
            state.predictiveBackProgress = 0f
            state.pop()
        } catch (e: CancellationException) {
            state.predictiveBackProgress = 0f
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .graphicsLayer {
                val progress = state.predictiveBackProgress
                translationX = size.width * progress * 0.25f
                val scale = 1f - progress * 0.05f
                scaleX = scale
                scaleY = scale
            },
    ) {
        AnimatedContent(
            targetState = state.current,
            transitionSpec = {
                val durationMillis = if (reducedMotion) 0 else 260
                if (state.lastAction == TBMNavigationAction.Pop) {
                    (slideInHorizontally(tween(durationMillis)) { -it / 3 } + fadeIn(tween(durationMillis))) togetherWith
                        (slideOutHorizontally(tween(durationMillis)) { it } + fadeOut(tween(durationMillis)))
                } else {
                    (slideInHorizontally(tween(durationMillis)) { it } + fadeIn(tween(durationMillis))) togetherWith
                        (slideOutHorizontally(tween(durationMillis)) { -it / 3 } + fadeOut(tween(durationMillis)))
                }
            },
            label = "tbmNavigationStack",
        ) { route ->
            stateHolder.SaveableStateProvider(key = route.toString()) {
                content(route)
            }
        }
    }
}
