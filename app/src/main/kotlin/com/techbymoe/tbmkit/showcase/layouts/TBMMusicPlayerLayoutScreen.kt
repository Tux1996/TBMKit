package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.controls.slider.TBMSlider
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.graphics.gradient.TBMMeshGradient
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.bar.TBMNavigationBar

/**
 * A full iOS-style "Music player" (now-playing) layout demo (spec
 * section 21): album art, transport controls and a scrub slider — built
 * entirely from TBMKit components (a mesh gradient stands in for real
 * album art).
 */
@Composable
fun TBMMusicPlayerLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var isPlaying by remember { mutableStateOf(true) }
    var progress by remember { mutableFloatStateOf(0.35f) }
    var volume by remember { mutableFloatStateOf(0.7f) }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMNavigationBar(title = "Now Playing", onBack = onBack)
        Column(
            modifier = Modifier.fillMaxSize().padding(TBMTheme.spacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            TBMMeshGradient(
                width = 2, height = 2,
                colors = listOf(colors.systemIndigo, colors.systemPink, colors.systemPurple, colors.systemOrange),
                modifier = Modifier.fillMaxWidth().size(260.dp).clip(TBMContinuousRoundedCornerShape(20.dp)),
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                TBMText("Night Drive", style = TBMTheme.typography.title2, color = colors.label)
                TBMText("TechByMoe Synthwave", style = TBMTheme.typography.subheadline, color = colors.secondaryLabel)
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                TBMSlider(value = progress, onValueChange = { progress = it }, modifier = Modifier.fillMaxWidth())
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    TBMText(formatTime(progress * 212), style = TBMTheme.typography.caption1, color = colors.secondaryLabel)
                    TBMText("-${formatTime((1f - progress) * 212)}", style = TBMTheme.typography.caption1, color = colors.secondaryLabel)
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xl)) {
                TransportButton(TBMIcons.Media.SkipBackward, 32.dp, contentDescription = "Previous track") {}
                TransportButton(
                    if (isPlaying) TBMIcons.Media.Pause else TBMIcons.Media.Play,
                    56.dp,
                    filled = true,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                ) { isPlaying = !isPlaying }
                TransportButton(TBMIcons.Media.SkipForward, 32.dp, contentDescription = "Next track") {}
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm), modifier = Modifier.fillMaxWidth()) {
                TBMIcon(TBMIcons.Media.Volume, tint = colors.secondaryLabel, size = 16.dp)
                TBMSlider(value = volume, onValueChange = { volume = it }, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun TransportButton(
    icon: com.techbymoe.tbmkit.icons.TBMIconDrawer,
    size: androidx.compose.ui.unit.Dp,
    contentDescription: String,
    filled: Boolean = false,
    onClick: () -> Unit,
) {
    val colors = TBMTheme.colors
    Box(
        modifier = Modifier.size(size + 16.dp).tbmPressable(contentDescription = contentDescription, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        TBMIcon(icon, tint = colors.label, size = size, filled = filled)
    }
}

private fun formatTime(seconds: Float): String {
    val total = seconds.toInt().coerceAtLeast(0)
    return "${total / 60}:${(total % 60).toString().padStart(2, '0')}"
}
