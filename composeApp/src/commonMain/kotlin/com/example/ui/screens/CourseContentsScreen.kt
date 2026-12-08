package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.Course
import com.example.domain.model.CourseLevel
import com.example.domain.model.DifficultyTier
import com.example.domain.model.LevelProgressSummary
import com.example.domain.model.ModuleProgressSummary
import com.example.ui.components.AcademyEmptyStateCard
import com.example.ui.components.AcademyErrorState
import com.example.ui.components.AvailabilityBadge
import com.example.ui.components.TierBadge
import com.example.ui.theme.LocalAcademyColors

@Composable
fun CourseContentsScreen(
    course: Course?,
    focusLevelId: String?,
    selectedTier: DifficultyTier?,
    expandedLevelIds: Set<String>,
    bookmarkedTargetIds: Set<String>,
    levelProgressById: Map<String, LevelProgressSummary>,
    moduleProgressById: Map<String, ModuleProgressSummary>,
    onSelectTier: (DifficultyTier?) -> Unit,
    onToggleLevelExpanded: (String) -> Unit,
    onToggleLevelBookmark: (CourseLevel) -> Unit,
    onOpenModule: (String) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (course == null) {
        AcademyErrorState(
            title = "Syllabus unavailable",
            message = "Unable to find the requested course syllabus.",
            onRetry = onNavigateBack,
            modifier = modifier,
        )
        return
    }

    val filteredLevels = remember(course.levels, selectedTier) {
        if (selectedTier == null) {
            course.levels
        } else {
            course.levels.filter { it.tier == selectedTier }
        }
    }

    val listState = rememberLazyListState()

    LaunchedEffect(focusLevelId, filteredLevels) {
        if (!focusLevelId.isNullOrBlank()) {
            val targetIndex = filteredLevels.indexOfFirst { it.id == focusLevelId }
            if (targetIndex >= 0) {
                if (focusLevelId !in expandedLevelIds) {
                    onToggleLevelExpanded(focusLevelId)
                }
                // Offset by 2 for header + filter bar items
                listState.animateScrollToItem(targetIndex + 2)
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("course_contents_screen"),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Card(
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "${course.totalLevels} Levels • ${course.totalModules} Modules • ${course.totalLessons} Lessons Ready",
                                style = MaterialTheme.typography.titleSmall,
                            )
                            Text(
                                text = stringResource(id = R.string.batch_deferred_notice),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterChip(
                        selected = selectedTier == null,
                        onClick = { onSelectTier(null) },
                        label = { Text("All (${course.totalLevels})") },
                        modifier = Modifier.testTag("tier_chip_all"),
                    )
                    DifficultyTier.entries.forEach { tier ->
                        val count = course.levels.count { it.tier == tier }
                        FilterChip(
                            selected = selectedTier == tier,
                            onClick = { onSelectTier(if (selectedTier == tier) null else tier) },
                            label = { Text("${tier.label} ($count)") },
                            modifier = Modifier.testTag("tier_chip_${tier.name.lowercase()}"),
                        )
                    }
                }
            }

            if (filteredLevels.isEmpty()) {
                item {
                    AcademyEmptyStateCard(
                        icon = Icons.Filled.Layers,
                        title = "No levels match this filter",
                        body = "Select 'All' to view all 46 Kotlin curriculum levels.",
                        actionLabel = "Show All Levels",
                        onActionClick = { onSelectTier(null) },
                    )
                }
            } else {
                items(
                    items = filteredLevels,
                    key = { it.id },
                ) { level ->
                    CurriculumLevelCard(
                        level = level,
                        levelProgress = levelProgressById[level.id],
                        moduleProgressById = moduleProgressById,
                        isExpanded = level.id in expandedLevelIds,
                        isBookmarked = level.id in bookmarkedTargetIds,
                        onToggleExpand = { onToggleLevelExpanded(level.id) },
                        onToggleBookmark = { onToggleLevelBookmark(level) },
                        onOpenModule = onOpenModule,
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun CurriculumLevelCard(
    level: CourseLevel,
    levelProgress: LevelProgressSummary?,
    moduleProgressById: Map<String, ModuleProgressSummary>,
    isExpanded: Boolean,
    isBookmarked: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBookmark: () -> Unit,
    onOpenModule: (String) -> Unit,
) {
    val academyColors = LocalAcademyColors.current
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(
            width = 1.dp,
            color = if (isExpanded) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            },
        ),
        onClick = onToggleExpand,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("level_card_${level.levelNumber}"),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "LEVEL %02d".format(level.levelNumber),
                            style = MaterialTheme.typography.labelSmall,
                            color = academyColors.accentSky,
                        )
                        TierBadge(tier = level.tier)
                        AvailabilityBadge(status = level.status)
                    }
                    Text(
                        text = level.title,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = level.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("level_bookmark_${level.levelNumber}"),
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = if (isBookmarked) "Remove level bookmark" else "Bookmark level",
                            tint = if (isBookmarked) academyColors.accentSky else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Icon(
                        imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (isExpanded) "Collapse modules" else "Expand modules",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            if (level.hasPublishedLessonContent && levelProgress != null && levelProgress.totalLessons > 0) {
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "${levelProgress.completedLessons}/${levelProgress.totalLessons} lessons completed",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = "${levelProgress.progressPercent}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    LinearProgressIndicator(
                        progress = { levelProgress.progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                    )
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier.padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    level.modules.forEach { module ->
                        val modProgress = moduleProgressById[module.id]
                        val hasAuthored = module.authoredLessons.isNotEmpty()
                        Surface(
                            onClick = { onOpenModule(module.id) },
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("module_card_${module.id}"),
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = "Module %02d".format(module.orderIndex),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = if (hasAuthored && modProgress != null) {
                                                "${modProgress.completedLessons}/${modProgress.totalLessons} lessons • ${modProgress.status.label}"
                                            } else {
                                                "Catalog Outlined"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (hasAuthored) {
                                                academyColors.success
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = "Open module details",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(14.dp),
                                        )
                                    }
                                }
                                Text(
                                    text = module.title,
                                    style = MaterialTheme.typography.titleSmall,
                                )
                                Text(
                                    text = module.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
