package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Connectivity-category icons: bluetooth, airplane mode, signal, battery. */
object TBMConnectivityIcons {
    val Bluetooth = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.42f, h * 0.16f)
            lineTo(w * 0.66f, h * 0.34f)
            lineTo(w * 0.46f, h * 0.5f)
            lineTo(w * 0.66f, h * 0.66f)
            lineTo(w * 0.42f, h * 0.84f)
            lineTo(w * 0.42f, h * 0.16f)
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val AirplaneMode = TBMIconDrawer { color, _, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.5f, h * 0.12f)
            lineTo(w * 0.58f, h * 0.44f)
            lineTo(w * 0.86f, h * 0.56f)
            lineTo(w * 0.86f, h * 0.64f)
            lineTo(w * 0.58f, h * 0.58f)
            lineTo(w * 0.56f, h * 0.76f)
            lineTo(w * 0.68f, h * 0.84f)
            lineTo(w * 0.68f, h * 0.9f)
            lineTo(w * 0.5f, h * 0.84f)
            lineTo(w * 0.32f, h * 0.9f)
            lineTo(w * 0.32f, h * 0.84f)
            lineTo(w * 0.44f, h * 0.76f)
            lineTo(w * 0.42f, h * 0.58f)
            lineTo(w * 0.14f, h * 0.64f)
            lineTo(w * 0.14f, h * 0.56f)
            lineTo(w * 0.42f, h * 0.44f)
            close()
        }
        drawPath(path, color = color, style = Fill)
    }

    val Signal = TBMIconDrawer { color, _, _ ->
        val w = size.width; val h = size.height
        val bars = listOf(0.2f to 0.3f, 0.4f to 0.45f, 0.6f to 0.6f, 0.8f to 0.78f)
        bars.forEach { (x, heightFrac) ->
            drawRoundRect(
                color = color,
                topLeft = Offset(w * (x - 0.07f), h * (1f - heightFrac)),
                size = Size(w * 0.12f, h * heightFrac),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(w * 0.02f),
                style = Fill,
            )
        }
    }

    val Battery = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.12f, h * 0.32f), Size(w * 0.66f, h * 0.36f), androidx.compose.ui.geometry.CornerRadius(w * 0.05f), style = tbmIconStroke(strokeWidthPx))
        drawRoundRect(color, Offset(w * 0.8f, h * 0.42f), Size(w * 0.08f, h * 0.16f), androidx.compose.ui.geometry.CornerRadius(w * 0.02f), style = Fill)
        drawRoundRect(color, Offset(w * 0.18f, h * 0.38f), Size(w * 0.38f, h * 0.24f), androidx.compose.ui.geometry.CornerRadius(w * 0.03f), style = Fill)
    }
}
