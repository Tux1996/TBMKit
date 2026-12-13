package com.techbymoe.tbmkit.presentation.popover

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `.popover(isPresented:) { ... }` — a small anchored card
 * (`androidx.compose.ui.window.Popup`, not a Material tooltip), for
 * contextual content next to the view that presented it rather than a
 * full-screen modal.
 */
@Composable
fun TBMPopover(
    isPresented: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    alignment: Alignment = Alignment.TopStart,
    offset: IntOffset = IntOffset.Zero,
    content: @Composable () -> Unit,
) {
    if (!isPresented) return
    Popup(
        alignment = alignment,
        offset = offset,
        onDismissRequest = onDismissRequest,
        properties = PopupProperties(focusable = true),
    ) {
        Box(
            modifier = modifier
                .shadow(elevation = 8.dp, shape = TBMTheme.shapes.medium, clip = false)
                .clip(TBMTheme.shapes.medium)
                .background(TBMTheme.colors.tertiaryBackground)
                .padding(TBMTheme.spacing.md),
        ) {
            content()
        }
    }
}
