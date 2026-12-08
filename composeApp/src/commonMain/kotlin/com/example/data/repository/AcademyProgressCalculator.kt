package com.example.data.repository

import com.example.domain.model.Course
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.CourseProgressSummary
import com.example.domain.model.LessonProgressStatus
import com.example.domain.model.LevelProgressSummary
import com.example.domain.model.ModuleProgressSummary
import com.example.domain.model.ProgrammingLanguage
import com.example.domain.model.SearchResultItem
import com.example.domain.model.SearchResultType
import com.example.domain.model.UserProgress

/**
 * Shared deterministic calculations for curriculum progress and offline search.
 * Counts only authored lessons ([isContentPublished]) so unauthored catalog levels (3–46)
 * are never falsely treated as completed.
 */
object AcademyProgressCalculator {

    fun completedModuleIdsForCourses(
        courses: List<Course>,
        completedLessonIds: Set<String>,
    ): Set<String> {
        return courses
            .flatMap { it.levels }
            .flatMap { it.modules }
            .filter { module ->
                val authored = module.authoredLessons
                authored.isNotEmpty() && authored.all { it.id in completedLessonIds }
            }
            .map { it.id }
            .toSet()
    }

    fun calculateModuleProgress(
        module: CourseModule,
        progress: UserProgress,
    ): ModuleProgressSummary {
        val authored = module.authoredLessons
        val total = authored.size
        if (total == 0) {
            return ModuleProgressSummary(
                moduleId = module.id,
                completedLessons = 0,
                totalLessons = 0,
                progressFraction = 0f,
                status = LessonProgressStatus.NOT_STARTED,
            )
        }
        val completed = authored.count { it.id in progress.completedLessonIds }
        val hasOpenedAny = authored.any { lesson ->
            lesson.id in progress.recentLessonIds ||
                progress.lastOpenedLessonByCourse.values.any { it == lesson.id } ||
                progress.quizAttempts.any { it.lessonId == lesson.id }
        }
        val status = when {
            completed >= total -> LessonProgressStatus.COMPLETED
            completed > 0 || hasOpenedAny -> LessonProgressStatus.IN_PROGRESS
            else -> LessonProgressStatus.NOT_STARTED
        }
        return ModuleProgressSummary(
            moduleId = module.id,
            completedLessons = completed,
            totalLessons = total,
            progressFraction = (completed.toFloat() / total.toFloat()).coerceIn(0f, 1f),
            status = status,
        )
    }

    fun calculateLevelProgress(
        level: CourseLevel,
        progress: UserProgress,
    ): LevelProgressSummary {
        val authored = level.authoredLessons
        val total = authored.size
        val completed = if (total == 0) {
            0
        } else {
            authored.count { it.id in progress.completedLessonIds }
        }
        val fraction = if (total == 0) 0f else completed.toFloat() / total.toFloat()
        return LevelProgressSummary(
            levelId = level.id,
            completedLessons = completed,
            totalLessons = total,
            progressFraction = fraction.coerceIn(0f, 1f),
        )
    }

    fun calculateCourseProgress(
        course: Course,
        progress: UserProgress,
    ): CourseProgressSummary {
        val authoredLessons = course.authoredLessons
        val totalLessons = authoredLessons.size
        val completedLessons = if (totalLessons == 0) {
            0
        } else {
            authoredLessons.count { it.id in progress.completedLessonIds }
        }

        val allModules = course.levels.flatMap { it.modules }
        val totalModules = allModules.size
        val completedModules = allModules.count { module ->
            val moduleAuthored = module.authoredLessons
            moduleAuthored.isNotEmpty() && moduleAuthored.all { it.id in progress.completedLessonIds }
        }

        val completedLevels = course.levels.count { level ->
            val levelAuthoredModules = level.modules.filter { it.authoredLessons.isNotEmpty() }
            levelAuthoredModules.isNotEmpty() &&
                levelAuthoredModules.size == level.modules.size &&
                levelAuthoredModules.all { module ->
                    module.authoredLessons.all { it.id in progress.completedLessonIds }
                }
        }

        val progressFraction = if (totalLessons == 0) {
            0f
        } else {
            completedLessons.toFloat() / totalLessons.toFloat()
        }

        return CourseProgressSummary(
            courseId = course.id,
            isEnrolled = course.id in progress.enrolledCourseIds,
            completedLessons = completedLessons,
            totalLessons = totalLessons,
            completedModules = completedModules,
            totalModules = totalModules,
            completedLevels = completedLevels,
            totalLevels = course.levels.size,
            progressFraction = progressFraction.coerceIn(0f, 1f),
            lastOpenedLessonId = progress.lastOpenedLessonByCourse[course.id],
        )
    }

