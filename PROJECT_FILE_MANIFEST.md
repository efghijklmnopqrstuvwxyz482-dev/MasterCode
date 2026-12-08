# Project File Manifest — CodeMaster Academy (Batch 4)

All paths below reflect the verified `:app` Android project layout after Batch 4 completion.

## Build, Gradle & Platform Metadata
- `/build.gradle.kts`
- `/settings.gradle.kts`
- `/gradle.properties`
- `/gradle/libs.versions.toml`
- `/gradle/wrapper/gradle-wrapper.properties`
- `/metadata.json`
- `/.env.example`
- `/app/build.gradle.kts`
- `/app/proguard-rules.pro`
- `/app/src/main/AndroidManifest.xml`
- `/README.md`
- `/CHANGELOG_BATCH_2.md`
- `/CHANGELOG_BATCH_3.md`
- `/CHANGELOG_BATCH_4.md`
- `/PROJECT_FILE_MANIFEST.md`

## Domain Layer (`app/src/main/java/com/example/domain/`)
- `model/CurriculumModels.kt` — Course, Level, Module, Lesson, Topic, 20 `LessonSectionType`s, `CodeExample`, `PracticeExercise`, `LessonQuiz`, `QuizQuestion` (6 types)
- `model/LearningStateModels.kt` — `UserProgress`, `UserSettings`, `ReadingFontSize`, `LessonProgressStatus`, `ModuleProgressSummary`, `LevelProgressSummary`, `QuizAttemptResult`, `LessonHistoryEntry`, `SearchResultItem`, `Bookmark`
- `quiz/QuizEvaluator.kt` — Pure deterministic quiz grading engine

## Data Layer (`app/src/main/java/com/example/data/`)
- `catalog/KotlinCurriculumCatalog.kt` — 46-level catalog wiring Levels 1–10 active content + Levels 11–46 outlined + lookup helpers
- `catalog/LessonContentBuilder.kt` — 20-section structured lesson builder DSL
- `catalog/Level1ContentPart1.kt` — Level 1 Modules 1–5 (`kt-lesson-001`..`kt-lesson-010`)
- `catalog/Level1ContentPart2.kt` — Level 1 Modules 6–10 (`kt-lesson-011`..`kt-lesson-020`)
- `catalog/Level2ContentPart1.kt` — Level 2 Modules 1–10 (`kt-lesson-021`..`kt-lesson-032`)
- `catalog/Level2ContentPart2.kt` — Level 2 Modules 11–20 (`kt-lesson-033`..`kt-lesson-043`)
- `catalog/Level3ContentPart1.kt` — Level 3 Modules 1–8 (`kt-lesson-044`..`kt-lesson-051`)
- `catalog/Level3ContentPart2.kt` — Level 3 Modules 9–15 (`kt-lesson-052`..`kt-lesson-058`)
- `catalog/Level4ContentPart1.kt` — Level 4 Modules 1–8 (`kt-lesson-059`..`kt-lesson-066`)
- `catalog/Level4ContentPart2.kt` — Level 4 Modules 9–15 (`kt-lesson-067`..`kt-lesson-073`)
- `catalog/Level5ContentPart1.kt` — Level 5 Modules 1–9 (`kt-lesson-074`..`kt-lesson-082`)
- `catalog/Level5ContentPart2.kt` — Level 5 Modules 10–17 (`kt-lesson-083`..`kt-lesson-090`)
- `catalog/Level5ContentPart3.kt` — Level 5 Modules 18–25 (`kt-lesson-091`..`kt-lesson-098`)
- `catalog/Level6ContentPart1.kt` — Level 6 Modules 1–8 (`kt-lesson-099`..`kt-lesson-106`)
- `catalog/Level6ContentPart2.kt` — Level 6 Modules 9–16 (`kt-lesson-107`..`kt-lesson-114`)
- `catalog/Level6ContentPart3.kt` — Level 6 Modules 17–24 (`kt-lesson-115`..`kt-lesson-122`)
- `catalog/Level6ContentPart4.kt` — Level 6 Modules 25–32 (`kt-lesson-123`..`kt-lesson-130`)
- `catalog/Level7ContentPart1.kt` — Level 7 Modules 1–9 (`kt-lesson-131`..`kt-lesson-139`)
- `catalog/Level7ContentPart2.kt` — Level 7 Modules 10–18 (`kt-lesson-140`..`kt-lesson-148`)
- `catalog/Level7ContentPart3.kt` — Level 7 Modules 19–26 (`kt-lesson-149`..`kt-lesson-156`)
- `catalog/Level8ContentPart1.kt` — Level 8 Modules 1–8 (`kt-lesson-157`..`kt-lesson-164`)
- `catalog/Level8ContentPart2.kt` — Level 8 Modules 9–16 (`kt-lesson-165`..`kt-lesson-172`)
- `catalog/Level8ContentPart3.kt` — Level 8 Modules 17–23 (`kt-lesson-173`..`kt-lesson-179`)
- `catalog/Level8ContentPart4.kt` — Level 8 Modules 24–30 (`kt-lesson-180`..`kt-lesson-186`)
- `catalog/Level9ContentPart1.kt` — Level 9 Modules 1–8 (`kt-lesson-187`..`kt-lesson-194`)
- `catalog/Level9ContentPart2.kt` — Level 9 Modules 9–16 (`kt-lesson-195`..`kt-lesson-202`)
- `catalog/Level9ContentPart3.kt` — Level 9 Modules 17–24 (`kt-lesson-203`..`kt-lesson-210`)
- `catalog/Level9ContentPart4.kt` — Level 9 Modules 25–32 (`kt-lesson-211`..`kt-lesson-218`)
- `catalog/Level9ContentPart5.kt` — Level 9 Modules 33–39 (`kt-lesson-219`..`kt-lesson-225`)
- `catalog/Level9ContentPart6.kt` — Level 9 Modules 40–46 (`kt-lesson-226`..`kt-lesson-232`)
- `catalog/Level10ContentPart1.kt` — Level 10 Modules 1–8 (`kt-lesson-233`..`kt-lesson-240`)
- `catalog/Level10ContentPart2.kt` — Level 10 Modules 9–16 (`kt-lesson-241`..`kt-lesson-248`)
- `catalog/Level10ContentPart3.kt` — Level 10 Modules 17–23 (`kt-lesson-249`..`kt-lesson-255`)
- `catalog/Level10ContentPart4.kt` — Level 10 Modules 24–30 (`kt-lesson-256`..`kt-lesson-262`)
- `local/entity/LearningEntities.kt` — Room entities (`enrollments`, `lesson_completions`, `bookmarks`, `quiz_attempts`, `lesson_history`, `course_last_lessons`)
- `local/dao/LearningDao.kt` — Room DAO with reactive `Flow` queries
- `local/AcademyDatabase.kt` — Room database singleton
- `local/SettingsDataStore.kt` — Preferences DataStore manager
- `repository/AcademyProgressCalculator.kt` — Shared progress & search computation helper
- `repository/AcademyRepository.kt` — Repository contract
- `repository/LocalAcademyRepository.kt` — Reactive in-memory repository for JVM unit tests
- `repository/RoomAcademyRepository.kt` — Persistent Room + DataStore repository

