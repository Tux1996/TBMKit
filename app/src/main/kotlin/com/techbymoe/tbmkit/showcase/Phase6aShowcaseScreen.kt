package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.graphics.gradient.TBMAngularGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMLinearGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMMeshGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMRadialGradient
import com.techbymoe.tbmkit.graphics.image.TBMAsyncImage
import com.techbymoe.tbmkit.graphics.shapes.TBMCapsule
import com.techbymoe.tbmkit.graphics.shapes.TBMCircle
import com.techbymoe.tbmkit.graphics.shapes.TBMEllipse
import com.techbymoe.tbmkit.graphics.shapes.TBMRectangle
import com.techbymoe.tbmkit.graphics.shapes.TBMRoundedRectangle
import com.techbymoe.tbmkit.graphics.shapes.TBMUnevenRoundedRectangle
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.graphics.SolidColor

/** Exercises Phase 6a's graphics set: shapes, gradients, mesh gradient, and async image loading. */
@Composable
fun Phase6aShowcaseScreen() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.lg),
    ) {
        TBMText("Phase 6a — Graphics engine", style = TBMTheme.typography.largeTitle)

        TBMText("Shapes", style = TBMTheme.typography.headline)
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.md)) {
            TBMRectangle(modifier = Modifier.size(56.dp))
            TBMRoundedRectangle(cornerRadius = 14.dp, modifier = Modifier.size(56.dp))
            TBMUnevenRoundedRectangle(topLeading = 20.dp, topTrailing = 20.dp, modifier = Modifier.size(56.dp))
            TBMCircle(modifier = Modifier.size(56.dp))
            TBMEllipse(modifier = Modifier.size(width = 70.dp, height = 44.dp))
            TBMCapsule(modifier = Modifier.size(width = 70.dp, height = 36.dp))
        }

        TBMText("Stroked shapes", style = TBMTheme.typography.headline)
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.md)) {
            TBMRoundedRectangle(
                cornerRadius = 14.dp,
                modifier = Modifier.size(56.dp),
                fill = SolidColor(Color.Transparent),
                strokeColor = colors.systemBlue,
                strokeWidth = 2.dp,
            )
            TBMCircle(
                modifier = Modifier.size(56.dp),
                fill = SolidColor(Color.Transparent),
                strokeColor = colors.systemGreen,
                strokeWidth = 2.dp,
            )
        }

        TBMText("Gradients", style = TBMTheme.typography.headline)
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.md)) {
            TBMRoundedRectangle(
                cornerRadius = 14.dp,
                modifier = Modifier.size(80.dp),
                fill = TBMLinearGradient(listOf(colors.systemBlue, colors.systemPurple)),
            )
            TBMRoundedRectangle(
                cornerRadius = 14.dp,
                modifier = Modifier.size(80.dp),
                fill = TBMRadialGradient(listOf(colors.systemYellow, colors.systemOrange, colors.systemRed)),
            )
            TBMRoundedRectangle(
                cornerRadius = 14.dp,
                modifier = Modifier.size(80.dp),
                fill = TBMAngularGradient(listOf(colors.systemPink, colors.systemPurple, colors.systemBlue, colors.systemPink)),
            )
        }

        TBMText("Mesh gradient", style = TBMTheme.typography.headline)
        TBMMeshGradient(
            width = 3,
            height = 3,
            colors = listOf(
                colors.systemPurple, colors.systemPink, colors.systemOrange,
                colors.systemBlue, colors.systemTeal, colors.systemYellow,
                colors.systemIndigo, colors.systemGreen, colors.systemRed,
            ),
            modifier = Modifier.fillMaxWidth().height(140.dp),
        )

        TBMText("Async image (real network load)", style = TBMTheme.typography.headline)
        TBMAsyncImage(
            url = "https://picsum.photos/seed/tbmkit/400/300",
            contentDescription = "A random photo, loaded over the network",
            modifier = Modifier.fillMaxWidth().height(180.dp),
            placeholder = {
                Box(
                    modifier = Modifier.fillMaxWidth().height(180.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    TBMText("Loading…", style = TBMTheme.typography.footnote)
                }
            },
        )
    }
}
