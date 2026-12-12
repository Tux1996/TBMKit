package com.techbymoe.tbmkit.containers.scroll

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** The axis a [TBMScrollView] scrolls along — SwiftUI's `Axis.Set`. */
enum class TBMScrollAxis { Vertical, Horizontal }

/** SwiftUI's `ScrollView` — a plain Foundation `Modifier.verticalScroll`/`horizontalScroll`, not a Material `Scaffold`. */
@Composable
fun TBMScrollView(
    modifier: Modifier = Modifier,
    axis: TBMScrollAxis = TBMScrollAxis.Vertical,
    state: ScrollState = rememberScrollState(),
    content: @Composable () -> Unit,
) {
    when (axis) {
        TBMScrollAxis.Vertical -> Column(modifier = modifier.verticalScroll(state)) { content() }
        TBMScrollAxis.Horizontal -> Row(modifier = modifier.horizontalScroll(state)) { content() }
    }
}
