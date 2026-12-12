package com.techbymoe.tbmkit.core.modifiers

import androidx.compose.ui.Modifier

/**
 * Conditionally chains [block] onto this [Modifier]. Lets call sites write
 * `Modifier.thenIf(isDestructive) { background(Color.Red) }` instead of an
 * external if/else around the whole modifier chain.
 */
inline fun Modifier.thenIf(condition: Boolean, block: Modifier.() -> Modifier): Modifier =
    if (condition) this.block() else this
