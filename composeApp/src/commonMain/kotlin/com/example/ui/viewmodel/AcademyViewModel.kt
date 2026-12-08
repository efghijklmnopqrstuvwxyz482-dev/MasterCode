package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.data.repository.AcademyRepository
import com.example.data.repository.LocalAcademyRepository
import com.example.domain.model.Bookmark
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.Course
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.CourseProgressSummary
import com.example.domain.model.DifficultyTier
import com.example.domain.model.LevelProgressSummary
import com.example.domain.model.ModuleProgressSummary
import com.example.domain.model.ProgrammingLanguage
import com.example.domain.model.QuizAttemptResult
import com.example.domain.model.ReadingFontSize
import com.example.domain.model.SearchResultItem
import com.example.domain.model.UserProgress
import com.example.domain.model.UserSettings
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface CurriculumUiState {
    data object Loading : CurriculumUiState
    data class Success(val data: AcademyAppData) : CurriculumUiState
    data class Error(val message: String) : CurriculumUiState
}

data class AcademyAppData(
    val languages: List<ProgrammingLanguage>,
    val courses: List<Course>,
    val kotlinCourse: Course?,
    val kotlinProgress: CourseProgressSummary?,
    val moduleProgressById: Map<String, ModuleProgressSummary>,
    val levelProgressById: Map<String, LevelProgressSummary>,
    val userProgress: UserProgress,
    val bookmarks: List<Bookmark>,
    val settings: UserSettings,
    val searchQuery: String,
    val searchResults: List<SearchResultItem>,
    val selectedTierFilter: DifficultyTier?,
    val expandedLevelIds: Set<String>,
) {
    val bookmarkedTargetIds: Set<String>
        get() = bookmarks.map { it.targetId }.toSet()

    fun moduleProgress(module: CourseModule): ModuleProgressSummary {
        return moduleProgressById[module.id] ?: ModuleProgressSummary(
            moduleId = module.id,
            completedLessons = 0,
            totalLessons = module.authoredLessons.size,
            progressFraction = 0f,
            status = com.example.domain.model.LessonProgressStatus.NOT_STARTED,
        )
    }

    fun levelProgress(level: CourseLevel): LevelProgressSummary {
        return levelProgressById[level.id] ?: LevelProgressSummary(
            levelId = level.id,
            completedLessons = 0,
            totalLessons = level.authoredLessons.size,
            progressFraction = 0f,
        )
    }
}

private data class UiFilterState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val searchQuery: String = "",
    val selectedTierFilter: DifficultyTier? = null,
    val expandedLevelIds: Set<String> = setOf("kt-level-01"),
)

