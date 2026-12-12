package com.techbymoe.tbmkit.controls.wheel

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * SwiftUI's classic spinning wheel picker — a snapping, center-focused
 * `LazyColumn` (Compose Foundation's real snap-fling support, not a view
 * recycled from `android.widget.NumberPicker`), with rows fading out the
 * further they sit from the centered selection, and two separator lines
 * marking the selection band the way `UIPickerView` does.
 *
 * [selectedIndex] drives the wheel's initial and externally-changed
 * position (e.g. another picker's wheel clamping this one — see
 * `TBMDatePicker`'s day wheel); scrolling the wheel itself reports back
 * through [onSelectedIndexChange]. The two are reconciled by only
 * programmatically re-scrolling when [selectedIndex] changes to something
 * other than what this wheel itself last reported, so a live user drag is
 * never fought.
 */
@Composable
fun <T> TBMWheelPicker(
    items: List<T>,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    visibleItemCount: Int = 5,
    itemHeight: Dp = 36.dp,
    label: @Composable (T) -> Unit,
) {
    require(visibleItemCount % 2 == 1) { "visibleItemCount must be odd so there is one centered item" }
    require(items.isNotEmpty()) { "TBMWheelPicker requires at least one item" }

    val colors = TBMTheme.colors
    val density = LocalDensity.current
    val sidePadding = itemHeight * (visibleItemCount / 2)
    val clampedInitialIndex = selectedIndex.coerceIn(items.indices)
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = clampedInitialIndex)
    val flingBehavior = rememberSnapFlingBehavior(listState)
    var lastEmittedIndex by remember { mutableStateOf(clampedInitialIndex) }

    LaunchedEffect(listState) {
        snapshotFlow { Triple(listState.firstVisibleItemIndex, listState.firstVisibleItemScrollOffset, listState.isScrollInProgress) }
            .collect { (index, offset, inProgress) ->
                if (!inProgress) {
                    val itemHeightPx = with(density) { itemHeight.toPx() }
                    val centeredIndex = (index + (offset / itemHeightPx).roundToInt()).coerceIn(items.indices)
                    if (centeredIndex != lastEmittedIndex) {
                        lastEmittedIndex = centeredIndex
                        onSelectedIndexChange(centeredIndex)
                    }
                }
            }
    }

    LaunchedEffect(selectedIndex) {
        val target = selectedIndex.coerceIn(items.indices)
        if (target != lastEmittedIndex) {
            lastEmittedIndex = target
            listState.animateScrollToItem(target)
        }
    }

    Box(
        modifier = modifier.height(itemHeight * visibleItemCount),
        contentAlignment = Alignment.Center,
    ) {
        LazyColumn(
            state = listState,
            flingBehavior = flingBehavior,
            contentPadding = PaddingValues(vertical = sidePadding),
            modifier = Modifier.fillMaxSize(),
        ) {
            itemsIndexed(items) { index, item ->
                val distance = abs(index - lastEmittedIndex)
                val rowAlpha = (1f - distance * 0.35f).coerceIn(0.25f, 1f)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(itemHeight)
                        .graphicsLayer { alpha = rowAlpha },
                    contentAlignment = Alignment.Center,
                ) {
                    label(item)
                }
            }
        }
        Box(Modifier.fillMaxWidth().height(itemHeight), contentAlignment = Alignment.TopCenter) {
            Box(Modifier.fillMaxWidth().height(1.dp).background(colors.separator))
        }
        Box(Modifier.fillMaxWidth().height(itemHeight), contentAlignment = Alignment.BottomCenter) {
            Box(Modifier.fillMaxWidth().height(1.dp).background(colors.separator))
        }
    }
}
