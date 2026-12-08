package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.Bookmark
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.SearchResultItem
import com.example.domain.model.SearchResultType
import com.example.ui.components.AcademyEmptyStateCard
import com.example.ui.components.StatusPill
import com.example.ui.theme.LocalAcademyColors

@Composable
fun SearchScreen(
    query: String,
    results: List<SearchResultItem>,
    onQueryChange: (String) -> Unit,
    onResultClick: (SearchResultItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val academyColors = LocalAcademyColors.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("search_screen"),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_input_field"),
                    singleLine = true,
                    placeholder = {
                        Text(stringResource(id = R.string.home_search_hint))
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                        )
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(
                                onClick = { onQueryChange("") },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("search_clear_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Clear,
                                    contentDescription = stringResource(id = R.string.action_clear_search),
                                )
                            }
                        }
                    },
                )
            }

            if (query.isBlank()) {
                item {
                    AcademyEmptyStateCard(
                        icon = Icons.Filled.Search,
                        title = "Search the 46-Level Kotlin Catalog",
                        body = "Find any Kotlin lesson, module, or level (e.g., val, when, calculator, prime, Coroutines, Level 2).",
                    )
                }
            } else if (results.isEmpty()) {
                item {
                    AcademyEmptyStateCard(
                        icon = Icons.Filled.Search,
                        title = stringResource(id = R.string.empty_search_title),
                        body = stringResource(id = R.string.empty_search_body),
                        actionLabel = "Clear Search",
                        onActionClick = { onQueryChange("") },
                    )
                }
            } else {
                item {
                    Text(
                        text = "${results.size} results found",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                items(
                    items = results,
                    key = { it.id },
                ) { item ->
                    Card(
                        onClick = { onResultClick(item) },
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                StatusPill(
                                    text = item.badge,
                                    containerColor = if (item.type == SearchResultType.LESSON) {
                                        academyColors.successContainer
                                    } else {
                                        MaterialTheme.colorScheme.primaryContainer
                                    },
                                    contentColor = when (item.type) {
                                        SearchResultType.LESSON -> academyColors.onSuccessContainer
                                        SearchResultType.LEVEL -> academyColors.accentSky
                                        else -> MaterialTheme.colorScheme.onPrimaryContainer
                                    },
                                )
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleSmall,
                                )
                                Text(
                                    text = item.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Open result",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BookmarksScreen(
    bookmarks: List<Bookmark>,
    onOpenBookmark: (Bookmark) -> Unit,
    onRemoveBookmark: (Bookmark) -> Unit,
    onExploreSyllabus: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("bookmarks_screen"),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (bookmarks.isEmpty()) {
                item {
                    AcademyEmptyStateCard(
                        icon = Icons.Filled.Bookmarks,
                        title = stringResource(id = R.string.empty_bookmarks_title),
                        body = stringResource(id = R.string.empty_bookmarks_body),
                        actionLabel = "Browse Kotlin Syllabus",
                        onActionClick = onExploreSyllabus,
                    )
                }
            } else {
                items(
                    items = bookmarks,
                    key = { it.id },
                ) { bookmark ->
                    Card(
                        onClick = { onOpenBookmark(bookmark) },
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                StatusPill(
                                    text = when (bookmark.targetType) {
                                        BookmarkTargetType.COURSE -> "COURSE"
                                        BookmarkTargetType.LEVEL -> "LEVEL"
                                        BookmarkTargetType.MODULE -> "MODULE"
                                        BookmarkTargetType.LESSON -> "LESSON"
                                    },
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                )
                                Text(
                                    text = bookmark.title,
                                    style = MaterialTheme.typography.titleSmall,
                                )
                                Text(
                                    text = bookmark.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            IconButton(
                                onClick = { onRemoveBookmark(bookmark) },
                                modifier = Modifier.minimumInteractiveComponentSize(),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = "Remove bookmark",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
