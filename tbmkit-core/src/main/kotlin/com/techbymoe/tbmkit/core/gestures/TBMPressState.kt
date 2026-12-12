package com.techbymoe.tbmkit.core.gestures

import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

/**
 * Tracks whether [interactionSource] currently reports a live press, for
 * drawing the scale/opacity "press down" feedback every interactive
 * TBMKit control shares. Exists separately from
 * `collectIsPressedAsState()` so TBMKit's press feedback can evolve (for
 * example to distinguish a press that is about to be cancelled by a drag)
 * without every control reimplementing the collection logic.
 */
@Composable
fun rememberTBMPressed(interactionSource: InteractionSource): State<Boolean> {
    val isPressed = remember(interactionSource) { mutableStateOf(false) }
    LaunchedEffect(interactionSource) {
        val pressed = mutableSetOf<PressInteraction.Press>()
        interactionSource.interactions.collect { interaction ->
            when (interaction) {
                is PressInteraction.Press -> pressed.add(interaction)
                is PressInteraction.Release -> pressed.remove(interaction.press)
                is PressInteraction.Cancel -> pressed.remove(interaction.press)
            }
            isPressed.value = pressed.isNotEmpty()
        }
    }
    return isPressed
}
