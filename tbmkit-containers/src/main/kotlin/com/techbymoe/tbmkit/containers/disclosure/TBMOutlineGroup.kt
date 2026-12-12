package com.techbymoe.tbmkit.containers.disclosure

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** One node of the tree [TBMOutlineGroup] renders — a value plus its (possibly empty) children. */
data class TBMOutlineNode<T>(val value: T, val children: List<TBMOutlineNode<T>> = emptyList())

/**
 * SwiftUI's `OutlineGroup` — a recursively-expandable tree, each level
 * indented and independently collapsible. Leaf nodes (no children) render
 * with no disclosure control at all, matching `OutlineGroup`'s own
 * behavior.
 */
@Composable
fun <T> TBMOutlineGroup(
    nodes: List<TBMOutlineNode<T>>,
    modifier: Modifier = Modifier,
    depth: Int = 0,
    label: @Composable (T) -> Unit,
) {
    val colors = TBMTheme.colors
    Column(modifier = modifier.fillMaxWidth()) {
        nodes.forEach { node ->
            if (node.children.isEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = TBMTheme.spacing.lg * (depth + 1),
                            top = TBMTheme.spacing.xs,
                            bottom = TBMTheme.spacing.xs,
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    label(node.value)
                }
            } else {
                var expanded by remember(node) { mutableStateOf(false) }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .tbmPressable(contentDescription = "Toggle", onClick = { expanded = !expanded })
                        .padding(
                            start = TBMTheme.spacing.lg * (depth + 1),
                            top = TBMTheme.spacing.xs,
                            bottom = TBMTheme.spacing.xs,
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TBMText(
                        text = if (expanded) "▾" else "▸",
                        modifier = Modifier.padding(end = TBMTheme.spacing.xs),
                        color = colors.tertiaryLabel,
                    )
                    label(node.value)
                }
                if (expanded) {
                    TBMOutlineGroup(nodes = node.children, depth = depth + 1, label = label)
                }
            }
        }
    }
}
