package com.techbymoe.tbmkit.controls.toggle

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.shapes.TBMCapsuleShape
import com.techbymoe.tbmkit.core.theme.TBMTheme

private val TrackWidth = 51.dp
private val TrackHeight = 31.dp
private val ThumbDiameter = 27.dp
private val ThumbInset = 2.dp

/**
 * SwiftUI's `Toggle` rendered as an iOS-style switch — a hand-drawn capsule
 * track and circular thumb (not `Modifier.clip` on an Android `Switch`),
 * sized to UIKit's `UISwitch` metrics (51×31pt track, 27pt thumb). The
 * thumb's slide and the track's color both animate with a spring, unless
 * "Reduce Motion" is on, in which case they snap.
 */
@Composable
fun TBMToggle(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    tint: Color = Color.Unspecified,
) {
    val colors = TBMTheme.colors
    val reducedMotion = LocalTBMReducedMotion.current

    val trackColor by animateColorAsState(
        targetValue = if (checked) tint.takeOrElse { colors.systemGreen } else colors.systemFill,
        animationSpec = if (reducedMotion) snap() else tween(durationMillis = 200),
        label = "tbmToggleTrack",
    )
    val thumbFraction by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = if (reducedMotion) {
            snap()
        } else {
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
        },
        label = "tbmToggleThumb",
    )
    val travel = TrackWidth - ThumbDiameter - ThumbInset * 2

    Box(
        modifier = modifier
            .size(width = TrackWidth, height = TrackHeight)
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .clip(TBMCapsuleShape)
            .background(trackColor)
            .tbmSemantics(
                role = Role.Switch,
                stateDescription = if (checked) "On" else "Off",
                enabled = enabled,
            )
            // Only installed when there's a real callback: a `null` onCheckedChange means a caller is
            // deliberately using this as a display-only indicator inside its own clickable row (SwiftUI's
            // own convention for a row-driven Toggle), and `.toggleable()` consumes the tap gesture
            // outright regardless of what its callback does — leaving one here would create a dead zone
            // exactly over the toggle itself, swallowing taps the parent row would otherwise handle.
            .let { base ->
                if (onCheckedChange != null) {
                    base.toggleable(
                        value = checked,
                        enabled = enabled,
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onValueChange = onCheckedChange,
                    )
                } else {
                    base
                }
            },
    ) {
        Box(
            modifier = Modifier
                .padding(ThumbInset)
                .offset { IntOffset((travel * thumbFraction).roundToPx(), 0) }
                .size(ThumbDiameter)
                .shadow(elevation = 1.dp, shape = CircleShape, clip = false)
                .clip(CircleShape)
                .background(Color.White),
        )
    }
}
