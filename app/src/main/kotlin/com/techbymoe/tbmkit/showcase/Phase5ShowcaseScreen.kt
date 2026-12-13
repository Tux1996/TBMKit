package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.controls.menu.TBMMenuItem
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.presentation.alert.TBMAlert
import com.techbymoe.tbmkit.presentation.alert.TBMAlertAction
import com.techbymoe.tbmkit.presentation.alert.TBMAlertActionStyle
import com.techbymoe.tbmkit.presentation.alert.TBMActionSheet
import com.techbymoe.tbmkit.presentation.banner.TBMBanner
import com.techbymoe.tbmkit.presentation.banner.TBMBannerStyle
import com.techbymoe.tbmkit.presentation.contextmenu.TBMContextMenu
import com.techbymoe.tbmkit.presentation.cover.TBMFullScreenCover
import com.techbymoe.tbmkit.presentation.popover.TBMPopover
import com.techbymoe.tbmkit.presentation.sheet.TBMPresentationDetent
import com.techbymoe.tbmkit.presentation.sheet.TBMSheet
import com.techbymoe.tbmkit.presentation.toast.TBMToastHost
import com.techbymoe.tbmkit.presentation.toast.rememberTBMToastHostState
import kotlinx.coroutines.launch

/** Exercises Phase 5's presentation set: alerts, sheets, covers, popovers, context menu, toast and banner. */
@Composable
fun Phase5ShowcaseScreen() {
    var showAlert by remember { mutableStateOf(false) }
    var showActionSheet by remember { mutableStateOf(false) }
    var showSheet by remember { mutableStateOf(false) }
    var showFullScreenCover by remember { mutableStateOf(false) }
    var showPopover by remember { mutableStateOf(false) }
    var lastAction by remember { mutableStateOf("—") }
    var showBanner by remember { mutableStateOf(true) }
    val toastState = rememberTBMToastHostState()
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            TBMText(text = "Phase 5 — Presentation", style = TBMTheme.typography.largeTitle)
            TBMText(text = "Last action: $lastAction", style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel)

            if (showBanner) {
                TBMBanner(
                    message = "This banner stays docked until dismissed.",
                    style = TBMBannerStyle.Info,
                    onDismiss = { showBanner = false },
                )
            }

            TBMButton(text = "Show alert", style = TBMButtonStyle.Bordered, onClick = { showAlert = true })
            TBMButton(text = "Show action sheet", style = TBMButtonStyle.Bordered, onClick = { showActionSheet = true })
            TBMButton(text = "Show sheet", style = TBMButtonStyle.Bordered, onClick = { showSheet = true })
            TBMButton(text = "Show full-screen cover", style = TBMButtonStyle.Bordered, onClick = { showFullScreenCover = true })

            Row(verticalAlignment = Alignment.CenterVertically) {
                TBMButton(text = "Show popover", style = TBMButtonStyle.Bordered, onClick = { showPopover = true })
                Box {
                    if (showPopover) {
                        TBMPopover(isPresented = true, onDismissRequest = { showPopover = false }) {
                            TBMText(text = "I'm a popover.", style = TBMTheme.typography.footnote)
                        }
                    }
                }
            }

            TBMButton(
                text = "Show toast",
                style = TBMButtonStyle.Bordered,
                onClick = { scope.launch { toastState.show("Saved successfully") } },
            )

            TBMContextMenu(
                items = listOf(
                    TBMMenuItem(label = "Copy") { lastAction = "Context menu: Copy" },
                    TBMMenuItem(label = "Delete", destructive = true) { lastAction = "Context menu: Delete" },
                ),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .background(TBMTheme.colors.secondaryGroupedBackground),
                    contentAlignment = Alignment.Center,
                ) {
                    TBMText(text = "Long-press me", style = TBMTheme.typography.body)
                }
            }
        }

        TBMToastHost(state = toastState)
    }

    TBMAlert(
        isPresented = showAlert,
        title = "Delete Item?",
        message = "This action cannot be undone.",
        onDismissRequest = { showAlert = false },
        actions = listOf(
            TBMAlertAction("Cancel", TBMAlertActionStyle.Cancel) { showAlert = false; lastAction = "Alert: Cancel" },
            TBMAlertAction("Delete", TBMAlertActionStyle.Destructive) { showAlert = false; lastAction = "Alert: Delete" },
        ),
    )

    TBMActionSheet(
        isPresented = showActionSheet,
        onDismissRequest = { showActionSheet = false },
        title = "Choose an option",
        actions = listOf(
            TBMAlertAction("Share") { showActionSheet = false; lastAction = "Action sheet: Share" },
            TBMAlertAction("Delete", TBMAlertActionStyle.Destructive) { showActionSheet = false; lastAction = "Action sheet: Delete" },
        ),
    )

    TBMSheet(
        isPresented = showSheet,
        onDismissRequest = { showSheet = false },
        detents = listOf(TBMPresentationDetent.Medium, TBMPresentationDetent.Large),
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(TBMTheme.spacing.lg)) {
            TBMText(text = "A real draggable sheet", style = TBMTheme.typography.headline)
            TBMText(
                text = "Drag the handle to resize between detents, or drag past the smallest one to dismiss.",
                style = TBMTheme.typography.body,
                color = TBMTheme.colors.secondaryLabel,
            )
        }
    }

    TBMFullScreenCover(isPresented = showFullScreenCover, onDismissRequest = { showFullScreenCover = false }) {
        Column(
            modifier = Modifier.fillMaxSize().padding(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md),
        ) {
            TBMText(text = "Full-screen cover", style = TBMTheme.typography.largeTitle)
            TBMButton(text = "Dismiss", style = TBMButtonStyle.BorderedProminent, onClick = { showFullScreenCover = false })
        }
    }
}
