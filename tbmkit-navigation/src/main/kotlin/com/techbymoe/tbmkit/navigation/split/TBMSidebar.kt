package com.techbymoe.tbmkit.navigation.split

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** The leading list pane of a [TBMNavigationSplitView] — a selectable list of items, iPad-sidebar styled. */
@Composable
fun <T> TBMSidebar(
    items: List<T>,
    selected: T?,
    onSelectedChange: (T) -> Unit,
    modifier: Modifier = Modifier,
    icon: (@Composable (T) -> Unit)? = null,
    label: (T) -> String,
) {
    val colors = TBMTheme.colors
    LazyColumn(
        modifier = modifier.fillMaxSize().background(colors.groupedBackground),
        contentPadding = PaddingValues(TBMTheme.spacing.sm),
    ) {
        items(items) { item ->
            val isSelected = item == selected
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(TBMTheme.shapes.small)
                    .background(if (isSelected) colors.accent.copy(alpha = 0.15f) else Color.Transparent)
                    .tbmPressable(contentDescription = label(item), onClick = { onSelectedChange(item) })
                    .padding(horizontal = TBMTheme.spacing.md, vertical = TBMTheme.spacing.sm),
                horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                icon?.invoke(item)
                TBMText(
                    text = label(item),
                    style = TBMTheme.typography.body,
                    color = if (isSelected) colors.accent else colors.label,
                )
            }
        }
    }
}
