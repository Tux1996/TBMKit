package com.techbymoe.tbmkit.presentation.alert

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.containers.divider.TBMDividerOrientation
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Alert`/`.alert(...)` — a centered modal card (`Dialog`, not a
 * Material `AlertDialog`) with a title, optional message, and a button
 * row that switches from vertically stacked (3+ actions, or any action
 * whose label is too long for two columns) to a single divided row of
 * exactly two, matching how UIKit lays out `UIAlertController` actions.
 */
@Composable
fun TBMAlert(
    isPresented: Boolean,
    title: String,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    message: String? = null,
    actions: List<TBMAlertAction> = listOf(TBMAlertAction("OK", TBMAlertActionStyle.Cancel) {}),
) {
    if (!isPresented) return
    val colors = TBMTheme.colors

    Dialog(onDismissRequest = onDismissRequest) {
        Column(
            modifier = modifier
                .width(270.dp)
                .clip(TBMTheme.shapes.large)
                .background(colors.tertiaryBackground),
        ) {
            Column(
                modifier = Modifier
                    .padding(TBMTheme.spacing.lg)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs),
            ) {
                TBMText(text = title, style = TBMTheme.typography.headline, textAlign = TextAlign.Center)
                message?.let {
                    TBMText(
                        text = it,
                        style = TBMTheme.typography.footnote,
                        color = colors.secondaryLabel,
                        textAlign = TextAlign.Center,
                    )
                }
            }
            TBMDivider()
            if (actions.size == 2) {
                Row(modifier = Modifier.fillMaxWidth().height(44.dp)) {
                    TBMAlertActionButton(actions[0], Modifier.weight(1f).fillMaxHeight())
                    TBMDivider(orientation = TBMDividerOrientation.Vertical)
                    TBMAlertActionButton(actions[1], Modifier.weight(1f).fillMaxHeight())
                }
            } else {
                actions.forEachIndexed { index, action ->
                    TBMAlertActionButton(action, Modifier.fillMaxWidth().height(44.dp))
                    if (index != actions.lastIndex) TBMDivider()
                }
            }
        }
    }
}
