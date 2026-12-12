package com.techbymoe.tbmkit.navigation.tab

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `TabView`'s bottom bar — an icon + label per tab, the selected one tinted with the accent color. */
@Composable
fun <T> TBMTabBar(
    items: List<TBMTabItem<T>>,
    selected: T,
    onSelectedChange: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = TBMTheme.colors
    Column(modifier = modifier.fillMaxWidth()) {
        TBMDivider()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.secondaryBackground)
                .padding(vertical = TBMTheme.spacing.xs),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            items.forEach { item ->
                val isSelected = item.value == selected
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .tbmPressable(contentDescription = item.label, onClick = { onSelectedChange(item.value) }),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    item.icon(isSelected)
                    TBMText(
                        text = item.label,
                        style = TBMTheme.typography.caption2,
                        color = if (isSelected) colors.accent else colors.secondaryLabel,
                    )
                }
            }
        }
    }
}
