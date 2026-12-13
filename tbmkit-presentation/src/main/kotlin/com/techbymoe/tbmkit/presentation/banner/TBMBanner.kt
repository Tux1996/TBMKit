package com.techbymoe.tbmkit.presentation.banner

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** Which semantic color a [TBMBanner] tints itself with. */
enum class TBMBannerStyle { Info, Warning, Error, Success }

/**
 * A persistent, inline status banner — distinct from [com.techbymoe.tbmkit.presentation.toast.TBMToastHost]'s
 * transient overlay in that it stays docked in the layout (a form's top, a
 * list's header) until [onDismiss] is used, rather than auto-dismissing.
 */
@Composable
fun TBMBanner(
    message: String,
    modifier: Modifier = Modifier,
    style: TBMBannerStyle = TBMBannerStyle.Info,
    onDismiss: (() -> Unit)? = null,
) {
    val colors = TBMTheme.colors
    val tint = when (style) {
        TBMBannerStyle.Info -> colors.systemBlue
        TBMBannerStyle.Warning -> colors.systemOrange
        TBMBannerStyle.Error -> colors.systemRed
        TBMBannerStyle.Success -> colors.systemGreen
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(TBMTheme.shapes.medium)
            .background(tint.copy(alpha = 0.15f))
            .padding(TBMTheme.spacing.md),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
    ) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(tint))
        TBMText(
            text = message,
            style = TBMTheme.typography.footnote,
            color = colors.label,
            modifier = Modifier.weight(1f),
        )
        onDismiss?.let {
            Box(
                modifier = Modifier.size(20.dp).tbmPressable(contentDescription = "Dismiss", onClick = it),
                contentAlignment = Alignment.Center,
            ) {
                TBMText(text = "✕", style = TBMTheme.typography.caption2, color = colors.secondaryLabel)
            }
        }
    }
}
