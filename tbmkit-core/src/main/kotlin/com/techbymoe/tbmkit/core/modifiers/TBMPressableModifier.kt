package com.techbymoe.tbmkit.core.modifiers

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.accessibility.tbmMinimumTouchTarget
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.gestures.rememberTBMPressed

/**
 * The press feedback shared by every interactive TBMKit control: a slight
 * spring-based scale-down plus a dimmed opacity while pressed, no ripple
 * (iOS has none), a reserved 48dp touch target, and TalkBack semantics —
 * so `TBMButton`, `TBMToggle`, list rows and the rest all feel the same
 * without reimplementing this chain. Honors "Reduce Motion" by snapping
 * instead of springing.
 */
@Composable
fun Modifier.tbmPressable(
    enabled: Boolean = true,
    scaleDown: Float = 0.96f,
    pressedOpacity: Float = 0.7f,
    role: Role? = Role.Button,
    contentDescription: String? = null,
    onClick: () -> Unit,
): Modifier {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by rememberTBMPressed(interactionSource)
    val reducedMotion = LocalTBMReducedMotion.current

    val targetScale = if (isPressed && enabled) scaleDown else 1f
    val targetAlpha = if (isPressed && enabled) pressedOpacity else 1f
    val animationSpec = if (reducedMotion) {
        snap<Float>()
    } else {
        spring<Float>(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh)
    }

    val scale by animateFloatAsState(targetScale, animationSpec, label = "tbmPressableScale")
    val alpha by animateFloatAsState(targetAlpha, animationSpec, label = "tbmPressableAlpha")

    return this
        .tbmMinimumTouchTarget()
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
            this.alpha = alpha
        }
        .tbmSemantics(role = role, contentDescription = contentDescription, enabled = enabled)
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            enabled = enabled,
            onClick = onClick,
        )
}
