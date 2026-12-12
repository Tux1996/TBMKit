package com.techbymoe.tbmkit.controls.link

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextDecoration
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Link(_:destination:)` — underlined, accent-colored text that
 * opens [url] via a real `ACTION_VIEW` intent (whatever app the device has
 * registered for it), not a no-op placeholder.
 */
@Composable
fun TBMLink(text: String, url: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    TBMText(
        text = text,
        modifier = modifier
            .tbmSemantics(role = Role.Button, contentDescription = text, enabled = true)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
            ) {
                runCatching {
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }
            },
        style = TBMTheme.typography.body.copy(textDecoration = TextDecoration.Underline),
        color = TBMTheme.colors.accent,
    )
}
