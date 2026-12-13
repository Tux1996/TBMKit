package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.indicators.badge.TBMBadge
import com.techbymoe.tbmkit.indicators.badge.TBMDotBadge
import com.techbymoe.tbmkit.indicators.gauge.TBMCircularGauge
import com.techbymoe.tbmkit.indicators.gauge.TBMLinearGauge
import com.techbymoe.tbmkit.indicators.pageindicator.TBMPageIndicator
import com.techbymoe.tbmkit.indicators.progress.TBMActivityIndicator
import com.techbymoe.tbmkit.indicators.progress.TBMCircularProgress
import com.techbymoe.tbmkit.indicators.progress.TBMLinearProgress
import com.techbymoe.tbmkit.indicators.progress.TBMProgressView
import com.techbymoe.tbmkit.indicators.progress.TBMProgressViewStyle
import com.techbymoe.tbmkit.indicators.progress.TBMSpinner
import com.techbymoe.tbmkit.indicators.skeleton.TBMSkeleton
import com.techbymoe.tbmkit.indicators.status.TBMStatus
import com.techbymoe.tbmkit.indicators.status.TBMStatusIndicator

/** Exercises Phase 6e's indicators: progress, spinners, gauges, badges, page indicator, skeleton, status. */
@Composable
fun Phase6eShowcaseScreen() {
    val spacing = TBMTheme.spacing
    var determinateProgress by remember { mutableStateOf(0.3f) }
    var currentPage by remember { mutableStateOf(1) }

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.lg),
    ) {
        TBMText("Phase 6e — Indicators", style = TBMTheme.typography.largeTitle)

        TBMText("Linear progress (determinate + indeterminate)", style = TBMTheme.typography.headline)
        TBMLinearProgress(progress = determinateProgress, modifier = Modifier.fillMaxWidth())
        TBMLinearProgress(progress = null, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
            TBMButton(
                text = "+10%",
                style = TBMButtonStyle.Bordered,
                onClick = { determinateProgress = (determinateProgress + 0.1f).coerceAtMost(1f) },
            )
            TBMButton(text = "Reset", style = TBMButtonStyle.Plain, onClick = { determinateProgress = 0f })
        }

        TBMText("Circular progress + spinner + activity indicator", style = TBMTheme.typography.headline)
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.lg), verticalAlignment = Alignment.CenterVertically) {
            TBMCircularProgress(progress = determinateProgress)
            TBMSpinner()
            TBMActivityIndicator()
        }

        TBMText("TBMProgressView (style switch)", style = TBMTheme.typography.headline)
        TBMProgressView(progress = determinateProgress, style = TBMProgressViewStyle.Linear, label = "Downloading…")
        TBMProgressView(progress = null, style = TBMProgressViewStyle.Circular, label = "Syncing…")

        TBMText("Gauges", style = TBMTheme.typography.headline)
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.lg)) {
            TBMCircularGauge(value = 0.72f, label = "72%")
            TBMCircularGauge(value = 18f, range = 0f..24f, label = "18h")
        }
        TBMLinearGauge(value = 0.45f, modifier = Modifier.fillMaxWidth())

        TBMText("Badges", style = TBMTheme.typography.headline)
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.lg), verticalAlignment = Alignment.CenterVertically) {
            Box {
                TBMButton(text = "Inbox", style = TBMButtonStyle.Bordered, onClick = {})
                TBMBadge(count = 7, modifier = Modifier.align(Alignment.TopEnd))
            }
            Box {
                TBMButton(text = "Alerts", style = TBMButtonStyle.Bordered, onClick = {})
                TBMBadge(count = 142, modifier = Modifier.align(Alignment.TopEnd))
            }
            Box {
                TBMButton(text = "Updates", style = TBMButtonStyle.Bordered, onClick = {})
                TBMDotBadge(modifier = Modifier.align(Alignment.TopEnd))
            }
        }

        TBMText("Page indicator (tap a dot)", style = TBMTheme.typography.headline)
        TBMPageIndicator(pageCount = 4, currentPage = currentPage, onPageSelected = { currentPage = it })

        TBMText("Skeleton (shimmer)", style = TBMTheme.typography.headline)
        TBMSkeleton(modifier = Modifier.fillMaxWidth().height(60.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
            TBMSkeleton(modifier = Modifier.size(48.dp))
            Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                TBMSkeleton(modifier = Modifier.size(width = 160.dp, height = 14.dp))
                TBMSkeleton(modifier = Modifier.size(width = 100.dp, height = 14.dp))
            }
        }

        TBMText("Status indicator", style = TBMTheme.typography.headline)
        Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
            TBMStatusIndicator(status = TBMStatus.Online, label = "Online")
            TBMStatusIndicator(status = TBMStatus.Away, label = "Away")
            TBMStatusIndicator(status = TBMStatus.Busy, label = "Busy")
            TBMStatusIndicator(status = TBMStatus.Offline, label = "Offline")
        }
    }
}
