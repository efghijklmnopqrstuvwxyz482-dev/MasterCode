package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level4ContentPart1 {

    fun buildModules1To8(): List<CourseModule> = listOf(
        module01(),
        module02(),
        module03(),
        module04(),
        module05(),
        module06(),
        module07(),
        module08(),
    )

    private fun module01(): CourseModule {
        val modId = "kt-level-04-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-059",
                moduleId = modId,
                orderIndex = 1,
                title = "Why Loops Exist & Iteration Thinking",
                shortDescription = "Understand repetitive computation, loop invariants, and step-by-step iteration traces.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Explain why manual copy-paste statements fail for dynamic or large repetitions.",
                    "Identify the four pillars of every loop: initialization, condition, body, and state update.",
                    "Trace iteration state step-by-step using a dry-run table.",
                ),
                introduction = "When a task must run 5, 500, or N user-supplied times, duplicating code is brittle and impossible for unknown counts. Loops let Kotlin execute a single block repeatedly while updating state cleanly on each pass.",
                theory = """
                    Every well-formed loop has four essential elements:
                    1. Initialization: Starting state before iteration begins (e.g., `var step = 1`).
                    2. Condition (Guard): Boolean expression checked to decide whether another pass executes.
                    3. Loop Body: Statements performed on each pass (iteration).
                    4. State Update (Progression): Modification that moves the loop toward its exit condition.

                    Step-by-step execution trace example (`for (i in 1..4)` accumulating `sum += i`):
                    • Start: `sum = 0`
                    • Pass 1 (`i = 1`): `1 <= 4` true -> `sum = 0 + 1 = 1`
                    • Pass 2 (`i = 2`): `2 <= 4` true -> `sum = 1 + 2 = 3`
                    • Pass 3 (`i = 3`): `3 <= 4` true -> `sum = 3 + 3 = 6`
                    • Pass 4 (`i = 4`): `4 <= 4` true -> `sum = 6 + 4 = 10`
                    • Exit: range exhausted -> prints `10`.
                """,
                definitions = listOf(
                    "Iteration" to "A single execution pass of the statements inside a loop body.",
                    "Loop Variable" to "A variable (such as `i` or `attempt`) tracking progress across passes.",
                    "Termination Condition" to "The Boolean rule guaranteeing that the loop eventually stops.",
                ),
                syntax = """
                    for (item in collectionOrRange) {
                        // Repeated body
                    }
                """,
                syntaxSymbols = listOf(
                    "for" to "Iterates sequentially over ranges, arrays, strings, or collections.",
                    "in" to "Binds each successive element from the iterable to the loop variable.",
                    "{ }" to "Defines the repeated loop body scope.",
                ),
                codeTitle = "Dry-Run Trace: Tracking Iteration State",
                filePath = "src/main/kotlin/level04/IterationThinking.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        val totalTasks = 4
                        var completed = 0

                        for (step in 1..totalTasks) {
                            completed += 1
                            println("Pass ${'$'}step -> completed=${'$'}completed / ${'$'}totalTasks")
                        }

                        println("Loop exited cleanly. Final completed = ${'$'}completed")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–3 initialize the target count and mutable accumulator `completed`.",
                    "Line 5 starts a `for` loop binding `step` to 1, 2, 3, then 4.",
                    "Line 6 updates `completed` on each pass.",
                    "Line 7 prints the live trace snapshot for every pass.",
                    "Line 10 runs once after all 4 iterations finish.",
                ),
                expectedOutput = """
                    Pass 1 -> completed=1 / 4
                    Pass 2 -> completed=2 / 4
                    Pass 3 -> completed=3 / 4
                    Pass 4 -> completed=4 / 4
                    Loop exited cleanly. Final completed = 4
                """,
                androidExample = """
                    // In Jetpack Compose, rendering dynamic rows uses iteration concepts (e.g. repeat / items):
                    Column {
                        repeat(3) { index ->
                            Text("Module Checkpoint #${'$'}{index + 1}")
                        }
                    }
                """,
                realWorldUseCase = "Batch uploading queued analytics events, processing shopping cart line items, or animating countdown steps.",
                commonMistakes = listOf(
                    "Declaring accumulator `var sum = 0` inside the loop body, resetting it to zero on every iteration.",
                    "Forgetting to update the loop condition in a `while` loop.",
                ),
                debuggingGuide = listOf(
                    "Write a 4-column trace table (`pass`, `loopVar`, `condition`, `accumulator`) on paper or log statements when loop output is off by one.",
                ),
                exerciseTitle = "Trace a 5-Step Progress Counter",
                exercisePrompt = "Write a `for` loop from `1..5` that prints `Step X of 5` on each iteration.",
                exerciseStarterCode = """
                    fun main() {
                        // Print Step 1 of 5 through Step 5 of 5
                    }
                """,
                exerciseHint = "Use `for (step in 1..5)` with `println(\"Step ${'$'}step of 5\")`.",
                exerciseSolution = """
                    fun main() {
                        for (step in 1..5) {
                            println("Step ${'$'}step of 5")
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Loops automate repetition safely via initialization, guard condition, body, and progression.",
                    "Accumulators must be initialized outside the loop.",
                ),
                references = listOf("Kotlin Docs: Control Flow — Loops"),
                topics = listOf(
                    "Iteration Anatomy" to "Initialization, condition, body, and progression.",
                    "Execution Traces" to "Tracking variables across passes cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Where should an accumulator variable like `sum` be declared before a loop?",
                        options = listOf(
                            "Inside the last line of the loop body",
                            "Before the loop starts",
                            "Inside the `for` header",
                            "Inside an `else` clause",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Declaring an accumulator before the loop ensures it retains values across passes instead of resetting every iteration.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Every safe loop must have a progression mechanism that eventually terminates it (or an explicit exit).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Without progression or an exit condition, a loop runs indefinitely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How many lines does `for (i in 1..3) println(i)` print?",
                        options = listOf("2", "3", "4", "0"),
                        correctIndices = setOf(1),
                        explanation = "`1..3` includes 1, 2, and 3—three iterations total.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What is wrong with `for (i in 1..4) { var sum = 0; sum += i }`?",
                        options = listOf(
                            "Ranges cannot use `4`",
                            "`sum` is recreated and reset to 0 on every pass",
                            "`+=` is invalid in loops",
                            "Nothing is wrong",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`var sum = 0` inside the loop body wipes the running total each iteration.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select the core components of a loop:",
                        options = listOf(
                            "Initial state",
                            "Continuation condition",
                            "Loop body",
                            "State progression toward termination",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All four elements define structured iteration.",
                    ),
                ),
                previousLessonId = "kt-lesson-058",
                nextLessonId = "kt-lesson-060",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 1,
            title = "Iteration Thinking & Loop Anatomy",
            description = "Core mechanics of repetition, accumulators, and execution tracing.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-04-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-060",
                moduleId = modId,
                orderIndex = 2,
                title = "for Loops with Ranges & Progressions",
                shortDescription = "Master `..`, `until`, `..<`, `downTo`, and `step` with Multiplication Tables and Sum of Natural Numbers.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Iterate inclusive (`..`), half-open (`until` / `..<`), and descending (`downTo`) ranges.",
                    "Apply `step` to skip values cleanly in arithmetic progressions.",
                    "Build Multiplication Tables and Sum of Natural Numbers programs.",
                ),
                introduction = "Kotlin replaces error-prone C-style `for (int i = 0; i < n; i++)` headers with declarative progressions: `..`, `until`, `..<`, `downTo`, and `step`.",
                theory = """
                    Kotlin range builders:
                    • `1..5` -> 1, 2, 3, 4, 5 (inclusive end)
                    • `0 until 5` or `0..<5` -> 0, 1, 2, 3, 4 (excludes 5; ideal for zero-based indices)
                    • `5 downTo 1` -> 5, 4, 3, 2, 1 (reverse progression; `5..1` is EMPTY!)
                    • `0..10 step 2` -> 0, 2, 4, 6, 8, 10 (positive step only!)

                    Practical Trace — Sum of Natural Numbers (`1..5`):
                    `total` goes `0 -> 1 -> 3 -> 6 -> 10 -> 15`.
                """,
                definitions = listOf(
                    "Progression" to "An ordered arithmetic sequence (`IntProgression`) with start, endInclusive, and non-zero step.",
                    "Half-Open Range" to "A range excluding the upper bound (`0 until size` or `0..<size`).",
                ),
                syntax = """
                    for (i in 1..10) { }
                    for (i in 0 until count) { }
                    for (i in 10 downTo 1 step 2) { }
                """,
                syntaxSymbols = listOf(
                    ".." to "Inclusive range operator (`rangeTo`).",
                    "until / ..<" to "Excludes the right boundary.",
                    "downTo" to "Descending progression.",
                    "step" to "Positive stride increment/decrement magnitude.",
                ),
                codeTitle = "Practical Programs: Multiplication Table & Sum of Natural Numbers",
                filePath = "src/main/kotlin/level04/RangesAndMultiplication.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        // Program 1: Multiplication Table
                        val tableOf = 7
                        println("=== Multiplication Table of ${'$'}tableOf ===")
                        for (multiplier in 1..10) {
                            println("${'$'}tableOf x ${'$'}multiplier = ${'$'}{tableOf * multiplier}")
                        }

                        // Program 2: Sum of Natural Numbers
                        val n = 10
                        var naturalSum = 0
                        for (num in 1..n) {
                            naturalSum += num
                        }
                        println("Sum of first ${'$'}n natural numbers = ${'$'}naturalSum")

                        // Countdown with step
                        print("Countdown: ")
                        for (sec in 10 downTo 2 step 2) {
                            print("${'$'}sec ")
                        }
                        println("Go!")
                    }
                """,
                lineByLine = listOf(
                    "Lines 4–7 print the 7-times table cleanly using `1..10`.",
                    "Lines 11–15 accumulate natural numbers `1` through `10` into `naturalSum` (= 55).",
                    "Lines 19–22 step downward `10, 8, 6, 4, 2` using `downTo` and `step 2`.",
                ),
                expectedOutput = """
                    === Multiplication Table of 7 ===
                    7 x 1 = 7
                    7 x 2 = 14
                    7 x 3 = 21
                    7 x 4 = 28
                    7 x 5 = 35
                    7 x 6 = 42
                    7 x 7 = 49
                    7 x 8 = 56
                    7 x 9 = 63
                    7 x 10 = 70
                    Sum of first 10 natural numbers = 55
                    Countdown: 10 8 6 4 2 Go!
                """,
                androidExample = null,
                realWorldUseCase = "Generating calendar day grids, pagination page numbers, retry countdown timers, and tabular reports.",
                commonMistakes = listOf(
                    "Writing `for (i in 10..1)` expecting a countdown—`10..1` produces 0 iterations; use `10 downTo 1`.",
                    "Passing a negative number to `step -2`; Kotlin throws `IllegalArgumentException` because `step` must always be positive.",
                ),
                debuggingGuide = listOf(
                    "Verify loop bounds on boundary size `0` and `1`: `0 until 0` safely runs 0 times, whereas `0..0` runs once.",
                ),
                exerciseTitle = "Even Numbers Sum Calculator",
                exercisePrompt = "Compute and print the sum of even numbers from `2` to `20` using `step 2`.",
                exerciseStarterCode = """
                    fun main() {
                        var evenSum = 0
                        // Use 2..20 step 2
                        println(evenSum)
                    }
                """,
                exerciseHint = "`for (n in 2..20 step 2) { evenSum += n }`.",
                exerciseSolution = """
                    fun main() {
                        var evenSum = 0
                        for (n in 2..20 step 2) {
                            evenSum += n
                        }
                        println(evenSum)
                    }
                """,
                miniProject = "Practical Lab: Print formatted multiplication tables for numbers 2 through 5 alongside the running sum of products.",
                summary = listOf(
                    "Use `..` for inclusive ends, `until` / `..<` for zero-based upper bounds, and `downTo` for reverse loops.",
                    "`step` strictly accepts positive integers.",
                ),
                references = listOf("Kotlin Docs: Ranges and Progressions"),
                topics = listOf(
                    "Inclusive vs Half-Open Ranges" to "`1..n` vs `0 until n`.",
                    "Reverse & Stepped Loops" to "`downTo` and `step`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `for (i in 5..1) print(i)` output?",
                        options = listOf("54321", "12345", "Nothing (empty output)", "Compile error"),
                        correctIndices = setOf(2),
                        explanation = "`5..1` is an empty ascending range (`5 <= 1` is false), so the loop executes 0 times.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which call fails at runtime with `IllegalArgumentException`?",
                        options = listOf(
                            "for (x in 10 downTo 1 step 2) {}",
                            "for (x in 10 downTo 1 step -2) {}",
                            "for (x in 0 until 5) {}",
                            "for (x in 1..1) {}",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`step` must always be positive even when combined with `downTo`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which loop prints `0 1 2 3`?",
                        options = listOf("0..4", "0 until 4", "4 downTo 0", "1 until 4"),
                        correctIndices = setOf(1),
                        explanation = "`0 until 4` visits `0, 1, 2, 3` and excludes `4`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `0..<n` is Kotlin's modern operator equivalent of `0 until n`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Kotlin introduced `..<` for concise half-open ranges.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In the Sum of Natural Numbers loop up to `n = 5`, what is `naturalSum` after `num = 3` completes?",
                        options = listOf("3", "5", "6", "10"),
                        correctIndices = setOf(2),
                        explanation = "`1 + 2 + 3 = 6`.",
                    ),
                ),
                previousLessonId = "kt-lesson-059",
                nextLessonId = "kt-lesson-061",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 2,
            title = "for Loops, Ranges & Progressions",
            description = "Inclusive/exclusive ranges, step strides, Multiplication Table & Sum of Natural Numbers.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-04-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-061",
                moduleId = modId,
                orderIndex = 3,
                title = "Iterating Collections, Indices & Strings",
                shortDescription = "Traverse Lists, Arrays, and String characters safely using element loops, `.indices`, and `.withIndex()`.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Iterate directly over elements without manual index arithmetic.",
                    "Access both position and value cleanly via `.indices` and `.withIndex()`.",
                    "Scan characters inside a `String` for counting or validation.",
                ),
                introduction = "Most real loops iterate over lists of items—courses, quiz questions, characters in an email—rather than plain numbers.",
                theory = """
                    Kotlin provides three idiomatic ways to traverse sequences:
                    1. Value-only: `for (item in items)` — safest when index is unneeded.
                    2. Index-only: `for (i in items.indices)` — avoids `IndexOutOfBoundsException` from `0..items.size` mistakes.
                    3. Destructured pair: `for ((index, value) in items.withIndex())` — gives both cleanly!

                    `String` is also directly iterable char-by-char (`for (ch in text)`), letting us count vowels, digits, or spaces without slicing.
                """,
                definitions = listOf(
                    ".indices" to "An `IntRange` from `0` to `lastIndex` (`0 until size`), safe even for empty lists.",
                    ".withIndex()" to "Returns `IndexedValue(index, value)` pairs supporting destructuring `(idx, item)`.",
                ),
                syntax = """
                    for (lang in languages) { }
                    for (i in languages.indices) { }
                    for ((index, lang) in languages.withIndex()) { }
                """,
                syntaxSymbols = listOf(
                    "(index, item)" to "Destructuring declaration unpacking index and element.",
                    ".indices" to "Safe valid index range of an array, list, or string.",
                ),
                codeTitle = "Traversing Lists and Counting Vowels in a String",
                filePath = "src/main/kotlin/level04/CollectionAndStringLoops.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        val modules = listOf("Ranges", "While", "Do-While", "Break")

                        for ((index, name) in modules.withIndex()) {
                            println("${'$'}{index + 1}. Module: ${'$'}name")
                        }

                        val title = "CodeMaster Academy"
                        var vowelCount = 0
                        for (ch in title.lowercase()) {
                            if (ch in setOf('a', 'e', 'i', 'o', 'u')) {
                                vowelCount++
                            }
                        }
                        println("Vowels in '${'$'}title': ${'$'}vowelCount")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 creates an immutable list of 4 strings.",
                    "Lines 4–6 unpack `(index, name)` via `.withIndex()` and print 1-based numbering.",
                    "Lines 9–14 inspect every lowercase character in `title` and increment `vowelCount` (= 7).",
                ),
                expectedOutput = """
                    1. Module: Ranges
                    2. Module: While
                    3. Module: Do-While
                    4. Module: Break
                    Vowels in 'CodeMaster Academy': 7
                """,
                androidExample = """
                    // Counting completed modules in an Academy Course list:
                    var completedCount = 0
                    for (module in course.modules) {
                        if (module.status == ContentAvailabilityStatus.ACTIVE) completedCount++
                    }
                """,
                realWorldUseCase = "Validating password character classes, numbering leaderboard rows, and scanning CSV tokens.",
                commonMistakes = listOf(
                    "Writing `for (i in 0..list.size)` which crashes with `IndexOutOfBoundsException` at `i == list.size`.",
                    "Manually maintaining `var i = 0; i++` inside `for (item in list)` instead of `.withIndex()`.",
                ),
                debuggingGuide = listOf(
                    "Replace `0..list.size - 1` with `list.indices` so empty lists never fail.",
                ),
                exerciseTitle = "Digit Character Counter",
                exercisePrompt = "Iterate over `val code = \"KT2026L4\"` and count how many characters satisfy `ch.isDigit()`.",
                exerciseStarterCode = """
                    fun main() {
                        val code = "KT2026L4"
                        var digits = 0
                        // Loop over code
                        println("Digits: ${'$'}digits")
                    }
                """,
                exerciseHint = "`for (ch in code) { if (ch.isDigit()) digits++ }`.",
                exerciseSolution = """
                    fun main() {
                        val code = "KT2026L4"
                        var digits = 0
                        for (ch in code) {
                            if (ch.isDigit()) digits++
                        }
                        println("Digits: ${'$'}digits")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Prefer `for (x in items)`, `items.indices`, and `items.withIndex()` over error-prone manual bounds.",
                    "Strings iterate character by character cleanly.",
                ),
                references = listOf("Kotlin Stdlib: Iterable.withIndex"),
                topics = listOf(
                    "Safe Index Loops" to "`.indices` eliminates off-by-one crashes.",
                    "Indexed Destructuring" to "`withIndex()` for position + value.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which loop throws `IndexOutOfBoundsException` on `val list = listOf(10, 20)`?",
                        options = listOf(
                            "for (i in list.indices) println(list[i])",
                            "for (i in 0..list.size) println(list[i])",
                            "for (x in list) println(x)",
                            "for ((i, x) in list.withIndex()) println(x)",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`0..list.size` includes index `2`, which is out of bounds for a 2-element list (`0, 1`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What type does each character `ch` have in `for (ch in \"Kotlin\")`?",
                        options = listOf("String", "Char", "Int", "Byte"),
                        correctIndices = setOf(1),
                        explanation = "Iterating a `String` yields `Char` elements.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `emptyList<String>().indices.count()` return?",
                        options = listOf("-1", "0", "1", "Throws exception"),
                        correctIndices = setOf(1),
                        explanation = "`indices` on an empty list is `0..-1`, which safely performs 0 iterations.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `for ((idx, v) in items.withIndex())` provides both index and item without manual counters.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `withIndex()` pairs each index with its item.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `for (item in items)` preferred when index isn't needed?",
                        options = listOf(
                            "Shorter, cleaner, and impossible to make an index bounds error",
                            "Automatically sorts items",
                            "Modifies the list in place",
                            "Runs on a background thread",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Direct element iteration removes index arithmetic entirely.",
                    ),
                ),
                previousLessonId = "kt-lesson-060",
                nextLessonId = "kt-lesson-062",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 3,
            title = "Iterating Collections, Indices & Strings",
            description = "Element loops, `.indices`, `.withIndex()`, and character traversal.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-04-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-062",
                moduleId = modId,
                orderIndex = 4,
                title = "while Loops & Condition-Controlled Repetition",
                shortDescription = "Use `while` when iteration counts depend on changing state, including Digit Counting and Reverse a Number.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Differentiate `while` (pre-test unknown count) from `for` (known range/collection).",
                    "Trace `while` division/modulo loops step-by-step.",
                    "Implement Digit Counting and Reverse a Number programs.",
                ),
                introduction = "When you don't know upfront how many steps an algorithm needs—such as shrinking an integer digit by digit or reading until a sentinel—a `while` loop checks its condition before every iteration.",
                theory = """
                    A `while (condition)` loop checks `condition` FIRST:
                    • If `false` initially, the body runs **0 times** (pre-test loop).
                    • Inside the body, you MUST update state so `condition` eventually becomes `false`.

                    Step-by-step Trace — Reverse `1234`:
                    • Init: `n = 1234`, `reversed = 0`
                    • Pass 1: `digit = 4`, `reversed = 0*10 + 4 = 4`, `n = 123`
                    • Pass 2: `digit = 3`, `reversed = 4*10 + 3 = 43`, `n = 12`
                    • Pass 3: `digit = 2`, `reversed = 43*10 + 2 = 432`, `n = 1`
                    • Pass 4: `digit = 1`, `reversed = 432*10 + 1 = 4321`, `n = 0`
                    • Exit: `n > 0` is `false` -> `reversed = 4321`.
                """,
                definitions = listOf(
                    "Pre-Test Loop" to "A loop checking its continuation condition before executing pass #1 (`while`, `for`).",
                    "Sentinel / Termination State" to "The state (like `remaining == 0`) that ends a condition-controlled loop.",
                ),
                syntax = """
                    while (condition) {
                        // Body
                        // Must update state!
                    }
                """,
                syntaxSymbols = listOf(
                    "while" to "Repeats body while condition evaluates to `true`.",
                    "% 10 / / 10" to "Extracts and drops the rightmost base-10 digit.",
                ),
                codeTitle = "Practical Programs: Digit Counting & Reverse a Number",
                filePath = "src/main/kotlin/level04/WhileDigitPrograms.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun countDigits(number: Int): Int {
                        if (number == 0) return 1
                        var n = kotlin.math.abs(number)
                        var count = 0
                        while (n > 0) {
                            n /= 10
                            count++
                        }
                        return count
                    }

                    fun reverseNumber(number: Int): Int {
                        val sign = if (number < 0) -1 else 1
                        var n = kotlin.math.abs(number)
                        var reversed = 0
                        while (n > 0) {
                            val digit = n % 10
                            reversed = reversed * 10 + digit
                            n /= 10
                        }
                        return reversed * sign
                    }

                    fun main() {
                        println("Digits in 48290: ${'$'}{countDigits(48290)}")
                        println("Digits in 0: ${'$'}{countDigits(0)}")
                        println("Reverse of 12345: ${'$'}{reverseNumber(12345)}")
                        println("Reverse of -904: ${'$'}{reverseNumber(-904)}")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 handles `0` explicitly because `0` has 1 digit, whereas `while (n > 0)` wouldn't run.",
                    "Lines 5–8 repeatedly integer-divide `n` by 10 and count passes.",
                    "Lines 16–20 extract `n % 10`, shift `reversed` left by 10, and strip the last digit with `n /= 10`.",
                    "Line 21 preserves the negative sign if the input was negative.",
                ),
                expectedOutput = """
                    Digits in 48290: 5
                    Digits in 0: 1
                    Reverse of 12345: 54321
                    Reverse of -904: -409
                """,
                androidExample = null,
                realWorldUseCase = "Binary search convergence, paginated API cursor fetching (`while (nextCursor != null)`), and queue draining.",
                commonMistakes = listOf(
                    "Omitting `n /= 10`, leaving `n > 0` forever `true` (infinite loop).",
                    "Forgetting the special `number == 0` case in digit counting.",
                ),
                debuggingGuide = listOf(
                    "If a `while` loop appears frozen, check immediately which variable inside the `while (...)` condition is updated inside the block.",
                ),
                exerciseTitle = "Sum of Digits with while",
                exercisePrompt = "Write `sumOfDigits(4321)` using a `while` loop to return `10`.",
                exerciseStarterCode = """
                    fun sumOfDigits(number: Int): Int {
                        var n = kotlin.math.abs(number)
                        var sum = 0
                        // Add while loop
                        return sum
                    }

                    fun main() {
                        println(sumOfDigits(4321))
                    }
                """,
                exerciseHint = "Inside `while (n > 0)`, add `n % 10` to `sum`, then set `n /= 10`.",
                exerciseSolution = """
                    fun sumOfDigits(number: Int): Int {
                        var n = kotlin.math.abs(number)
                        var sum = 0
                        while (n > 0) {
                            sum += n % 10
                            n /= 10
                        }
                        return sum
                    }

                    fun main() {
                        println(sumOfDigits(4321))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`while` tests its guard before each pass; 0 iterations occur if initially false.",
                    "`% 10` and `/ 10` drive clean digit-counting and number-reversal algorithms.",
                ),
                references = listOf("Kotlin Docs: While Loops"),
                topics = listOf(
                    "Pre-Test while Loops" to "Condition-controlled repetition.",
                    "Digit Arithmetic" to "Counting and reversing base-10 digits.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the minimum number of times a `while` loop body can execute?",
                        options = listOf("0", "1", "2", "Depends on `break`"),
                        correctIndices = setOf(0),
                        explanation = "Because `while` checks its condition first, an initially `false` condition runs 0 times.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `reverseNumber(120)` return?",
                        options = listOf("120", "21", "021", "12"),
                        correctIndices = setOf(1),
                        explanation = "Digits 0, 2, 1 produce `0*10+2=2`, then `2*10+1=21` as an `Int`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens in `var x = 5; while (x > 0) { println(x) }`?",
                        options = listOf(
                            "Prints 5 once",
                            "Infinite loop printing 5 forever because `x` is never decremented",
                            "Prints 5 to 1",
                            "Compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`x` stays `5`, so `x > 0` never becomes `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `countDigits(0)`, `while (n > 0)` alone without a guard would wrongly return `0`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `0 > 0` is false immediately, so `0` needs special handling to return `1` digit.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does `n % 10` extract for any positive integer `n`?",
                        options = listOf("The leftmost digit", "The rightmost (units) digit", "Half of `n`", "Number of digits"),
                        correctIndices = setOf(1),
                        explanation = "Remainder modulo 10 gives the ones-place digit.",
                    ),
                ),
                previousLessonId = "kt-lesson-061",
                nextLessonId = "kt-lesson-063",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 4,
            title = "while Loops & Digit Algorithms",
            description = "Condition-controlled repetition, digit counting, and reversing numbers.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-04-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-063",
                moduleId = modId,
                orderIndex = 5,
                title = "do-while Loops & Post-Test Flows",
                shortDescription = "Guarantee at-least-once execution for menus and retry loops with Password Retry Simulation & Menu-Driven App.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Contrast `do-while` (post-test, minimum 1 pass) with `while` (pre-test, minimum 0 passes).",
                    "Declare loop control variables outside `do { ... } while (...)` scope cleanly.",
                    "Implement Password Retry Simulation and Menu-Driven Application loops.",
                ),
                introduction = "When displaying a menu or prompting a user for a PIN/password, the prompt must appear at least once before checking whether to repeat. `do-while` captures that flow naturally.",
                theory = """
                    In `do { body } while (condition)`:
                    • `body` runs first unconditionally (guaranteed >= 1 execution).
                    • `condition` is evaluated AFTER the body finishes.
                    • Kotlin uniqueness: unlike Java/C++, variables declared INSIDE the `do { val choice = ... }` block ARE visible in Kotlin's `while (choice != 0)` condition! (Though variables needed after the loop still belong outside.)
                """,
                definitions = listOf(
                    "Post-Test Loop" to "A loop executing its body once before checking whether to repeat (`do-while`).",
                    "Retry Cap" to "A maximum attempt threshold (e.g., 3 PIN tries) preventing unbounded retries.",
                ),
                syntax = """
                    do {
                        // Runs at least once
                    } while (condition)
                """,
                syntaxSymbols = listOf(
                    "do { ... } while (...)" to "Post-test loop guaranteed to run at least once.",
                ),
                codeTitle = "Practical Programs: Password Retry & Menu-Driven Simulation",
                filePath = "src/main/kotlin/level04/DoWhileMenusAndRetries.kt",
                projectSetupNotes = "Standalone Kotlin file using deterministic simulated inputs so execution never blocks.",
                sourceCode = """
                    fun main() {
                        // Program 1: Password Retry Simulation (max 3 attempts)
                        val correctPin = "2468"
                        val enteredPins = listOf("0000", "1234", "2468")
                        var attempt = 0
                        var unlocked = false

                        do {
                            val guess = enteredPins[attempt]
                            attempt++
                            if (guess == correctPin) {
                                unlocked = true
                                println("Attempt ${'$'}attempt: PIN accepted. Vault unlocked!")
                            } else {
                                println("Attempt ${'$'}attempt: Incorrect PIN (${'$'}{3 - attempt} left)")
                            }
                        } while (!unlocked && attempt < enteredPins.size && attempt < 3)

                        if (!unlocked) println("Account temporarily locked.")

                        // Program 2: Menu-Driven Application Loop
                        val simulatedChoices = listOf(1, 2, 0)
                        var cursor = 0
                        var menuChoice: Int
                        do {
                            menuChoice = simulatedChoices[cursor++]
                            when (menuChoice) {
                                1 -> println("[Menu] Viewing Kotlin Progress: 65%")
                                2 -> println("[Menu] Opening Quiz Practice")
                                0 -> println("[Menu] Exiting CodeMaster CLI")
                                else -> println("[Menu] Unknown option ${'$'}menuChoice")
                            }
                        } while (menuChoice != 0 && cursor < simulatedChoices.size)
                    }
                """,
                lineByLine = listOf(
                    "Lines 8–17 attempt authentication at least once and stop as soon as `unlocked` turns `true` or 3 attempts run out.",
                    "Lines 25–33 render and dispatch menu actions until `menuChoice == 0` exits cleanly.",
                ),
                expectedOutput = """
                    Attempt 1: Incorrect PIN (2 left)
                    Attempt 2: Incorrect PIN (1 left)
                    Attempt 3: PIN accepted. Vault unlocked!
                    [Menu] Viewing Kotlin Progress: 65%
                    [Menu] Opening Quiz Practice
                    [Menu] Exiting CodeMaster CLI
                """,
                androidExample = null,
                realWorldUseCase = "Interactive CLI tools, OTP/PIN retry prompts with attempt limits, and network backoff retry loops.",
                commonMistakes = listOf(
                    "Writing `while (!unlocked || attempt < 3)` instead of `&&`—using `||` keeps retrying even after unlocking!",
                    "Putting `do-while` when the initial dataset could be empty (in which case `while` is safer).",
                ),
                debuggingGuide = listOf(
                    "Double-check compound `while (condA && condB)` exit conditions with De Morgan's Law: stop when `unlocked || attempts >= 3` equals continue while `!unlocked && attempts < 3`.",
                ),
                exerciseTitle = "Simulate a 1-to-3 Dice Roll Until 6",
                exercisePrompt = "Using a list of rolls `listOf(2, 5, 6, 1)`, loop with `do-while` until roll `6` is found and print each roll.",
                exerciseStarterCode = """
                    fun main() {
                        val rolls = listOf(2, 5, 6, 1)
                        var idx = 0
                        // Add do-while loop
                    }
                """,
                exerciseHint = "Read `val roll = rolls[idx++]` inside `do { ... } while (roll != 6 && idx < rolls.size)`.",
                exerciseSolution = """
                    fun main() {
                        val rolls = listOf(2, 5, 6, 1)
                        var idx = 0
                        do {
                            val roll = rolls[idx++]
                            println("Rolled: ${'$'}roll")
                        } while (roll != 6 && idx < rolls.size)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`do-while` always executes its body at least once before evaluating the loop guard.",
                    "Kotlin allows `while (...)` to reference variables declared inside its `do` body.",
                ),
                references = listOf("Kotlin Language Spec: do-while loops"),
                topics = listOf(
                    "Post-Test Execution" to "Guaranteed first pass behavior.",
                    "Menu & Retry Loops" to "Capped retries and clean sentinel exit.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the minimum number of times a `do-while` body runs, even when its condition is `false`?",
                        options = listOf("0", "1", "2", "Infinite"),
                        correctIndices = setOf(1),
                        explanation = "`do-while` tests the condition after executing the first pass.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Unlike Java, Kotlin lets the `while (...)` expression of a `do-while` loop see `val` variables declared inside the `do { ... }` block.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin extends the `do` block scope into its trailing `while` condition.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is `while (!unlocked || attempts < 3)` a bug in a PIN retry loop?",
                        options = listOf(
                            "Compile error",
                            "Even when `unlocked == true`, `!unlocked` is false so if `attempts < 3` is true, it keeps prompting!",
                            "Never runs at all",
                            "`!` cannot negate booleans",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Both `!unlocked` AND `attempts < 3` must hold (`&&`) to keep retrying.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How many times does `var x = 10; do { println(x) } while (x < 5)` print?",
                        options = listOf("0", "1", "5", "Infinite"),
                        correctIndices = setOf(1),
                        explanation = "It prints `10` once, sees `10 < 5` is false, and exits.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which loop best fits a console menu where option `0` exits?",
                        options = listOf("`for` over `1..0`", "`do-while`", "Unrolled `if` chain", "`repeat(0)`"),
                        correctIndices = setOf(1),
                        explanation = "A menu must always show at least once, making `do-while` ideal.",
                    ),
                ),
                previousLessonId = "kt-lesson-062",
                nextLessonId = "kt-lesson-064",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 5,
            title = "do-while Loops & Interactive Menus",
            description = "Post-test loops, Password Retry Simulation, and Menu-Driven Application loops.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-04-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-064",
                moduleId = modId,
                orderIndex = 6,
                title = "Loop Safety, Infinite Loops & Guessing Game",
                shortDescription = "Prevent accidental infinite loops, use bounded `while (true)` safely, and build a Number Guessing Game.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Identify common causes of unintended infinite loops (unchanged condition variables, floating-point equality).",
                    "Use bounded safety counters (`maxIterations`) as fail-safes.",
                    "Build a Number Guessing Game with high/low feedback.",
                ),
                introduction = "Infinite loops freeze threads, drain battery, and hang apps. Yet controlled `while (true)` loops with clear `break` exits (game loops, event dispatchers) are useful when structured safely.",
                theory = """
                    Common infinite loop bugs:
                    1. Missing update: `var i = 0; while (i < 5) { println(i) }`
                    2. Wrong update direction: `var i = 1; while (i > 0) { i++ }` (until overflow)
                    3. Floating-point inequality: `var x = 0.0; while (x != 1.0) { x += 0.1 }` (0.1 binary rounding skips exact 1.0!)

                    Safe rule: Never compare `Double` with `==` / `!=` as a loop stop condition—use `<` or `>=`!
                """,
                definitions = listOf(
                    "Infinite Loop" to "A loop whose termination condition is never reached.",
                    "Safety Guardrail" to "A maximum iteration cap ensuring external or iterative algorithms always terminate.",
                ),
                syntax = """
                    while (true) {
                        // Check exit condition
                        if (found || attempts >= maxAttempts) break
                    }
                """,
                syntaxSymbols = listOf(
                    "while (true)" to "Intentional open loop that MUST contain a reachable `break` or `return`.",
                ),
                codeTitle = "Practical Program: Bounded Number Guessing Game",
                filePath = "src/main/kotlin/level04/NumberGuessingGame.kt",
                projectSetupNotes = "Standalone Kotlin file with deterministic guesses.",
                sourceCode = """
                    fun main() {
                        val secretNumber = 42
                        val guesses = listOf(25, 60, 40, 42)
                        val maxTries = 5
                        var tries = 0
                        var idx = 0

                        while (true) {
                            if (idx >= guesses.size || tries >= maxTries) {
                                println("Out of guesses! Secret was ${'$'}secretNumber.")
                                break
                            }
                            val guess = guesses[idx++]
                            tries++
                            when {
                                guess < secretNumber -> println("Try #${'$'}tries (${'$'}guess): Too low!")
                                guess > secretNumber -> println("Try #${'$'}tries (${'$'}guess): Too high!")
                                else -> {
                                    println("Try #${'$'}tries (${'$'}guess): Correct! Won in ${'$'}tries tries.")
                                    break
                                }
                            }
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–4 configure the target (`42`), simulated guesses, and `maxTries = 5`.",
                    "Line 8 starts a `while (true)` loop.",
                    "Lines 9–12 enforce an explicit safety cap so the loop always exits.",
                    "Lines 15–22 give High/Low hints and `break` immediately on exact match.",
                ),
                expectedOutput = """
                    Try #1 (25): Too low!
                    Try #2 (60): Too high!
                    Try #3 (40): Too low!
                    Try #4 (42): Correct! Won in 4 tries.
                """,
                androidExample = null,
                realWorldUseCase = "Turn-based games, numerical root-finding (Newton's method with `maxIterations`), and background message polling.",
                commonMistakes = listOf(
                    "Using `while (progress != 1.0)` with `progress += 0.1` instead of `progress < 1.0`.",
                    "Putting `while (true)` without a guaranteed reachable `break`.",
                ),
                debuggingGuide = listOf(
                    "Add an explicit `steps++` safety check `if (steps > 10_000) error(\"Loop guard triggered\")` when testing unfamiliar iterative algorithms.",
                ),
                exerciseTitle = "Fix a Floating-Point Infinite Loop",
                exercisePrompt = "Rewrite `var t = 0.0; while (t != 0.3) { t += 0.1 }` so it terminates cleanly after reaching `0.3`.",
                exerciseStarterCode = """
                    fun main() {
                        var t = 0.0
                        // Fix loop condition safely
                        while (t != 0.3) {
                            t += 0.1
                        }
                        println("Done: ${'$'}t")
                    }
                """,
                exerciseHint = "Replace `!= 0.3` with `< 0.299` or integer step counting `for (step in 1..3)`.",
                exerciseSolution = """
                    fun main() {
                        var t = 0.0
                        while (t < 0.299) {
                            t += 0.1
                        }
                        println("Done: ${'$'}t")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Avoid `==` / `!=` on floating-point loop counters due to IEEE-754 rounding.",
                    "Every `while (true)` needs a guaranteed exit path.",
                ),
                references = listOf("Kotlin Docs: Returns and Jumps"),
                topics = listOf(
                    "Infinite Loop Causes" to "Missing updates and floating-point precision drift.",
                    "Bounded Guessing Loops" to "Number Guessing Game with max-attempt guardrails.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why can `var d = 0.0; while (d != 1.0) { d += 0.1 }` loop forever?",
                        options = listOf(
                            "`Double` cannot add `0.1`",
                            "Binary floating-point representation makes repeated `+ 0.1` miss `1.0` exactly",
                            "`while` doesn't support `Double`",
                            "Kotlin forbids `!=` on numbers",
                        ),
                        correctIndices = setOf(1),
                        explanation = "IEEE-754 floating-point values for `0.1` accumulate small precision errors, skipping exact `1.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens in the Number Guessing Game when `guess == secretNumber`?",
                        options = listOf(
                            "`continue` restarts the round",
                            "`break` prints success and exits the `while (true)` loop immediately",
                            "`maxTries` resets to 0",
                            "Throws exception",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`break` terminates the enclosing `while (true)` cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Adding a `maxTries` guard helps prevent unintentional infinite loops.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Bounded counters guarantee termination.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "With `secretNumber = 42` and `guesses = listOf(50, 42, 10)`, how many iterations run?",
                        options = listOf("1", "2", "3", "5"),
                        correctIndices = setOf(1),
                        explanation = "Pass 1: 50 (too high). Pass 2: 42 (correct -> `break`). Pass 3 never runs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which practices prevent unintended infinite loops?",
                        options = listOf(
                            "Using `<` or `<=` instead of `!=` on floating-point loop counters",
                            "Ensuring loop state updates every iteration path (even before `continue`)",
                            "Enforcing a maximum iteration cap when reading external/user steps",
                            "Using `while (true)` with zero `break` statements",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "All except omitting `break` keep loops provably safe.",
                    ),
                ),
                previousLessonId = "kt-lesson-063",
                nextLessonId = "kt-lesson-065",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 6,
            title = "Loop Safety & Number Guessing Game",
            description = "Infinite-loop prevention, bounded `while (true)`, and Number Guessing Game.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-04-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-065",
                moduleId = modId,
                orderIndex = 7,
                title = "break, continue & Prime Number Detection",
                shortDescription = "Short-circuit loops with `break`, skip passes with `continue`, and implement fast Prime Number Detection.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Exit an enclosing loop early with `break` once an answer is found.",
                    "Skip only the current pass with `continue` without stopping the loop.",
                    "Implement Prime Number Detection using early `break` on the first divisor.",
                ),
                introduction = "When searching for a divisor or scanning for the first error, continuing after finding the answer wastes CPU cycles. `break` stops the loop immediately, while `continue` jumps straight to the next iteration.",
                theory = """
                    • `break`: Immediately terminates the nearest enclosing loop and jumps to the first statement after it.
                    • `continue`: Skips the remaining statements in the current iteration and proceeds to the next pass.

                    Watch out in `while` loops: If you `continue` BEFORE incrementing the loop counter, `i` stays unchanged and triggers an infinite loop! `for` loops advance automatically, making `continue` safer there.

                    Prime Detection (`n > 1`):
                    If any `d` in `2..sqrt(n)` divides `n` evenly (`n % d == 0`), set `isPrime = false` and `break` immediately!
                """,
                definitions = listOf(
                    "break" to "Jump statement that exits the nearest enclosing loop immediately.",
                    "continue" to "Jump statement that skips the rest of the current pass and starts the next iteration.",
                ),
                syntax = """
                    for (d in 2..limit) {
                        if (n % d == 0) {
                            isPrime = false
                            break
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "break" to "Terminates the nearest enclosing loop.",
                    "continue" to "Advances to the next iteration of the nearest enclosing loop.",
                ),
                codeTitle = "Practical Program: Prime Number Detection & Skip Filter",
                filePath = "src/main/kotlin/level04/BreakContinuePrime.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun isPrime(n: Int): Boolean {
                        if (n < 2) return false
                        var d = 2
                        while (d * d <= n) {
                            if (n % d == 0) {
                                return false // early exit equivalent to break + flag
                            }
                            d++
                        }
                        return true
                    }

                    fun main() {
                        // Explicit break trace for n = 35
                        val target = 35
                        var foundDivisor = -1
                        for (candidate in 2 until target) {
                            if (target % candidate == 0) {
                                foundDivisor = candidate
                                break
                            }
                        }
                        println("${'$'}target prime? ${'$'}{foundDivisor == -1} (first divisor=${'$'}foundDivisor)")

                        // continue demo: print odd primes between 2 and 25
                        val primes = mutableListOf<Int>()
                        for (num in 2..25) {
                            if (num > 2 && num % 2 == 0) continue // skip even numbers > 2
                            if (isPrime(num)) primes.add(num)
                        }
                        println("Primes 2..25: ${'$'}primes")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–11 implement `isPrime(n)` checking divisors only up to `sqrt(n)` (`d * d <= n`).",
                    "Lines 16–22 demonstrate `break` stopping at `candidate = 5` rather than looping to 34.",
                    "Lines 26–30 use `continue` to skip even numbers > 2 before checking primality.",
                ),
                expectedOutput = """
                    35 prime? false (first divisor=5)
                    Primes 2..25: [2, 3, 5, 7, 11, 13, 17, 19, 23]
                """,
                androidExample = null,
                realWorldUseCase = "Short-circuit validation, filtering invalid sensor packets with `continue`, and cryptographic prime generation.",
                commonMistakes = listOf(
                    "Treating `1` as prime (mathematically, primes are integers strictly `> 1`).",
                    "Placing `continue` above `i++` inside a `while` loop.",
                ),
                debuggingGuide = listOf(
                    "Test `isPrime` on edge cases: `-5, 0, 1, 2, 3, 4, 9, 25, 29`.",
                ),
                exerciseTitle = "First Multiple Finder with break",
                exercisePrompt = "Search `1..50` for the first number divisible by both `4` and `6`, print it, and `break`.",
                exerciseStarterCode = """
                    fun main() {
                        for (n in 1..50) {
                            // Find first n divisible by 4 and 6, print and break
                        }
                    }
                """,
                exerciseHint = "Check `if (n % 4 == 0 && n % 6 == 0) { println(n); break }`.",
                exerciseSolution = """
                    fun main() {
                        for (n in 1..50) {
                            if (n % 4 == 0 && n % 6 == 0) {
                                println(n)
                                break
                            }
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`break` leaves the loop completely; `continue` skips only the remainder of the current pass.",
                    "Early exit makes prime detection fast—especially paired with `d * d <= n`.",
                ),
                references = listOf("Kotlin Docs: Break and Continue"),
                topics = listOf(
                    "break vs continue" to "Early termination vs single-pass skip.",
                    "Prime Detection" to "Short-circuiting on the first divisor.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens when `continue` executes inside a `for` loop?",
                        options = listOf(
                            "The entire program exits",
                            "The enclosing loop exits completely",
                            "Remaining lines in the current pass are skipped and the next iteration begins",
                            "The loop restarts from index 0",
                        ),
                        correctIndices = setOf(2),
                        explanation = "`continue` advances directly to the next iteration.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `for (i in 1..5) { if (i == 3) break; print(i) }` output?",
                        options = listOf("12345", "12", "1245", "123"),
                        correctIndices = setOf(1),
                        explanation = "`break` exits before `print(3)` runs, outputting `12`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `for (i in 1..4) { if (i == 2) continue; print(i) }` output?",
                        options = listOf("1", "134", "1234", "234"),
                        correctIndices = setOf(1),
                        explanation = "Only `i == 2` is skipped, printing `134`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `isPrime(1)` should return `false`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. By definition, prime numbers are integers greater than 1 with exactly two divisors.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What bug hides in `var i = 0; while (i < 5) { if (i == 2) continue; println(i); i++ }`?",
                        options = listOf(
                            "Prints 0..4 fine",
                            "Infinite loop when `i == 2` because `i++` is skipped by `continue`",
                            "Compile error on `continue`",
                            "Skips 0 and 1",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Skipping `i++` leaves `i == 2` forever.",
                    ),
                ),
                previousLessonId = "kt-lesson-064",
                nextLessonId = "kt-lesson-066",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 7,
            title = "break, continue & Prime Detection",
            description = "Early exits, single-pass skipping, and Prime Number Detection.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-04-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-066",
                moduleId = modId,
                orderIndex = 8,
                title = "Labeled Loops (break@label & continue@label)",
                shortDescription = "Break out of or advance nested outer loops cleanly using Kotlin `@label` syntax.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Explain why plain `break` only exits the innermost loop.",
                    "Attach `outer@` labels and jump with `break@outer` or `continue@outer`.",
                    "Compare labeled jumps against extracting a clean helper function with `return`.",
                ),
                introduction = "When searching a 2D seating chart or matrix for a target value, an ordinary `break` leaves only the inner column loop while the outer row loop keeps running. Kotlin loop labels solve this cleanly.",
                theory = """
                    Any Kotlin expression or loop can carry a label: `identifier@`.
                    • `outer@ for (r in 0..2)` marks the outer loop.
                    • `break@outer` immediately terminates BOTH inner and outer loops!
                    • `continue@outer` skips the rest of the current inner loop AND jumps to the next pass of `outer`.

                    Clean alternative: When nested search becomes complex, moving the loops into a helper function `fun findCell(): Pair<Int, Int>?` lets you simply `return r to c`.
                """,
                definitions = listOf(
                    "Loop Label" to "An `name@` identifier prefixed to a loop allowing qualified `break@name` and `continue@name` jumps.",
                ),
                syntax = """
                    outer@ for (row in 0..2) {
                        for (col in 0..2) {
                            if (found) break@outer
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "outer@" to "Label declaration attached before `for` / `while`.",
                    "break@outer" to "Exits the specific loop tagged `outer@`.",
                    "continue@outer" to "Jumps to the next iteration of the loop tagged `outer@`.",
                ),
                codeTitle = "2D Grid Search with break@search and continue@rowLoop",
                filePath = "src/main/kotlin/level04/LabeledLoopsDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        val grid = listOf(
                            listOf(10, 20, 30),
                            listOf(40, 99, 60),
                            listOf(70, 80, 90),
                        )

                        var foundCoord = "Not found"
                        search@ for ((r, row) in grid.withIndex()) {
                            for ((c, value) in row.withIndex()) {
                                if (value == 99) {
                                    foundCoord = "(${'$'}r, ${'$'}c)"
                                    break@search
                                }
                            }
                        }
                        println("Located 99 at ${'$'}foundCoord")

                        // Skip rows containing -1 using continue@rowLoop
                        val batches = listOf(listOf(1, 2), listOf(3, -1), listOf(4, 5))
                        val validRowSums = mutableListOf<Int>()
                        rowLoop@ for (batch in batches) {
                            var sum = 0
                            for (item in batch) {
                                if (item < 0) continue@rowLoop
                                sum += item
                            }
                            validRowSums.add(sum)
                        }
                        println("Valid row sums: ${'$'}validRowSums")
                    }
                """,
                lineByLine = listOf(
                    "Lines 9–16 scan the 3x3 matrix and exit both loops on `(1, 1)` via `break@search`.",
                    "Lines 22–29 sum each batch unless a negative sentinel triggers `continue@rowLoop`, skipping `validRowSums.add(sum)` for that entire row.",
                ),
                expectedOutput = """
                    Located 99 at (1, 1)
                    Valid row sums: [3, 9]
                """,
                androidExample = null,
                realWorldUseCase = "Matrix searches, chess/board-game move detection, and rejecting multi-field rows on first invalid item.",
                commonMistakes = listOf(
                    "Putting `@` before the label (`@outer`) instead of after (`outer@`). Annotations start with `@`; labels end with `@`!",
                    "Using deeply nested labeled jumps where a small `fun` with `return` would be cleaner.",
                ),
                debuggingGuide = listOf(
                    "Verify where execution lands after `continue@outer`: lines below the inner loop inside `outer` are intentionally skipped.",
                ),
                exerciseTitle = "Find First Negative Pair",
                exercisePrompt = "Search pairs `for (a in 1..3) for (b in 1..3)` and `break@outer` when `a * b == 4`, printing `a` and `b`.",
                exerciseStarterCode = """
                    fun main() {
                        // Label outer loop and break when a * b == 4
                    }
                """,
                exerciseHint = "`outer@ for (a in 1..3) { for (b in 1..3) { if (a * b == 4) { println(\"\$a,\$b\"); break@outer } } }`.",
                exerciseSolution = """
                    fun main() {
                        outer@ for (a in 1..3) {
                            for (b in 1..3) {
                                if (a * b == 4) {
                                    println("${'$'}a,${'$'}b")
                                    break@outer
                                }
                            }
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Labels use trailing `@` (`outer@`) on the target loop and `break@outer` / `continue@outer` inside nested blocks.",
                    "Consider extracting complex nested searches into functions with `return`.",
                ),
                references = listOf("Kotlin Docs: Break and Continue Labels"),
                topics = listOf(
                    "Label Declaration" to "`name@` suffix syntax.",
                    "Qualified Jumps" to "Exiting or advancing outer loops cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which syntax correctly declares a Kotlin loop label?",
                        options = listOf("@outer for (...)", "outer@ for (...)", "label outer: for (...)", "#outer for (...)"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin labels place `@` immediately AFTER the label identifier: `outer@`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In the `batches` example (`[1,2], [3,-1], [4,5]`), what does `continue@rowLoop` skip when `item == -1`?",
                        options = listOf(
                            "Only `sum += item`",
                            "The remainder of the inner loop AND `validRowSums.add(sum)` for row `[3, -1]`",
                            "All remaining rows including `[4, 5]`",
                            "Nothing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Control jumps straight to the next iteration of `rowLoop@`, bypassing `validRowSums.add(sum)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Unlabeled `break` inside a nested inner `for` loop exits both the inner and outer loops.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. An unlabeled `break` exits only the nearest enclosing loop.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which clean Kotlin alternative often replaces `break@outer` when finding a match?",
                        options = listOf(
                            "Using `goto`",
                            "Extracting the nested loops into a function and using `return`",
                            "Throwing a `RuntimeException`",
                            "Using global variables",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Returning from a small helper function is clean and self-documenting.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What is wrong with `break@missing` if no enclosing loop is tagged `missing@`?",
                        options = listOf(
                            "It becomes a normal `break`",
                            "Compilation error: unresolved label `@missing`",
                            "Runs indefinitely",
                            "Ignored at runtime",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin validates label targets statically at compile time.",
                    ),
                ),
                previousLessonId = "kt-lesson-065",
                nextLessonId = "kt-lesson-067",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 8,
            title = "Labeled break@ & continue@",
            description = "Controlling nested loops with `@label` syntax cleanly.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
