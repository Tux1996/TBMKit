package com.techbymoe.tbmkit.presentation.sheet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `.presentationDragIndicator(.visible)` grabber — place inside a
 * horizontally-centering parent (a `Column` with `horizontalAlignment =
 * CenterHorizontally`, which is how [TBMSheet] itself uses it).
 */
@Composable
fun TBMPresentationDragIndicator(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .padding(vertical = TBMTheme.spacing.sm)
            .size(width = 36.dp, height = 5.dp)
            .clip(TBMTheme.shapes.capsule)
            .background(TBMTheme.colors.tertiaryLabel),
    )
}
