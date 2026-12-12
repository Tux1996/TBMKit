package com.techbymoe.tbmkit.core.accessibility

import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription

/**
 * One consistent entry point for TalkBack semantics, so every TBMKit
 * component — including Canvas-drawn ones with no built-in semantics of
 * their own, like gauges and progress rings — describes itself the same
 * way: a [role], what it is ([contentDescription]), and what state it's
 * currently in ([stateDescription]).
 */
fun Modifier.tbmSemantics(
    role: Role? = null,
    contentDescription: String? = null,
    stateDescription: String? = null,
    enabled: Boolean = true,
): Modifier = this.semantics(mergeDescendants = true) {
    role?.let { this.role = it }
    contentDescription?.let { this.contentDescription = it }
    stateDescription?.let { this.stateDescription = it }
    if (!enabled) disabled()
}
