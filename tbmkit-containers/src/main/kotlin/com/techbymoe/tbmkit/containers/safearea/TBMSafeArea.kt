package com.techbymoe.tbmkit.containers.safearea

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Pads content clear of the display cutout, status bar and navigation bar — SwiftUI's safe area. */
@Composable
fun Modifier.tbmSafeArea(): Modifier = this.windowInsetsPadding(WindowInsets.safeDrawing)

/** A content container pre-padded for the safe area, for call sites that'd rather not reach for the modifier directly. */
@Composable
fun TBMSafeArea(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(modifier = modifier.tbmSafeArea()) { content() }
}
