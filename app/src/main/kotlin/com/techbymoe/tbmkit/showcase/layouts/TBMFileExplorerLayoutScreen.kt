package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.swipe.TBMSwipeAction
import com.techbymoe.tbmkit.containers.swipe.TBMSwipeActions
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.bar.TBMNavigationBar
import com.techbymoe.tbmkit.navigation.breadcrumb.TBMBreadcrumb
import com.techbymoe.tbmkit.navigation.breadcrumb.TBMBreadcrumbItem

private data class FileEntry(val name: String, val isFolder: Boolean, val meta: String)

private val FileTree: Map<List<String>, List<FileEntry>> = mapOf(
    listOf("Home") to listOf(
        FileEntry("Documents", true, ""),
        FileEntry("Photos", true, ""),
        FileEntry("Report.pdf", false, "2.1 MB"),
        FileEntry("Notes.txt", false, "4 KB"),
    ),
    listOf("Home", "Documents") to listOf(
        FileEntry("Invoices", true, ""),
        FileEntry("Resume.docx", false, "128 KB"),
        FileEntry("Taxes.xlsx", false, "64 KB"),
    ),
    listOf("Home", "Documents", "Invoices") to listOf(
        FileEntry("January.pdf", false, "88 KB"),
        FileEntry("February.pdf", false, "92 KB"),
    ),
    listOf("Home", "Photos") to listOf(
        FileEntry("Vacation.jpg", false, "3.4 MB"),
        FileEntry("Family.png", false, "2.8 MB"),
    ),
)

/**
 * A full iOS-style "File explorer" layout demo (spec section 21): a real
 * breadcrumb-driven folder hierarchy with swipe-to-delete rows — built
 * entirely from TBMKit components.
 */
@Composable
fun TBMFileExplorerLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var path by remember { mutableStateOf(listOf("Home")) }
    var deleted by remember { mutableStateOf(setOf<String>()) }
    var status by remember { mutableStateOf("—") }

    val entries = (FileTree[path] ?: emptyList()).filterNot { "${path.joinToString("/")}/${it.name}" in deleted }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMNavigationBar(title = "File Explorer", onBack = onBack)
        TBMBreadcrumb(
            items = path.mapIndexed { index, segment ->
                TBMBreadcrumbItem(segment, onClick = if (index < path.lastIndex) { { path = path.take(index + 1) } } else null)
            },
            modifier = Modifier.fillMaxWidth().padding(TBMTheme.spacing.lg),
        )
        TBMText(status, style = TBMTheme.typography.footnote, color = colors.secondaryLabel, modifier = Modifier.padding(horizontal = TBMTheme.spacing.lg))
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(vertical = TBMTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs),
        ) {
            items(entries, key = { it.name }) { entry ->
                TBMSwipeActions(
                    trailingActions = listOf(
                        TBMSwipeAction("Delete", colors.systemRed) {
                            deleted = deleted + "${path.joinToString("/")}/${entry.name}"
                        },
                    ),
                ) {
                    TBMListRow(
                        title = entry.name,
                        subtitle = entry.meta.ifBlank { null },
                        leading = {
                            TBMIcon(
                                if (entry.isFolder) TBMIcons.Files.Folder else TBMIcons.Files.Document,
                                tint = if (entry.isFolder) colors.systemYellow else colors.secondaryLabel,
                                size = 26.dp,
                            )
                        },
                        showDisclosureChevron = entry.isFolder,
                        onClick = {
                            if (entry.isFolder) path = path + entry.name else status = "Opened ${entry.name}"
                        },
                        modifier = Modifier.background(colors.secondaryGroupedBackground),
                    )
                }
            }
        }
    }
}
