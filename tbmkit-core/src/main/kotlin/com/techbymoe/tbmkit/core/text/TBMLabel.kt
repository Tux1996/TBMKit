package com.techbymoe.tbmkit.core.text

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Label(_:systemImage:)` — an icon next to text, laid out as one
 * unit. [icon] is a content slot rather than a `TBMIcons` reference because
 * the icon library itself doesn't exist yet (it's Phase 6); pass any
 * composable glyph in the meantime.
 */
@Composable
fun TBMLabel(
    text: String,
    modifier: Modifier = Modifier,
    icon: (@Composable () -> Unit)? = null,
    style: TextStyle = TBMTheme.typography.body,
    color: Color = Color.Unspecified,
    spacing: Dp = TBMTheme.spacing.sm,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing),
    ) {
        icon?.invoke()
        TBMText(text = text, style = style, color = color)
    }
}
