package com.techbymoe.tbmkit.controls.menu

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonShape
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle

/**
 * SwiftUI's `Menu("Label") { Button(...) ... }` — a button that reveals a
 * list of actions in a real popup (`androidx.compose.ui.window.Popup`, pure
 * Compose UI, not a Material dropdown) anchored just below it.
 */
@Composable
fun TBMMenu(
    text: String,
    items: List<TBMMenuItem>,
    modifier: Modifier = Modifier,
    style: TBMButtonStyle = TBMButtonStyle.Plain,
    shape: TBMButtonShape = TBMButtonShape.Automatic,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
) {
    var expanded by remember { mutableStateOf(false) }
    val density = LocalDensity.current

    Box(modifier = modifier) {
        TBMButton(
            text = text,
            style = style,
            shape = shape,
            size = size,
            enabled = enabled,
            onClick = { expanded = true },
        )
        if (expanded) {
            Popup(
                alignment = Alignment.TopStart,
                offset = IntOffset(0, with(density) { size.height.roundToPx() }),
                onDismissRequest = { expanded = false },
                properties = PopupProperties(focusable = true),
            ) {
                TBMDropdownSurface(items = items) { item ->
                    expanded = false
                    item.onClick()
                }
            }
        }
    }
}
