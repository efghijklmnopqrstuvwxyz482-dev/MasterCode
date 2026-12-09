package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.Course
import com.example.domain.model.CourseLesson
import com.example.domain.model.CourseLevel
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.ProgrammingLanguage

/**
 * Local offline-first catalog for the Complete Kotlin Programming Course.
 *
 * Batch 1 establishes the full 46-level curriculum roadmap, Batch 2 authored
 * Levels 1 and 2, Batch 3 authored Levels 3, 4, 5, and 6, and Batch 4 authors
 * Levels 7, 8, 9, and 10.
 * Levels 11–46 intentionally remain marked [ContentAvailabilityStatus.CATALOG_OUTLINED]
 * until their respective content batches are authored.
 */
object KotlinCurriculumCatalog {

    const val KOTLIN_LANGUAGE_ID = "lang-kotlin"
    const val KOTLIN_COURSE_ID = "course-kotlin-complete"

    val kotlinLanguage: ProgrammingLanguage = ProgrammingLanguage(
        id = KOTLIN_LANGUAGE_ID,
        name = "Kotlin",
        shortCode = "KT",
        tagline = "Modern, concise, null-safe engineering for JVM, Android & Multiplatform",
        description = "Official language for modern Android development and Kotlin Multiplatform. Designed for expressive syntax, compile-time null safety, structured concurrency, and seamless Java interoperability.",
        paradigmSummary = "Multi-paradigm • Object-Oriented • Functional • Concise",
        status = ContentAvailabilityStatus.ACTIVE,
        featuredCourseId = KOTLIN_COURSE_ID,
    )

    private data class LevelSeed(
        val number: Int,
        val title: String,
        val tier: DifficultyTier,
        val summary: String,
        val moduleTitles: List<String>,
    )

