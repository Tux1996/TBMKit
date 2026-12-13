package com.techbymoe.tbmkit.graphics.shapes

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope

/**
 * SwiftUI's `Canvas` — a named pass-through to Compose Foundation's own
 * `Canvas`/`DrawScope`, which already is the free-form immediate-mode
 * drawing surface SwiftUI's `Canvas` is. Kept as a thin wrapper (rather
 * than skipped) so call sites reach for a `TBM`-prefixed name consistently
 * with the rest of the library, and so this is the one place to extend if
 * TBMKit ever needs shared draw-scope setup (theme-aware defaults, etc).
 */
@Composable
fun TBMCanvas(
    modifier: Modifier = Modifier,
    onDraw: DrawScope.() -> Unit,
) {
    Canvas(modifier = modifier, onDraw = onDraw)
}

/**
 * SwiftUI's `Path` free function — builds a Compose [Path] from an
 * imperative [block], the same shape of API as `Path { path in ... }`.
 */
fun TBMPath(block: Path.() -> Unit): Path = Path().apply(block)
