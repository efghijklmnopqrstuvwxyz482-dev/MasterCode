package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.model.CourseLesson
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.LessonSection
import com.example.domain.model.LessonSectionType
import com.example.domain.model.PracticeExercise
import com.example.domain.model.UserProgress
import com.example.domain.model.UserSettings
import com.example.ui.components.AcademyErrorState
import com.example.ui.components.KotlinCodeViewer
import com.example.ui.components.StatusPill
import com.example.ui.components.TierBadge
import com.example.ui.theme.CodeFontFamily
import com.example.ui.theme.LocalAcademyColors

@Composable
fun LessonDetailsScreen(
    courseId: String,
    level: CourseLevel?,
    module: CourseModule?,
    lesson: CourseLesson?,
    userProgress: UserProgress,
    settings: UserSettings,
    isBookmarked: Boolean,
    onRecordLessonOpened: () -> Unit,
    onToggleCompleted: () -> Unit,
    onToggleBookmark: () -> Unit,
    onOpenQuiz: () -> Unit,
    onNavigateToLesson: (String) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (lesson == null || module == null || level == null) {
        AcademyErrorState(
            title = "Lesson not found",
            message = "The requested lesson could not be loaded from the local Kotlin catalog.",
            onRetry = onNavigateBack,
            modifier = modifier,
        )
        return
    }

    LaunchedEffect(courseId, lesson.id) {
        onRecordLessonOpened()
    }

    val academyColors = LocalAcademyColors.current
    val orderedSections = remember(lesson.id) { lesson.sections.sortedBy { it.orderIndex } }
    val expandedState = remember(lesson.id, settings.autoExpandCodeSections) {
        mutableStateMapOf<String, Boolean>().apply {
            orderedSections.forEach { section ->
                val isCodeHeavy = section.type == LessonSectionType.COMPLETE_SOURCE_CODE ||
                    section.type == LessonSectionType.PRACTICAL_ANDROID_EXAMPLE ||
                    section.type == LessonSectionType.EXPECTED_OUTPUT
                put(
                    section.id,
                    section.isApplicable && (!isCodeHeavy || settings.autoExpandCodeSections),
                )
            }
        }
    }

    val isCompleted = lesson.id in userProgress.completedLessonIds
    val bestQuizScore = userProgress.quizScoresByLessonId[lesson.id]
    val fontScale = settings.readingFontSize.scaleMultiplier

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("lesson_details_screen"),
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
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Text(
                                    text = "LEVEL ${level.levelNumber} • MODULE ${module.orderIndex} • LESSON ${lesson.orderIndex}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = academyColors.accentSky,
                                )
                                Text(
                                    text = lesson.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                )
                            }

                            IconButton(
                                onClick = onToggleBookmark,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("lesson_detail_bookmark_button"),
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = if (isBookmarked) "Remove lesson bookmark" else "Bookmark lesson",
                                    tint = if (isBookmarked) academyColors.accentSky else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        Text(
                            text = lesson.shortDescription,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = (MaterialTheme.typography.bodyMedium.fontSize.value * fontScale).sp,
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TierBadge(tier = lesson.difficulty)
                            StatusPill(
                                text = "${lesson.estimatedMinutes} min read",
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (isCompleted) {
                                StatusPill(
                                    text = "Completed",
                                    containerColor = academyColors.successContainer,
                                    contentColor = academyColors.onSuccessContainer,
                                )
                            }
                            if (bestQuizScore != null) {
                                StatusPill(
                                    text = "Quiz: $bestQuizScore%",
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            if (isCompleted) {
                                FilledTonalButton(
                                    onClick = onToggleCompleted,
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("lesson_top_complete_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = academyColors.success,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Completed")
                                }
                            } else {
                                Button(
                                    onClick = onToggleCompleted,
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("lesson_top_complete_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Mark Completed")
                                }
                            }

                            if (lesson.hasQuiz) {
                                OutlinedButton(
                                    onClick = onOpenQuiz,
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("lesson_top_quiz_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Quiz,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Quiz (${lesson.quizQuestions.size})")
                                }
                            }
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "${orderedSections.size} Structured Lesson Sections",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        TextButton(
                            onClick = { orderedSections.forEach { expandedState[it.id] = true } },
                        ) {
                            Text("Expand All")
                        }
                        TextButton(
                            onClick = { orderedSections.forEach { expandedState[it.id] = false } },
                        ) {
                            Text("Collapse All")
                        }
                    }
                }
            }

            items(
                items = orderedSections,
                key = { it.id },
            ) { section ->
                val isExpanded = expandedState[section.id] ?: true
                LessonSectionCard(
                    section = section,
                    lesson = lesson,
                    isExpanded = isExpanded,
                    fontScale = fontScale,
                    showLineNumbers = settings.showLineNumbersInCode,
                    onToggleExpand = { expandedState[section.id] = !isExpanded },
                    onOpenQuiz = onOpenQuiz,
                )
            }

            item {
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = "Lesson Actions & Navigation",
                            style = MaterialTheme.typography.titleSmall,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Button(
                                onClick = onToggleCompleted,
                                colors = if (isCompleted) {
                                    ButtonDefaults.filledTonalButtonColors()
                                } else {
                                    ButtonDefaults.buttonColors()
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("lesson_complete_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (isCompleted) "Completed ✓" else "Mark Completed")
                            }

                            if (lesson.hasQuiz) {
                                FilledTonalButton(
                                    onClick = onOpenQuiz,
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("lesson_start_quiz_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Quiz,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Start Quiz")
                                }
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            OutlinedButton(
                                onClick = { lesson.previousLessonId?.let(onNavigateToLesson) },
                                enabled = lesson.previousLessonId != null,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("lesson_prev_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Previous")
                            }

                            Button(
                                onClick = { lesson.nextLessonId?.let(onNavigateToLesson) },
                                enabled = lesson.nextLessonId != null,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("lesson_next_button"),
                            ) {
                                Text("Next Lesson")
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

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun LessonSectionCard(
    section: LessonSection,
    lesson: CourseLesson,
    isExpanded: Boolean,
    fontScale: Float,
    showLineNumbers: Boolean,
    onToggleExpand: () -> Unit,
    onOpenQuiz: () -> Unit,
) {
    val academyColors = LocalAcademyColors.current
    val bodyStyle = MaterialTheme.typography.bodyMedium.copy(
        fontSize = (MaterialTheme.typography.bodyMedium.fontSize.value * fontScale).sp,
        lineHeight = (MaterialTheme.typography.bodyMedium.lineHeight.value * fontScale).sp,
    )

    Card(
        onClick = onToggleExpand,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(
            width = 1.dp,
            color = if (isExpanded && section.isApplicable) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            },
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("lesson_section_${section.type.name.lowercase()}"),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = section.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = if (section.isApplicable) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                    )
                    if (!section.isApplicable) {
                        StatusPill(
                            text = "N/A",
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse section" else "Expand section",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier.padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    if (section.type == LessonSectionType.EXPECTED_OUTPUT && section.isApplicable) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = academyColors.codeSurface,
                            border = BorderStroke(1.dp, academyColors.codeBorder),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = section.body,
                                fontFamily = CodeFontFamily,
                                fontSize = (13f * fontScale).sp,
                                lineHeight = (20f * fontScale).sp,
                                color = Color(0xFF6EE7B7),
                                modifier = Modifier.padding(12.dp),
                            )
                        }
                    } else if (section.type == LessonSectionType.SYNTAX && section.isApplicable && section.codeBlock == null) {
                        KotlinCodeViewer(
                            code = section.body,
                            title = "Syntax Pattern",
                            showLineNumbers = false,
                            fontScale = fontScale,
                        )
                    } else {
                        Text(
                            text = section.body,
                            style = bodyStyle,
                            color = if (section.isApplicable) {
                                MaterialTheme.colorScheme.onSurface
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                        )
                    }

                    section.codeBlock?.let { example ->
                        KotlinCodeViewer(
                            code = example.sourceCode,
                            title = example.title,
                            filePath = example.filePath,
                            showLineNumbers = showLineNumbers,
                            fontScale = fontScale,
                        )
                    }

                    if (section.type == LessonSectionType.PRACTICE_EXERCISES && lesson.practiceExercises.isNotEmpty()) {
                        lesson.practiceExercises.forEach { exercise ->
                            PracticeExerciseCard(
                                exercise = exercise,
                                showLineNumbers = showLineNumbers,
                                fontScale = fontScale,
                            )
                        }
                    }

                    if (section.type == LessonSectionType.QUIZ && lesson.hasQuiz) {
                        FilledTonalButton(
                            onClick = onOpenQuiz,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("lesson_inline_quiz_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Quiz,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Launch Interactive Quiz (${lesson.quizQuestions.size} Questions)")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PracticeExerciseCard(
    exercise: PracticeExercise,
    showLineNumbers: Boolean,
    fontScale: Float,
) {
    val showSolution = remember(exercise.id) { mutableStateMapOf("open" to false) }
    val isSolutionOpen = showSolution["open"] == true

    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(text = exercise.title, style = MaterialTheme.typography.titleSmall)
            Text(
                text = exercise.prompt,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (exercise.starterCode.isNotBlank()) {
                KotlinCodeViewer(
                    code = exercise.starterCode,
                    title = "Starter Template",
                    showLineNumbers = showLineNumbers,
                    fontScale = fontScale,
                )
            }
            Text(
                text = "Hint: ${exercise.hint}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            if (exercise.sampleSolution.isNotBlank()) {
                OutlinedButton(
                    onClick = { showSolution["open"] = !isSolutionOpen },
                    modifier = Modifier.minimumInteractiveComponentSize(),
                ) {
                    Text(if (isSolutionOpen) "Hide Sample Solution" else "View Sample Solution")
                }
                if (isSolutionOpen) {
                    KotlinCodeViewer(
                        code = exercise.sampleSolution,
                        title = "Sample Solution",
                        showLineNumbers = showLineNumbers,
                        fontScale = fontScale,
                    )
                }
            }
        }
    }
}
