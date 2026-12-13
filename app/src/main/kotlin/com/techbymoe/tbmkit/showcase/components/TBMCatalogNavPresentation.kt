package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.navigation.bar.TBMBackButton
import com.techbymoe.tbmkit.navigation.breadcrumb.TBMBreadcrumb
import com.techbymoe.tbmkit.navigation.breadcrumb.TBMBreadcrumbItem
import com.techbymoe.tbmkit.presentation.alert.TBMAlert
import com.techbymoe.tbmkit.presentation.alert.TBMAlertAction
import com.techbymoe.tbmkit.presentation.alert.TBMAlertActionStyle
import com.techbymoe.tbmkit.presentation.banner.TBMBanner
import com.techbymoe.tbmkit.presentation.banner.TBMBannerStyle
import com.techbymoe.tbmkit.presentation.toast.TBMToastHost
import com.techbymoe.tbmkit.presentation.toast.rememberTBMToastHostState
import kotlinx.coroutines.launch

internal val NavigationCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "breadcrumb",
        name = "TBMBreadcrumb",
        category = "Navigation",
        description = "A row of tappable path segments showing where the user is in a hierarchy.",
        usageCode = """
            TBMBreadcrumb(items = listOf(
                TBMBreadcrumbItem("Home") { /* ... */ },
                TBMBreadcrumbItem("Settings"),
            ))
        """.trimIndent(),
        accessibilityNotes = "Each segment with an onClick exposes Role.Button; the final (current) segment is plain text.",
        preview = {
            var last by remember { mutableStateOf("—") }
            TBMBreadcrumb(
                items = listOf(
                    TBMBreadcrumbItem("Home") { last = "Home" },
                    TBMBreadcrumbItem("Library") { last = "Library" },
                    TBMBreadcrumbItem("Components"),
                ),
            )
        },
    ),
    TBMComponentCatalogEntry(
        id = "back-button",
        name = "TBMBackButton",
        category = "Navigation",
        description = "The chevron-and-label back button real iOS navigation bars show, used by TBMNavigationBar/TBMLargeTitleNavigationBar.",
        usageCode = """
            TBMBackButton(onClick = { navState.pop() }, label = "Back")
        """.trimIndent(),
        accessibilityNotes = "Content description defaults to 'Back' when no label is given.",
        preview = {
            var taps by remember { mutableStateOf(0) }
            TBMBackButton(onClick = { taps++ }, label = if (taps == 0) "Back" else "Tapped $taps")
        },
    ),
)

internal val PresentationCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "alert",
        name = "TBMAlert",
        category = "Presentation",
        description = "SwiftUI's Alert — a centered dialog with a title, message and up to a few action buttons.",
        usageCode = """
            TBMAlert(
                isPresented = visible,
                title = "Delete Item?",
                actions = listOf(
                    TBMAlertAction("Cancel", TBMAlertActionStyle.Cancel) {},
                    TBMAlertAction("Delete", TBMAlertActionStyle.Destructive) {},
                ),
                onDismissRequest = { visible = false },
            )
        """.trimIndent(),
        accessibilityNotes = "Rendered in a real Dialog, so TalkBack's focus is trapped inside it until dismissed, matching system alert behavior.",
        preview = {
            var visible by remember { mutableStateOf(false) }
            TBMButton(text = "Show alert", style = TBMButtonStyle.Bordered, onClick = { visible = true })
            TBMAlert(
                isPresented = visible,
                title = "Delete Item?",
                message = "This can't be undone.",
                actions = listOf(
                    TBMAlertAction("Cancel", TBMAlertActionStyle.Cancel) { visible = false },
                    TBMAlertAction("Delete", TBMAlertActionStyle.Destructive) { visible = false },
                ),
                onDismissRequest = { visible = false },
            )
        },
    ),
    TBMComponentCatalogEntry(
        id = "toast",
        name = "TBMToastHost",
        category = "Presentation",
        description = "A transient, auto-dismissing overlay message — distinct from TBMBanner's persistent docked one.",
        usageCode = """
            val toastState = rememberTBMToastHostState()
            TBMToastHost(state = toastState)
            // elsewhere: scope.launch { toastState.show("Saved") }
        """.trimIndent(),
        accessibilityNotes = "Announced as a live region when it appears; auto-dismisses on its own timer rather than requiring a dismiss action.",
        preview = {
            val toastState = rememberTBMToastHostState()
            val scope = rememberCoroutineScope()
            Box(modifier = Modifier.height(100.dp)) {
                TBMButton(
                    text = "Show toast",
                    style = TBMButtonStyle.Bordered,
                    onClick = { scope.launch { toastState.show("Saved successfully") } },
                )
                TBMToastHost(state = toastState)
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "banner",
        name = "TBMBanner",
        category = "Presentation",
        description = "A persistent, inline status banner that stays docked in the layout until dismissed — a form's top, a list's header.",
        usageCode = """
            TBMBanner(
                message = "This banner stays docked until dismissed.",
                style = TBMBannerStyle.Info,
                onDismiss = { visible = false },
            )
        """.trimIndent(),
        accessibilityNotes = "The dismiss button (when provided) is independently labeled 'Dismiss' for TalkBack.",
        preview = {
            var visible by remember { mutableStateOf(true) }
            if (visible) {
                TBMBanner(message = "This banner stays docked until dismissed.", style = TBMBannerStyle.Info, onDismiss = { visible = false })
            } else {
                TBMButton(text = "Show banner", style = TBMButtonStyle.Plain, onClick = { visible = true })
            }
        },
    ),
)
