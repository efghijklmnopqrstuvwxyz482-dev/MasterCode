# CodeMaster Academy (Android • Kotlin + Jetpack Compose)

**CodeMaster Academy** is an offline-first educational Android application that teaches software engineering systematically from absolute beginner to expert levels.

## Current Release Status (Batch 4)

- **Active Language:** Kotlin (`Complete Kotlin Programming Course`)
- **Active Full-Content Levels (Levels 1–10):**
  - **Level 1 — Kotlin Fundamentals:** 10 modules, 20 complete 20-section lessons, 400 sections, 41 quiz questions
  - **Level 2 — Basic Programming Concepts:** 20 modules, 23 complete 20-section lessons (including 10 hands-on practical programs), 460 sections, 32 quiz questions
  - **Level 3 — Conditions and Control Flow:** 15 modules, 15 complete 20-section lessons (including 10 practical decision-making programs), 300 sections, 75 quiz questions
  - **Level 4 — Loops and Iterations:** 15 modules, 15 complete 20-section lessons (with step-by-step execution traces & 12 practical loop programs), 300 sections, 75 quiz questions
  - **Level 5 — Functions and Lambda Expressions:** 25 modules, 25 complete 20-section lessons (covering parameter passing, `() -> Unit`, `() -> String`, `(Int) -> Int`, `(Int, Int) -> Int`, `(String) -> Boolean`, pure lambdas vs Compose callbacks, and 10 practical programs), 500 sections, 125 quiz questions
  - **Level 6 — Object-Oriented Programming:** 32 modules, 32 complete 20-section lessons (covering classes, constructors, properties, encapsulation, inheritance, polymorphism, abstraction, SOLID, and 8 practical OOP projects), 640 sections, 160 quiz questions
  - **Level 7 — Classes, Objects and Constructors:** 26 modules, 26 complete 20-section lessons (covering primary/secondary constructors, `init` order, `lateinit`, `lazy`, property delegation, `data`/`enum`/`sealed`/nested/`inner` classes, anonymous objects, singletons & companions, and 10 practical projects), 520 sections, 130 quiz questions
  - **Level 8 — Inheritance, Interfaces and Polymorphism:** 30 modules, 30 complete 20-section lessons (covering open hierarchies, `super` & `super<Interface>`, runtime dispatch vs overload resolution, abstract classes, interfaces, `sealed class`/`sealed interface`, `by` class delegation, composition over inheritance, SOLID architecture, and 10 practical projects), 600 sections, 150 quiz questions
  - **Level 9 — Collections and Data Structures:** 46 modules, 46 complete 20-section lessons (covering `List`/`Set`/`Map`/`Sequence`, transformations, comparators, stdlib vs custom structures, `ArrayDeque` vs `java.util.LinkedList` JVM limitations, Stack, Queue, Heap, Tree, BST, Trie, Graph, BFS/DFS/Dijkstra, LRU Cache, Binary Search, Sorting, Big-O time/space examples, and 20 practical programs), 920 sections, 230 quiz questions
  - **Level 10 — Null Safety and Type System:** 30 modules, 30 complete 20-section lessons (covering `null` vs nullable vs non-nullable, Kotlin type hierarchy, `?.`, `?:`, `!!` danger, `as?`, smart casts & limitations, explicit numeric conversions, `Any`/`Any?`/`Unit`/`Unit?`/`Nothing`/`Nothing?`, Java platform types, generic bounds `<T : Any>` & `T & Any`, null-safe collections/`let`/Room/JSON/Retrofit modeling, and 10 practical programs), 600 sections, 150 quiz questions
- **Catalog-Outlined Roadmap Levels (Batch 5+):** Levels 11 through 46 (36 levels, 72 outlined modules marked `CATALOG_OUTLINED`)
- **Total Course Footprint:** 46 levels • 321 modules (249 active, 72 outlined) • 262 authored lessons • 5,240 lesson sections • 1,168 interactive quiz questions

## Implemented Screens & Features

1. **Splash Screen & Adaptive Shell** (`SplashScreen`, `CodeMasterAcademyApp`) with Material 3 dark/light/system themes and `NavigationBar` / `NavigationRail`.
2. **Home Dashboard** (`HomeDashboardScreen`): Course enrollment, Continue/Resume last opened lesson, authored lesson progress tracker, recently opened lesson history cards, and Saved Bookmarks shortcut.
3. **Programming Languages & Course Overview** (`ProgrammingLanguagesScreen`, `CourseDetailsScreen`): Active Kotlin course card, enrollment, bookmarking, and curriculum preview.
4. **Course Syllabus** (`CourseContentsScreen`): 46-level expandable list, difficulty tier filter chips, per-level & per-module progress indicators, and click-through to `ModuleDetails`.
5. **Module Details** (`ModuleDetailsScreen`): Module completion bar (`Not Started` / `In Progress` / `Completed`), estimated duration, bookmark toggle, ordered lesson list with difficulty/quiz badges, and honest outlined-module notice for Levels 11–46.
6. **20-Section Lesson Reader** (`LessonDetailsScreen`): Book-style reader honoring user font size & code settings, custom Kotlin syntax highlighting (`KotlinCodeViewer`) with copy & optional line numbers, all 20 structured sections (gracefully marking inapplicable ones `N/A`), manual completion toggle (no auto-complete on open), quiz CTA, and Previous/Next lesson navigation.
7. **Interactive Quiz Engine** (`QuizScreen` & `QuizEvaluator`): Supports Single Choice, Multiple Choice, True/False, Output Prediction, Find the Error, and Code Understanding; optional instant explanation check; score calculation; Pass/Needs Review result screen; retry flow; and saved attempt history.
8. **Offline Persistence**: Room Database (`AcademyDatabase`, `LearningDao`, 6 entities) for enrollments, completions, bookmarks, quiz attempts, last-opened lesson, and reading history; DataStore Preferences (`SettingsDataStore`) for theme, reading font scale, code line numbers, auto-expand code sections, and instant quiz feedback.

## Project Setup & Build

- **Module:** `:app` (`namespace = "com.example"`, `applicationId = "com.example"`, `minSdk = 24`, `targetSdk = 36`, `compileSdk = 36`)
- **Build APK:** `gradle :app:assembleDebug`
- **JVM Unit & Persistence Tests:** `gradle :app:testDebugUnitTest --tests "com.example.AcademyCurriculumTest" --tests "com.example.SettingsAndRepositoryFlowTest" --tests "com.example.ExampleUnitTest"`
