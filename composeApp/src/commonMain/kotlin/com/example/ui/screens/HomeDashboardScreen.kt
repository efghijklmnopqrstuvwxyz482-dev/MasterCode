package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.domain.model.Course
import com.example.domain.model.CourseProgressSummary
import com.example.ui.components.AcademyEmptyStateCard
import com.example.ui.components.KotlinCourseCard
import com.example.ui.components.StatusPill
import com.example.ui.theme.LocalAcademyColors
import com.example.ui.viewmodel.AcademyAppData

@Composable
fun HomeDashboardScreen(
    data: AcademyAppData,
    onOpenSearch: () -> Unit,
    onOpenLanguages: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenCourseDetails: (String) -> Unit,
    onOpenCourseContents: (String) -> Unit,
    onOpenLesson: (String, String) -> Unit,
    onEnrollCourse: (String) -> Unit,
    onToggleCourseBookmark: (Course) -> Unit,
    modifier: Modifier = Modifier,
) {
    val kotlinCourse = data.kotlinCourse
    val kotlinProgress = data.kotlinProgress

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("home_dashboard_screen"),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item {
                WelcomeHeroCard(
                    onOpenSearch = onOpenSearch,
                    onExploreKotlin = {
                        kotlinCourse?.let { onOpenCourseContents(it.id) }
                    },
                )
            }

            item {
                LearningSummaryRow(
                    enrolledCount = data.userProgress.enrolledCourseIds.size,
                    levelsCount = kotlinCourse?.totalLevels ?: 0,
                    completedLessonsCount = data.userProgress.completedLessonIds.size,
                    bookmarksCount = data.bookmarks.size,
                )
            }

            if (kotlinCourse != null && kotlinProgress != null) {
                item {
                    ContinueLearningSection(
                        course = kotlinCourse,
                        progress = kotlinProgress,
                        onEnroll = { onEnrollCourse(kotlinCourse.id) },
                        onOpenContents = { onOpenCourseContents(kotlinCourse.id) },
                        onResumeLesson = { lessonId ->
                            onOpenLesson(kotlinCourse.id, lessonId)
                        },
                    )
                }

                item {
                    SectionHeader(
                        title = stringResource(id = R.string.home_available_courses),
                        actionText = "All Languages",
                        onActionClick = onOpenLanguages,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    KotlinCourseCard(
                        course = kotlinCourse,
                        progressSummary = kotlinProgress,
                        isBookmarked = kotlinCourse.id in data.bookmarkedTargetIds,
                        onOpenDetails = { onOpenCourseDetails(kotlinCourse.id) },
                        onOpenContents = { onOpenCourseContents(kotlinCourse.id) },
                        onEnrollClick = { onEnrollCourse(kotlinCourse.id) },
                        onToggleBookmark = { onToggleCourseBookmark(kotlinCourse) },
                    )
                }

                item {
                    LearningProgressCard(
                        course = kotlinCourse,
                        progress = kotlinProgress,
                        onOpenContents = { onOpenCourseContents(kotlinCourse.id) },
                    )
                }
            }

            item {
                SectionHeader(
                    title = stringResource(id = R.string.home_recent_lessons),
                    actionText = null,
                    onActionClick = null,
                )
                Spacer(modifier = Modifier.height(8.dp))
                if (data.userProgress.recentLessonIds.isEmpty() || kotlinCourse == null) {
                    AcademyEmptyStateCard(
                        icon = Icons.Filled.History,
                        title = stringResource(id = R.string.empty_recent_lessons_title),
                        body = stringResource(id = R.string.empty_recent_lessons_body),
                        actionLabel = "Explore Curriculum",
                        onActionClick = {
                            kotlinCourse?.let { onOpenCourseContents(it.id) }
                        },
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        data.userProgress.recentLessonIds.forEach { lessonId ->
                            val lesson = KotlinCurriculumCatalog.findLesson(kotlinCourse, lessonId)
                            val module = KotlinCurriculumCatalog.findModuleForLesson(kotlinCourse, lessonId)
                            if (lesson != null) {
                                val isDone = lessonId in data.userProgress.completedLessonIds
                                Card(
                                    onClick = { onOpenLesson(kotlinCourse.id, lesson.id) },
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
                                            Text(
                                                text = module?.title ?: "Kotlin Lesson",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary,
                                            )
                                            Text(
                                                text = lesson.title,
                                                style = MaterialTheme.typography.titleSmall,
                                            )
                                            Text(
                                                text = if (isDone) "Completed • ${lesson.estimatedMinutes} min" else "In Progress • ${lesson.estimatedMinutes} min",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = "Open lesson",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                BookmarksShortcutCard(
                    bookmarkCount = data.bookmarks.size,
                    latestBookmarkTitle = data.bookmarks.firstOrNull()?.title,
                    onOpenBookmarks = onOpenBookmarks,
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun WelcomeHeroCard(
    onOpenSearch: () -> Unit,
    onExploreKotlin: () -> Unit,
) {
    val academyColors = LocalAcademyColors.current
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.25f),
                            MaterialTheme.colorScheme.surfaceContainer,
                        )
                    )
                )
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            StatusPill(
                text = "RELEASE 1 • KOTLIN TRACK ACTIVE",
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            )

            Text(
                text = stringResource(id = R.string.home_welcome_title),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = stringResource(id = R.string.home_welcome_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Surface(
                onClick = onOpenSearch,
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("home_search_shortcut"),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = academyColors.accentIndigo,
                    )
                    Text(
                        text = stringResource(id = R.string.home_search_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            FilledTonalButton(
                onClick = onExploreKotlin,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("home_explore_curriculum_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(id = R.string.action_explore_curriculum))
            }
        }
    }
}

@Composable
private fun LearningSummaryRow(
    enrolledCount: Int,
    levelsCount: Int,
    completedLessonsCount: Int,
    bookmarksCount: Int,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = stringResource(id = R.string.home_summary_title),
            style = MaterialTheme.typography.titleMedium,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SummaryMetricTile(
                icon = Icons.Filled.RocketLaunch,
                value = enrolledCount.toString(),
                label = "Enrolled",
                modifier = Modifier.weight(1f),
            )
            SummaryMetricTile(
                icon = Icons.Filled.Layers,
                value = levelsCount.toString(),
                label = "Levels",
                modifier = Modifier.weight(1f),
            )
            SummaryMetricTile(
                icon = Icons.Filled.CheckCircle,
                value = completedLessonsCount.toString(),
                label = "Done",
                modifier = Modifier.weight(1f),
            )
            SummaryMetricTile(
                icon = Icons.Filled.Bookmarks,
                value = bookmarksCount.toString(),
                label = "Saved",
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun SummaryMetricTile(
    icon: ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ContinueLearningSection(
    course: Course,
    progress: CourseProgressSummary,
    onEnroll: () -> Unit,
    onOpenContents: () -> Unit,
    onResumeLesson: (String) -> Unit,
) {
    val academyColors = LocalAcademyColors.current
    val lastLesson = progress.lastOpenedLessonId?.let { KotlinCurriculumCatalog.findLesson(course, it) }
    val firstAuthoredLesson = course.authoredLessons.firstOrNull()

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = stringResource(id = R.string.home_continue_title),
            style = MaterialTheme.typography.titleMedium,
        )
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            ),
            border = BorderStroke(1.dp, academyColors.accentIndigo.copy(alpha = 0.4f)),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (progress.isEnrolled) "Active Track: Kotlin" else "Ready to Begin",
                        style = MaterialTheme.typography.labelMedium,
                        color = academyColors.accentSky,
                    )
                    Text(
                        text = "${progress.completedLessons}/${progress.totalLessons} Lessons Done",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Text(
                    text = when {
                        lastLesson != null -> "Resume: ${lastLesson.title}"
                        progress.isEnrolled -> "Start Level 1: Kotlin Fundamentals"
                        else -> "Enroll in the Complete Kotlin Programming Course"
                    },
                    style = MaterialTheme.typography.titleMedium,
                )

                val activeLevelCount = course.levels.count { it.hasPublishedLessonContent }
                Text(
                    text = when {
                        lastLesson != null -> lastLesson.shortDescription
                        progress.isEnrolled -> "Levels 1–$activeLevelCount are ready with ${course.totalLessons} full lessons and interactive quizzes. Levels ${activeLevelCount + 1}–${course.totalLevels} remain outlined."
                        else -> "Start with Levels 1–$activeLevelCount (${course.totalLessons} full 20-section lessons + quizzes) inside the ${course.totalLevels}-level roadmap."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (!progress.isEnrolled) {
                        Button(
                            onClick = onEnroll,
                            modifier = Modifier.minimumInteractiveComponentSize(),
                        ) {
                            Text(stringResource(id = R.string.action_enroll))
                        }
                    } else {
                        val targetLesson = lastLesson ?: firstAuthoredLesson
                        if (targetLesson != null) {
                            Button(
                                onClick = { onResumeLesson(targetLesson.id) },
                                modifier = Modifier.minimumInteractiveComponentSize(),
                            ) {
                                Text(if (lastLesson != null) "Resume Lesson" else "Start Lesson 1")
                            }
                        }
                    }
                    FilledTonalButton(
                        onClick = onOpenContents,
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    ) {
                        Text(if (progress.isEnrolled) "Syllabus" else "View Roadmap")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LearningProgressCard(
    course: Course,
    progress: CourseProgressSummary,
    onOpenContents: () -> Unit,
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Learning Progress",
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = "${progress.progressPercent}%",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }

            LinearProgressIndicator(
                progress = { progress.progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            )

            Text(
                text = "${progress.completedLevels} of ${course.totalLevels} levels completed • ${progress.completedModules} of ${progress.totalModules} modules completed",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            TextButton(
                onClick = onOpenContents,
                modifier = Modifier
                    .align(Alignment.End)
                    .minimumInteractiveComponentSize(),
            ) {
                Text("Inspect Syllabus")
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun BookmarksShortcutCard(
    bookmarkCount: Int,
    latestBookmarkTitle: String?,
    onOpenBookmarks: () -> Unit,
) {
    Card(
        onClick = onOpenBookmarks,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_bookmarks_shortcut"),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f),
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bookmarks,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(22.dp),
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = stringResource(id = R.string.home_bookmarks_shortcut),
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Text(
                        text = if (bookmarkCount == 0) {
                            "No saved items yet • Tap to open Bookmarks"
                        } else {
                            "$bookmarkCount saved • Latest: ${latestBookmarkTitle.orEmpty()}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Open bookmarks",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    actionText: String?,
    onActionClick: (() -> Unit)?,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        if (actionText != null && onActionClick != null) {
            TextButton(
                onClick = onActionClick,
                modifier = Modifier.minimumInteractiveComponentSize(),
            ) {
                Text(actionText)
            }
        }
    }
}
