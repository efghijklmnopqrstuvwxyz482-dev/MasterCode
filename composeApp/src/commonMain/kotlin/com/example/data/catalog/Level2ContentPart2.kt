package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level2ContentPart2 {

    fun buildModules11To20(): List<CourseModule> = listOf(
        module11(),
        module12(),
        module13(),
        module14(),
        module15(),
        module16(),
        module17(),
        module18(),
        module19(),
        module20(),
    )

    private fun module11(): CourseModule {
        val modId = "kt-level-02-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-033",
                moduleId = modId,
                orderIndex = 1,
                title = "do-while Loops & Post-Test Execution",
                shortDescription = "Execute a loop body at least once before evaluating its continuation condition.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 8,
                objectives = listOf(
                    "Contrast post-test `do-while` loops with pre-test `while` loops.",
                    "Apply `do-while` for menu/retry validation flows.",
                ),
                introduction = "Sometimes an action—like showing a prompt or attempting a connection—must happen at least once before checking whether to repeat.",
                theory = """
                    Syntax & Behavior:
                    `do { ... } while (condition)` runs the body first, then checks `condition` at the bottom.
                    Even if `condition` is `false` initially, the body always executes **at least once**.
                """,
                definitions = listOf(
                    "Post-Test Loop" to "A loop (`do-while`) that executes its body once before checking the continuation condition.",
                ),
                syntax = """
                    do {
                        // runs at least once
                    } while (shouldRetry)
                """,
                syntaxSymbols = listOf(
                    "do { ... } while (cond)" to "Executes block first, then repeats while `cond` is true.",
                ),
                codeTitle = "Retry Loop with do-while",
                filePath = "src/main/kotlin/level02/DoWhileLoop.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val responses = listOf("invalid", "ok")
                        var idx = 0
                        var accepted = false

                        do {
                            val current = responses[idx]
                            println("Validating attempt ${'$'}{idx + 1}: '${'$'}current'")
                            accepted = current == "ok"
                            idx++
                        } while (!accepted && idx < responses.size)

                        println("Validation complete: accepted=${'$'}accepted")
                    }
                """,
                lineByLine = listOf(
                    "Line 6 enters the `do` block unconditionally on attempt 1.",
                    "Lines 7–10 read the current input, check `\"ok\"`, and advance `idx`.",
                    "Line 11 evaluates `!accepted && idx < responses.size` at the end of each pass.",
                ),
                expectedOutput = """
                    Validating attempt 1: 'invalid'
                    Validating attempt 2: 'ok'
                    Validation complete: accepted=true
                """,
                androidExample = null,
                realWorldUseCase = "Console menu loops and network retry-at-least-once handlers.",
                commonMistakes = listOf(
                    "Forgetting that variables declared *inside* the `do { ... }` body are NOT visible in `while (...)` at the bottom—declare loop condition variables *before* `do`!",
                ),
                debuggingGuide = listOf(
                    "Error 'Unresolved reference' inside `while (...)` -> move that `var` declaration above `do {`.",
                ),
                exerciseTitle = "Single-Execution Proof",
                exercisePrompt = "Write a `do-while` loop with `var runs = 0` and condition `while (false)` to verify it runs once.",
                exerciseStarterCode = """
                    fun main() {
                        var runs = 0
                        // Add do-while
                        println("Runs = ${'$'}runs")
                    }
                """,
                exerciseHint = "Put `runs++` inside `do { ... } while (false)`.",
                exerciseSolution = """
                    fun main() {
                        var runs = 0
                        do {
                            runs++
                        } while (false)
                        println("Runs = ${'$'}runs")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`do-while` guarantees at least 1 execution.",
                    "Variables checked in `while (...)` must be declared outside `do { ... }`.",
                ),
                references = listOf("Next Module: break, continue & Prime Number Checker"),
                topics = listOf(
                    "do-while Loops" to "Post-test execution and variable scope around `do`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `var c = 5; do { c += 2 } while (c < 5); println(c)` print?",
                        options = listOf("5", "7", "0", "Infinite loop"),
                        correctIndices = setOf(1),
                        explanation = "The `do` block executes once (`c` becomes `7`), then `7 < 5` is `false` so the loop ends.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 11,
            title = "do-while Loops",
            description = "Post-test do-while iteration and menu/validation flows.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-02-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-034",
                moduleId = modId,
                orderIndex = 1,
                title = "break, continue & Practical Program: Prime Number Checker",
                shortDescription = "Control loop jumps with break and continue, and build an efficient Prime Number Checker.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Exit loops early with `break` and skip iterations with `continue`.",
                    "Implement an optimized Prime Number Checker stopping at `sqrt(n)`.",
                ),
                introduction = "When searching for a divisor or filtering skipped records, `break` and `continue` keep loops fast and readable.",
                theory = """
                    • `break`: Terminates the nearest enclosing loop immediately.
                    • `continue`: Skips the remainder of the current iteration and jumps straight to the next iteration.

                    Prime Number Optimization:
                    An integer `n >= 2` is prime if it has no divisors other than `1` and `n`.
                    Instead of checking every divisor up to `n - 1`, we only test `d` from `2` while `d * d <= n`—and `break` immediately if `n % d == 0`!
                """,
                definitions = listOf(
                    "break" to "Exits the enclosing loop immediately.",
                    "continue" to "Skips to the next loop iteration.",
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
                    "break" to "Stops checking further divisors once one divisor is found.",
                ),
                codeTitle = "Practical Program: Prime Number Checker & continue Demo",
                filePath = "src/main/kotlin/level02/PrimeChecker.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun isPrime(n: Int): Boolean {
                        if (n < 2) return false
                        var d = 2
                        var prime = true
                        while (d * d <= n) {
                            if (n % d == 0) {
                                prime = false
                                break // Early exit: divisor found!
                            }
                            d++
                        }
                        return prime
                    }

                    fun main() {
                        val candidates = listOf(1, 2, 7, 12, 29, 35)
                        for (num in candidates) {
                            if (num < 2) {
                                println("${'$'}num skipped (< 2)")
                                continue
                            }
                            println("${'$'}num prime? ${'$'}{isPrime(num)}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 2 returns `false` for numbers less than `2`.",
                    "Lines 5–11 test divisors only up to `sqrt(n)` (`d * d <= n`).",
                    "Lines 6–9 set `prime = false` and `break` immediately on the first divisor.",
                    "Lines 18–21 demonstrate `continue` to skip candidates `< 2` before calling `isPrime`.",
                ),
                expectedOutput = """
                    1 skipped (< 2)
                    2 prime? true
                    7 prime? true
                    12 prime? false
                    29 prime? true
                    35 prime? false
                """,
                androidExample = null,
                realWorldUseCase = "Search-until-found optimizations and skipping malformed CSV rows (`if (line.isBlank()) continue`).",
                commonMistakes = listOf(
                    "Treating `1` as a prime number—mathematically `1` is NOT prime.",
                    "Using `continue` inside a `while` loop without advancing the counter first, causing an infinite loop!",
                ),
                debuggingGuide = listOf(
                    "Before placing `continue` in a `while` loop, ensure the loop counter increments BEFORE `continue`.",
                ),
                exerciseTitle = "Skip Multiples of 3",
                exercisePrompt = "Loop `1..10` and print all numbers except multiples of `3` using `continue`.",
                exerciseStarterCode = """
                    fun main() {
                        for (i in 1..10) {
                            // Use continue for i % 3 == 0
                        }
                    }
                """,
                exerciseHint = "Write `if (i % 3 == 0) continue; print(\"${'$'}i \")`.",
                exerciseSolution = """
                    fun main() {
                        for (i in 1..10) {
                            if (i % 3 == 0) continue
                            print("${'$'}i ")
                        }
                        println()
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`break` exits a loop early; `continue` skips to the next iteration.",
                    "Prime checking only requires testing divisors `d` with `d * d <= n`.",
                ),
                references = listOf("Next Module: Nested Loops"),
                topics = listOf(
                    "break and continue" to "Controlling loop execution early.",
                    "Prime Number Checker" to "`sqrt(n)` divisor loop with early `break`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which statement immediately exits the current loop completely?",
                        options = listOf("continue", "break", "skip", "pass"),
                        correctIndices = setOf(1),
                        explanation = "`break` exits the enclosing loop immediately.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `1` is a prime number.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Prime numbers are integers `>= 2` with exactly two positive divisors (`1` and themselves).",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 12,
            title = "break and continue",
            description = "Early loop exits with break, skipping with continue, and an optimized Prime Number Checker.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-02-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-035",
                moduleId = modId,
                orderIndex = 1,
                title = "Nested Loops & Labeled Jumps",
                shortDescription = "Process grids, 2D matrices, and patterns using nested loops and Kotlin loop labels.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Trace outer and inner loop execution counts.",
                    "Use labeled `break@outer` when exiting multiple nested loops at once.",
                ),
                introduction = "Grids, seating charts, and multiplication matrices require two coordinates (`row` and `col`) driven by nested loops.",
                theory = """
                    In a nested loop, the inner loop runs completely from start to finish for *each single iteration* of the outer loop. For `3` rows and `4` columns, the inner body executes `3 * 4 = 12` times.

                    Kotlin Labeled Jumps (`outer@`):
                    Plain `break` only exits the inner loop. Labeling the outer loop `outer@ for (...)` lets you call `break@outer` to exit both loops cleanly.
                """,
                definitions = listOf(
                    "Loop Label" to "An identifier followed by `@` (e.g., `outer@`) enabling targeted `break@outer` or `continue@outer`.",
                ),
                syntax = """
                    outer@ for (row in 1..3) {
                        for (col in 1..3) {
                            if (row * col == 6) break@outer
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "outer@" to "Attaches label `outer` to the loop.",
                    "break@outer" to "Exits the labeled outer loop directly.",
                ),
                codeTitle = "Grid Coordinates & Star Triangle",
                filePath = "src/main/kotlin/level02/NestedLoops.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        println("Right triangle:")
                        for (row in 1..4) {
                            for (col in 1..row) {
                                print("* ")
                            }
                            println()
                        }

                        println("Search 3x3 matrix for target 6:")
                        outer@ for (r in 1..3) {
                            for (c in 1..3) {
                                val cell = r * c
                                if (cell == 6) {
                                    println("Found 6 at (row=${'$'}r, col=${'$'}c)")
                                    break@outer
                                }
                            }
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 3–8 print `row` stars per row using `col in 1..row`.",
                    "Line 11 attaches label `outer@` to the outer row loop.",
                    "Line 16 exits both loops immediately once `(2, 3)` yields `6`.",
                ),
                expectedOutput = """
                    Right triangle:
                    * 
                    * * 
                    * * * 
                    * * * * 
                    Search 3x3 matrix for target 6:
                    Found 6 at (row=2, col=3)
                """,
                androidExample = null,
                realWorldUseCase = "2D game boards, calendar month grids, and matrix searches.",
                commonMistakes = listOf(
                    "Using the same loop variable name `i` in both outer and inner loops—always name them distinctly (`row`, `col`).",
                ),
                debuggingGuide = listOf(
                    "Print `(${'$'}row, ${'$'}col)` inside the inner loop when verifying grid bounds.",
                ),
                exerciseTitle = "3x3 Multiplication Matrix",
                exercisePrompt = "Use nested `for` loops `1..3` to print `r*c` separated by spaces on each row.",
                exerciseStarterCode = """
                    fun main() {
                        for (r in 1..3) {
                            // Inner loop c in 1..3
                            println()
                        }
                    }
                """,
                exerciseHint = "Inside inner loop call `print(\"${'$'}{r * c} \")`.",
                exerciseSolution = """
                    fun main() {
                        for (r in 1..3) {
                            for (c in 1..3) {
                                print("${'$'}{r * c} ")
                            }
                            println()
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Inner loops complete full cycles per outer iteration.",
                    "Use distinct loop variable names (`row`, `col`) and `@label` for multi-loop breaks.",
                ),
                references = listOf("Next Module: Functions Introduction"),
                topics = listOf(
                    "Nested Loops" to "Row/column iteration counts and grid patterns.",
                    "Labeled Jumps" to "Using `outer@` and `break@outer`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How many `*` characters are printed by `for (r in 1..3) for (c in 1..2) print(\"*\")`?",
                        options = listOf("3", "5", "6", "2"),
                        correctIndices = setOf(2),
                        explanation = "3 outer iterations × 2 inner iterations = 6 stars.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 13,
            title = "Nested Loops",
            description = "2D loop iteration, pattern generation, and labeled break/continue control.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-02-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-036",
                moduleId = modId,
                orderIndex = 1,
                title = "Functions Introduction & Modular Program Design",
                shortDescription = "Decompose repetitive logic into reusable, named Kotlin functions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Declare and invoke reusable Kotlin functions with `fun`.",
                    "Explain how functions improve testability and eliminate duplicated code.",
                ),
                introduction = "Putting every instruction inside `main()` creates unreadable walls of code. Functions give logic a clear name and make it testable.",
                theory = """
                    A function packages a cohesive task behind a descriptive name:
                    • Reduces duplication (DRY: Don't Repeat Yourself).
                    • Enables isolated unit testing (`assertEquals(120L, factorial(5))`).
                    • Improves readability inside `main()` and Compose screens.
                """,
                definitions = listOf(
                    "Function" to "A named, reusable block of code that performs a specific task and optionally returns a value.",
                ),
                syntax = """
                    fun printSectionDivider(title: String) {
                        println("=== ${'$'}title ===")
                    }
                """,
                syntaxSymbols = listOf(
                    "fun" to "Keyword introducing a function declaration.",
                ),
                codeTitle = "Modularized Helper Functions",
                filePath = "src/main/kotlin/level02/FunctionsIntro.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun printBanner(courseName: String) {
                        println("==============================")
                        println("  ${'$'}courseName")
                        println("==============================")
                    }

                    fun main() {
                        printBanner("CodeMaster Kotlin Level 2")
                        println("Functions keep main() concise and readable.")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–5 encapsulate banner formatting in `printBanner`.",
                    "Line 8 invokes `printBanner` from `main()`.",
                ),
                expectedOutput = """
                    ==============================
                      CodeMaster Kotlin Level 2
                    ==============================
                    Functions keep main() concise and readable.
                """,
                androidExample = "Every screen and reusable card in Jetpack Compose (`KotlinCourseCard`, `AcademyTopBar`) is a `@Composable` function.",
                realWorldUseCase = "Splitting data formatting, validation, and UI rendering into focused functions.",
                commonMistakes = listOf(
                    "Writing a 200-line `main()` instead of extracting cohesive helper functions.",
                ),
                debuggingGuide = listOf(
                    "If a function compiles but never runs, verify you actually *called* it from `main()` or another function.",
                ),
                exerciseTitle = "Extract a Greeting Function",
                exercisePrompt = "Define `greetStudent(name: String)` and call it twice from `main()`.",
                exerciseStarterCode = """
                    // Define greetStudent

                    fun main() {
                        // Call twice
                    }
                """,
                exerciseHint = "Write `fun greetStudent(name: String) { println(\"Welcome, ${'$'}name!\") }`.",
                exerciseSolution = """
                    fun greetStudent(name: String) {
                        println("Welcome, ${'$'}name!")
                    }

                    fun main() {
                        greetStudent("Nadia")
                        greetStudent("Omar")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Functions break large programs into small, reusable, testable units.",
                ),
                references = listOf("Next Module: Function Parameters"),
                topics = listOf(
                    "Functions Introduction" to "Declaring, calling, and modularizing with `fun`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, a function can be declared at the top level of a file without enclosing it in a class.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Top-level functions are first-class citizens in Kotlin.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 14,
            title = "Functions Introduction",
            description = "Declaring and invoking reusable functions for modular program design.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-02-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-037",
                moduleId = modId,
                orderIndex = 1,
                title = "Function Parameters & Argument Passing",
                shortDescription = "Pass typed inputs into functions and understand immutable parameter bindings.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Declare typed parameters (`name: Type`) on functions.",
                    "Explain why Kotlin function parameters are read-only (`val`) inside the function body.",
                ),
                introduction = "Parameters turn rigid functions into flexible, general-purpose tools that work with any input data.",
                theory = """
                    Parameters vs Arguments:
                    • Parameter: the named variable in the function signature (`fun area(width: Int, height: Int)`).
                    • Argument: the actual value passed at the call site (`area(5, 10)`).

                    Crucial Kotlin Rule: Every parameter in Kotlin is implicitly `val` (read-only)! You cannot reassign `width = 0` inside the function body—this prevents accidental mutation bugs.
                """,
                definitions = listOf(
                    "Parameter" to "Input variable declared in a function header using `name: Type`.",
                    "Argument" to "Actual value supplied when calling a function.",
                ),
                syntax = """
                    fun rectangleArea(width: Int, height: Int): Int {
                        return width * height
                    }
                """,
                syntaxSymbols = listOf(
                    "width: Int" to "Mandatory explicit type annotation on every parameter.",
                ),
                codeTitle = "Multi-Parameter Function Demo",
                filePath = "src/main/kotlin/level02/FunctionParameters.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun formatProgress(completed: Int, total: Int) {
                        val safeTotal = if (total <= 0) 1 else total
                        val percent = (completed * 100) / safeTotal
                        println("Completed ${'$'}completed of ${'$'}total (${'$'}percent%)")
                    }

                    fun main() {
                        formatProgress(3, 10)
                        formatProgress(20, 20)
                    }
                """,
                lineByLine = listOf(
                    "Line 1 requires explicit `: Int` types for both `completed` and `total`.",
                    "Line 2 derives a local `safeTotal` because parameter `total` itself cannot be reassigned.",
                    "Lines 8–9 invoke `formatProgress` with two different argument pairs.",
                ),
                expectedOutput = """
                    Completed 3 of 10 (30%)
                    Completed 20 of 20 (100%)
                """,
                androidExample = null,
                realWorldUseCase = "Passing `courseId: String` and `lessonId: String` into navigation routes and repository queries.",
                commonMistakes = listOf(
                    "Omitting parameter types (`fun add(a, b)`)—parameter types are ALWAYS mandatory in Kotlin.",
                    "Trying to reassign a parameter (`a = a + 1`) inside the function.",
                ),
                debuggingGuide = listOf(
                    "Compiler error 'Val cannot be reassigned' on a parameter -> introduce a local `var` or `val` instead.",
                ),
                exerciseTitle = "Simple Interest Helper",
                exercisePrompt = "Write `printInterest(principal: Double, ratePercent: Double, years: Int)` computing `(principal * ratePercent * years) / 100.0`.",
                exerciseStarterCode = """
                    fun printInterest(principal: Double, ratePercent: Double, years: Int) {
                        // Compute and print
                    }

                    fun main() {
                        printInterest(1000.0, 5.0, 2)
                    }
                """,
                exerciseHint = "Store `val interest = (principal * ratePercent * years) / 100.0` and print it.",
                exerciseSolution = """
                    fun printInterest(principal: Double, ratePercent: Double, years: Int) {
                        val interest = (principal * ratePercent * years) / 100.0
                        println("Interest = ${'$'}interest")
                    }

                    fun main() {
                        printInterest(1000.0, 5.0, 2)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Every function parameter requires an explicit `: Type`.",
                    "Parameters are implicitly `val` and cannot be reassigned.",
                ),
                references = listOf("Next Module: Return Types & Unit"),
                topics = listOf(
                    "Function Parameters" to "Required parameter types and immutable bindings.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: You can reassign a function parameter (`param = 10`) inside a Kotlin function body.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Kotlin parameters are always read-only (`val`).",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 15,
            title = "Function Parameters",
            description = "Typed parameters, call-site arguments, and immutable parameter semantics.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module16(): CourseModule {
        val modId = "kt-level-02-module-16"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-038",
                moduleId = modId,
                orderIndex = 1,
                title = "Return Types, return Keyword & Unit",
                shortDescription = "Return typed outputs from block-body functions and understand Kotlin's Unit type.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Specify explicit return types `: ReturnType` on functions returning values.",
                    "Explain what `Unit` represents compared to Java's `void`.",
                ),
                introduction = "Pure calculation functions return values to their callers instead of printing directly—making them composable and testable.",
                theory = """
                    • Returning a Value: Write `: Type` after the parameter list and use `return value`.
                    • `Unit`: When a function performs an action without returning a meaningful value (like `println`), its return type is `Unit` (which can be omitted). Unlike `void`, `Unit` is an actual singleton object type—making generic functions like `Result<Unit>` clean and consistent!
                """,
                definitions = listOf(
                    "Unit" to "Kotlin's type with a single value (`Unit`) representing 'no meaningful return value', analogous to `void`.",
                ),
                syntax = """
                    fun isPassing(score: Int, threshold: Int): Boolean {
                        return score >= threshold
                    }
                """,
                syntaxSymbols = listOf(
                    ": Boolean" to "Declares the exact type returned by the function.",
                    "return" to "Exits the function immediately and hands back the result.",
                ),
                codeTitle = "Typed Return Values vs Unit",
                filePath = "src/main/kotlin/level02/ReturnTypes.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun computePercentage(correct: Int, total: Int): Int {
                        if (total <= 0) return 0
                        return (correct * 100) / total
                    }

                    fun logScore(name: String, percent: Int): Unit {
                        println("${'$'}name achieved ${'$'}percent%")
                    }

                    fun main() {
                        val pct = computePercentage(7, 10)
                        logScore("Amina", pct)
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 return an `Int` percentage with an early `0` guard for `total <= 0`.",
                    "Lines 6–8 declare explicit `: Unit` (optional) on a printing procedure.",
                    "Lines 11–12 capture the returned value and pass it to `logScore`.",
                ),
                expectedOutput = """
                    Amina achieved 70%
                """,
                androidExample = "Repository methods like `suspend fun enrollInCourse(courseId: String): Result<Unit>` use `Unit` to represent a successful operation with no payload.",
                realWorldUseCase = "Keeping computation functions pure (`return value`) so unit tests can assert return values directly.",
                commonMistakes = listOf(
                    "Forgetting `: ReturnType` on a block-body function `{ ... }`—Kotlin defaults omitted return types on `{ ... }` blocks to `Unit`, causing `return 42` to fail!",
                ),
                debuggingGuide = listOf(
                    "Error 'Type mismatch: inferred type is Int but Unit was expected' -> add `: Int` after the parameter parentheses.",
                ),
                exerciseTitle = "Max of Three Function",
                exercisePrompt = "Write `maxOfThree(a: Int, b: Int, c: Int): Int` returning the largest integer.",
                exerciseStarterCode = """
                    fun maxOfThree(a: Int, b: Int, c: Int): Int {
                        return 0
                    }

                    fun main() {
                        println(maxOfThree(14, 29, 8))
                    }
                """,
                exerciseHint = "Use `return maxOf(a, maxOf(b, c))` or `if` comparisons.",
                exerciseSolution = """
                    fun maxOfThree(a: Int, b: Int, c: Int): Int {
                        val abMax = if (a >= b) a else b
                        return if (abMax >= c) abMax else c
                    }

                    fun main() {
                        println(maxOfThree(14, 29, 8))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Block-body functions returning values MUST declare `: ReturnType`.",
                    "Functions without a meaningful value return `Unit`.",
                ),
                references = listOf("Next Module: Default & Named Arguments + Simple Billing"),
                topics = listOf(
                    "Return Types & Unit" to "Declaring return types, `return`, and `Unit`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `fun double(n: Int) { return n * 2 }` fail to compile?",
                        options = listOf(
                            "Missing `: Int` return type before `{`",
                            "`n * 2` must be a String",
                            "`return` is invalid in Kotlin",
                            "Nothing is wrong",
                        ),
                        correctIndices = setOf(0),
                        explanation = "A block-body function `{ ... }` without an explicit `: ReturnType` defaults to `Unit`.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 16,
            title = "Return Types",
            description = "Explicit function return types, early returns, and Kotlin's Unit type.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module17(): CourseModule {
        val modId = "kt-level-02-module-17"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-039",
                moduleId = modId,
                orderIndex = 1,
                title = "Default & Named Arguments + Practical Program: Simple Billing Calculation",
                shortDescription = "Eliminate overloaded wrappers with default parameter values, named arguments, and build a billing calculator.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Provide sensible default values in function signatures.",
                    "Call functions with named arguments (`taxRate = 0.08`) in any order for clarity.",
                    "Build a practical invoice/billing calculator.",
                ),
                introduction = "In Java, supporting optional parameters required writing multiple overloaded methods. Kotlin handles optional and self-documenting calls natively with default and named arguments.",
                theory = """
                    • Default Arguments: `fun calculateBill(unitPrice: Double, quantity: Int = 1, taxPercent: Double = 5.0, discountPercent: Double = 0.0)`
                    • Named Arguments: `calculateBill(unitPrice = 200.0, discountPercent = 10.0)` skips `quantity` and `taxPercent` cleanly, keeping defaults!
                    • Named arguments also prevent parameter-swapping bugs when several parameters share the same type (`Double`, `Boolean`).
                """,
                definitions = listOf(
                    "Default Argument" to "A fallback parameter value specified with `=` in the function signature.",
                    "Named Argument" to "Explicitly naming the target parameter at the call site (`name = value`).",
                ),
                syntax = """
                    fun calculateBill(price: Double, qty: Int = 1, taxRate: Double = 0.05): Double
                """,
                syntaxSymbols = listOf(
                    "qty: Int = 1" to "Default value used when caller omits `qty`.",
                    "taxRate = 0.1" to "Named argument at the call site.",
                ),
                codeTitle = "Practical Program: Simple Billing Calculation",
                filePath = "src/main/kotlin/level02/SimpleBilling.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun calculateBill(
                        itemName: String,
                        unitPrice: Double,
                        quantity: Int = 1,
                        discountPercent: Double = 0.0,
                        taxPercent: Double = 8.0,
                    ): Double {
                        val subtotal = unitPrice * quantity
                        val discountAmount = subtotal * (discountPercent / 100.0)
                        val discounted = subtotal - discountAmount
                        val taxAmount = discounted * (taxPercent / 100.0)
                        val finalTotal = discounted + taxAmount

                        println("${'$'}itemName x${'$'}quantity | Subtotal=${'$'}subtotal | Discount=-${'$'}discountAmount | Tax=+${'$'}taxAmount | Total=${'$'}finalTotal")
                        return finalTotal
                    }

                    fun main() {
                        calculateBill(itemName = "USB-C Hub", unitPrice = 50.0)
                        calculateBill(
                            itemName = "Mechanical Keyboard",
                            unitPrice = 100.0,
                            quantity = 2,
                            discountPercent = 10.0,
                        )
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–7 declare defaults for `quantity`, `discountPercent`, and `taxPercent`.",
                    "Lines 8–12 compute subtotal, subtract discount, and apply tax on the discounted amount.",
                    "Line 19 omits optional parameters, relying on defaults (`qty=1, discount=0%, tax=8%`).",
                    "Lines 20–25 override `quantity` and `discountPercent` by name while keeping default `taxPercent`.",
                ),
                expectedOutput = """
                    USB-C Hub x1 | Subtotal=50.0 | Discount=-0.0 | Tax=+4.0 | Total=54.0
                    Mechanical Keyboard x2 | Subtotal=200.0 | Discount=-20.0 | Tax=+14.4 | Total=194.4
                """,
                androidExample = "Every Jetpack Compose composable (`Text`, `Button`, `Card`, `LazyColumn`) relies heavily on default and named arguments.",
                realWorldUseCase = "E-commerce checkout calculators, configurable API clients, and declarative UI components.",
                commonMistakes = listOf(
                    "Passing positional arguments after skipping an earlier optional parameter without naming the later ones.",
                ),
                debuggingGuide = listOf(
                    "Whenever a function has 3+ parameters of the same type, use named arguments at every call site.",
                ),
                exerciseTitle = "Shipping Fee Helper",
                exercisePrompt = "Call `calculateBill` with `itemName = \"Mouse\"`, `unitPrice = 40.0`, `taxPercent = 0.0` (tax-exempt).",
                exerciseStarterCode = """
                    fun main() {
                        // Call calculateBill with named taxPercent = 0.0
                    }
                """,
                exerciseHint = "Name `taxPercent = 0.0` so `quantity` and `discountPercent` keep their defaults.",
                exerciseSolution = """
                    fun main() {
                        val total = calculateBill(itemName = "Mouse", unitPrice = 40.0, taxPercent = 0.0)
                        println("Charged: ${'$'}total")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Default arguments eliminate repetitive overloads.",
                    "Named arguments make call sites self-documenting and let you override any subset of optional parameters.",
                ),
                references = listOf("Next Module: Single-expression Functions"),
                topics = listOf(
                    "Default & Named Arguments" to "Optional parameter values and named call sites.",
                    "Simple Billing Calculation" to "Subtotal, discount, and tax pipeline.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Kotlin feature replaces most Java method overloads?",
                        options = listOf("Semicolons", "Default arguments", "Goto labels", "Manual casting"),
                        correctIndices = setOf(1),
                        explanation = "Default arguments allow one function declaration to serve callers omitting optional parameters.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "For `fun calc(a: Int = 2, b: Int = 5) = a * b`, what does `calc(b = 10)` return?",
                        options = listOf("50", "20", "12", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`a` uses its default `2` while `b` is overridden to `10`: `2 * 10 = 20`.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 17,
            title = "Default and Named Arguments",
            description = "Default parameter values, named call-site arguments, and Simple Billing Calculation.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module18(): CourseModule {
        val modId = "kt-level-02-module-18"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-040",
                moduleId = modId,
                orderIndex = 1,
                title = "Single-Expression Functions",
                shortDescription = "Write concise expression-body functions using = and understand return-type inference.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 8,
                objectives = listOf(
                    "Convert one-expression functions into clean `= expr` syntax.",
                    "Know when to keep explicit return types on expression-body functions.",
                ),
                introduction = "When a function simply evaluates and returns a single expression—such as `if`, `when`, or a formula—Kotlin lets you replace `{ return ... }` with `=`.",
                theory = """
                    Expression-Body Syntax:
                    `fun square(n: Int): Int = n * n`

                    Unlike block-body `{ ... }` functions, single-expression `=` functions can also infer their return type (`fun isEven(n: Int) = n % 2 == 0`). However, for public APIs, keeping `: ReturnType` explicit documents the contract clearly.
                """,
                definitions = listOf(
                    "Expression-Body Function" to "A function whose body is a single expression preceded by `=` instead of `{ return ... }`.",
                ),
                syntax = """
                    fun isAdult(age: Int): Boolean = age >= 18
                """,
                syntaxSymbols = listOf(
                    "=" to "Replaces `{ return ... }` for single-expression functions.",
                ),
                codeTitle = "Concise Single-Expression Helpers",
                filePath = "src/main/kotlin/level02/SingleExpressionFunctions.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun isEven(n: Int): Boolean = n % 2 == 0
                    fun celsiusToFahrenheit(c: Double): Double = (c * 9.0 / 5.0) + 32.0
                    fun passFailLabel(score: Int): String = if (score >= 70) "Pass" else "Fail"

                    fun main() {
                        println("10 even? ${'$'}{isEven(10)}")
                        println("25C in F: ${'$'}{celsiusToFahrenheit(25.0)}")
                        println("Score 75: ${'$'}{passFailLabel(75)}")
                    }
                """,
                lineByLine = listOf(
                    "Line 1 writes a boolean predicate concisely with `=`.",
                    "Line 2 writes a temperature conversion formula as a single expression.",
                    "Line 3 combines `=` with an `if-else` expression.",
                ),
                expectedOutput = """
                    10 even? true
                    25C in F: 77.0
                    Score 75: Pass
                """,
                androidExample = "ViewModel helper properties and route builders (`fun courseDetails(id: String) = \"course_details/${'$'}id\"`) use single-expression functions.",
                realWorldUseCase = "Pure mappers, predicates, and formatting utilities.",
                commonMistakes = listOf(
                    "Writing `return` inside a single-expression `=` function (`fun f(x: Int) = return x` is illegal!).",
                ),
                debuggingGuide = listOf(
                    "If the compiler rejects `return` after `=`, simply delete the `return` keyword.",
                ),
                exerciseTitle = "Single-Expression Discount Check",
                exercisePrompt = "Rewrite `fun hasFreeShipping(total: Double): Boolean` as a single-expression function returning `true` when `total >= 50.0`.",
                exerciseStarterCode = """
                    fun hasFreeShipping(total: Double): Boolean {
                        return total >= 50.0
                    }

                    fun main() {
                        println(hasFreeShipping(65.0))
                    }
                """,
                exerciseHint = "Replace `{ return ... }` with `= total >= 50.0`.",
                exerciseSolution = """
                    fun hasFreeShipping(total: Double): Boolean = total >= 50.0

                    fun main() {
                        println(hasFreeShipping(65.0))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use `=` for single-expression functions without `{}` or `return`.",
                ),
                references = listOf("Next Module: Local Variables and Scope"),
                topics = listOf(
                    "Single-Expression Functions" to "`=` body syntax and return type rules.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What is wrong with `fun cube(n: Int): Int = return n * n * n`?",
                        options = listOf(
                            "`return` is not allowed in `=` single-expression functions",
                            "`n * n * n` overflows",
                            "Missing `{}` braces",
                            "Nothing is wrong",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Remove `return` when using `=` expression-body syntax: `fun cube(n: Int): Int = n * n * n`.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 18,
            title = "Single-expression Functions",
            description = "Concise expression-body functions and return type inference.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module19(): CourseModule {
        val modId = "kt-level-02-module-19"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-041",
                moduleId = modId,
                orderIndex = 1,
                title = "Local Variables, Lexical Scope & Variable Shadowing",
                shortDescription = "Understand variable lifetimes across blocks, functions, and loops—and avoid shadowing traps.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Determine where a variable is visible based on enclosing `{ ... }` blocks.",
                    "Recognize variable shadowing and avoid it for clarity.",
                ),
                introduction = "Scope controls where variables live and die. Keeping variables scoped as narrowly as possible prevents stale state from leaking across unrelated code.",
                theory = """
                    Lexical Scope Rules:
                    1. A variable declared inside `{ ... }` (a function, `if` block, or `for` loop) exists ONLY inside that block and nested sub-blocks.
                    2. Once execution leaves `{ ... }`, local variables go out of scope and cannot be referenced outside.
                    3. Shadowing: Declaring an inner variable with the exact same name as an outer variable hides the outer one inside the inner block—usually a source of confusion and compiler warnings (`Name shadowed`).
                """,
                definitions = listOf(
                    "Scope" to "The region of source code in which a declared identifier can be accessed.",
                    "Variable Shadowing" to "Declaring a variable in an inner scope with the same name as one in an outer scope.",
                ),
                syntax = """
                    fun demo() {
                        val outer = 10
                        if (outer > 5) {
                            val inner = 20 // Visible only inside this if block
                            println(outer + inner)
                        }
                        // inner is NOT accessible here!
                    }
                """,
                syntaxSymbols = listOf(
                    "{ ... }" to "Defines a lexical scope boundary.",
                ),
                codeTitle = "Block Scope & Clean Naming",
                filePath = "src/main/kotlin/level02/VariablesAndScope.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    const val GLOBAL_PASSING_SCORE = 70

                    fun evaluateAttempt(studentScore: Int) {
                        val passed = studentScore >= GLOBAL_PASSING_SCORE
                        if (passed) {
                            val badge = "Certificate Eligible"
                            println("Score ${'$'}studentScore -> ${'$'}badge")
                        } else {
                            val gap = GLOBAL_PASSING_SCORE - studentScore
                            println("Score ${'$'}studentScore -> Need ${'$'}gap more points")
                        }
                        // Neither `badge` nor `gap` exists out here!
                    }

                    fun main() {
                        evaluateAttempt(85)
                        evaluateAttempt(62)
                    }
                """,
                lineByLine = listOf(
                    "Line 1 is file-scoped (`GLOBAL_PASSING_SCORE`), visible across functions in the file.",
                    "Line 4 `passed` lives for the duration of `evaluateAttempt`.",
                    "Line 6 `badge` lives only inside the `if (passed)` block.",
                    "Line 9 `gap` lives only inside the `else` block.",
                ),
                expectedOutput = """
                    Score 85 -> Certificate Eligible
                    Score 62 -> Need 8 more points
                """,
                androidExample = null,
                realWorldUseCase = "Keeping temporary loop/calculation variables tightly scoped so functions stay side-effect free.",
                commonMistakes = listOf(
                    "Declaring a `var result` inside an `if` block and trying to print it *after* the `if` block (fix by assigning `val result = if (...) ... else ...`).",
                    "Accidentally shadowing a parameter name inside a nested lambda or block.",
                ),
                debuggingGuide = listOf(
                    "Compiler warning 'Name shadowed' -> rename the inner variable to something more descriptive.",
                ),
                exerciseTitle = "Fix Scope Error",
                exercisePrompt = "Fix the code so `label` is accessible at `println(label)` without shadowing.",
                exerciseStarterCode = """
                    fun main() {
                        val temp = 32
                        if (temp > 30) {
                            val label = "Hot"
                        }
                        // println(label) -> currently out of scope!
                    }
                """,
                exerciseHint = "Use `val label = if (temp > 30) \"Hot\" else \"Mild\"`.",
                exerciseSolution = """
                    fun main() {
                        val temp = 32
                        val label = if (temp > 30) "Hot" else "Mild"
                        println(label)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Local variables exist only inside their enclosing `{ ... }` block.",
                    "Avoid variable shadowing; prefer narrow scopes and `if`/`when` expressions.",
                ),
                references = listOf("Next Module: Basic Problem Solving & Student Result System"),
                topics = listOf(
                    "Local Variables & Scope" to "Block lifetimes, file scope, and variable shadowing.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Where is `val bonus` accessible in `if (ok) { val bonus = 5 }`?",
                        options = listOf("Anywhere in the file", "Anywhere in the enclosing function", "Only inside the `if (ok)` block", "Only on the next line outside `}`"),
                        correctIndices = setOf(2),
                        explanation = "Variables declared inside `{ ... }` are scoped strictly to that block.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 19,
            title = "Local Variables and Scope",
            description = "Lexical block scope, variable lifetimes, file-level constants, and avoiding shadowing.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module20(): CourseModule {
        val modId = "kt-level-02-module-20"
        val l1 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-042",
                moduleId = modId,
                orderIndex = 1,
                title = "Practical Program: Basic Student Result System",
                shortDescription = "Combine functions, loops, conditions, ranges, and billing/grading logic into a Student Result System.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Decompose a multi-step problem into pure calculation functions and formatted reporting.",
                    "Process a batch of student marks computing totals, averages, pass/fail status, and letter grades.",
                ),
                introduction = "Real applications combine everything you learned in Levels 1 and 2—variables, type conversion, loops, `if`/`when` expressions, and modular functions.",
                theory = """
                    Problem-Solving Blueprint:
                    1. Validate inputs (guard empty subject lists or out-of-range marks).
                    2. Compute pure metrics (`totalMarks`, `average`, `grade`, `passed`).
                    3. Format clean, readable output separately from the math logic.
                """,
                definitions = listOf(
                    "Separation of Concerns" to "Keeping calculation logic separate from console/UI formatting so calculations can be unit-tested easily.",
                ),
                syntax = """
                    data class StudentResult(val name: String, val average: Double, val grade: String, val passed: Boolean)
                """,
                syntaxSymbols = listOf(
                    "data class" to "Immutable container holding computed student result fields.",
                ),
                codeTitle = "Mini-Project: Basic Student Result System",
                filePath = "src/main/kotlin/level02/StudentResultSystem.kt",
                projectSetupNotes = "Standalone Level 2 capstone program.",
                sourceCode = """
                    data class StudentReport(
                        val name: String,
                        val total: Int,
                        val average: Double,
                        val grade: String,
                        val passed: Boolean,
                    )

                    fun determineGrade(average: Double): String = when {
                        average >= 90.0 -> "A"
                        average >= 80.0 -> "B"
                        average >= 70.0 -> "C"
                        average >= 60.0 -> "D"
                        else -> "F"
                    }

                    fun evaluateStudent(name: String, marks: List<Int>): StudentReport? {
                        if (marks.isEmpty()) return null
                        var total = 0
                        var allSubjectsPassed = true
                        for (mark in marks) {
                            if (mark !in 0..100) return null
                            if (mark < 40) allSubjectsPassed = false
                            total += mark
                        }
                        val average = total.toDouble() / marks.size
                        val grade = determineGrade(average)
                        val passed = allSubjectsPassed && average >= 60.0
                        return StudentReport(name, total, average, grade, passed)
                    }

                    fun main() {
                        val roster = mapOf(
                            "Amina" to listOf(92, 88, 95),
                            "Rohan" to listOf(75, 35, 80),
                            "Elena" to listOf(64, 70, 68),
                        )
                        for ((student, scores) in roster) {
                            val report = evaluateStudent(student, scores)
                            if (report == null) {
                                println("${'$'}student: Invalid marks")
                            } else {
                                val status = if (report.passed) "PASS" else "FAIL"
                                println("${'$'}{report.name} | Total=${'$'}{report.total} | Avg=${'$'}{"%.1f".format(report.average)} | Grade=${'$'}{report.grade} | ${'$'}status")
                            }
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–7 define an immutable `StudentReport` model.",
                    "Lines 9–15 map numeric average to letter grade via subjectless `when`.",
                    "Lines 17–30 validate marks (`0..100`), track minimum subject pass (`>= 40`), compute exact `Double` average, and return `StudentReport?`.",
                    "Lines 32–45 run three realistic cases—including Rohan failing one subject despite a 63.3 average!",
                ),
                expectedOutput = """
                    Amina | Total=275 | Avg=91.7 | Grade=A | PASS
                    Rohan | Total=190 | Avg=63.3 | Grade=D | FAIL
                    Elena | Total=202 | Avg=67.3 | Grade=D | PASS
                """,
                androidExample = "This exact pattern—immutable model + pure evaluation function + separate UI formatter—is the foundation of Android ViewModel architecture.",
                realWorldUseCase = "Academic portals, assessment grading engines, and automated compliance scoring.",
                commonMistakes = listOf(
                    "Using integer division `total / marks.size`, truncating averages like `67.3` down to `67`.",
                ),
                debuggingGuide = listOf(
                    "Test edge cases: empty list, mark `< 0`, mark `> 100`, and single-subject failure.",
                ),
                exerciseTitle = "Add Top Scorer Finder",
                exercisePrompt = "Given a list of `StudentReport`s, write a loop to find the student with the highest `average`.",
                exerciseStarterCode = """
                    fun findTopStudent(reports: List<StudentReport>): StudentReport? {
                        // Track best report
                        return null
                    }
                """,
                exerciseHint = "Initialize `var best = reports.firstOrNull()` and loop to compare `report.average > best.average`.",
                exerciseSolution = """
                    fun findTopStudent(reports: List<StudentReport>): StudentReport? {
                        var best: StudentReport? = null
                        for (report in reports) {
                            if (best == null || report.average > best.average) {
                                best = report
                            }
                        }
                        return best
                    }
                """,
                miniProject = "Build a console Student Result System supporting 5 subjects, minimum subject pass rules, total/average calculation, letter grades, and class summary statistics.",
                summary = listOf(
                    "Combine validation guards, loops, explicit `.toDouble()` division, and `when` grading into clean modular functions.",
                ),
                references = listOf("Next Lesson: Problem-Solving Patterns & Interactive Loop Summary"),
                topics = listOf(
                    "Basic Problem Solving" to "Breaking requirements into validated functions.",
                    "Student Result System" to "Totals, averages, per-subject rules, and grading.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does Rohan receive `FAIL` despite having a `63.3` average (`>= 60.0`)?",
                        options = listOf(
                            "Average must be 70",
                            "One of Rohan's subject marks (`35`) is below `40`, setting `allSubjectsPassed = false`",
                            "Grade D always fails",
                            "Integer division bug",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Line 23 requires every individual subject to be `>= 40` in addition to `average >= 60.0`.",
                    ),
                ),
                nextLessonId = "kt-lesson-043",
            )
        )

        val l2 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-043",
                moduleId = modId,
                orderIndex = 2,
                title = "Problem-Solving Synthesis: Combined Utility Suite",
                shortDescription = "Unite calculator, parity, sign, factorial, and prime checks into one clean command dispatcher.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Combine multiple Level 2 algorithms behind a single clean dispatcher function.",
                    "Verify every branch with deterministic sample inputs.",
                ),
                introduction = "Before advancing to Level 3 (Conditions & Control Flow in depth), let's consolidate every Level 2 utility into one cohesive, menu-driven program.",
                theory = """
                    A well-structured utility program routes user commands (`"sign"`, `"even"`, `"fact"`, `"prime"`) via `when` to small, focused helper functions—never cramming all logic inside one giant loop.
                """,
                definitions = listOf(
                    "Command Dispatcher" to "A function using `when` to route an operation name to the right helper function.",
                ),
                syntax = """
                    when (command) {
                        "even" -> checkEven(value)
                        "prime" -> checkPrime(value)
                    }
                """,
                syntaxSymbols = listOf(
                    "when (command)" to "Clean string command routing.",
                ),
                codeTitle = "Level 2 Synthesis: Math & Logic Utility Suite",
                filePath = "src/main/kotlin/level02/UtilitySuite.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun isEvenNum(n: Int): Boolean = n % 2 == 0

                    fun isPrimeNum(n: Int): Boolean {
                        if (n < 2) return false
                        var d = 2
                        while (d * d <= n) {
                            if (n % d == 0) return false
                            d++
                        }
                        return true
                    }

                    fun runCommand(command: String, value: Int): String = when (command.lowercase()) {
                        "sign" -> if (value > 0) "Positive" else if (value < 0) "Negative" else "Zero"
                        "even" -> if (isEvenNum(value)) "Even" else "Odd"
                        "prime" -> if (isPrimeNum(value)) "Prime" else "Not Prime"
                        else -> "Unknown command '${'$'}command'"
                    }

                    fun main() {
                        val tasks = listOf("sign" to -5, "even" to 14, "prime" to 17, "prime" to 15)
                        for ((cmd, num) in tasks) {
                            println("${'$'}cmd(${'$'}num) -> ${'$'}{runCommand(cmd, num)}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 1 defines single-expression `isEvenNum`.",
                    "Lines 3–11 define early-returning `isPrimeNum`.",
                    "Lines 13–18 route normalized lowercase commands via `when`.",
                    "Lines 21–24 execute four task pairs and print results.",
                ),
                expectedOutput = """
                    sign(-5) -> Negative
                    even(14) -> Even
                    prime(17) -> Prime
                    prime(15) -> Not Prime
                """,
                androidExample = null,
                realWorldUseCase = "CLI tools, ViewModel intent dispatchers (`onAction(Action)`), and rule engines.",
                commonMistakes = listOf(
                    "Forgetting `.lowercase()` when matching user-entered text commands.",
                ),
                debuggingGuide = listOf(
                    "Include the unknown command string in the `else` message so typos are obvious during testing.",
                ),
                exerciseTitle = "Add Square Command",
                exercisePrompt = "Add a `\"square\"` branch to `runCommand` returning `(value * value).toString()`.",
                exerciseStarterCode = """
                    fun runCommand(command: String, value: Int): String = when (command.lowercase()) {
                        "even" -> if (value % 2 == 0) "Even" else "Odd"
                        // Add square
                        else -> "Unknown"
                    }
                """,
                exerciseHint = "Add `\"square\" -> (value * value).toString()`.",
                exerciseSolution = """
                    fun runCommand(command: String, value: Int): String = when (command.lowercase()) {
                        "even" -> if (value % 2 == 0) "Even" else "Odd"
                        "square" -> (value * value).toString()
                        else -> "Unknown"
                    }
                """,
                miniProject = "Combine all Level 2 practical programs (calculator, grade evaluator, multiplication table, factorial, prime checker, billing, and student result report) into a multi-file Kotlin CLI package.",
                summary = listOf(
                    "Level 2 mastery: expressions, operators, `if`/`when`, ranges, `for`/`while`/`do-while`, functions, parameters, return types, defaults, and scope.",
                ),
                references = listOf("Level 2 Complete! Next levels unlock in Batch 3+."),
                topics = listOf(
                    "Command Dispatching" to "Routing actions to clean helper functions.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `runCommand(\"PRIME\", 17)` return?",
                        options = listOf("Unknown command 'PRIME'", "Prime", "Not Prime", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`command.lowercase()` normalizes `\"PRIME\"` to `\"prime\"`, and `17` is prime.",
                    ),
                ),
                previousLessonId = "kt-lesson-042",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 20,
            title = "Basic Problem Solving",
            description = "Synthesizing expressions, loops, conditions, and functions into a Student Result System and Utility Suite.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l1, l2),
        )
    }
}
