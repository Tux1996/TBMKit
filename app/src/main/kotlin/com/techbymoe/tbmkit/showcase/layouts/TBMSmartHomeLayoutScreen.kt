package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

/**
 * A full iOS-style "Smart home dashboard" layout demo (spec section 21's
 * Layouts tab), modeled directly on a real Home-app reference screenshot
 * the user supplied: large title, status chips (Lights/Speakers &
 * TVs/Energy), and per-room accessory tiles. Built entirely from TBMKit
 * components — no stock Android widgets.
 */
@Composable
fun TBMSmartHomeLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var backDoorOn by remember { mutableStateOf(true) }
    var livingRoomLampOn by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(
            title = "My Home",
            collapseFraction = 0f,
            onBack = onBack,
            trailing = { TBMIcon(TBMIcons.Navigation.Menu, tint = colors.accent, contentDescription = "Add Accessory") },
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xl),
        ) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                    StatusChip(title = "Lights", subtitle = "1 On", icon = TBMIcons.SmartHome.Lightbulb, tint = colors.systemYellow)
                    StatusChip(title = "Speakers & TVs", subtitle = "All Off", icon = TBMIcons.Hardware.Desktop, tint = colors.secondaryLabel)
                    StatusChip(title = "Energy", subtitle = "Cleaner", icon = TBMIcons.SmartHome.Bolt, tint = colors.systemGreen)
                }
            }
            item {
                RoomSection(title = "Back Door") {
                    AccessoryTile(
                        title = "Back Door",
                        subtitle = if (backDoorOn) "100%" else "Off",
                        icon = TBMIcons.SmartHome.Lightbulb,
                        active = backDoorOn,
                        activeColor = colors.systemYellow,
                        modifier = Modifier.fillMaxWidth().tbmPressable(contentDescription = "Back Door light") { backDoorOn = !backDoorOn },
                    )
                }
            }
            item {
                RoomSection(title = "Bedroom") {
                    AccessoryTile(
                        title = "Moe's Roku TV",
                        subtitle = "Off",
                        icon = TBMIcons.Hardware.Desktop,
                        active = false,
                        activeColor = colors.systemBlue,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
            item {
                RoomSection(title = "Living Room") {
                    Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                        AccessoryTile(
                            title = "Moe's TCL",
                            subtitle = "No Response",
                            icon = TBMIcons.Hardware.Desktop,
                            active = false,
                            warning = true,
                            activeColor = colors.systemBlue,
                            modifier = Modifier.weight(1f),
                        )
                        AccessoryTile(
                            title = "Living Room",
                            subtitle = if (livingRoomLampOn) "On" else "Off",
                            icon = TBMIcons.SmartHome.Lightbulb,
                            active = livingRoomLampOn,
                            activeColor = colors.systemYellow,
                            modifier = Modifier.weight(1f).tbmPressable(contentDescription = "Living Room lamp") { livingRoomLampOn = !livingRoomLampOn },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RoomSection(title: String, content: @Composable () -> Unit) {
    val colors = TBMTheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs)) {
            TBMText(title, style = TBMTheme.typography.title3.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), color = colors.label)
            TBMIcon(TBMIcons.Navigation.ChevronRight, tint = colors.tertiaryLabel, size = 16.dp)
        }
        content()
    }
}

@Composable
private fun StatusChip(title: String, subtitle: String, icon: TBMIconDrawer, tint: Color) {
    val colors = TBMTheme.colors
    Row(
        modifier = Modifier
            .clip(TBMTheme.shapes.large)
            .background(colors.secondaryBackground)
            .padding(horizontal = TBMTheme.spacing.md, vertical = TBMTheme.spacing.sm),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs),
    ) {
        TBMIcon(icon, tint = tint, size = 18.dp)
        Column {
            TBMText(title, style = TBMTheme.typography.footnote.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold), color = colors.label)
            TBMText(subtitle, style = TBMTheme.typography.caption1, color = colors.secondaryLabel)
        }
    }
}

@Composable
private fun AccessoryTile(
    title: String,
    subtitle: String,
    icon: TBMIconDrawer,
    active: Boolean,
    activeColor: Color,
    modifier: Modifier = Modifier,
    warning: Boolean = false,
) {
    val colors = TBMTheme.colors
    val background = if (active) activeColor.copy(alpha = 0.18f) else colors.secondaryBackground
    Column(
        modifier = modifier
            .clip(TBMContinuousRoundedCornerShape(18.dp))
            .background(background)
            .height(96.dp)
            .padding(TBMTheme.spacing.md),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Box(
            modifier = Modifier.size(32.dp).clip(CircleShape).background(if (active) activeColor else colors.tertiaryLabel.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center,
        ) {
            TBMIcon(icon, tint = if (active) Color.White else colors.secondaryLabel, size = 18.dp)
        }
        Column {
            TBMText(title, style = TBMTheme.typography.footnote.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold), color = colors.label)
            TBMText(subtitle, style = TBMTheme.typography.caption1, color = if (warning) colors.systemOrange else colors.secondaryLabel)
        }
    }
}
