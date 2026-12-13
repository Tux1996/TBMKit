package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.TBMIcons

private data class IconEntry(val name: String, val drawer: TBMIconDrawer)

/** Renders every TBMIcons entry in a labeled grid — the render-verify pass for Phase 6f's icon set, catching any invisible/degenerate glyph at a glance. */
@Composable
fun Phase6fShowcaseScreen() {
    val spacing = TBMTheme.spacing
    val entries = buildList {
        addAll(
            listOf(
                "ChevronRight" to TBMIcons.Navigation.ChevronRight, "ChevronLeft" to TBMIcons.Navigation.ChevronLeft,
                "ChevronUp" to TBMIcons.Navigation.ChevronUp, "ChevronDown" to TBMIcons.Navigation.ChevronDown,
                "ArrowRight" to TBMIcons.Navigation.ArrowRight, "ArrowLeft" to TBMIcons.Navigation.ArrowLeft,
                "Menu" to TBMIcons.Navigation.Menu, "Close" to TBMIcons.Navigation.Close,
                "Search" to TBMIcons.Navigation.Search, "Home" to TBMIcons.Navigation.Home,
            ),
        )
        addAll(
            listOf(
                "Mail" to TBMIcons.Communication.Mail, "MessageBubble" to TBMIcons.Communication.MessageBubble,
                "Phone" to TBMIcons.Communication.Phone, "Video" to TBMIcons.Communication.Video,
                "Share" to TBMIcons.Communication.Share, "Bell" to TBMIcons.Communication.Bell,
            ),
        )
        addAll(
            listOf(
                "Play" to TBMIcons.Media.Play, "Pause" to TBMIcons.Media.Pause, "Stop" to TBMIcons.Media.Stop,
                "SkipForward" to TBMIcons.Media.SkipForward, "SkipBackward" to TBMIcons.Media.SkipBackward,
                "Volume" to TBMIcons.Media.Volume, "Camera" to TBMIcons.Media.Camera,
                "Image" to TBMIcons.Media.Image, "Music" to TBMIcons.Media.Music,
            ),
        )
        addAll(
            listOf(
                "Folder" to TBMIcons.Files.Folder, "Document" to TBMIcons.Files.Document,
                "Download" to TBMIcons.Files.Download, "Upload" to TBMIcons.Files.Upload,
                "Trash" to TBMIcons.Files.Trash, "Copy" to TBMIcons.Files.Copy,
            ),
        )
        addAll(
            listOf(
                "Wifi" to TBMIcons.Networking.Wifi, "Globe" to TBMIcons.Networking.Globe,
                "Link" to TBMIcons.Networking.Link, "CloudUpload" to TBMIcons.Networking.CloudUpload,
                "CloudDownload" to TBMIcons.Networking.CloudDownload,
            ),
        )
        addAll(
            listOf(
                "Bluetooth" to TBMIcons.Connectivity.Bluetooth, "AirplaneMode" to TBMIcons.Connectivity.AirplaneMode,
                "Signal" to TBMIcons.Connectivity.Signal, "Battery" to TBMIcons.Connectivity.Battery,
            ),
        )
        addAll(
            listOf(
                "Lightbulb" to TBMIcons.SmartHome.Lightbulb, "Thermostat" to TBMIcons.SmartHome.Thermostat,
                "Lock" to TBMIcons.SmartHome.Lock, "Speaker" to TBMIcons.SmartHome.Speaker,
            ),
        )
        addAll(
            listOf(
                "Shield" to TBMIcons.Security.Shield, "Key" to TBMIcons.Security.Key,
                "Eye" to TBMIcons.Security.Eye, "EyeOff" to TBMIcons.Security.EyeOff,
            ),
        )
        addAll(
            listOf(
                "CreditCard" to TBMIcons.Finance.CreditCard, "Wallet" to TBMIcons.Finance.Wallet,
                "Receipt" to TBMIcons.Finance.Receipt, "Chart" to TBMIcons.Finance.Chart,
            ),
        )
        addAll(
            listOf(
                "Cart" to TBMIcons.Shopping.Cart, "Bag" to TBMIcons.Shopping.Bag,
                "Tag" to TBMIcons.Shopping.Tag, "Gift" to TBMIcons.Shopping.Gift,
            ),
        )
        addAll(
            listOf(
                "Gear" to TBMIcons.SystemSettings.Gear, "Sliders" to TBMIcons.SystemSettings.Sliders,
                "Toggle" to TBMIcons.SystemSettings.Toggle, "Info" to TBMIcons.SystemSettings.Info,
            ),
        )
        addAll(
            listOf(
                "Code" to TBMIcons.Development.Code, "Terminal" to TBMIcons.Development.Terminal,
                "Bug" to TBMIcons.Development.Bug, "GitBranch" to TBMIcons.Development.GitBranch,
            ),
        )
        addAll(
            listOf(
                "Laptop" to TBMIcons.Hardware.Laptop, "Desktop" to TBMIcons.Hardware.Desktop,
                "Keyboard" to TBMIcons.Hardware.Keyboard, "Printer" to TBMIcons.Hardware.Printer,
            ),
        )
        addAll(
            listOf(
                "Car" to TBMIcons.Transportation.Car, "Bus" to TBMIcons.Transportation.Bus,
                "Bike" to TBMIcons.Transportation.Bike,
            ),
        )
        addAll(
            listOf(
                "Heart" to TBMIcons.Health.Heart, "Pulse" to TBMIcons.Health.Pulse,
                "Pill" to TBMIcons.Health.Pill, "Thermometer" to TBMIcons.Health.Thermometer,
            ),
        )
        addAll(
            listOf(
                "Calendar" to TBMIcons.Productivity.Calendar, "Clock" to TBMIcons.Productivity.Clock,
                "CheckCircle" to TBMIcons.Productivity.CheckCircle, "ListBullet" to TBMIcons.Productivity.ListBullet,
                "Pencil" to TBMIcons.Productivity.Pencil, "Star" to TBMIcons.Productivity.Star,
            ),
        )
    }.map { (name, drawer) -> IconEntry(name, drawer) }

    Column(modifier = Modifier.padding(top = spacing.lg)) {
        TBMText(
            "Phase 6f — Icons (${entries.size})",
            style = TBMTheme.typography.largeTitle,
            modifier = Modifier.padding(horizontal = spacing.lg),
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(5),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(spacing.lg),
            verticalArrangement = Arrangement.spacedBy(spacing.lg),
            horizontalArrangement = Arrangement.spacedBy(spacing.sm),
        ) {
            items(entries) { entry ->
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    TBMIcon(icon = entry.drawer, size = 28.dp, contentDescription = entry.name)
                    TBMText(entry.name, style = TBMTheme.typography.caption2)
                }
            }
        }
    }
}
