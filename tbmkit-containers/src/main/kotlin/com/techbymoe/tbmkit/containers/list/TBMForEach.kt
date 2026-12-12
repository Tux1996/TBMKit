package com.techbymoe.tbmkit.containers.list

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable

/** SwiftUI's `ForEach` inside a list builder — a thin, named wrapper over `LazyListScope.items`. */
fun <T> LazyListScope.TBMForEach(
    items: List<T>,
    key: ((T) -> Any)? = null,
    itemContent: @Composable (T) -> Unit,
) {
    items(items = items, key = key) { item -> itemContent(item) }
}
