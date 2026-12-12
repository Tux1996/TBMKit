package com.techbymoe.tbmkit.core.text

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.techbymoe.tbmkit.core.theme.LocalTBMContentColor
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.core.typography.withMonospacedDigits

/**
 * TBMKit's leaf text primitive — SwiftUI's `Text`, built on
 * `BasicText` (Compose Foundation) rather than any Material text
 * composable. Every other TBMKit component that renders a text label
 * (buttons, list rows, form fields) calls this rather than `BasicText`
 * directly, so color/typography resolution stays in one place.
 *
 * Color resolution, in order: an explicit [color] you pass, then the
 * ambient [LocalTBMContentColor] a container (like `TBMButton`) may have
 * set, then `TBMTheme.colors.label`.
 *
 * ```
 * TBMText("Continue", style = TBMTheme.typography.headline)
 * ```
 */
@Composable
fun TBMText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = TBMTheme.typography.body,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    monospacedDigits: Boolean = false,
) {
    val resolvedColor = color.takeOrElse { LocalTBMContentColor.current.takeOrElse { TBMTheme.colors.label } }
    val resolvedStyle = (if (monospacedDigits) style.withMonospacedDigits() else style).copy(
        color = resolvedColor,
        textAlign = textAlign ?: style.textAlign,
    )
    BasicText(
        text = text,
        modifier = modifier,
        style = resolvedStyle,
        maxLines = maxLines,
        overflow = overflow,
    )
}