    private val levelSeeds: List<LevelSeed> = listOf(
        LevelSeed(1, "Kotlin Fundamentals", DifficultyTier.BEGINNER, "Toolchain setup, program entry points, compilation model, and first Kotlin executables.", listOf("Environment & Compiler Pipeline", "Your First Kotlin Program & REPL")),
        LevelSeed(2, "Basic Programming Concepts", DifficultyTier.BEGINNER, "Variables, val vs var immutability, primitive types, operators, and standard I/O.", listOf("Variables, Types & Type Inference", "Operators, Expressions & String Templates")),
        LevelSeed(3, "Conditions and Control Flow", DifficultyTier.BEGINNER, "Decision branching with if-expressions, when-expressions, ranges, and boolean logic.", listOf("If Expressions & Logical Operators", "Exhaustive When Branching & Ranges")),
        LevelSeed(4, "Loops and Iterations", DifficultyTier.BEGINNER, "Deterministic iteration, while/do-while loops, progressions, and jump labels.", listOf("For Loops, Ranges & Progressions", "While Loops, Break & Continue Labels")),
        LevelSeed(5, "Functions and Lambda Expressions", DifficultyTier.BEGINNER, "Function declarations, default/named parameters, higher-order functions, and lambdas.", listOf("Functions, Named & Default Arguments", "Higher-Order Functions & Lambda Syntax")),
        LevelSeed(6, "Object-Oriented Programming", DifficultyTier.BEGINNER, "Modeling domains with classes, state encapsulation, properties, and visibility.", listOf("Classes, Properties & Backing Fields", "Encapsulation & Visibility Modifiers")),
        LevelSeed(7, "Classes, Objects and Constructors", DifficultyTier.INTERMEDIATE, "Primary/secondary constructors, init blocks, data classes, enums, and companion objects.", listOf("Constructors, Init Blocks & Companions", "Data Classes, Enum Classes & Singletons")),
        LevelSeed(8, "Inheritance, Interfaces and Polymorphism", DifficultyTier.INTERMEDIATE, "Open hierarchies, abstract contracts, interfaces, sealed classes, and dynamic dispatch.", listOf("Inheritance, Abstract Classes & Interfaces", "Sealed Hierarchies & Polymorphic Design")),
        LevelSeed(9, "Collections and Data Structures", DifficultyTier.INTERMEDIATE, "Immutable vs mutable lists, sets, maps, sequences, and collection transformations.", listOf("Lists, Sets, Maps & Immutability", "Collection Operators & Lazy Sequences")),
        LevelSeed(10, "Null Safety and Type System", DifficultyTier.INTERMEDIATE, "Nullable types, safe calls, Elvis operator, smart casts, Nothing, and Unit.", listOf("Nullable Types, Safe Calls & Elvis", "Type Checks, Smart Casts & Special Types")),
        LevelSeed(11, "Advanced Kotlin", DifficultyTier.INTERMEDIATE, "Operator overloading, infix calls, inline value classes, and typealiases.", listOf("Operator Overloading & Infix Functions", "Value Classes, Typealiases & Destructuring")),
        LevelSeed(12, "Generics and Variance", DifficultyTier.INTERMEDIATE, "Type parameters, constraints, declaration-site variance (in/out), and reified types.", listOf("Generic Types & Upper Bounds", "Variance (in/out) & Reified Type Parameters")),
        LevelSeed(13, "Extension Functions and Scope Functions", DifficultyTier.INTERMEDIATE, "Extending closed APIs safely and idiomatic let, run, with, apply, and also.", listOf("Extension Functions & Extension Properties", "Mastering Scope Functions Without Abuse")),
        LevelSeed(14, "Delegation and Reflection", DifficultyTier.ADVANCED, "Class delegation with by, standard/custom property delegates, and runtime reflection.", listOf("Interface & Property Delegation", "Kotlin Reflection & Metadata Introspection")),
        LevelSeed(15, "Functional Programming", DifficultyTier.ADVANCED, "Pure functions, immutability, function composition, tail recursion, and Result modeling.", listOf("Immutability, Purity & Tailrec", "Functional Error Modeling & Composition")),
        LevelSeed(16, "Exception Handling and File Operations", DifficultyTier.INTERMEDIATE, "Structured exception handling, use-blocks, JVM I/O streams, and path APIs.", listOf("Try-Catch Expressions & Resource Safety", "File I/O, Buffering & Path Operations")),
        LevelSeed(17, "Algorithms and Problem Solving", DifficultyTier.ADVANCED, "Complexity analysis, sorting, searching, recursion, graphs, and dynamic programming in Kotlin.", listOf("Big-O, Searching & Sorting Implementations", "Trees, Graphs & Dynamic Programming")),
        LevelSeed(18, "Coroutines and Concurrency", DifficultyTier.ADVANCED, "Suspending functions, CoroutineScope, dispatchers, structured concurrency, and cancellation.", listOf("Suspending Functions & Dispatchers", "Structured Concurrency, Jobs & Cancellation")),
        LevelSeed(19, "Flow, StateFlow and SharedFlow", DifficultyTier.ADVANCED, "Cold reactive streams, operators, backpressure, hot state holders, and event streams.", listOf("Cold Flows & Stream Operators", "StateFlow, SharedFlow & UI Collection")),
        LevelSeed(20, "JVM and Kotlin Internals", DifficultyTier.ADVANCED, "Bytecode generation, inline functions, StateMachine CPS compilation, and memory layout.", listOf("Decompiling Kotlin to JVM Bytecode", "Continuation-Passing & Inline Intrinsics")),
        LevelSeed(21, "Kotlin Serialization and JSON", DifficultyTier.INTERMEDIATE, "Compile-time serialization plugins, custom serializers, polymorphism, and schema evolution.", listOf("Serializable Models & JSON Configuration", "Polymorphic Payloads & Custom Serializers")),
        LevelSeed(22, "Kotlin DSL and Advanced Language Features", DifficultyTier.EXPERT, "Receivers with lambdas, @DslMarker, builders, and contract annotations.", listOf("Type-Safe Builders & Lambda Receivers", "DSL Marker & Kotlin Compiler Contracts")),
        LevelSeed(23, "Android Development with Kotlin", DifficultyTier.INTERMEDIATE, "Android studio project structure, Gradle Kotlin DSL, resources, and manifest fundamentals.", listOf("Android Project Anatomy & Gradle KTS", "Resources, Configuration & Build Variants")),
        LevelSeed(24, "Android SDK and Application Components", DifficultyTier.INTERMEDIATE, "Activity lifecycle, Intents, process death, permissions, and system services.", listOf("Activity Lifecycle & Saved State", "Intents, Permissions & App Components")),
        LevelSeed(25, "Jetpack Compose", DifficultyTier.INTERMEDIATE, "Declarative UI thinking, state hoisting, recomposition, layouts, and Material 3.", listOf("Composable Lifecycle & State Hoisting", "Material 3 Layouts, Modifiers & Lists")),
        LevelSeed(26, "Navigation and UI Architecture", DifficultyTier.INTERMEDIATE, "Type-safe Navigation Compose, backstack management, adaptive layouts, and deep links.", listOf("Navigation Compose & Backstack Flows", "Adaptive Layouts & Window Size Classes")),
        LevelSeed(27, "MVVM Architecture", DifficultyTier.ADVANCED, "Unidirectional data flow, ViewModel state holders, UiState modeling, and side effects.", listOf("ViewModel & Unidirectional Data Flow", "Sealed UiState & One-Shot UI Events")),
        LevelSeed(28, "Clean Architecture and SOLID", DifficultyTier.ADVANCED, "Domain boundaries, use cases, repository abstractions, and SOLID dependency inversion.", listOf("SOLID Principles in Kotlin Systems", "Domain, Data & Presentation Layering")),
        LevelSeed(29, "Dependency Injection", DifficultyTier.ADVANCED, "Manual constructor injection, service locator trade-offs, Hilt/Dagger, and Koin.", listOf("Constructor Injection & Graph Scoping", "Hilt & Multiplatform DI Patterns")),
        LevelSeed(30, "Room and SQLite Database", DifficultyTier.ADVANCED, "Entities, DAOs with Flow, TypeConverters, relations, and zero-loss migrations.", listOf("Entities, DAOs & Reactive Queries", "Schema Migrations & Database Testing")),
        LevelSeed(31, "Firebase Authentication", DifficultyTier.ADVANCED, "Identity architecture, Credential Manager, Google Sign-In, and session lifecycle.", listOf("Credential Manager & Google Sign-In", "Auth State Observation & Session Security")),
        LevelSeed(32, "Firebase Firestore", DifficultyTier.ADVANCED, "Document modeling, real-time snapshot listeners, offline cache, and security rules.", listOf("Document Schemas & Realtime Listeners", "Firestore Security Rules & Transactions")),
        LevelSeed(33, "Firebase Storage and Cloud Messaging", DifficultyTier.ADVANCED, "Media upload pipelines, download URLs, FCM token handling, and notification channels.", listOf("Cloud Storage Uploads & Compression", "FCM Push Architecture & Notification UX")),
        LevelSeed(34, "REST APIs and Networking", DifficultyTier.INTERMEDIATE, "HTTP semantics, status codes, pagination, caching headers, and offline sync strategy.", listOf("HTTP Semantics & REST Resource Design", "Error Envelopes, Retries & Offline Sync")),
        LevelSeed(35, "Retrofit, OkHttp and Ktor", DifficultyTier.ADVANCED, "Type-safe API clients, interceptors, authenticators, and Ktor multiplatform engines.", listOf("Retrofit Interfaces & OkHttp Interceptors", "Ktor Client Plugins & Content Negotiation")),
        LevelSeed(36, "Authentication, JWT and API Security", DifficultyTier.PROFESSIONAL, "OAuth2 PKCE, token refresh interceptors, EncryptedSharedPreferences, and pinning.", listOf("OAuth2, JWT Refresh & Token Storage", "Transport Security & Certificate Pinning")),
        LevelSeed(37, "Background Processing and WorkManager", DifficultyTier.PROFESSIONAL, "Deferrable guaranteed work, constraints, chaining, ExpeditedWork, and foreground services.", listOf("WorkManager Workers & Constraints", "Chained Sync Pipelines & Foreground Rules")),
        LevelSeed(38, "Testing and Debugging", DifficultyTier.PROFESSIONAL, "Unit tests, coroutine test dispatchers, Robolectric, Compose UI tests, and profiling.", listOf("Coroutine & ViewModel Unit Testing", "Robolectric, Compose UI Tests & Profiler")),
        LevelSeed(39, "Android Security and Performance", DifficultyTier.PROFESSIONAL, "R8 shrinking, baseline profiles, recomposition stability, leak prevention, and Play policy.", listOf("Baseline Profiles & Compose Stability", "Memory Leak Analysis & Security Hardening")),
        LevelSeed(40, "Professional Android Development", DifficultyTier.PROFESSIONAL, "Modularization, convention plugins, CI/CD release signing, and production observability.", listOf("Multi-Module Gradle Architecture", "Release Pipelines, Signing & Monitoring")),
        LevelSeed(41, "Kotlin Multiplatform", DifficultyTier.PROFESSIONAL, "Shared source sets, expect/actual declarations, platform bindings, and library design.", listOf("KMP Source Sets & Expect/Actual", "Sharing Business Logic Across Platforms")),
        LevelSeed(42, "Compose Multiplatform", DifficultyTier.PROFESSIONAL, "Shared UI rendering, multiplatform resources, navigation, and adaptive ergonomics.", listOf("Shared Compose UI & Resource Management", "Platform-Adaptive UI & Input Handling")),
        LevelSeed(43, "iOS Integration", DifficultyTier.EXPERT, "Swift interop, SKIE/coroutines bridging, memory management, and Xcode framework packaging.", listOf("Kotlin/Native & Swift Interoperability", "Bridging Flows & Packaging XCFrameworks")),
        LevelSeed(44, "Desktop Development", DifficultyTier.EXPERT, "Compose for Desktop windows, menu bars, keyboard shortcuts, and native packaging.", listOf("Desktop Windowing, Menus & Shortcuts", "Native Installers & JVM Distribution")),
        LevelSeed(45, "Advanced Professional Projects", DifficultyTier.EXPERT, "End-to-end production architecture combining offline sync, auth, testing, and modular UI.", listOf("Offline-First Client Architecture Case Study", "Full-Stack KMP Capstone Blueprint")),
        LevelSeed(46, "Expert-Level Kotlin Engineering", DifficultyTier.EXPERT, "Compiler plugins, KSP code generation, custom concurrency primitives, and systems tuning.", listOf("KSP Code Generators & Compiler Internals", "High-Throughput Concurrency & Tuning")),
    )

