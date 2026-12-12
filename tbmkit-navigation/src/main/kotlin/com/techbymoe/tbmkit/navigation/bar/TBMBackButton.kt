package com.techbymoe.tbmkit.navigation.bar

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** The chevron (+ optional previous-screen title) that leads a [TBMNavigationBar]. */
@Composable
fun TBMBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    Row(
        modifier = modifier
            .tbmPressable(contentDescription = label ?: "Back", onClick = onClick)
            .padding(start = TBMTheme.spacing.xs, end = TBMTheme.spacing.sm, top = TBMTheme.spacing.xs, bottom = TBMTheme.spacing.xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TBMText(text = "‹", style = TBMTheme.typography.title2, color = TBMTheme.colors.accent)
        label?.let {
            Spacer(Modifier.width(2.dp))
            TBMText(text = it, style = TBMTheme.typography.body, color = TBMTheme.colors.accent)
        }
    }
}
