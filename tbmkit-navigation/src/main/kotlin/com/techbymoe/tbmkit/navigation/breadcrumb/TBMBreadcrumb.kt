package com.techbymoe.tbmkit.navigation.breadcrumb

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** One segment of a [TBMBreadcrumb] — tappable unless it's the trailing (current) segment. */
data class TBMBreadcrumbItem(val label: String, val onClick: (() -> Unit)? = null)

/** A horizontal path trail — common in split-view/sidebar detail headers, with no direct SwiftUI equivalent of its own. */
@Composable
fun TBMBreadcrumb(items: List<TBMBreadcrumbItem>, modifier: Modifier = Modifier) {
    val colors = TBMTheme.colors
    Row(modifier = modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        items.forEachIndexed { index, item ->
            val isLast = index == items.lastIndex
            val clickable = item.onClick != null && !isLast
            TBMText(
                text = item.label,
                style = TBMTheme.typography.footnote,
                color = if (isLast) colors.label else colors.accent,
                modifier = if (clickable) {
                    Modifier
                        .tbmSemantics(role = Role.Button, contentDescription = item.label)
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                        ) { item.onClick?.invoke() }
                } else {
                    Modifier
                },
            )
            if (!isLast) {
                TBMText(text = " › ", style = TBMTheme.typography.footnote, color = colors.tertiaryLabel)
            }
        }
    }
}
