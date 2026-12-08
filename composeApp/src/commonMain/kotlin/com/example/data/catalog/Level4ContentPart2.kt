package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level4ContentPart2 {

    fun buildModules9To15(): List<CourseModule> = listOf(
        module09(),
        module10(),
        module11(),
        module12(),
        module13(),
        module14(),
        module15(),
    )

    private fun module09(): CourseModule {
        val modId = "kt-level-04-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-067",
                moduleId = modId,
                orderIndex = 9,
                title = "repeat() & Kotlin Iteration Helpers",
                shortDescription = "Run fixed-count iterations concisely with `repeat(n) { index -> ... }` and understand `return` rules.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Replace verbose `for (i in 0 until n)` boilerplate with `repeat(n)`.",
                    "Know how zero-based `it` / named parameter exposes iteration indices.",
                    "Avoid subtle `return` vs `break` surprises inside `repeat` lambdas.",
                ),
                introduction = "When you want to execute an action N times (e.g., render 5 star icons or retry 3 times) without setting up range syntax, Kotlin's inline `repeat(times)` helper keeps intent crystal clear.",
                theory = """
                    `repeat(times: Int, action: (Int) -> Unit)` is an `inline` standard-library function:
                    • `repeat(4) { println("Ping") }` runs indices `0, 1, 2, 3`.
                    • `repeat(0)` or negative values safely run 0 times.
                    • Crucial difference from `for`: `break` and `continue` CANNOT be used directly inside `repeat` (unless using a local `@repeat` return for continue-like skipping, i.e., `return@repeat`, or switching back to `for`).
                """,
                definitions = listOf(
                    "repeat()" to "Kotlin stdlib inline function executing a block `N` times with zero-based index `0 until N`.",
                    "return@repeat" to "Qualified return skipping the rest of the current `repeat` pass (like `continue`).",
                ),
                syntax = """
                    repeat(5) { attempt ->
                        println("Attempt #${'$'}{attempt + 1}")
                    }
                """,
                syntaxSymbols = listOf(
                    "repeat(n)" to "Runs the trailing block `n` times.",
                    "return@repeat" to "Exits the current lambda iteration only.",
                ),
                codeTitle = "Fixed-Count Repetition with repeat() and return@repeat",
                filePath = "src/main/kotlin/level04/RepeatHelperDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        print("Rating bar: ")
                        repeat(5) { star ->
                            print(if (star < 4) "★" else "☆")
                        }
                        println()

                        // Skipping index 2 using return@repeat (acts like continue)
                        repeat(5) { index ->
                            if (index == 2) return@repeat
                            println("Syncing shard #${'$'}index")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 3–5 render 4 filled stars and 1 empty star across indices `0..4`.",
                    "Lines 9–12 skip index 2 via `return@repeat` while still processing 0, 1, 3, and 4.",
                ),
                expectedOutput = """
                    Rating bar: ★★★★☆
                    Syncing shard #0
                    Syncing shard #1
                    Syncing shard #3
                    Syncing shard #4
                """,
                androidExample = """
                    // Rendering skeleton loading shimmer placeholders in Jetpack Compose:
                    Column {
                        repeat(3) {
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                """,
                realWorldUseCase = "Generating fixed UI badges, placeholder cards, retry backoffs, and test repetitions.",
                commonMistakes = listOf(
                    "Trying to write `break` inside `repeat { }`—Kotlin forbids loop `break` inside higher-order inline blocks; use `for` when early `break` is needed.",
                    "Writing plain `return` inside `repeat` expecting it to act like `continue` (plain `return` exits the whole enclosing function!).",
                ),
                debuggingGuide = listOf(
                    "If `repeat` exits the entire function prematurely, check whether `return` was written instead of `return@repeat`.",
                ),
                exerciseTitle = "Render a 4-Bar Loading Meter",
                exercisePrompt = "Use `repeat(4)` to print `[0%]`, `[25%]`, `[50%]`, `[75%]`.",
                exerciseStarterCode = """
                    fun main() {
                        // Use repeat(4)
                    }
                """,
                exerciseHint = "Multiply `index * 25` inside `repeat(4) { index -> ... }`.",
                exerciseSolution = """
                    fun main() {
                        repeat(4) { index ->
                            println("[${'$'}{index * 25}%]")
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`repeat(n)` is ideal for concise 0-based `n`-time repetition.",
                    "Prefer `for` whenever `break` or complex termination control is required.",
                ),
                references = listOf("Kotlin Stdlib: kotlin.repeat"),
                topics = listOf(
                    "Concise Fixed Loops" to "Eliminating `0 until n` noise with `repeat(n)`.",
                    "Qualified Lambda Return" to "`return@repeat` vs non-local `return`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What index values does `repeat(3) { i -> ... }` pass?",
                        options = listOf("1, 2, 3", "0, 1, 2", "0, 1, 2, 3", "1, 2"),
                        correctIndices = setOf(1),
                        explanation = "`repeat(n)` is zero-based (`0 until n`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `repeat(0) { println(\"Hi\") }` prints nothing without throwing an error.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Passing `0` or negative counts performs zero iterations safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `repeat(5) { if (it == 2) break }` fail to compile?",
                        options = listOf(
                            "`it` is immutable",
                            "`repeat` is a function call taking a lambda, not a built-in loop keyword, so `break` is disallowed",
                            "`5` is too small",
                            "Missing parentheses",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Use a `for` or `while` loop whenever `break` is needed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What happens if `fun test() { repeat(3) { if (it == 1) return; print(it) }; print(\"End\") }` runs?",
                        options = listOf("02End", "0End", "0", "012End"),
                        correctIndices = setOf(2),
                        explanation = "Unqualified `return` inside inline `repeat` returns from `test()` itself, printing only `0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does `return@repeat` behave like?",
                        options = listOf("`break`", "`continue`", "`exitProcess`", "`throw`"),
                        correctIndices = setOf(1),
                        explanation = "`return@repeat` skips only the remainder of the current pass and continues to the next index.",
                    ),
                ),
                previousLessonId = "kt-lesson-066",
                nextLessonId = "kt-lesson-068",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 9,
            title = "repeat() & Concise Iteration Helpers",
            description = "Using `repeat(n)`, zero-based indices, and safe control rules.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-04-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-068",
                moduleId = modId,
                orderIndex = 10,
                title = "Nested Loops & Pattern Printing",
                shortDescription = "Coordinate outer row loops and inner column loops to build grids and classic star/number patterns.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Predict total iteration counts (`rows * cols`) in nested loops.",
                    "Express inner column limits as functions of the outer row counter (`1..row`).",
                    "Build Pattern Printing programs (right triangle, pyramid, and numeric grid).",
                ),
                introduction = "When working with rows and columns—from ASCII triangles to multiplication matrices and Compose grids—an outer loop selects each row while an inner loop prints every column in that row.",
                theory = """
                    Mental model for nested loops:
                    • Outer loop = **Which row?** (moves slowly, prints `println()` newline at the end)
                    • Inner loop = **Which column in this row?** (runs completely from start to finish per row using `print()`)

                    Right-triangle trace (`rows = 4`, `for (row in 1..4) for (col in 1..row)`):
                    • `row = 1` -> `col = 1` -> `*`
                    • `row = 2` -> `col = 1, 2` -> `**`
                    • `row = 3` -> `col = 1, 2, 3` -> `***`
                    • `row = 4` -> `col = 1, 2, 3, 4` -> `****`
                """,
                definitions = listOf(
                    "Nested Loop" to "A loop placed inside the body of another loop.",
                    "Row-Column Coupling" to "Deriving inner loop bounds (such as spaces or stars) from the current outer row variable.",
                ),
                syntax = """
                    for (row in 1..rows) {
                        for (col in 1..row) {
                            print("* ")
                        }
                        println()
                    }
                """,
                syntaxSymbols = listOf(
                    "print()" to "Appends output on the same row.",
                    "println()" to "Ends the current row and moves to the next line.",
                ),
                codeTitle = "Practical Program: Pattern Printing (Triangle, Pyramid & Grid)",
                filePath = "src/main/kotlin/level04/PatternPrinting.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        val height = 4

                        println("--- Right Triangle ---")
                        for (row in 1..height) {
                            for (col in 1..row) {
                                print("* ")
                            }
                            println()
                        }

                        println("--- Centered Star Pyramid ---")
                        for (row in 1..height) {
                            for (space in 1..(height - row)) {
                                print(" ")
                            }
                            for (star in 1..(2 * row - 1)) {
                                print("*")
                            }
                            println()
                        }

                        println("--- Number Grid ---")
                        for (r in 1..3) {
                            for (c in 1..4) {
                                print("${'$'}{r * c}\t")
                            }
                            println()
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 5–10 print `row` stars per line across 4 rows.",
                    "Lines 13–21 print `height - row` leading spaces followed by `2 * row - 1` stars for symmetry.",
                    "Lines 24–29 render a 3x4 multiplication matrix.",
                ),
                expectedOutput = """
                    --- Right Triangle ---
                    * 
                    * * 
                    * * * 
                    * * * * 
                    --- Centered Star Pyramid ---
                       *
                      ***
                     *****
                    *******
                    --- Number Grid ---
                    1	2	3	4	
                    2	4	6	8	
                    3	6	9	12	
                """,
                androidExample = null,
                realWorldUseCase = "Seating layouts, chessboard rendering, calendar week-by-day matrices, and image pixel convolution.",
                commonMistakes = listOf(
                    "Forgetting `println()` after the inner loop, jamming all rows onto one single line.",
                    "Using the same variable name `i` for both outer and inner loops (shadowing).",
                ),
                debuggingGuide = listOf(
                    "Write down `row` alongside expected `spaces` and `stars` for `height = 4` (`row=1 -> 3 spaces, 1 star; row=2 -> 2 spaces, 3 stars`) to verify formulas.",
                ),
                exerciseTitle = "Inverted Number Triangle",
                exercisePrompt = "Print `4 4 4 4`, then `3 3 3`, `2 2`, `1` using nested loops starting from `4 downTo 1`.",
                exerciseStarterCode = """
                    fun main() {
                        // Outer: 4 downTo 1, Inner: 1..row
                    }
                """,
                exerciseHint = "Outer loop `for (row in 4 downTo 1)`, inner loop `for (c in 1..row) print(\"\$row \")`.",
                exerciseSolution = """
                    fun main() {
                        for (row in 4 downTo 1) {
                            for (c in 1..row) {
                                print("${'$'}row ")
                            }
                            println()
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Outer loops select rows; inner loops emit columns followed by `println()`.",
                    "Pyramid spacing uses `height - row` spaces and `2 * row - 1` stars.",
                ),
                references = listOf("Kotlin Docs: Nested Control Flow"),
                topics = listOf(
                    "Row-Column Nested Loops" to "Outer row control + inner column rendering.",
                    "Pattern Formulas" to "Right triangles, inverted patterns, and centered pyramids.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How many total `*` characters are printed by `for (r in 1..3) for (c in 1..4) print(\"*\")`?",
                        options = listOf("7", "12", "3", "4"),
                        correctIndices = setOf(1),
                        explanation = "3 outer rows × 4 inner columns = 12 stars.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In a centered pyramid of `height = 5`, how many stars appear on `row = 3` using `2 * row - 1`?",
                        options = listOf("3", "5", "6", "7"),
                        correctIndices = setOf(1),
                        explanation = "`2 * 3 - 1 = 5` stars.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "If a nested pattern prints all rows concatenated on one horizontal line, what is usually missing?",
                        options = listOf(
                            "`break` after inner loop",
                            "`println()` at the end of each outer-loop pass",
                            "A `do-while` header",
                            "`step 2`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Without `println()` inside the outer loop, `print()` keeps writing on line 1.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Reusing the same loop variable name `i` in both outer and inner loops causes variable shadowing and confusion.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Distinct names like `row`/`col` keep code clear and bug-free.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How many total iterations run in `for (r in 1..4) for (c in 1..r)`?",
                        options = listOf("4", "8", "10", "16"),
                        correctIndices = setOf(2),
                        explanation = "`1 + 2 + 3 + 4 = 10` iterations.",
                    ),
                ),
                previousLessonId = "kt-lesson-067",
                nextLessonId = "kt-lesson-069",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 10,
            title = "Nested Loops & Pattern Printing",
            description = "Row-column loops, grids, triangles, pyramids, and Pattern Printing programs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-04-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-069",
                moduleId = modId,
                orderIndex = 11,
                title = "Accumulators, Factorial & Fibonacci Sequence",
                shortDescription = "Combine loop state variables to implement Factorial Using Loops and Fibonacci Sequence Generation.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Choose the right identity element (`0` for addition, `1` for multiplication).",
                    "Avoid `Int` overflow in factorial calculations by using `Long`.",
                    "Implement Factorial Using Loops and Fibonacci Sequence step-by-step.",
                ),
                introduction = "Many classic interview and engineering algorithms maintain running values across iterations: products for factorials (`1 * 2 * ... * n`) and rolling pairs `(prev, curr)` for Fibonacci numbers.",
                theory = """
                    1. **Factorial (`n!`)**:
                       • Identity is `1L` (because multiplying by `0` always yields `0`, and `0! = 1`).
                       • `13!` already overflows 32-bit `Int` (`2.14e9`), so use `Long` (supports cleanly up to `20!`).
                    2. **Fibonacci Sequence (`0, 1, 1, 2, 3, 5, 8, 13...`)**:
                       • Track two sliding variables: `var a = 0L`, `var b = 1L`.
                       • On each pass: `val next = a + b`, shift `a = b`, `b = next`.
                       • Iterative Fibonacci runs in O(n) time and O(1) memory—far faster than naive recursion!
                """,
                definitions = listOf(
                    "Multiplicative Identity" to "`1` (starting accumulator for product loops like factorial and powers).",
                    "Sliding State Variables" to "Variables holding previous 1–2 sequence values updated in lockstep (`a -> b -> a + b`).",
                ),
                syntax = """
                    var fact = 1L
                    for (i in 2..n) fact *= i

                    var a = 0L
                    var b = 1L
                    repeat(count) {
                        val next = a + b
                        a = b
                        b = next
                    }
                """,
                syntaxSymbols = listOf(
                    "1L" to "`Long` literal preventing 32-bit integer overflow in products.",
                ),
                codeTitle = "Practical Programs: Factorial Using Loops & Fibonacci Sequence",
                filePath = "src/main/kotlin/level04/FactorialAndFibonacci.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun factorial(n: Int): Long {
                        require(n >= 0) { "Factorial undefined for negative numbers" }
                        var result = 1L
                        for (i in 2..n) {
                            result *= i
                        }
                        return result
                    }

                    fun fibonacciSeries(terms: Int): List<Long> {
                        if (terms <= 0) return emptyList()
                        val series = mutableListOf<Long>()
                        var prev = 0L
                        var curr = 1L
                        repeat(terms) {
                            series.add(prev)
                            val next = prev + curr
                            prev = curr
                            curr = next
                        }
                        return series
                    }

                    fun main() {
                        println("0! = ${'$'}{factorial(0)}")
                        println("5! = ${'$'}{factorial(5)}")
                        println("12! = ${'$'}{factorial(12)}")
                        println("First 8 Fibonacci: ${'$'}{fibonacciSeries(8)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–8 compute `n!` iteratively using `Long`; `0!` and `1!` safely skip `2..n` and return `1L`.",
                    "Lines 10–21 generate `terms` Fibonacci numbers by shifting `prev` and `curr` forward on every iteration.",
                ),
                expectedOutput = """
                    0! = 1
                    5! = 120
                    12! = 479001600
                    First 8 Fibonacci: [0, 1, 1, 2, 3, 5, 8, 13]
                """,
                androidExample = null,
                realWorldUseCase = "Combinatorics/probability calculations, exponential backoff timing sequences, and agile story-point scales.",
                commonMistakes = listOf(
                    "Initializing `var result = 0L` in factorial—every product becomes `0`!",
                    "Overwriting `prev = curr` BEFORE computing `val next = prev + curr`, doubling `curr` incorrectly.",
                ),
                debuggingGuide = listOf(
                    "Print `(i, result)` or `(prev, curr)` inside each iteration if a sequence diverges from expected mathematical values.",
                ),
                exerciseTitle = "Power Calculator via Loop",
                exercisePrompt = "Compute `base^exponent` (e.g., `2^6 = 64`) using a `repeat(exponent)` multiplicative accumulator.",
                exerciseStarterCode = """
                    fun power(base: Int, exponent: Int): Long {
                        var result = 1L
                        // Multiply base exponent times
                        return result
                    }

                    fun main() {
                        println(power(2, 6))
                    }
                """,
                exerciseHint = "`repeat(exponent) { result *= base }`.",
                exerciseSolution = """
                    fun power(base: Int, exponent: Int): Long {
                        var result = 1L
                        repeat(exponent) {
                            result *= base
                        }
                        return result
                    }

                    fun main() {
                        println(power(2, 6))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Additive accumulators start at `0`; multiplicative accumulators start at `1`.",
                    "Iterative Fibonacci and Factorial run fast with zero call-stack overflow risk.",
                ),
                references = listOf("Kotlin Docs: Numeric Types & Overflow"),
                topics = listOf(
                    "Factorial Using Loops" to "Multiplicative `Long` accumulation.",
                    "Fibonacci Sequence" to "Two-variable sliding window progression.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What should the factorial accumulator start at before the loop?",
                        options = listOf("0", "1", "-1", "n"),
                        correctIndices = setOf(1),
                        explanation = "1 is the multiplicative identity (`1 * x = x`), and `0! = 1`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What breaks in `prev = curr; val next = prev + curr; curr = next`?",
                        options = listOf(
                            "Infinite loop",
                            "`prev` was overwritten before summing, making `next = curr + curr` (powers of 2) instead of Fibonacci!",
                            "Compile error",
                            "Overflow on step 1",
                        ),
                        correctIndices = setOf(1),
                        explanation = "You must compute `next = prev + curr` before updating `prev = curr`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `factorial(5)` return?",
                        options = listOf("25", "60", "120", "720"),
                        correctIndices = setOf(2),
                        explanation = "`1 * 2 * 3 * 4 * 5 = 120`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Iterative loop-based Fibonacci uses O(1) extra tracking variables (`prev`, `curr`) rather than recursion call frames.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Two `Long` variables compute arbitrarily long prefixes smoothly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why prefer `Long` (`1L`) over `Int` for `factorial(15)`?",
                        options = listOf(
                            "`Int` cannot be multiplied in loops",
                            "`15!` (`1,307,674,368,000`) exceeds `Int.MAX_VALUE` and would wrap to wrong negative/corrupt bits",
                            "`Long` prevents syntax errors",
                            "`Long` works with decimals",
                        ),
                        correctIndices = setOf(1),
                        explanation = "32-bit `Int` overflows starting at `13!`; 64-bit `Long` handles up to `20!` cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-068",
                nextLessonId = "kt-lesson-070",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 11,
            title = "Factorial & Fibonacci Loops",
            description = "Multiplicative accumulators, sliding variables, Factorial & Fibonacci Sequence.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-04-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-070",
                moduleId = modId,
                orderIndex = 12,
                title = "Palindrome Number Checker & Digit Algorithms",
                shortDescription = "Preserve original input before mutating working copies to build a Palindrome Number Checker and Armstrong check.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Preserve the unmodified `original` number before reducing a working copy to 0.",
                    "Implement a Palindrome Number Checker cleanly for positive/zero/negative inputs.",
                    "Combine digit extraction with `while` loops for classic numeric checks.",
                ),
                introduction = "When reversing an integer to test whether it reads the same backward and forward (like `12321`), a classic beginner bug destroys `n` inside the loop so `n == reversed` compares `0 == 12321`! Preserving `original` solves this cleanly.",
                theory = """
                    **Palindrome Number Algorithm:**
                    1. Negative numbers (`< 0`, e.g. `-121`) are NOT palindromes (`121-` != `-121`).
                    2. Copy `var temp = number`, build `var reversed = 0`.
                    3. While `temp > 0`: `reversed = reversed * 10 + (temp % 10); temp /= 10`.
                    4. Compare `number == reversed`!

                    Notice how `number` (`val`) stays intact throughout the entire loop!
                """,
                definitions = listOf(
                    "Palindrome Number" to "A non-negative integer identical to its digit-reversed value (e.g., `0, 7, 121, 1331`).",
                    "Working Copy (`temp`)" to "A mutable `var` initialized from an immutable `val` parameter so the original remains testable after the loop.",
                ),
                syntax = """
                    fun isPalindrome(number: Int): Boolean {
                        if (number < 0) return false
                        var temp = number
                        var reversed = 0
                        while (temp > 0) {
                            reversed = reversed * 10 + temp % 10
                            temp /= 10
                        }
                        return number == reversed
                    }
                """,
                syntaxSymbols = listOf(
                    "temp /= 10" to "Mutates only the temporary working copy, keeping `number` intact.",
                ),
                codeTitle = "Practical Program: Palindrome Number Checker & Digit-Sum Check",
                filePath = "src/main/kotlin/level04/PalindromeNumberChecker.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun isPalindromeNumber(number: Int): Boolean {
                        if (number < 0) return false
                        var temp = number
                        var reversed = 0
                        while (temp > 0) {
                            val digit = temp % 10
                            reversed = reversed * 10 + digit
                            temp /= 10
                        }
                        return number == reversed
                    }

                    fun isArmstrong3Digit(number: Int): Boolean {
                        if (number !in 100..999) return false
                        var temp = number
                        var cubeSum = 0
                        while (temp > 0) {
                            val d = temp % 10
                            cubeSum += d * d * d
                            temp /= 10
                        }
                        return cubeSum == number
                    }

                    fun main() {
                        for (sample in listOf(0, 121, 12321, 123, -121)) {
                            println("${'$'}sample palindrome? ${'$'}{isPalindromeNumber(sample)}")
                        }
                        println("153 Armstrong? ${'$'}{isArmstrong3Digit(153)}")
                        println("154 Armstrong? ${'$'}{isArmstrong3Digit(154)}")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 rejects negative integers immediately (`-121` != `121-`).",
                    "Lines 3–9 mutate `temp` to construct `reversed`, leaving `number` unchanged for line 10.",
                    "Lines 13–23 show the exact same `temp` preservation pattern for 3-digit Armstrong numbers (`1³ + 5³ + 3³ = 153`).",
                ),
                expectedOutput = """
                    0 palindrome? true
                    121 palindrome? true
                    12321 palindrome? true
                    123 palindrome? false
                    -121 palindrome? false
                    153 Armstrong? true
                    154 Armstrong? false
                """,
                androidExample = null,
                realWorldUseCase = "Checksum validation (Luhn credit-card digit loops), symmetric ID verification, and algorithmic coding tests.",
                commonMistakes = listOf(
                    "Comparing `temp == reversed` at the end (`temp` is `0`, so only `number = 0` would ever pass!).",
                    "Treating `-121` as a palindrome by taking `abs(-121)` blindly.",
                ),
                debuggingGuide = listOf(
                    "Whenever a loop ends and compares against the input, make sure the input parameter (`val`) was copied to `var temp`.",
                ),
                exerciseTitle = "Count Zero Digits in a Number",
                exercisePrompt = "Write `countZeroDigits(1050)` returning `2` (for `0`, return `1`).",
                exerciseStarterCode = """
                    fun countZeroDigits(number: Int): Int {
                        if (number == 0) return 1
                        var temp = kotlin.math.abs(number)
                        var zeros = 0
                        // Loop while temp > 0
                        return zeros
                    }

                    fun main() {
                        println(countZeroDigits(1050))
                    }
                """,
                exerciseHint = "Inside `while (temp > 0)`, check `if (temp % 10 == 0) zeros++`, then `temp /= 10`.",
                exerciseSolution = """
                    fun countZeroDigits(number: Int): Int {
                        if (number == 0) return 1
                        var temp = kotlin.math.abs(number)
                        var zeros = 0
                        while (temp > 0) {
                            if (temp % 10 == 0) zeros++
                            temp /= 10
                        }
                        return zeros
                    }

                    fun main() {
                        println(countZeroDigits(1050))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Keep `val` inputs unmodified by mutating `var temp` inside digit-reduction loops.",
                    "Check edge cases (`0`, negatives, trailing zeros like `120`) explicitly.",
                ),
                references = listOf("Kotlin Docs: Control Flow"),
                topics = listOf(
                    "Palindrome Number Checker" to "Reversing digits against a preserved original.",
                    "Digit Checksums" to "Armstrong and digit-property verification.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `return temp == reversed` fail for `number = 121` after `while (temp > 0) { ... temp /= 10 }`?",
                        options = listOf(
                            "`reversed` is negative",
                            "`temp` has shrunk to `0` by the time the loop finishes!",
                            "`==` doesn't compare Ints",
                            "Loop runs 0 times",
                        ),
                        correctIndices = setOf(1),
                        explanation = "After `while (temp > 0)`, `temp` is `0`, whereas `reversed` is `121`. Compare against `number`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `isPalindromeNumber(0)` return?",
                        options = listOf("true", "false", "Throws exception", "null"),
                        correctIndices = setOf(0),
                        explanation = "`temp = 0` skips the loop (`reversed = 0`), and `0 == 0` returns `true`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `isPalindromeNumber(-121)` returns `false`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Reversing `-121` puts the minus sign on the wrong side (`121-`), so negative numbers are not palindromes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the value of `reversed` after `isPalindromeNumber(120)` finishes its loop?",
                        options = listOf("120", "21", "021", "12"),
                        correctIndices = setOf(1),
                        explanation = "Reversed numeric value is `21`, which does not equal `120`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `temp` declared as `var` while `number` stays an immutable parameter?",
                        options = listOf(
                            "Kotlin parameters are `val` (immutable) and preserve the original value for final comparison",
                            "`val` cannot be compared with `==`",
                            "`var` runs faster",
                            "Required by `Int`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Function parameters are immutable in Kotlin; copying into `var temp` lets the loop mutate safely without losing `number`.",
                    ),
                ),
                previousLessonId = "kt-lesson-069",
                nextLessonId = "kt-lesson-071",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 12,
            title = "Palindrome Checker & Digit Algorithms",
            description = "Working-copy preservation, Palindrome Number Checker, and Armstrong numbers.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-04-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-071",
                moduleId = modId,
                orderIndex = 13,
                title = "Step-by-Step Execution Traces & Off-by-One Bugs",
                shortDescription = "Build dry-run trace tables to verify loop invariants and catch off-by-one boundary defects.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Construct a step-by-step variable state table for any loop.",
                    "Spot classic off-by-one (`<` vs `<=`, `..` vs `until`) defects immediately.",
                    "Check edge inputs (`empty`, `1 element`, `boundary`).",
                ),
                introduction = "Guessing how a loop behaves leads to subtle off-by-one bugs (`Fencepost` errors). Professional engineers trace pass-by-pass variable snapshots cleanly before trusting a loop.",
                theory = """
                    **Fencepost Principle:** 5 fence posts span only **4** gaps (`n - 1` separators between `n` items).
                    For example, joining `["A", "B", "C"]` with commas needs 2 commas, NOT 3!

                    Trace example — Fencepost loop for `items = listOf("A", "B", "C")`:
                    • `i = 0` -> prints `"A"`, `i < lastIndex (2)` -> prints `", "`
                    • `i = 1` -> prints `"B"`, `i < lastIndex (2)` -> prints `", "`
                    • `i = 2` -> prints `"C"`, `i < lastIndex (2)` is false -> NO trailing comma!
                """,
                definitions = listOf(
                    "Dry-Run Trace" to "Simulating every loop iteration by recording variable values at each step.",
                    "Off-by-One Error" to "Loop executing one pass too many or one pass too few due to boundary operator choice (`..` vs `until`, `<` vs `<=`).",
                ),
                syntax = """
                    for (i in items.indices) {
                        print(items[i])
                        if (i < items.lastIndex) print(", ")
                    }
                """,
                syntaxSymbols = listOf(
                    "items.lastIndex" to "Exact index of the final element (`size - 1`), `-1` if empty.",
                ),
                codeTitle = "Dry-Run Trace Utility & Fencepost Formatting",
                filePath = "src/main/kotlin/level04/LoopExecutionTrace.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        // Step-by-step trace of cumulative sum
                        var total = 0
                        println("Step | i | total_before | total_after")
                        for ((step, i) in (2..8 step 2).withIndex()) {
                            val before = total
                            total += i
                            println("  ${'$'}{step + 1}  | ${'$'}i |      ${'$'}before       |     ${'$'}total")
                        }

                        // Fencepost separator formatting without trailing comma
                        val tags = listOf("Kotlin", "Loops", "Trace")
                        val formatted = StringBuilder()
                        for (idx in tags.indices) {
                            formatted.append(tags[idx])
                            if (idx < tags.lastIndex) formatted.append(" -> ")
                        }
                        println("Path: ${'$'}formatted")
                    }
                """,
                lineByLine = listOf(
                    "Lines 4–9 emit a formatted dry-run table showing exact variable transitions per iteration.",
                    "Lines 12–17 join elements using `idx < tags.lastIndex` so no stray `->` appears after `Trace`.",
                ),
                expectedOutput = """
                    Step | i | total_before | total_after
                      1  | 2 |      0       |     2
                      2  | 4 |      2       |     6
                      3  | 6 |      6       |     12
                      4  | 8 |      12       |     20
                    Path: Kotlin -> Loops -> Trace
                """,
                androidExample = null,
                realWorldUseCase = "Breadcrumb path rendering, CSV generation, and debugging algorithmic coding assessments.",
                commonMistakes = listOf(
                    "Using `if (idx < tags.size)` instead of `tags.lastIndex`—still adds a trailing separator!",
                    "Forgetting to check how a loop behaves on an empty list (`tags = emptyList()`).",
                ),
                debuggingGuide = listOf(
                    "Temporarily log `(index, value, accumulator)` inside the loop when output differs by one element or separator.",
                ),
                exerciseTitle = "Trace a Countdown Sum",
                exercisePrompt = "Trace and print `step`, `x`, and `acc` for `for (x in 6 downTo 2 step 2)` starting `var acc = 10`.",
                exerciseStarterCode = """
                    fun main() {
                        var acc = 10
                        // Loop 6 downTo 2 step 2 and log each pass
                    }
                """,
                exerciseHint = "`for (x in 6 downTo 2 step 2) { acc -= x; println(\"x=\$x acc=\$acc\") }`.",
                exerciseSolution = """
                    fun main() {
                        var acc = 10
                        for (x in 6 downTo 2 step 2) {
                            acc -= x
                            println("x=${'$'}x acc=${'$'}acc")
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Dry-run tables make loop invariants transparent and eliminate off-by-one bugs.",
                    "Use `lastIndex` for fencepost checks (`i < list.lastIndex`).",
                ),
                references = listOf("Kotlin Docs: Collection Indices"),
                topics = listOf(
                    "Dry-Run Trace Tables" to "Logging before/after variable states per pass.",
                    "Fencepost & Off-by-One" to "`lastIndex` vs `size` boundary handling.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In a list of 6 elements, how many `\" -> \"` separators go BETWEEN elements?",
                        options = listOf("6", "5", "7", "4"),
                        correctIndices = setOf(1),
                        explanation = "Fencepost rule: 6 elements have `6 - 1 = 5` gaps between them.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `for (x in 2..8 step 2) total += x` (from `total = 0`), what is `total` after pass #3?",
                        options = listOf("6", "12", "20", "8"),
                        correctIndices = setOf(1),
                        explanation = "Pass 1: 2; Pass 2: 2+4=6; Pass 3: 6+6=12.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `emptyList<Int>().lastIndex` evaluates to `-1`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `lastIndex` is always `size - 1`, so `0 - 1 = -1`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `if (idx < list.size) print(\", \")` still print a trailing comma after the last item?",
                        options = listOf(
                            "`size` is negative",
                            "Even on the last valid index `size - 1`, `size - 1 < size` is still `true`!",
                            "`<` should be `>`",
                            "Compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "You must test `idx < list.lastIndex` (`size - 1`) to stop before the final item.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What is the main value of writing a dry-run trace table?",
                        options = listOf(
                            "Makes APK smaller",
                            "Reveals exact loop initialization, condition, and off-by-one bugs before runtime",
                            "Replaces unit tests completely",
                            "Compiles Kotlin faster",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Tracing state row-by-row proves whether boundary conditions hold.",
                    ),
                ),
                previousLessonId = "kt-lesson-070",
                nextLessonId = "kt-lesson-072",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 13,
            title = "Execution Traces & Off-by-One Prevention",
            description = "Dry-run trace tables, fencepost boundaries, and debugging iteration state.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-04-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-072",
                moduleId = modId,
                orderIndex = 14,
                title = "Loop Efficiency & Clean Iteration",
                shortDescription = "Optimize loop bounds, hoist invariant work out of loops, and use `StringBuilder` cleanly.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Identify loop-invariant work that belongs outside the loop body.",
                    "Avoid O(n²) string concatenation inside loops by using `StringBuilder`.",
                    "Recognize when mathematical bounds (`sqrt(n)`) slash iteration counts dramatically.",
                ),
                introduction = "Two loops producing identical answers can differ by 1,000x in speed! Moving unchanging calculations out of loops and avoiding repeated string allocations keeps Android UI and JVM backends responsive.",
                theory = """
                    Three high-impact loop efficiency habits:
                    1. **Hoist Loop-Invariant Computations**: Compute `val maxAllowed = list.size * 2` or regex compilation ONCE before the loop rather than on every pass.
                    2. **Use `StringBuilder` for Repeated Concatenation**: `text += word` inside a 10,000-step loop copies the entire string each time (O(n²)). `StringBuilder.append()` runs in O(n) amortized time!
                    3. **Tighten Bounds & Early Exits**: Prime checking up to `sqrt(n)` checks `1,000` divisors instead of `1,000,000` for `n = 1,000,000`.
                """,
                definitions = listOf(
                    "Loop Invariant" to "An expression whose value does not change across iterations and can be computed once before the loop.",
                    "StringBuilder" to "Mutable character buffer avoiding O(n²) temporary `String` allocations inside loops.",
                ),
                syntax = """
                    val sb = StringBuilder()
                    for (i in 1..count) {
                        sb.append(i).append(' ')
                    }
                    val result = sb.toString()
                """,
                syntaxSymbols = listOf(
                    "StringBuilder" to "Efficient mutable string builder for iterative assembly.",
                ),
                codeTitle = "Hoisting Invariants & Fast StringBuilder Loop",
                filePath = "src/main/kotlin/level04/LoopEfficiency.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun buildCsvRow(values: List<Int>): String {
                        val sb = StringBuilder()
                        val lastIdx = values.lastIndex // hoisted once
                        for ((idx, v) in values.withIndex()) {
                            sb.append(v)
                            if (idx < lastIdx) sb.append(',')
                        }
                        return sb.toString()
                    }

                    fun countMultiplesFast(limit: Int, divisor: Int): Int {
                        // O(n/d) using step instead of checking every integer with %
                        var count = 0
                        for (n in divisor..limit step divisor) {
                            count++
                        }
                        return count
                    }

                    fun main() {
                        println("CSV: ${'$'}{buildCsvRow(listOf(10, 20, 30, 40))}")
                        println("Multiples of 7 <= 50: ${'$'}{countMultiplesFast(50, 7)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–8 construct a comma-separated line in linear time via `StringBuilder`.",
                    "Lines 12–17 jump straight by `step divisor`, visiting only matching multiples (`7, 14, 21...`).",
                ),
                expectedOutput = """
                    CSV: 10,20,30,40
                    Multiples of 7 <= 50: 7
                """,
                androidExample = """
                    // Never allocate heavy objects (Paint, Regex, DateTimeFormatter) inside onDraw / LazyColumn loops:
                    val formatter = remember { SimpleDateFormat("MMM d", Locale.US) }
                """,
                realWorldUseCase = "Generating large CSV/JSON exports, scrolling frame-budget compliance (60–120fps Android UI), and large numeric searches.",
                commonMistakes = listOf(
                    "Building large strings with `var out = \"\"; for (...) out += item` inside hot loops.",
                    "Re-sorting or re-filtering an unchanged list inside an outer loop.",
                ),
                debuggingGuide = listOf(
                    "Check nested loops carefully: 10,000 × 10,000 = 100,000,000 passes! Always inspect whether the inner loop can `break` early or use a `step`/formula.",
                ),
                exerciseTitle = "Refactor String Concatenation Loop",
                exercisePrompt = "Rewrite `var s = \"\"; for (i in 1..5) s += i` to use `StringBuilder`.",
                exerciseStarterCode = """
                    fun main() {
                        // Use StringBuilder
                    }
                """,
                exerciseHint = "Create `val sb = StringBuilder()`, call `sb.append(i)` in `for (i in 1..5)`, then `println(sb.toString())`.",
                exerciseSolution = """
                    fun main() {
                        val sb = StringBuilder()
                        for (i in 1..5) {
                            sb.append(i)
                        }
                        println(sb.toString())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Hoist unchanging calculations out of loops.",
                    "Use `StringBuilder` for multi-pass text construction and tighten loop bounds (`sqrt(n)`, `step`).",
                ),
                references = listOf("Kotlin Docs: StringBuilder & Performance"),
                topics = listOf(
                    "Loop Invariant Hoisting" to "Moving constant setup outside loops.",
                    "Linear Text Assembly" to "Replacing `+=` string chains with `StringBuilder`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why is `StringBuilder` faster than `str += item` inside a loop of 10,000 iterations?",
                        options = listOf(
                            "`StringBuilder` avoids allocating and copying a brand-new `String` on every pass",
                            "`+=` throws exceptions after 100 strings",
                            "`StringBuilder` skips whitespace",
                            "Strings are mutable in Kotlin",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Strings are immutable; repeated `+=` copies all previous characters every time (O(n²)), whereas `StringBuilder` appends in O(n).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Compiling a `Regex` once before a loop instead of inside the loop is an example of hoisting loop-invariant work.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Constant work hoisted before the loop avoids repeated allocation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How many loop iterations does `countMultiplesFast(50, 7)` execute using `step 7`?",
                        options = listOf("50", "7", "8", "1"),
                        correctIndices = setOf(1),
                        explanation = "It visits only `7, 14, 21, 28, 35, 42, 49`—just 7 passes instead of 50.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What happens to performance when `isPrime(1_000_003)` checks `d * d <= n` vs `2 until n`?",
                        options = listOf(
                            "Identical speed",
                            "Drops worst-case checks from ~1,000,000 down to ~1,000 iterations",
                            "Checks 2x more numbers",
                            "Skips composite numbers",
                        ),
                        correctIndices = setOf(1),
                        explanation = "If `n` has a factor, at least one factor is `<= sqrt(n)` (~1,000 for 1,000,003).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which choices improve loop efficiency cleanly?",
                        options = listOf(
                            "Hoisting unchanging calculations above the loop",
                            "Using `break` as soon as a search target is found",
                            "Using `StringBuilder` for multi-pass string assembly",
                            "Resetting `var total = 0` inside every pass",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Hoisting, early `break`, and `StringBuilder` optimize performance; resetting `total` inside breaks logic.",
                    ),
                ),
                previousLessonId = "kt-lesson-071",
                nextLessonId = "kt-lesson-073",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 14,
            title = "Loop Efficiency & Performance",
            description = "Invariant hoisting, StringBuilder, early exits, and optimal bounds.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-04-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-073",
                moduleId = modId,
                orderIndex = 15,
                title = "Level 4 Capstone: Loop Toolkit & Menu App",
                shortDescription = "Unify Level 4 loop mastery into an interactive Math & Security Loop Toolkit combining all 12 practical programs.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 18,
                objectives = listOf(
                    "Select the right loop (`for`, `while`, `do-while`, `repeat`) for each problem domain.",
                    "Integrate Password Retry Gate, Menu Loop, and Numeric Algorithms cleanly.",
                    "Verify every edge case with deterministic trace outputs.",
                ),
                introduction = "This capstone ties together all 12 Level 4 practical programs—Multiplication Tables, Sum of Natural Numbers, Factorial, Prime Detection, Fibonacci, Reverse Number, Palindrome Checker, Digit Counting, Pattern Printing, Guessing Game, Password Retry, and Menu-Driven Dispatch.",
                theory = """
                    Loop Selection Cheat Sheet:
                    • **Known range or collection** -> `for (x in items)` / `for (i in 1..n)`
                    • **Fixed N-times action without index logic** -> `repeat(n)`
                    • **Condition-driven shrink/convergence (0+ passes)** -> `while (cond)`
                    • **Prompt/menu needing >= 1 execution** -> `do { ... } while (cond)`
                    • **Nested matrix/pattern** -> outer row `for` + inner column `for` (with optional `@label`)
                """,
                definitions = listOf(
                    "Loop Selection Matrix" to "Choosing `for`, `while`, `do-while`, or `repeat` based on whether bounds are fixed, condition-driven, or post-test.",
                ),
                syntax = """
                    do {
                        when (choice) {
                            1 -> runFactorial(5)
                            2 -> runPrimeCheck(29)
                            0 -> println("Exit")
                        }
                    } while (choice != 0)
                """,
                syntaxSymbols = listOf(
                    "do-while + when" to "Classic interactive CLI menu dispatch architecture.",
                ),
                codeTitle = "Capstone: CodeMaster Math & Security Loop Toolkit",
                filePath = "src/main/kotlin/level04/LoopCapstoneToolkit.kt",
                projectSetupNotes = "Standalone Kotlin file demonstrating a login retry guard followed by a menu loop.",
                sourceCode = """
                    fun main() {
                        // Phase 1: Password Retry Gate
                        val pinAttempts = listOf("1111", "9999")
                        val secret = "9999"
                        var tries = 0
                        var authenticated = false
                        do {
                            val pin = pinAttempts[tries++]
                            if (pin == secret) {
                                authenticated = true
                                println("Access granted on attempt #${'$'}tries")
                            } else {
                                println("Denied attempt #${'$'}tries")
                            }
                        } while (!authenticated && tries < pinAttempts.size && tries < 3)

                        if (!authenticated) return

                        // Phase 2: Menu-Driven Toolkit Execution
                        val commands = listOf(1, 2, 3, 0)
                        var cmdIdx = 0
                        var cmd: Int
                        do {
                            cmd = commands[cmdIdx++]
                            when (cmd) {
                                1 -> {
                                    var fact = 1L
                                    for (i in 2..6) fact *= i
                                    println("[1] 6! = ${'$'}fact")
                                }
                                2 -> {
                                    val n = 12321
                                    var t = n; var rev = 0
                                    while (t > 0) { rev = rev * 10 + t % 10; t /= 10 }
                                    println("[2] ${'$'}n palindrome=${'$'}{n == rev}")
                                }
                                3 -> {
                                    print("[3] Fib(6): ")
                                    var a = 0; var b = 1
                                    repeat(6) { print("${'$'}a "); val nx = a + b; a = b; b = nx }
                                    println()
                                }
                                0 -> println("[0] Session ended cleanly.")
                            }
                        } while (cmd != 0 && cmdIdx < commands.size)
                    }
                """,
                lineByLine = listOf(
                    "Lines 6–15 protect the toolkit behind a `do-while` password retry gate capped at 3 tries.",
                    "Line 17 guards against unauthorized continuation.",
                    "Lines 23–45 dispatch commands `1` (Factorial), `2` (Palindrome), `3` (Fibonacci), and `0` (Exit) cleanly.",
                ),
                expectedOutput = """
                    Denied attempt #1
                    Access granted on attempt #2
                    [1] 6! = 720
                    [2] 12321 palindrome=true
                    [3] Fib(6): 0 1 1 2 3 5 
                    [0] Session ended cleanly.
                """,
                androidExample = null,
                realWorldUseCase = "ATM/kiosk workflows, CLI developer tools, and batch data-processing pipelines.",
                commonMistakes = listOf(
                    "Forgetting to guard against `authenticated == false` before entering the menu loop.",
                    "Using `for` where `do-while` is needed for unknown retry counts.",
                ),
                debuggingGuide = listOf(
                    "Verify both success and lockout paths (e.g., 3 wrong PINs) when testing retry + menu combinations.",
                ),
                exerciseTitle = "Add Command 4: Sum 1..100",
                exercisePrompt = "Write a `when` branch for `cmd == 4` that computes the sum of `1..100` (`5050`) using a `for` loop.",
                exerciseStarterCode = """
                    fun main() {
                        val cmd = 4
                        when (cmd) {
                            4 -> {
                                // Sum 1..100
                            }
                        }
                    }
                """,
                exerciseHint = "`var sum = 0; for (i in 1..100) sum += i; println(sum)`.",
                exerciseSolution = """
                    fun main() {
                        val cmd = 4
                        when (cmd) {
                            4 -> {
                                var sum = 0
                                for (i in 1..100) sum += i
                                println(sum)
                            }
                        }
                    }
                """,
                miniProject = "Capstone Project: Extend `LoopCapstoneToolkit.kt` with commands for Multiplication Table, Prime Check, Pattern Pyramid, and Digit Counter.",
                summary = listOf(
                    "You completed all 15 modules of Level 4 (Loops and Iterations)!",
                    "Next Level: Level 5 — Functions and Lambda Expressions (`kt-level-05`).",
                ),
                references = listOf("Next Level: Level 5 — Functions and Lambda Expressions (`kt-level-05`)"),
                topics = listOf(
                    "Loop Selection Matrix" to "Choosing `for`, `while`, `do-while`, or `repeat` purposefully.",
                    "Integrated Menu Toolkit" to "Combining retry gates with iterative algorithms.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which loop construct is best suited when iterating over a `List<CourseModule>`?",
                        options = listOf("`for (module in modules)`", "`do-while`", "`while (true)`", "`break@outer`"),
                        correctIndices = setOf(0),
                        explanation = "Direct `for (item in collection)` is cleanest and safest for collections.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In the capstone code, what does command `[1]` print?",
                        options = listOf("120", "720", "5040", "36"),
                        correctIndices = setOf(1),
                        explanation = "`2 * 3 * 4 * 5 * 6 = 720`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `do-while` is ideal for menus because the prompt should display at least once before evaluating the exit choice.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Post-test execution guarantees the first menu prompt runs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "In Phase 1 of the capstone, what happens if `if (!authenticated) return` is removed and all 3 PINs fail?",
                        options = listOf(
                            "Compiler error",
                            "Execution falls straight into Phase 2 Menu even though authentication failed!",
                            "App crashes on `when`",
                            "Loop restarts automatically",
                        ),
                        correctIndices = setOf(1),
                        explanation = "The guard clause prevents unauthorized access after retry exhaustion.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all tasks cleanly solved by Level 4 loops:",
                        options = listOf(
                            "Multiplication tables and factorials",
                            "Prime number detection and Fibonacci sequences",
                            "Digit counting, number reversal, and palindrome checks",
                            "Password retry gates and menu-driven command loops",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All four sets represent practical Level 4 loop engineering skills.",
                    ),
                ),
                previousLessonId = "kt-lesson-072",
                nextLessonId = "kt-lesson-074",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-04",
            orderIndex = 15,
            title = "Capstone: Menu-Driven Loop Toolkit",
            description = "Unifying password retries, menu loops, and all 12 practical Level 4 programs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
