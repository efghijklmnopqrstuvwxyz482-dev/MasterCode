package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level9ContentPart3 {

    fun buildModules17To24(): List<CourseModule> = listOf(
        module17(),
        module18(),
        module19(),
        module20(),
        module21(),
        module22(),
        module23(),
        module24(),
    )

    private fun module17(): CourseModule {
        val modId = "kt-level-09-module-17"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-203",
                moduleId = modId,
                orderIndex = 17,
                title = "Collection Creation Functions",
                shortDescription = "Construct lists, sets, and maps expressively with `listOf`, `emptyList`, `buildList`, `buildSet`, `buildMap`, initializer lambdas, and build Practical Program 1: Student Records Collection.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Choose the right collection factory (`emptyList`, `listOf`, `List(n) { ... }`, `buildList`, `buildSet`, `buildMap`).",
                    "Eliminate unnecessary intermediate mutable allocations using Kotlin's `buildList { ... }` / `buildMap { ... }` builders.",
                    "Avoid re-allocating empty collections by returning `emptyList()`, `emptySet()`, and `emptyMap()` singletons.",
                    "Build Practical Program 1: Student Records Collection combining `buildList` and `buildMap`.",
                ),
                introduction = """
                    Creating collections in Kotlin goes far beyond `listOf(a, b, c)`. Whether you need `100` generated items, a conditionally populated menu built with `if` and `for` statements, or zero-allocation empty defaults, Kotlin provides specialized stdlib factories.
                    
                    `buildList`, `buildSet`, and `buildMap` are especially powerful: they hand you a `MutableList`/`MutableSet`/`MutableMap` receiver inside a builder block and freeze it into a read-only collection automatically upon return.
                """,
                theory = """
                    **Modern Collection Construction Toolkit**
                    • `emptyList<T>()`, `emptySet<T>()`, `emptyMap<K, V>()`: Return shared immutable singletons—zero heap allocations!
                    • `List(size) { index -> ... }` and `MutableList(size) { index -> ... }`: Compute elements by index concisely.
                    • `listOfNotNull(a, b, null, c)`: Drops `null` entries cleanly during initialization.
                    • `buildList { ... }`, `buildSet { ... }`, `buildMap { ... }`: Run imperative `add`/`put` logic inside the lambda and return a read-only `List`/`Set`/`Map` (under the hood on JVM `buildList` calls `.build()` which freezes its `ListBuilder`).

                    **Why `buildList` Beats Manual `mutableListOf` + Return**
                    With `buildList`, no mutable variable leaks outside the builder scope, and calling `.toList()` isn't needed to freeze external access.
                """,
                definitions = listOf(
                    "buildList / buildSet / buildMap" to "Kotlin stdlib inline builder functions providing a temporary mutable receiver inside `{ ... }` and returning a frozen read-only collection.",
                    "Initializer Factory `List(n) { i -> ... }`" to "Constructor-like stdlib function creating a `n`-element list from an index lambda.",
                    "listOfNotNull(...)" to "Factory skipping any `null` arguments when constructing a compact read-only list.",
                ),
                syntax = """
                    val squares = List(5) { i -> (i + 1) * (i + 1) } // [1, 4, 9, 16, 25]
                    val menu = buildList {
                        add("Dashboard")
                        if (isAdmin) add("Admin Console")
                    }
                """,
                syntaxSymbols = listOf(
                    "emptyList<T>()" to "Shared zero-element singleton instance.",
                    "List(size) { idx -> ... }" to "Builds sized list dynamically using each index `0 until size`.",
                    "buildList(capacity) { ... }" to "Pre-sized builder freezing into a read-only `List`.",
                    "listOfNotNull(...)" to "Constructs list retaining only non-null elements.",
                ),
                codeTitle = "Practical Program 1 — Student Records Collection",
                filePath = "src/main/kotlin/level09/m17/StudentRecordsProgram.kt",
                projectSetupNotes = "Practical Program 1: builds student records rosters cleanly using `buildList`, `buildMap`, and `listOfNotNull`.",
                sourceCode = """
                    package level09.m17

                    data class StudentRecord(
                        val id: String,
                        val name: String,
                        val gpa: Double,
                        val honorsEligible: Boolean,
                    )

                    fun createCohortRoster(includeAuditSeat: Boolean, optionalMentor: String?): List<StudentRecord> =
                        buildList {
                            add(StudentRecord("S-101", "Aarav Mehta", 3.92, honorsEligible = true))
                            add(StudentRecord("S-102", "Elena Rostova", 3.75, honorsEligible = true))
                            add(StudentRecord("S-103", "Mateo Silva", 3.20, honorsEligible = false))
                            if (includeAuditSeat) {
                                add(StudentRecord("S-999", "Guest Auditor (${'$'}{optionalMentor ?: "TBD"})", 0.0, false))
                            }
                        }

                    fun buildGpaLookup(roster: List<StudentRecord>): Map<String, Double> =
                        buildMap(roster.size) {
                            for (student in roster) {
                                put(student.id, student.gpa)
                            }
                        }

                    fun main() {
                        val roster = createCohortRoster(includeAuditSeat = true, optionalMentor = "Dr. Hopper")
                        val gpaById = buildGpaLookup(roster)
                        val activeAlerts = listOfNotNull(
                            "Orientation at 09:00",
                            null,
                            if (roster.size >= 4) "Room upgraded to Lab B" else null
                        )

                        println("Roster count: ${'$'}{roster.size}")
                        roster.forEach { println("  ${'$'}{it.id} -> ${'$'}{it.name} (GPA=${'$'}{it.gpa})") }
                        println("GPA lookup S-102: ${'$'}{gpaById["S-102"]}")
                        println("Alerts: ${'$'}activeAlerts")
                    }
                """,
                lineByLine = listOf(
                    "Model `StudentRecord` cleanly with immutable fields.",
                    "`createCohortRoster` uses `buildList` so conditional `if (includeAuditSeat)` logic stays inside a clean read-only expression.",
                    "`buildGpaLookup` pre-sizes `buildMap(roster.size)` and returns an unmodifiable `Map` snapshot.",
                    "`listOfNotNull` strips nullable alert strings automatically during creation.",
                ),
                expectedOutput = """
                    Roster count: 4
                      S-101 -> Aarav Mehta (GPA=3.92)
                      S-102 -> Elena Rostova (GPA=3.75)
                      S-103 -> Mateo Silva (GPA=3.2)
                      S-999 -> Guest Auditor (Dr. Hopper) (GPA=0.0)
                    GPA lookup S-102: 3.75
                    Alerts: [Orientation at 09:00, Room upgraded to Lab B]
                """,
                androidExample = """
                    // Compose LazyColumn section builder using buildList
                    val settingsItems = buildList {
                        add(SettingRow.Theme)
                        if (supportsBiometrics) add(SettingRow.BiometricLock)
                        add(SettingRow.About)
                    }
                """,
                realWorldUseCase = "Practical Program 1 models dynamic rosters, permission-gated navigation menus, and feature flag matrices cleanly without exposing intermediate mutable lists.",
                commonMistakes = listOf(
                    "Writing `List(10) { 0 }` when a `MutableList` was wanted -> use `MutableList(10) { 0 }` or `buildList`.",
                    "Allocating `listOf<String>()` needlessly everywhere instead of `emptyList()`, though on Kotlin/JVM `listOf()` with 0 args actually delegates to `emptyList()`.",
                ),
                debuggingGuide = listOf(
                    "Calling `.add(...)` failed outside `buildList`? That proves `buildList` froze the output into a read-only `List` cleanly!",
                ),
                exerciseTitle = "Matrix & Conditional Builder",
                exercisePrompt = "Use `List(3)` and `buildList` to generate multiplication row labels `[\"1x2=2\", \"2x2=4\", \"3x2=6\"]`, plus `\"Bonus\"` if `withBonus == true`.",
                exerciseStarterCode = """
                    fun tableRows(withBonus: Boolean): List<String> = buildList {
                        // TODO
                    }
                """,
                exerciseHint = "Loop `for (i in 1..3) add(\"${'$'}i x 2 = ${'$'}{i * 2}\")` and `if (withBonus) add(\"Bonus\")`.",
                exerciseSolution = """
                    fun tableRows(withBonus: Boolean): List<String> = buildList {
                        for (i in 1..3) add("${'$'}i*2=${'$'}{i * 2}")
                        if (withBonus) add("Bonus")
                    }

                    fun main() {
                        println(tableRows(true))
                    }
                """,
                miniProject = "Practical Program 1 (Student Records Collection): Add a `buildSet` helper extracting unique honor student IDs (`GPA >= 3.5`) from `roster`.",
                summary = listOf(
                    "Kotlin offers `emptyList()`, `List(n) { ... }`, `listOfNotNull(...)`, and `buildList`/`buildSet`/`buildMap` builders.",
                    "`buildList`/`buildMap` combine imperative conditional population with safe frozen read-only outputs.",
                ),
                references = listOf(
                    "Kotlin Docs: Constructing Collections (kotlinlang.org/docs/constructing-collections.html)",
                ),
                topics = listOf(
                    "Stdlib Builders" to "Constructing read-only collections with conditional `buildList`/`buildSet`/`buildMap`.",
                    "Index Initializers & Null Filtering" to "`List(n) { ... }` and `listOfNotNull(...)`.",
                    "Practical Program 1" to "Authoring a modular `StudentRecordsProgram` cohort builder.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What return type does `buildList { add(\"A\"); add(\"B\") }` produce?",
                        options = listOf("MutableList<String>", "List<String> (read-only)", "Array<String>", "Set<String>"),
                        correctIndices = setOf(1),
                        explanation = "`buildList` exposes `MutableList` inside the block and freezes the returned value as read-only `List`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(List(4) { it * 2 })` print?",
                        options = listOf("[2, 4, 6, 8]", "[0, 2, 4, 6]", "[0, 1, 2, 3]", "[4, 4, 4, 4]"),
                        correctIndices = setOf(1),
                        explanation = "Index `it` runs `0, 1, 2, 3`, yielding `[0, 2, 4, 6]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `listOfNotNull(\"A\", null, \"B\", null)` produces a list of size 2 (`[\"A\", \"B\"]`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `listOfNotNull` automatically omits all `null` elements.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which factory functions exist in `kotlin.collections` for builder-style initialization?",
                        options = listOf("buildList", "buildSet", "buildMap", "buildQueue"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Kotlin provides `buildList`, `buildSet`, and `buildMap` (plus `buildString` in `kotlin.text`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why pass `roster.size` to `buildMap(roster.size)`?",
                        options = listOf(
                            "Pre-sizes internal hash capacity to prevent intermediate rehashes",
                            "Limits the map so it throws if you insert fewer keys",
                            "Makes keys sorted",
                            "Turns values into Integers",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Providing expected capacity avoids resize copies when filling a known number of items.",
                    ),
                ),
                previousLessonId = "kt-lesson-202",
                nextLessonId = "kt-lesson-204",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 17,
            title = "Collection Creation Functions",
            description = "Use Kotlin's listOf, buildList, buildMap, and listOfNotNull in Practical Program 1: Student Records Collection.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module18(): CourseModule {
        val modId = "kt-level-09-module-18"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-204",
                moduleId = modId,
                orderIndex = 18,
                title = "Filtering Operations",
                shortDescription = "Select subsets cleanly with `filter`, `filterNot`, `filterIndexed`, `filterIsInstance`, `filterNotNull`, and short-circuiting predicates (`any`, `all`, `none`).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Filter lists, sets, and maps using `filter`, `filterNot`, `filterIndexed`, and `filterKeys`/`filterValues`.",
                    "Narrow heterogeneous lists cleanly with type-safe `filterIsInstance<SubType>()` and `filterNotNull()`.",
                    "Test boolean predicates in `O(n)` worst-case with early short-circuiting via `any`, `all`, and `none`.",
                    "Remember the vacuous truth edge case: `emptyList<Int>().all { ... }` returns `true`!",
                ),
                introduction = """
                    Filtering extracts elements matching a condition into a new collection without modifying the source. Kotlin replaces manual `for + if + result.add(...)` boilerplate with declarative predicates tailored to nulls, subtype checks, map keys, and indices.
                    
                    Even better, boolean predicate testers (`any`, `all`, `none`) stop scanning the moment the answer is known—preventing wasted traversal on large datasets.
                """,
                theory = """
                    **Core Filtering Family**
                    • `filter { ... }` / `filterNot { ... }` — always returns a `List` (even when called on a `Set`! On `Map`, returns a new `Map` unless `.entries.filter` is called).
                    • `filterNotNull()` — narrows `List<T?>` into `List<T>` cleanly at compile time!
                    • `filterIsInstance<VideoLesson>()` — filters AND smart-casts elements into `List<VideoLesson>`.
                    • `filterIndexed { index, item -> ... }` — includes positional criteria.
                    • `takeWhile { ... }` / `dropWhile { ... }` — stops/starts at the first failing boundary (different from `filter`, which checks every item!).

                    **Vacuous Truth Gotcha on Empty Lists**
                    • `emptyList<Int>().any { it > 0 }` -> `false`
                    • `emptyList<Int>().all { it > 0 }` -> **`true`** (vacuously true: there exists no counterexample!)
                    • `emptyList<Int>().none { it > 0 }` -> `true`
                """,
                definitions = listOf(
                    "filterIsInstance<R>()" to "Type-safe filter returning `List<R>` containing only elements whose runtime type is `R`.",
                    "Short-Circuit Predicate" to "`any`, `all`, or `none` halting iteration immediately once the first witness or counterexample appears.",
                    "Vacuous Truth" to "Mathematical rule where `all` returns `true` on an empty collection because no element violates the predicate.",
                ),
                syntax = """
                    val mixed: List<Any?> = listOf("Kotlin", null, 42, "Compose")
                    val strings: List<String> = mixed.filterIsInstance<String>() // ["Kotlin", "Compose"]
                    val hasLong = strings.any { it.length > 6 }
                """,
                syntaxSymbols = listOf(
                    "filterNotNull()" to "Strips `null` values and converts `List<T?>` to non-null `List<T>`.",
                    "filterIsInstance<T>()" to "Extracts and smart-casts subtypes into `List<T>`.",
                    "any / all / none" to "Short-circuit existential/universal boolean checks.",
                ),
                codeTitle = "Type-Safe Filtering & Predicate Testing",
                filePath = "src/main/kotlin/level09/m18/FilteringDemo.kt",
                projectSetupNotes = "Pure Kotlin file showcasing type-narrowing filters, map value filters, and `all` edge cases.",
                sourceCode = """
                    package level09.m18

                    sealed interface FeedItem
                    data class Article(val title: String, val minutes: Int) : FeedItem
                    data class AdBanner(val sponsor: String) : FeedItem

                    fun main() {
                        val feed: List<FeedItem?> = listOf(
                            Article("Coroutines Guide", 8),
                            null,
                            AdBanner("CloudHost"),
                            Article("Collections Deep Dive", 12)
                        )

                        val articles: List<Article> = feed.filterNotNull().filterIsInstance<Article>()
                        val longReads = articles.filter { it.minutes >= 10 }
                        val allQuick = articles.all { it.minutes < 15 }

                        val scores = mapOf("Ada" to 96, "Bob" to 58, "Cara" to 84)
                        val passing = scores.filterValues { it >= 70 }

                        println("Articles: ${'$'}{articles.map { it.title }}")
                        println("Long reads: ${'$'}{longReads.map { it.title }}")
                        println("All under 15m: ${'$'}allQuick")
                        println("Passing map: ${'$'}passing")
                        println("Empty .all { false }: ${'$'}{emptyList<Int>().all { false }}")
                    }
                """,
                lineByLine = listOf(
                    "Mix `Article`, `AdBanner`, and `null` inside `List<FeedItem?>`.",
                    "Chain `filterNotNull().filterIsInstance<Article>()` to obtain a non-null `List<Article>` cleanly.",
                    "Test universal condition `all { it.minutes < 15 }` (short-circuits immediately if false).",
                    "Use `scores.filterValues { it >= 70 }` on a `Map` while preserving its `Map<String, Int>` return type.",
                    "Print empty `.all { false }` to demonstrate vacuous truth (`true`).",
                ),
                expectedOutput = """
                    Articles: [Coroutines Guide, Collections Deep Dive]
                    Long reads: [Collections Deep Dive]
                    All under 15m: true
                    Passing map: {Ada=96, Cara=84}
                    Empty .all { false }: true
                """,
                androidExample = """
                    // Filter Compose list items cleanly by search query & non-blank status
                    val visible = allModules.filter { query.isBlank() || it.title.contains(query, ignoreCase = true) }
                """,
                realWorldUseCase = "Search-as-you-type UI filters, stripping `AdBanner` items before offline export, and permission validation gates.",
                commonMistakes = listOf(
                    "Using `.filter { ... }.isNotEmpty()` instead of `.any { ... }`—`.filter` scans ALL elements and allocates a list, whereas `.any` stops on the first match with zero allocation!",
                    "Forgetting `isNotEmpty() && items.all { ... }` when empty lists shouldn't automatically pass validation.",
                ),
                debuggingGuide = listOf(
                    "Validation passed unexpectedly on an empty cart? Remember `emptyList.all { ... }` returns `true`—guard with `cart.isNotEmpty() && cart.all { ... }`.",
                ),
                exerciseTitle = "Refactor Wasteful Filter Checks",
                exercisePrompt = "Replace `items.filter { it.isBlank() }.size > 0` and `items.filter { it.length >= 3 }.size == items.size` with zero-allocation short-circuit checks (including non-empty check!).",
                exerciseStarterCode = """
                    fun validateNames(names: List<String>): Boolean {
                        val hasBlank = names.filter { it.isBlank() }.size > 0
                        val allLongEnough = names.filter { it.length >= 3 }.size == names.size
                        return names.isNotEmpty() && !hasBlank && allLongEnough
                    }
                """,
                exerciseHint = "Use `names.none { it.isBlank() }` and `names.all { it.length >= 3 }`.",
                exerciseSolution = """
                    fun validateNames(names: List<String>): Boolean =
                        names.isNotEmpty() && names.none { it.isBlank() } && names.all { it.length >= 3 }

                    fun main() {
                        println(validateNames(listOf("Ada", "Grace")))
                        println(validateNames(emptyList()))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`filter`, `filterNot`, `filterNotNull`, and `filterIsInstance` create narrowed collections cleanly.",
                    "Prefer `.any { ... }` / `.none { ... }` over `.filter { ... }.isNotEmpty()` to save memory and short-circuit early.",
                    "Guard `.all { ... }` with `.isNotEmpty()` when an empty input should be rejected.",
                ),
                references = listOf(
                    "Kotlin Docs: Filtering (kotlinlang.org/docs/collection-filtering.html)",
                ),
                topics = listOf(
                    "Subsets & Type Narrowing" to "Filtering collections, map keys/values, nulls, and sealed subtypes.",
                    "Short-Circuit Predicates" to "Replacing wasteful `.filter().isNotEmpty()` with `.any()` / `.none()`.",
                    "Empty Collection Traps" to "Handling vacuous truth in `all { ... }`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `emptyList<Int>().all { it > 100 }` return?",
                        options = listOf("false", "true", "null", "Throws NoSuchElementException"),
                        correctIndices = setOf(1),
                        explanation = "`all` returns `true` on empty collections (vacuous truth: no element violates `it > 100`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which call tests whether at least one user is verified *without* allocating an intermediate list?",
                        options = listOf(
                            "users.filter { it.verified }.isNotEmpty()",
                            "users.any { it.verified }",
                            "users.count { it.verified } > 0",
                            "users.map { it.verified }.contains(true)",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`any` stops immediately at the first `verified == true` user and allocates zero lists.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the static return type of `listOf(\"hi\", 1, null, \"ok\").filterIsInstance<String>()`?",
                        options = listOf("List<Any?>", "List<String?>", "List<String>", "Set<String>"),
                        correctIndices = setOf(2),
                        explanation = "`filterIsInstance<String>()` retains only non-null `String` instances and returns `List<String>`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `filter { ... }` on a `Set<Int>` returns a `List<Int>` rather than a `Set<Int>`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Stdlib `Iterable.filter` returns `List<T>` (unlike `Map.filter`, which returns `Map<K, V>`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `listOf(1, 2, 5, 3).takeWhile { it < 4 }` differ from `.filter { it < 4 }`?",
                        options = listOf(
                            "`takeWhile` stops at `5` giving `[1, 2]`, whereas `filter` gives `[1, 2, 3]`",
                            "They return identical lists",
                            "`takeWhile` throws on `5`",
                            "`takeWhile` sorts first",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`takeWhile` stops immediately when the predicate first becomes `false`.",
                    ),
                ),
                previousLessonId = "kt-lesson-203",
                nextLessonId = "kt-lesson-205",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 18,
            title = "Filtering Operations",
            description = "Master filter, filterNotNull, filterIsInstance, map value filters, and short-circuiting predicates.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module19(): CourseModule {
        val modId = "kt-level-09-module-19"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-205",
                moduleId = modId,
                orderIndex = 19,
                title = "Mapping Operations",
                shortDescription = "Transform collections element-by-element using `map`, `mapNotNull`, `mapIndexed`, `mapKeys`, and `mapValues` cleanly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Project `List<A>` -> `List<B>` cleanly with `map` and `mapIndexed`.",
                    "Combine transformation and null removal in one pass using `mapNotNull`.",
                    "Transform dictionary keys or values while preserving map structure via `mapKeys` and `mapValues`.",
                    "Pre-allocate destination containers cleanly via `mapTo(destination)` when appending into existing buffers.",
                ),
                introduction = """
                    Mapping transforms every element of a collection by applying a projection function (`A -> B`), keeping cardinality 1-to-1 while converting domain models to DTOs, UI state rows, or display labels.
                    
                    When transformations may fail and return `null`, Kotlin's `mapNotNull` collapses `map { ... }.filterNotNull()` into a single allocation pass!
                """,
                theory = """
                    **Core Mapping Operators**
                    • `map { transform(it) }` — applies `transform` to every element in order (`O(n)`).
                    • `mapNotNull { transformOrNull(it) }` — applies `transformOrNull`; skips `null` outputs without creating an intermediate `List<B?>`!
                    • `mapIndexed { index, element -> ... }` — passes 0-based index alongside value.
                    • `mapKeys { (k, v) -> ... }` / `mapValues { (k, v) -> ... }` — transforms only keys or only values on a `Map`.

                    **Watch Key Collisions in `mapKeys`**
                    If two distinct old keys map to the same transformed key (e.g., `"Ada"` and `"ADA"` both uppercased via `mapKeys { it.key.uppercase() }`), the later entry overwrites the earlier one silently!
                """,
                definitions = listOf(
                    "map" to "1-to-1 projection returning a `List<R>` of the same size as the input collection.",
                    "mapNotNull" to "Fused projection + null filter transforming `Iterable<T>` into non-null `List<R>` in a single pass.",
                    "mapValues / mapKeys" to "Map-specific projections producing a new `Map` with updated values or keys.",
                ),
                syntax = """
                    val raw = listOf("10", "oops", "25")
                    val parsed: List<Int> = raw.mapNotNull { it.toIntOrNull() } // [10, 25]
                    val numbered = parsed.mapIndexed { idx, v -> "#${'$'}{idx + 1}: ${'$'}v" }
                """,
                syntaxSymbols = listOf(
                    "mapNotNull { ... }" to "Transforms and drops `null` outcomes in one loop.",
                    "mapIndexed { i, v -> ... }" to "Projections needing element ordinal `i`.",
                    "mapValues { (_, v) -> ... }" to "Updates every map value cleanly while preserving all keys.",
                ),
                codeTitle = "DTO-to-UI Mapping & mapNotNull Parsing",
                filePath = "src/main/kotlin/level09/m19/MappingDemo.kt",
                projectSetupNotes = "Pure Kotlin file illustrating `map`, `mapNotNull`, `mapIndexed`, and `mapValues`.",
                sourceCode = """
                    package level09.m19

                    data class ApiItemDto(val sku: String, val priceStr: String)
                    data class ProductUi(val label: String, val priceCents: Int)

                    fun main() {
                        val dtos = listOf(
                            ApiItemDto("A1", "1999"),
                            ApiItemDto("BAD", "N/A"),
                            ApiItemDto("B2", "4500")
                        )

                        val validUi = dtos.mapNotNull { dto ->
                            val cents = dto.priceStr.toIntOrNull() ?: return@mapNotNull null
                            ProductUi(label = "${'$'}{dto.sku} ($${'$'}{cents / 100})", priceCents = cents)
                        }

                        val ranked = validUi.mapIndexed { index, item -> "${'$'}{index + 1}. ${'$'}{item.label}" }
                        val rawPrices = mapOf("A1" to 1999, "B2" to 4500)
                        val discounted = rawPrices.mapValues { (_, cents) -> (cents * 90) / 100 }

                        println("Parsed UI: ${'$'}ranked")
                        println("10% off map: ${'$'}discounted")
                    }
                """,
                lineByLine = listOf(
                    "Map messy API DTOs using `mapNotNull`, returning `@mapNotNull null` cleanly when `toIntOrNull()` fails.",
                    "Number the surviving `ProductUi` rows with `mapIndexed` starting at `1`.",
                    "Apply a 10% discount across a price dictionary via `mapValues` while retaining keys untouched.",
                ),
                expectedOutput = """
                    Parsed UI: [1. A1 ($19), 2. B2 ($45)]
                    10% off map: {A1=1799, B2=4050}
                """,
                androidExample = """
                    // ViewModel StateFlow mapping database entities to Compose screen items
                    val uiCards = entities.map { entity -> LessonCardUi(entity.id, entity.title) }
                """,
                realWorldUseCase = "Mapping network DTOs to domain models while skipping corrupt rows, formatting leaderboard ordinals, and currency conversion over price tables.",
                commonMistakes = listOf(
                    "Writing `.map { it.toIntOrNull() }.filterNotNull()` (2 list allocations) instead of `.mapNotNull { it.toIntOrNull() }` (1 allocation).",
                    "Using `.map { doSideEffect(it) }` and throwing away the returned `List<Unit>`—use `forEach` for side effects!",
                ),
                debuggingGuide = listOf(
                    "Map entry mysteriously vanished after `mapKeys`? Two distinct keys transformed into the exact same output key.",
                ),
                exerciseTitle = "Clean CSV Integer Parser",
                exercisePrompt = "Parse `\"12, abc, -5, , 8\"` split by `,` into a `List<Int>` skipping invalid tokens in one pass using `mapNotNull`.",
                exerciseStarterCode = """
                    fun parseInts(csv: String): List<Int> {
                        // TODO
                        return emptyList()
                    }
                """,
                exerciseHint = "Call `csv.split(',').mapNotNull { it.trim().toIntOrNull() }`.",
                exerciseSolution = """
                    fun parseInts(csv: String): List<Int> =
                        csv.split(',').mapNotNull { it.trim().toIntOrNull() }

                    fun main() {
                        println(parseInts("12, abc, -5, , 8"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`map` projects elements 1-to-1; `mapIndexed` adds position; `mapNotNull` fuses mapping and null elimination.",
                    "`mapValues` and `mapKeys` transform maps cleanly without dropping the `Map` container type.",
                    "Never use `map` solely for side effects—use `forEach` or a `for` loop instead.",
                ),
                references = listOf(
                    "Kotlin Docs: Collection Transformations — Mapping",
                ),
                topics = listOf(
                    "Single-Pass Mapping" to "Using `map` and `mapNotNull` efficiently.",
                    "Indexed & Map Projections" to "`mapIndexed`, `mapValues`, and `mapKeys` collision awareness.",
                    "Intent Clarity" to "Keeping `map` pure rather than using it as `forEach`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which expression parses strings into `Int` and skips invalid entries with a single list allocation?",
                        options = listOf(
                            "items.map { it.toIntOrNull() }.filterNotNull()",
                            "items.mapNotNull { it.toIntOrNull() }",
                            "items.filterNotNull().map { it.toInt() }",
                            "items.forEach { it.toIntOrNull() }",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`mapNotNull` skips `null` outcomes on the fly without allocating an intermediate `List<Int?>`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `mapOf(\"a\" to 1, \"A\" to 2).mapKeys { it.key.lowercase() }` evaluate to?",
                        options = listOf("{a=1, A=2}", "{a=2}", "{a=1}", "Throws IllegalStateException"),
                        correctIndices = setOf(1),
                        explanation = "Both keys map to `\"a\"`, and the later entry `\"A\" to 2` overwrites `1`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `listOf(1, 2, 3).map { println(it) }` returns `List<Unit>` unnecessarily if you only want to print.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `map` allocates a `List<Unit>` of size 3; use `forEach` or `for (x in list)` for side effects.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all functions that return a `Map` when invoked on a `Map<K, V>`:",
                        options = listOf("mapValues { ... }", "mapKeys { ... }", "map { ... }", "filterValues { ... }"),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`map { (k, v) -> ... }` on a `Map` returns a `List`, whereas `mapValues`, `mapKeys`, and `filterValues` return a `Map`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `mapIndexed { i, value -> ... }`, what is the first index `i`?",
                        options = listOf("1", "0", "-1", "Depends on element type"),
                        correctIndices = setOf(1),
                        explanation = "All Kotlin `*Indexed` functions use `0`-based indices.",
                    ),
                ),
                previousLessonId = "kt-lesson-204",
                nextLessonId = "kt-lesson-206",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 19,
            title = "Mapping Operations",
            description = "Master map, mapNotNull, mapIndexed, mapKeys, and mapValues cleanly without unnecessary allocations.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module20(): CourseModule {
        val modId = "kt-level-09-module-20"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-206",
                moduleId = modId,
                orderIndex = 20,
                title = "Transformation Operations",
                shortDescription = "Shape collections into pairs, dictionaries, batches, and sliding windows using `zip`, `unzip`, `associate`, `chunked`, and `windowed`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Pair parallel lists cleanly with `zip` (including custom combine lambdas) and split pairs back with `unzip`.",
                    "Index lists into maps using `associateWith`, `associateBy`, and `associate`.",
                    "Batch streams for API uploads (`chunked(size)`) and compute moving metrics (`windowed(size, step)`).",
                    "Format human-readable strings cleanly with `joinToString`.",
                ),
                introduction = """
                    Real engineering pipelines rarely stop at simple `map` and `filter`. You frequently need to combine two parallel lists (`zip`), turn a list of objects into an `O(1)` lookup map (`associateBy`), split 500 database writes into 50-item API batches (`chunked`), or compute 3-day moving averages (`windowed`).
                    
                    Kotlin bakes every one of these structural transformations directly into `kotlin.collections`.
                """,
                theory = """
                    **Association (`List -> Map`)**
                    • `items.associateBy { it.id }` -> `Map<Id, Item>` (item is value; key computed by lambda).
                    • `keys.associateWith { computeVal(it) }` -> `Map<Key, Val>` (element itself is key!).
                    • `items.associate { it.key to it.value }` -> builds `Pair` explicitly (`O(n)`).

                    **Zipping (`zip`, `unzip`, `zipWithNext`)**
                    • `a zip b` pairs corresponding elements up to `minOf(a.size, b.size)`.
                    • `items.zipWithNext { prev, curr -> ... }` computes adjacent diffs (deltas!) cleanly in `O(n)`.

                    **Chunked & Windowed**
                    • `list.chunked(3)` splits into disjoint fixed batches (last batch may be smaller).
                    • `list.windowed(size = 3, step = 1, partialWindows = false)` slides a window across neighboring elements—perfect for moving averages or n-grams!
                """,
                definitions = listOf(
                    "zip" to "Combines two collections position-by-position up to the shorter length.",
                    "associateBy / associateWith" to "Single-pass conversions building a `Map` from an `Iterable`.",
                    "chunked vs windowed" to "`chunked(n)` slices non-overlapping batches (`step = n`); `windowed(n, step)` slides an overlapping or custom-step frame.",
                ),
                syntax = """
                    val pairs = listOf("A", "B") zip listOf(1, 2, 3) // [(A, 1), (B, 2)]
                    val batches = (1..7).toList().chunked(3)          // [[1,2,3], [4,5,6], [7]]
                    val movingAvg = listOf(10, 20, 30, 40).windowed(2) { it.average() }
                """,
                syntaxSymbols = listOf(
                    "zip" to "Pairs two iterables until the shorter ends.",
                    "zipWithNext { a, b -> ... }" to "Pairs consecutive elements `(i, i + 1)` cleanly.",
                    "associateBy { ... }" to "Turns a list into a `Map` keyed by selected field.",
                    "chunked(n) / windowed(n)" to "Disjoint batching vs sliding window views.",
                ),
                codeTitle = "Batching Uploads, Delta Diffs & Lookup Indexing",
                filePath = "src/main/kotlin/level09/m20/TransformationsDemo.kt",
                projectSetupNotes = "Pure Kotlin file showcasing `zip`, `zipWithNext`, `associateWith`, `chunked`, and `windowed`.",
                sourceCode = """
                    package level09.m20

                    fun main() {
                        val metrics = listOf(120, 135, 128, 160, 175)
                        val deltas = metrics.zipWithNext { prev, curr -> curr - prev }
                        val movingAvg3 = metrics.windowed(size = 3, step = 1) { win ->
                            (win.sum() * 10 / win.size) / 10.0
                        }

                        val ids = listOf("u1", "u2", "u3", "u4", "u5")
                        val apiBatches = ids.chunked(2)
                        val nameLookup = listOf("Ada", "Grace").associateWith { it.length }

                        println("Deltas: ${'$'}deltas")
                        println("3-point moving avg: ${'$'}movingAvg3")
                        println("Upload batches (max 2): ${'$'}apiBatches")
                        println("Lengths map: ${'$'}nameLookup")
                        println("Formatted CSV: ${'$'}{ids.joinToString(separator = " | ", prefix = "[", postfix = "]")}")
                    }
                """,
                lineByLine = listOf(
                    "Compute step-by-step metric deltas via `zipWithNext { prev, curr -> curr - prev }`.",
                    "Slide a 3-element window across `metrics` using `windowed(3, 1) { ... }` to calculate moving averages directly without allocating inner window lists repeatedly.",
                    "Split `5` user IDs into chunks of at most `2` via `chunked(2)` for bounded API calls.",
                    "Use `associateWith` to map strings to lengths and `joinToString` for polished display output.",
                ),
                expectedOutput = """
                    Deltas: [15, -7, 32, 15]
                    3-point moving avg: [127.6, 141.0, 154.3]
                    Upload batches (max 2): [[u1, u2], [u3, u4], [u5]]
                    Lengths map: {Ada=3, Grace=5}
                    Formatted CSV: [u1 | u2 | u3 | u4 | u5]
                """,
                androidExample = """
                    // Batch Room / Firestore writes in groups of 450 inside chunked(450)
                    pendingRecords.chunked(450).forEach { batch -> syncBatch(batch) }
                """,
                realWorldUseCase = "Splitting Firestore/SQLite writes into `chunked(500)` batches, computing stock price moving averages with `windowed`, and indexing entities with `associateBy`.",
                commonMistakes = listOf(
                    "Using `zip` when lengths differ without realizing extra tail items in the longer list are silently dropped.",
                    "Mixing up `associateBy` (element is **value**) and `associateWith` (element is **key**).",
                ),
                debuggingGuide = listOf(
                    "Windowed returned an empty list on a 2-item list with `windowed(3)`? Pass `partialWindows = true` if partial trailing windows should be emitted.",
                ),
                exerciseTitle = "Strictly Increasing Check via zipWithNext",
                exercisePrompt = "Write `isStrictlyIncreasing(nums: List<Int>): Boolean` using `zipWithNext` so `[1, 4, 9]` is `true` and `[1, 4, 4]` is `false`.",
                exerciseStarterCode = """
                    fun isStrictlyIncreasing(nums: List<Int>): Boolean = TODO()
                """,
                exerciseHint = "`nums.zipWithNext().all { (a, b) -> a < b }` (or `zipWithNext { a, b -> a < b }.all { it }`).",
                exerciseSolution = """
                    fun isStrictlyIncreasing(nums: List<Int>): Boolean =
                        nums.zipWithNext().all { (a, b) -> a < b }

                    fun main() {
                        println(isStrictlyIncreasing(listOf(1, 4, 9)))
                        println(isStrictlyIncreasing(listOf(1, 4, 4)))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`zip` and `zipWithNext` pair parallel or consecutive elements cleanly.",
                    "`associateBy` indexes objects by derived keys; `associateWith` derives values from existing keys.",
                    "`chunked` splits fixed-size batches; `windowed` slides frames for rolling calculations.",
                ),
                references = listOf(
                    "Kotlin Docs: Collection Transformations (zip, associate, chunked, windowed)",
                ),
                topics = listOf(
                    "Zipping & Pairwise Deltas" to "Using `zip`, `unzip`, and `zipWithNext`.",
                    "Association Maps" to "Distinguishing `associateBy` from `associateWith`.",
                    "Batching & Windows" to "Disjoint `chunked` uploads vs rolling `windowed` metrics.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(1, 2, 3, 4) zip listOf(\"A\", \"B\")` produce?",
                        options = listOf(
                            "[(1, A), (2, B), (3, null), (4, null)]",
                            "[(1, A), (2, B)]",
                            "Throws IllegalArgumentException",
                            "[(1, A), (2, B), (3, A), (4, B)]",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`zip` stops as soon as the shorter collection (`size = 2`) ends.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which function turns `listOf(\"kotlin\", \"java\")` into `mapOf(\"kotlin\" to 6, \"java\" to 4)`?",
                        options = listOf(
                            "associateBy { it.length }",
                            "associateWith { it.length }",
                            "chunked(2)",
                            "unzip()",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`associateWith` uses each collection element as the Map **key** and the lambda result as the **value**.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(1, 2, 3, 4, 5).chunked(2).size` equal?",
                        options = listOf("2", "3", "4", "5"),
                        correctIndices = setOf(1),
                        explanation = "Chunks are `[1, 2]`, `[3, 4]`, and `[5]` -> `3` chunks total.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `listOf(10, 15, 25).zipWithNext { a, b -> b - a }` produces `[5, 10]`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Pairs `(10, 15)` -> `5` and `(15, 25)` -> `10`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why pass a transform lambda directly to `windowed(3, 1) { win -> ... }` instead of calling `windowed(3, 1).map { ... }`?",
                        options = listOf(
                            "The transform version reuses/avoids persisting multiple intermediate sub-lists when not needed",
                            "`windowed` without lambda refuses step = 1",
                            "`windowed` throws on odd list sizes",
                            "Transform version converts Lists into Maps",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Transforming inside `windowed` avoids keeping all intermediate window lists alive simultaneously in memory.",
                    ),
                ),
                previousLessonId = "kt-lesson-205",
                nextLessonId = "kt-lesson-207",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 20,
            title = "Transformation Operations",
            description = "Master zip, unzip, associateBy, associateWith, chunked, and windowed collection transformations.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module21(): CourseModule {
        val modId = "kt-level-09-module-21"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-207",
                moduleId = modId,
                orderIndex = 21,
                title = "Aggregation Operations",
                shortDescription = "Compute totals, averages, extremes (`sumOf`, `minOfOrNull`, `maxByOrNull`, `average`), and build Practical Program 7: Shopping Cart Calculations.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Compute numeric sums cleanly across domain objects with `sumOf { ... }` without creating intermediate mapped lists.",
                    "Extract minimum/maximum *values* (`minOfOrNull`, `maxOfOrNull`) vs minimum/maximum *objects* (`minByOrNull`, `maxByOrNull`).",
                    "Handle empty inputs safely with `*OrNull` aggregate functions instead of deprecated `maxBy` / throwing `maxOf`.",
                    "Build Practical Program 7: Shopping Cart Calculations totaling line items, tax, and top-priced product.",
                ),
                introduction = """
                    Whether computing invoice subtotals, locating the highest-latency API request, or finding the average score in a cohort, aggregation reduces a collection to a single summary value.
                    
                    Kotlin replaced older throwing aggregates (`maxBy` in 1.4+) with explicit null-safe `*OrNull` variants (`maxByOrNull`, `minOfOrNull`) and single-pass `sumOf { ... }` selectors so you never waste allocations mapping `.map { it.price }.sum()`.
                """,
                theory = """
                    **Value Aggregates (`*Of`) vs Object Aggregates (`*By`)**
                    • `sumOf { it.subtotalCents }`: Single-pass `O(n)` accumulator supporting `Int`, `Long`, `Double`, and `UInt`/`ULong` (`0L` on empty!).
                    • `maxOfOrNull { it.price }` -> returns `Long?` (the *highest price* itself).
                    • `maxByOrNull { it.price }` -> returns `CartItem?` (the *CartItem object* owning the highest price!).
                    • `average()` -> returns `Double` (`Double.NaN` on empty collection!).

                    **Avoid `map { it.cost }.sum()`**
                    `.map { it.cost }.sum()` allocates a full temporary `List` only to discard it. `sumOf { it.cost }` loops in place with zero heap allocation.
                """,
                definitions = listOf(
                    "sumOf" to "Inline single-pass summing aggregator accepting `Int`, `Long`, or `Double` selector lambdas.",
                    "maxByOrNull vs maxOfOrNull" to "`maxByOrNull` returns the owning element `T?`; `maxOfOrNull` returns the extracted comparable property `R?`.",
                ),
                syntax = """
                    val totalCents = cart.sumOf { it.unitPriceCents * it.quantity }
                    val priciestItem: CartItem? = cart.maxByOrNull { it.unitPriceCents }
                    val maxUnitPrice: Long? = cart.maxOfOrNull { it.unitPriceCents }
                """,
                syntaxSymbols = listOf(
                    "sumOf { ... }" to "Zero-allocation selector summation.",
                    "maxByOrNull { ... }" to "Returns element producing largest selector key, or `null` if empty.",
                    "maxOfOrNull { ... }" to "Returns the largest selector value directly, or `null` if empty.",
                    "count { ... }" to "Zero-allocation conditional counter replacing `filter { ... }.size`.",
                ),
                codeTitle = "Practical Program 7 — Shopping Cart Calculations",
                filePath = "src/main/kotlin/level09/m21/ShoppingCartProgram.kt",
                projectSetupNotes = "Practical Program 7: pure Kotlin integer-cents Shopping Cart calculator avoiding floating-point drift.",
                sourceCode = """
                    package level09.m21

                    data class CartLine(
                        val sku: String,
                        val title: String,
                        val unitPriceCents: Long,
                        val quantity: Int,
                        val taxable: Boolean = true,
                    ) {
                        val lineTotalCents: Long get() = unitPriceCents * quantity
                    }

                    data class CartSummary(
                        val totalUnits: Int,
                        val subtotalCents: Long,
                        val taxCents: Long,
                        val grandTotalCents: Long,
                        val priciestItemTitle: String?,
                        val averageLineCents: Double,
                    )

                    fun calculateCartSummary(lines: List<CartLine>, taxPercent: Int = 8): CartSummary {
                        val totalUnits = lines.sumOf { it.quantity }
                        val subtotal = lines.sumOf { it.lineTotalCents }
                        val taxableTotal = lines.filter { it.taxable }.sumOf { it.lineTotalCents }
                        val tax = (taxableTotal * taxPercent) / 100L
                        val priciest = lines.maxByOrNull { it.unitPriceCents }?.title
                        val avgLine = if (lines.isEmpty()) 0.0 else subtotal.toDouble() / lines.size

                        return CartSummary(
                            totalUnits = totalUnits,
                            subtotalCents = subtotal,
                            taxCents = tax,
                            grandTotalCents = subtotal + tax,
                            priciestItemTitle = priciest,
                            averageLineCents = avgLine,
                        )
                    }

                    fun main() {
                        val cart = listOf(
                            CartLine("BK-1", "Kotlin Handbook", 3900L, 1, taxable = false),
                            CartLine("KB-2", "Mechanical Keycaps", 2500L, 2, taxable = true),
                            CartLine("MS-3", "Desk Mat", 1800L, 1, taxable = true)
                        )
                        val summary = calculateCartSummary(cart, taxPercent = 10)
                        println("Units=${'$'}{summary.totalUnits}, Subtotal=${'$'}{summary.subtotalCents}c, Tax=${'$'}{summary.taxCents}c, Total=${'$'}{summary.grandTotalCents}c")
                        println("Priciest unit: ${'$'}{summary.priciestItemTitle}, Avg line: ${'$'}{summary.averageLineCents}c")
                        println("Empty cart check: total=${'$'}{calculateCartSummary(emptyList()).grandTotalCents}c")
                    }
                """,
                lineByLine = listOf(
                    "Store prices in exact integer cents (`Long`) inside `CartLine` with computed `lineTotalCents`.",
                    "Compute `totalUnits` and `subtotal` cleanly via zero-allocation `sumOf` calls.",
                    "Isolate taxable subtotal and calculate integer percentage tax cleanly.",
                    "Find the item with the largest unit price via `maxByOrNull`, guarding empty carts gracefully (`0.0` average instead of `NaN`).",
                ),
                expectedOutput = """
                    Units=4, Subtotal=10700c, Tax=680c, Total=11380c
                    Priciest unit: Kotlin Handbook, Avg line: 3566.6666666666665c
                    Empty cart check: total=0c
                """,
                androidExample = """
                    // Checkout bottom bar total derived cleanly from StateFlow cart list
                    val grandTotalCents = uiState.cartLines.sumOf { it.unitPriceCents * it.quantity }
                """,
                realWorldUseCase = "Practical Program 7 reflects production e-commerce checkout calculators, expense trackers, and invoice aggregators.",
                commonMistakes = listOf(
                    "Confusing `maxByOrNull { it.price }` (returns `CartLine?`) with `maxOfOrNull { it.price }` (returns `Long?`).",
                    "Calling `.average()` on an empty list without guarding -> returns `Double.NaN`, which displays `" + "\"NaN\"" + "` in UI text!",
                ),
                debuggingGuide = listOf(
                    "UI displayed `NaN` for average rating? Guard `if (list.isEmpty()) 0.0 else list.average()`.",
                ),
                exerciseTitle = "Fast Conditional Counter & Aggregate",
                exercisePrompt = "Compute both total passing score sum (`>= 60`) and the highest failing score (`< 60`) from `listOf(45, 88, 52, 91, 30)` cleanly.",
                exerciseStarterCode = """
                    fun main() {
                        val scores = listOf(45, 88, 52, 91, 30)
                        // TODO: print passing sum and highest failing score
                    }
                """,
                exerciseHint = "Use `scores.sumOf { if (it >= 60) it else 0 }` and `scores.filter { it < 60 }.maxOrNull()`.",
                exerciseSolution = """
                    fun main() {
                        val scores = listOf(45, 88, 52, 91, 30)
                        val passingSum = scores.sumOf { if (it >= 60) it else 0 }
                        val highestFail = scores.filter { it < 60 }.maxOrNull()
                        println("PassingSum=${'$'}passingSum, HighestFail=${'$'}highestFail")
                    }
                """,
                miniProject = "Practical Program 7 (Shopping Cart Calculations): Add tiered coupon support (`freeShippingThresholdCents`) and return the top-spending line item (`maxByOrNull { it.lineTotalCents }`).",
                summary = listOf(
                    "`sumOf { ... }` and `count { ... }` aggregate in a single pass with zero intermediate list allocations.",
                    "Distinguish `*ByOrNull` (returns element `T?`) from `*OfOrNull` (returns extracted metric `R?`).",
                    "Always guard `.average()` against empty collections to avoid `Double.NaN`.",
                ),
                references = listOf(
                    "Kotlin Docs: Aggregate Operations (kotlinlang.org/docs/collection-aggregate.html)",
                ),
                topics = listOf(
                    "Zero-Allocation Aggregators" to "`sumOf`, `count`, and empty-safe `*OrNull` extremes.",
                    "By vs Of Semantics" to "Choosing `maxByOrNull` (item) vs `maxOfOrNull` (metric value).",
                    "Practical Program 7" to "Authoring a clean integer-cents Shopping Cart summary engine.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `cart.maxByOrNull { it.price }` return when `cart` is `List<CartLine>` (non-empty)?",
                        options = listOf("Long (the max price)", "CartLine? (the item with the max price)", "Int (its index)", "List<CartLine>"),
                        correctIndices = setOf(1),
                        explanation = "`maxByOrNull` returns the element `T?` whose selector value is greatest (`maxOfOrNull` returns the selector value itself).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `emptyList<Int>().sumOf { it }` return?",
                        options = listOf("null", "0", "Throws NoSuchElementException", "Double.NaN"),
                        correctIndices = setOf(1),
                        explanation = "`sumOf` returns `0` (`0L`/`0.0`) on empty collections (whereas `average()` returns `NaN`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `emptyList<Int>().average()` returns `0.0`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `average()` divides `0.0 / 0`, producing `Double.NaN`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which replacements eliminate intermediate temporary list allocations?",
                        options = listOf(
                            "`items.sumOf { it.cost }` instead of `items.map { it.cost }.sum()`",
                            "`items.count { it.active }` instead of `items.filter { it.active }.size`",
                            "`items.maxOfOrNull { it.score }` instead of `items.map { it.score }.maxOrNull()`",
                            "`items.sorted().first()` instead of `items.minOrNull()`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`sorted().first()` sorts the entire collection in `O(n log n)` and allocates a list, whereas `minOrNull()` runs in `O(n)` with zero list allocation!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `ShoppingCartProgram`, why are prices stored as `Long` cents (`3900L`) rather than `Double` dollars (`39.00`)?",
                        options = listOf(
                            "Integer cents avoid binary floating-point rounding drift like `0.1 + 0.2 == 0.30000000000000004`",
                            "`sumOf` only accepts `Long`",
                            "`Double` cannot be divided by 100",
                            "`CartLine` forbids `Double` fields",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Financial math should avoid binary floating-point representation drift.",
                    ),
                ),
                previousLessonId = "kt-lesson-206",
                nextLessonId = "kt-lesson-208",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 21,
            title = "Aggregation Operations",
            description = "Use sumOf, maxByOrNull, maxOfOrNull, count, and build Practical Program 7: Shopping Cart Calculations.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module22(): CourseModule {
        val modId = "kt-level-09-module-22"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-208",
                moduleId = modId,
                orderIndex = 22,
                title = "Grouping and Partitioning",
                shortDescription = "Categorize collections cleanly with `groupBy`, `groupingBy().eachCount()`, `partition`, and build Practical Program 8: Group Students by Grade.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Split a collection into exactly two complementary lists cleanly in one pass with `partition`.",
                    "Bucket elements by category key via `groupBy(keySelector, valueTransform)`.",
                    "Understand lazy `groupingBy` (`eachCount()`, `aggregate()`, `fold()`) avoiding full intermediate bucket lists when only counts/totals are needed.",
                    "Build Practical Program 8: Group Students by Grade including per-grade counts and student rosters.",
                ),
                introduction = """
                    Whenever a dashboard displays sectioned lists—orders by status, contacts by initial letter, or students grouped by letter grade—Kotlin's `groupBy` and `partition` solve the problem in one declarative expression.
                    
                    Even better, when you only want *counts* or *sums* per group (not the full list of objects inside every bucket), `groupingBy { ... }.eachCount()` skips creating inner `MutableList` buckets altogether!
                """,
                theory = """
                    **`partition` (Binary Split)**
                    `val (passed, failed) = students.partition { it.score >= 60 }`
                    Scans `students` **once** (instead of calling `filter` + `filterNot` twice) and destructures directly into `(first, second)` `Pair<List<T>, List<T>>`.

                    **`groupBy` (Eager Bucketing -> `Map<K, List<T>>`)**
                    `students.groupBy { it.grade }` creates a `LinkedHashMap` preserving order of encountered keys, mapping each key `K` to a `List` of matching items (or mapped values when passing a second `valueTransform` lambda).

                    **`groupingBy` (Zero-Bucket-List Aggregation)**
                    `students.groupingBy { it.grade }.eachCount()` returns a `Grouping<T, K>` processed lazily into `Map<K, Int>`—no `List<Student>` is allocated per grade!
                """,
                definitions = listOf(
                    "partition { predicate }" to "Single-pass operator returning `Pair(matchingList, nonMatchingList)`.",
                    "groupBy { keySelector }" to "Builds `Map<K, List<T>>` grouping elements that share the same key.",
                    "groupingBy { keySelector }" to "Lazy intermediate `Grouping<T, K>` enabling `.eachCount()`, `.fold()`, and `.reduce()` per group without allocating inner bucket lists.",
                ),
                syntax = """
                    val (adults, minors) = users.partition { it.age >= 18 }
                    val byDept: Map<String, List<Employee>> = staff.groupBy { it.department }
                    val counts: Map<String, Int> = staff.groupingBy { it.department }.eachCount()
                """,
                syntaxSymbols = listOf(
                    "val (yes, no) = list.partition { ... }" to "Destructured binary split in one iteration.",
                    "groupBy(keySel, valTransform)" to "Groups transformed values by key into `Map<K, List<V>>`.",
                    "groupingBy { ... }.eachCount()" to "Counts occurrences per group with zero bucket list allocations.",
                ),
                codeTitle = "Practical Program 8 — Group Students by Grade",
                filePath = "src/main/kotlin/level09/m22/GroupStudentsByGradeProgram.kt",
                projectSetupNotes = "Practical Program 8: demonstrates `groupBy`, `groupingBy().eachCount()`, and `partition` over student grades.",
                sourceCode = """
                    package level09.m22

                    data class GradedStudent(val id: String, val name: String, val score: Int) {
                        val letterGrade: String
                            get() = when {
                                score >= 90 -> "A"
                                score >= 80 -> "B"
                                score >= 70 -> "C"
                                score >= 60 -> "D"
                                else -> "F"
                            }
                    }

                    fun main() {
                        val cohort = listOf(
                            GradedStudent("S1", "Ada", 96),
                            GradedStudent("S2", "Bob", 74),
                            GradedStudent("S3", "Cara", 91),
                            GradedStudent("S4", "Dan", 55),
                            GradedStudent("S5", "Eva", 84)
                        )

                        val namesByGrade: Map<String, List<String>> = cohort.groupBy(
                            keySelector = { it.letterGrade },
                            valueTransform = { it.name }
                        )
                        val countByGrade: Map<String, Int> = cohort.groupingBy { it.letterGrade }.eachCount()
                        val (passing, needsReview) = cohort.partition { it.score >= 60 }

                        for (grade in listOf("A", "B", "C", "D", "F")) {
                            val students = namesByGrade[grade].orEmpty()
                            if (students.isNotEmpty()) {
                                println("Grade ${'$'}grade (${'$'}{countByGrade[grade]}): ${'$'}students")
                            }
                        }
                        println("Passing (${'$'}{passing.size}): ${'$'}{passing.map { it.name }}")
                        println("Needs review (${'$'}{needsReview.size}): ${'$'}{needsReview.map { it.name }}")
                    }
                """,
                lineByLine = listOf(
                    "Compute `letterGrade` cleanly via `when` on score thresholds inside `GradedStudent`.",
                    "Use `groupBy(keySelector, valueTransform)` to produce `Map<String, List<String>>` directly (names, not full wrappers).",
                    "Use `groupingBy { it.letterGrade }.eachCount()` to tabulate exact histogram counts.",
                    "Split `passing` vs `needsReview` in one pass with `partition`.",
                ),
                expectedOutput = """
                    Grade A (2): [Ada, Cara]
                    Grade B (1): [Eva]
                    Grade C (1): [Bob]
                    Grade F (1): [Dan]
                    Passing (4): [Ada, Bob, Cara, Eva]
                    Needs review (1): [Dan]
                """,
                androidExample = """
                    // Sticky-header grouped LazyColumn state + synced/unsynced partition
                    val groupedByDate = notes.groupBy { it.formattedDate }
                """,
                realWorldUseCase = "Practical Program 8 patterns power LMS gradebook distributions, sticky-header lists, and splitting synced vs pending offline queue items.",
                commonMistakes = listOf(
                    "Calling `.filter { cond }` then `.filterNot { cond }` (2 full passes) instead of `.partition { cond }` (1 pass).",
                    "Using `.groupBy { it.tag }.mapValues { it.value.size }` instead of `.groupingBy { it.tag }.eachCount()` (wastes memory allocating bucket lists just to count them).",
                ),
                debuggingGuide = listOf(
                    "Grade ordering printed `[A, C, F, B]` instead of `A, B, C, D, F`? Remember `groupBy` inserts keys in the order encountered in input—sort keys or iterate a fixed grade order when rendering.",
                ),
                exerciseTitle = "Department Salary Total via groupingBy",
                exercisePrompt = "Given `listOf(\"Eng\" to 100, \"Sales\" to 80, \"Eng\" to 120)`, use `groupingBy { it.first }.fold(0) { acc, item -> acc + item.second }` to compute total payroll per department.",
                exerciseStarterCode = """
                    fun payrollByDept(staff: List<Pair<String, Int>>): Map<String, Int> {
                        // TODO: use groupingBy(...).fold(...)
                        return emptyMap()
                    }
                """,
                exerciseHint = "`staff.groupingBy { it.first }.fold(0) { acc, pair -> acc + pair.second }`.",
                exerciseSolution = """
                    fun payrollByDept(staff: List<Pair<String, Int>>): Map<String, Int> =
                        staff.groupingBy { it.first }.fold(0) { acc, item -> acc + item.second }

                    fun main() {
                        println(payrollByDept(listOf("Eng" to 100, "Sales" to 80, "Eng" to 120)))
                    }
                """,
                miniProject = "Practical Program 8 (Group Students by Grade): Add an average score computation per letter grade using `groupingBy { it.letterGrade }`.",
                summary = listOf(
                    "`partition` performs a true/false binary split in a single pass.",
                    "`groupBy` creates `Map<K, List<V>>` buckets; pass `valueTransform` to project values in place.",
                    "Prefer `groupingBy { ... }.eachCount()` or `.fold(...)` when aggregating per group without keeping intermediate lists.",
                ),
                references = listOf(
                    "Kotlin Docs: Grouping (kotlinlang.org/docs/collection-grouping.html)",
                ),
                topics = listOf(
                    "Binary Partitioning" to "Destructuring `partition { ... }` into matching and non-matching lists.",
                    "Eager vs Lazy Grouping" to "Choosing `groupBy` (keeps buckets) vs `groupingBy` (aggregates in place).",
                    "Practical Program 8" to "Grouping students by grade and tabulating histograms.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which option counts occurrences per category in one pass *without* allocating a `List` per group?",
                        options = listOf(
                            "items.groupBy { it.cat }.mapValues { it.value.size }",
                            "items.groupingBy { it.cat }.eachCount()",
                            "items.partition { it.cat.isNotEmpty() }",
                            "items.associateBy { it.cat }",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`groupingBy { ... }.eachCount()` accumulates integer counters directly per key without building intermediate `List` buckets.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val (even, odd) = listOf(1, 2, 3, 4, 5).partition { it % 2 == 0 }`, what is `odd`?",
                        options = listOf("[2, 4]", "[1, 3, 5]", "[1, 2, 3, 4, 5]", "[]"),
                        correctIndices = setOf(1),
                        explanation = "The first component holds elements matching the predicate (`even`), and the second holds non-matching elements (`odd`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `groupBy(keySelector, valueTransform)` allocates a `Map<K, List<T>>` first and then maps every inner list.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Passing `valueTransform` to `groupBy` transforms each element directly as it is appended to its group list.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which operations are available directly on a `Grouping<T, K>` returned by `groupingBy`?",
                        options = listOf("eachCount()", "fold(...)", "reduce(...)", "chunked(...)"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`Grouping` provides `eachCount`, `fold`, `reduce`, and `aggregate`; `chunked` is an `Iterable`/`Sequence` extension.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What keys appear in `cohort.groupBy { it.letterGrade }` if no student earned a `'D'`?",
                        options = listOf(
                            "Only grades with >= 1 student (`D` key is absent)",
                            "`D` appears mapped to `emptyList()`",
                            "`D` appears mapped to `null`",
                            "Throws NoSuchElementException",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`groupBy` creates map entries only for keys actually produced by at least one input element.",
                    ),
                ),
                previousLessonId = "kt-lesson-207",
                nextLessonId = "kt-lesson-209",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 22,
            title = "Grouping and Partitioning",
            description = "Categorize datasets cleanly using groupBy, groupingBy().eachCount(), partition, and build Practical Program 8: Group Students by Grade.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module23(): CourseModule {
        val modId = "kt-level-09-module-23"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-209",
                moduleId = modId,
                orderIndex = 23,
                title = "Sorting and Comparator",
                shortDescription = "Sort domain objects cleanly with `Comparable`, `sortedBy`, `sortedWith`, multi-key `compareBy(...).thenBy(...)`, and build Practical Program 5: Employee Sorting.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Distinguish intrinsic natural order (`Comparable<T>`) from external `Comparator<T>` policies.",
                    "Compose multi-criteria sorting with `compareBy`, `compareByDescending`, `thenBy`, `thenByDescending`, and `nullsLast()`.",
                    "Know that Kotlin's stdlib sorting uses stable TimSort (`O(n log n)` worst-case, `O(n)` nearly-sorted) so equal keys preserve relative order.",
                    "Build Practical Program 5: Employee Sorting by department, salary descending, and name ascending.",
                ),
                introduction = """
                    Rarely do real applications sort by a single integer. HR dashboards sort employees by department first, then highest salary, then alphabetical name; task apps pin priority items before due date; nullable deadlines must sink cleanly to the bottom (`nullsLast()`).
                    
                    Kotlin's comparator combinators (`compareBy`, `thenBy`, `nullsLast`) express complex multi-key sort policies in readable, bug-free declarative chains backed by stable `O(n log n)` TimSort.
                """,
                theory = """
                    **`Comparable<T>` vs `Comparator<T>`**
                    • Implement `Comparable<T>` on a class *only* when a single obvious natural order exists (e.g. `Version`, `Money`, `Score`).
                    • Pass a `Comparator<T>` via `sortedWith(...)` or `sortWith(...)` whenever multiple views exist (sort by price, rating, or date).

                    **Multi-Key Comparator Combinators**
                    ```kotlin
                    val policy = compareBy<Employee> { it.department }
                        .thenByDescending { it.salary }
                        .thenBy { it.name }
                    ```
                    Every `compareBy` builds an inline `Comparator` comparing field 1, falling back to `thenBy` only when field 1 ties (`0`).

                    **Stability Guarantee**
                    Kotlin's stdlib sorting (JVM `Arrays.sort` TimSort / KMP stable merge sort) is **stable**: elements comparing equal keep their original relative order.
                """,
                definitions = listOf(
                    "Comparable<T>" to "Interface defining a class's natural `compareTo(other: T): Int` order.",
                    "Comparator<T>" to "External strategy object comparing two `T` values (`compare(a, b): Int`).",
                    "Stable Sort" to "Sorting algorithm preserving original relative order among elements that compare equal.",
                ),
                syntax = """
                    val sorted = employees.sortedWith(
                        compareBy<Employee> { it.department }
                            .thenByDescending { it.salary }
                            .thenBy(nullsLast()) { it.nickname }
                    )
                """,
                syntaxSymbols = listOf(
                    "sortedBy { ... }" to "Returns new `List` sorted ascending by selector (`sorted()` uses natural order).",
                    "sortedWith(comp)" to "Returns new `List` sorted via custom `Comparator`.",
                    "compareBy { ... }.thenBy { ... }" to "Chains primary and tie-breaker comparison rules.",
                    "nullsFirst() / nullsLast()" to "Places nullable fields predictably at head or tail of sort results.",
                ),
                codeTitle = "Practical Program 5 — Employee Sorting",
                filePath = "src/main/kotlin/level09/m23/EmployeeSortingProgram.kt",
                projectSetupNotes = "Practical Program 5: multi-criteria Employee Sorting comparing natural Comparable ID sort vs department/salary/name Comparator.",
                sourceCode = """
                    package level09.m23

                    data class Employee(
                        val id: Int,
                        val name: String,
                        val department: String,
                        val salary: Int,
                        val bonusYears: Int?,
                    ) : Comparable<Employee> {
                        override fun compareTo(other: Employee): Int = id.compareTo(other.id)
                    }

                    fun main() {
                        val staff = listOf(
                            Employee(103, "Zara", "Engineering", 145_000, bonusYears = 2),
                            Employee(101, "Liam", "Design", 120_000, bonusYears = null),
                            Employee(104, "Aarav", "Engineering", 145_000, bonusYears = 4),
                            Employee(102, "Maya", "Engineering", 160_000, bonusYears = 5)
                        )

                        val hrPolicy = compareBy<Employee> { it.department }
                            .thenByDescending { it.salary }
                            .thenBy { it.name }

                        println("Sorted by HR policy (Dept asc -> Salary desc -> Name asc):")
                        staff.sortedWith(hrPolicy).forEach {
                            println("  [${'$'}{it.department}] ${'$'}{it.name} ($${'$'}{it.salary})")
                        }

                        val byNaturalId = staff.sorted()
                        println("Natural ID order: ${'$'}{byNaturalId.map { it.id }}")

                        val byBonusNullsLast = staff.sortedWith(compareBy(nullsLast()) { it.bonusYears })
                        println("Bonus years (nulls last): ${'$'}{byBonusNullsLast.map { "${'$'}{it.name}:${'$'}{it.bonusYears}" }}")
                    }
                """,
                lineByLine = listOf(
                    "`Employee` implements `Comparable<Employee>` using unique `id` as its default natural order.",
                    "Construct `hrPolicy` comparing `department` ascending, breaking ties by `salary` descending, and further ties by `name` ascending.",
                    "Sort non-destructively via `staff.sortedWith(hrPolicy)`.",
                    "Verify `staff.sorted()` uses `compareTo` (`[101, 102, 103, 104]`) and `nullsLast()` moves `Liam:null` cleanly to the end.",
                ),
                expectedOutput = """
                    Sorted by HR policy (Dept asc -> Salary desc -> Name asc):
                      [Design] Liam ($120000)
                      [Engineering] Maya ($160000)
                      [Engineering] Aarav ($145000)
                      [Engineering] Zara ($145000)
                    Natural ID order: [101, 102, 103, 104]
                    Bonus years (nulls last): [Zara:2, Aarav:4, Maya:5, Liam:null]
                """,
                androidExample = """
                    // Sort task list with pinned items first, then nearest non-null due timestamp
                    val orderedTasks = tasks.sortedWith(
                        compareByDescending<TaskItem> { it.isPinned }
                            .thenBy(nullsLast()) { it.dueEpochMs }
                    )
                """,
                realWorldUseCase = "Practical Program 5 mirrors HR directory tables, e-commerce price/rating/relevance sorting, and priority inbox ordering.",
                commonMistakes = listOf(
                    "Writing `a.score - b.score` inside custom `compareTo` -> integer overflow bug when comparing `Int.MIN_VALUE` and positive ints! Always use `a.score.compareTo(b.score)` or `compareBy { it.score }`.",
                    "Chaining `.sortedBy { it.name }.sortedBy { it.department }` without realizing sorting twice does extra `O(n log n)` work when `compareBy { it.department }.thenBy { it.name }` runs in a single pass!",
                ),
                debuggingGuide = listOf(
                    "Crash `Comparison method violates its general contract` on JVM? Check your custom `Comparator`: antisymmetry (`sign(compare(a,b)) == -sign(compare(b,a))`) or transitivity was broken (usually from subtraction overflow or inconsistent floating-point `NaN`).",
                ),
                exerciseTitle = "Single-Pass Multi-Key Comparator",
                exercisePrompt = "Rewrite `items.sortedBy { it.second }.sortedBy { it.first }` into a single-pass `sortedWith(compareBy... )` sorting by `first` ascending then `second` descending.",
                exerciseStarterCode = """
                    fun sortPairs(items: List<Pair<String, Int>>): List<Pair<String, Int>> {
                        // TODO: single sortedWith call
                        return emptyList()
                    }
                """,
                exerciseHint = "`items.sortedWith(compareBy<Pair<String, Int>> { it.first }.thenByDescending { it.second })`.",
                exerciseSolution = """
                    fun sortPairs(items: List<Pair<String, Int>>): List<Pair<String, Int>> =
                        items.sortedWith(
                            compareBy<Pair<String, Int>> { it.first }
                                .thenByDescending { it.second }
                        )

                    fun main() {
                        println(sortPairs(listOf("b" to 1, "a" to 5, "a" to 10)))
                    }
                """,
                miniProject = "Practical Program 5 (Employee Sorting): Add a `SortOption` enum (`BY_SALARY_DESC`, `BY_DEPT_AND_SALARY`, `BY_TENURE_NULLS_LAST`) and return dynamically sorted employee views.",
                summary = listOf(
                    "Use `Comparable` for one natural default order and `Comparator` (`compareBy`/`thenBy`) for flexible multi-key policies.",
                    "Prefer `compareValues` / `.compareTo()` over `a - b` subtraction to eliminate integer overflow bugs.",
                    "`nullsFirst()` / `nullsLast()` keep nullable sort keys predictable.",
                ),
                references = listOf(
                    "Kotlin Docs: Ordering (kotlinlang.org/docs/collection-ordering.html)",
                ),
                topics = listOf(
                    "Comparable vs Comparator" to "Intrinsic natural order vs composable external sort policies.",
                    "Multi-Key Combinators" to "Using `compareBy`, `thenByDescending`, and `nullsLast`.",
                    "Practical Program 5" to "Implementing multi-field `EmployeeSortingProgram` safely.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why is `return a.id - b.id` dangerous inside `Comparator.compare` for general `Int` values?",
                        options = listOf(
                            "Signed 32-bit subtraction can overflow (e.g. `Int.MIN_VALUE - 1`), reversing the sign and breaking sort contract",
                            "Kotlin forbids `-` inside `compareTo`",
                            "It makes the sort O(n^2)",
                            "It only sorts negative numbers",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Integer overflow corrupts antisymmetry/transitivity; always use `a.id.compareTo(b.id)` or `compareBy`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `hrPolicy = compareBy<Employee> { it.department }.thenByDescending { it.salary }.thenBy { it.name }`, which employee appears first between `Aarav (Eng, 145k)` and `Zara (Eng, 145k)`?",
                        options = listOf("Zara", "Aarav", "Whichever was first in input", "Throws ambiguity"),
                        correctIndices = setOf(1),
                        explanation = "Department and salary tie, so `.thenBy { it.name }` puts `Aarav` before `Zara` alphabetically.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin's standard `sortedWith` uses a stable sort algorithm (`O(n log n)` worst case).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Elements that compare equal (`compare == 0`) keep their relative original order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select valid ways to sort nullable `Date?` fields cleanly:",
                        options = listOf(
                            "compareBy(nullsLast()) { it.dueDate }",
                            "compareBy(nullsFirst()) { it.dueDate }",
                            "compareBy { it.dueDate } // built-in nullsFirst natural helper `compareValues`!",
                            "it.dueDate!! inside sortedBy",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`!!` crashes on null values, whereas `nullsFirst()`, `nullsLast()`, and Kotlin's null-safe `compareValues` handle nulls safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What advantage does `sortedWith(compareBy<E> { it.dept }.thenBy { it.name })` have over `.sortedBy { it.name }.sortedBy { it.dept }`?",
                        options = listOf(
                            "Performs a single `O(n log n)` pass with zero intermediate list copy",
                            "Uses `O(n)` bucket sort automatically",
                            "Sorts strings case-insensitively by default",
                            "Mutates the input list in place",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Chaining two `sortedBy` calls allocates and sorts twice instead of comparing both keys in one sort pass.",
                    ),
                ),
                previousLessonId = "kt-lesson-208",
                nextLessonId = "kt-lesson-210",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 23,
            title = "Sorting and Comparator",
            description = "Compose Comparable and multi-field Comparator rules cleanly in Practical Program 5: Employee Sorting.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module24(): CourseModule {
        val modId = "kt-level-09-module-24"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-210",
                moduleId = modId,
                orderIndex = 24,
                title = "Distinct and Deduplication",
                shortDescription = "Deduplicate lists while preserving first-seen order using `distinct()` and key-based `distinctBy { ... }`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Contrast `list.distinct()` (whole-element equality, returns `List`) vs `list.toSet()` (returns `Set`).",
                    "Deduplicate objects by a derived key (`distinctBy { it.email.lowercase() }`) keeping the first occurrence.",
                    "Know the `O(n)` time and `O(n)` auxiliary `HashSet` space cost of `distinct` / `distinctBy`.",
                    "Deduplicate *last* wins cleanly when needed (e.g., via `associateBy` or reversed `distinctBy`).",
                ),
                introduction = """
                    Converting a `List` into a `Set` isn't always convenient when downstream APIs expect a `List` or when uniqueness depends on just *one* normalized field (like email or SKU) rather than every property in a `data class`.
                    
                    Kotlin's `distinct()` and `distinctBy { key }` keep first-seen insertion order in `O(n)` time while returning a `List<T>` ready for UI rendering.
                """,
                theory = """
                    **How `distinct()` and `distinctBy()` Work Internally**
                    Under the hood, `distinct()` creates a `LinkedHashSet` (or `HashSet` tracking seen keys in `distinctBy`) and emits elements in original order:
                    • **First-wins policy**: `listOf(User(1, "A"), User(1, "B")).distinctBy { it.id }` keeps `User(1, "A")`!
                    • **Last-wins policy**: `items.associateBy { it.id }.values.toList()` keeps `User(1, "B")`!

                    **Complexity**
                    • `distinct()` / `distinctBy()`: **`O(n)`** average time, **`O(n)`** extra space for the tracking `HashSet`.
                    • On an already sorted list, adjacent-only deduplication can run in **`O(1)` extra space** without a `HashSet` if zero allocation is required.
                """,
                definitions = listOf(
                    "distinct()" to "Returns a `List` retaining only the first occurrence of each equal element.",
                    "distinctBy { selector }" to "Returns a `List` retaining the first element producing each unique selector key.",
                ),
                syntax = """
                    val clean = tags.distinctBy { it.trim().lowercase() }
                    val latestPerUser = events.associateBy { it.userId }.values.toList()
                """,
                syntaxSymbols = listOf(
                    "distinct()" to "Keeps first occurrence based on `equals`/`hashCode`.",
                    "distinctBy { key }" to "Keeps first occurrence based on derived key equality.",
                ),
                codeTitle = "First-Wins vs Last-Wins Deduplication",
                filePath = "src/main/kotlin/level09/m24/DistinctDemo.kt",
                projectSetupNotes = "Pure Kotlin file contrasting `distinct`, `distinctBy`, and `associateBy` overwrite policies.",
                sourceCode = """
                    package level09.m24

                    data class SyncEvent(val docId: String, val version: Int, val label: String)

                    fun main() {
                        val nums = listOf(4, 2, 4, 1, 2, 9)
                        println("distinct nums: ${'$'}{nums.distinct()}")

                        val stream = listOf(
                            SyncEvent("doc-1", 1, "Draft"),
                            SyncEvent("doc-2", 1, "Spec"),
                            SyncEvent("doc-1", 2, "Final")
                        )

                        val firstSeen = stream.distinctBy { it.docId }
                        val latestRevision = stream.associateBy { it.docId }.values.toList()

                        println("First-wins (distinctBy): ${'$'}firstSeen")
                        println("Last-wins (associateBy): ${'$'}latestRevision")
                    }
                """,
                lineByLine = listOf(
                    "Deduplicate primitive integers preserving first-seen order via `distinct()`.",
                    "Simulate an event stream containing two versions of `\"doc-1\"`.",
                    "Observe `distinctBy { it.docId }` retains version `1` (`Draft`).",
                    "Observe `associateBy { it.docId }.values.toList()` overwrites with version `2` (`Final`).",
                ),
                expectedOutput = """
                    distinct nums: [4, 2, 1, 9]
                    First-wins (distinctBy): [SyncEvent(docId=doc-1, version=1, label=Draft), SyncEvent(docId=doc-2, version=1, label=Spec)]
                    Last-wins (associateBy): [SyncEvent(docId=doc-1, version=2, label=Final), SyncEvent(docId=doc-2, version=1, label=Spec)]
                """,
                androidExample = """
                    // Deduplicate RecyclerView / LazyColumn search suggestions ignoring letter case
                    val suggestions = rawHits.distinctBy { it.lowercase() }
                """,
                realWorldUseCase = "Compacting changelog streams (last-wins), filtering search autocomplete histories (first-wins), and preventing duplicate Compose LazyColumn `item(key = ...)` crashes!",
                commonMistakes = listOf(
                    "Using `distinct()` on `data class Row(val id: Int, val timestamp: Long)` expecting unique `id`—different timestamps produce unequal `Row`s! Use `distinctBy { it.id }`.",
                    "Putting duplicate keys directly into Compose `LazyColumn(items, key = { it.id })` without `.distinctBy { it.id }` -> crashes Compose with `IllegalArgumentException: Key was already used`!",
                ),
                debuggingGuide = listOf(
                    "Compose LazyColumn crashed with duplicate key error? Sanitize upstream with `.distinctBy { it.id }` cleanly.",
                ),
                exerciseTitle = "Case-Insensitive Tag Cleaner",
                exercisePrompt = "Deduplicate `listOf(\"Kotlin\", \"compose\", \"KOTLIN\", \"Flow\", \"Compose\")` preserving the first casing seen per word.",
                exerciseStarterCode = """
                    fun uniqueFirstCasing(tags: List<String>): List<String> = TODO()
                """,
                exerciseHint = "Return `tags.distinctBy { it.lowercase() }`.",
                exerciseSolution = """
                    fun uniqueFirstCasing(tags: List<String>): List<String> =
                        tags.distinctBy { it.lowercase() }

                    fun main() {
                        println(uniqueFirstCasing(listOf("Kotlin", "compose", "KOTLIN", "Flow", "Compose")))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`distinct()` and `distinctBy` keep the **first** occurrence in `O(n)` time preserving order.",
                    "When you want the **last** occurrence per key instead, use `associateBy { it.key }.values.toList()`.",
                    "Sanitizing lists with `distinctBy { it.id }` prevents duplicate-key crashes in Compose `LazyColumn`.",
                ),
                references = listOf(
                    "Kotlin Stdlib: distinct & distinctBy",
                ),
                topics = listOf(
                    "Order-Preserving Deduplication" to "How `distinct()` and `distinctBy()` work in `O(n)`.",
                    "First-Wins vs Last-Wins" to "Choosing `distinctBy` vs `associateBy.values`.",
                    "UI Key Safety" to "Preventing duplicate-key exceptions in declarative lists.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(\"A\", \"a\", \"B\").distinctBy { it.lowercase() }` return?",
                        options = listOf("[\"a\", \"B\"]", "[\"A\", \"B\"]", "[\"A\", \"a\", \"B\"]", "Set(\"A\", \"B\")"),
                        correctIndices = setOf(1),
                        explanation = "`distinctBy` keeps the first element (`\"A\"`) that produced key `\"a\"`, dropping the later `\"a\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which expression keeps the *latest* (last-seen) event per `userId` in a chronological event list?",
                        options = listOf(
                            "events.distinctBy { it.userId }",
                            "events.associateBy { it.userId }.values.toList()",
                            "events.distinct()",
                            "events.toSet()",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`associateBy` overwrites earlier entries with matching keys, leaving the last one.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `distinctBy { it.id }` runs in `O(n^2)` time because it searches previously seen items linearly.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Internally `distinctBy` uses a `HashSet<K>` (`O(1)` lookup per key), yielding `O(n)` total average time.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all true statements about `list.distinct()`:",
                        options = listOf(
                            "Returns a `List` rather than a `Set`",
                            "Preserves first-occurrence order",
                            "Uses element `equals` and `hashCode`",
                            "Sorts elements into ascending natural order",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`distinct()` never sorts; it preserves first-seen order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why might `rows.distinct()` still contain two objects with `id = 42`?",
                        options = listOf(
                            "Other fields (like `updatedAt`) differ, so `equals()` returns `false`—use `distinctBy { it.id }` instead",
                            "`distinct()` ignores `Int` properties",
                            "`distinct()` only checks the first 2 items",
                            "`data class` doesn't implement `equals()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`distinct()` compares the full object equality; `distinctBy` compares only your chosen key.",
                    ),
                ),
                previousLessonId = "kt-lesson-209",
                nextLessonId = "kt-lesson-211",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 24,
            title = "Distinct and Deduplication",
            description = "Deduplicate lists cleanly using distinct, distinctBy, and last-wins associateBy strategies.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
