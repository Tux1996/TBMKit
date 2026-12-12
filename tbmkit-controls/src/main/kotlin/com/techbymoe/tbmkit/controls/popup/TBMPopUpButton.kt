package com.techbymoe.tbmkit.controls.popup

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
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
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.controls.button.tbmButtonTextStyle
import com.techbymoe.tbmkit.controls.menu.TBMDropdownSurface
import com.techbymoe.tbmkit.controls.menu.TBMMenuItem
import com.techbymoe.tbmkit.core.text.TBMText

/**
 * SwiftUI's pop-up button — unlike [com.techbymoe.tbmkit.controls.menu.TBMMenu],
 * which fires one-off actions, this one *shows the current selection* in
 * its own label and persists it: tapping reveals [options], picking one
 * calls [onSelectedChange] and the button's label updates to match.
 */
@Composable
fun <T> TBMPopUpButton(
    selected: T,
    options: List<T>,
    onSelectedChange: (T) -> Unit,
    modifier: Modifier = Modifier,
    style: TBMButtonStyle = TBMButtonStyle.Bordered,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
    label: (T) -> String,
) {
    var expanded by remember { mutableStateOf(false) }
    val density = LocalDensity.current

    Box(modifier = modifier) {
        TBMButton(
            style = style,
            size = size,
            enabled = enabled,
            onClick = { expanded = true },
        ) {
            Row {
                TBMText(text = label(selected), style = tbmButtonTextStyle(size))
                TBMText(text = " ▾", style = tbmButtonTextStyle(size))
            }
        }
        if (expanded) {
            Popup(
                alignment = Alignment.TopStart,
                offset = IntOffset(0, with(density) { size.height.roundToPx() }),
                onDismissRequest = { expanded = false },
                properties = PopupProperties(focusable = true),
            ) {
                TBMDropdownSurface(
                    items = options.map { option ->
                        TBMMenuItem(label = label(option), onClick = { onSelectedChange(option) })
                    },
                ) { item ->
                    expanded = false
                    item.onClick()
                }
            }
        }
    }
}
