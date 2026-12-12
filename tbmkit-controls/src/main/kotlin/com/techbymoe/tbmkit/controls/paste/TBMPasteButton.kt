package com.techbymoe.tbmkit.controls.paste

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle

/**
 * SwiftUI's `PasteButton` — reads the real system clipboard
 * (`ClipboardManager`, via Compose's `LocalClipboardManager`) and hands the
 * text to [onPaste]; does nothing if the clipboard is empty or non-text.
 */
@Composable
fun TBMPasteButton(
    onPaste: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Paste",
    style: TBMButtonStyle = TBMButtonStyle.Bordered,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
) {
    val clipboard = LocalClipboardManager.current
    TBMButton(
        text = label,
        modifier = modifier,
        style = style,
        size = size,
        enabled = enabled,
        onClick = {
            clipboard.getText()?.text?.let(onPaste)
        },
    )
}
