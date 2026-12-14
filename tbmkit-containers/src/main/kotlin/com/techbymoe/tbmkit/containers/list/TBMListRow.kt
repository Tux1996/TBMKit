package com.techbymoe.tbmkit.containers.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.modifiers.thenIf
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * One row of a [TBMList]/[TBMSection] — a leading slot, title/subtitle, a
 * trailing slot and an optional disclosure chevron, the layout behind
 * every iOS Settings-style row. [onClick] is optional: a purely
 * informational row (no navigation, no action) needs no press feedback.
 */
@Composable
fun TBMListRow(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
    showDisclosureChevron: Boolean = false,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
) {
    val colors = TBMTheme.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 55.dp)
            .thenIf(onClick != null) {
                tbmPressable(enabled = enabled, contentDescription = title, onClick = onClick ?: {})
            }
            .padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md),
    ) {
        leading?.invoke()
        Column(modifier = Modifier.weight(1f)) {
            TBMText(text = title, style = TBMTheme.typography.body, color = colors.label)
            subtitle?.let { TBMText(text = it, style = TBMTheme.typography.footnote, color = colors.secondaryLabel) }
        }
        trailing?.invoke()
        if (showDisclosureChevron) {
            TBMText(text = "›", style = TBMTheme.typography.body, color = colors.tertiaryLabel)
        }
    }
}
