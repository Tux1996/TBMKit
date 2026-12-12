package com.techbymoe.tbmkit.controls.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** A `TBMButton` whose content is an icon-plus-text pair, like a toolbar action with a label. */
@Composable
fun TBMLabelButton(
    text: String,
    modifier: Modifier = Modifier,
    style: TBMButtonStyle = TBMButtonStyle.Automatic,
    shape: TBMButtonShape = TBMButtonShape.Automatic,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
) {
    TBMButton(
        modifier = modifier,
        style = style,
        shape = shape,
        size = size,
        enabled = enabled,
        contentDescription = null,
        onClick = onClick,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            icon()
            TBMText(text = text, style = tbmButtonTextStyle(size))
        }
    }
}
