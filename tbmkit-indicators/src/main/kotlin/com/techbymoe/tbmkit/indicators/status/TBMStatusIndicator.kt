package com.techbymoe.tbmkit.indicators.status

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.shapes.TBMCapsuleShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** A status it can represent — online/available, away, busy/do-not-disturb, or offline. */
enum class TBMStatus { Online, Away, Busy, Offline }

/** A colored dot + optional label — a contact's online status, a connection state, a feature flag. */
@Composable
fun TBMStatusIndicator(
    status: TBMStatus,
    modifier: Modifier = Modifier,
    label: String? = null,
    dotSize: androidx.compose.ui.unit.Dp = 8.dp,
) {
    val colors = TBMTheme.colors
    val color = when (status) {
        TBMStatus.Online -> colors.systemGreen
        TBMStatus.Away -> colors.systemYellow
        TBMStatus.Busy -> colors.systemRed
        TBMStatus.Offline -> colors.systemGray
    }
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs), verticalAlignment = Alignment.CenterVertically) {
        androidx.compose.foundation.layout.Box(modifier = Modifier.size(dotSize).background(color, TBMCapsuleShape))
        if (label != null) {
            TBMText(label, style = TBMTheme.typography.footnote)
        }
    }
}
