package com.techbymoe.tbmkit.core.theme

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * The content color a container (a button, a tinted row, a glass surface)
 * currently wants its children to render text and glyphs in — TBMKit's own
 * equivalent of the "ambient content color" idea, so [TBMButton][com.techbymoe.tbmkit.controls.button.TBMButton]
 * can tell the [com.techbymoe.tbmkit.core.text.TBMText] inside its content
 * slot what color to use without every call site having to look it up and
 * pass it through by hand. Unspecified means "no ambient override" — leaf
 * components fall back to `TBMTheme.colors.label` in that case.
 */
val LocalTBMContentColor = compositionLocalOf { Color.Unspecified }
