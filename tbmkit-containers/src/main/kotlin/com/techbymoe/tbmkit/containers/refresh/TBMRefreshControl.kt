package com.techbymoe.tbmkit.containers.refresh

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlin.math.min

private val RefreshThreshold = 72.dp
private val IndicatorRestingOffset = 56.dp
private const val PullDamping = 0.5f

/**
 * SwiftUI's `.refreshable { await ... }` — a real pull gesture built on
 * Compose's own [NestedScrollConnection], not a wrapped stock Android
 * `SwipeRefreshLayout`/Material `PullToRefreshBox`. Wraps any scrollable
 * [content] (a `TBMList`, a `LazyColumn`, a `TBMScrollView`); the
 * connection only engages once the child has nothing left to consume at
 * the top, exactly like a real overscroll gesture.
 *
 * [isRefreshing] is hoisted, the same way SwiftUI's own `isRefreshing`
 * binding works: the caller decides when the refresh actually finishes
 * (e.g. after an `await` completes) rather than this component guessing.
 */
@Composable
fun TBMRefreshControl(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val colors = TBMTheme.colors
    val reducedMotion = LocalTBMReducedMotion.current
    val density = LocalDensity.current
    val thresholdPx = with(density) { RefreshThreshold.toPx() }
    val restingPx = with(density) { IndicatorRestingOffset.toPx() }

    // pullDistance drives the indicator directly (no animation) while a
    // drag is actually happening, so it tracks the finger with zero lag;
    // indicatorOffset is an Animatable used only for the two moments
    // nothing is actively being dragged — settling after release, and
    // retracting once isRefreshing later turns false. Earlier this used
    // a single Animatable for both, updated via a fire-and-forget
    // `scope.launch { snapTo(...) }` from inside onPreScroll/
    // onPostScroll — those aren't suspend functions, so every scroll
    // event queued its own uncoordinated coroutine. A fling can deliver
    // several such events before rememberUpdatedState's read of
    // isRefreshing catches up to a change made moments earlier in
    // onPreFling, so a stale queued snapTo could land after the retract
    // animation finished and silently undo it, leaving the indicator
    // stuck. Keeping the live-drag value out of the Animatable entirely
    // removes that race rather than papering over its timing.
    var pullDistance by remember { mutableFloatStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }
    val indicatorOffset = remember { Animatable(0f) }

    // The connection below is created once via `remember` with no keys,
    // so anything it reads from the enclosing composable's own
    // parameters would otherwise be frozen at whatever value held on
    // the very first composition — isRefreshing flipping true/false
    // afterward wouldn't be seen. rememberUpdatedState is the fix: it
    // gives the connection a live read of the latest value every time,
    // without forcing the connection object itself to be recreated.
    val currentIsRefreshing by rememberUpdatedState(isRefreshing)
    val currentOnRefresh by rememberUpdatedState(onRefresh)
    val currentThresholdPx by rememberUpdatedState(thresholdPx)
    val currentRestingPx by rememberUpdatedState(restingPx)

    LaunchedEffect(isRefreshing) {
        if (isRefreshing) {
            indicatorOffset.animateTo(restingPx, tween(200))
        } else if (!isDragging) {
            indicatorOffset.animateTo(0f, tween(200))
        }
    }

    val connection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                // The child (a list already scrolled down) always gets
                // first claim on an upward drag; only a downward drag
                // while we're already mid-pull is ours to intercept here.
                if (available.y > 0 && pullDistance > 0f && !currentIsRefreshing) {
                    isDragging = true
                    val consumed = available.y * PullDamping
                    pullDistance = (pullDistance + consumed).coerceAtLeast(0f)
                    return Offset(0f, available.y)
                }
                return Offset.Zero
            }

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                // The child couldn't use this downward drag at all —
                // it's genuinely at the top — so it's a real overscroll,
                // exactly the signal a pull-to-refresh gesture needs.
                if (available.y > 0 && !currentIsRefreshing) {
                    isDragging = true
                    pullDistance += available.y * PullDamping
                    return Offset(0f, available.y)
                }
                return Offset.Zero
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                if (pullDistance > 0f && !currentIsRefreshing) {
                    val crossedThreshold = pullDistance >= currentThresholdPx
                    isDragging = false
                    pullDistance = 0f
                    if (crossedThreshold) {
                        currentOnRefresh()
                        // isRefreshing turning true drives indicatorOffset to
                        // resting via the LaunchedEffect above — not duplicated
                        // here, so there is exactly one place animating it.
                    } else {
                        indicatorOffset.animateTo(0f, tween(200))
                    }
                }
                return Velocity.Zero
            }
        }
    }

    Box(modifier = modifier.nestedScroll(connection)) {
        content()
        val displayOffset = if (isDragging) min(pullDistance, thresholdPx * 1.4f) else indicatorOffset.value
        val progress = (displayOffset / thresholdPx).coerceIn(0f, 1f)
        if (displayOffset > 0f) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset { IntOffset(0, (displayOffset - restingPx).toInt()) }
                    .size(32.dp),
                contentAlignment = Alignment.Center,
            ) {
                TBMRefreshIndicator(progress = progress, isRefreshing = isRefreshing, reducedMotion = reducedMotion, tint = colors.accent)
            }
        }
    }
}

@Composable
private fun TBMRefreshIndicator(progress: Float, isRefreshing: Boolean, reducedMotion: Boolean, tint: Color) {
    val infiniteTransition = rememberInfiniteTransition(label = "tbmRefreshSpin")
    val continuousRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "tbmRefreshSpinAngle",
    )
    Canvas(modifier = Modifier.size(24.dp)) {
        val sweep = if (isRefreshing) 270f else (330f * progress).coerceIn(0f, 330f)
        val angle = if (isRefreshing && !reducedMotion) continuousRotation else progress * 360f
        rotate(degrees = angle) {
            drawArc(
                color = tint,
                startAngle = -90f,
                sweepAngle = sweep,
                useCenter = false,
                style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round),
            )
        }
    }
}
