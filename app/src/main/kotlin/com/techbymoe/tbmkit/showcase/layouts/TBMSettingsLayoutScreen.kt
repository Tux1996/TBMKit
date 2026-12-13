package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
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
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.list.TBMSection
import com.techbymoe.tbmkit.controls.toggle.TBMToggle
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

/**
 * A full iOS-style "Settings" layout demo (spec section 21): the classic
 * grouped-list pattern — a profile row, then sectioned rows each with a
 * colored rounded-square icon badge, matching real iOS Settings. Built
 * entirely from TBMKit components.
 */
@Composable
fun TBMSettingsLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var airplaneMode by remember { mutableStateOf(false) }
    var wifiOn by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = "Settings", collapseFraction = 0f, onBack = onBack)
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(vertical = TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            item {
                TBMSection(
                    rows = listOf(
                        {
                            TBMListRow(
                                title = "TechByMoe",
                                subtitle = "Apple ID, iCloud, Media & Purchases",
                                leading = {
                                    Box(
                                        modifier = Modifier.size(50.dp).clip(TBMContinuousRoundedCornerShape(14.dp)).background(colors.systemGray),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        TBMText("TM", style = TBMTheme.typography.headline, color = Color.White)
                                    }
                                },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                    ),
                )
            }
            item {
                TBMSection(
                    rows = listOf(
                        {
                            TBMListRow(
                                title = "Airplane Mode",
                                leading = { SettingsIconBadge(TBMIcons.Connectivity.AirplaneMode, colors.systemOrange) },
                                trailing = { TBMToggle(checked = airplaneMode, onCheckedChange = { airplaneMode = it }) },
                            )
                        },
                        {
                            TBMListRow(
                                title = "Wi-Fi",
                                subtitle = if (wifiOn) "Home" else null,
                                leading = { SettingsIconBadge(TBMIcons.Networking.Wifi, colors.systemBlue) },
                                showDisclosureChevron = true,
                                onClick = { wifiOn = !wifiOn },
                            )
                        },
                        {
                            TBMListRow(
                                title = "Bluetooth",
                                subtitle = "On",
                                leading = { SettingsIconBadge(TBMIcons.Connectivity.Bluetooth, colors.systemBlue) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                        {
                            TBMListRow(
                                title = "Cellular",
                                leading = { SettingsIconBadge(TBMIcons.Connectivity.Signal, colors.systemGreen) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                    ),
                )
            }
            item {
                TBMSection(
                    rows = listOf(
                        {
                            TBMListRow(
                                title = "Notifications",
                                leading = { SettingsIconBadge(TBMIcons.Communication.Bell, colors.systemRed) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                        {
                            TBMListRow(
                                title = "Sounds & Haptics",
                                leading = { SettingsIconBadge(TBMIcons.Media.Volume, colors.systemPink) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                        {
                            TBMListRow(
                                title = "Screen Time",
                                leading = { SettingsIconBadge(TBMIcons.Productivity.Clock, colors.systemIndigo) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                    ),
                )
            }
            item {
                TBMSection(
                    rows = listOf(
                        {
                            TBMListRow(
                                title = "General",
                                leading = { SettingsIconBadge(TBMIcons.SystemSettings.Gear, colors.systemGray) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                        {
                            TBMListRow(
                                title = "Accessibility",
                                leading = { SettingsIconBadge(TBMIcons.Health.Pulse, colors.systemBlue) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                        {
                            TBMListRow(
                                title = "Privacy & Security",
                                leading = { SettingsIconBadge(TBMIcons.Security.Shield, colors.systemBlue) },
                                showDisclosureChevron = true,
                                onClick = {},
                            )
                        },
                    ),
                )
            }
        }
    }
}

@Composable
private fun SettingsIconBadge(icon: TBMIconDrawer, tint: Color) {
    Box(
        modifier = Modifier.size(29.dp).clip(TBMContinuousRoundedCornerShape(7.dp)).background(tint),
        contentAlignment = Alignment.Center,
    ) {
        TBMIcon(icon, tint = Color.White, size = 18.dp)
    }
}
