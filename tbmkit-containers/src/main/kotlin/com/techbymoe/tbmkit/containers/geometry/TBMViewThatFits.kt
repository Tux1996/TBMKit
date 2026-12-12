package com.techbymoe.tbmkit.containers.geometry

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.SubcomposeLayout

/**
 * SwiftUI's `ViewThatFits` — measures each of [candidates] in order (via
 * `SubcomposeLayout`, Compose UI's own tool for exactly this "measure
 * before deciding what to place" problem) against the real available
 * constraints, and places the first one that fits both dimensions. If none
 * fit, the last candidate is placed anyway — SwiftUI's own documented
 * fallback — so there's always something on screen.
 */
@Composable
fun TBMViewThatFits(
    modifier: Modifier = Modifier,
    candidates: List<@Composable () -> Unit>,
) {
    require(candidates.isNotEmpty()) { "TBMViewThatFits requires at least one candidate" }

    SubcomposeLayout(modifier) { constraints ->
        for ((index, candidate) in candidates.withIndex()) {
            val placeables = subcompose(index, candidate).map { it.measure(constraints) }
            val fits = placeables.all { it.width <= constraints.maxWidth && it.height <= constraints.maxHeight }
            if (fits || index == candidates.lastIndex) {
                val width = placeables.maxOfOrNull { it.width } ?: 0
                val height = placeables.maxOfOrNull { it.height } ?: 0
                return@SubcomposeLayout layout(width, height) {
                    placeables.forEach { it.placeRelative(0, 0) }
                }
            }
        }
        layout(0, 0) {}
    }
}
