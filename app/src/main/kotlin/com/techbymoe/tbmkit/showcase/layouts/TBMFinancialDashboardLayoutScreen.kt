package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.controls.segmented.TBMSegmentedControl
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.graphics.gradient.TBMLinearGradient
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

private data class Transaction(val merchant: String, val date: String, val amount: Double, val icon: com.techbymoe.tbmkit.icons.TBMIconDrawer)

private val Transactions = listOf(
    Transaction("Paycheck", "Dec 1", 2400.00, TBMIcons.Finance.Wallet),
    Transaction("Grocery Mart", "Dec 2", -86.40, TBMIcons.Shopping.Cart),
    Transaction("Coffee House", "Dec 3", -5.75, TBMIcons.Shopping.Bag),
    Transaction("Electric Co.", "Dec 5", -142.10, TBMIcons.Finance.Receipt),
    Transaction("Freelance Gig", "Dec 7", 350.00, TBMIcons.Finance.Wallet),
)

private val WeeklyBalances = listOf(2100f, 2050f, 2400f, 2250f, 2370f, 2290f, 2516.75f)

/**
 * A full iOS-style "Financial dashboard" layout demo (spec section 21):
 * a balance card, a time-range picker, a hand-drawn Canvas trend line
 * (per the spec's own "use Canvas for accurate rendering" guidance, not
 * a charting library), and a transaction list — built entirely from
 * TBMKit components.
 */
@Composable
fun TBMFinancialDashboardLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var range by remember { mutableStateOf("Week") }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = "Finances", collapseFraction = 0f, onBack = onBack)
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(TBMContinuousRoundedCornerShape(20.dp))
                        .background(TBMLinearGradient(listOf(colors.systemIndigo, colors.systemPurple)))
                        .padding(TBMTheme.spacing.lg),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                        TBMText("Total Balance", style = TBMTheme.typography.subheadline, color = Color.White.copy(alpha = 0.85f))
                        TBMText("$2,516.75", style = TBMTheme.typography.largeTitle, color = Color.White)
                        Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs), verticalAlignment = Alignment.CenterVertically) {
                            TBMIcon(TBMIcons.Finance.Chart, tint = colors.systemGreen, size = 14.dp)
                            TBMText("+6.3% this week", style = TBMTheme.typography.footnote, color = Color.White.copy(alpha = 0.9f))
                        }
                    }
                }
            }
            item {
                TBMSegmentedControl(items = listOf("Week", "Month", "Year"), selected = range, onSelectedChange = { range = it }) {
                    TBMText(it, style = TBMTheme.typography.footnote)
                }
            }
            item {
                TrendChart(WeeklyBalances, modifier = Modifier.fillMaxWidth().height(100.dp))
            }
            item {
                TBMText("Recent Transactions", style = TBMTheme.typography.headline, color = colors.label)
            }
            items(Transactions.size) { index ->
                val transaction = Transactions[index]
                TBMListRow(
                    title = transaction.merchant,
                    subtitle = transaction.date,
                    leading = {
                        Box(
                            modifier = Modifier.size(36.dp).clip(TBMContinuousRoundedCornerShape(10.dp)).background(colors.secondaryBackground),
                            contentAlignment = Alignment.Center,
                        ) {
                            TBMIcon(transaction.icon, tint = colors.label, size = 18.dp)
                        }
                    },
                    trailing = {
                        TBMText(
                            (if (transaction.amount >= 0) "+" else "-") + "$${"%.2f".format(kotlin.math.abs(transaction.amount))}",
                            style = TBMTheme.typography.body.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold),
                            color = if (transaction.amount >= 0) colors.systemGreen else colors.label,
                        )
                    },
                    modifier = Modifier.background(colors.secondaryGroupedBackground),
                )
            }
        }
    }
}

@Composable
private fun TrendChart(values: List<Float>, modifier: Modifier = Modifier) {
    val colors = TBMTheme.colors
    val lineColor = colors.systemGreen
    Canvas(modifier = modifier) {
        if (values.size < 2) return@Canvas
        val min = values.min()
        val max = values.max()
        val span = (max - min).coerceAtLeast(1f)
        val stepX = size.width / (values.size - 1)
        val points = values.mapIndexed { index, value ->
            Offset(index * stepX, size.height - ((value - min) / span) * size.height)
        }
        for (i in 0 until points.size - 1) {
            drawLine(lineColor, points[i], points[i + 1], strokeWidth = 6f, cap = StrokeCap.Round)
        }
        points.forEach { point -> drawCircle(lineColor, radius = 7f, center = point) }
    }
}
