package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level9ContentPart4 {

    fun buildModules25To32(): List<CourseModule> = listOf(
        module25(),
        module26(),
        module27(),
        module28(),
        module29(),
        module30(),
        module31(),
        module32(),
    )

    private fun module25(): CourseModule {
        val modId = "kt-level-09-module-25"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-211",
                moduleId = modId,
                orderIndex = 25,
                title = "FlatMap and Flatten",
                shortDescription = "Unnest nested collections cleanly (`List<List<T>> -> List<T>`) with `flatten()` and project 1-to-many expansions with `flatMap { ... }`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Collapse `Iterable<Iterable<T>>` cleanly using `flatten()`.",
                    "Replace `.map { it.items }.flatten()` with single-pass `flatMap { it.items }`.",
                    "Perform 1-to-0 / 1-to-many projections cleanly in functional pipelines.",
                ),
                introduction = """
                    Domain models are naturally hierarchical: courses contain levels, levels contain modules, modules contain lessons, and orders contain line items. Plain `map` preserves nesting (`List<List<Lesson>>`), whereas `flatMap` flattens every child collection directly into one continuous `List<Lesson>`.
                """,
                theory = """
                    **`flatten` vs `flatMap`**
                    • `nestedLists.flatten()` concatenates an `Iterable<Iterable<T>>` in order into a single `List<T>` (`O(totalElements)`).
                    • `orders.flatMap { it.items }` combines `map` + `flatten` in **one loop** without creating an intermediate `List<List<OrderItem>>`.
                    • Returning `emptyList()` from the `flatMap` lambda drops an element cleanly; returning a 3-element list expands it 1-to-3!
                """,
                definitions = listOf(
                    "flatten()" to "Merges a collection of collections (one nesting level deep) into a single flat `List<T>`.",
                    "flatMap { transform }" to "Applies a 1-to-many transform returning an `Iterable<R>` for each element and concatenates all results into `List<R>`.",
                ),
                syntax = """
                    val allTags = articles.flatMap { it.tags }.distinct()
                    val flatNumbers = listOf(listOf(1, 2), listOf(3, 4)).flatten()
                """,
                syntaxSymbols = listOf(
                    "flatten()" to "Unwraps one level of `Iterable<Iterable<T>>` -> `List<T>`.",
                    "flatMap { ... }" to "Single-pass 1-to-many expansion and flattening.",
                ),
                codeTitle = "Extracting All Lessons & Tags Across Nested Modules",
                filePath = "src/main/kotlin/level09/m25/FlatMapDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing nested hierarchy flattening and 1-to-many tokenization.",
                sourceCode = """
                    package level09.m25

                    data class CourseUnit(val title: String, val topics: List<String>)

                    fun main() {
                        val units = listOf(
                            CourseUnit("Lists", listOf("ArrayList", "Immutable List")),
                            CourseUnit("Maps", listOf("HashMap", "LinkedHashMap", "ArrayList"))
                        )

                        val allTopics = units.flatMap { it.topics }
                        val uniqueTopics = allTopics.distinct()
                        val grid = listOf(listOf(1, 2), listOf(3), listOf(4, 5))

                        println("All topics (flat): ${'$'}allTopics")
                        println("Unique topics: ${'$'}uniqueTopics")
                        println("Flattened grid: ${'$'}{grid.flatten()}")
                    }
                """,
                lineByLine = listOf(
                    "Define nested `CourseUnit` records holding lists of topic titles.",
                    "Collapse all unit topics in one pass via `units.flatMap { it.topics }`.",
                    "Deduplicate collapsed topics cleanly via `.distinct()`.",
                    "Demonstrate direct `grid.flatten()` on nested integer lists.",
                ),
                expectedOutput = """
                    All topics (flat): [ArrayList, Immutable List, HashMap, LinkedHashMap, ArrayList]
                    Unique topics: [ArrayList, Immutable List, HashMap, LinkedHashMap]
                    Flattened grid: [1, 2, 3, 4, 5]
                """,
                androidExample = """
                    // Search across all lessons inside nested course -> levels -> modules
                    val allLessons = levels.flatMap { it.modules }.flatMap { it.lessons }
                """,
                realWorldUseCase = "Flattening course -> module -> lesson hierarchies for search indexing, expanding shopping order items for warehouse picking, and splitting multi-line CSV cells.",
                commonMistakes = listOf(
                    "Writing `.map { it.children }.flatten()` instead of `.flatMap { it.children }` (creates an unnecessary outer list).",
                    "Expecting `flatten()` to recursively flatten 3+ deep arbitrary nesting—it unwraps strictly **one** nesting layer per call.",
                ),
                debuggingGuide = listOf(
                    "Got `List<List<String>>` instead of `List<String>`? You used `map { it.tags }` where `flatMap { it.tags }` was needed.",
                ),
                exerciseTitle = "Sentence Word Tokenizer",
                exercisePrompt = "Given `listOf(\"Kotlin is concise\", \"Compose is declarative\")`, use `flatMap` + `split` + `distinct` to print unique lowercase words.",
                exerciseStarterCode = """
                    fun uniqueWords(sentences: List<String>): List<String> = TODO()
                """,
                exerciseHint = "`sentences.flatMap { it.lowercase().split(\" \") }.distinct()`.",
                exerciseSolution = """
                    fun uniqueWords(sentences: List<String>): List<String> =
                        sentences.flatMap { it.lowercase().split(" ") }.filter { it.isNotBlank() }.distinct()

                    fun main() {
                        println(uniqueWords(listOf("Kotlin is concise", "Compose is declarative")))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`flatten()` collapses one nesting level (`List<List<T>>` -> `List<T>`).",
                    "`flatMap { ... }` fuses `map` + `flatten` cleanly in one pass.",
                    "Great for hierarchical domain trees (`levels.flatMap { it.modules }`).",
                ),
                references = listOf(
                    "Kotlin Docs: Flatten & FlatMap",
                ),
                topics = listOf(
                    "Single-Level Flattening" to "Converting `List<List<T>>` to `List<T>`.",
                    "1-to-Many Projections" to "Replacing `.map().flatten()` with `.flatMap()`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(\"ab\", \"c\").flatMap { it.toList() }` return?",
                        options = listOf("[[a, b], [c]]", "[a, b, c]", "[ab, c]", "Throws ClassCastException"),
                        correctIndices = setOf(1),
                        explanation = "`toList()` on a `String` returns `List<Char>`, and `flatMap` concatenates them into `[a, b, c]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How many nesting layers does a single `.flatten()` call collapse on `List<List<List<Int>>>`?",
                        options = listOf("All 3 layers down to `List<Int>`", "1 layer (`List<List<Int>>`)", "0 layers", "Throws exception"),
                        correctIndices = setOf(1),
                        explanation = "`flatten()` collapses exactly one level of nesting.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Returning `emptyList()` from a `flatMap` lambda omits that source element cleanly from the output.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Concatenating an empty list contributes zero elements.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select valid uses of `flatMap`:",
                        options = listOf(
                            "Collecting all tags across multiple blog posts",
                            "Gathering every `CourseLesson` from `levels -> modules -> lessons`",
                            "Splitting paragraphs into word tokens",
                            "Replacing `indexOf` on a single string",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "All three are 1-to-many expansions collapsed into a flat list.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why prefer `orders.flatMap { it.items }` over `orders.map { it.items }.flatten()`?",
                        options = listOf(
                            "Avoids allocating an intermediate `List<List<Item>>` container",
                            "Sorts items alphabetically",
                            "Deduplicates items automatically",
                            "Works in O(1) time",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`flatMap` appends child iterables directly into a single flat destination list.",
                    ),
                ),
                previousLessonId = "kt-lesson-210",
                nextLessonId = "kt-lesson-212",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 25,
            title = "FlatMap and Flatten",
            description = "Flatten nested hierarchies cleanly and perform 1-to-many projections with flatMap and flatten.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module26(): CourseModule {
        val modId = "kt-level-09-module-26"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-212",
                moduleId = modId,
                orderIndex = 26,
                title = "Fold and Reduce",
                shortDescription = "Accumulate custom state across collections with `fold`, `reduce`, `runningFold`, right-to-left variants, and safe `reduceOrNull`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Distinguish `fold(initial) { acc, item -> ... }` (explicit seed, works on empty) from `reduce { acc, item -> ... }` (first element is seed, throws on empty).",
                    "Use `reduceOrNull` instead of `reduce` whenever input may be empty.",
                    "Produce prefix/running intermediate steps cleanly using `runningFold` / `runningReduce`.",
                    "Compare left-to-right (`fold`) vs right-to-left (`foldRight`) argument ordering.",
                ),
                introduction = """
                    Whenever `sumOf` or `maxOf` isn't specialized enough—for example multiplying compound growth rates, applying a chain of middleware transformations, or computing running account balances—you reach for `fold` and `reduce`.
                    
                    Choosing carefully between `fold` (safe initial seed, can return any accumulator type) and `reduceOrNull` (reduces items to their own type safely) avoids empty-collection crashes.
                """,
                theory = """
                    **Key Differences: `fold` vs `reduce`**
                    1. **Initial Value**: `fold(initial)` starts `acc = initial` (so `emptyList<Int>().fold(0)` returns `0`); `reduce` starts `acc = firstElement` and throws `UnsupportedOperationException` on empty collections (`reduceOrNull` returns `null`).
                    2. **Return Type**: `fold` can accumulate into any type `R` different from element `T` (e.g., folding `List<Transaction>` into `BalanceSummary`). `reduce` requires the accumulator to stay a supertype of `T`.

                    **`runningFold` / `scan`**
                    `listOf(10, 20, -5).runningFold(100) { bal, tx -> bal + tx }` yields `[100, 110, 130, 125]`—every balance step along the ledger!

                    **Argument Order in `foldRight`**
                    Beware: `fold(acc, elem)` takes `(acc, elem)`, whereas `foldRight(elem, acc)` reverses the parameter order!
                """,
                definitions = listOf(
                    "fold(initial) { acc, elem -> ... }" to "General accumulator starting from explicit `initial` value of arbitrary type `R`.",
                    "reduceOrNull { acc, elem -> ... }" to "Empty-safe reduction starting with element 0 (`null` if empty).",
                    "runningFold / scan" to "Emits all intermediate accumulator values as a `List<R>`.",
                ),
                syntax = """
                    val product = listOf(2, 3, 4).fold(1) { acc, n -> acc * n } // 24
                    val ledger = listOf(+50, -20, +15).runningFold(100) { bal, delta -> bal + delta }
                """,
                syntaxSymbols = listOf(
                    "fold(init) { acc, x -> ... }" to "Starts with `init`, safe on empty collections, flexible accumulator type.",
                    "reduceOrNull { acc, x -> ... }" to "No seed needed; returns `null` safely if empty.",
                    "runningFold(init)" to "Produces running timeline of intermediate accumulated states.",
                ),
                codeTitle = "Account Ledger Running Balance & String Folding",
                filePath = "src/main/kotlin/level09/m26/FoldReduceDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing `fold`, `reduceOrNull`, and `runningFold`.",
                sourceCode = """
                    package level09.m26

                    data class LedgerDelta(val label: String, val cents: Long)

                    fun main() {
                        val deltas = listOf(
                            LedgerDelta("Deposit", 5_000L),
                            LedgerDelta("Coffee", -450L),
                            LedgerDelta("Refund", 1_200L)
                        )

                        val finalBalance = deltas.fold(10_000L) { balance, tx -> balance + tx.cents }
                        val timeline = deltas.runningFold(10_000L) { balance, tx -> balance + tx.cents }

                        val maxDrop = deltas.map { it.cents }.reduceOrNull { a, b -> minOf(a, b) }
                        val emptyReduce = emptyList<Long>().reduceOrNull { a, b -> a + b }

                        println("Final balance: ${'$'}finalBalance c")
                        println("Running ledger: ${'$'}timeline")
                        println("Worst single delta: ${'$'}maxDrop, Empty reduceOrNull: ${'$'}emptyReduce")
                    }
                """,
                lineByLine = listOf(
                    "Fold `deltas` starting from `10_000L` opening balance (`Long` differs from `LedgerDelta`!).",
                    "Trace intermediate running balances with `runningFold(10_000L)`.",
                    "Compute minimum delta safely with `reduceOrNull` and verify empty lists return `null` instead of crashing.",
                ),
                expectedOutput = """
                    Final balance: 15750 c
                    Running ledger: [10000, 15000, 14550, 15750]
                    Worst single delta: -450, Empty reduceOrNull: null
                """,
                androidExample = """
                    // Compose a chain of State modifiers or compute cumulative chart points via runningFold
                    val cumulativePoints = dailyValues.runningFold(0f) { total, v -> total + v }
                """,
                realWorldUseCase = "Bank ledger timelines (`runningFold`), applying sequential rule discounts, and building hierarchical UI paths via `fold`.",
                commonMistakes = listOf(
                    "Calling `.reduce { ... }` on dynamic/API lists that might be empty -> throws `UnsupportedOperationException: Empty collection can't be reduced`!",
                    "Using `.fold(...)` when simpler stdlib `.sumOf { ... }` or `.joinToString()` communicates intent way better.",
                ),
                debuggingGuide = listOf(
                    "`UnsupportedOperationException: Empty collection can't be reduced`? Switch to `reduceOrNull` or `fold(defaultValue)`.",
                ),
                exerciseTitle = "Compose Discount Rules with Fold",
                exercisePrompt = "Given `discounts = listOf(100, 250, 50)` and `startPrice = 1000`, compute final non-negative price via `fold` clamping each step at `>= 0` (`(acc - d).coerceAtLeast(0)`).",
                exerciseStarterCode = """
                    fun applyDiscounts(startPrice: Int, discounts: List<Int>): Int = TODO()
                """,
                exerciseHint = "Return `discounts.fold(startPrice) { price, d -> (price - d).coerceAtLeast(0) }`.",
                exerciseSolution = """
                    fun applyDiscounts(startPrice: Int, discounts: List<Int>): Int =
                        discounts.fold(startPrice) { price, d -> (price - d).coerceAtLeast(0) }

                    fun main() {
                        println(applyDiscounts(1000, listOf(100, 250, 50)))
                        println(applyDiscounts(200, listOf(100, 250)))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`fold` takes an explicit initial seed (safe on empty lists) and supports any accumulator type.",
                    "`reduce` starts from element 0—prefer `reduceOrNull` whenever input could be empty.",
                    "`runningFold` emits every intermediate accumulated value cleanly.",
                ),
                references = listOf(
                    "Kotlin Docs: Fold and Reduce (kotlinlang.org/docs/collection-aggregate.html#fold-and-reduce)",
                ),
                topics = listOf(
                    "Fold vs Reduce Safety" to "Initial seed handling and empty-collection behavior.",
                    "Running Accumulators" to "Tracking step-by-step state timelines via `runningFold`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens when `emptyList<Int>().reduce { acc, x -> acc + x }` executes?",
                        options = listOf("Returns 0", "Returns null", "Throws UnsupportedOperationException", "Returns emptyList"),
                        correctIndices = setOf(2),
                        explanation = "`reduce` requires at least one element; use `reduceOrNull` or `fold(0)` for empty lists.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(1, 2, 3).runningFold(10) { acc, n -> acc + n }` return?",
                        options = listOf("[11, 13, 16]", "[10, 11, 13, 16]", "[1, 3, 6]", "16"),
                        correctIndices = setOf(1),
                        explanation = "`runningFold` includes the initial seed `10` followed by each step: `[10, 11, 13, 16]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `fold` can accumulate `List<Order>` into a `Map<String, Int>` (a different type than `Order`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `fold` introduces an independent type parameter `R` for the accumulator.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which operations handle empty collections without throwing exceptions?",
                        options = listOf("fold(0) { a, b -> a + b }", "reduceOrNull { a, b -> a + b }", "sumOf { it }", "reduce { a, b -> a + b }"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`reduce` throws on empty collections; the other three handle empty collections safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `foldRight(0) { element, acc -> ... }`, why is `acc` the second parameter instead of the first?",
                        options = listOf(
                            "Right-associative convention puts element on the left of `acc` (`elem + acc`)",
                            "Kotlin randomized parameter order",
                            "`foldRight` has no `acc` parameter",
                            "It requires `MutableList`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`foldRight` mirrors right-associative folding order `(elem, acc)`.",
                    ),
                ),
                previousLessonId = "kt-lesson-211",
                nextLessonId = "kt-lesson-213",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 26,
            title = "Fold and Reduce",
            description = "Accumulate custom state safely using fold, reduceOrNull, and runningFold timelines.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module27(): CourseModule {
        val modId = "kt-level-09-module-27"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-213",
                moduleId = modId,
                orderIndex = 27,
                title = "Collection Pipelines",
                shortDescription = "Design clean, readable multi-stage data pipelines (`filter` -> `map` -> `sorted` -> `take`), understand intermediate allocation costs, and order filters early.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Structure multi-stage transformations as clean top-to-bottom collection pipelines.",
                    "Minimize work and memory by placing `filter` before `map` and `sorted`.",
                    "Recognize when an eager `Iterable` pipeline creates too many intermediate lists and becomes a candidate for `Sequence` or `onEach` debugging.",
                ),
                introduction = """
                    One of Kotlin's best strengths is replacing nested loops and temporary flags with clean linear pipelines:
                    ```kotlin
                    records
                        .filter { it.isActive }
                        .sortedByDescending { it.score }
                        .take(5)
                        .map { it.name }
                    ```
                    Every step reads top-to-bottom like an architectural blueprint. Ordering stages thoughtfully keeps both code clarity and runtime efficiency sharp.
                """,
                theory = """
                    **Three Golden Pipeline Ordering Rules**
                    1. **`filter` first**: Shrink the dataset *before* calling expensive `.map` projections or `O(n log n)` `.sortedBy`!
                    2. **`take` / `firstOrNull` limits**: If you only need the top item, use `maxByOrNull` (`O(n)`) instead of `sortedByDescending().firstOrNull()` (`O(n log n)`).
                    3. **Observe without breaking chains**: Use `onEach { println(it) }` instead of `forEach` mid-pipeline—`onEach` returns the receiver collection so chaining continues smoothly!

                    **Understanding Intermediate Lists**
                    Each stage on a regular `List` (`filter`, `map`, `sortedBy`, `take`) runs **eagerly** across the whole current list and allocates a fresh `ArrayList` passed to the next stage. Fine for `< 1,000` items; for multi-step large streams we switch to `asSequence()` (next module!).
                """,
                definitions = listOf(
                    "Collection Pipeline" to "Chained sequence of pure collection operators where each stage feeds the next.",
                    "onEach" to "Pipeline inspection operator running a side-effect action per element while returning the collection for further chaining.",
                ),
                syntax = """
                    val topTitles = catalog
                        .filter { it.published }
                        .sortedByDescending { it.views }
                        .take(3)
                        .map { it.title }
                """,
                syntaxSymbols = listOf(
                    "filter -> sort -> take -> map" to "Preferred eager pipeline order minimizing transformed/sorted volume.",
                    "onEach { ... }" to "Non-terminal side-effect tap inside a pipeline.",
                ),
                codeTitle = "Optimizing Pipeline Stage Order & onEach Diagnostics",
                filePath = "src/main/kotlin/level09/m27/PipelineOrderingDemo.kt",
                projectSetupNotes = "Pure Kotlin file comparing pipeline stage ordering and `onEach` tracing.",
                sourceCode = """
                    package level09.m27

                    data class VideoMetric(val title: String, val published: Boolean, val views: Int)

                    fun main() {
                        val videos = listOf(
                            VideoMetric("Draft Intro", published = false, views = 9_999),
                            VideoMetric("Coroutines", published = true, views = 4_200),
                            VideoMetric("Collections", published = true, views = 8_500),
                            VideoMetric("Null Safety", published = true, views = 6_100)
                        )

                        val top2Titles = videos
                            .filter { it.published }                    // shrink first!
                            .sortedByDescending { it.views }            // sort fewer items
                            .take(2)                                    // keep top 2
                            .onEach { println("Selected: ${'$'}{it.title} (${'$'}{it.views})") }
                            .map { it.title }                           // format only 2 strings

                        println("Top 2 titles: ${'$'}top2Titles")
                    }
                """,
                lineByLine = listOf(
                    "Put `.filter { it.published }` first so unpublished drafts never enter sorting or formatting.",
                    "Sort only the filtered subset descending by views.",
                    "Slice `.take(2)` before formatting strings via `.map { it.title }`, inspecting survivors cleanly via `.onEach`.",
                ),
                expectedOutput = """
                    Selected: Collections (8500)
                    Selected: Null Safety (6100)
                    Top 2 titles: [Collections, Null Safety]
                """,
                androidExample = """
                    // Search pipeline formatting visible lessons cleanly for StateFlow UI consumption
                    val results = allLessons
                        .filter { it.title.contains(query, ignoreCase = true) }
                        .take(20)
                        .map { it.toSearchHit() }
                """,
                realWorldUseCase = "Dashboard top-N leaderboards, search autocomplete filtering before rendering rows, and ETL log cleanup chains.",
                commonMistakes = listOf(
                    "Mapping heavy UI strings across 5,000 items *before* `.filter` and `.take(10)` discards 4,990 of them.",
                    "Sorting 10,000 items just to grab the single maximum (`sortedByDescending().first()`) instead of linear `maxByOrNull`.",
                ),
                debuggingGuide = listOf(
                    "Pipeline returning unexpected empty output? Insert `.onEach { println(\"step1: ${'$'}it\") }` after each operator to pinpoint which stage dropped your items.",
                ),
                exerciseTitle = "Reorder an Inefficient Pipeline",
                exercisePrompt = "Optimize `logs.map { it.uppercase() }.filter { it.startsWith(\"ERR\") }.take(3)` so filtering happens before uppercasing and `take(3)` limits transformed strings.",
                exerciseStarterCode = """
                    fun topErrors(logs: List<String>): List<String> =
                        logs.map { it.uppercase() }.filter { it.startsWith("ERR") }.take(3)
                """,
                exerciseHint = "Check `it.startsWith(\"ERR\", ignoreCase = true)` in `filter` first, then `take(3)`, then `map { it.uppercase() }`.",
                exerciseSolution = """
                    fun topErrors(logs: List<String>): List<String> =
                        logs.filter { it.startsWith("ERR", ignoreCase = true) }
                            .take(3)
                            .map { it.uppercase() }

                    fun main() {
                        println(topErrors(listOf("info: ok", "err: db", "ERR: net", "err: io", "err: extra")))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Place `filter` early to reduce elements entering `sortedBy` and `map`.",
                    "Place `take` before expensive display transformations (`map`).",
                    "Use `onEach` to debug pipeline stages without breaking method chaining.",
                ),
                references = listOf(
                    "Kotlin Docs: Collection Operations Overview",
                ),
                topics = listOf(
                    "Stage Ordering" to "Filtering and slicing before sorting and mapping.",
                    "Linear vs O(n log n) Shortcuts" to "Preferring `maxByOrNull` over `sortedByDescending().firstOrNull()`.",
                    "Pipeline Tracing" to "Using `onEach` cleanly mid-chain.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which stage order performs the *least* formatting work across 10,000 items when only 5 matching rows are displayed?",
                        options = listOf(
                            "map -> filter -> take(5)",
                            "filter -> take(5) -> map",
                            "sortedBy -> map -> filter -> take(5)",
                            "take(5) -> filter -> map",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Filtering first and slicing `.take(5)` ensures `.map` formats at most 5 surviving items (note: `take(5)` *before* `filter` would inspect only the first 5 raw items, changing semantics!).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How does `onEach` differ from `forEach` in a collection pipeline?",
                        options = listOf(
                            "`onEach` returns the collection so chaining can continue; `forEach` returns `Unit`",
                            "`onEach` runs lazily on `List`",
                            "`forEach` sorts elements",
                            "`onEach` modifies elements in place",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`onEach` is an intermediate pass-through hook returning `this`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `items.sortedByDescending { it.score }.firstOrNull()` does `O(n log n)` work even though only the single highest element is needed.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Use `items.maxByOrNull { it.score }` for `O(n)` linear max search with zero list allocation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all true statements about eager `Iterable` pipelines (`list.filter{}.map{}`):",
                        options = listOf(
                            "Each intermediate step completes over all elements before the next step begins",
                            "Intermediate lists are allocated at each `filter` / `map` call",
                            "For 10 elements, eager `Iterable` is often slightly faster than wrapping in a `Sequence`",
                            "Eager `List` pipelines short-circuit `.map` automatically before `.first()`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Eager `List.map` transforms ALL items even if chained into `.first()` afterward (`Sequence` short-circuits).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why shouldn't `.take(5)` be moved *before* `.filter { it.published }`?",
                        options = listOf(
                            "It changes meaning: unpublished items in the first 5 would leave fewer than 5 published items",
                            "Compile error on `List`",
                            "`take` only works after `map`",
                            "It sorts in reverse",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Moving `take` before `filter` changes the algorithm's output whenever any of the first 5 items fail the filter.",
                    ),
                ),
                previousLessonId = "kt-lesson-212",
                nextLessonId = "kt-lesson-214",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 27,
            title = "Collection Pipelines",
            description = "Design fast, readable filter-map-sort-take pipelines and inspect stages cleanly with onEach.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module28(): CourseModule {
        val modId = "kt-level-09-module-28"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-214",
                moduleId = modId,
                orderIndex = 28,
                title = "Sequences",
                shortDescription = "Build demand-driven lazy pipelines with `Sequence<T>`, `asSequence()`, `sequenceOf()`, `generateSequence()`, and `sequence { yield(...) }`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Convert existing collections to lazy pipelines via `.asSequence()` and terminate with `.toList()`, `.firstOrNull()`, or `.sum()`.",
                    "Generate infinite/bounded streams dynamically using `generateSequence(seed) { next }` and coroutine-style `sequence { yield(...) }`.",
                    "Understand intermediate (stateless/stateful) vs terminal operations on `Sequence<T>`.",
                    "Prevent empty-sequence bugs caused by forgetting a terminal operation.",
                ),
                introduction = """
                    A `List` stores materialized data in memory. A **`Sequence<T>`** represents a *recipe* of elements produced one by one on demand.
                    
                    Because `Sequence` pulls elements item-by-item vertically through every step rather than creating intermediate lists horizontally at every operator, multi-step transforms over large inputs—or infinite generators like Fibonacci numbers and retry backoffs—run cleanly with zero wasted work.
                """,
                theory = """
                    **Intermediate vs Terminal Operations**
                    • **Intermediate** (`filter`, `map`, `take`, `drop`, `distinct`): Return another `Sequence<T>` instantly and execute **zero work** until a terminal operation consumes items!
                    • **Terminal** (`toList`, `firstOrNull`, `count`, `sum`, `forEach`, `any`): Actually pull elements through the chain and produce a final result.

                    **Generators**
                    • `generateSequence(1) { it * 2 }`: Creates an infinite geometric progression (`1, 2, 4, 8, ...`). Returning `null` terminates the sequence cleanly!
                    • `sequence { yield(x); yieldAll(more) }`: Kotlin's lightweight suspension-driven generator letting you write normal `while`/`if` loops yielding lazily on demand.
                """,
                definitions = listOf(
                    "Sequence<T>" to "Lazy pull-based stream evaluated element-by-element only when consumed by a terminal operation.",
                    "Terminal Operation" to "Sequence consumer (`toList`, `first`, `any`, `sum`) triggering actual computation.",
                    "generateSequence" to "Stdlib factory generating elements iteratively from an initial seed until `null`.",
                ),
                syntax = """
                    val firstFiveSquares = generateSequence(1) { it + 1 }
                        .map { it * it }
                        .take(5)
                        .toList() // [1, 4, 9, 16, 25]
                """,
                syntaxSymbols = listOf(
                    "asSequence()" to "Adapts an `Iterable` cleanly without copying into lazy evaluation.",
                    "generateSequence(seed) { nextOrNull }" to "Iterative lazy generator; stop by returning `null`.",
                    "sequence { yield(v) }" to "Coroutines-powered custom lazy sequence block.",
                ),
                codeTitle = "Infinite Fibonacci & Exponential Backoff Using Sequences",
                filePath = "src/main/kotlin/level09/m28/SequencesDemo.kt",
                projectSetupNotes = "Pure Kotlin file illustrating `generateSequence`, `sequence { yield }`, and `asSequence()`.",
                sourceCode = """
                    package level09.m28

                    fun fibonacciSequence(): Sequence<Long> = sequence {
                        var a = 0L
                        var b = 1L
                        while (true) {
                            yield(a)
                            val next = a + b
                            a = b
                            b = next
                        }
                    }

                    fun main() {
                        val first8Fib = fibonacciSequence().take(8).toList()
                        val backoffsMs = generateSequence(200L) { prev ->
                            val next = prev * 2
                            if (next <= 3_200L) next else null
                        }.toList()

                        val firstEvenUpper = listOf("alpha", "beta", "gamma", "delta")
                            .asSequence()
                            .filter { it.length % 2 == 0 }
                            .map { it.uppercase() }
                            .firstOrNull()

                        println("First 8 Fibonacci: ${'$'}first8Fib")
                        println("Retry backoffs (ms): ${'$'}backoffsMs")
                        println("First even-length upper: ${'$'}firstEvenUpper")
                    }
                """,
                lineByLine = listOf(
                    "Write an infinite Fibonacci generator cleanly inside `sequence { ... }` using `yield(a)`—only requested elements ever execute!",
                    "Slice the first 8 values and materialize via terminal `.toList()`.",
                    "Use `generateSequence` returning `null` above `3_200L` to bound exponential retry delays cleanly.",
                    "Chain `asSequence().filter{}.map{}.firstOrNull()` so `\"gamma\"` and `\"delta\"` aren't even touched once `\"beta\"` matches!",
                ),
                expectedOutput = """
                    First 8 Fibonacci: [0, 1, 1, 2, 3, 5, 8, 13]
                    Retry backoffs (ms): [200, 400, 800, 1600, 3200]
                    First even-length upper: BETA
                """,
                androidExample = """
                    // Lazy paging / file line scanning without loading entire file into Lists
                    lines.asSequence().filter { it.startsWith("ERROR") }.take(10).toList()
                """,
                realWorldUseCase = "Streaming million-line log files via `BufferedReader.lineSequence()`, exponential retry delay streams, and early-terminating search pipelines.",
                commonMistakes = listOf(
                    "Forgetting the terminal call (`.toList()` or `.forEach`), so `seq.map { log(it) }` silently does *nothing*!",
                    "Calling `.take(n)` *after* `generateSequence` is omitted -> infinite loop until OOM or timeout!",
                    "Assuming `Sequence.sorted()` is lazy without memory—sorting inherently must buffer all elements before yielding the first sorted item.",
                ),
                debuggingGuide = listOf(
                    "Code inside `seq.map { ... }` never ran? Add a terminal operation (`.toList()`, `.firstOrNull()`, `.count()`, `.forEach`) at the end.",
                ),
                exerciseTitle = "Power-of-Two Stream Under Limit",
                exercisePrompt = "Use `generateSequence(1) { it * 2 }` + `.takeWhile { it < 100 }.toList()` to generate `[1, 2, 4, 8, 16, 32, 64]`.",
                exerciseStarterCode = """
                    fun powersBelow(limit: Int): List<Int> = TODO()
                """,
                exerciseHint = "Remember `.takeWhile { it < limit }` stops lazily without needing `if` inside `generateSequence`!",
                exerciseSolution = """
                    fun powersBelow(limit: Int): List<Int> =
                        generateSequence(1) { it * 2 }
                            .takeWhile { it < limit }
                            .toList()

                    fun main() {
                        println(powersBelow(100))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`Sequence<T>` runs intermediate operators lazily only when a terminal operation consumes elements.",
                    "`generateSequence` and `sequence { yield(...) }` model bounded or infinite streams effortlessly.",
                    "Always terminate sequences with `.toList()`, `.firstOrNull()`, `.sum()`, etc.",
                ),
                references = listOf(
                    "Kotlin Docs: Sequences (kotlinlang.org/docs/sequences.html)",
                ),
                topics = listOf(
                    "Demand-Driven Streams" to "Intermediate lazy builders vs terminal execution.",
                    "Sequence Generators" to "`generateSequence` and `sequence { yield(...) }`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints when running `var ran = false; listOf(1, 2).asSequence().map { ran = true; it }; println(ran)`?",
                        options = listOf("true", "false", "1", "Throws IllegalStateException"),
                        correctIndices = setOf(1),
                        explanation = "`map` on a `Sequence` is intermediate and lazy; without a terminal call, `ran` remains `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you signal completion from inside `generateSequence(seed) { next -> ... }`?",
                        options = listOf("Return `null`", "Call `break`", "Return `Unit`", "Throw `StopIteration`"),
                        correctIndices = setOf(0),
                        explanation = "Returning `null` from the generator lambda terminates the `Sequence` cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `fibonacciSequence().take(5).toList()` loops infinitely because `while (true)` is inside `sequence { ... }`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `yield(a)` suspends after each number until `.take(5)` stops pulling after 5 pulls.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which operations are **terminal** on a `Sequence<Int>` (trigger evaluation)?",
                        options = listOf("toList()", "firstOrNull()", "sum()", "filter { it > 0 }"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`filter` returns a new lazy `Sequence<Int>`; the other three consume elements.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When searching 10,000 items with `.asSequence().filter { ... }.map { heavy(it) }.firstOrNull()`, how many times does `heavy(it)` run if item #3 matches the filter?",
                        options = listOf("10,000 times", "1 time (only for item #3)", "3 times", "0 times"),
                        correctIndices = setOf(1),
                        explanation = "`Sequence` evaluates item-by-item vertically, so `heavy` runs only once on the first matching item!",
                    ),
                ),
                previousLessonId = "kt-lesson-213",
                nextLessonId = "kt-lesson-215",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 28,
            title = "Sequences",
            description = "Master lazy demand-driven Sequence pipelines, terminal triggers, and generateSequence / yield generators.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module29(): CourseModule {
        val modId = "kt-level-09-module-29"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-215",
                moduleId = modId,
                orderIndex = 29,
                title = "Lazy vs Eager Evaluation",
                shortDescription = "Compare horizontal eager (`Iterable`) vs vertical lazy (`Sequence`) evaluation order, benchmark trade-offs, and know when NOT to use `Sequence`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Trace exact step-by-step evaluation order: eager (stage-by-stage horizontal) vs lazy (element-by-element vertical).",
                    "Identify scenarios where `Sequence` wins decisively (large datasets, 3+ steps, `first()`/`take()` early exit).",
                    "Identify scenarios where eager `Iterable` is *faster* (tiny lists `< 50` items, single `.map` step, or operations requiring full buffering like `sorted()`).",
                ),
                introduction = """
                    A frequent over-optimization mistake in Kotlin is slapping `.asSequence()` onto every 5-element list. Lazy evaluation isn't universally faster—every `Sequence` stage wraps the previous iterator in a decorator object, adding per-element virtual call overhead.
                    
                    Knowing *exactly* when `Iterable` wins vs when `Sequence` saves orders of magnitude in memory and time is the mark of a seasoned Kotlin engineer.
                """,
                theory = """
                    **Horizontal (Eager) vs Vertical (Lazy) Execution Order**
                    Suppose `items = listOf(1, 2, 3, 4)` runs `.filter { it % 2 == 0 }.map { it * 10 }.first()`:
                    • **Eager `Iterable`**: `filter(1), filter(2), filter(3), filter(4)` -> allocates `[2, 4]` -> `map(2), map(4)` -> allocates `[20, 40]` -> `first()` returns `20`. (**6 predicate/map calls, 2 temp lists**!)
                    • **Lazy `Sequence`**: `filter(1)` (false) -> `filter(2)` (true) -> `map(2)=20` -> `first()` returns `20` immediately! Elements `3` and `4` are **never evaluated** (**3 calls total, 0 temp lists**!).

                    **Decision Rule of Thumb**
                    • **Keep Eager `List`**: Small collections (`<= 100` items), single-step transforms (`items.map { ... }`), or operations like `sorted()` / `reversed()` that materialize everything anyway.
                    • **Switch to `asSequence()`**: Multi-step pipelines over large collections (`> 1,000` items), or pipelines terminating early with `.firstOrNull()`, `.any()`, or `.take(k)`.
                """,
                definitions = listOf(
                    "Eager (Horizontal) Evaluation" to "Completes each operator across every element of the current collection before passing a newly allocated list to the next operator.",
                    "Lazy (Vertical) Evaluation" to "Threads one element completely through all stateless operators before requesting the next element.",
                ),
                syntax = """
                    // Eager wins (short list, 1 op):
                    val names = smallList.map { it.name }

                    // Sequence wins (large list + multi-step + early exit):
                    val match = hugeList.asSequence()
                        .filter { it.active }
                        .map { parseHeavy(it) }
                        .firstOrNull { it.valid }
                """,
                syntaxSymbols = listOf(
                    "Eager Iterable" to "Best for short lists and single-stage mappings.",
                    "Lazy Sequence" to "Best for large multi-stage chains or `first`/`take`/`any` early exits.",
                ),
                codeTitle = "Observing Eager vs Lazy Execution Trace Side-by-Side",
                filePath = "src/main/kotlin/level09/m29/LazyVsEagerTrace.kt",
                projectSetupNotes = "Pure Kotlin file printing exact operation trace for Eager Iterable vs Lazy Sequence.",
                sourceCode = """
                    package level09.m29

                    fun main() {
                        val nums = listOf(1, 2, 3, 4)

                        println("--- Eager Iterable ---")
                        val eagerRes = nums
                            .filter { println("  filter(${'$'}it)"); it % 2 == 1 }
                            .map { println("  map(${'$'}it)"); it * 10 }
                            .first()
                        println("Eager result = ${'$'}eagerRes")

                        println("--- Lazy Sequence ---")
                        val lazyRes = nums.asSequence()
                            .filter { println("  filter(${'$'}it)"); it % 2 == 1 }
                            .map { println("  map(${'$'}it)"); it * 10 }
                            .first()
                        println("Lazy result = ${'$'}lazyRes")
                    }
                """,
                lineByLine = listOf(
                    "Run `filter -> map -> first` eagerly on `[1, 2, 3, 4]`, logging every lambda invocation.",
                    "Notice eager runs ALL 4 filters and BOTH maps before `.first()` discards `30`.",
                    "Run the identical chain with `.asSequence()`: `filter(1)` passes -> `map(1)` yields `10` -> `.first()` halts immediately before `2, 3, 4` are ever seen!",
                ),
                expectedOutput = """
                    --- Eager Iterable ---
                      filter(1)
                      filter(2)
                      filter(3)
                      filter(4)
                      map(1)
                      map(3)
                    Eager result = 10
                    --- Lazy Sequence ---
                      filter(1)
                      map(1)
                    Lazy result = 10
                """,
                androidExample = """
                    // Avoid wrapping small 5-item Compose tab lists in .asSequence()—eager List is cleaner & faster!
                """,
                realWorldUseCase = "Choosing `Sequence` for scanning 100k telemetry records to find the first anomaly, while keeping eager `List` for rendering 12 UI cards.",
                commonMistakes = listOf(
                    "Wrapping `.asSequence().sortedBy { ... }.toList()` expecting zero buffering—`sortedBy` must consume all elements internally to sort them.",
                    "Using `.asSequence()` on single `.map { ... }` over 20 items -> slower than `List.map` which pre-allocates exact size `ArrayList(collectionSizeOrDefault)`!",
                ),
                debuggingGuide = listOf(
                    "Single `Sequence` iterated twice failed (`IllegalStateException: This sequence can be consumed only once`)? Sequences generated from `constrainOnce()` (like `InputStream` readers) allow one pass—call `.toList()` if multiple passes are needed.",
                ),
                exerciseTitle = "Trace Predicate Calls",
                exercisePrompt = "Given `listOf(10, 20, 30, 40)` running `.filter { it >= 20 }.map { it + 1 }.first()`, predict how many total `filter` + `map` calls run under Eager vs Sequence.",
                exerciseStarterCode = """
                    fun countCalls(): Pair<Int, Int> {
                        // Return Pair(eagerTotalCalls, lazyTotalCalls)
                        return 0 to 0
                    }
                """,
                exerciseHint = "Eager: 4 filters + 3 maps (`20, 30, 40`) = 7; Lazy: `filter(10)` (false), `filter(20)` (true), `map(20)` = 3.",
                exerciseSolution = """
                    fun countCalls(): Pair<Int, Int> {
                        val nums = listOf(10, 20, 30, 40)
                        var eager = 0
                        nums.filter { eager++; it >= 20 }.map { eager++; it + 1 }.first()
                        var lazy = 0
                        nums.asSequence().filter { lazy++; it >= 20 }.map { lazy++; it + 1 }.first()
                        return eager to lazy
                    }

                    fun main() {
                        println(countCalls())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Eager `Iterable` evaluates stage-by-stage horizontally; lazy `Sequence` evaluates item-by-item vertically.",
                    "Use `Sequence` for large multi-stage chains or early termination (`first`, `take`, `any`).",
                    "Keep eager `List` for small collections or single-step maps where exact pre-sizing wins.",
                ),
                references = listOf(
                    "Kotlin Docs: Sequences — Processing Order & Performance",
                ),
                topics = listOf(
                    "Horizontal vs Vertical Trace" to "Predicting exact lambda call sequences.",
                    "Performance Trade-Offs" to "Wrapper overhead vs intermediate list allocation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "On `listOf(1, 2, 3, 4).asSequence().filter { it % 2 == 1 }.map { it * 10 }.first()`, which elements actually reach `.map`?",
                        options = listOf("[1, 3]", "[1]", "[1, 2, 3, 4]", "None"),
                        correctIndices = setOf(1),
                        explanation = "Lazy evaluation pulls element `1`, passes `filter`, maps `1 -> 10`, and `.first()` terminates immediately.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When is eager `List.map` usually *better* than `List.asSequence().map{}.toList()`?",
                        options = listOf(
                            "Single transformation step over a small/medium list (known output size)",
                            "Searching 1,000,000 items for the first match after 4 filters",
                            "Generating an infinite stream",
                            "Reading lines lazily from a 2 GB file",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`Iterable.map` pre-allocates exact capacity in one loop with zero `Sequence` wrapper objects.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Adding `.asSequence()` makes `.sorted()` avoid allocating an internal buffer.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Sorting requires knowing all elements before emitting the smallest, so `Sequence.sorted()` buffers elements internally.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all cases where `Sequence` shines clearly over eager `List`:",
                        options = listOf(
                            "3+ chained `filter`/`map` transformations on 50,000 objects",
                            "Finding the first valid converted element (`firstOrNull`)",
                            "Lazy file/line streaming (`BufferedReader.lineSequence()`)",
                            "Calling `.map { it.id }` on a 4-item toolbar list",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Small single-step lists benefit from eager `List` simplicity and pre-sizing.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `.asSequence().take(5)` run orders of magnitude faster than eager `.filter{}.map{}.take(5)` on 100,000 items?",
                        options = listOf(
                            "Processing stops completely as soon as 5 surviving items reach `take(5)`",
                            "`Sequence` automatically runs on multiple background CPU threads",
                            "`Sequence` deletes the source list",
                            "`take(5)` uses binary search",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Lazy vertical evaluation short-circuits after emitting the 5th item (sequences are single-threaded unless parallelized explicitly).",
                    ),
                ),
                previousLessonId = "kt-lesson-214",
                nextLessonId = "kt-lesson-216",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 29,
            title = "Lazy vs Eager Evaluation",
            description = "Compare horizontal eager vs vertical lazy evaluation traces and choose Sequence vs Iterable wisely.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module30(): CourseModule {
        val modId = "kt-level-09-module-30"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-216",
                moduleId = modId,
                orderIndex = 30,
                title = "Custom Iterators",
                shortDescription = "Make any custom container work seamlessly with Kotlin `for` loops, `.map()`, and `.filter()` by implementing `Iterable<T>` and `Iterator<T>`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Implement `Iterable<T>` and a custom `Iterator<T>` state machine (`hasNext()`, `next()`).",
                    "Respect the `Iterator` contract: idempotent `hasNext()` and `NoSuchElementException` when exhausted.",
                    "Snap a snapshot or fail cleanly on stale state, and inherit 100+ Kotlin extensions (`map`, `filter`, `sumOf`) automatically!",
                ),
                introduction = """
                    Whenever you design a custom container—a ring buffer, paginated deck, matrix grid, or custom binary tree—implementing `Iterable<T>` instantly unlocks `for (item in myContainer)` AND every Kotlin extension (`map`, `filter`, `toList`, `any`) for free!
                """,
                theory = """
                    **Two Rules Every Custom `Iterator<T>` Must Obey**
                    1. **`hasNext()` MUST be pure (idempotent)**: Calling `hasNext()` three times in a row without calling `next()` must return the exact same boolean and *never* advance the cursor!
                    2. **`next()` MUST throw `NoSuchElementException`** when `!hasNext()`. Never return `null` or crash with `IndexOutOfBoundsException` when exhausted.

                    **Supporting Multiple Independent Traversals**
                    Always instantiate a *fresh* `Iterator<T>` inside `override fun iterator(): Iterator<T>`. Never return `this` with mutable cursor state on the container itself—otherwise nested `for (a in box) for (b in box)` loops corrupt each other!
                """,
                definitions = listOf(
                    "Idempotent hasNext()" to "Guarantee that calling `hasNext()` repeatedly inspects remaining availability without mutating cursor position.",
                    "Custom Iterable<T>" to "User-defined class implementing `operator fun iterator(): Iterator<T>`, unlocking Kotlin loops and collection extensions.",
                ),
                syntax = """
                    class Deck(private val cards: List<String>) : Iterable<String> {
                        override fun iterator(): Iterator<String> = object : Iterator<String> {
                            private var idx = 0
                            override fun hasNext(): Boolean = idx < cards.size
                            override fun next(): String {
                                if (!hasNext()) throw NoSuchElementException("End of deck")
                                return cards[idx++]
                            }
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "override fun iterator(): Iterator<T>" to "Returns a fresh independent traversal cursor each time a loop starts.",
                    "NoSuchElementException" to "Standard exception required when `next()` is called past the end.",
                ),
                codeTitle = "Iterable Circular Ring Buffer With Custom Iterator",
                filePath = "src/main/kotlin/level09/m30/CustomIteratorDemo.kt",
                projectSetupNotes = "Pure Kotlin file implementing a fixed-capacity RingBuffer supporting `for` loops and stdlib `.map`/`.filter`.",
                sourceCode = """
                    package level09.m30

                    class FixedRingBuffer<T>(private val capacity: Int) : Iterable<T> {
                        private val buffer = arrayOfNulls<Any?>(capacity)
                        private var head = 0
                        private var count = 0

                        fun push(item: T) {
                            val tail = (head + count) % capacity
                            buffer[tail] = item
                            if (count < capacity) {
                                count++
                            } else {
                                head = (head + 1) % capacity // overwrite oldest
                            }
                        }

                        override fun iterator(): Iterator<T> = object : Iterator<T> {
                            private var step = 0
                            override fun hasNext(): Boolean = step < count
                            override fun next(): T {
                                if (!hasNext()) throw NoSuchElementException("RingBuffer exhausted")
                                @Suppress("UNCHECKED_CAST")
                                val value = buffer[(head + step) % capacity] as T
                                step++
                                return value
                            }
                        }
                    }

                    fun main() {
                        val ring = FixedRingBuffer<String>(3)
                        listOf("log-1", "log-2", "log-3", "log-4").forEach { ring.push(it) }

                        println("Iterating ring buffer:")
                        for (entry in ring) println("  -> ${'$'}entry")

                        // Unlocks Kotlin collection operators automatically!
                        println("Mapped uppercase: ${'$'}{ring.map { it.uppercase() }}")
                    }
                """,
                lineByLine = listOf(
                    "Store elements inside a fixed-capacity circular array with `head` and `count` tracking.",
                    "When `count == capacity`, pushing wraps modulo `capacity` and advances `head` to overwrite the oldest slot in `O(1)`.",
                    "Implement `override fun iterator()` returning a fresh anonymous `Iterator<T>` holding local `step = 0`.",
                    "Notice both `for (entry in ring)` AND `ring.map { ... }` work seamlessly because `ring` implements `Iterable<String>`!",
                ),
                expectedOutput = """
                    Iterating ring buffer:
                      -> log-2
                      -> log-3
                      -> log-4
                    Mapped uppercase: [LOG-2, LOG-3, LOG-4]
                """,
                androidExample = """
                    // Sliding telemetry ring buffer exposed as Iterable for lightweight Compose/Chart sampling
                    val points = telemetryRing.map { it.value }
                """,
                realWorldUseCase = "Fixed-size crash log ring buffers, paged cursor iterators, and custom binary tree in-order traversals.",
                commonMistakes = listOf(
                    "Making the container class itself implement `Iterator<T>` (`fun iterator() = this`) -> nested loops share the same counter and break!",
                    "Advancing `index++` inside `hasNext()` instead of inside `next()`.",
                    "Forgetting the `!hasNext()` guard in `next()`, allowing `ArrayIndexOutOfBoundsException` instead of `NoSuchElementException`.",
                ),
                debuggingGuide = listOf(
                    "Every second element was skipped in a `for` loop? Verify `hasNext()` does *not* increment the cursor.",
                ),
                exerciseTitle = "StepRange Custom Iterable",
                exercisePrompt = "Write `Countdown(private val start: Int) : Iterable<Int>` iterating from `start` down to `0` so `Countdown(3).toList()` returns `[3, 2, 1, 0]`.",
                exerciseStarterCode = """
                    class Countdown(private val start: Int) : Iterable<Int> {
                        override fun iterator(): Iterator<Int> {
                            TODO()
                        }
                    }
                """,
                exerciseHint = "Keep `private var current = start`; `hasNext() = current >= 0`; `next()` throws if `!hasNext()`, else returns `current--`.",
                exerciseSolution = """
                    class Countdown(private val start: Int) : Iterable<Int> {
                        override fun iterator(): Iterator<Int> = object : Iterator<Int> {
                            private var current = start
                            override fun hasNext(): Boolean = current >= 0
                            override fun next(): Int {
                                if (!hasNext()) throw NoSuchElementException()
                                return current--
                            }
                        }
                    }

                    fun main() {
                        println(Countdown(3).toList())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Implementing `Iterable<T>` gives any custom container `for` loop support and all Kotlin collection extensions.",
                    "`iterator()` must return a fresh independent `Iterator` instance per call.",
                    "`hasNext()` must be side-effect-free, and `next()` must throw `NoSuchElementException` at the end.",
                ),
                references = listOf(
                    "Kotlin Docs: Iterators & Custom Iterables",
                ),
                topics = listOf(
                    "Iterator Contract" to "Idempotent `hasNext()` and `NoSuchElementException` guards.",
                    "Circular Ring Buffer" to "Implementing a working `Iterable<T>` container from scratch.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What exception should a custom `Iterator<T>.next()` throw when `hasNext()` is `false`?",
                        options = listOf("NullPointerException", "NoSuchElementException", "IndexOutOfBoundsException", "IllegalArgumentException"),
                        correctIndices = setOf(1),
                        explanation = "The `Iterator` contract specifies throwing `NoSuchElementException` when no more elements exist.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `override fun iterator(): Iterator<T> = this` is good practice so a container avoids allocating an `Iterator` object.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Returning `this` breaks nested or repeated traversals on the same container.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `FixedRingBuffer(3)` after pushing `log-1, log-2, log-3, log-4`, what does `ring.toList()` contain?",
                        options = listOf("[log-1, log-2, log-3]", "[log-2, log-3, log-4]", "[log-4, log-3, log-2]", "[log-4]"),
                        correctIndices = setOf(1),
                        explanation = "Pushing `log-4` overwrites oldest `log-1`, keeping `[log-2, log-3, log-4]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "What features become available automatically on `class Tree : Iterable<Int>` without extra code?",
                        options = listOf(
                            "`for (v in tree)` loops",
                            "`tree.map { ... }` and `tree.filter { ... }`",
                            "`tree.toList()` and `tree.sum()`",
                            "`tree.add(5)`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`Iterable` unlocks loops and read/transform extensions, not mutation methods like `add`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What breaks if `hasNext()` increments `step++` inside its check?",
                        options = listOf(
                            "Calling `hasNext()` twice skips an element or exhausts prematurely",
                            "Compilation fails",
                            "Buffer overflows",
                            "Turns iteration backwards",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`hasNext()` may be called arbitrarily many times before `next()`, so it must never mutate state.",
                    ),
                ),
                previousLessonId = "kt-lesson-215",
                nextLessonId = "kt-lesson-217",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 30,
            title = "Custom Iterators",
            description = "Implement Iterable<T> and stateful Iterator<T> cursors cleanly on custom ring buffers and containers.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module31(): CourseModule {
        val modId = "kt-level-09-module-31"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-217",
                moduleId = modId,
                orderIndex = 31,
                title = "Arrays and Primitive Arrays",
                shortDescription = "Understand fixed-size arrays (`Array<T>` vs `IntArray`/`DoubleArray`/`ByteArray`), boxing overhead, invariance, and `contentEquals()` traps.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Distinguish `Array<Int>` (boxed `Integer[]` objects) from `IntArray` (unboxed contiguous `int[]` primitives).",
                    "Explain why `Array<T>` has *reference* equality (`==` checks identity!) so content comparison requires `contentEquals()` / `contentToString()`.",
                    "Know that `Array<T>` is invariant in Kotlin (unlike covariant Java arrays that throw `ArrayStoreException` at runtime).",
                    "Choose `List<T>` by default and reach for `IntArray`/`ByteArray` for numerical buffers, audio/image bytes, or tight algorithms.",
                ),
                introduction = """
                    Before `List` even existed, arrays were the bedrock fixed-size contiguous memory structure. While Kotlin recommends `List<T>` for almost all application code, primitive arrays (`IntArray`, `ByteArray`, `DoubleArray`, `BooleanArray`) remain essential whenever avoiding object boxing matters—like sorting benchmarks, image pixels, cryptography bytes, or DSP audio samples.
                """,
                theory = """
                    **Boxing Overhead: `Array<Int>` vs `IntArray`**
                    • `Array<Int>` compiles to `java.lang.Integer[]`—every number is heap-boxed (`~16 bytes + 4/8 byte pointer = ~20-24 bytes` per int + pointer chasing).
                    • `IntArray` compiles directly to raw JVM `int[]` (`4 bytes` contiguous per int, zero per-element object header, huge CPU cache win!).

                    **Three Classic Kotlin Array Traps**
                    1. **Equality (`==` vs `contentEquals`)**: `arrayOf(1, 2) == arrayOf(1, 2)` is **`false`**! Arrays inherit reference `equals` from `Any` (`==` checks same memory instance). Always use `a contentEquals b` and `a.contentToString()`!
                    2. **Invariance**: `Array<String>` is *not* a subtype of `Array<Any>` (prevents runtime `ArrayStoreException`).
                    3. **Fixed Length**: Unlike `ArrayList`, an `Array` cannot grow or shrink without allocating a new array (`copyOf`).
                """,
                definitions = listOf(
                    "Primitive Array (`IntArray`, `ByteArray`)" to "Specialized unboxed array storing raw primitives contiguously with zero object-wrapper overhead.",
                    "contentEquals / contentToString" to "Kotlin stdlib functions comparing or formatting array elements structurally instead of by memory address.",
                    "Boxing" to "Wrapping a raw primitive (`int`) inside a heap object (`java.lang.Integer`) when stored inside generic `List<Int>` or `Array<Int>`.",
                ),
                syntax = """
                    val rawInts = intArrayOf(10, 20, 30)
                    val zeroed = IntArray(5) { it * 2 }
                    println(rawInts.contentToString())
                    println(intArrayOf(1, 2) contentEquals intArrayOf(1, 2)) // true
                """,
                syntaxSymbols = listOf(
                    "intArrayOf / IntArray(n)" to "Unboxed primitive `int[]` array creation.",
                    "contentEquals" to "Structural element-by-element equality check across two arrays.",
                    "contentToString()" to "Formats `[10, 20, 30]` cleanly instead of `[I@3f99bd52`.",
                    "toIntArray() / toList()" to "Bridges cleanly between `List<Int>` and `IntArray`.",
                ),
                codeTitle = "Primitive IntArray vs Boxed Array & Content Equality",
                filePath = "src/main/kotlin/level09/m31/PrimitiveArraysDemo.kt",
                projectSetupNotes = "Pure Kotlin file contrasting `Array<Int>`, `IntArray`, `==` identity vs `contentEquals`, and `toIntArray()`.",
                sourceCode = """
                    package level09.m31

                    fun dotProduct(a: IntArray, b: IntArray): Long {
                        require(a.size == b.size) { "Vectors must share size" }
                        var sum = 0L
                        for (i in a.indices) {
                            sum += a[i].toLong() * b[i]
                        }
                        return sum
                    }

                    fun main() {
                        val v1 = intArrayOf(3, 5, 7)
                        val v2 = intArrayOf(3, 5, 7)
                        val v3 = IntArray(3) { i -> i + 1 }

                        println("Reference == on arrays: ${'$'}{v1 == v2}")           // false!
                        println("contentEquals on arrays: ${'$'}{v1 contentEquals v2}") // true!
                        println("Readable format: ${'$'}{v1.contentToString()}")
                        println("Dot product: ${'$'}{dotProduct(v1, v3)}")
                    }
                """,
                lineByLine = listOf(
                    "Write `dotProduct` using `IntArray` so elements multiply directly with zero `Integer` unboxing.",
                    "Compare `v1 == v2` (`false`—two distinct heap arrays!) against `v1 contentEquals v2` (`true`).",
                    "Format `v1` using `.contentToString()` instead of `toString()` (which prints JVM class+hash noise).",
                ),
                expectedOutput = """
                    Reference == on arrays: false
                    contentEquals on arrays: true
                    Readable format: [3, 5, 7]
                    Dot product: 34
                """,
                androidExample = """
                    // Spread varargs cleanly from a ByteArray/Array when calling Android/Vararg APIs: *permissions.toTypedArray()
                    val payload: ByteArray = imageBytes
                """,
                realWorldUseCase = "Binary file I/O (`ByteArray`), audio waveform buffers (`FloatArray`), competitive programming DP tables (`IntArray(n + 1)`), and high-throughput vector math.",
                commonMistakes = listOf(
                    "Writing `assertEquals(intArrayOf(1, 2), result)` with `==` inside custom assertions or `data class Holder(val bytes: ByteArray)` without custom `equals`/`hashCode`!",
                    "Using `Array<Int>` in performance loops when `IntArray` was intended.",
                    "Trying to resize an array with `.add()`—arrays have fixed `.size`; use `MutableList` when size changes.",
                ),
                debuggingGuide = listOf(
                    "Printed `[I@4e25154f` in logs? Replace `println(arr)` with `println(arr.contentToString())`.",
                    "Two identical `data class Packet(val data: ByteArray)` failed `==`? Default `data class` `equals` uses `data == other.data` (reference equality!). Override `equals` with `contentEquals` and `hashCode` with `contentHashCode()`.",
                ),
                exerciseTitle = "Fix Data Class ByteArray Equality",
                exercisePrompt = "Override `equals` and `hashCode` on `class KeyFrame(val id: Int, val bytes: ByteArray)` using `contentEquals` and `contentHashCode`.",
                exerciseStarterCode = """
                    class KeyFrame(val id: Int, val bytes: ByteArray) {
                        // TODO: structural equals and hashCode
                    }
                """,
                exerciseHint = "Compare `id == other.id && bytes.contentEquals(other.bytes)` and combine `31 * id + bytes.contentHashCode()`.",
                exerciseSolution = """
                    class KeyFrame(val id: Int, val bytes: ByteArray) {
                        override fun equals(other: Any?): Boolean {
                            if (this === other) return true
                            if (other !is KeyFrame) return false
                            return id == other.id && bytes.contentEquals(other.bytes)
                        }

                        override fun hashCode(): Int = 31 * id + bytes.contentHashCode()
                    }

                    fun main() {
                        val a = KeyFrame(1, byteArrayOf(10, 20))
                        val b = KeyFrame(1, byteArrayOf(10, 20))
                        println("Equal KeyFrames: ${'$'}{a == b}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Prefer `List<T>` for normal application modeling; use `IntArray`/`ByteArray`/`DoubleArray` when avoiding boxing overhead matters.",
                    "Arrays have reference `==`; use `contentEquals` and `contentToString()` for values.",
                    "`Array<T>` in Kotlin is invariant (`val x: Array<Any> = arrayOf(\"a\")` is rejected at compile time).",
                ),
                references = listOf(
                    "Kotlin Docs: Arrays & Primitive-Type Arrays (kotlinlang.org/docs/arrays.html)",
                ),
                topics = listOf(
                    "Boxed vs Unboxed Memory" to "`Array<Int>` (`Integer[]`) vs `IntArray` (`int[]`).",
                    "Equality & Data Class Trap" to "Why `==` checks identity on arrays and requires `contentEquals`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(intArrayOf(1, 2) == intArrayOf(1, 2))` print?",
                        options = listOf("true", "false", "[1, 2]", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Arrays use reference equality for `==`; use `contentEquals` for structural element equality.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which type stores 1,000,000 integers contiguously with *no* per-element object wrapper overhead on Kotlin/JVM?",
                        options = listOf("List<Int>", "Array<Int>", "IntArray", "MutableList<Int>"),
                        correctIndices = setOf(2),
                        explanation = "`IntArray` compiles directly to primitive `int[]` (`4 bytes` per int, unboxed).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, `Array<String>` is a subtype of `Array<Any>`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Kotlin arrays are invariant (`Array<out Any>` is required for covariant reads).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all functions built specifically for structural array comparison/display:",
                        options = listOf("contentEquals", "contentDeepEquals", "contentToString", "toListEquals"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`contentEquals`, `contentDeepEquals` (for nested arrays), and `contentToString` handle array contents cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `data class Packet(val payload: ByteArray)` surprise developers in unit tests?",
                        options = listOf(
                            "Auto-generated `equals()` uses `payload == other.payload` (reference equality) instead of `contentEquals`",
                            "Kotlin forbids `ByteArray` in data classes",
                            "Data classes always sort arrays",
                            "`ByteArray` mutates automatically on `copy()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Compiler-generated `equals`/`hashCode` delegate to `==` on fields, so array properties compare pointers unless overridden with `contentEquals`/`contentHashCode`.",
                    ),
                ),
                previousLessonId = "kt-lesson-216",
                nextLessonId = "kt-lesson-218",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 31,
            title = "Arrays and Primitive Arrays",
            description = "Compare IntArray vs boxed Array<Int>, fix array contentEquals traps, and handle fixed-size buffers.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module32(): CourseModule {
        val modId = "kt-level-09-module-32"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-218",
                moduleId = modId,
                orderIndex = 32,
                title = "Stack Data Structure",
                shortDescription = "Master LIFO (Last-In, First-Out) mechanics, contrast stdlib `ArrayDeque` stacks against `java.util.Stack`, and build Practical Program 9: Custom Stack Implementation.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Explain Last-In, First-Out (LIFO) semantics with `push`, `pop`, `peek`, and `isEmpty` (`O(1)`).",
                    "Contrast Kotlin's modern `ArrayDeque` (recommended stdlib stack) against legacy synchronized `java.util.Stack`.",
                    "Build Practical Program 9: Custom Stack Implementation backed by an internal dynamic buffer + balanced bracket validator.",
                ),
                introduction = """
                    Undo/Redo stacks, function call frames, expression parsers, and back-button navigation all obey **LIFO (Last-In, First-Out)**: the most recently pushed item is always the first one popped off the top.
                    
                    In production Kotlin, you use `ArrayDeque` (`addLast` / `removeLast` / `lastOrNull`) rather than legacy `java.util.Stack` (which locks every method on `Vector`!). Meanwhile, building our own generic `CustomStack<T>` reveals every invariant behind LIFO behavior.
                """,
                theory = """
                    **Core Stack Operations (All `O(1)` Amortized)**
                    • `push(item)` — places `item` onto the top of the stack.
                    • `pop(): T?` — removes and returns the top item (`null` or exception when empty).
                    • `peek(): T?` — inspects the top item *without* removing it.

                    **Why Avoid `java.util.Stack`?**
                    Java's `java.util.Stack` is a synchronized `Vector` subclass from 1995 that inherits positional `get(i)` / `removeAt(0)` violating LIFO discipline and adds unnecessary thread-lock overhead. Kotlin's `kotlin.collections.ArrayDeque` has `removeLastOrNull()` / `addLast()` / `lastOrNull()` across all KMP platforms!
                """,
                definitions = listOf(
                    "LIFO (Last-In, First-Out)" to "Access rule where the newest inserted item is removed first.",
                    "push / pop / peek" to "Canonical `O(1)` stack operations: insert on top, remove top, and read top non-destructively.",
                ),
                syntax = """
                    // Production stdlib stack via ArrayDeque:
                    val stack = ArrayDeque<String>()
                    stack.addLast("ScreenA")
                    stack.addLast("ScreenB")
                    val popped = stack.removeLastOrNull() // "ScreenB"
                """,
                syntaxSymbols = listOf(
                    "addLast / removeLastOrNull" to "Idiomatic multiplatform Kotlin stack operations on `ArrayDeque`.",
                    "CustomStack<T>" to "Educational generic wrapper enforcing strict LIFO boundaries.",
                ),
                codeTitle = "Practical Program 9 — Custom Stack Implementation",
                filePath = "src/main/kotlin/level09/m32/CustomStackProgram.kt",
                projectSetupNotes = "Practical Program 9: custom generic `CustomStack<T>` + real balanced delimiter parser.",
                sourceCode = """
                    package level09.m32

                    class CustomStack<T> {
                        private val storage = mutableListOf<T>()

                        val size: Int get() = storage.size
                        fun isEmpty(): Boolean = storage.isEmpty()

                        fun push(item: T) {
                            storage.add(item) // O(1) amortized tail append
                        }

                        fun pop(): T? =
                            if (storage.isEmpty()) null else storage.removeAt(storage.lastIndex) // O(1)

                        fun peek(): T? = storage.lastOrNull() // O(1)

                        override fun toString(): String = "Stack(bottom->top=${'$'}storage)"
                    }

                    fun areBracketsBalanced(expression: String): Boolean {
                        val stack = CustomStack<Char>()
                        val pairs = mapOf(')' to '(', ']' to '[', '}' to '{')
                        for (ch in expression) {
                            when (ch) {
                                '(', '[', '{' -> stack.push(ch)
                                ')', ']', '}' -> if (stack.pop() != pairs[ch]) return false
                            }
                        }
                        return stack.isEmpty()
                    }

                    fun main() {
                        val undoStack = CustomStack<String>()
                        undoStack.push("Type 'Kotlin'")
                        undoStack.push("Bold selection")
                        println("Peek top: ${'$'}{undoStack.peek()}")
                        println("Undo 1: ${'$'}{undoStack.pop()}")
                        println("Remaining: ${'$'}undoStack")

                        println("'{[a+b]*(c)}' balanced? ${'$'}{areBracketsBalanced("{[a+b]*(c)}")}")
                        println("'([)]' balanced? ${'$'}{areBracketsBalanced("([)]")}")
                    }
                """,
                lineByLine = listOf(
                    "Back `CustomStack<T>` with a private `mutableListOf<T>()` treating `lastIndex` as the stack top so `push` and `pop` avoid `O(n)` index shifting.",
                    "Return `null` safely from `pop()` and `peek()` when empty.",
                    "Use `CustomStack<Char>` inside `areBracketsBalanced` to match nested parentheses, brackets, and braces in `O(n)` time.",
                ),
                expectedOutput = """
                    Peek top: Bold selection
                    Undo 1: Bold selection
                    Remaining: Stack(bottom->top=[Type 'Kotlin'])
                    '{[a+b]*(c)}' balanced? true
                    '([)]' balanced? false
                """,
                androidExample = """
                    // Backstack navigation helper using kotlin.collections.ArrayDeque
                    val backStack = ArrayDeque<String>().apply { addLast("home"); addLast("lesson/218") }
                    val previousRoute = backStack.apply { removeLastOrNull() }.lastOrNull()
                """,
                realWorldUseCase = "Practical Program 9 demonstrates bracket/HTML/JSON syntax validation, editor Undo histories, DFS iterative traversal, and RPN calculators.",
                commonMistakes = listOf(
                    "Implementing stack `push`/`pop` at index `0` of an `ArrayList` -> degrades `O(1)` into `O(n)` per operation!",
                    "Using `if (stack.isEmpty())` check forgotten in `areBracketsBalanced` at the end -> leaves unclosed `\"(((\"` wrongly returning `true`!",
                ),
                debuggingGuide = listOf(
                    "`\"((\"` returned `true` in bracket checker? Don't forget `return stack.isEmpty()` after the loop!",
                ),
                exerciseTitle = "Postfix (RPN) Calculator Using CustomStack",
                exercisePrompt = "Evaluate `\"3 4 + 2 *\"` using `CustomStack<Int>`: push integers, and on `+`, `-`, `*` pop `right`, then pop `left`, apply, and push result (`(3 + 4) * 2 = 14`).",
                exerciseStarterCode = """
                    fun evalRpn(tokens: List<String>): Int {
                        // TODO
                        return 0
                    }
                """,
                exerciseHint = "Watch operand order on `-`: `val b = stack.pop()!!; val a = stack.pop()!!; a - b`.",
                exerciseSolution = """
                    fun evalRpn(tokens: List<String>): Int {
                        val stack = ArrayDeque<Int>()
                        for (t in tokens) {
                            when (t) {
                                "+" -> stack.addLast(stack.removeLast() + stack.removeLast())
                                "*" -> stack.addLast(stack.removeLast() * stack.removeLast())
                                "-" -> {
                                    val b = stack.removeLast()
                                    val a = stack.removeLast()
                                    stack.addLast(a - b)
                                }
                                else -> stack.addLast(t.toInt())
                            }
                        }
                        return stack.removeLast()
                    }

                    fun main() {
                        println(evalRpn(listOf("3", "4", "+", "2", "*")))
                    }
                """,
                miniProject = "Practical Program 9 (Custom Stack Implementation): Add `min(): T?` support (via auxiliary min-stack or comparable helper) running in `O(1)` time!",
                summary = listOf(
                    "Stacks enforce `O(1)` LIFO (`push`, `pop`, `peek`) at one end (`lastIndex`).",
                    "In production Kotlin, use `ArrayDeque` (`addLast`/`removeLastOrNull`) over synchronized legacy `java.util.Stack`.",
                    "Always verify `stack.isEmpty()` at the end of delimiter-matching parsers.",
                ),
                references = listOf(
                    "Kotlin Docs: ArrayDeque Stack Patterns",
                ),
                topics = listOf(
                    "LIFO Stack Mechanics" to "`O(1)` tail-backed `push`, `pop`, and `peek`.",
                    "Stdlib ArrayDeque vs Legacy Stack" to "Why Kotlin drops `java.util.Stack` in favor of `ArrayDeque`.",
                    "Practical Program 9" to "Building `CustomStack<T>` and balanced delimiter validation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why should `CustomStack` backed by `ArrayList` push and pop at `lastIndex` instead of index `0`?",
                        options = listOf(
                            "Tail push/pop is `O(1)` amortized, whereas index `0` shifts all elements (`O(n)`)",
                            "ArrayList forbids `removeAt(0)`",
                            "Index `0` makes LIFO turn into FIFO",
                            "Tail operations sort automatically",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Operating at the tail of an `ArrayList` avoids shifting every remaining element.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "After `push(1); push(2); pop(); push(3)`, what does `peek()` return?",
                        options = listOf("1", "2", "3", "null"),
                        correctIndices = setOf(2),
                        explanation = "`pop()` removes `2`; `push(3)` puts `3` on top, so `peek()` returns `3` without removing it.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `peek()` removes the top element from the stack.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `peek()` reads the top element without mutating the stack; `pop()` removes it.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all classic Stack use cases:",
                        options = listOf(
                            "Balanced brackets / XML tag validation",
                            "Undo / Redo history",
                            "Depth-First Search (DFS) & function call stack",
                            "Strict First-Come-First-Served print spooler",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Print spoolers use FIFO queues, not LIFO stacks.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `areBracketsBalanced(\"([)\")`, why does `return false` trigger on `')'`?",
                        options = listOf(
                            "`stack.pop()` returns `'['`, which does not match expected `'('`",
                            "Stack is empty",
                            "String has odd length",
                            "`pairs` lacks `')'`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "The most recent unclosed opener was `'['`, so seeing `')'` violates LIFO nesting.",
                    ),
                ),
                previousLessonId = "kt-lesson-217",
                nextLessonId = "kt-lesson-219",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 32,
            title = "Stack Data Structure",
            description = "Master LIFO stacks, compare ArrayDeque vs legacy Stack, and build Practical Program 9: Custom Stack Implementation.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
