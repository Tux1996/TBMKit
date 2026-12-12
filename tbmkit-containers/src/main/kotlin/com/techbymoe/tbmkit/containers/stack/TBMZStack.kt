package com.techbymoe.tbmkit.containers.stack

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/** SwiftUI's `ZStack` — children layered back-to-front, aligned within the available space. */
@Composable
fun TBMZStack(
    modifier: Modifier = Modifier,
    alignment: Alignment = Alignment.Center,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(modifier = modifier, contentAlignment = alignment, content = content)
}
