# Project File Manifest — CodeMaster Academy (Compose Multiplatform Architecture)

All paths below reflect the verified Compose Multiplatform project layout under `composeApp/`.

## Build, Gradle & Configuration
- `/build.gradle.kts` (Root)
- `/settings.gradle.kts` (`include(":composeApp")`)
- `/gradle.properties`
- `/gradle/libs.versions.toml`
- `/gradle/wrapper/gradle-wrapper.properties`
- `/metadata.json`
- `/.env.example`
- `/composeApp/build.gradle.kts`
- `/composeApp/module.toml`
- `/composeApp/proguard-rules.pro`
- `/README.md`
- `/CHANGELOG_BATCH_2.md`
- `/CHANGELOG_BATCH_3.md`
- `/CHANGELOG_BATCH_4.md`
- `/CHANGELOG_COMPOSE_MULTIPLATFORM.md`
- `/PROJECT_FILE_MANIFEST.md`

## composeApp Source Sets (`composeApp/src/`)

### 1. `commonMain/` (Shared Code & Curriculum)
- `kotlin/com/example/domain/model/CurriculumModels.kt`
- `kotlin/com/example/domain/model/LearningStateModels.kt`
- `kotlin/com/example/domain/quiz/QuizEvaluator.kt`
- `kotlin/com/example/data/catalog/KotlinCurriculumCatalog.kt`
- `kotlin/com/example/data/catalog/LessonContentBuilder.kt`
- `kotlin/com/example/data/catalog/Level1ContentPart1.kt` through `Level10ContentPart4.kt` (Levels 1–10 authored content)
- `kotlin/com/example/data/local/` (Entities, DAO, Room Database, DataStore)
- `kotlin/com/example/data/repository/` (Repositories & progress calculators)
- `kotlin/com/example/ui/` (App Shell, Theme, Navigation, Components, Screens: Splash, Home, Languages, Course Details, Course Contents, Module Details, Lesson Reader, Quiz, Search, Bookmarks, Settings)

### 2. `androidMain/` (Android-Specific)
- `AndroidManifest.xml`
- `kotlin/com/example/MainActivity.kt`
- `res/` (Mipmap launchers, values strings/themes, XML backup rules)

### 3. `desktopMain/` (Desktop Entry Point)
- `kotlin/com/example/Main.kt`

### 4. `iosMain/` (iOS Entry Point)
- `kotlin/com/example/MainViewController.kt`

### 5. `commonTest/` (Shared Unit & Persistence Tests)
- `kotlin/com/example/AcademyCurriculumTest.kt`
- `kotlin/com/example/SettingsAndRepositoryFlowTest.kt`
- `kotlin/com/example/ExampleUnitTest.kt`
- `kotlin/com/example/ExampleRobolectricTest.kt`
- `kotlin/com/example/RoomAndDataStoreTest.kt`
