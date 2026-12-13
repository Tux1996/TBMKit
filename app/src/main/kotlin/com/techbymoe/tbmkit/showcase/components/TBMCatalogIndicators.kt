package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.indicators.badge.TBMBadge
import com.techbymoe.tbmkit.indicators.gauge.TBMCircularGauge
import com.techbymoe.tbmkit.indicators.pageindicator.TBMPageIndicator
import com.techbymoe.tbmkit.indicators.progress.TBMActivityIndicator
import com.techbymoe.tbmkit.indicators.progress.TBMCircularProgress
import com.techbymoe.tbmkit.indicators.progress.TBMLinearProgress
import com.techbymoe.tbmkit.indicators.progress.TBMSpinner
import com.techbymoe.tbmkit.indicators.skeleton.TBMSkeleton
import com.techbymoe.tbmkit.indicators.status.TBMStatus
import com.techbymoe.tbmkit.indicators.status.TBMStatusIndicator
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size

internal val IndicatorsCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "linear-progress",
        name = "TBMLinearProgress",
        category = "Indicators",
        description = "A determinate or indeterminate horizontal progress bar, drawn as a real Canvas arc/fill, not a stock ProgressBar.",
        usageCode = "TBMLinearProgress(progress = 0.6f)",
        accessibilityNotes = "Reports its value as a progress-bar range when determinate.",
        preview = { TBMLinearProgress(progress = 0.6f, modifier = Modifier.fillMaxWidth()) },
    ),
    TBMComponentCatalogEntry(
        id = "circular-progress",
        name = "TBMCircularProgress / TBMSpinner / TBMActivityIndicator",
        category = "Indicators",
        description = "Three distinct indeterminate looks: a determinate/thin-arc ring, its indeterminate TBMSpinner alias, and the classic twelve-tick UIActivityIndicatorView style.",
        usageCode = """
            TBMCircularProgress(progress = 0.6f)
            TBMSpinner()
            TBMActivityIndicator()
        """.trimIndent(),
        accessibilityNotes = "Indeterminate spinners announce 'Loading' via a progress-bar role with no bounded value.",
        preview = {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                TBMCircularProgress(progress = 0.6f)
                TBMSpinner()
                TBMActivityIndicator()
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "gauge",
        name = "TBMCircularGauge",
        category = "Indicators",
        description = "A value-over-range shown as a 270deg watch-style arc, with an optional centered label.",
        usageCode = """
            TBMCircularGauge(value = 0.72f, label = "72%")
        """.trimIndent(),
        accessibilityNotes = "Exposes its resolved fraction as a progress-bar value for TalkBack.",
        preview = { TBMCircularGauge(value = 0.72f, label = "72%") },
    ),
    TBMComponentCatalogEntry(
        id = "badge",
        name = "TBMBadge",
        category = "Indicators",
        description = "A small count pill, meant to anchor to a corner of another view via the caller's own Box + Modifier.align.",
        usageCode = """
            Box {
                content()
                TBMBadge(count = 7, modifier = Modifier.align(Alignment.TopEnd))
            }
        """.trimIndent(),
        accessibilityNotes = "The count is read aloud as part of the badged view's own label, not as a separate element.",
        preview = {
            Box(modifier = Modifier.size(60.dp)) {
                TBMBadge(count = 7, modifier = Modifier.align(Alignment.TopEnd))
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "page-indicator",
        name = "TBMPageIndicator",
        category = "Indicators",
        description = "The row of dots under a TabView/carousel, the current page wider and fully opaque.",
        usageCode = """
            TBMPageIndicator(pageCount = 4, currentPage = currentPage)
        """.trimIndent(),
        accessibilityNotes = "Each dot is independently tappable when onPageSelected is given, exposing Role.Button.",
        preview = { TBMPageIndicator(pageCount = 4, currentPage = 1) },
    ),
    TBMComponentCatalogEntry(
        id = "skeleton",
        name = "TBMSkeleton",
        category = "Indicators",
        description = "A loading placeholder with a real animated shimmer sweeping across it in a loop — respects Reduce Motion by holding still.",
        usageCode = "TBMSkeleton(modifier = Modifier.fillMaxWidth().height(20.dp))",
        accessibilityNotes = "Excluded from the accessibility tree — the real content it stands in for should carry the semantics once loaded.",
        preview = { TBMSkeleton(modifier = Modifier.fillMaxWidth().height(20.dp)) },
    ),
    TBMComponentCatalogEntry(
        id = "status-indicator",
        name = "TBMStatusIndicator",
        category = "Indicators",
        description = "A colored dot plus label for online/away/busy/offline states.",
        usageCode = """
            TBMStatusIndicator(status = TBMStatus.Online, label = "Online")
        """.trimIndent(),
        accessibilityNotes = "The label text itself is what TalkBack reads; the dot's color alone is never the only cue.",
        preview = { TBMStatusIndicator(status = TBMStatus.Online, label = "Online") },
    ),
)
