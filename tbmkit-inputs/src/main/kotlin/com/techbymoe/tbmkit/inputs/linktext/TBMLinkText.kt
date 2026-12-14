package com.techbymoe.tbmkit.inputs.linktext

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import com.techbymoe.tbmkit.core.theme.TBMTheme

private const val LinkAnnotationTag = "tbmLink"

/**
 * Inline clickable links inside a paragraph — "By continuing, you agree to
 * the Terms and Privacy Policy." [links] maps each exact substring of
 * [text] that should be a link to the action it performs. Built on
 * `BasicText`'s `onTextLayout` plus manual tap-position hit-testing
 * (Compose's modern recommended pattern), not the deprecated
 * `ClickableText`.
 */
@Composable
fun TBMLinkText(
    text: String,
    links: Map<String, () -> Unit>,
    modifier: Modifier = Modifier,
    style: TextStyle = TBMTheme.typography.footnote,
    color: Color = TBMTheme.colors.secondaryLabel,
) {
    val accent = TBMTheme.colors.accent
    val annotated = remember(text, links, color, accent) {
        buildAnnotatedString {
            append(text)
            addStyle(SpanStyle(color = color), 0, text.length)
            links.keys.forEach { linkText ->
                var searchFrom = 0
                while (true) {
                    val start = text.indexOf(linkText, searchFrom)
                    if (start < 0) break
                    val end = start + linkText.length
                    addStyle(SpanStyle(color = accent, textDecoration = TextDecoration.Underline), start, end)
                    addStringAnnotation(tag = LinkAnnotationTag, annotation = linkText, start = start, end = end)
                    searchFrom = end
                }
            }
        }
    }
    var layoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }

    BasicText(
        text = annotated,
        modifier = modifier
            .pointerInput(links) {
                detectTapGestures { offset ->
                    val result = layoutResult ?: return@detectTapGestures
                    val position = result.getOffsetForPosition(offset)
                    annotated.getStringAnnotations(tag = LinkAnnotationTag, start = position, end = position)
                        .firstOrNull()
                        ?.let { annotation -> links[annotation.item]?.invoke() }
                }
            }
            // A raw tap-position hit test has no accessible equivalent —
            // TalkBack activates a focused node at its own synthetic
            // point, not wherever the user last touched, so without this
            // a screen-reader user would hear the whole paragraph as
            // plain text with no way to discover or reach the links at
            // all. Custom accessibility actions expose each one directly
            // in TalkBack's local context menu instead.
            .semantics {
                customActions = links.map { (linkText, action) ->
                    CustomAccessibilityAction(label = linkText) { action(); true }
                }
            },
        style = style,
        onTextLayout = { layoutResult = it },
    )
}
