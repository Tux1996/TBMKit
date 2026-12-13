package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.list.TBMSection
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.inputs.searchbar.TBMSearchBar
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

private data class Contact(val name: String, val subtitle: String, val color: (com.techbymoe.tbmkit.core.colors.TBMColorScheme) -> Color)

private val AllContacts = listOf(
    Contact("Alex Rivera", "mobile") { it.systemBlue },
    Contact("Amara Chen", "home") { it.systemGreen },
    Contact("Ben Okafor", "work") { it.systemOrange },
    Contact("Bianca Rossi", "mobile") { it.systemPink },
    Contact("Carlos Mendez", "mobile") { it.systemPurple },
    Contact("Dana Whitfield", "work") { it.systemTeal },
    Contact("Derek Johnson", "home") { it.systemIndigo },
    Contact("Maurice Cunningham", "mobile") { it.systemBlue },
    Contact("Priya Nair", "work") { it.systemGreen },
)

/**
 * A full iOS-style "Contacts" layout demo (spec section 21): a searchable,
 * alphabetically-sectioned list with initials avatars — built entirely
 * from TBMKit components.
 */
@Composable
fun TBMContactsLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("—") }

    val filtered = remember(query) { AllContacts.filter { it.name.contains(query, ignoreCase = true) } }
    val grouped = remember(filtered) { filtered.sortedBy { it.name }.groupBy { it.name.first().uppercaseChar() } }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = "Contacts", collapseFraction = 0f, onBack = onBack)
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm)) {
            TBMSearchBar(query = query, onQueryChange = { query = it })
        }
        TBMText(
            "Last tapped: $selected",
            style = TBMTheme.typography.footnote,
            color = colors.secondaryLabel,
            modifier = Modifier.padding(horizontal = TBMTheme.spacing.lg),
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(vertical = TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            grouped.toSortedMap().forEach { (letter, contacts) ->
                item {
                    TBMSection(
                        header = letter.toString(),
                        rows = contacts.map { contact ->
                            {
                                TBMListRow(
                                    title = contact.name,
                                    subtitle = contact.subtitle,
                                    leading = {
                                        Box(
                                            modifier = Modifier.size(40.dp).clip(CircleShape).background(contact.color(colors)),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            TBMText(
                                                contact.name.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString(""),
                                                style = TBMTheme.typography.footnote,
                                                color = Color.White,
                                            )
                                        }
                                    },
                                    showDisclosureChevron = true,
                                    onClick = { selected = contact.name },
                                )
                            }
                        },
                    )
                }
            }
        }
    }
}
