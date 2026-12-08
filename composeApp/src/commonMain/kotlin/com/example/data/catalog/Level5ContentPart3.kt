package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level5ContentPart3 {

    fun buildModules18To25(): List<CourseModule> = listOf(
        module18(),
        module19(),
        module20(),
        module21(),
        module22(),
        module23(),
        module24(),
        module25(),
    )

    private fun module18(): CourseModule {
        val modId = "kt-level-05-module-18"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-091",
                moduleId = modId,
                orderIndex = 18,
                title = "Trailing Lambda Syntax & DSL Elegance",
                shortDescription = "Move final lambda arguments outside parentheses—and omit empty `()`—for clean DSL-style Kotlin.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Apply Kotlin's trailing lambda convention whenever the LAST parameter is a function.",
                    "Omit empty parentheses `()` when the trailing lambda is the ONLY argument.",
                    "Know when to keep named `onClick = { ... }` inside Compose vs trailing `{ content }`.",
                ),
                introduction = "Ever wondered how `repeat(3) { println(it) }` or `Button(onClick = { ... }) { Text(\"Go\") }` looks almost like native language syntax? It's simply Kotlin's **trailing lambda convention**!",
                theory = """
                    Kotlin syntax rule:
                    • If the **last parameter** of a function is a function type, you may pass the lambda **outside** the closing parenthesis: `runTimed("Sync") { doWork() }`.
                    • If that lambda is the **only argument**, omit `()` completely: `list.filter { it > 0 }` instead of `list.filter({ it > 0 })`.
                    • If a function has TWO lambdas (e.g., `onClick: () -> Unit` AND `content: @Composable () -> Unit`), keep earlier ones inside `(onClick = { ... })` as named arguments and put only the final one as `{ content }`!
                """,
                definitions = listOf(
                    "Trailing Lambda" to "Passing the final function-typed argument outside the parameter parentheses `{ ... }`.",
                ),
                syntax = """
                    // 1 arg (lambda only): parentheses omitted
                    items.forEach { println(it) }

                    // 2 args (value + lambda): lambda outside
                    repeat(5) { step -> println(step) }
                """,
                syntaxSymbols = listOf(
                    "fn(arg) { ... }" to "Trailing lambda placement after regular arguments.",
                ),
                codeTitle = "Trailing Lambdas for Blocks & Dual-Callback Readability",
                filePath = "src/main/kotlin/level05/TrailingLambdaDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun measureBlock(taskName: String, block: () -> Unit) {
                        println("--- Starting '${'$'}taskName' ---")
                        block()
                        println("--- Finished '${'$'}taskName' ---")
                    }

                    fun runOnlyIf(condition: Boolean, action: () -> String): String =
                        if (condition) action() else "Skipped"

                    fun main() {
                        // Last parameter is () -> Unit -> outside parentheses:
                        measureBlock("Build Lesson Cache") {
                            val loaded = 130
                            println("Loaded ${'$'}loaded lessons into memory.")
                        }

                        // Conditional execution with trailing lambda:
                        val msg = runOnlyIf(condition = true) {
                            "Cache warmed up cleanly"
                        }
                        println(msg)

                        // Single-lambda stdlib call omits () completely:
                        listOf("L3", "L4", "L5").forEach { level ->
                            print("${'$'}level ")
                        }
                        println()
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–5 place `block: () -> Unit` as the final parameter so callers can wrap code cleanly.",
                    "Lines 12–15 pass `{ ... }` outside `measureBlock(\"Build Lesson Cache\")`.",
                    "Lines 18–20 supply `{ ... }` as trailing lambda to `runOnlyIf`.",
                ),
                expectedOutput = """
                    --- Starting 'Build Lesson Cache' ---
                    Loaded 130 lessons into memory.
                    --- Finished 'Build Lesson Cache' ---
                    Cache warmed up cleanly
                    L3 L4 L5 
                """,
                androidExample = """
                    // Compose convention: named callback inside `()`, trailing lambda for UI slot `content`:
                    Button(onClick = { submitQuiz() }) {
                        Text("Submit Quiz")
                    }
                """,
                realWorldUseCase = "Compose UI trees, `withContext(Dispatchers.IO) { ... }`, `synchronized(lock) { ... }`, and DSL builders.",
                commonMistakes = listOf(
                    "Putting the lambda parameter FIRST (`fun run(block: () -> Unit, tag: String)`), which blocks callers from using trailing-lambda syntax!",
                    "Using trailing lambda when a function has 2 lambdas like `fetch(onSuccess, onError)`—in that case, naming BOTH inside `(...)` (`onSuccess = { ... }, onError = { ... }`) is far clearer!",
                ),
                debuggingGuide = listOf(
                    "Rule of thumb: Trailing lambda shines when a function takes 1 lambda; when taking 2+ callbacks (`onSuccess`, `onError`), name them explicitly inside `(...)`.",
                ),
                exerciseTitle = "Write a Retry Wrapper with Trailing Lambda",
                exercisePrompt = "Write `fun retry(times: Int, action: (Int) -> Boolean)` running `1..times` until `action(attempt)` returns `true`.",
                exerciseStarterCode = """
                    fun retry(times: Int, action: (Int) -> Boolean) {
                        // Loop 1..times and stop if action(attempt) is true
                    }

                    fun main() {
                        retry(3) { attempt ->
                            println("Attempt #${'$'}attempt")
                            attempt == 2
                        }
                    }
                """,
                exerciseHint = "`for (attempt in 1..times) { if (action(attempt)) break }`.",
                exerciseSolution = """
                    fun retry(times: Int, action: (Int) -> Boolean) {
                        for (attempt in 1..times) {
                            if (action(attempt)) break
                        }
                    }

                    fun main() {
                        retry(3) { attempt ->
                            println("Attempt #${'$'}attempt")
                            attempt == 2
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Trailing lambdas sit outside `(...)` whenever the final parameter is a function.",
                    "Omit empty `()` when the trailing lambda is the sole argument.",
                ),
                references = listOf("Kotlin Docs: Passing Trailing Lambdas"),
                topics = listOf(
                    "Trailing Lambda Rule" to "Moving the last function parameter outside `(...)`.",
                    "Multi-Callback Hygiene" to "Naming sibling callbacks vs trailing UI slots.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When can you omit `()` completely when calling a higher-order function?",
                        options = listOf(
                            "Never",
                            "When the trailing lambda is the ONLY argument passed to that function",
                            "Whenever returning `Unit`",
                            "Only on `repeat`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Example: `items.filter { it > 0 }` omits `()` cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Only the LAST parameter of a function can be passed using trailing-lambda syntax.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Earlier function parameters must sit inside `(...)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "If `fun fetchData(onSuccess: () -> Unit, onError: () -> Unit)` takes two callbacks, what is the cleanest call style?",
                        options = listOf(
                            "fetchData({ ... }) { ... }",
                            "fetchData(onSuccess = { ... }, onError = { ... })",
                            "fetchData { ... } { ... }",
                            "Cannot call with lambdas",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Naming multiple peer callbacks inside `(...)` makes each role unmistakable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `runOnlyIf(condition = false) { \"Ran!\" }` return?",
                        options = listOf("Ran!", "Skipped", "null", "Unit"),
                        correctIndices = setOf(1),
                        explanation = "`condition` is false, so `action()` is never invoked and `\"Skipped\"` returns.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `fun logRun(block: () -> Unit, tag: String)` prevent `logRun(\"NET\") { ... }`?",
                        options = listOf(
                            "`tag` is invalid name",
                            "`block` is not the LAST parameter, so trailing-lambda placement doesn't match `tag`",
                            "`Unit` cannot be trailing",
                            "Missing `inline`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Swap parameters to `(tag: String, block: () -> Unit)` to enable trailing lambdas.",
                    ),
                ),
                previousLessonId = "kt-lesson-090",
                nextLessonId = "kt-lesson-092",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 18,
            title = "Trailing Lambdas & DSL Syntax",
            description = "Moving final lambdas outside `()`, omitting empty parens, and callback readability.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module19(): CourseModule {
        val modId = "kt-level-05-module-19"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-092",
                moduleId = modId,
                orderIndex = 19,
                title = "Lambda-Based Filtering & Predicates",
                shortDescription = "Filter and query collections cleanly with `(T) -> Boolean` lambdas (`filter`, `filterNot`, `partition`, `any`, `all`).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Build reusable `(T) -> Boolean` predicates for collection filtering.",
                    "Distinguish `filter`, `filterNot`, `partition`, `any`, `all`, and `none`.",
                    "Implement a Lambda-Based Filtering program for courses and scores.",
                ),
                introduction = "Before lambdas, filtering a list meant allocating a temporary `MutableList`, writing a `for` loop, checking an `if`, and adding matches. With lambda filtering, you pass the condition directly.",
                theory = """
                    Core predicate operators taking `(T) -> Boolean`:
                    • `list.filter { predicate }`: Returns a new list of matching elements.
                    • `list.filterNot { predicate }`: Returns elements where predicate is `false`.
                    • `list.partition { predicate }`: Splits into `Pair(matching, nonMatching)` in ONE pass!
                    • `list.any { predicate }` / `all { predicate }` / `none { predicate }`: Short-circuit boolean checks.
                    • Writing a reusable `fun <T> filterWith(items: List<T>, predicate: (T) -> Boolean)` reveals exactly how `filter` works inside!
                """,
                definitions = listOf(
                    "Predicate" to "A function `(T) -> Boolean` testing whether an element satisfies a rule.",
                    "partition" to "Single-pass filter returning a `Pair<List<T>, List<T>>` of `(matches, rest)`.",
                ),
                syntax = """
                    val passing = scores.filter { it >= 70 }
                    val (passed, failed) = scores.partition { it >= 70 }
                    val hasPerfect = scores.any { it == 100 }
                """,
                syntaxSymbols = listOf(
                    "(T) -> Boolean" to "Predicate lambda contract consumed by `filter`, `any`, `all`, `partition`.",
                ),
                codeTitle = "Practical Program: Lambda-Based Filtering & Partitioning",
                filePath = "src/main/kotlin/level05/LambdaFiltering.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun <T> customFilter(items: List<T>, predicate: (T) -> Boolean): List<T> {
                        val matches = mutableListOf<T>()
                        for (item in items) {
                            if (predicate(item)) matches.add(item)
                        }
                        return matches
                    }

                    fun main() {
                        val scores = listOf(45, 72, 91, 68, 88, 100, 54)

                        // Reusable predicate variables:
                        val isPassing: (Int) -> Boolean = { it >= 70 }
                        val isDistinction: (Int) -> Boolean = { it >= 85 }

                        println("Custom filter passing: ${'$'}{customFilter(scores, isPassing)}")
                        println("Stdlib distinction: ${'$'}{scores.filter(isDistinction)}")

                        val (passList, retryList) = scores.partition(isPassing)
                        println("Passed: ${'$'}passList | Needs Retry: ${'$'}retryList")

                        println("Any 100%? ${'$'}{scores.any { it == 100 }}")
                        println("All >= 40? ${'$'}{scores.all { it >= 40 }}")

                        val topics = listOf("If-Else", "For Loop", "While Loop", "Lambda Filter")
                        println("Loop topics: ${'$'}{topics.filter { it.contains("Loop", ignoreCase = true) }}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–6 implement `customFilter` explicitly so you see the exact mechanics under stdlib `.filter`.",
                    "Lines 12–13 store `(Int) -> Boolean` rules in reusable variables.",
                    "Lines 15–19 filter and partition `scores` in a single pass.",
                    "Lines 21–25 demonstrate `any`, `all`, and case-insensitive `String` predicate filtering.",
                ),
                expectedOutput = """
                    Custom filter passing: [72, 91, 88, 100]
                    Stdlib distinction: [91, 88, 100]
                    Passed: [72, 91, 88, 100] | Needs Retry: [45, 68, 54]
                    Any 100%? true
                    All >= 40? true
                    Loop topics: [For Loop, While Loop]
                """,
                androidExample = """
                    // Search filtering inside CodeMaster Academy ViewModel:
                    val filteredModules = allModules.filter { module ->
                        module.title.contains(searchQuery, ignoreCase = true)
                    }
                """,
                realWorldUseCase = "Live search bars, e-commerce price/category filters, and splitting pass/fail records.",
                commonMistakes = listOf(
                    "Calling `filter` twice (`list.filter { cond }` + `list.filter { !cond }`) instead of one `list.partition { cond }`.",
                    "Expecting `emptyList<Int>().all { it > 0 }` to be `false`—vacuous truth in Kotlin returns `true` for `all` on empty collections!",
                ),
                debuggingGuide = listOf(
                    "Remember `filter` returns a NEW list—never forgets to capture its return value (calling `scores.filter { ... }` without assigning discards the result!).",
                ),
                exerciseTitle = "Filter Active Lesson Codes",
                exercisePrompt = "Filter `listOf(\"KT-01\", \"PY-01\", \"KT-02\", \"JV-01\")` using a `(String) -> Boolean` lambda to keep only `KT-` items.",
                exerciseStarterCode = """
                    fun main() {
                        val codes = listOf("KT-01", "PY-01", "KT-02", "JV-01")
                        // Filter items starting with "KT-"
                    }
                """,
                exerciseHint = "`println(codes.filter { it.startsWith(\"KT-\") })`.",
                exerciseSolution = """
                    fun main() {
                        val codes = listOf("KT-01", "PY-01", "KT-02", "JV-01")
                        val kotlinOnly = codes.filter { it.startsWith("KT-") }
                        println(kotlinOnly)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`filter`, `filterNot`, `partition`, `any`, and `all` accept `(T) -> Boolean` predicates.",
                    "These operators never mutate the original list; they return new filtered results.",
                ),
                references = listOf("Kotlin Docs: Filtering Collections"),
                topics = listOf(
                    "Lambda-Based Filtering" to "Building and reusing `(T) -> Boolean` predicates.",
                    "Partition & Short-Circuit Queries" to "`partition`, `any`, `all`, `none`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which operator splits a list into `(matches, nonMatches)` in a single pass?",
                        options = listOf("`filterNot`", "`partition`", "`chunked`", "`distinct`"),
                        correctIndices = setOf(1),
                        explanation = "`partition` returns `Pair<List<T>, List<T>>` cleanly in one pass.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(10, 20, 30).any { it > 25 }` return?",
                        options = listOf("true", "false", "[30]", "30"),
                        correctIndices = setOf(0),
                        explanation = "`30 > 25` is true, so `any` short-circuits immediately and returns `true`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `scores.filter { it >= 70 }` removes elements directly from the original `scores` list.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `filter` returns a new `List` leaving the input collection unmodified.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens in `val nums = listOf(1, 2, 3); nums.filter { it > 1 }; println(nums)`?",
                        options = listOf(
                            "Prints `[2, 3]`",
                            "Prints `[1, 2, 3]` because the return value of `filter` was not stored!",
                            "Compile error",
                            "Prints `[]`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`filter` does not mutate `nums`; assign `val kept = nums.filter { ... }`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What is the parameter signature of the lambda accepted by `List<String>.filter(...)`?",
                        options = listOf("() -> Unit", "(String) -> Boolean", "(String) -> String", "(Int, Int) -> Int"),
                        correctIndices = setOf(1),
                        explanation = "Filtering tests each `String` and returns `Boolean`.",
                    ),
                ),
                previousLessonId = "kt-lesson-091",
                nextLessonId = "kt-lesson-093",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 19,
            title = "Lambda-Based Filtering & Predicates",
            description = "Implementing and composing `filter`, `partition`, `any`, `all` with lambdas.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module20(): CourseModule {
        val modId = "kt-level-05-module-20"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-093",
                moduleId = modId,
                orderIndex = 20,
                title = "Mapping & Aggregating with Lambdas (map, fold, reduce)",
                shortDescription = "Transform collections with `map` and combine elements into totals or summaries via `fold` and `reduce`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Transform element types cleanly via `map` (`(T) -> R`).",
                    "Understand the vital difference between `fold(initial)` and `reduce` on empty lists.",
                    "Chain `filter` -> `map` -> `fold` pipelines idiomatically.",
                ),
                introduction = "Once you filter matching records, the next step is transforming them (`map`: prices -> discounted labels) and collapsing them into a single summary (`fold`: prices -> grand total).",
                theory = """
                    • `map { transform: (T) -> R }`: 1-to-1 element projection into a new `List<R>` of equal size.
                    • `reduce { acc, item -> ... }`: Uses the **first element** as initial `acc`. **CRASHES** (`UnsupportedOperationException`) on empty lists!
                    • `fold(initialValue) { acc, item -> ... }`: Accepts an explicit starting seed (`0.0`, `""`), safely returning `initialValue` on empty lists AND allowing `acc` to have a completely different type than elements!
                """,
                definitions = listOf(
                    "map" to "Transforms every element using `(T) -> R` into a new list of transformed values.",
                    "fold" to "Accumulates elements from an explicit initial seed value, remaining safe on empty lists.",
                ),
                syntax = """
                    val labels = prices.map { "${'$'}${'$'}it" }
                    val grandTotal = prices.fold(0.0) { acc, price -> acc + price }
                """,
                syntaxSymbols = listOf(
                    "fold(seed) { acc, x -> }" to "Safe reduction starting from `seed`.",
                ),
                codeTitle = "Pipeline: Filter -> Map -> Fold Total",
                filePath = "src/main/kotlin/level05/MapAndFoldPipeline.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        val rawPrices = listOf(120.0, 45.0, 200.0, 15.0)

                        // 1. Transform with map ((Double) -> Double)
                        val discounted = rawPrices
                            .filter { it >= 50.0 }
                            .map { price -> price * 0.9 } // 10% off items >= 50

                        println("Qualified discounted prices: ${'$'}discounted")

                        // 2. Fold safely computes total even on empty lists
                        val total = discounted.fold(0.0) { acc, price -> acc + price }
                        println("Payable total: ${'$'}total")

                        // 3. Empty list safety: fold vs reduce
                        val emptyCart = emptyList<Double>()
                        val safeTotal = emptyCart.fold(0.0) { acc, p -> acc + p }
                        println("Empty cart fold total: ${'$'}safeTotal")

                        // 4. mapNotNull skips null conversions in one step
                        val rawInputs = listOf("10", "abc", "25", "7")
                        val validNumbers = rawInputs.mapNotNull { it.toIntOrNull() }
                        println("Parsed valid ints: ${'$'}validNumbers")
                    }
                """,
                lineByLine = listOf(
                    "Lines 5–7 filter items >= 50 and transform each via a 10% discount lambda.",
                    "Line 12 accumulates `discounted` into a single `Double` starting at `0.0`.",
                    "Lines 16–18 prove `fold` handles empty lists cleanly where `reduce` would throw.",
                    "Lines 21–23 combine parsing and null-filtering via `mapNotNull`.",
                ),
                expectedOutput = """
                    Qualified discounted prices: [108.0, 180.0]
                    Payable total: 288.0
                    Empty cart fold total: 0.0
                    Parsed valid ints: [10, 25, 7]
                """,
                androidExample = """
                    // Aggregating total estimated reading time across active lessons:
                    val totalMinutes = module.lessons.fold(0) { sum, lesson -> sum + lesson.estimatedMinutes }
                """,
                realWorldUseCase = "Shopping cart totals, parsing telemetry strings, and mapping API DTOs to UI models.",
                commonMistakes = listOf(
                    "Calling `.reduce { a, b -> a + b }` on dynamically filtered lists that might end up empty.",
                    "Using `map` purely for side effects like `println` instead of `forEach` (creating a wasted `List<Unit>`!).",
                ),
                debuggingGuide = listOf(
                    "Always use `fold(0)` / `sumOf { ... }` rather than `reduce` unless a non-empty list is guaranteed.",
                ),
                exerciseTitle = "Double & Sum via Map + Fold",
                exercisePrompt = "Given `listOf(2, 4, 6)`, use `.map { it * it }` then `.fold(0) { acc, v -> acc + v }` to print `56`.",
                exerciseStarterCode = """
                    fun main() {
                        val nums = listOf(2, 4, 6)
                        // Map squares then fold sum
                    }
                """,
                exerciseHint = "`val total = nums.map { it * it }.fold(0) { acc, v -> acc + v }`.",
                exerciseSolution = """
                    fun main() {
                        val nums = listOf(2, 4, 6)
                        val total = nums.map { it * it }.fold(0) { acc, v -> acc + v }
                        println(total)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`map` transforms elements 1-to-1; `mapNotNull` filters nulls in the same pass.",
                    "`fold(initial)` is empty-safe and more flexible than `reduce`.",
                ),
                references = listOf("Kotlin Docs: Collection Transformations & Aggregate Operations"),
                topics = listOf(
                    "map & mapNotNull" to "Type-safe element projections.",
                    "fold vs reduce" to "Initial seed safety and empty-collection behavior.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens when calling `emptyList<Int>().reduce { acc, x -> acc + x }`?",
                        options = listOf(
                            "Returns `0`",
                            "Throws `UnsupportedOperationException: Empty collection can't be reduced.`",
                            "Returns `null`",
                            "Returns `-1`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`reduce` has no initial value, so empty lists crash—use `fold(0)` instead.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which lambda operation converts `List<Int>` into `List<String>`?",
                        options = listOf("`filter`", "`map`", "`reduce`", "`forEach`"),
                        correctIndices = setOf(1),
                        explanation = "`map` transforms each `Int` into `String` via `(Int) -> String`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `fold` allows its accumulator type to differ from the list's element type (e.g., folding `List<Int>` into a `String`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! The seed type defines the accumulator and final return type.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(\"5\", \"x\", \"12\").mapNotNull { it.toIntOrNull() }` return?",
                        options = listOf("[5, null, 12]", "[5, 12]", "[5]", "Throws NumberFormatException"),
                        correctIndices = setOf(1),
                        explanation = "`\"x\".toIntOrNull()` yields `null`, which `mapNotNull` discards automatically.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why shouldn't you use `.map { println(it) }` just to print items?",
                        options = listOf(
                            "Compile error",
                            "`map` allocates a useless `List<Unit>` of results; use `forEach` for side effects",
                            "`map` prints backward",
                            "Skips the last item",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Use `forEach` for side effects and `map` solely for value transformation.",
                    ),
                ),
                previousLessonId = "kt-lesson-092",
                nextLessonId = "kt-lesson-094",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 20,
            title = "Mapping & Folding Collections",
            description = "Chaining `filter`, `map`, `mapNotNull`, and empty-safe `fold` pipelines.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module21(): CourseModule {
        val modId = "kt-level-05-module-21"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-094",
                moduleId = modId,
                orderIndex = 21,
                title = "Custom Sorting Functions with Lambdas",
                shortDescription = "Sort complex records cleanly with `sortedBy`, `sortedByDescending`, `sortedWith`, and `compareBy`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Sort lists by derived key selectors using `sortedBy { ... }` and `sortedByDescending { ... }`.",
                    "Chain multi-key tie-breakers using `compareBy({ ... }, { ... })`.",
                    "Build Custom Sorting Functions accepting reusable `(T, T) -> Int` or key selectors.",
                ),
                introduction = "Alphabetical or numeric sorting isn't enough when ranking learners by highest score first, breaking ties alphabetically, or ordering strings by length.",
                theory = """
                    Kotlin sorting toolkit:
                    • `sortedBy { selector }`: Ascending order by extracted `Comparable` key (`it.length`, `it.lowercase()`).
                    • `sortedByDescending { selector }`: Descending order (e.g., highest quiz score first).
                    • `sortedWith(compareByDescending<Student> { it.score }.thenBy { it.name })`: Multi-criteria tie-breaking!
                    • `sortedWith { a, b -> ... }`: Custom `Comparator` lambda returning negative (`a < b`), `0` (equal), or positive (`a > b`).
                """,
                definitions = listOf(
                    "Key Selector Lambda" to "A `(T) -> K?` lambda extracting the `Comparable` field used to order items.",
                    "Comparator" to "A comparison rule `(a, b) -> Int` determining relative order (`< 0`, `0`, `> 0`).",
                ),
                syntax = """
                    val byLength = words.sortedBy { it.length }
                    val multiRule = pairs.sortedWith(
                        compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first }
                    )
                """,
                syntaxSymbols = listOf(
                    "sortedBy" to "Returns a new sorted list leaving the original untouched.",
                    "compareBy / thenBy" to "Builds multi-level tie-breaking comparators cleanly.",
                ),
                codeTitle = "Practical Program: Custom Sorting Functions & Leaderboard Ties",
                filePath = "src/main/kotlin/level05/CustomSortingFunctions.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun sortWordsByLengthThenAlpha(words: List<String>): List<String> =
                        words.sortedWith(
                            compareBy<String> { it.length }.thenBy { it.lowercase() }
                        )

                    fun <T> sortWithRule(items: List<T>, comparator: (T, T) -> Int): List<T> =
                        items.sortedWith(Comparator { a, b -> comparator(a, b) })

                    fun main() {
                        val languages = listOf("Rust", "Kotlin", "Go", "Java", "C", "Dart")
                        println("By length then alpha: ${'$'}{sortWordsByLengthThenAlpha(languages)}")

                        // Leaderboard: Pair(Name, Score) -> highest score first, tie-break A-Z
                        val results = listOf("Zara" to 90, "Aarav" to 95, "Maya" to 95, "Kabir" to 82)
                        val ranked = results.sortedWith(
                            compareByDescending<Pair<String, Int>> { it.second }
                                .thenBy { it.first }
                        )
                        println("Leaderboard: ${'$'}ranked")

                        // Custom descending numeric comparator via our HOF:
                        val nums = listOf(4, 1, 9, 2)
                        println("Custom desc: ${'$'}{sortWithRule(nums) { a, b -> b.compareTo(a) }}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 sort strings shortest-first, breaking equal lengths (`Go`, `C` / `Rust`, `Java`, `Dart`) alphabetically.",
                    "Lines 6–7 wrap a generic `(T, T) -> Int` comparator function cleanly.",
                    "Lines 14–19 rank highest score first and break the `95` tie alphabetically (`Aarav` before `Maya`).",
                ),
                expectedOutput = """
                    By length then alpha: [C, Go, Dart, Java, Rust, Kotlin]
                    Leaderboard: [(Aarav, 95), (Maya, 95), (Zara, 90), (Kabir, 82)]
                    Custom desc: [9, 4, 2, 1]
                """,
                androidExample = """
                    // Sorting curriculum search hits by priority / level number:
                    val ordered = levels.sortedWith(compareBy<CourseLevel> { it.levelNumber })
                """,
                realWorldUseCase = "E-commerce price/rating sorting, gaming leaderboards, and file explorers (folders first, then A–Z).",
                commonMistakes = listOf(
                    "Confusing `sortedBy` (returns NEW list on `List`) with `sortBy` (mutates `MutableList` in place and returns `Unit`).",
                    "Writing `compareBy { it.a }` then calling `.sortedBy { it.b }` afterward—the second sort WIPES out the first sort's ordering unless `.thenBy` is used!",
                ),
                debuggingGuide = listOf(
                    "Always chain secondary criteria with `.thenBy` / `.thenByDescending` inside one `sortedWith(...)` instead of calling two separate `.sortedBy` passes.",
                ),
                exerciseTitle = "Sort Products by Price Ascending",
                exercisePrompt = "Sort `listOf(\"Pen\" to 20, \"Book\" to 150, \"Eraser\" to 10)` from cheapest to costliest using `sortedBy`.",
                exerciseStarterCode = """
                    fun main() {
                        val catalog = listOf("Pen" to 20, "Book" to 150, "Eraser" to 10)
                        // Sort by price ascending
                    }
                """,
                exerciseHint = "`println(catalog.sortedBy { it.second })`.",
                exerciseSolution = """
                    fun main() {
                        val catalog = listOf("Pen" to 20, "Book" to 150, "Eraser" to 10)
                        println(catalog.sortedBy { it.second })
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`sortedBy` / `sortedByDescending` handle single keys; `compareBy(...).thenBy(...)` handles tie-breakers cleanly.",
                    "`sorted*` creates a new list; `sort*` mutates a `MutableList` in place.",
                ),
                references = listOf("Kotlin Docs: Collection Ordering"),
                topics = listOf(
                    "Custom Sorting Functions" to "Selector lambdas and custom comparators.",
                    "Multi-Key Tie Breaking" to "`compareBy` + `thenBy` composition.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which method returns a NEW sorted list without modifying the original?",
                        options = listOf("`sort()`", "`sortedBy { ... }`", "`sortWith(...)`", "`reverse()`"),
                        correctIndices = setOf(1),
                        explanation = "Past-tense `sorted*` functions return new sorted copies; imperative `sort*` mutates in place.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is `list.sortedBy { it.name }.sortedByDescending { it.score }` risky if you want alphabetical order inside tied scores?",
                        options = listOf(
                            "Compile error",
                            "Use `.sortedWith(compareByDescending { it.score }.thenBy { it.name })` for clear single-pass tie-breaking",
                            "`sortedBy` crashes on strings",
                            "Sorts backwards",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Explicit `compareByDescending(...).thenBy(...)` clearly declares primary and tie-breaker keys in one comparator.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(\"Kotlin\", \"Go\", \"C\").sortedBy { it.length }` produce?",
                        options = listOf("[Kotlin, Go, C]", "[C, Go, Kotlin]", "[Go, C, Kotlin]", "[C, Kotlin, Go]"),
                        correctIndices = setOf(1),
                        explanation = "Lengths are `1 (C), 2 (Go), 6 (Kotlin)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In a `Comparator { a, b -> ... }`, returning a negative `Int` means `a` comes BEFORE `b`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `< 0` puts `a < b`, `0` means equal, `> 0` puts `a > b`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What type does `compareBy<String> { it.length }` create?",
                        options = listOf("List<String>", "Comparator<String>", "Boolean", "Int"),
                        correctIndices = setOf(1),
                        explanation = "`compareBy` builds a `Comparator<T>` usable with `sortedWith`.",
                    ),
                ),
                previousLessonId = "kt-lesson-093",
                nextLessonId = "kt-lesson-095",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 21,
            title = "Custom Sorting with Lambdas",
            description = "Using `sortedBy`, `compareBy`, `thenBy`, and Custom Sorting Functions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module22(): CourseModule {
        val modId = "kt-level-05-module-22"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-095",
                moduleId = modId,
                orderIndex = 22,
                title = "Function References (::) & Bound References",
                shortDescription = "Pass existing named functions cleanly without wrapper lambdas using `::` function references.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Reference top-level functions using `::functionName`.",
                    "Reference member functions (`String::trim`) and bound instance methods (`validator::check`).",
                    "Implement Function Reference Examples across calculators, filters, and callbacks.",
                ),
                introduction = "When you already wrote `fun isPositive(x: Int) = x > 0`, wrapping it in `nums.filter { isPositive(it) }` is extra clutter. Kotlin's `::` operator passes `isPositive` directly: `nums.filter(::isPositive)`!",
                theory = """
                    Four kinds of `::` references in Kotlin:
                    1. **Top-level function**: `::isPrime` (type `(Int) -> Boolean`)
                    2. **Member function (unbound)**: `String::uppercase` (type `(String) -> String` — receiver becomes parameter #1!)
                    3. **Bound instance reference**: `logger::record` (captures that specific `logger` object instance -> `(String) -> Unit`)
                    4. **Constructor reference**: `::LessonTag` (type `(String) -> LessonTag`)

                    Bound references shine in Jetpack Compose: `onReset = viewModel::resetQuiz` instead of `{ viewModel.resetQuiz() }`!
                """,
                definitions = listOf(
                    "Function Reference (::)" to "A callable reference passing an existing function directly where a matching function type is expected.",
                    "Bound Reference" to "A reference (`instance::method`) tied to a specific object instance.",
                ),
                syntax = """
                    list.filter(::isEven)
                    words.map(String::trim)
                    Button(onClick = controller::onSubmit)
                """,
                syntaxSymbols = listOf(
                    "::fn" to "Top-level callable reference.",
                    "Type::method" to "Unbound member function reference.",
                    "obj::method" to "Bound reference capturing `obj`.",
                ),
                codeTitle = "Practical Program: Function Reference Examples",
                filePath = "src/main/kotlin/level05/FunctionReferences.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun isPassingGrade(score: Int): Boolean = score >= 70
                    fun doubleScore(score: Int): Int = score * 2
                    fun sumPair(a: Int, b: Int): Int = a + b

                    class AuditLogger(private val prefix: String) {
                        fun logScore(score: Int) {
                            println("[${'$'}prefix] Recorded score: ${'$'}score")
                        }
                    }

                    fun runBinary(a: Int, b: Int, op: (Int, Int) -> Int): Int = op(a, b)

                    fun main() {
                        val scores = listOf(55, 78, 92, 64, 85)

                        // 1. Top-level function references
                        val passed = scores.filter(::isPassingGrade)
                        println("Passed (::isPassingGrade): ${'$'}passed")
                        println("Doubled (::doubleScore): ${'$'}{passed.map(::doubleScore)}")

                        // 2. Binary function reference matching (Int, Int) -> Int
                        println("runBinary(::sumPair): ${'$'}{runBinary(12, 8, ::sumPair)}")

                        // 3. Unbound member reference (String) -> String
                        val rawNames = listOf("  kotlin ", " compose")
                        println("Trimmed (String::trim): ${'$'}{rawNames.map(String::trim)}")

                        // 4. Bound instance reference: (Int) -> Unit
                        val logger = AuditLogger("QUIZ")
                        passed.forEach(logger::logScore)
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–3 declare reusable top-level functions.",
                    "Lines 17–19 pass `::isPassingGrade` and `::doubleScore` directly with zero wrapper `{ ... }`.",
                    "Line 22 passes `::sumPair` wherever `(Int, Int) -> Int` is expected.",
                    "Line 26 transforms strings cleanly with unbound `String::trim`.",
                    "Lines 29–30 bind `logger`'s `logScore` method to each passing item cleanly.",
                ),
                expectedOutput = """
                    Passed (::isPassingGrade): [78, 92, 85]
                    Doubled (::doubleScore): [156, 184, 170]
                    runBinary(::sumPair): 20
                    Trimmed (String::trim): [kotlin, compose]
                    [QUIZ] Recorded score: 78
                    [QUIZ] Recorded score: 92
                    [QUIZ] Recorded score: 85
                """,
                androidExample = """
                    // Cleanest Jetpack Compose event wiring using bound ViewModel reference:
                    // QuizScreen(onRetryQuiz = viewModel::retryQuiz, onNextLesson = onNavigateNext)
                """,
                realWorldUseCase = "Compose UI callbacks (`viewModel::onBookmarkToggle`), validation registries, and stream transformation pipelines.",
                commonMistakes = listOf(
                    "Putting parentheses on a reference (`::isPassingGrade()`), which tries to call it instead of referencing it!",
                    "Using `{ viewModel.onTap() }` when `viewModel::onTap` captures intention cleanly without an extra lambda wrapper.",
                ),
                debuggingGuide = listOf(
                    "Note that bound references (`viewModel::onTap`) are guaranteed equal (`==`) across Compose recompositions for the same receiver instance!",
                ),
                exerciseTitle = "Convert Lambda Wrappers to Function References",
                exercisePrompt = "Rewrite `listOf(\" a \", \" b \").map { it.trim() }.map { it.uppercase() }` using `String::trim` and `String::uppercase`.",
                exerciseStarterCode = """
                    fun main() {
                        val cleaned = listOf(" a ", " b ")
                            .map { it.trim() }
                            .map { it.uppercase() }
                        println(cleaned)
                    }
                """,
                exerciseHint = "`.map(String::trim).map(String::uppercase)`.",
                exerciseSolution = """
                    fun main() {
                        val cleaned = listOf(" a ", " b ")
                            .map(String::trim)
                            .map(String::uppercase)
                        println(cleaned)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use `::topLevelFun`, `Class::memberFun`, and `instance::memberFun` whenever a matching function already exists.",
                    "Never wrap an existing single-call function inside `{ fn(it) }` unnecessarily.",
                ),
                references = listOf("Kotlin Docs: Function References"),
                topics = listOf(
                    "Top-Level & Unbound References" to "`::fn` and `Type::method`.",
                    "Bound Instance References" to "`instance::method` for clean ViewModel/Compose callbacks.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Given `val logger = AuditLogger(\"APP\")`, what is the function type of `logger::logScore`?",
                        options = listOf("(AuditLogger, Int) -> Unit", "(Int) -> Unit", "() -> Unit", "(String) -> Unit"),
                        correctIndices = setOf(1),
                        explanation = "Because `logger` is already bound, `logger::logScore` only needs `(Int) -> Unit`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the type of the unbound reference `String::trim`?",
                        options = listOf("() -> String", "(String) -> String", "(Char) -> String", "(String) -> Unit"),
                        correctIndices = setOf(1),
                        explanation = "An unbound member reference expects the receiver (`String`) as its first parameter.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `scores.filter(::isPassingGrade)` and `scores.filter { isPassingGrade(it) }` express the exact same behavior.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True, and `::isPassingGrade` is cleaner with zero extra wrapper lambda.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `scores.filter(::isPassingGrade())` fail?",
                        options = listOf(
                            "`filter` doesn't accept references",
                            "`()` invokes the function immediately instead of passing a function reference",
                            "Needs `this::`",
                            "Missing `it`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Pass `::isPassingGrade` without `()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why are bound references like `viewModel::toggleBookmark` popular in Jetpack Compose?",
                        options = listOf(
                            "They run on background threads",
                            "They are concise, avoid allocating fresh lambdas on every recomposition, and maintain stable equality",
                            "Compose rejects lambdas",
                            "Required by `Button`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Bound references improve Compose stability and readability.",
                    ),
                ),
                previousLessonId = "kt-lesson-094",
                nextLessonId = "kt-lesson-096",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 22,
            title = "Function References (::) & Bound Methods",
            description = "Top-level, unbound member, and bound instance Function Reference Examples.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module23(): CourseModule {
        val modId = "kt-level-05-module-23"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-096",
                moduleId = modId,
                orderIndex = 23,
                title = "inline, noinline & crossinline Lambdas",
                shortDescription = "Understand how `inline` eliminates lambda object allocations and when `noinline` / `crossinline` apply.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain the runtime allocation cost of non-inline higher-order functions on the JVM.",
                    "Apply `inline` to small higher-order utilities like timing or guard wrappers.",
                    "Know when `noinline` (storing lambda) and `crossinline` (nested thread/object) are needed.",
                ),
                introduction = "Whenever you pass a lambda into a regular higher-order function, the JVM creates a `Function` object and invokes a virtual call. Marking small utilities `inline` copies both function and lambda code straight into the call site!",
                theory = """
                    • `inline fun timed(block: () -> Unit)`: Compiler copies `timed`'s bytecode AND `block`'s body right at the call site—**zero lambda object overhead**!
                    • Side effect of `inline`: allows **non-local `return`** (an unqualified `return` inside `forEach { if (it == 0) return }` exits the enclosing function, NOT just `forEach`—use `return@forEach` for local skip!).
                    • `noinline`: Keep a specific lambda parameter un-inlined so you can store it in a variable or pass it to a non-inline function.
                    • `crossinline`: Allow inlining while forbidding non-local `return` (needed when invoking the lambda inside a nested object or thread callback).
                """,
                definitions = listOf(
                    "inline Function" to "A function whose body and lambda parameters are expanded directly into call sites at compile time.",
                    "Non-Local Return" to "A bare `return` inside an `inline` lambda that returns from the outer enclosing named function.",
                ),
                syntax = """
                    inline fun runMeasured(tag: String, block: () -> Unit) {
                        val start = System.nanoTime()
                        block()
                        println("${'$'}tag took ${'$'}{(System.nanoTime() - start) / 1000} us")
                    }
                """,
                syntaxSymbols = listOf(
                    "inline" to "Inlines higher-order call and lambda bytecode at call site.",
                    "noinline" to "Prevents one lambda parameter from being inlined (allows storing it).",
                    "crossinline" to "Forbids non-local returns inside an inlined lambda.",
                ),
                codeTitle = "Zero-Overhead Inline Wrapper & Non-Local Return Control",
                filePath = "src/main/kotlin/level05/InlineLambdas.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    inline fun executeStep(name: String, block: () -> Unit) {
                        println("[Start] ${'$'}name")
                        block()
                        println("[End] ${'$'}name")
                    }

                    inline fun splitHandlers(
                        immediate: () -> Unit,
                        noinline storedCallback: () -> Unit,
                    ): () -> Unit {
                        immediate()
                        return storedCallback // allowed ONLY because `storedCallback` is noinline!
                    }

                    fun findFirstNegative(nums: List<Int>): Int? {
                        nums.forEach { n ->
                            if (n < 0) return n // non-local return directly exits `findFirstNegative`!
                        }
                        return null
                    }

                    fun main() {
                        executeStep("Warmup") { println("Running zero-allocation block") }
                        val saved = splitHandlers(
                            immediate = { println("Ran inline immediately") },
                            storedCallback = { println("Ran stored noinline later") },
                        )
                        saved()
                        println("First negative: ${'$'}{findFirstNegative(listOf(4, 9, -3, 7))}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–5 declare an `inline` wrapper eliminating `Function0` allocation at call sites.",
                    "Lines 7–13 mark `storedCallback` as `noinline` so it can be returned as an object.",
                    "Lines 15–20 use non-local `return n` inside `forEach` (which works ONLY because `forEach` is `inline`!).",
                ),
                expectedOutput = """
                    [Start] Warmup
                    Running zero-allocation block
                    [End] Warmup
                    Ran inline immediately
                    Ran stored noinline later
                    First negative: -3
                """,
                androidExample = """
                    // Kotlin stdlib's `let`, `apply`, `run`, `forEach`, `filter` are ALL `inline` functions!
                """,
                realWorldUseCase = "Scope functions (`let`, `apply`), `synchronized`, timing/benchmark helpers, and `reified` generic utilities.",
                commonMistakes = listOf(
                    "Putting `inline` on huge 80-line functions or functions with ZERO lambda parameters (compiler warns that inlining regular functions yields negligible gain while bloating bytecode!).",
                    "Writing bare `return` inside `list.forEach { if (skip) return }` thinking it acts like `continue`—it exits your whole outer function! Use `return@forEach`.",
                ),
                debuggingGuide = listOf(
                    "Reserve `inline` strictly for small higher-order functions accepting lambdas (or `reified` type parameters).",
                ),
                exerciseTitle = "Trace return@forEach vs return",
                exercisePrompt = "Use `listOf(1, 2, 3, 4).forEach` with `return@forEach` to print only odd numbers (`1` and `3`), followed by `\"Done\"`.",
                exerciseStarterCode = """
                    fun main() {
                        listOf(1, 2, 3, 4).forEach { n ->
                            // Skip even numbers with return@forEach
                            println(n)
                        }
                        println("Done")
                    }
                """,
                exerciseHint = "`if (n % 2 == 0) return@forEach`.",
                exerciseSolution = """
                    fun main() {
                        listOf(1, 2, 3, 4).forEach { n ->
                            if (n % 2 == 0) return@forEach
                            println(n)
                        }
                        println("Done")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`inline` optimizes small higher-order functions by removing lambda allocations.",
                    "Watch out for non-local `return` inside `inline` lambdas—use `return@label` to skip a single pass.",
                ),
                references = listOf("Kotlin Docs: Inline Functions"),
                topics = listOf(
                    "Inline Bytecode Expansion" to "Eliminating lambda allocation overhead.",
                    "noinline & crossinline" to "Controlling stored and nested lambda behavior.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When is `inline` genuinely beneficial in Kotlin?",
                        options = listOf(
                            "On every getter and math helper",
                            "On small higher-order functions that accept lambda parameters (or `reified` types)",
                            "On 200-line recursive functions",
                            "Only on `main()`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`inline` eliminates lambda object creation and virtual dispatch for small HOFs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What happens in `fun demo() { listOf(1, 2, 3).forEach { if (it == 2) return; print(it) }; print(\"End\") }`?",
                        options = listOf("13End", "1End", "1", "123End"),
                        correctIndices = setOf(2),
                        explanation = "Because `forEach` is `inline`, bare `return` exits `demo()` entirely after printing `1`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: An inlined lambda parameter can be stored into a property or returned directly without marking it `noinline`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Inlined lambdas don't exist as runtime objects; mark it `noinline` to store or return it.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `crossinline` enforce on an inlined lambda parameter?",
                        options = listOf(
                            "Makes it nullable",
                            "Allows inlining inside nested objects/runnables while disallowing non-local `return`",
                            "Disables compilation",
                            "Runs on IO thread",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`crossinline` forbids non-local `return` so the lambda can execute safely inside nested scopes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `return n` exit `findFirstNegative` from inside `nums.forEach { ... }`?",
                        options = listOf(
                            "Every Kotlin lambda allows non-local return",
                            "Because stdlib `forEach` is declared `inline`",
                            "Because `n` is `Int?`",
                            "Special `List` feature",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Non-local `return` is legal ONLY inside `inline` function lambdas.",
                    ),
                ),
                previousLessonId = "kt-lesson-095",
                nextLessonId = "kt-lesson-097",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 23,
            title = "Inline, Noinline & Crossinline",
            description = "Zero-overhead higher-order functions and non-local return rules.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module24(): CourseModule {
        val modId = "kt-level-05-module-24"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-097",
                moduleId = modId,
                orderIndex = 24,
                title = "Compose UI Callbacks vs Pure Kotlin Lambdas",
                shortDescription = "Distinguish pure domain lambdas from Jetpack Compose event callbacks and build Reusable Android Callback Examples.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Contrast pure Kotlin computation lambdas (`(Int) -> Int`, `(String) -> Boolean`) with Android/Compose UI event callbacks (`() -> Unit`, `(String) -> Unit`).",
                    "Understand state hoisting via callback parameters (`onClick`, `onQueryChange`, `onToggleBookmark`).",
                    "Build Reusable Android Callback Examples cleanly.",
                ),
                introduction = "Beginners often blur *pure functional lambdas* (transforming data cleanly with zero side effects) and *UI event callbacks* (triggering state updates when a user taps a button in Android Jetpack Compose). Seeing both side-by-side makes Android architecture click!",
                theory = """
                    Compare the two distinct roles:
                    1. **Pure Kotlin Lambda** (Data -> Data, ZERO side effects):
                       • `val discount: (Double) -> Double = { it * 0.9 }`
                       • `val isEmailOk: (String) -> Boolean = { '@' in it }`
                       • Runs identically anywhere (JVM tests, server, Android, iOS).

                    2. **Jetpack Compose UI Callback** (User Event -> `Unit` State Action):
                       • `onClick: () -> Unit` (notify parent/ViewModel that user tapped)
                       • `onQueryChange: (String) -> Unit` (send updated text upward in State Hoisting)
                       • `onSelectLevel: (Int) -> Unit` (pass selected ID upward cleanly)
                       • Stateless child composables never own ViewModels directly—they push events UP via callbacks!
                """,
                definitions = listOf(
                    "Pure Lambda" to "A deterministic data/predicate lambda producing an output with zero UI or I/O side effects.",
                    "UI Event Callback" to "A `(...) -> Unit` parameter used in Android/Compose to hoist user clicks and edits upward to a state holder.",
                ),
                syntax = """
                    @Composable
                    fun ReusableActionRow(
                        label: String,
                        onPrimaryClick: () -> Unit,
                        onTextChanged: (String) -> Unit,
                    )
                """,
                syntaxSymbols = listOf(
                    "onClick: () -> Unit" to "Click event notification carrying zero payload.",
                    "onQueryChange: (String) -> Unit" to "Input event hoisting typed text upward.",
                ),
                codeTitle = "Practical Program: Pure Lambdas vs Reusable Android Callback Examples",
                filePath = "src/main/kotlin/level05/ComposeCallbacksVsPureLambdas.kt",
                projectSetupNotes = "Pure-Kotlin runnable simulation modeling Compose State Hoisting callbacks side-by-side with pure functional lambdas.",
                sourceCode = """
                    // Pure Kotlin Lambdas (stateless, deterministic, returns values):
                    val isValidUsername: (String) -> Boolean = { it.trim().length >= 3 }
                    val scoreBonus: (Int) -> Int = { it + 10 }

                    // Reusable Android Callback Holder (mirrors Jetpack Compose State Hoisting):
                    fun renderSearchBarHost(
                        currentQuery: String,
                        validator: (String) -> Boolean,       // Pure predicate lambda
                        onQueryChange: (String) -> Unit,      // Compose-style edit callback
                        onClearClick: () -> Unit,             // Compose-style click callback
                    ) {
                        val status = if (validator(currentQuery)) "Valid" else "Too short"
                        println("UI Render -> query='${'$'}currentQuery' [${'$'}status]")

                        // Simulate user interactions triggering callbacks:
                        onQueryChange("Kotlin")
                        onClearClick()
                    }

                    fun main() {
                        // Pure lambda execution:
                        println("Bonus(80) = ${'$'}{scoreBonus(80)}")

                        // Android callback wiring (host state updates when child fires callbacks):
                        var hostedQuery = "kt"
                        renderSearchBarHost(
                            currentQuery = hostedQuery,
                            validator = isValidUsername,
                            onQueryChange = { updated ->
                                hostedQuery = updated
                                println("ViewModel updated query -> '${'$'}hostedQuery'")
                            },
                            onClearClick = {
                                hostedQuery = ""
                                println("ViewModel cleared query -> '${'$'}hostedQuery'")
                            },
                        )
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–3 define pure side-effect-free computation lambdas returning typed values.",
                    "Lines 6–18 model a reusable component taking BOTH a pure `validator: (String) -> Boolean` AND Android event callbacks `onQueryChange: (String) -> Unit`, `onClearClick: () -> Unit`.",
                    "Lines 26–36 demonstrate state hoisting: state lives in the caller/ViewModel while child UI emits events downward/upward via callbacks.",
                ),
                expectedOutput = """
                    Bonus(80) = 90
                    UI Render -> query='kt' [Too short]
                    ViewModel updated query -> 'Kotlin'
                    ViewModel cleared query -> ''
                """,
                androidExample = """
                    // Real Jetpack Compose Composable in Android:
                    @Composable
                    fun LessonBookmarkButton(
                        isBookmarked: Boolean,
                        onToggleBookmark: () -> Unit, // UI callback hoisting tap event
                    ) {
                        IconButton(onClick = onToggleBookmark) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = "Toggle bookmark",
                            )
                        }
                    }
                """,
                realWorldUseCase = "Every Material 3 Compose component (`Button`, `OutlinedTextField`, `Checkbox`, `SearchBar`) and Android ViewModel event wiring.",
                commonMistakes = listOf(
                    "Passing an entire `AcademyViewModel` into every small card composable instead of passing `onBookmarkClick: () -> Unit` and `onOpenLesson: (String) -> Unit`.",
                    "Performing heavy network or database calls directly inside a composable body instead of triggering callbacks safely.",
                ),
                debuggingGuide = listOf(
                    "Follow Compose's golden rule: **State flows down (`val text: String`), Events flow up (`onTextChange: (String) -> Unit`)**.",
                ),
                exerciseTitle = "Design a Reusable Confirm Bar Signature",
                exercisePrompt = "Write `fun simulateActionDialog(title: String, onConfirm: () -> Unit, onDismiss: () -> Unit)` that invokes `onConfirm()` when `title.isNotBlank()` else `onDismiss()`.",
                exerciseStarterCode = """
                    // Write simulateActionDialog

                    fun main() {
                        simulateActionDialog(
                            title = "Reset Progress",
                            onConfirm = { println("Confirmed!") },
                            onDismiss = { println("Dismissed!") },
                        )
                    }
                """,
                exerciseHint = "`if (title.isNotBlank()) onConfirm() else onDismiss()`.",
                exerciseSolution = """
                    fun simulateActionDialog(
                        title: String,
                        onConfirm: () -> Unit,
                        onDismiss: () -> Unit,
                    ) {
                        if (title.isNotBlank()) onConfirm() else onDismiss()
                    }

                    fun main() {
                        simulateActionDialog(
                            title = "Reset Progress",
                            onConfirm = { println("Confirmed!") },
                            onDismiss = { println("Dismissed!") },
                        )
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Pure lambdas compute values without side effects; UI callbacks (`() -> Unit`, `(T) -> Unit`) hoist user events upward to state holders.",
                    "Prefer clean callback parameters over coupling child composables directly to ViewModels.",
                ),
                references = listOf("Android Docs: State and Jetpack Compose"),
                topics = listOf(
                    "Pure Lambdas vs UI Callbacks" to "Value-producing computation vs `Unit` event hoisting.",
                    "Reusable Android Callbacks" to "`onClick: () -> Unit`, `onQueryChange: (String) -> Unit`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In Jetpack Compose state hoisting, what signature does `onValueChange` typically have on a text field?",
                        options = listOf("() -> String", "(String) -> Unit", "(String) -> Boolean", "() -> Unit"),
                        correctIndices = setOf(1),
                        explanation = "The text field emits the new `String` upward and expects `Unit` in return (`(String) -> Unit`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How does a pure Kotlin lambda differ from an Android `onClick` callback?",
                        options = listOf(
                            "Pure lambdas must return `Unit`",
                            "Pure lambdas deterministically transform inputs to outputs with zero side effects; UI callbacks notify a host of user actions (`-> Unit`)",
                            "UI callbacks cannot take parameters",
                            "Pure lambdas require `@Composable`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Pure functions compute data; UI callbacks trigger side-effecting state updates.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Passing `onToggleBookmark: () -> Unit` instead of an entire `ViewModel` makes Compose cards far easier to preview and reuse.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Decoupled callbacks keep UI components stateless and previewable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `renderSearchBarHost(\"kt\", isValidUsername, ...)`, what status label renders initially?",
                        options = listOf("Valid", "Too short", "Cleared", "Error"),
                        correctIndices = setOf(1),
                        explanation = "`\"kt\"` has length 2 (`< 3`), so `isValidUsername(\"kt\")` returns `false` -> `Too short`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select valid Android/Compose UI callback signatures:",
                        options = listOf(
                            "onClick: () -> Unit",
                            "onQueryChange: (String) -> Unit",
                            "onLessonSelected: (String) -> Unit",
                            "onButtonTap: (Button) -> SQLDatabase",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "UI callbacks accept optional event payloads and return `Unit`.",
                    ),
                ),
                previousLessonId = "kt-lesson-096",
                nextLessonId = "kt-lesson-098",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 24,
            title = "Compose Callbacks vs Pure Lambdas",
            description = "State hoisting callbacks and Reusable Android Callback Examples.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module25(): CourseModule {
        val modId = "kt-level-05-module-25"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-098",
                moduleId = modId,
                orderIndex = 25,
                title = "Level 5 Capstone: Functional Business Rules Pipeline",
                shortDescription = "Combine Level 5 functions, defaults, higher-order operations, filtering, sorting, and references into one cohesive pipeline.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 18,
                objectives = listOf(
                    "Compose clean functional pipelines using `filter`, `map`, `sortedWith`, and `fold`.",
                    "Integrate pure domain functions, function references `::`, and higher-order strategies.",
                    "Prepare seamlessly for Level 6 Object-Oriented Programming.",
                ),
                introduction = "In this Level 5 capstone, we unify all 10 Level 5 practical domains—calculators, validators, student results, discounts, higher-order dispatch, filtering, custom sorting, function references, recursive factorial, and callbacks—into a clean functional scholarship & billing pipeline.",
                theory = """
                    A functional pipeline turns multi-step nested loops into readable top-to-bottom stages:
                    1. **Validate** raw entries with `(T) -> Boolean` predicates
                    2. **Transform** qualifying entries with pure single-expression / defaulted functions
                    3. **Order** results using `sortedWith(compareByDescending...)`
                    4. **Aggregate** totals cleanly via `fold` or notify listeners via `() -> Unit` callbacks!
                """,
                definitions = listOf(
                    "Functional Pipeline" to "Chaining focused pure functions (`filter -> map -> sortedWith -> fold`) cleanly step-by-step.",
                ),
                syntax = """
                    records
                        .filter(::isEligibleStudent)
                        .map { applyScholarshipDiscount(it) }
                        .sortedWith(compareByDescending { it.second })
                """,
                syntaxSymbols = listOf(
                    "::predicate" to "Clean top-level function reference inside a pipeline.",
                ),
                codeTitle = "Capstone: Functional Scholarship & Tuition Pipeline",
                filePath = "src/main/kotlin/level05/FunctionalPipelineCapstone.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun isPassingScore(score: Int): Boolean = score >= 75

                    fun computeTuitionAfterAid(
                        baseTuition: Double = 1000.0,
                        score: Int,
                        bonusFlat: Double = 50.0,
                    ): Double {
                        val aidRate = if (score >= 90) 0.40 else 0.20
                        return ((baseTuition * (1.0 - aidRate)) - bonusFlat).coerceAtLeast(0.0)
                    }

                    fun processEnrollments(
                        applicants: List<Pair<String, Int>>,
                        filterRule: (Int) -> Boolean,
                        onComplete: (Int) -> Unit,
                    ) {
                        val qualified = applicants
                            .filter { (_, score) -> filterRule(score) }
                            .map { (name, score) ->
                                Triple(name, score, computeTuitionAfterAid(score = score))
                            }
                            .sortedWith(
                                compareByDescending<Triple<String, Int, Double>> { it.second }
                                    .thenBy { it.first }
                            )

                        qualified.forEach { (name, score, fee) ->
                            println("Approved: ${'$'}name | Score=${'$'}score | Net Tuition=$${'$'}fee")
                        }

                        val totalRevenue = qualified.fold(0.0) { acc, item -> acc + item.third }
                        println("Projected Revenue: $${'$'}totalRevenue")
                        onComplete(qualified.size)
                    }

                    fun main() {
                        val batch = listOf("Rohan" to 92, "Diya" to 68, "Ananya" to 92, "Vikram" to 81)
                        processEnrollments(
                            applicants = batch,
                            filterRule = ::isPassingScore,
                            onComplete = { count -> println("Pipeline finished: ${'$'}count approved.") },
                        )
                    }
                """,
                lineByLine = listOf(
                    "Line 1 defines a reusable `::isPassingScore` predicate reference.",
                    "Lines 3–10 apply default parameters + named arguments to compute net tuition cleanly.",
                    "Lines 12–34 accept BOTH a pure `filterRule: (Int) -> Boolean` AND an event callback `onComplete: (Int) -> Unit`.",
                    "Lines 17–25 chain `filter -> map -> sortedWith` cleanly, then `fold` calculates projected revenue.",
                ),
                expectedOutput = """
                    Approved: Ananya | Score=92 | Net Tuition=$550.0
                    Approved: Rohan | Score=92 | Net Tuition=$550.0
                    Approved: Vikram | Score=81 | Net Tuition=$750.0
                    Projected Revenue: $1850.0
                    Pipeline finished: 3 approved.
                """,
                androidExample = null,
                realWorldUseCase = "Billing pipelines, report exporters, ViewModel state projection chains, and functional domain rules.",
                commonMistakes = listOf(
                    "Notice how `Pair`/`Triple` start getting awkward once records hold 3+ fields (`it.third` isn't self-documenting!)—that motivates **Level 6: Object-Oriented Programming & Classes**!",
                ),
                debuggingGuide = listOf(
                    "When a pipeline breaks, inspect intermediate output after `.filter` and `.map` using `.also { println(it) }` or dedicated helper logs.",
                ),
                exerciseTitle = "Compute Average Approved Score",
                exercisePrompt = "Write a single-expression helper `fun averageScores(scores: List<Int>): Double` using `fold(0)` and guarding `scores.isEmpty()`.",
                exerciseStarterCode = """
                    // Write averageScores using fold

                    fun main() {
                        println(averageScores(listOf(92, 92, 81)))
                    }
                """,
                exerciseHint = "`if (scores.isEmpty()) 0.0 else scores.fold(0) { acc, s -> acc + s }.toDouble() / scores.size`.",
                exerciseSolution = """
                    fun averageScores(scores: List<Int>): Double =
                        if (scores.isEmpty()) 0.0 else scores.fold(0) { acc, s -> acc + s }.toDouble() / scores.size

                    fun main() {
                        println(averageScores(listOf(92, 92, 81)))
                    }
                """,
                miniProject = "Capstone Project: Refactor `Triple<String, Int, Double>` mentally to see why Level 6 introduces custom `class` / `data class` domain models!",
                summary = listOf(
                    "You completed all 25 modules of Level 5 (Functions and Lambda Expressions)!",
                    "Next Level: Level 6 — Object-Oriented Programming (`kt-level-06`).",
                ),
                references = listOf("Next Level: Level 6 — Object-Oriented Programming (`kt-level-06`)"),
                topics = listOf(
                    "Functional Composition" to "Chaining `filter`, `map`, `sortedWith`, and `fold`.",
                    "Bridge to OOP" to "Why domain classes replace fragile `Pair`/`Triple` tuples in Level 6.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In the capstone output, why does `Ananya (92)` appear before `Rohan (92)`?",
                        options = listOf(
                            "Higher score",
                            "Scores are tied at 92, and `.thenBy { it.first }` orders names alphabetically",
                            "Input list order",
                            "Lower tuition",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Secondary `.thenBy { it.first }` breaks ties alphabetically.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which argument uses a top-level function reference in `main()`?",
                        options = listOf("`applicants = batch`", "`filterRule = ::isPassingScore`", "`score = score`", "`onComplete = { ... }`"),
                        correctIndices = setOf(1),
                        explanation = "`::isPassingScore` passes the named function directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `computeTuitionAfterAid(score = 90)` works without specifying `baseTuition` or `bonusFlat` because both have default values.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Default arguments plus named argument `score = 90` skip unneeded defaults cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `Triple<String, Int, Double>` a clue that a `class` (Level 6) is needed next?",
                        options = listOf(
                            "`Triple` only holds numbers",
                            "Positional properties `.first`, `.second`, `.third` hide domain meaning compared to `.name`, `.score`, `.netTuition`",
                            "`Triple` cannot be sorted",
                            "`Triple` isn't part of Kotlin",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Domain classes give every field meaningful names, validation, and cohesive methods.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all Level 5 concepts demonstrated together in `processEnrollments`:",
                        options = listOf(
                            "Higher-order function parameters (`filterRule`, `onComplete`)",
                            "Default & named parameters (`computeTuitionAfterAid`)",
                            "Collection filtering, mapping, multi-key sorting, and folding",
                            "Callable function reference (`::isPassingScore`)",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "The capstone brings all core Level 5 tools together cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-097",
                nextLessonId = "kt-lesson-099",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 25,
            title = "Capstone: Functional Pipeline",
            description = "Combining higher-order functions, defaults, sorting, folding, and references.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
