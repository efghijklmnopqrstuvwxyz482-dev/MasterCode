# Changelog — Batch 2

## Summary
Batch 2 upgrades CodeMaster Academy from its Batch 1 syllabus foundation into a full offline learning engine covering authored Level 1 & Level 2 Kotlin courses, a 20-section lesson reader, Kotlin syntax highlighter, multi-type quiz engine, and Room + DataStore persistence.

## Key Changes

### Domain & Quiz Engine
- Expanded `CurriculumModels.kt` with `LessonSectionType` (20 sections), `QuizQuestionType` (6 question formats), `LessonQuiz`, `Course.authoredLessons`, `CourseLevel.authoredLessons`, and `CourseModule.authoredLessons` / `estimatedMinutes`.
- Expanded `LearningStateModels.kt` with `LessonProgressStatus`, `ReadingFontSize`, `LessonHistoryEntry`, `QuizAttemptResult`, `ModuleProgressSummary`, `LevelProgressSummary`, extended `UserSettings`, and `SearchResultType.LESSON`.
- Added deterministic `QuizEvaluator` supporting single-select, multi-select, true/false, output prediction, error finding, and code understanding questions.

### Curriculum Content (Levels 1 & 2 Only)
- Added `LessonContentBuilder` enforcing consistent 20-section authoring across every lesson.
- Authored **Level 1 (Kotlin Fundamentals)** across `Level1ContentPart1.kt` & `Level1ContentPart2.kt`: 10 modules, 20 lessons (`kt-lesson-001`..`kt-lesson-020`), 41 quiz questions.
- Authored **Level 2 (Basic Programming Concepts)** across `Level2ContentPart1.kt` & `Level2ContentPart2.kt`: 20 modules, 23 lessons (`kt-lesson-021`..`kt-lesson-043`), 32 quiz questions, and all 10 required practical programs (Simple Calculator, Even/Odd Checker, Positive/Negative Checker, Grade Calculator, Multiplication Table, Number Guessing Logic, Factorial Calculation, Prime Number Checker, Simple Billing Calculation, Basic Student Result System).
- Updated `KotlinCurriculumCatalog.kt` so Levels 1–2 are `ACTIVE` while Levels 3–46 (88 modules) strictly remain `CATALOG_OUTLINED`.

### Persistence & Reactive State
- Added Room entities (`LearningEntities.kt`), reactive `LearningDao`, and thread-safe `AcademyDatabase` with duplicate-completion prevention (`@PrimaryKey val lessonId`).
- Added `SettingsDataStore` with atomic DataStore Preferences `edit` transactions.
- Added `AcademyProgressCalculator`, `RoomAcademyRepository`, updated `LocalAcademyRepository`, and expanded `AcademyViewModel`.

### UI Screens & Components
- Added `KotlinCodeViewer` (syntax highlighting, optional line numbers, file path header, clipboard copy).
- Added `SettingsDialog`, `ModuleDetailsScreen`, `LessonDetailsScreen` (20 collapsible sections + Prev/Next navigation), and `QuizScreen` (interactive runner + score summary + past attempts).
- Wired `AppDestination.kt`, `AcademyApp.kt`, `CourseContentsScreen.kt`, `HomeDashboardScreen.kt`, `CourseDetailsScreen.kt`, `SearchAndBookmarksScreens.kt`, and `MainActivity.kt`.
