package com.techbymoe.tbmkit.navigation.bar

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's large-title navigation bar — the title starts large below the
 * compact bar and collapses into the compact bar's own title as the
 * content underneath scrolls. [collapseFraction] (0f at the top, 1f fully
 * collapsed) is supplied by the caller, since this component doesn't own
 * the content's scroll state itself; [rememberTBMLargeTitleCollapseFraction]
 * computes it from a real `ScrollState`.
 */
@Composable
fun TBMLargeTitleNavigationBar(
    title: String,
    collapseFraction: Float,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    backLabel: String? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    val colors = TBMTheme.colors
    val fraction = collapseFraction.coerceIn(0f, 1f)

    Column(modifier = modifier.fillMaxWidth().background(colors.background)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 44.dp)
                .padding(horizontal = TBMTheme.spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier.widthIn(min = 44.dp)) {
                onBack?.let { TBMBackButton(onClick = it, label = backLabel) }
            }
            TBMText(
                text = title,
                style = TBMTheme.typography.headline,
                color = colors.label,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f).graphicsLayer { alpha = fraction },
            )
            Box(modifier = Modifier.widthIn(min = 44.dp), contentAlignment = Alignment.CenterEnd) {
                trailing?.invoke()
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(lerp(0.dp, 52.dp, 1f - fraction))
                .padding(horizontal = TBMTheme.spacing.lg),
            contentAlignment = Alignment.CenterStart,
        ) {
            TBMText(
                text = title,
                // UINavigationBar's actual large title defaults to a *bold*
                // system font — distinct from the "Large Title" Dynamic
                // Type style itself, which HIG documents as Regular weight
                // for general body use (see TBMTypography.largeTitle). A
                // navigation bar's own large title is specifically bold in
                // real iOS; using the Regular-weight token as-is here read
                // visibly lighter than the real thing.
                style = TBMTheme.typography.largeTitle.copy(fontWeight = FontWeight.Bold),
                color = colors.label,
                modifier = Modifier.graphicsLayer { alpha = 1f - fraction },
            )
        }
        TBMDivider()
    }
}

/**
 * Converts a plain vertical [ScrollState] into the 0f..1f fraction
 * [TBMLargeTitleNavigationBar] expects, collapsing over [collapseDistance]
 * of scroll.
 */
@Composable
fun rememberTBMLargeTitleCollapseFraction(scrollState: ScrollState, collapseDistance: Float = 150f): Float {
    val fraction by remember {
        derivedStateOf { (scrollState.value / collapseDistance).coerceIn(0f, 1f) }
    }
    return fraction
}
