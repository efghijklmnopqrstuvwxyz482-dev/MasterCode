# Changelog — Batch 4

## Summary
Batch 4 expands **CodeMaster Academy** by authoring complete, practical, 20-section Kotlin curriculum content and interactive quizzes for **Levels 7, 8, 9, and 10**, while preserving all Batch 1–3 functionality (Levels 1–6 intact, Levels 11–46 strictly `CATALOG_OUTLINED`).

## Key Changes

### Curriculum Content (Levels 7, 8, 9 & 10)
- **Level 7 — Classes, Objects and Constructors** (`Level7ContentPart1.kt`..`Level7ContentPart3.kt`):
  - 26 modules, 26 complete 20-section lessons (`kt-lesson-131`..`kt-lesson-156`), 520 sections, 130 quiz questions (5 per lesson).
  - Covers primary/secondary constructors, `init` initialization order, properties/custom getters/setters/backing fields, `lateinit`, `by lazy`, `by` property delegation (`Map`, `observable`, `vetoable`, custom delegates), `data class` (`copy`, `componentN`, structural `equals`/`hashCode`), `enum class`, `object` declarations, `companion object`, `nested` vs `inner` classes, anonymous object expressions, class relationships & composition modeling, plus all 10 practical projects (Advanced Student Management System, Bank Account Class System, Employee and Department Management, Product Inventory System, Shopping Cart Data Models, User Profile and Settings Models, Notification Model, Payment Status Model, Reusable Custom Property Delegates, Lazy Configuration Loader).
- **Level 8 — Inheritance, Interfaces and Polymorphism** (`Level8ContentPart1.kt`..`Level8ContentPart4.kt`):
  - 30 modules, 30 complete 20-section lessons (`kt-lesson-157`..`kt-lesson-186`), 600 sections, 150 quiz questions (5 per lesson).
  - Covers `open`/`final`/`override`, `super` and `super<Interface>`, base-before-derived initialization order, static overload resolution vs dynamic dispatch polymorphism, `abstract class` vs `interface`, interface properties/default methods/multiple inheritance, `fun interface` SAM conversions, `sealed class` & `sealed interface`, class delegation (`by`), composition over inheritance, SOLID (SRP, OCP, LSP, ISP, DIP), reusable hierarchy design, and 10 practical OOP architecture projects (Shape Area & Perimeter, Employee Payroll, Payment Gateway Abstraction, Notification Service, Vehicle Hierarchy & Capability Interfaces, Network Result & UI State Sealed Hierarchy, E-Commerce Product & Payment Models, Extensible Authentication Provider, Plugin Architecture, SOLID Capstone).
- **Level 9 — Collections and Data Structures** (`Level9ContentPart1.kt`..`Level9ContentPart6.kt`):
  - 46 modules, 46 complete 20-section lessons (`kt-lesson-187`..`kt-lesson-232`), 920 sections, 230 quiz questions (5 per lesson).
  - Covers `Collection`/`Iterable`/`Iterator`, immutable vs read-only vs mutable `List`/`Set`/`Map` (`ArrayList`, `HashSet`, `LinkedHashSet`, `TreeSet`, `HashMap`, `LinkedHashMap`, `TreeMap`), builders/factories, functional pipelines (`filter`, `map`, `flatMap`, `zip`, `associate`, `chunked`, `windowed`, `aggregate`, `groupBy`, `groupingBy`, `partition`), `Comparable`/`Comparator` sorting, eager collections vs lazy `Sequence`, stdlib vs custom structures, explicit `java.util.LinkedList` JVM limitations vs `kotlin.collections.ArrayDeque`, custom Stack, Queue, PriorityQueue/Heap, Binary Tree & Traversals, BST, Trie, Graph, BFS/DFS/Dijkstra, Union-Find, LRU Cache, Binary Search, Bubble/Selection/Insertion/Merge/Quick Sort, explicit Big-O time/space complexity comparisons, and 20 practical programs.
- **Level 10 — Null Safety and Type System** (`Level10ContentPart1.kt`..`Level10ContentPart4.kt`):
  - 30 modules, 30 complete 20-section lessons (`kt-lesson-233`..`kt-lesson-262`), 600 sections, 150 quiz questions (5 per lesson).
  - Covers nullable vs non-nullable types (`T` vs `T?`), Kotlin type lattice, safe calls (`?.`), Elvis (`?:`), dangerous `!!` not-null assertions, safe casts (`as?`), `is` / `!is` smart casts & cross-thread/mutable limitations, explicit numeric conversions, `Any` vs `Any?`, `Unit` vs `Unit?`, `Nothing` vs `Nothing?`, `try-catch` expressions, type inference pitfalls, `typealias`, generics (`<T : Any>`, `T & Any`), Java platform types (`String!`), safe collections (`filterNotNull`, `orEmpty`, `mapNotNull`), `?.let`, Room/JSON/Retrofit nullability boundaries, and 10 practical programs.

### Catalog, UI Copy & Tests
- Updated `KotlinCurriculumCatalog.kt` to wire Levels 7–10 as `ACTIVE` (totaling 46 levels, 321 modules: 249 active + 72 outlined, 262 authored lessons, 5,240 structured sections, and 1,168 quiz questions; Levels 11–46 remain strictly `CATALOG_OUTLINED`).
- Wired contiguous bidirectional `previousLessonId`/`nextLessonId` links across `kt-lesson-131`..`kt-lesson-262` (`kt-lesson-131.previousLessonId = null`, `kt-lesson-262.nextLessonId = null`).
- Updated `AcademyApp.kt`, `CourseDetailsScreen.kt`, `ModuleDetailsScreen.kt`, and `strings.xml` for Batch 4 (`L1–10 Active`, `L11–46 Outlined`, `Batch 4 Ready`).
- Updated `AcademyCurriculumTest.kt`, `README.md`, `PROJECT_FILE_MANIFEST.md`, and generated verified `CodeMasterAcademy_Batch4.zip`.
