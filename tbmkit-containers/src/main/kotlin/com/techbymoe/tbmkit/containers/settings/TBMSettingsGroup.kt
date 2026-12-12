package com.techbymoe.tbmkit.containers.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.containers.list.TBMSection

/** A named alias of [TBMSection] for Settings-style screens, for call sites that want the Settings vocabulary. */
@Composable
fun TBMSettingsGroup(
    modifier: Modifier = Modifier,
    header: String? = null,
    footer: String? = null,
    rows: List<@Composable () -> Unit>,
) {
    TBMSection(modifier = modifier, header = header, footer = footer, rows = rows)
}
