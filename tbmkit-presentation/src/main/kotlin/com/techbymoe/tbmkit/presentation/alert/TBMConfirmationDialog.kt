package com.techbymoe.tbmkit.presentation.alert

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * SwiftUI's `.confirmationDialog(_:isPresented:titleVisibility:actions:)` —
 * on iPhone this renders identically to [TBMActionSheet] (which is exactly
 * what it delegates to here); the separate name exists because SwiftUI
 * itself treats the two as distinct API even though they share one
 * presentation on this form factor.
 */
@Composable
fun TBMConfirmationDialog(
    isPresented: Boolean,
    onDismissRequest: () -> Unit,
    title: String,
    actions: List<TBMAlertAction>,
    modifier: Modifier = Modifier,
    cancelLabel: String = "Cancel",
) {
    TBMActionSheet(
        isPresented = isPresented,
        onDismissRequest = onDismissRequest,
        actions = actions,
        modifier = modifier,
        title = title,
        cancelLabel = cancelLabel,
    )
}
