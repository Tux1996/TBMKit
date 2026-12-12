package com.techbymoe.tbmkit.containers.spacer

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** SwiftUI's `Spacer` inside an `HStack` — expands to fill the remaining width. */
@Composable
fun RowScope.TBMSpacer(modifier: Modifier = Modifier) {
    Spacer(modifier.weight(1f))
}

/** SwiftUI's `Spacer` inside a `VStack` — expands to fill the remaining height. */
@Composable
fun ColumnScope.TBMSpacer(modifier: Modifier = Modifier) {
    Spacer(modifier.weight(1f))
}
