package com.techbymoe.tbmkit.controls.button

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.TBMControlSize

/**
 * A circular, icon-only `TBMButton`. [contentDescription] has no default —
 * an icon-only control has no visible text for TalkBack to read, so a
 * caller must always supply one rather than shipping a silently
 * inaccessible button.
 */
@Composable
fun TBMIconButton(
    contentDescription: String,
    modifier: Modifier = Modifier,
    style: TBMButtonStyle = TBMButtonStyle.Plain,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
) {
    TBMButton(
        modifier = modifier,
        style = style,
        shape = TBMButtonShape.Circle,
        size = size,
        enabled = enabled,
        contentDescription = contentDescription,
        onClick = onClick,
    ) {
        icon()
    }
}
