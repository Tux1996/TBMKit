package com.techbymoe.tbmkit.graphics.gradient

import android.graphics.Bitmap
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import kotlin.math.floor

/**
 * SwiftUI's `MeshGradient` — a smooth blend across a [width]×[height] grid
 * of [colors] (row-major, so `colors.size == width * height`). Compose has
 * no built-in mesh-gradient shader, so this bilinearly interpolates the
 * control-point grid into a small [Bitmap] once, then lets the GPU's own
 * bilinear filtering do the final smooth upscale to the drawn size — a
 * real interpolation, not a stand-in solid fill.
 *
 * Unlike SwiftUI's `MeshGradient`, control points sit on a regular grid
 * here; per-point position warping (`SIMD2<Float>` offsets in the real
 * API) isn't implemented — see docs/limitations.md.
 */
@Composable
fun TBMMeshGradient(
    width: Int,
    height: Int,
    colors: List<Color>,
    modifier: Modifier = Modifier,
    resolution: Int = 32,
) {
    require(width >= 2 && height >= 2) { "TBMMeshGradient needs at least a 2x2 control-point grid" }
    require(colors.size == width * height) { "Expected ${width * height} colors for a ${width}x$height grid, got ${colors.size}" }

    val bitmap = remember(width, height, colors, resolution) {
        buildMeshBitmap(width, height, colors, resolution)
    }
    val imageBitmap = remember(bitmap) { bitmap.asImageBitmap() }

    Canvas(modifier = modifier) {
        drawImage(
            image = imageBitmap,
            dstSize = androidx.compose.ui.unit.IntSize(size.width.toInt(), size.height.toInt()),
            filterQuality = FilterQuality.High,
        )
    }
}

private fun buildMeshBitmap(width: Int, height: Int, colors: List<Color>, resolution: Int): Bitmap {
    val bitmap = Bitmap.createBitmap(resolution, resolution, Bitmap.Config.ARGB_8888)
    for (py in 0 until resolution) {
        val gy = (py.toFloat() / (resolution - 1).coerceAtLeast(1)) * (height - 1)
        val y0 = floor(gy).toInt().coerceIn(0, height - 2)
        val fy = gy - y0
        for (px in 0 until resolution) {
            val gx = (px.toFloat() / (resolution - 1).coerceAtLeast(1)) * (width - 1)
            val x0 = floor(gx).toInt().coerceIn(0, width - 2)
            val fx = gx - x0

            val c00 = colors[y0 * width + x0]
            val c10 = colors[y0 * width + (x0 + 1)]
            val c01 = colors[(y0 + 1) * width + x0]
            val c11 = colors[(y0 + 1) * width + (x0 + 1)]

            val top = lerpColor(c00, c10, fx)
            val bottom = lerpColor(c01, c11, fx)
            val blended = lerpColor(top, bottom, fy)

            bitmap.setPixel(px, py, blended.toArgb())
        }
    }
    return bitmap
}

private fun lerpColor(a: Color, b: Color, t: Float): Color = Color(
    red = a.red + (b.red - a.red) * t,
    green = a.green + (b.green - a.green) * t,
    blue = a.blue + (b.blue - a.blue) * t,
    alpha = a.alpha + (b.alpha - a.alpha) * t,
)
