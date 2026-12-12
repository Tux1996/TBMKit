package com.techbymoe.tbmkit.containers.group

import androidx.compose.runtime.Composable

/**
 * SwiftUI's `Group` — applies no layout of its own; it exists purely so a
 * function can return several children as one unit (or so a modifier can
 * be applied to a block of content). There is nothing to build here beyond
 * invoking [content] — that absence of effect *is* `Group`'s real,
 * documented behavior, not a stub standing in for one.
 */
@Composable
fun TBMGroup(content: @Composable () -> Unit) {
    content()
}