    fun searchCurriculum(
        languages: List<ProgrammingLanguage>,
        courses: List<Course>,
        query: String,
    ): List<SearchResultItem> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return emptyList()

        val results = mutableListOf<SearchResultItem>()

        languages.forEach { language ->
            if (language.name.contains(trimmed, ignoreCase = true) ||
                language.tagline.contains(trimmed, ignoreCase = true)
            ) {
                val targetCourseId = language.featuredCourseId.orEmpty()
                if (targetCourseId.isNotEmpty()) {
                    results.add(
                        SearchResultItem(
                            id = "search-${language.id}",
                            type = SearchResultType.LANGUAGE,
                            title = language.name,
                            subtitle = language.tagline,
                            badge = "Language",
                            courseId = targetCourseId,
                        )
                    )
                }
            }
        }

        courses.forEach { course ->
            if (course.title.contains(trimmed, ignoreCase = true) ||
                course.subtitle.contains(trimmed, ignoreCase = true)
            ) {
                results.add(
                    SearchResultItem(
                        id = "search-${course.id}",
                        type = SearchResultType.COURSE,
                        title = course.title,
                        subtitle = course.subtitle,
                        badge = "Course",
                        courseId = course.id,
                    )
                )
            }

            course.levels.forEach { level ->
                val levelMatches = level.title.contains(trimmed, ignoreCase = true) ||
                    level.summary.contains(trimmed, ignoreCase = true) ||
                    "level ${level.levelNumber}".contains(trimmed, ignoreCase = true) ||
                    level.tier.label.contains(trimmed, ignoreCase = true)

                if (levelMatches) {
                    results.add(
                        SearchResultItem(
                            id = "search-${level.id}",
                            type = SearchResultType.LEVEL,
                            title = "Level ${level.levelNumber}: ${level.title}",
                            subtitle = level.summary,
                            badge = level.tier.label,
                            courseId = course.id,
                            levelId = level.id,
                        )
                    )
                }

                level.modules.forEach { module ->
                    if (module.title.contains(trimmed, ignoreCase = true) ||
                        module.description.contains(trimmed, ignoreCase = true)
                    ) {
                        results.add(
                            SearchResultItem(
                                id = "search-${module.id}",
                                type = SearchResultType.MODULE,
                                title = module.title,
                                subtitle = "Level ${level.levelNumber} • ${level.title}",
                                badge = "Module ${module.orderIndex}",
                                courseId = course.id,
                                levelId = level.id,
                                moduleId = module.id,
                            )
                        )
                    }

                    module.authoredLessons.forEach { lesson ->
                        val lessonMatches = lesson.title.contains(trimmed, ignoreCase = true) ||
                            lesson.shortDescription.contains(trimmed, ignoreCase = true) ||
                            lesson.topics.any {
                                it.title.contains(trimmed, ignoreCase = true) ||
                                    it.summary.contains(trimmed, ignoreCase = true)
                            }
                        if (lessonMatches) {
                            results.add(
                                SearchResultItem(
                                    id = "search-${lesson.id}",
                                    type = SearchResultType.LESSON,
                                    title = lesson.title,
                                    subtitle = "Level ${level.levelNumber} • ${module.title}",
                                    badge = "Lesson • ${lesson.estimatedMinutes}m",
                                    courseId = course.id,
                                    levelId = level.id,
                                    moduleId = module.id,
                                    lessonId = lesson.id,
                                )
                            )
                        }
                    }
                }
            }
        }

        return results
    }
}
