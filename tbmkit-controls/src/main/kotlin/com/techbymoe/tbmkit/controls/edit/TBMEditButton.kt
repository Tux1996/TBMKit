package com.techbymoe.tbmkit.controls.edit

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle

/**
 * SwiftUI's `EditButton` — toggles [isEditing] and relabels itself
 * Edit/Done, the way a `TBMList`'s toolbar would drive row deletion/
 * reordering mode (once `TBMList` itself exists — see Phase 3).
 */
@Composable
fun TBMEditButton(
    isEditing: Boolean,
    onEditingChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
) {
    TBMButton(
        text = if (isEditing) "Done" else "Edit",
        modifier = modifier,
        style = TBMButtonStyle.Plain,
        size = size,
        enabled = enabled,
        onClick = { onEditingChange(!isEditing) },
    )
}
