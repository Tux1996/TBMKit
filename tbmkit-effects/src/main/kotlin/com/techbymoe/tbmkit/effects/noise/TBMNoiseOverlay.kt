package com.techbymoe.tbmkit.effects.noise

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Paint
import android.graphics.Shader
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.nativeCanvas
import kotlin.random.Random

/**
 * A subtle procedural grain overlay — the fine noise texture real iOS
 * materials carry to avoid a flat, banded look on their blurred
 * backgrounds. Generates one small monochrome noise [Bitmap] (cached per
 * [seed]/[tileSize] via `remember`, not regenerated every frame) and tiles
 * it across the surface with a real [BitmapShader], not a static asset.
 */
fun Modifier.tbmNoiseOverlay(
    opacity: Float = 0.04f,
    tileSize: Int = 64,
    seed: Long = 1L,
): Modifier = composed {
    val noiseBitmap = remember(tileSize, seed) { generateNoiseBitmap(tileSize, seed) }

    this.drawWithContent {
        drawContent()
        val paint = Paint().apply {
            alpha = (opacity * 255f).toInt().coerceIn(0, 255)
            shader = BitmapShader(noiseBitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT)
        }
        drawContext.canvas.nativeCanvas.drawRect(0f, 0f, size.width, size.height, paint)
    }
}

private fun generateNoiseBitmap(tileSize: Int, seed: Long): Bitmap {
    val bitmap = Bitmap.createBitmap(tileSize, tileSize, Bitmap.Config.ARGB_8888)
    val random = Random(seed)
    for (y in 0 until tileSize) {
        for (x in 0 until tileSize) {
            val gray = random.nextInt(256)
            bitmap.setPixel(x, y, android.graphics.Color.argb(255, gray, gray, gray))
        }
    }
    return bitmap
}
