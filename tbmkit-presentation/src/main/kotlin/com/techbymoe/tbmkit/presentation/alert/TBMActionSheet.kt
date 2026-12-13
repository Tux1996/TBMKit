package com.techbymoe.tbmkit.presentation.alert

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `ActionSheet`/`.confirmationDialog(...)` — a bottom-anchored
 * card of [actions] over a dimmed scrim, with a separate Cancel card below
 * it, exactly how `UIAlertController(style: .actionSheet)` lays out on
 * iPhone (where `confirmationDialog` renders the same way).
 */
@Composable
fun TBMActionSheet(
    isPresented: Boolean,
    onDismissRequest: () -> Unit,
    actions: List<TBMAlertAction>,
    modifier: Modifier = Modifier,
    title: String? = null,
    message: String? = null,
    cancelLabel: String = "Cancel",
) {
    if (!isPresented) return
    val colors = TBMTheme.colors

    Dialog(onDismissRequest = onDismissRequest, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(modifier = modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) { onDismissRequest() },
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(TBMTheme.spacing.sm),
                verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(TBMTheme.shapes.large)
                        .background(colors.tertiaryBackground),
                ) {
                    if (title != null || message != null) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(TBMTheme.spacing.md),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            title?.let {
                                TBMText(text = it, style = TBMTheme.typography.footnote, color = colors.secondaryLabel, textAlign = TextAlign.Center)
                            }
                            message?.let {
                                TBMText(text = it, style = TBMTheme.typography.footnote, color = colors.secondaryLabel, textAlign = TextAlign.Center)
                            }
                        }
                        TBMDivider()
                    }
                    actions.forEachIndexed { index, action ->
                        TBMAlertActionButton(action, Modifier.fillMaxWidth().height(56.dp))
                        if (index != actions.lastIndex) TBMDivider()
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(TBMTheme.shapes.large)
                        .background(colors.tertiaryBackground),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .tbmPressable(contentDescription = cancelLabel, onClick = onDismissRequest),
                        contentAlignment = Alignment.Center,
                    ) {
                        TBMText(
                            text = cancelLabel,
                            style = TBMTheme.typography.body.copy(fontWeight = FontWeight.SemiBold),
                            color = colors.accent,
                        )
                    }
                }
            }
        }
    }
}
