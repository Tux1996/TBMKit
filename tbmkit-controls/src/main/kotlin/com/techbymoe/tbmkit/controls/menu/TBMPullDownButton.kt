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
import com.techbymoe.tbmkit.controls.button.TBMIconButton

/**
 * SwiftUI's toolbar-style pull-down button — an icon-only trigger (an
 * ellipsis glyph, typically) that reveals the same kind of action list as
 * [TBMMenu]. Kept as its own component, per the spec, for call sites where
 * the trigger is an icon rather than a text label.
 */
@Composable
fun TBMPullDownButton(
    contentDescription: String,
    items: List<TBMMenuItem>,
    modifier: Modifier = Modifier,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
    icon: @Composable () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val density = LocalDensity.current

    Box(modifier = modifier) {
        TBMIconButton(
            contentDescription = contentDescription,
            size = size,
            enabled = enabled,
            onClick = { expanded = true },
            icon = icon,
        )
        if (expanded) {
            Popup(
                alignment = Alignment.TopEnd,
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
