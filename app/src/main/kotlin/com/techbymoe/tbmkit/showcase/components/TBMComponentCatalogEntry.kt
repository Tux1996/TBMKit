package com.techbymoe.tbmkit.showcase.components

import androidx.compose.runtime.Composable

/**
 * One row in the Components tab's catalog — SwiftUI's own component demo
 * pages, section 21 of the spec: a preview, description, usage code and
 * accessibility notes. [preview] is a real, live TBMKit composable (with
 * its own local `remember`ed state where it needs any), not a static
 * screenshot.
 */
data class TBMComponentCatalogEntry(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val usageCode: String,
    val accessibilityNotes: String,
    val preview: @Composable () -> Unit,
)
