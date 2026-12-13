package com.techbymoe.tbmkit.presentation.contextmenu

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.techbymoe.tbmkit.controls.menu.TBMDropdownSurface
import com.techbymoe.tbmkit.controls.menu.TBMMenuItem
import kotlin.math.roundToInt

/**
 * SwiftUI's `.contextMenu { ... }` — long-pressing [content] reveals
 * [items] at the touch point, using the same [TBMDropdownSurface] every
 * other TBMKit dropdown (menu, pop-up button) renders.
 */
@Composable
fun TBMContextMenu(
    items: List<TBMMenuItem>,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    var pressOffset by remember { mutableStateOf(IntOffset.Zero) }

    Box(
        modifier = modifier.pointerInput(Unit) {
            detectTapGestures(
                onLongPress = { offset ->
                    pressOffset = IntOffset(offset.x.roundToInt(), offset.y.roundToInt())
                    expanded = true
                },
            )
        },
    ) {
        content()
        if (expanded) {
            Popup(
                alignment = Alignment.TopStart,
                offset = pressOffset,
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