## UI & Presentation Layer (`app/src/main/java/com/example/`)
- `MainActivity.kt`
- `ui/AcademyApp.kt`
- `ui/viewmodel/AcademyViewModel.kt`
- `ui/navigation/AppDestination.kt`
- `ui/theme/Color.kt`, `Theme.kt`, `Type.kt`, `Shape.kt`
- `ui/components/AcademyComponents.kt`
- `ui/components/KotlinCodeViewer.kt`
- `ui/components/SettingsDialog.kt`
- `ui/screens/SplashScreen.kt`
- `ui/screens/HomeDashboardScreen.kt`
- `ui/screens/ProgrammingLanguagesScreen.kt`
- `ui/screens/CourseDetailsScreen.kt`
- `ui/screens/CourseContentsScreen.kt`
- `ui/screens/ModuleDetailsScreen.kt`
- `ui/screens/LessonDetailsScreen.kt`
- `ui/screens/QuizScreen.kt`
- `ui/screens/SearchAndBookmarksScreens.kt`

## Resources (`app/src/main/res/`)
- `font/space_grotesk.ttf`, `plus_jakarta_sans.ttf`, `jetbrains_mono.ttf`
- `drawable/codemaster_launcher_icon_1796653978235.jpg`, `kotlin_course_banner_1796653980702.jpg`, launcher vector XMLs
- `mipmap-*/ic_launcher.png`, `ic_launcher_round.png`, adaptive XMLs
- `values/strings.xml`, `colors.xml`, `themes.xml`
- `xml/backup_rules.xml`, `data_extraction_rules.xml`

## Tests (`app/src/test/java/com/example/`)
- `AcademyCurriculumTest.kt` — Catalog structure (Levels 1–10 active, Levels 11–46 outlined), 262 lessons, 1,168 quiz questions, 5,240 sections, practical projects/programs, bidirectional navigation links, quiz grading, progress calculation, search, routes, ViewModel
- `SettingsAndRepositoryFlowTest.kt` — Pure-JVM DataStore Preferences & `RoomAcademyRepository` reactivity tests
- `RoomAndDataStoreTest.kt` — Robolectric Room in-memory database + DataStore integration test
- `ExampleRobolectricTest.kt` — Compose UI CUJ Robolectric test
- `ExampleUnitTest.kt`
