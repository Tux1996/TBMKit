package com.techbymoe.tbmkit.containers.geometry

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.DpSize

/** What [TBMGeometryReader] hands its content — SwiftUI's `GeometryProxy`, reduced to the one thing most call sites need. */
data class TBMGeometryProxy(val size: DpSize)

/**
 * SwiftUI's `GeometryReader` — reports the container's real, rendered size
 * (via `onGloballyPositioned`, the actual layout result) rather than the
 * incoming constraints, which is what `GeometryProxy.size` means in
 * SwiftUI. The reported size is `DpSize.Zero` for the first frame, before
 * layout has happened once.
 */
@Composable
fun TBMGeometryReader(modifier: Modifier = Modifier, content: @Composable (TBMGeometryProxy) -> Unit) {
    var size by remember { mutableStateOf(DpSize.Zero) }
    val density = LocalDensity.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .onGloballyPositioned { coordinates ->
                size = with(density) {
                    DpSize(coordinates.size.width.toDp(), coordinates.size.height.toDp())
                }
            },
    ) {
        content(TBMGeometryProxy(size))
    }
}
