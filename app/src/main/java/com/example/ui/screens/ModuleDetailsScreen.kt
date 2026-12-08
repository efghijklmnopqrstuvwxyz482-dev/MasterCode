package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseLesson
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.LessonProgressStatus
import com.example.domain.model.ModuleProgressSummary
import com.example.domain.model.UserProgress
import com.example.ui.components.AcademyEmptyStateCard
import com.example.ui.components.AcademyErrorState
import com.example.ui.components.AvailabilityBadge
import com.example.ui.components.StatusPill
import com.example.ui.components.TierBadge
import com.example.ui.theme.LocalAcademyColors

@Composable
fun ModuleDetailsScreen(
    courseId: String,
    level: CourseLevel?,
    module: CourseModule?,
    moduleProgress: ModuleProgressSummary?,
    userProgress: UserProgress,
    bookmarkedTargetIds: Set<String>,
    onToggleModuleBookmark: (CourseModule) -> Unit,
    onToggleLessonBookmark: (CourseLesson) -> Unit,
    onOpenLesson: (String) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (module == null || level == null) {
        AcademyErrorState(
            title = "Module unavailable",
            message = "The requested module could not be found in this course catalog.",
            onRetry = onNavigateBack,
            modifier = modifier,
        )
        return
    }

    val academyColors = LocalAcademyColors.current
    val authoredLessons = module.authoredLessons
    val progress = moduleProgress ?: ModuleProgressSummary(
        moduleId = module.id,
        completedLessons = 0,
        totalLessons = authoredLessons.size,
        progressFraction = 0f,
        status = LessonProgressStatus.NOT_STARTED,
    )
    val isModuleBookmarked = module.id in bookmarkedTargetIds

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("module_details_screen"),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    StatusPill(
                                        text = "LEVEL %02d • MODULE %02d".format(level.levelNumber, module.orderIndex),
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    )
                                    AvailabilityBadge(status = module.status)
                                }
                                Text(
                                    text = module.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                )
                            }

                            IconButton(
                                onClick = { onToggleModuleBookmark(module) },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("module_bookmark_button"),
                            ) {
                                Icon(
                                    imageVector = if (isModuleBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = if (isModuleBookmarked) "Remove module bookmark" else "Bookmark module",
                                    tint = if (isModuleBookmarked) academyColors.accentSky else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        Text(
                            text = module.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TierBadge(tier = level.tier)
                            val (statusBg, statusFg) = when (progress.status) {
                                LessonProgressStatus.COMPLETED -> academyColors.successContainer to academyColors.onSuccessContainer
                                LessonProgressStatus.IN_PROGRESS -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
                                LessonProgressStatus.NOT_STARTED -> MaterialTheme.colorScheme.surfaceContainerHighest to MaterialTheme.colorScheme.onSurfaceVariant
                            }
                            StatusPill(
                                text = progress.status.label,
                                containerColor = statusBg,
                                contentColor = statusFg,
                            )
                            val duration = module.estimatedMinutes
                            if (duration != null) {
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Schedule,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(13.dp),
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "$duration min",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                }
                            }
                        }

                        if (authoredLessons.isNotEmpty()) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = "${progress.completedLessons} of ${progress.totalLessons} lessons completed",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "${progress.progressPercent}%",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { progress.progressFraction },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(4.dp)),
                                    color = if (progress.status == LessonProgressStatus.COMPLETED) {
                                        academyColors.success
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    },
                                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                )
                            }
                        }
                    }
                }
            }

            if (authoredLessons.isEmpty() || module.status == ContentAvailabilityStatus.CATALOG_OUTLINED) {
                item {
                    AcademyEmptyStateCard(
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        title = "Catalog Outlined • Upcoming Batch",
                        body = "Level ${level.levelNumber} modules are outlined in the 46-level roadmap. Complete authored lessons are currently available in Levels 1 through 10.",
                        actionLabel = "Back to Syllabus",
                        onActionClick = onNavigateBack,
                    )
                }
            } else {
                item {
                    Text(
                        text = "Lessons (${authoredLessons.size})",
                        style = MaterialTheme.typography.titleMedium,
                    )
                }

                items(
                    items = authoredLessons.sortedBy { it.orderIndex },
                    key = { it.id },
                ) { lesson ->
                    val isCompleted = lesson.id in userProgress.completedLessonIds
                    val isOpened = lesson.id in userProgress.recentLessonIds ||
                        userProgress.lastOpenedLessonByCourse[courseId] == lesson.id
                    val isBookmarked = lesson.id in bookmarkedTargetIds
                    val bestQuizScore = userProgress.quizScoresByLessonId[lesson.id]

                    ModuleLessonCard(
                        lesson = lesson,
                        isCompleted = isCompleted,
                        isInProgress = !isCompleted && isOpened,
                        isBookmarked = isBookmarked,
                        bestQuizScore = bestQuizScore,
                        onOpen = { onOpenLesson(lesson.id) },
                        onToggleBookmark = { onToggleLessonBookmark(lesson) },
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
private fun ModuleLessonCard(
    lesson: CourseLesson,
    isCompleted: Boolean,
    isInProgress: Boolean,
    isBookmarked: Boolean,
    bestQuizScore: Int?,
    onOpen: () -> Unit,
    onToggleBookmark: () -> Unit,
) {
    val academyColors = LocalAcademyColors.current
    Card(
        onClick = onOpen,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(
            width = 1.dp,
            color = if (isCompleted) {
                academyColors.success.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            },
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("lesson_card_${lesson.id}"),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = if (isCompleted) {
                            Icons.Filled.CheckCircle
                        } else {
                            Icons.Outlined.RadioButtonUnchecked
                        },
                        contentDescription = if (isCompleted) "Lesson completed" else "Lesson status",
                        tint = when {
                            isCompleted -> academyColors.success
                            isInProgress -> academyColors.accentSky
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(20.dp),
                    )
                    Text(
                        text = "LESSON %02d".format(lesson.orderIndex),
                        style = MaterialTheme.typography.labelSmall,
                        color = academyColors.accentSky,
                    )
                    TierBadge(tier = lesson.difficulty)
                    if (isCompleted) {
                        StatusPill(
                            text = "Completed",
                            containerColor = academyColors.successContainer,
                            contentColor = academyColors.onSuccessContainer,
                        )
                    } else if (isInProgress) {
                        StatusPill(
                            text = "In Progress",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }

                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("lesson_bookmark_${lesson.id}"),
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked) "Remove lesson bookmark" else "Bookmark lesson",
                        tint = if (isBookmarked) academyColors.accentSky else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleMedium,
            )

            Text(
                text = lesson.shortDescription,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "${lesson.estimatedMinutes} min read • ${lesson.sections.size} sections",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (lesson.hasQuiz) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Quiz,
                                contentDescription = null,
                                tint = academyColors.accentViolet,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = if (bestQuizScore != null) {
                                    "Quiz • Best $bestQuizScore%"
                                } else {
                                    "${lesson.quizQuestions.size} Qs"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = academyColors.accentViolet,
                            )
                        }
                    }
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Open lesson",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}
