package com.techbymoe.tbmkit.presentation.sheet

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * The common single-height case of [TBMSheet] — SwiftUI's plain
 * `.sheet(isPresented:) { ... }` with no `.presentationDetents` at all
 * (which iOS renders as one fixed-height card, not a multi-detent one).
 */
@Composable
fun TBMBottomSheet(
    isPresented: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    detent: TBMPresentationDetent = TBMPresentationDetent.Medium,
    showDragIndicator: Boolean = true,
    content: @Composable () -> Unit,
) {
    TBMSheet(
        isPresented = isPresented,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        detents = listOf(detent),
        showDragIndicator = showDragIndicator,
        content = content,
    )
}