class AcademyViewModel(
    private val repository: AcademyRepository = LocalAcademyRepository(),
) : ViewModel() {

    private val uiFilterState = MutableStateFlow(UiFilterState())

    val uiState: StateFlow<CurriculumUiState> = combine(
        repository.languages,
        repository.courses,
        repository.userProgress,
        repository.bookmarks,
        repository.userSettings,
        uiFilterState,
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val languages = values[0] as List<ProgrammingLanguage>
        @Suppress("UNCHECKED_CAST")
        val courses = values[1] as List<Course>
        val progress = values[2] as UserProgress
        @Suppress("UNCHECKED_CAST")
        val bookmarks = values[3] as List<Bookmark>
        val settings = values[4] as UserSettings
        val filter = values[5] as UiFilterState

        when {
            filter.isLoading -> CurriculumUiState.Loading
            filter.errorMessage != null -> CurriculumUiState.Error(filter.errorMessage)
            else -> {
                val kotlinCourse = courses.firstOrNull { it.id == KotlinCurriculumCatalog.KOTLIN_COURSE_ID }
                val kotlinProgress = kotlinCourse?.let {
                    repository.calculateCourseProgress(it, progress)
                }
                val moduleProgressById = kotlinCourse
                    ?.levels
                    ?.flatMap { it.modules }
                    ?.associate { module ->
                        module.id to repository.calculateModuleProgress(module, progress)
                    }
                    .orEmpty()
                val levelProgressById = kotlinCourse
                    ?.levels
                    ?.associate { level ->
                        level.id to repository.calculateLevelProgress(level, progress)
                    }
                    .orEmpty()
                val searchResults = repository.searchCurriculum(filter.searchQuery)
                CurriculumUiState.Success(
                    AcademyAppData(
                        languages = languages,
                        courses = courses,
                        kotlinCourse = kotlinCourse,
                        kotlinProgress = kotlinProgress,
                        moduleProgressById = moduleProgressById,
                        levelProgressById = levelProgressById,
                        userProgress = progress,
                        bookmarks = bookmarks,
                        settings = settings,
                        searchQuery = filter.searchQuery,
                        searchResults = searchResults,
                        selectedTierFilter = filter.selectedTierFilter,
                        expandedLevelIds = filter.expandedLevelIds,
                    )
                )
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CurriculumUiState.Loading,
    )

    init {
        loadCurriculum()
    }

    fun loadCurriculum() {
        viewModelScope.launch {
            uiFilterState.value = uiFilterState.value.copy(isLoading = true, errorMessage = null)
            val result = repository.loadCatalog()
            uiFilterState.value = result.fold(
                onSuccess = {
                    uiFilterState.value.copy(isLoading = false, errorMessage = null)
                },
                onFailure = { error ->
                    uiFilterState.value.copy(
                        isLoading = false,
                        errorMessage = error.message ?: "Failed to load curriculum catalog.",
                    )
                },
            )
        }
    }

    fun enrollInCourse(courseId: String) {
        viewModelScope.launch {
            repository.enrollInCourse(courseId)
        }
    }

    fun toggleBookmark(
        targetId: String,
        targetType: BookmarkTargetType,
        title: String,
        subtitle: String,
        courseId: String,
    ) {
        viewModelScope.launch {
            repository.toggleBookmark(
                targetId = targetId,
                targetType = targetType,
                title = title,
                subtitle = subtitle,
                courseId = courseId,
            )
        }
    }

    fun recordLessonOpened(courseId: String, lessonId: String) {
        viewModelScope.launch {
            repository.recordLessonOpened(courseId, lessonId)
        }
    }

    fun markLessonCompleted(courseId: String, lessonId: String) {
        viewModelScope.launch {
            repository.markLessonCompleted(courseId, lessonId)
        }
    }

    fun toggleLessonCompleted(courseId: String, lessonId: String) {
        viewModelScope.launch {
            repository.toggleLessonCompleted(courseId, lessonId)
        }
    }

    suspend fun submitQuizAttempt(
        courseId: String,
        lessonId: String,
        selectionsByQuestionId: Map<String, Set<Int>>,
    ): Result<QuizAttemptResult> {
        return repository.submitQuizAttempt(courseId, lessonId, selectionsByQuestionId)
    }

    fun updateSearchQuery(query: String) {
        uiFilterState.value = uiFilterState.value.copy(searchQuery = query)
    }

    fun selectTierFilter(tier: DifficultyTier?) {
        uiFilterState.value = uiFilterState.value.copy(selectedTierFilter = tier)
    }

    fun toggleLevelExpanded(levelId: String) {
        val current = uiFilterState.value.expandedLevelIds
        val updated = if (levelId in current) current - levelId else current + levelId
        uiFilterState.value = uiFilterState.value.copy(expandedLevelIds = updated)
    }

    fun cycleThemePreference(current: ThemePreference) {
        val next = when (current) {
            ThemePreference.DARK -> ThemePreference.LIGHT
            ThemePreference.LIGHT -> ThemePreference.SYSTEM
            ThemePreference.SYSTEM -> ThemePreference.DARK
        }
        viewModelScope.launch {
            repository.setThemePreference(next)
        }
    }

    fun setThemePreference(preference: ThemePreference) {
        viewModelScope.launch {
            repository.setThemePreference(preference)
        }
    }

    fun setReadingFontSize(fontSize: ReadingFontSize) {
        viewModelScope.launch {
            repository.updateUserSettings { it.copy(readingFontSize = fontSize) }
        }
    }

    fun setShowLineNumbers(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateUserSettings { it.copy(showLineNumbersInCode = enabled) }
        }
    }

    fun setAutoExpandCode(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateUserSettings { it.copy(autoExpandCodeSections = enabled) }
        }
    }

    fun setInstantQuizFeedback(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateUserSettings { it.copy(instantQuizFeedback = enabled) }
        }
    }

    companion object {
        fun provideFactory(
            repository: AcademyRepository = LocalAcademyRepository(),
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AcademyViewModel(repository) as T
            }
        }
    }
}
