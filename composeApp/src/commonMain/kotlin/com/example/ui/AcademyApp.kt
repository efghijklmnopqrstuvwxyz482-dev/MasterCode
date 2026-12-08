package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.catalog.KotlinCurriculumCatalog
import com.example.domain.model.BookmarkTargetType
import com.example.domain.model.SearchResultType
import com.example.ui.components.AcademyErrorState
import com.example.ui.components.AcademyLoadingState
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.SettingsDialog
import com.example.ui.navigation.AppRoutes
import com.example.ui.navigation.BottomNavTab
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.CourseContentsScreen
import com.example.ui.screens.CourseDetailsScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.LessonDetailsScreen
import com.example.ui.screens.ModuleDetailsScreen
import com.example.ui.screens.ProgrammingLanguagesScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.CodeMasterAcademyTheme
import com.example.ui.theme.ThemePreference
import com.example.ui.viewmodel.AcademyAppData
import com.example.ui.viewmodel.AcademyViewModel
import com.example.ui.viewmodel.CurriculumUiState

@Composable
fun CodeMasterAcademyApp(
    viewModel: AcademyViewModel = viewModel(),
    splashAutoNavigateDelayMs: Long = 900L,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val successData = (uiState as? CurriculumUiState.Success)?.data
    val themePreference = successData?.settings?.themePreference ?: ThemePreference.DARK
    var showSettingsDialog by remember { mutableStateOf(false) }

    CodeMasterAcademyTheme(themePreference = themePreference) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route

        val isTopLevelTab = currentRoute in BottomNavTab.entries.map { it.route }
        val showChrome = currentRoute != null && currentRoute != AppRoutes.SPLASH

        val topBarTitle = when {
            currentRoute == AppRoutes.HOME -> "CodeMaster Academy"
            currentRoute == AppRoutes.LANGUAGES -> "Programming Languages"
            currentRoute == AppRoutes.SEARCH -> "Search Curriculum"
            currentRoute == AppRoutes.BOOKMARKS -> "Saved Bookmarks"
            currentRoute?.startsWith("course_details") == true -> "Course Details"
            currentRoute?.startsWith("course_contents") == true -> "Course Contents"
            currentRoute?.startsWith("module_details") == true -> "Module Details"
            currentRoute?.startsWith("lesson_details") == true -> "Lesson Reader"
            currentRoute?.startsWith("quiz") == true -> "Lesson Quiz"
            else -> "CodeMaster Academy"
        }

        val topBarSubtitle = when {
            currentRoute == AppRoutes.HOME -> "Kotlin Engineering Track"
            currentRoute?.startsWith("course_contents") == true -> "46-Level Roadmap • L1–10 Active"
            currentRoute?.startsWith("lesson_details") == true -> "20-Section Kotlin Guide"
            else -> null
        }

        if (showSettingsDialog && successData != null) {
            SettingsDialog(
                settings = successData.settings,
                onSelectTheme = viewModel::setThemePreference,
                onSelectFontSize = viewModel::setReadingFontSize,
                onToggleLineNumbers = viewModel::setShowLineNumbers,
                onToggleAutoExpandCode = viewModel::setAutoExpandCode,
                onToggleInstantQuizFeedback = viewModel::setInstantQuizFeedback,
                onDismiss = { showSettingsDialog = false },
            )
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavigationRail = maxWidth >= 700.dp && isTopLevelTab

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    if (showChrome) {
                        AcademyTopBar(
                            title = topBarTitle,
                            subtitle = topBarSubtitle,
                            showBackButton = !isTopLevelTab,
                            onBackClick = { navController.popBackStack() },
                            themePreference = themePreference,
                            onCycleTheme = { viewModel.cycleThemePreference(themePreference) },
                            onOpenSettings = { showSettingsDialog = true },
                            showBrandLogo = currentRoute == AppRoutes.HOME,
                        )
                    }
                },
                bottomBar = {
                    if (showChrome && isTopLevelTab && !useNavigationRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.testTag("bottom_navigation_bar"),
                        ) {
                            BottomNavTab.entries.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = {
                                        navController.navigate(tab.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label,
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag(tab.testTag),
                                )
                            }
                        }
                    }
                },
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    if (showChrome && useNavigationRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.testTag("navigation_rail"),
                        ) {
                            BottomNavTab.entries.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        navController.navigate(tab.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label,
                                        )
                                    },
                                    label = { Text(tab.label) },
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.fillMaxSize()) {
                        NavHost(
                            navController = navController,
                            startDestination = AppRoutes.SPLASH,
                        ) {
                            composable(AppRoutes.SPLASH) {
                                SplashScreen(
                                    autoNavigateDelayMs = splashAutoNavigateDelayMs,
                                    onFinished = {
                                        navController.navigate(AppRoutes.HOME) {
                                            popUpTo(AppRoutes.SPLASH) { inclusive = true }
                                        }
                                    },
                                )
                            }

                            composable(AppRoutes.HOME) {
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    HomeDashboardScreen(
                                        data = data,
                                        onOpenSearch = {
                                            navController.navigate(AppRoutes.SEARCH) {
                                                launchSingleTop = true
                                            }
                                        },
                                        onOpenLanguages = {
                                            navController.navigate(AppRoutes.LANGUAGES) {
                                                launchSingleTop = true
                                            }
                                        },
                                        onOpenBookmarks = {
                                            navController.navigate(AppRoutes.BOOKMARKS) {
                                                launchSingleTop = true
                                            }
                                        },
                                        onOpenCourseDetails = { courseId ->
                                            navController.navigate(AppRoutes.courseDetails(courseId))
                                        },
                                        onOpenCourseContents = { courseId ->
                                            navController.navigate(AppRoutes.courseContents(courseId))
                                        },
                                        onOpenLesson = { courseId, lessonId ->
                                            navController.navigate(AppRoutes.lessonDetails(courseId, lessonId))
                                        },
                                        onEnrollCourse = { courseId ->
                                            viewModel.enrollInCourse(courseId)
                                        },
                                        onToggleCourseBookmark = { course ->
                                            viewModel.toggleBookmark(
                                                targetId = course.id,
                                                targetType = BookmarkTargetType.COURSE,
                                                title = course.title,
                                                subtitle = course.subtitle,
                                                courseId = course.id,
                                            )
                                        },
                                    )
                                }
                            }

                            composable(AppRoutes.LANGUAGES) {
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    ProgrammingLanguagesScreen(
                                        data = data,
                                        onOpenCourseDetails = { courseId ->
                                            navController.navigate(AppRoutes.courseDetails(courseId))
                                        },
                                        onOpenCourseContents = { courseId ->
                                            navController.navigate(AppRoutes.courseContents(courseId))
                                        },
                                    )
                                }
                            }

                            composable(AppRoutes.SEARCH) {
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    SearchScreen(
                                        query = data.searchQuery,
                                        results = data.searchResults,
                                        onQueryChange = viewModel::updateSearchQuery,
                                        onResultClick = { result ->
                                            when (result.type) {
                                                SearchResultType.LANGUAGE,
                                                SearchResultType.COURSE,
                                                -> navController.navigate(AppRoutes.courseDetails(result.courseId))
                                                SearchResultType.LEVEL -> navController.navigate(
                                                    AppRoutes.courseContents(
                                                        courseId = result.courseId,
                                                        focusLevelId = result.levelId,
                                                    )
                                                )
                                                SearchResultType.MODULE -> {
                                                    val modId = result.moduleId
                                                    if (!modId.isNullOrBlank()) {
                                                        navController.navigate(
                                                            AppRoutes.moduleDetails(result.courseId, modId)
                                                        )
                                                    } else {
                                                        navController.navigate(
                                                            AppRoutes.courseContents(result.courseId, result.levelId)
                                                        )
                                                    }
                                                }
                                                SearchResultType.LESSON -> {
                                                    val lsnId = result.lessonId
                                                    if (!lsnId.isNullOrBlank()) {
                                                        navController.navigate(
                                                            AppRoutes.lessonDetails(result.courseId, lsnId)
                                                        )
                                                    } else {
                                                        navController.navigate(
                                                            AppRoutes.courseContents(result.courseId, result.levelId)
                                                        )
                                                    }
                                                }
                                            }
                                        },
                                    )
                                }
                            }

                            composable(AppRoutes.BOOKMARKS) {
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    BookmarksScreen(
                                        bookmarks = data.bookmarks,
                                        onOpenBookmark = { bookmark ->
                                            when (bookmark.targetType) {
                                                BookmarkTargetType.COURSE ->
                                                    navController.navigate(AppRoutes.courseDetails(bookmark.courseId))
                                                BookmarkTargetType.LEVEL ->
                                                    navController.navigate(
                                                        AppRoutes.courseContents(
                                                            courseId = bookmark.courseId,
                                                            focusLevelId = bookmark.targetId,
                                                        )
                                                    )
                                                BookmarkTargetType.MODULE ->
                                                    navController.navigate(
                                                        AppRoutes.moduleDetails(
                                                            courseId = bookmark.courseId,
                                                            moduleId = bookmark.targetId,
                                                        )
                                                    )
                                                BookmarkTargetType.LESSON ->
                                                    navController.navigate(
                                                        AppRoutes.lessonDetails(
                                                            courseId = bookmark.courseId,
                                                            lessonId = bookmark.targetId,
                                                        )
                                                    )
                                            }
                                        },
                                        onRemoveBookmark = { bookmark ->
                                            viewModel.toggleBookmark(
                                                targetId = bookmark.targetId,
                                                targetType = bookmark.targetType,
                                                title = bookmark.title,
                                                subtitle = bookmark.subtitle,
                                                courseId = bookmark.courseId,
                                            )
                                        },
                                        onExploreSyllabus = {
                                            navController.navigate(
                                                AppRoutes.courseContents(KotlinCurriculumCatalog.KOTLIN_COURSE_ID)
                                            )
                                        },
                                    )
                                }
                            }

                            composable(
                                route = AppRoutes.COURSE_DETAILS,
                                arguments = listOf(navArgument("courseId") { type = NavType.StringType }),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    val course = data.courses.firstOrNull { it.id == courseId }
                                    CourseDetailsScreen(
                                        course = course,
                                        progress = if (course?.id == data.kotlinCourse?.id) data.kotlinProgress else null,
                                        isBookmarked = courseId in data.bookmarkedTargetIds,
                                        onEnrollClick = { viewModel.enrollInCourse(courseId) },
                                        onToggleBookmark = {
                                            if (course != null) {
                                                viewModel.toggleBookmark(
                                                    targetId = course.id,
                                                    targetType = BookmarkTargetType.COURSE,
                                                    title = course.title,
                                                    subtitle = course.subtitle,
                                                    courseId = course.id,
                                                )
                                            }
                                        },
                                        onOpenContents = { focusLevelId ->
                                            navController.navigate(
                                                AppRoutes.courseContents(courseId, focusLevelId)
                                            )
                                        },
                                        onNavigateBack = { navController.popBackStack() },
                                    )
                                }
                            }

                            composable(
                                route = AppRoutes.COURSE_CONTENTS,
                                arguments = listOf(
                                    navArgument("courseId") { type = NavType.StringType },
                                    navArgument("focusLevelId") {
                                        type = NavType.StringType
                                        nullable = true
                                        defaultValue = null
                                    },
                                ),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                val focusLevelId = entry.arguments?.getString("focusLevelId")
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    val course = data.courses.firstOrNull { it.id == courseId }
                                    CourseContentsScreen(
                                        course = course,
                                        focusLevelId = focusLevelId,
                                        selectedTier = data.selectedTierFilter,
                                        expandedLevelIds = data.expandedLevelIds,
                                        bookmarkedTargetIds = data.bookmarkedTargetIds,
                                        levelProgressById = data.levelProgressById,
                                        moduleProgressById = data.moduleProgressById,
                                        onSelectTier = viewModel::selectTierFilter,
                                        onToggleLevelExpanded = viewModel::toggleLevelExpanded,
                                        onToggleLevelBookmark = { level ->
                                            viewModel.toggleBookmark(
                                                targetId = level.id,
                                                targetType = BookmarkTargetType.LEVEL,
                                                title = "Level ${level.levelNumber}: ${level.title}",
                                                subtitle = level.summary,
                                                courseId = level.courseId,
                                            )
                                        },
                                        onOpenModule = { moduleId ->
                                            navController.navigate(AppRoutes.moduleDetails(courseId, moduleId))
                                        },
                                        onNavigateBack = { navController.popBackStack() },
                                    )
                                }
                            }

                            composable(
                                route = AppRoutes.MODULE_DETAILS,
                                arguments = listOf(
                                    navArgument("courseId") { type = NavType.StringType },
                                    navArgument("moduleId") { type = NavType.StringType },
                                ),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                val moduleId = entry.arguments?.getString("moduleId").orEmpty()
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    val course = data.courses.firstOrNull { it.id == courseId }
                                    val level = KotlinCurriculumCatalog.findLevelForModule(course, moduleId)
                                    val module = KotlinCurriculumCatalog.findModule(course, moduleId)
                                    ModuleDetailsScreen(
                                        courseId = courseId,
                                        level = level,
                                        module = module,
                                        moduleProgress = module?.let { data.moduleProgress(it) },
                                        userProgress = data.userProgress,
                                        bookmarkedTargetIds = data.bookmarkedTargetIds,
                                        onToggleModuleBookmark = { mod ->
                                            viewModel.toggleBookmark(
                                                targetId = mod.id,
                                                targetType = BookmarkTargetType.MODULE,
                                                title = mod.title,
                                                subtitle = "Level ${level?.levelNumber ?: 1} • Module ${mod.orderIndex}",
                                                courseId = courseId,
                                            )
                                        },
                                        onToggleLessonBookmark = { lesson ->
                                            viewModel.toggleBookmark(
                                                targetId = lesson.id,
                                                targetType = BookmarkTargetType.LESSON,
                                                title = lesson.title,
                                                subtitle = module?.title ?: "Kotlin Lesson",
                                                courseId = courseId,
                                            )
                                        },
                                        onOpenLesson = { lessonId ->
                                            navController.navigate(AppRoutes.lessonDetails(courseId, lessonId))
                                        },
                                        onNavigateBack = { navController.popBackStack() },
                                    )
                                }
                            }

                            composable(
                                route = AppRoutes.LESSON_DETAILS,
                                arguments = listOf(
                                    navArgument("courseId") { type = NavType.StringType },
                                    navArgument("lessonId") { type = NavType.StringType },
                                ),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    val course = data.courses.firstOrNull { it.id == courseId }
                                    val level = KotlinCurriculumCatalog.findLevelForLesson(course, lessonId)
                                    val module = KotlinCurriculumCatalog.findModuleForLesson(course, lessonId)
                                    val lesson = KotlinCurriculumCatalog.findLesson(course, lessonId)
                                    LessonDetailsScreen(
                                        courseId = courseId,
                                        level = level,
                                        module = module,
                                        lesson = lesson,
                                        userProgress = data.userProgress,
                                        settings = data.settings,
                                        isBookmarked = lessonId in data.bookmarkedTargetIds,
                                        onRecordLessonOpened = {
                                            viewModel.recordLessonOpened(courseId, lessonId)
                                        },
                                        onToggleCompleted = {
                                            viewModel.toggleLessonCompleted(courseId, lessonId)
                                        },
                                        onToggleBookmark = {
                                            if (lesson != null) {
                                                viewModel.toggleBookmark(
                                                    targetId = lesson.id,
                                                    targetType = BookmarkTargetType.LESSON,
                                                    title = lesson.title,
                                                    subtitle = module?.title ?: "Kotlin Lesson",
                                                    courseId = courseId,
                                                )
                                            }
                                        },
                                        onOpenQuiz = {
                                            navController.navigate(AppRoutes.quiz(courseId, lessonId))
                                        },
                                        onNavigateToLesson = { targetLessonId ->
                                            navController.navigate(
                                                AppRoutes.lessonDetails(courseId, targetLessonId)
                                            ) {
                                                popUpTo(AppRoutes.LESSON_DETAILS) { inclusive = true }
                                            }
                                        },
                                        onNavigateBack = { navController.popBackStack() },
                                    )
                                }
                            }

                            composable(
                                route = AppRoutes.QUIZ_SCREEN,
                                arguments = listOf(
                                    navArgument("courseId") { type = NavType.StringType },
                                    navArgument("lessonId") { type = NavType.StringType },
                                ),
                            ) { entry ->
                                val courseId = entry.arguments?.getString("courseId").orEmpty()
                                val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                                WithCurriculumState(
                                    uiState = uiState,
                                    onRetry = { viewModel.loadCurriculum() },
                                ) { data ->
                                    val course = data.courses.firstOrNull { it.id == courseId }
                                    val lesson = KotlinCurriculumCatalog.findLesson(course, lessonId)
                                    QuizScreen(
                                        courseId = courseId,
                                        lesson = lesson,
                                        userProgress = data.userProgress,
                                        settings = data.settings,
                                        onSubmitQuiz = { selections ->
                                            viewModel.submitQuizAttempt(courseId, lessonId, selections)
                                        },
                                        onReturnToLesson = { navController.popBackStack() },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WithCurriculumState(
    uiState: CurriculumUiState,
    onRetry: () -> Unit,
    content: @Composable (AcademyAppData) -> Unit,
) {
    when (uiState) {
        is CurriculumUiState.Loading -> {
            AcademyLoadingState(message = "Loading CodeMaster curriculum…")
        }
        is CurriculumUiState.Error -> {
            AcademyErrorState(
                title = "Unable to load curriculum",
                message = uiState.message,
                onRetry = onRetry,
            )
        }
        is CurriculumUiState.Success -> {
            content(uiState.data)
        }
    }
}