    val kotlinLevels: List<CourseLevel> = levelSeeds.map { seed ->
        val levelId = "kt-level-%02d".format(seed.number)
        when (seed.number) {
            1 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level1ContentPart1.buildModules1To5() + Level1ContentPart2.buildModules6To10(),
            )
            2 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level2ContentPart1.buildModules1To10() + Level2ContentPart2.buildModules11To20(),
            )
            3 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level3ContentPart1.buildModules1To8() + Level3ContentPart2.buildModules9To15(),
            )
            4 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level4ContentPart1.buildModules1To8() + Level4ContentPart2.buildModules9To15(),
            )
            5 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level5ContentPart1.buildModules1To9() +
                    Level5ContentPart2.buildModules10To17() +
                    Level5ContentPart3.buildModules18To25(),
            )
            6 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level6ContentPart1.buildModules1To8() +
                    Level6ContentPart2.buildModules9To16() +
                    Level6ContentPart3.buildModules17To24() +
                    Level6ContentPart4.buildModules25To32(),
            )
            7 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level7ContentPart1.buildModules1To9() +
                    Level7ContentPart2.buildModules10To18() +
                    Level7ContentPart3.buildModules19To26(),
            )
            8 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level8ContentPart1.buildModules1To8() +
                    Level8ContentPart2.buildModules9To16() +
                    Level8ContentPart3.buildModules17To23() +
                    Level8ContentPart4.buildModules24To30(),
            )
            9 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level9ContentPart1.buildModules1To8() +
                    Level9ContentPart2.buildModules9To16() +
                    Level9ContentPart3.buildModules17To24() +
                    Level9ContentPart4.buildModules25To32() +
                    Level9ContentPart5.buildModules33To39() +
                    Level9ContentPart6.buildModules40To46(),
            )
            10 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level10ContentPart1.buildModules1To8() +
                    Level10ContentPart2.buildModules9To16() +
                    Level10ContentPart3.buildModules17To23() +
                    Level10ContentPart4.buildModules24To30(),
            )
            11 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level11Content.buildModules(),
            )
            12 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level12Content.buildModules(),
            )
            13 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level13Content.buildModules(),
            )
            14 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level14Content.buildModules(),
            )
            15 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level15Content.buildModules(),
            )
            16 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level16Content.buildModules(),
            )
            17 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level17Content.buildModules(),
            )
            18 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level18Content.buildModules(),
            )
            19 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level19Content.buildModules(),
            )
            20 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level20Content.buildModules(),
            )
            21 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level21Content.buildModules(),
            )
            22 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level22Content.buildModules(),
            )
            23 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level23Content.buildModules(),
            )
            24 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level24Content.buildModules(),
            )
            25 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level25Content.buildModules(),
            )
            26 -> CourseLevel(
                id = levelId,
                courseId = KOTLIN_COURSE_ID,
                levelNumber = seed.number,
                title = seed.title,
                summary = seed.summary,
                tier = seed.tier,
                status = ContentAvailabilityStatus.ACTIVE,
                modules = Level26Content.buildModules(),
            )
            else -> {
                val modules = seed.moduleTitles.mapIndexed { index, moduleTitle ->
                    val moduleNumber = index + 1
                    CourseModule(
                        id = "$levelId-mod-%02d".format(moduleNumber),
                        levelId = levelId,
                        orderIndex = moduleNumber,
                        title = moduleTitle,
                        description = "Module $moduleNumber of ${seed.title}. Lesson theories, syntax breakdowns, runnable code, and quizzes will be delivered in upcoming content batches.",
                        status = ContentAvailabilityStatus.CATALOG_OUTLINED,
                        lessons = emptyList(),
                    )
                }
                CourseLevel(
                    id = levelId,
                    courseId = KOTLIN_COURSE_ID,
                    levelNumber = seed.number,
                    title = seed.title,
                    summary = seed.summary,
                    tier = seed.tier,
                    status = ContentAvailabilityStatus.CATALOG_OUTLINED,
                    modules = modules,
                )
            }
        }
    }

    val completeKotlinCourse: Course = Course(
        id = KOTLIN_COURSE_ID,
        languageId = KOTLIN_LANGUAGE_ID,
        title = "Complete Kotlin Programming Course",
        subtitle = "Zero to Expert Kotlin, Android, Jetpack Compose & Multiplatform Engineering",
        description = "A structured 46-level engineering curriculum designed to take learners from foundational syntax and control flow through OOP, collections, data structures, null safety, advanced language features, generics, extensions, delegation, reflection, and on to coroutines, Clean Architecture, production Android systems, and Kotlin Multiplatform mastery. Levels 1 through 14 include complete 20-section lessons, syntax-highlighted code, practical projects, and interactive quizzes; Levels 15–46 remain outlined for upcoming batches.",
        targetAudience = "Absolute beginners, computer science students, Java/Android developers transitioning to modern Kotlin, and engineers aiming for production KMP mastery.",
        prerequisites = listOf(
            "No prior coding experience required for Levels 1–14",
            "Curiosity and willingness to practice code step-by-step",
        ),
        outcomes = listOf(
            "Master Kotlin syntax, null safety, OOP, generics, and functional patterns",
            "Build concurrent applications with Coroutines, Flow, and StateFlow",
            "Architect production Android apps with Compose, MVVM, Clean Architecture, Room & Ktor",
            "Scale shared codebases with Kotlin Multiplatform and Compose Multiplatform",
        ),
        status = ContentAvailabilityStatus.ACTIVE,
        isOfflineReadyCatalog = true,
        levels = kotlinLevels,
    )

    fun findModule(course: Course?, moduleId: String): CourseModule? {
        return course?.levels?.flatMap { it.modules }?.firstOrNull { it.id == moduleId }
    }

    fun findLevelForModule(course: Course?, moduleId: String): CourseLevel? {
        return course?.levels?.firstOrNull { level -> level.modules.any { it.id == moduleId } }
    }

    fun findLesson(course: Course?, lessonId: String): CourseLesson? {
        return course?.levels
            ?.flatMap { it.modules }
            ?.flatMap { it.lessons }
            ?.firstOrNull { it.id == lessonId }
    }

    fun findModuleForLesson(course: Course?, lessonId: String): CourseModule? {
        return course?.levels
            ?.flatMap { it.modules }
            ?.firstOrNull { module -> module.lessons.any { it.id == lessonId } }
    }

    fun findLevelForLesson(course: Course?, lessonId: String): CourseLevel? {
        return course?.levels?.firstOrNull { level ->
            level.modules.any { module -> module.lessons.any { it.id == lessonId } }
        }
    }
}

