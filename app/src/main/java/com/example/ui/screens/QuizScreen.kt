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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.domain.model.CourseLesson
import com.example.domain.model.LessonQuiz
import com.example.domain.model.QuizAttemptResult
import com.example.domain.model.QuizQuestion
import com.example.domain.model.UserProgress
import com.example.domain.model.UserSettings
import com.example.domain.quiz.QuizEvaluator
import com.example.ui.components.AcademyErrorState
import com.example.ui.components.KotlinCodeViewer
import com.example.ui.components.StatusPill
import com.example.ui.theme.LocalAcademyColors
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date

@Composable
fun QuizScreen(
    courseId: String,
    lesson: CourseLesson?,
    userProgress: UserProgress,
    settings: UserSettings,
    onSubmitQuiz: suspend (Map<String, Set<Int>>) -> Result<QuizAttemptResult>,
    onReturnToLesson: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val quiz: LessonQuiz? = lesson?.quiz
    if (lesson == null || quiz == null || quiz.questions.isEmpty()) {
        AcademyErrorState(
            title = "Quiz unavailable",
            message = "No interactive quiz is available for this lesson yet.",
            onRetry = onReturnToLesson,
            modifier = modifier,
        )
        return
    }

    val coroutineScope = rememberCoroutineScope()
    val selections = remember(quiz.id) { mutableStateMapOf<String, Set<Int>>() }
    val checkedQuestions = remember(quiz.id) { mutableStateMapOf<String, Boolean>() }
    var currentIndex by remember(quiz.id) { mutableIntStateOf(0) }
    var submittedResult by remember(quiz.id) { mutableStateOf<QuizAttemptResult?>(null) }

    val pastAttempts = remember(userProgress.quizAttempts, lesson.id) {
        userProgress.quizAttempts.filter { it.lessonId == lesson.id }
    }

    val activeResult = submittedResult
    if (activeResult == null) {
        val currentQuestion = quiz.questions[currentIndex]
        val currentSelected = selections[currentQuestion.id].orEmpty()
        val isChecked = checkedQuestions[currentQuestion.id] == true
        val evaluation = if (isChecked) {
            QuizEvaluator.evaluateQuestion(currentQuestion, currentSelected)
        } else {
            null
        }
        val answeredCount = quiz.questions.count { !selections[it.id].isNullOrEmpty() }

        QuizQuestionView(
            lessonTitle = lesson.title,
            quiz = quiz,
            question = currentQuestion,
            questionIndex = currentIndex,
            totalQuestions = quiz.questions.size,
            answeredCount = answeredCount,
            selectedIndices = currentSelected,
            evaluation = evaluation?.isCorrect,
            showLineNumbers = settings.showLineNumbersInCode,
            instantFeedbackEnabled = settings.instantQuizFeedback,
            onToggleOption = { optionIndex ->
                if (!isChecked) {
                    val updated = if (currentQuestion.type.isMultiSelect) {
                        if (optionIndex in currentSelected) {
                            currentSelected - optionIndex
                        } else {
                            currentSelected + optionIndex
                        }
                    } else {
                        setOf(optionIndex)
                    }
                    selections[currentQuestion.id] = updated
                }
            },
            onCheckAnswer = {
                if (currentSelected.isNotEmpty()) {
                    checkedQuestions[currentQuestion.id] = true
                }
            },
            onPrevious = {
                if (currentIndex > 0) currentIndex--
            },
            onNext = {
                if (currentIndex < quiz.questions.lastIndex) currentIndex++
            },
            onSubmit = {
                coroutineScope.launch {
                    val result = onSubmitQuiz(selections.toMap())
                    result.onSuccess { submittedResult = it }
                }
            },
            modifier = modifier,
        )
    } else {
        QuizResultView(
            lessonTitle = lesson.title,
            quiz = quiz,
            result = activeResult,
            selections = selections.toMap(),
            pastAttempts = pastAttempts,
            showLineNumbers = settings.showLineNumbersInCode,
            onRetry = {
                selections.clear()
                checkedQuestions.clear()
                currentIndex = 0
                submittedResult = null
            },
            onReturnToLesson = onReturnToLesson,
            modifier = modifier,
        )
    }
}

