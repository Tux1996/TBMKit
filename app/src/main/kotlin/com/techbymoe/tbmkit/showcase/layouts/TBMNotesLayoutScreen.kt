package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.card.TBMCard
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.list.TBMSection
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar
import com.techbymoe.tbmkit.presentation.sheet.TBMBottomSheet
import com.techbymoe.tbmkit.presentation.sheet.TBMPresentationDetent

private data class NotesMenuItem(val label: String, val icon: TBMIconDrawer, val selected: Boolean = false)

private val NotesMenuItems = listOf(
    NotesMenuItem("All Notes", TBMIcons.Files.Document, selected = true),
    NotesMenuItem("Favorites", TBMIcons.Productivity.Star),
    NotesMenuItem("Pinned", TBMIcons.Productivity.Pin),
    NotesMenuItem("Locked", TBMIcons.SmartHome.Lock),
    NotesMenuItem("Recently Deleted", TBMIcons.Files.Trash),
)

/**
 * A full iOS-style "Notes" layout demo (spec section 21's Layouts tab),
 * modeled directly on real reference screenshots the user supplied: the
 * Notes app's Folders root screen (large title, a dismissible
 * notification card, Shared/iCloud sections) and its folder-menu sheet
 * ("True Notes"). Built entirely from TBMKit components — no stock
 * Android widgets.
 */
@Composable
fun TBMNotesLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var bannerVisible by remember { mutableStateOf(true) }
    var menuVisible by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(
            title = "Folders",
            collapseFraction = 0f,
            onBack = onBack,
            trailing = {
                Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                    TBMIcon(TBMIcons.Productivity.Pencil, tint = colors.accent, contentDescription = "New Folder")
                }
            },
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            if (bannerVisible) {
                item {
                    TBMCard(modifier = Modifier.fillMaxWidth()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                            Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(colors.systemFill), contentAlignment = Alignment.Center) {
                                TBMIcon(TBMIcons.Communication.Bell, tint = colors.secondaryLabel, size = 18.dp)
                            }
                            TBMText(
                                text = "Do you want to be notified when mentioned in shared notes?",
                                style = TBMTheme.typography.footnote,
                                color = colors.label,
                                modifier = Modifier.weight(1f),
                            )
                            Box(
                                modifier = Modifier.size(20.dp).tbmPressable(contentDescription = "Dismiss", onClick = { bannerVisible = false }),
                                contentAlignment = Alignment.Center,
                            ) {
                                TBMText(text = "✕", style = TBMTheme.typography.caption2, color = colors.tertiaryLabel)
                            }
                        }
                        TBMButton(
                            text = "Go to Settings",
                            style = TBMButtonStyle.Plain,
                            onClick = {},
                            modifier = Modifier.padding(top = TBMTheme.spacing.xs),
                        )
                    }
                }
            }
            item {
                TBMSection(
                    rows = listOf(
                        {
                            TBMListRow(
                                title = "Shared",
                                leading = {
                                    Box(modifier = Modifier.size(28.dp).clip(CircleShape).background(colors.systemBlue), contentAlignment = Alignment.Center) {
                                        TBMIcon(TBMIcons.Communication.People, tint = androidx.compose.ui.graphics.Color.White, size = 16.dp)
                                    }
                                },
                                trailing = { TBMText("1", style = TBMTheme.typography.body, color = colors.secondaryLabel) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                    ),
                )
            }
            item {
                TBMSection(
                    header = "iCloud",
                    rows = listOf(
                        {
                            TBMListRow(
                                title = "Notes",
                                leading = { TBMIcon(TBMIcons.Files.Folder, tint = colors.systemYellow, size = 24.dp) },
                                trailing = { TBMText("51", style = TBMTheme.typography.body, color = colors.secondaryLabel) },
                                showDisclosureChevron = true,
                                onClick = { menuVisible = true },
                            )
                        },
                    ),
                )
            }
        }
    }

    TBMBottomSheet(isPresented = menuVisible, onDismissRequest = { menuVisible = false }, detent = TBMPresentationDetent.Medium) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = TBMTheme.spacing.lg)) {
            TBMText(
                text = "True Notes",
                style = TBMTheme.typography.largeTitle.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
                color = colors.label,
                modifier = Modifier.padding(vertical = TBMTheme.spacing.lg),
            )
            TBMCard(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(0.dp)) {
                NotesMenuItems.forEach { item ->
                    TBMListRow(
                        title = item.label,
                        leading = { TBMIcon(item.icon, tint = if (item.selected) colors.systemBlue else colors.label, filled = item.selected, size = 22.dp) },
                        onClick = { menuVisible = false },
                    )
                }
            }
            TBMCard(modifier = Modifier.fillMaxWidth().padding(top = TBMTheme.spacing.lg), contentPadding = PaddingValues(0.dp)) {
                TBMListRow(
                    title = "Settings",
                    leading = { TBMIcon(TBMIcons.SystemSettings.Gear, tint = colors.label, size = 22.dp) },
                    onClick = { menuVisible = false },
                )
            }
        }
    }
}
