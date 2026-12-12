package com.techbymoe.tbmkit.containers.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * The iOS Settings app's row style — a colored, rounded-square icon chip
 * leading a title, with an optional trailing value and chevron. Built on
 * [TBMListRow].
 */
@Composable
fun TBMSettingsRow(
    title: String,
    modifier: Modifier = Modifier,
    icon: (@Composable () -> Unit)? = null,
    iconTint: Color = TBMTheme.colors.accent,
    value: String? = null,
    showDisclosureChevron: Boolean = true,
    onClick: (() -> Unit)? = null,
) {
    TBMListRow(
        title = title,
        modifier = modifier,
        leading = icon?.let {
            {
                Box(
                    modifier = Modifier.size(29.dp).clip(TBMTheme.shapes.extraSmall).background(iconTint),
                    contentAlignment = Alignment.Center,
                ) { it() }
            }
        },
        trailing = value?.let { v ->
            { TBMText(text = v, style = TBMTheme.typography.body, color = TBMTheme.colors.secondaryLabel) }
        },
        showDisclosureChevron = showDisclosureChevron && onClick != null,
        onClick = onClick,
    )
}