@Composable
private fun QuizQuestionView(
    lessonTitle: String,
    quiz: LessonQuiz,
    question: QuizQuestion,
    questionIndex: Int,
    totalQuestions: Int,
    answeredCount: Int,
    selectedIndices: Set<Int>,
    evaluation: Boolean?,
    showLineNumbers: Boolean,
    instantFeedbackEnabled: Boolean,
    onToggleOption: (Int) -> Unit,
    onCheckAnswer: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val academyColors = LocalAcademyColors.current
    val progressFraction = (questionIndex + 1).toFloat() / totalQuestions.toFloat()

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("quiz_screen"),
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
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            StatusPill(
                                text = question.type.label,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            Text(
                                text = "Question ${questionIndex + 1} / $totalQuestions • Pass ${quiz.passingPercentage}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Text(
                            text = lessonTitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = academyColors.accentSky,
                        )
                        LinearProgressIndicator(
                            progress = { progressFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                        )
                        Text(
                            text = "Answered: $answeredCount of $totalQuestions",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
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
                            text = question.question,
                            style = MaterialTheme.typography.titleMedium,
                        )
                        if (question.type.isMultiSelect) {
                            Text(
                                text = "Select all options that apply",
                                style = MaterialTheme.typography.labelMedium,
                                color = academyColors.accentViolet,
                            )
                        }
                        if (!question.codeSnippet.isNullOrBlank()) {
                            KotlinCodeViewer(
                                code = question.codeSnippet,
                                title = "Code Snippet",
                                showLineNumbers = showLineNumbers,
                            )
                        }
                    }
                }
            }

            itemsIndexed(question.options) { idx, optionText ->
                val isSelected = idx in selectedIndices
                val isCorrectOption = idx in question.correctOptionIndices
                val borderColor = when {
                    evaluation != null && isCorrectOption -> academyColors.success
                    evaluation != null && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.error
                    isSelected -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.outlineVariant
                }
                val containerColor = when {
                    evaluation != null && isCorrectOption -> academyColors.successContainer.copy(alpha = 0.4f)
                    evaluation != null && isSelected && !isCorrectOption -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f)
                    isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    else -> MaterialTheme.colorScheme.surfaceContainer
                }

                Card(
                    onClick = { onToggleOption(idx) },
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = containerColor),
                    border = BorderStroke(1.5.dp, borderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("quiz_option_$idx"),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        val icon = if (question.type.isMultiSelect) {
                            if (isSelected) Icons.Filled.CheckBox else Icons.Filled.CheckBoxOutlineBlank
                        } else {
                            if (isSelected) Icons.Filled.RadioButtonChecked else Icons.Filled.RadioButtonUnchecked
                        }
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = borderColor,
                        )
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            if (evaluation != null) {
                item {
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(
                            containerColor = if (evaluation) {
                                academyColors.successContainer.copy(alpha = 0.4f)
                            } else {
                                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f)
                            },
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (evaluation) academyColors.success else MaterialTheme.colorScheme.error,
                        ),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = if (evaluation) "Correct!" else "Not quite right",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (evaluation) academyColors.success else MaterialTheme.colorScheme.error,
                            )
                            Text(
                                text = question.explanation,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (instantFeedbackEnabled && evaluation == null) {
                        OutlinedButton(
                            onClick = onCheckAnswer,
                            enabled = selectedIndices.isNotEmpty(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("quiz_check_answer_button"),
                        ) {
                            Text("Check Answer & View Explanation")
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedButton(
                            onClick = onPrevious,
                            enabled = questionIndex > 0,
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("quiz_prev_button"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Previous")
                        }

                        if (questionIndex < totalQuestions - 1) {
                            Button(
                                onClick = onNext,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("quiz_next_button"),
                            ) {
                                Text("Next")
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        } else {
                            Button(
                                onClick = onSubmit,
                                enabled = answeredCount > 0,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("quiz_submit_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Quiz,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Submit Quiz")
                            }
                        }
                    }

                    if (questionIndex < totalQuestions - 1 && answeredCount == totalQuestions) {
                        FilledTonalButton(
                            onClick = onSubmit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize(),
                        ) {
                            Text("Submit All Answers")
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
private fun QuizResultView(
    lessonTitle: String,
    quiz: LessonQuiz,
    result: QuizAttemptResult,
    selections: Map<String, Set<Int>>,
    pastAttempts: List<QuizAttemptResult>,
    showLineNumbers: Boolean,
    onRetry: () -> Unit,
    onReturnToLesson: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val academyColors = LocalAcademyColors.current
    val dateFormatter = remember { DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("quiz_result_screen"),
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
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
                    border = BorderStroke(
                        1.5.dp,
                        if (result.passed) academyColors.success else academyColors.warning,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EmojiEvents,
                            contentDescription = null,
                            tint = if (result.passed) academyColors.success else academyColors.warning,
                            modifier = Modifier.size(44.dp),
                        )
                        StatusPill(
                            text = if (result.passed) "PASSED" else "NEEDS REVIEW",
                            containerColor = if (result.passed) {
                                academyColors.successContainer
                            } else {
                                MaterialTheme.colorScheme.errorContainer
                            },
                            contentColor = if (result.passed) {
                                academyColors.onSuccessContainer
                            } else {
                                MaterialTheme.colorScheme.onErrorContainer
                            },
                        )
                        Text(
                            text = "${result.percentage}% Score",
                            style = MaterialTheme.typography.headlineMedium,
                            color = if (result.passed) academyColors.success else MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = lessonTitle,
                            style = MaterialTheme.typography.titleSmall,
                        )
                        Text(
                            text = "${result.correctAnswers} correct • ${result.incorrectAnswers} incorrect • ${result.totalQuestions} total (Pass mark ${result.passingPercentage}%)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            OutlinedButton(
                                onClick = onRetry,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("quiz_retry_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Retry Quiz")
                            }
                            Button(
                                onClick = onReturnToLesson,
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("quiz_return_lesson_button"),
                            ) {
                                Text("Back to Lesson")
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Answer Breakdown",
                    style = MaterialTheme.typography.titleMedium,
                )
            }

            itemsIndexed(quiz.questions) { idx, question ->
                val eval = QuizEvaluator.evaluateQuestion(question, selections[question.id].orEmpty())
                Card(
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(
                        1.dp,
                        if (eval.isCorrect) academyColors.success.copy(alpha = 0.5f) else MaterialTheme.colorScheme.error.copy(alpha = 0.5f),
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Q${idx + 1} • ${question.type.label}",
                                style = MaterialTheme.typography.labelSmall,
                                color = academyColors.accentSky,
                            )
                            Icon(
                                imageVector = if (eval.isCorrect) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                                contentDescription = null,
                                tint = if (eval.isCorrect) academyColors.success else MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                        Text(text = question.question, style = MaterialTheme.typography.titleSmall)
                        if (!question.codeSnippet.isNullOrBlank()) {
                            KotlinCodeViewer(
                                code = question.codeSnippet,
                                title = "Question Snippet",
                                showLineNumbers = showLineNumbers,
                            )
                        }
                        val chosenText = eval.selectedIndices
                            .mapNotNull { question.options.getOrNull(it) }
                            .joinToString("; ")
                            .ifBlank { "No answer selected" }
                        val correctText = eval.correctIndices
                            .mapNotNull { question.options.getOrNull(it) }
                            .joinToString("; ")
                        Text(
                            text = "Your answer: $chosenText",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (eval.isCorrect) academyColors.success else MaterialTheme.colorScheme.error,
                        )
                        if (!eval.isCorrect) {
                            Text(
                                text = "Correct answer: $correctText",
                                style = MaterialTheme.typography.bodySmall,
                                color = academyColors.success,
                            )
                        }
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            if (pastAttempts.isNotEmpty()) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "Saved Quiz Attempts (${pastAttempts.size})",
                                style = MaterialTheme.typography.titleSmall,
                            )
                            pastAttempts.take(5).forEach { attempt ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = "${attempt.percentage}% (${attempt.correctAnswers}/${attempt.totalQuestions}) • ${if (attempt.passed) "Passed" else "Review"}",
                                        style = MaterialTheme.typography.bodySmall,
                                    )
                                    Text(
                                        text = dateFormatter.format(Date(attempt.attemptedAtEpochMs)),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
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
