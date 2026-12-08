# CodeMaster Academy (Compose Multiplatform • Android, Desktop & iOS)

**CodeMaster Academy** is an offline-first educational application that teaches software engineering systematically from absolute beginner to expert levels using Compose Multiplatform.

## Current Release Status (Batch 4 + Compose Multiplatform Architecture)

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

## Module Structure (`composeApp`)

- `commonMain`: Shared UI, navigation, theme, models, repository abstractions, and authored Kotlin curriculum content.
- `androidMain`: Android application entry point (`MainActivity.kt`), manifest, and resources.
- `desktopMain`: Desktop window entry point (`Main.kt`).
- `iosMain`: iOS view controller integration (`MainViewController.kt`).
- `commonTest`: Shared unit tests (`AcademyCurriculumTest.kt`, `SettingsAndRepositoryFlowTest.kt`, `ExampleUnitTest.kt`).

## Build & Test Commands

- **Build Android App:** `./gradlew :composeApp:assembleDebug`
- **Run Unit Tests:** `./gradlew :composeApp:testDebugUnitTest --tests "com.example.AcademyCurriculumTest" --tests "com.example.SettingsAndRepositoryFlowTest" --tests "com.example.ExampleUnitTest"`
