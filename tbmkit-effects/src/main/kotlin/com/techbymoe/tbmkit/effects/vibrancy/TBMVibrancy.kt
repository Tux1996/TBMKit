package com.techbymoe.tbmkit.effects.vibrancy

import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Paint
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.nativeCanvas

/**
 * SwiftUI's `.foregroundStyle(.secondary)` over a material / vibrancy
 * effect — content drawn with boosted saturation so it reads clearly
 * against a frosted-glass backdrop instead of looking washed out. Applied
 * via a real `ColorMatrixColorFilter` + `saveLayer`, matching how Android's
 * own graphics stack implements color-matrix effects, rather than
 * approximating it with a flat alpha/tint overlay.
 */
fun Modifier.tbmVibrancy(saturationBoost: Float = 1.35f): Modifier = this.drawWithContent {
    val paint = Paint().apply {
        colorFilter = ColorMatrixColorFilter(ColorMatrix().apply { setSaturation(saturationBoost) })
    }
    val canvas = drawContext.canvas.nativeCanvas
    val bounds = canvas.saveLayer(0f, 0f, size.width, size.height, paint)
    drawContent()
    canvas.restoreToCount(bounds)
}
