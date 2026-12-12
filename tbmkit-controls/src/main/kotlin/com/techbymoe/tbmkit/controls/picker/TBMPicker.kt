package com.techbymoe.tbmkit.controls.picker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.controls.popup.TBMPopUpButton
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Picker("Flavor", selection: $flavor) { ... }` in its compact
 * (menu) style — the common case inside a form row: a leading label, the
 * current selection, tap to change it from a popup list. Built on
 * [TBMPopUpButton]. For the classic spinning-wheel presentation instead,
 * see [com.techbymoe.tbmkit.controls.wheel.TBMWheelPicker].
 */
@Composable
fun <T> TBMPicker(
    label: String,
    selected: T,
    options: List<T>,
    onSelectedChange: (T) -> Unit,
    modifier: Modifier = Modifier,
    optionLabel: (T) -> String,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TBMText(text = label, style = TBMTheme.typography.body)
        TBMPopUpButton(
            selected = selected,
            options = options,
            onSelectedChange = onSelectedChange,
            style = TBMButtonStyle.Plain,
            label = optionLabel,
        )
    }
}
