package com.techbymoe.tbmkit.controls.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * The card-shaped row list every TBMKit dropdown popup (menu, pull-down
 * button, pop-up button, and `tbmkit-presentation`'s `TBMContextMenu`)
 * renders inside an `androidx.compose.ui.window.Popup` — one shared
 * surface so they look and behave identically.
 */
@Composable
fun TBMDropdownSurface(items: List<TBMMenuItem>, onItemClick: (TBMMenuItem) -> Unit) {
    val colors = TBMTheme.colors
    Column(
        modifier = Modifier
            .shadow(elevation = 8.dp, shape = TBMTheme.shapes.medium, clip = false)
            .clip(TBMTheme.shapes.medium)
            .background(colors.tertiaryBackground)
            .width(IntrinsicSize.Max)
            .padding(vertical = 4.dp),
    ) {
        items.forEachIndexed { index, item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 44.dp)
                    .tbmSemantics(role = Role.Button, contentDescription = item.label, enabled = item.enabled)
                    .clickable(
                        enabled = item.enabled,
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) { onItemClick(item) }
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
            ) {
                TBMText(
                    text = item.label,
                    modifier = Modifier.weight(1f),
                    style = TBMTheme.typography.body,
                    color = when {
                        !item.enabled -> colors.tertiaryLabel
                        item.destructive -> colors.systemRed
                        else -> colors.label
                    },
                )
                item.icon?.invoke()
            }
            if (index != items.lastIndex) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(0.5.dp)
                        .background(colors.separator),
                )
            }
        }
    }
}
