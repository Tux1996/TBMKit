package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Finance-category icons: credit card, wallet, receipt, chart. */
object TBMFinanceIcons {
    val CreditCard = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.1f, h * 0.26f), Size(w * 0.8f, h * 0.48f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.1f, h * 0.42f), Offset(w * 0.9f, h * 0.42f), strokeWidthPx)
        drawLine(color, Offset(w * 0.2f, h * 0.6f), Offset(w * 0.4f, h * 0.6f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val Wallet = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.12f, h * 0.26f), Size(w * 0.76f, h * 0.5f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        drawRoundRect(color, Offset(w * 0.58f, h * 0.42f), Size(w * 0.2f, h * 0.18f), CornerRadius(w * 0.03f), style = tbmIconStroke(strokeWidthPx * 0.8f))
        drawCircle(color, w * 0.03f, Offset(w * 0.66f, h * 0.51f), style = Fill)
    }

    val Receipt = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.24f, h * 0.12f)
            lineTo(w * 0.76f, h * 0.12f)
            lineTo(w * 0.76f, h * 0.88f)
            lineTo(w * 0.68f, h * 0.8f)
            lineTo(w * 0.6f, h * 0.88f)
            lineTo(w * 0.52f, h * 0.8f)
            lineTo(w * 0.44f, h * 0.88f)
            lineTo(w * 0.36f, h * 0.8f)
            lineTo(w * 0.28f, h * 0.88f)
            lineTo(w * 0.24f, h * 0.8f)
            close()
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        listOf(0.3f, 0.42f, 0.54f).forEach { y ->
            drawLine(color, Offset(w * 0.34f, h * y), Offset(w * 0.66f, h * y), strokeWidthPx * 0.7f, cap = StrokeCap.Round)
        }
    }

    val Chart = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.16f, h * 0.84f), Offset(w * 0.16f, h * 0.16f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.16f, h * 0.84f), Offset(w * 0.86f, h * 0.84f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        val bars = listOf(0.3f to 0.3f, 0.5f to 0.5f, 0.7f to 0.4f)
        bars.forEach { (x, heightFrac) ->
            drawRoundRect(
                color = color,
                topLeft = Offset(w * (x - 0.07f), h * (0.8f - heightFrac)),
                size = Size(w * 0.14f, h * heightFrac),
                cornerRadius = CornerRadius(w * 0.02f),
                style = Fill,
            )
        }
    }
}
