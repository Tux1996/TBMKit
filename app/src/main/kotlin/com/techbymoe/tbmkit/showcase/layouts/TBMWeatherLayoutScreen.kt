package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.graphics.gradient.TBMLinearGradient
import com.techbymoe.tbmkit.navigation.bar.TBMNavigationBar

private data class HourForecast(val hour: String, val temp: Int, val condition: Condition)
private data class DayForecast(val day: String, val low: Int, val high: Int, val condition: Condition)
private enum class Condition { Sunny, Cloudy, Rainy }

private val Hourly = listOf(
    HourForecast("Now", 68, Condition.Sunny),
    HourForecast("1PM", 71, Condition.Sunny),
    HourForecast("2PM", 72, Condition.Cloudy),
    HourForecast("3PM", 70, Condition.Cloudy),
    HourForecast("4PM", 66, Condition.Rainy),
    HourForecast("5PM", 64, Condition.Rainy),
    HourForecast("6PM", 62, Condition.Cloudy),
)
private val Daily = listOf(
    DayForecast("Today", 58, 72, Condition.Sunny),
    DayForecast("Tue", 56, 70, Condition.Cloudy),
    DayForecast("Wed", 52, 64, Condition.Rainy),
    DayForecast("Thu", 55, 68, Condition.Sunny),
    DayForecast("Fri", 57, 71, Condition.Sunny),
)

/**
 * A full iOS-style "Weather dashboard" layout demo (spec section 21):
 * current conditions, hourly and daily forecasts — built entirely from
 * TBMKit components, with small local Canvas-drawn condition glyphs
 * (sun/cloud/rain) rather than adding one-off icons to the shared
 * TBMIcons library for a single demo screen.
 */
@Composable
fun TBMWeatherLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors

    Column(modifier = Modifier.fillMaxSize()) {
        TBMNavigationBar(title = "Weather", onBack = onBack)
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(TBMLinearGradient(listOf(colors.systemBlue, colors.systemTeal))),
            contentPadding = PaddingValues(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xl),
        ) {
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    TBMText("San Francisco", style = TBMTheme.typography.title2, color = Color.White)
                    TBMText("72°", style = TBMTheme.typography.largeTitle.copy(fontSize = 72.sp, fontWeight = FontWeight.Light), color = Color.White)
                    TBMText("Sunny", style = TBMTheme.typography.headline, color = Color.White)
                    TBMText("H:72° L:58°", style = TBMTheme.typography.subheadline, color = Color.White.copy(alpha = 0.85f))
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                    TBMText("HOURLY FORECAST", style = TBMTheme.typography.caption1, color = Color.White.copy(alpha = 0.7f))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg)) {
                        items(Hourly) { hour ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs)) {
                                TBMText(hour.hour, style = TBMTheme.typography.footnote, color = Color.White)
                                ConditionGlyph(hour.condition, 24.dp)
                                TBMText("${hour.temp}°", style = TBMTheme.typography.body, color = Color.White)
                            }
                        }
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier.fillMaxWidth().background(Color.White.copy(alpha = 0.15f), TBMTheme.shapes.large),
                ) {
                    Daily.forEach { day ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md),
                        ) {
                            TBMText(day.day, style = TBMTheme.typography.body, color = Color.White, modifier = Modifier.padding(end = TBMTheme.spacing.sm))
                            ConditionGlyph(day.condition, 20.dp)
                            TBMText("${day.low}°", style = TBMTheme.typography.body, color = Color.White.copy(alpha = 0.7f))
                            TBMText("${day.high}°", style = TBMTheme.typography.body, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConditionGlyph(condition: Condition, size: androidx.compose.ui.unit.Dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        when (condition) {
            Condition.Sunny -> {
                drawCircle(Color(0xFFFFD60A), radius = w * 0.3f, center = Offset(w / 2, h / 2), style = Fill)
            }
            Condition.Cloudy -> {
                drawCircle(Color.White.copy(alpha = 0.9f), radius = w * 0.26f, center = Offset(w * 0.4f, h * 0.55f), style = Fill)
                drawCircle(Color.White.copy(alpha = 0.9f), radius = w * 0.2f, center = Offset(w * 0.62f, h * 0.42f), style = Fill)
            }
            Condition.Rainy -> {
                drawCircle(Color.White.copy(alpha = 0.8f), radius = w * 0.26f, center = Offset(w * 0.5f, h * 0.4f), style = Fill)
                drawLine(Color(0xFF64D2FF), Offset(w * 0.35f, h * 0.75f), Offset(w * 0.3f, h * 0.95f), strokeWidth = w * 0.06f)
                drawLine(Color(0xFF64D2FF), Offset(w * 0.65f, h * 0.75f), Offset(w * 0.6f, h * 0.95f), strokeWidth = w * 0.06f)
            }
        }
    }
}
