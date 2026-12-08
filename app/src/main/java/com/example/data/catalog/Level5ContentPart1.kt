package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level5ContentPart1 {

    fun buildModules1To9(): List<CourseModule> = listOf(
        module01(),
        module02(),
        module03(),
        module04(),
        module05(),
        module06(),
        module07(),
        module08(),
        module09(),
    )

    private fun module01(): CourseModule {
        val modId = "kt-level-05-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-074",
                moduleId = modId,
                orderIndex = 1,
                title = "Why Functions Matter & Modular Design",
                shortDescription = "Decompose monolithic `main()` scripts into focused, reusable, testable Kotlin functions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Explain how functions eliminate code duplication (DRY principle).",
                    "Identify single-responsibility helper functions inside a program.",
                    "Trace function call and return flow cleanly.",
                ),
                introduction = "Putting every calculation, validation, and output statement inside one giant `main()` quickly turns programs unreadable. Functions let you name a piece of logic once and reuse it everywhere.",
                theory = """
                    A **function** is a named, reusable unit of behavior with optional inputs (parameters) and an optional output (return value).

                    Benefits of modular functions:
                    1. **Reusability (DRY)**: Write `calculateTax(amount)` once instead of pasting `amount * 0.18` in 12 places.
                    2. **Readability**: `printInvoiceHeader()` communicates intent at a glance.
                    3. **Testability**: Small pure functions can be unit tested in milliseconds without launching an entire UI.
                    4. **Single Point of Maintenance**: Fix a formula in one place and every caller benefits automatically.
                """,
                definitions = listOf(
                    "Function" to "A named, self-contained block of reusable code declared with `fun`.",
                    "Modularization" to "Breaking a large workflow into cohesive, focused functions.",
                ),
                syntax = """
                    fun greetLearner() {
                        println("Welcome to Level 5!")
                    }
                """,
                syntaxSymbols = listOf(
                    "fun" to "Kotlin keyword declaring a function.",
                    "()" to "Parameter list (empty when no inputs are needed).",
                ),
                codeTitle = "Refactoring Monolithic Output into Focused Functions",
                filePath = "src/main/kotlin/level05/ModularFunctions.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun printBanner(courseName: String) {
                        println("==============================")
                        println("  ${'$'}courseName")
                        println("==============================")
                    }

                    fun formatProgress(completed: Int, total: Int): String {
                        val percent = if (total == 0) 0 else (completed * 100) / total
                        return "${'$'}completed/${'$'}total (${'$'}percent%)"
                    }

                    fun main() {
                        printBanner("CodeMaster Academy — Level 5")
                        println("Module Progress: ${'$'}{formatProgress(3, 10)}")
                        println("Overall Progress: ${'$'}{formatProgress(60, 130)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–5 extract banner printing into `printBanner`.",
                    "Lines 7–10 encapsulate progress percentage math cleanly inside `formatProgress`.",
                    "Lines 12–16 compose the program from clear, high-level function calls.",
                ),
                expectedOutput = """
                    ==============================
                      CodeMaster Academy — Level 5
                    ==============================
                    Module Progress: 3/10 (30%)
                    Overall Progress: 60/130 (46%)
                """,
                androidExample = """
                    // In Jetpack Compose, screens decompose cleanly into focused Composable functions:
                    @Composable
                    fun AcademyHeader(title: String) {
                        Text(text = title, style = MaterialTheme.typography.titleLarge)
                    }
                """,
                realWorldUseCase = "Splitting checkout flows into `validateCart()`, `applyDiscounts()`, `computeTax()`, and `submitOrder()`.",
                commonMistakes = listOf(
                    "Writing one 200-line `main()` doing input parsing, calculations, and formatting all together.",
                    "Naming functions vaguely (`doStuff()`) instead of verb-first names (`calculateScore()`).",
                ),
                debuggingGuide = listOf(
                    "If a function exceeds ~30 lines or handles multiple unrelated tasks, extract cohesive sub-functions.",
                ),
                exerciseTitle = "Extract a Divider Function",
                exercisePrompt = "Create `fun printSectionHeader(title: String)` printing `--- <title> ---`, then call it twice in `main()`.",
                exerciseStarterCode = """
                    // Declare printSectionHeader here

                    fun main() {
                        // Call printSectionHeader twice
                    }
                """,
                exerciseHint = "`fun printSectionHeader(title: String) { println(\"--- \$title ---\") }`.",
                exerciseSolution = """
                    fun printSectionHeader(title: String) {
                        println("--- ${'$'}title ---")
                    }

                    fun main() {
                        printSectionHeader("Functions")
                        printSectionHeader("Lambdas")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Functions break complex tasks into reusable, testable building blocks.",
                    "Prefer clear verb-noun function names (`validateEmail`, `computeTotal`).",
                ),
                references = listOf("Kotlin Docs: Functions"),
                topics = listOf(
                    "DRY & Modularity" to "Eliminating copy-paste logic with `fun`.",
                    "Call Flow" to "Jumping into a function and returning to the caller.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which keyword declares a function in Kotlin?",
                        options = listOf("function", "def", "fun", "fn"),
                        correctIndices = setOf(2),
                        explanation = "Kotlin uses `fun` to declare every function.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all direct engineering benefits of breaking code into focused functions:",
                        options = listOf(
                            "Eliminating duplicate logic across callers",
                            "Making logic easy to unit test in isolation",
                            "Improving code readability with descriptive names",
                            "Disabling Kotlin's type system",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Modular functions improve reuse, testability, and readability while keeping full type safety.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Putting every calculation inside `main()` makes unit testing individual formulas harder.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Extracting standalone functions lets tests invoke and assert them directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `formatProgress(0, 0)` return in our code example?",
                        options = listOf("ArithmeticException", "0/0 (0%)", "0/0 (100%)", "null"),
                        correctIndices = setOf(1),
                        explanation = "The `if (total == 0) 0` guard prevents division by zero and returns `0/0 (0%)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which naming convention is best for an action function in Kotlin?",
                        options = listOf("`data1()`", "`calculateInvoiceTotal()`", "`Do_Thing()`", "`x()`"),
                        correctIndices = setOf(1),
                        explanation = "CamelCase verb-noun names like `calculateInvoiceTotal()` make intent obvious.",
                    ),
                ),
                previousLessonId = "kt-lesson-073",
                nextLessonId = "kt-lesson-075",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 1,
            title = "Why Functions Matter & Modularization",
            description = "Decomposing programs into focused, reusable, testable Kotlin functions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-05-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-075",
                moduleId = modId,
                orderIndex = 2,
                title = "Function Declaration Syntax & Unit",
                shortDescription = "Master Kotlin function headers, block bodies, explicit `: ReturnType`, and `Unit` semantics.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Read and write complete Kotlin function signatures.",
                    "Understand `Unit` and why it differs from Java's `void`.",
                    "Return early from `Unit` functions using bare `return`.",
                ),
                introduction = "In Kotlin, every function returns something—even action-only functions that print or log return the singleton object `Unit` rather than nothing at all.",
                theory = """
                    A standard block-body Kotlin function signature looks like:
                    `fun name(param1: Type1, param2: Type2): ReturnType { ... }`

                    Key rules:
                    • If a function returns no meaningful value, `: Unit` is optional and omitted by convention (`fun logEvent(msg: String)`).
                    • Unlike Java `void`, `Unit` is a real Kotlin singleton type, which makes generic callbacks like `() -> Unit` seamless!
                    • Inside any block-body function returning a non-`Unit` type, Kotlin requires an explicit `: ReturnType` and an explicit `return value`.
                """,
                definitions = listOf(
                    "Function Signature" to "The declaration line specifying function name, parameter types, and return type.",
                    "Unit" to "Kotlin's single-instance type indicating a function completes without returning meaningful data.",
                ),
                syntax = """
                    fun logAction(tag: String, message: String) {
                        if (message.isBlank()) return
                        println("[${'$'}tag] ${'$'}message")
                    }
                """,
                syntaxSymbols = listOf(
                    ": ReturnType" to "Type annotation placed after the closing parameter parenthesis.",
                    "Unit" to "Default omitted return type for side-effect functions.",
                ),
                codeTitle = "Function Signatures, Early Unit Return, and Explicit Types",
                filePath = "src/main/kotlin/level05/FunctionSignatures.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun printAuditEntry(user: String, action: String): Unit {
                        if (user.isBlank()) {
                            println("[WARN] Anonymous audit entry skipped.")
                            return
                        }
                        println("[AUDIT] ${'$'}user -> ${'$'}action")
                    }

                    fun buildGreeting(name: String): String {
                        return "Hello, ${'$'}name! Ready to write clean functions?"
                    }

                    fun main() {
                        val unitResult: Unit = printAuditEntry("Aarav", "Completed Level 4")
                        printAuditEntry("", "Should skip")
                        println("Unit value is: ${'$'}unitResult")
                        println(buildGreeting("Meera"))
                    }
                """,
                lineByLine = listOf(
                    "Line 1 explicitly writes `: Unit` (normally omitted) to prove `printAuditEntry` returns `Unit`.",
                    "Lines 2–5 demonstrate early bare `return` when `user.isBlank()`.",
                    "Lines 9–11 declare a block-body function returning `String`.",
                    "Line 14 captures the returned `Unit` object cleanly.",
                ),
                expectedOutput = """
                    [AUDIT] Aarav -> Completed Level 4
                    [WARN] Anonymous audit entry skipped.
                    Unit value is: kotlin.Unit
                    Hello, Meera! Ready to write clean functions?
                """,
                androidExample = null,
                realWorldUseCase = "Guard clauses in logging hooks, analytics dispatchers, and Jetpack Compose `() -> Unit` button click listeners.",
                commonMistakes = listOf(
                    "Forgetting `: Int` on a block-body function that writes `return a + b`—Kotlin treats missing return type on `{ ... }` as `Unit`, causing a type mismatch on `return`!",
                    "Trying to use `void` instead of `Unit`.",
                ),
                debuggingGuide = listOf(
                    "When compiler reports `Type mismatch: inferred type is Int but Unit was expected` on `return`, you forgot `: Int` before `{`.",
                ),
                exerciseTitle = "Fix Missing Return Type",
                exercisePrompt = "Fix `fun doubleIt(x: Int) { return x * 2 }` so it compiles and prints `14` for `doubleIt(7)`.",
                exerciseStarterCode = """
                    fun doubleIt(x: Int) {
                        return x * 2
                    }

                    fun main() {
                        println(doubleIt(7))
                    }
                """,
                exerciseHint = "Add `: Int` after `(x: Int)`.",
                exerciseSolution = """
                    fun doubleIt(x: Int): Int {
                        return x * 2
                    }

                    fun main() {
                        println(doubleIt(7))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Block-body functions require explicit `: ReturnType` unless returning `Unit`.",
                    "`Unit` is a real Kotlin singleton type, enabling uniform function types like `() -> Unit`.",
                ),
                references = listOf("Kotlin Docs: Unit-returning functions"),
                topics = listOf(
                    "Declaration Anatomy" to "Name, parameter list, return type, and body.",
                    "Unit Type" to "Why Kotlin uses `Unit` instead of `void`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `fun square(n: Int) { return n * n }` fail to compile?",
                        options = listOf(
                            "`*` is invalid inside functions",
                            "Without `: Int`, a block-body function defaults to returning `Unit`, conflicting with `return n * n`",
                            "`n` must be `var`",
                            "Missing `void` keyword",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Block-body `{ ... }` functions default to `Unit` unless `: ReturnType` is specified.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `println(printAuditEntry(\"A\", \"Login\"))` print for the return value of a `Unit` function?",
                        options = listOf("null", "void", "kotlin.Unit", "0"),
                        correctIndices = setOf(2),
                        explanation = "`Unit` is a Kotlin singleton whose `toString()` is `\"kotlin.Unit\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, writing `: Unit` at the end of a `Unit` function is mandatory.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `: Unit` is optional and idiomatically omitted.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What happens when `printAuditEntry(\"   \", \"Test\")` runs?",
                        options = listOf(
                            "Prints `[AUDIT]     -> Test`",
                            "Prints `[WARN] Anonymous audit entry skipped.` and returns early",
                            "Throws exception",
                            "Prints nothing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`\"   \".isBlank()` is `true`, triggering the warning and early `return`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `Unit` superior to Java's `void` for generic programming and lambdas?",
                        options = listOf(
                            "`Unit` is a real type, so `() -> Unit` fits the same function-type system as `() -> Int`",
                            "`Unit` is faster at arithmetic",
                            "`Unit` automatically retries failed calls",
                            "`Unit` creates a new thread",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Treating `Unit` as a normal type removes special cases for 0-value callbacks.",
                    ),
                ),
                previousLessonId = "kt-lesson-074",
                nextLessonId = "kt-lesson-076",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 2,
            title = "Function Signatures & Unit",
            description = "Block-body declarations, explicit return types, and Kotlin's `Unit` type.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-05-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-076",
                moduleId = modId,
                orderIndex = 3,
                title = "Parameters, Arguments & Immutability",
                shortDescription = "Understand why Kotlin parameters are strictly immutable `val`s and distinguish parameters from arguments.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Distinguish formal parameters in declarations from concrete arguments at call sites.",
                    "Understand why Kotlin disallows reassigning parameters (`val` under the hood).",
                    "Understand pass-by-value reference semantics for objects vs primitives.",
                ),
                introduction = "Notice Kotlin function headers never let you write `fun f(var x: Int)` or `x = 10` inside the body! Kotlin enforces parameter immutability to prevent silent bugs.",
                theory = """
                    • **Parameter**: Variable declared in the function header (`name: String`).
                    • **Argument**: Actual expression passed by the caller (`"Kotlin"`).
                    • **Kotlin Rule**: All parameters are implicitly `val` (read-only). Reassigning a parameter (`count = count - 1`) is a compile error (`Val cannot be reassigned`)—copy into a local `var remaining = count` if mutation is needed.
                    • Kotlin uses **pass-by-value** (copying primitive numbers or copying object references—NOT cloning entire objects).
                """,
                definitions = listOf(
                    "Parameter" to "A typed input variable in a function declaration (`a: Int`).",
                    "Argument" to "An expression supplied for a parameter when invoking the function (`add(5, 3)`).",
                ),
                syntax = """
                    fun countdownFrom(start: Int) {
                        var current = start // local mutable copy
                        while (current > 0) {
                            print("${'$'}current ")
                            current--
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "param: Type" to "Pascal-style `name: Type` syntax (implicitly `val`).",
                ),
                codeTitle = "Parameters vs Local Mutable Copies & Collection Passing",
                filePath = "src/main/kotlin/level05/ParametersAndArguments.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun normalizeScore(rawScore: Int, maxAllowed: Int): Int {
                        // rawScore = 100  <-- Compile error! Parameters are val.
                        val clamped = when {
                            rawScore < 0 -> 0
                            rawScore > maxAllowed -> maxAllowed
                            else -> rawScore
                        }
                        return clamped
                    }

                    fun appendTag(tags: MutableList<String>, newTag: String) {
                        if (newTag.isNotBlank()) tags.add(newTag.trim())
                    }

                    fun main() {
                        println("Normalized 115 -> ${'$'}{normalizeScore(115, 100)}")
                        println("Normalized -4 -> ${'$'}{normalizeScore(-4, 100)}")

                        val topicTags = mutableListOf("Kotlin")
                        appendTag(topicTags, "Functions")
                        println("Tags: ${'$'}topicTags")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–8 show `rawScore` cannot be reassigned, so a clean `val clamped` holds the bounded output.",
                    "Lines 11–13 mutate the `MutableList` contents via the copied reference without reassigning `tags`.",
                    "Lines 16–21 verify both score clamping and list mutation.",
                ),
                expectedOutput = """
                    Normalized 115 -> 100
                    Normalized -4 -> 0
                    Tags: [Kotlin, Functions]
                """,
                androidExample = null,
                realWorldUseCase = "Clamping sensor readings, normalizing user form inputs, and passing immutable state cleanly.",
                commonMistakes = listOf(
                    "Attempting `param++` inside a loop function as if coming from Java/C++.",
                    "Unintentionally mutating a caller's `MutableList` instead of accepting read-only `List<T>`.",
                ),
                debuggingGuide = listOf(
                    "Prefer `List<T>` over `MutableList<T>` in function parameters whenever the function should only read data.",
                ),
                exerciseTitle = "Safe Step Decrement Function",
                exercisePrompt = "Write `fun repeatDecrement(times: Int)` using a local `var left = times` that prints `left` down to `1`.",
                exerciseStarterCode = """
                    fun repeatDecrement(times: Int) {
                        // Create var left = times and print while left > 0
                    }

                    fun main() {
                        repeatDecrement(3)
                    }
                """,
                exerciseHint = "Create `var left = times`, then `while (left > 0) { println(left); left-- }`.",
                exerciseSolution = """
                    fun repeatDecrement(times: Int) {
                        var left = times
                        while (left > 0) {
                            println(left)
                            left--
                        }
                    }

                    fun main() {
                        repeatDecrement(3)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "All Kotlin function parameters are strictly `val` (read-only) and require explicit types.",
                    "Copy a parameter into a local `var` if you need to step/mutate it inside the body.",
                ),
                references = listOf("Kotlin Docs: Function Parameters"),
                topics = listOf(
                    "Parameters vs Arguments" to "Declaration inputs vs call-site values.",
                    "Immutable Parameters" to "Why `val` enforcement eliminates accidental side-effects.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if you write `fun inc(x: Int): Int { x += 1; return x }` in Kotlin?",
                        options = listOf(
                            "Returns `x + 1`",
                            "Compile error: `Val cannot be reassigned`",
                            "Mutates caller variable",
                            "Runtime warning only",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Function parameters in Kotlin are immutable `val`s.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Parameter type annotations (`x: Int`) can always be omitted in standard Kotlin function declarations.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Every regular function parameter MUST declare an explicit `: Type`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `normalizeScore(-12, 100)` return?",
                        options = listOf("-12", "0", "100", "12"),
                        correctIndices = setOf(1),
                        explanation = "`rawScore < 0` matches first and returns `0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `calculateTax(price)` where `price` is `499.0`, which is the argument?",
                        options = listOf("`calculateTax`", "`499.0` at the call site", "The return value", "`Double`"),
                        correctIndices = setOf(1),
                        explanation = "The value passed at the call site is the argument; the declared variable inside `fun` is the parameter.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which parameter list is valid Kotlin?",
                        options = listOf(
                            "fun add(a, b: Int)",
                            "fun add(var a: Int, b: Int)",
                            "fun add(a: Int, b: Int)",
                            "fun add(Int a, Int b)",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Kotlin requires `name: Type` for every parameter, without `var`/`val`.",
                    ),
                ),
                previousLessonId = "kt-lesson-075",
                nextLessonId = "kt-lesson-077",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 3,
            title = "Parameters, Arguments & Immutability",
            description = "Parameter syntax, `val` immutability rules, and safe collection inputs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-05-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-077",
                moduleId = modId,
                orderIndex = 4,
                title = "Return Values, Calculator & Student Result Functions",
                shortDescription = "Design pure value-returning functions to build a Calculator Using Functions and Student Result Functions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Return computed results instead of only printing them inside helper functions.",
                    "Guard invalid inputs (`divByZero`, invalid marks) safely before returning.",
                    "Build Calculator Using Functions and Student Result Functions.",
                ),
                introduction = "Functions that `println(...)` instead of returning values cannot feed into downstream calculations, UI text, or unit tests. Returning typed values unlocks true composability.",
                theory = """
                    Compare:
                    • **Coupled**: `fun addAndPrint(a: Int, b: Int) { println(a + b) }` — cannot reuse sum for averages or UI cards!
                    • **Composable**: `fun add(a: Int, b: Int): Int = a + b` — caller decides whether to print, store, chart, or test!

                    In our **Calculator** and **Student Result** functions, notice how returning `Double?` (or clear status labels) keeps math pure and formatting separate.
                """,
                definitions = listOf(
                    "Pure Value Function" to "A function whose output depends solely on its arguments with zero hidden side effects.",
                    "Division-by-Zero Guard" to "Checking `divisor == 0.0` before dividing so calculators return safe fallback/null rather than `Infinity`.",
                ),
                syntax = """
                    fun divide(a: Double, b: Double): Double? {
                        if (b == 0.0) return null
                        return a / b
                    }
                """,
                syntaxSymbols = listOf(
                    "Double?" to "Nullable Double cleanly representing an invalid/undefined math result.",
                    "return" to "Immediately supplies the function's output value to its caller.",
                ),
                codeTitle = "Practical Programs: Calculator Functions & Student Result Functions",
                filePath = "src/main/kotlin/level05/CalculatorAndResults.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    // Program 1: Calculator Using Functions
                    fun add(a: Double, b: Double): Double = a + b
                    fun subtract(a: Double, b: Double): Double = a - b
                    fun multiply(a: Double, b: Double): Double = a * b
                    fun divideSafe(a: Double, b: Double): Double? = if (b == 0.0) null else a / b

                    // Program 2: Student Result Functions
                    fun calculatePercentage(obtained: Int, maxTotal: Int): Double {
                        if (maxTotal <= 0) return 0.0
                        return (obtained.toDouble() / maxTotal) * 100.0
                    }

                    fun determineGrade(percentage: Double): String = when {
                        percentage >= 90.0 -> "A+"
                        percentage >= 80.0 -> "A"
                        percentage >= 70.0 -> "B"
                        percentage >= 60.0 -> "C"
                        percentage >= 50.0 -> "D"
                        else -> "F"
                    }

                    fun hasPassed(percentage: Double, passMark: Double = 50.0): Boolean =
                        percentage >= passMark

                    fun main() {
                        println("12 + 8 = ${'$'}{add(12.0, 8.0)}")
                        println("12 / 0 = ${'$'}{divideSafe(12.0, 0.0) ?: "Cannot divide by zero"}")

                        val pct = calculatePercentage(435, 500)
                        val grade = determineGrade(pct)
                        val status = if (hasPassed(pct)) "PASS" else "FAIL"
                        println("Student Result: ${'$'}pct% | Grade=${'$'}grade | Status=${'$'}status")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–5 define four dedicated calculator operations with `divideSafe` returning `Double?` on zero divisor.",
                    "Lines 8–11 compute student percentage while guarding `maxTotal <= 0`.",
                    "Lines 13–23 map percentage to letter grade and pass/fail status cleanly.",
                    "Lines 26–32 compose all functions cleanly in `main()`.",
                ),
                expectedOutput = """
                    12 + 8 = 20.0
                    12 / 0 = Cannot divide by zero
                    Student Result: 87.0% | Grade=A | Status=PASS
                """,
                androidExample = null,
                realWorldUseCase = "Domain calculators (EMI, tax, GPA, quiz scores) shared across UI, PDF receipts, and unit tests.",
                commonMistakes = listOf(
                    "Using integer division `(obtained / maxTotal) * 100` which truncates `435 / 500` to `0`!",
                    "Printing results inside calculation functions and returning `Unit` instead of returning values.",
                ),
                debuggingGuide = listOf(
                    "Convert at least one operand with `.toDouble()` BEFORE dividing when expecting fractional percentages.",
                ),
                exerciseTitle = "Write a Rectangle Area & Perimeter Pair",
                exercisePrompt = "Write `fun rectangleArea(w: Double, h: Double): Double` and `fun rectanglePerimeter(w: Double, h: Double): Double`.",
                exerciseStarterCode = """
                    // Declare rectangleArea and rectanglePerimeter

                    fun main() {
                        println("Area=${'$'}{rectangleArea(5.0, 3.0)}, Perimeter=${'$'}{rectanglePerimeter(5.0, 3.0)}")
                    }
                """,
                exerciseHint = "`w * h` and `2 * (w + h)`.",
                exerciseSolution = """
                    fun rectangleArea(w: Double, h: Double): Double = w * h
                    fun rectanglePerimeter(w: Double, h: Double): Double = 2 * (w + h)

                    fun main() {
                        println("Area=${'$'}{rectangleArea(5.0, 3.0)}, Perimeter=${'$'}{rectanglePerimeter(5.0, 3.0)}")
                    }
                """,
                miniProject = "Practical Lab: Add a `computeCgpa(percentages: List<Double>)` function composing `calculatePercentage` and `determineGrade`.",
                summary = listOf(
                    "Prefer returning typed values from domain functions so callers decide how to display or combine them.",
                    "Watch out for integer truncation (`obtained.toDouble() / maxTotal`).",
                ),
                references = listOf("Kotlin Docs: Returning from Functions"),
                topics = listOf(
                    "Calculator Functions" to "Composing pure math helpers with safe division.",
                    "Student Result Functions" to "Percentage, grade mapping, and pass/fail composition.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `calculatePercentage(435, 500)` writes `(obtained / maxTotal) * 100.0` without `.toDouble()`?",
                        options = listOf(
                            "Returns 87.0",
                            "Integer division evaluates `435 / 500` to `0`, returning `0.0`!",
                            "Throws ArithmeticException",
                            "Returns 435.0",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Two `Int` operands perform integer division BEFORE multiplying by `100.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `divideSafe(15.0, 0.0)` return?",
                        options = listOf("0.0", "Infinity", "null", "Throws exception"),
                        correctIndices = setOf(2),
                        explanation = "The explicit `if (b == 0.0) null` guard returns `null` safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What grade does `determineGrade(79.5)` return?",
                        options = listOf("A+", "A", "B", "C"),
                        correctIndices = setOf(2),
                        explanation = "`79.5 >= 70.0` matches `\"B\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Returning values from functions makes them easier to unit test than functions that only call `println()`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Unit tests can directly assert return values with `assertEquals`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why separate `calculatePercentage` and `determineGrade` into two functions?",
                        options = listOf(
                            "Kotlin limits functions to 5 lines",
                            "Single responsibility: percentage math and grade thresholds can evolve and be tested independently",
                            "Improves network speed",
                            "Avoids using `when`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Separating calculation from classification keeps each function simple and reusable.",
                    ),
                ),
                previousLessonId = "kt-lesson-076",
                nextLessonId = "kt-lesson-078",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 4,
            title = "Return Values, Calculator & Result Functions",
            description = "Pure value functions, Calculator Using Functions, and Student Result Functions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-05-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-078",
                moduleId = modId,
                orderIndex = 5,
                title = "Single-Expression Functions & Type Inference",
                shortDescription = "Write concise `= expr` one-liners and know when keeping explicit return types protects public APIs.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Convert concise single-expression `{ return ... }` functions to `= ...` syntax.",
                    "Understand return type inference vs explicit annotations for public APIs.",
                    "Combine single-expression functions cleanly with `if` and `when` expressions.",
                ),
                introduction = "When a function body consists of a single expression (`return a + b` or a `when`), Kotlin lets you replace `{ return ... }` with `=` for crisp, zero-noise code.",
                theory = """
                    Syntax conversion:
                    ```
                    fun maxOfTwo(a: Int, b: Int): Int {
                        return if (a >= b) a else b
                    }
                    ```
                    becomes:
                    ```
                    fun maxOfTwo(a: Int, b: Int): Int = if (a >= b) a else b
                    ```
                    or even `fun maxOfTwo(a: Int, b: Int) = if (a >= b) a else b` (return type inferred!).

                    **Best Practice**: For public/library functions, keep explicit `: ReturnType` so accidental edits don't silently change the API contract. For small private helpers, omitting it is great!
                """,
                definitions = listOf(
                    "Single-Expression Function" to "A function defined directly with `= expression`, omitting `{ }` and `return`.",
                ),
                syntax = """
                    fun isPassing(score: Int): Boolean = score >= 70
                    fun square(x: Int) = x * x
                """,
                syntaxSymbols = listOf(
                    "=" to "Binds a single expression directly as the function's body and return value.",
                ),
                codeTitle = "Single-Expression Functions with Math & Student Result Rules",
                filePath = "src/main/kotlin/level05/SingleExpressionFunctions.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun celsiusToFahrenheit(c: Double): Double = (c * 9.0 / 5.0) + 32.0

                    fun average(total: Int, subjects: Int): Double =
                        if (subjects <= 0) 0.0 else total.toDouble() / subjects

                    fun distinctionLabel(avg: Double): String = when {
                        avg >= 85.0 -> "Distinction"
                        avg >= 60.0 -> "First Class"
                        avg >= 50.0 -> "Pass"
                        else -> "Needs Improvement"
                    }

                    fun main() {
                        println("25C = ${'$'}{celsiusToFahrenheit(25.0)}F")
                        val avg = average(430, 5)
                        println("Average=${'$'}avg -> ${'$'}{distinctionLabel(avg)}")
                    }
                """,
                lineByLine = listOf(
                    "Line 1 computes Fahrenheit in one clean `=` expression.",
                    "Lines 3–4 wrap an `if-else` expression directly as a single-expression body.",
                    "Lines 6–11 map student averages via a single-expression `when`.",
                ),
                expectedOutput = """
                    25C = 77.0F
                    Average=86.0 -> Distinction
                """,
                androidExample = null,
                realWorldUseCase = "Repository one-liners, ViewModel property mappers, and Domain validation predicates.",
                commonMistakes = listOf(
                    "Mixing `=` and `{ return ... }` together: `fun f(x: Int) = { return x }` actually returns a LAMBDA `() -> Int`, NOT `Int`!",
                    "Using `=` on recursive functions without an explicit `: ReturnType` (compiler requires `: ReturnType` on recursive single-expression functions).",
                ),
                debuggingGuide = listOf(
                    "If printing a function returns `() -> kotlin.Int` instead of an `Int`, you wrote `= { ... }` by mistake instead of `=` or `{ ... }`!",
                ),
                exerciseTitle = "Convert to Single-Expression Function",
                exercisePrompt = "Rewrite `fun isEven(n: Int): Boolean { return n % 2 == 0 }` as a single-expression function.",
                exerciseStarterCode = """
                    // Rewrite isEven as single-expression

                    fun main() {
                        println(isEven(14))
                    }
                """,
                exerciseHint = "`fun isEven(n: Int): Boolean = n % 2 == 0`.",
                exerciseSolution = """
                    fun isEven(n: Int): Boolean = n % 2 == 0

                    fun main() {
                        println(isEven(14))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`= expression` eliminates `{ return ... }` boilerplate cleanly.",
                    "Never combine `=` with `{ ... }` unless you intentionally mean to return a lambda.",
                ),
                references = listOf("Kotlin Docs: Single-Expression Functions"),
                topics = listOf(
                    "Single-Expression Syntax" to "Concise `=` definitions with `if`/`when`.",
                    "Return Type Inference" to "When to infer vs annotate explicitly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What does `fun double(x: Int) = { x * 2 }` actually return?",
                        options = listOf("An `Int`", "A lambda `() -> Int`, NOT an `Int`!", "Compile error", "`Unit`"),
                        correctIndices = setOf(1),
                        explanation = "Combining `=` with `{ ... }` defines a function whose single expression is a lambda literal!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which declaration omits `{}` and `return` properly?",
                        options = listOf(
                            "fun cube(n: Int): Int = return n * n * n",
                            "fun cube(n: Int): Int = n * n * n",
                            "fun cube(n: Int) { n * n * n }",
                            "fun cube(n: Int) => n * n * n",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Use `=` directly before the expression with no `return` keyword.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Recursive functions using `=` single-expression syntax must still specify an explicit return type.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Kotlin cannot infer recursive return types automatically.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `distinctionLabel(average(350, 5))` return?",
                        options = listOf("Distinction", "First Class", "Pass", "Needs Improvement"),
                        correctIndices = setOf(1),
                        explanation = "`350 / 5 = 70.0`, which matches `avg >= 60.0 -> \"First Class\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is keeping `: ReturnType` recommended on public single-expression APIs?",
                        options = listOf(
                            "Mandatory for compilation",
                            "Protects callers from unintended return-type changes during refactoring",
                            "Reduces memory usage",
                            "Enables multithreading",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Explicit return types document and enforce stable API contracts.",
                    ),
                ),
                previousLessonId = "kt-lesson-077",
                nextLessonId = "kt-lesson-079",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 5,
            title = "Single-Expression Functions",
            description = "Concise `=` bodies, type inference, and avoiding `= { }` traps.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-05-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-079",
                moduleId = modId,
                orderIndex = 6,
                title = "Default Parameter Values & Discount Calculator",
                shortDescription = "Eliminate repetitive method overloads with default arguments while building Discount Calculation Functions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Assign default values to trailing and optional parameters cleanly.",
                    "Replace multi-overload Java boilerplate with one expressive Kotlin function.",
                    "Build Discount Calculation Functions supporting seasonal, tax, and coupon defaults.",
                ),
                introduction = "In Java, supporting 3 optional parameters often requires 4–8 overloaded methods. Kotlin eliminates all of them with clean default parameter values.",
                theory = """
                    Syntax: `fun applyDiscount(price: Double, discountPct: Double = 10.0, taxPct: Double = 0.0): Double`
                    Callers can invoke:
                    • `applyDiscount(1000.0)` -> uses `discountPct = 10.0, taxPct = 0.0`
                    • `applyDiscount(1000.0, 20.0)` -> overrides discount, keeps `taxPct = 0.0`
                    • `applyDiscount(1000.0, taxPct = 18.0)` -> keeps default discount and supplies tax via named argument!

                    Put required parameters FIRST and optional defaulted parameters AFTER them for clean call sites.
                """,
                definitions = listOf(
                    "Default Parameter" to "A fallback value evaluated automatically when the caller omits that argument.",
                ),
                syntax = """
                    fun computeFinalPrice(
                        basePrice: Double,
                        discountPercent: Double = 0.0,
                        taxPercent: Double = 18.0,
                    ): Double
                """,
                syntaxSymbols = listOf(
                    "= defaultExpr" to "Supplies a default value evaluated at call time when omitted.",
                ),
                codeTitle = "Practical Program: Discount Calculation Functions",
                filePath = "src/main/kotlin/level05/DiscountFunctions.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun calculateDiscountAmount(price: Double, discountPercent: Double = 10.0): Double {
                        val safePct = discountPercent.coerceIn(0.0, 90.0)
                        return price * (safePct / 100.0)
                    }

                    fun calculateFinalPrice(
                        basePrice: Double,
                        discountPercent: Double = 10.0,
                        couponFlatOff: Double = 0.0,
                        gstPercent: Double = 5.0,
                    ): Double {
                        val afterPct = (basePrice - calculateDiscountAmount(basePrice, discountPercent))
                        val discounted = (afterPct - couponFlatOff).coerceAtLeast(0.0)
                        return discounted * (1.0 + gstPercent / 100.0)
                    }

                    fun main() {
                        println("Default 10% off + 5% GST on 1000: ${'$'}{calculateFinalPrice(1000.0)}")
                        println("Festival 25% off + 50 coupon: ${'$'}{calculateFinalPrice(1000.0, 25.0, 50.0)}")
                        println("Tax-free VIP 30% off: ${'$'}{calculateFinalPrice(1000.0, discountPercent = 30.0, gstPercent = 0.0)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 clamp `discountPercent` cleanly within `0..90%` and default to `10.0%`.",
                    "Lines 6–15 compose `calculateFinalPrice` with three defaulted optional pricing modifiers.",
                    "Lines 18–20 show positional defaults and skipping `couponFlatOff` via named arguments.",
                ),
                expectedOutput = """
                    Default 10% off + 5% GST on 1000: 945.0
                    Festival 25% off + 50 coupon: 735.0
                    Tax-free VIP 30% off: 700.0
                """,
                androidExample = """
                    // Every Jetpack Compose Material 3 component relies heavily on default parameters:
                    // Button(onClick = ..., modifier = Modifier, enabled = true, ...)
                """,
                realWorldUseCase = "E-commerce pricing engines, Jetpack Compose UI components, and network client configuration defaults.",
                commonMistakes = listOf(
                    "Putting defaulted parameters before required ones and forgetting callers must then name later arguments.",
                    "Subtracting flat coupon > subtotal without `.coerceAtLeast(0.0)`, creating negative bills!",
                ),
                debuggingGuide = listOf(
                    "Verify pricing order of operations explicitly: percentage discount -> flat coupon -> tax (or tax before coupon depending on region rules).",
                ),
                exerciseTitle = "Default Shipping Fee Function",
                exercisePrompt = "Write `fun shippingFee(orderTotal: Double, freeThreshold: Double = 500.0, flatFee: Double = 40.0): Double` returning `0.0` when `orderTotal >= freeThreshold` else `flatFee`.",
                exerciseStarterCode = """
                    // Write shippingFee function

                    fun main() {
                        println(shippingFee(350.0))
                        println(shippingFee(650.0))
                    }
                """,
                exerciseHint = "`if (orderTotal >= freeThreshold) 0.0 else flatFee`.",
                exerciseSolution = """
                    fun shippingFee(
                        orderTotal: Double,
                        freeThreshold: Double = 500.0,
                        flatFee: Double = 40.0,
                    ): Double = if (orderTotal >= freeThreshold) 0.0 else flatFee

                    fun main() {
                        println(shippingFee(350.0))
                        println(shippingFee(650.0))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Default parameters eliminate redundant function overloads.",
                    "Place required parameters before optional defaulted parameters.",
                ),
                references = listOf("Kotlin Docs: Default Arguments"),
                topics = listOf(
                    "Default Parameter Values" to "Concise optional configurations.",
                    "Discount Calculation" to "Composing percentage, coupon, and tax defaults.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What value does `calculateDiscountAmount(500.0)` return using the default parameter?",
                        options = listOf("0.0", "50.0", "450.0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Default `discountPercent = 10.0` computes `500.0 * 0.10 = 50.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `calculateFinalPrice(1000.0, discountPercent = 30.0, gstPercent = 0.0)` return?",
                        options = listOf("735.0", "700.0", "650.0", "300.0"),
                        correctIndices = setOf(1),
                        explanation = "30% off 1000 leaves 700; `couponFlatOff` defaults to 0; `gstPercent` is 0.0 -> `700.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Default parameter values can reference earlier parameters in the same header (e.g. `end: Int = start + 1`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin evaluates default expressions at call time and allows earlier parameters.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `.coerceAtLeast(0.0)` protect `calculateFinalPrice`?",
                        options = listOf(
                            "Forces 50% tax",
                            "Prevents a large flat coupon from producing a negative payable amount",
                            "Converts Double to Int",
                            "Rounds to 2 decimals",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Clamping at `0.0` ensures total never drops below zero.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Why are default arguments heavily used in Jetpack Compose?",
                        options = listOf(
                            "Callers supply only `onClick` or `text` while 10+ styling params get sensible defaults",
                            "Avoids writing dozens of overloaded Java-style constructors/functions",
                            "Keeps call sites readable alongside named arguments",
                            "Forces callers to pass `null` manually for every optional setting",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Defaults + named arguments power Compose's ergonomic APIs.",
                    ),
                ),
                previousLessonId = "kt-lesson-078",
                nextLessonId = "kt-lesson-080",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 6,
            title = "Default Arguments & Discount Functions",
            description = "Default parameter values and Discount Calculation Functions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-05-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-080",
                moduleId = modId,
                orderIndex = 7,
                title = "Named Arguments & Self-Documenting Calls",
                shortDescription = "Prevent positional boolean/numeric mix-ups and skip middle defaults cleanly with named arguments.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Invoke functions with named arguments to prevent swapped-parameter bugs.",
                    "Mix positional arguments first and named arguments afterward safely.",
                    "Read and write clean Jetpack Compose multi-parameter calls.",
                ),
                introduction = "Quick—what does `createUser(true, false, true)` mean?! Nobody can tell without hovering over the signature. Named arguments make call sites crystal clear and safe from swapped-parameter bugs.",
                theory = """
                    Rules for Kotlin named arguments:
                    • You may name any argument: `formatReceipt(amount = 499.0, includeTax = true)`.
                    • You may reorder named arguments freely once positional arguments stop.
                    • You can mix positional arguments BEFORE named ones, and since Kotlin 1.4+, even keep named arguments in-position before trailing positional arguments!
                    • Exception: Java methods do NOT support Kotlin named arguments unless wrapped in Kotlin.
                """,
                definitions = listOf(
                    "Named Argument" to "Explicitly pairing an argument value with its parameter name (`isPremium = true`) at the call site.",
                ),
                syntax = """
                    sendNotification(
                        recipientId = "user-42",
                        isUrgent = true,
                        playSound = false,
                    )
                """,
                syntaxSymbols = listOf(
                    "paramName =" to "Binds argument explicitly by name regardless of position.",
                ),
                codeTitle = "Preventing Boolean Swaps & Skipping Middle Defaults",
                filePath = "src/main/kotlin/level05/NamedArgumentsDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun configureCourseCard(
                        title: String,
                        showProgress: Boolean = true,
                        isOfflineReady: Boolean = true,
                        maxTitleLines: Int = 2,
                    ): String =
                        "[Card] '${'$'}title' | progress=${'$'}showProgress | offline=${'$'}isOfflineReady | lines=${'$'}maxTitleLines"

                    fun main() {
                        // Crystal clear call skipping showProgress & isOfflineReady defaults:
                        println(
                            configureCourseCard(
                                title = "Kotlin Mastery",
                                maxTitleLines = 1,
                            )
                        )

                        // Reordered named arguments remain unambiguous:
                        println(
                            configureCourseCard(
                                isOfflineReady = false,
                                showProgress = true,
                                title = "Preview Track",
                            )
                        )
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–6 declare a 4-parameter UI configuration helper with 3 defaults.",
                    "Lines 11–16 pass only `title` and `maxTitleLines`, skipping the two middle booleans cleanly.",
                    "Lines 19–25 supply named arguments out of order without losing type or semantic safety.",
                ),
                expectedOutput = """
                    [Card] 'Kotlin Mastery' | progress=true | offline=true | lines=1
                    [Card] 'Preview Track' | progress=true | offline=false | lines=2
                """,
                androidExample = """
                    // Real CodeMaster Academy Compose usage:
                    Button(
                        onClick = onStartQuiz,
                        enabled = quizReady,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Start Lesson Quiz")
                    }
                """,
                realWorldUseCase = "Boolean configuration flags, Jetpack Compose modifiers/parameters, and test fixtures with many optional fields.",
                commonMistakes = listOf(
                    "Passing 3+ consecutive `Boolean` or `Int` literals positionally (`config(true, false, true)`), making accidental swaps invisible.",
                    "Renaming a parameter in a widely used function without realizing named callers depend on that exact name.",
                ),
                debuggingGuide = listOf(
                    "Notice that changing a Kotlin parameter name is a source-breaking change for named callers—use IDE Rename refactoring (`Shift+F6`) so all call sites update together.",
                ),
                exerciseTitle = "Named Argument Refactor",
                exercisePrompt = "Call `fun connect(host: String, port: Int = 443, useTls: Boolean = true)` supplying only `host = \"api.codemaster.dev\"` and `useTls = false`.",
                exerciseStarterCode = """
                    fun connect(host: String, port: Int = 443, useTls: Boolean = true) {
                        println("${'$'}host:${'$'}port tls=${'$'}useTls")
                    }

                    fun main() {
                        // Call connect using named arguments
                    }
                """,
                exerciseHint = "`connect(host = \"api.codemaster.dev\", useTls = false)`.",
                exerciseSolution = """
                    fun connect(host: String, port: Int = 443, useTls: Boolean = true) {
                        println("${'$'}host:${'$'}port tls=${'$'}useTls")
                    }

                    fun main() {
                        connect(host = "api.codemaster.dev", useTls = false)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Always name boolean and multiple same-type arguments at call sites for readability.",
                    "Named arguments let you skip intermediate default parameters effortlessly.",
                ),
                references = listOf("Kotlin Docs: Named Arguments"),
                topics = listOf(
                    "Named Call Syntax" to "Self-documenting arguments and reordering.",
                    "API Stability" to "Parameter names form part of a Kotlin function's public contract.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which call correctly skips `port` to override only `useTls` in `connect(host: String, port: Int = 443, useTls: Boolean = true)`?",
                        options = listOf(
                            "connect(\"host\", false)",
                            "connect(\"host\", , false)",
                            "connect(host = \"host\", useTls = false)",
                            "connect(\"host\", default, false)",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Named arguments let callers skip intermediate optional parameters cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Renaming a parameter in a Kotlin function can break callers that pass named arguments.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Parameter names are part of the caller-visible contract in Kotlin.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Java methods imported into Kotlin support Kotlin named-argument syntax.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Java bytecode does not guarantee parameter names for Kotlin named arguments.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `configureCourseCard(title = \"Compose\", maxTitleLines = 3)` print for `offline`?",
                        options = listOf("false", "true", "null", "3"),
                        correctIndices = setOf(1),
                        explanation = "`isOfflineReady` keeps its default value `true`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When are named arguments especially valuable?",
                        options = listOf(
                            "Single-parameter math functions like `abs(-5)`",
                            "Functions with multiple `Boolean` flags or same-typed parameters",
                            "Only inside `while` loops",
                            "Never in Compose",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Naming prevents swapping `Boolean` or adjacent `Int`/`String` parameters silently.",
                    ),
                ),
                previousLessonId = "kt-lesson-079",
                nextLessonId = "kt-lesson-081",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 7,
            title = "Named Arguments & Clear Call Sites",
            description = "Skipping defaults, avoiding boolean mix-ups, and Compose-style calls.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-05-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-081",
                moduleId = modId,
                orderIndex = 8,
                title = "vararg Parameters & Spread Operator (*)",
                shortDescription = "Accept variable argument counts cleanly and unpack arrays using `*`.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Declare `vararg` functions that accept 0, 1, or many arguments.",
                    "Know the compiled underlying type (`Array<out T>` / `IntArray`).",
                    "Pass an existing array into a `vararg` parameter using the spread operator `*`.",
                ),
                introduction = "Functions like `listOf(1, 2, 3)` or `maxOf(a, b, c, d)` accept any number of comma-separated inputs thanks to Kotlin's `vararg` modifier.",
                theory = """
                    • `fun averageAll(vararg scores: Int): Double` lets callers write `averageAll(80, 90, 95)` OR `averageAll()`.
                    • Inside the function, `scores` behaves like an `IntArray` (for primitives) or `Array<out T>` (for objects).
                    • If you ALREADY have an `IntArray` `arr`, passing `averageAll(arr)` fails type-checking—unpack it with the **spread operator** `*`: `averageAll(*arr)`.
                    • Parameters declared AFTER a `vararg` must be passed as **named arguments**.
                """,
                definitions = listOf(
                    "vararg" to "Parameter modifier allowing zero or more comma-separated arguments packed into an array.",
                    "Spread Operator (*)" to "Prefix `*array` unpacking an existing array's elements into a `vararg` call.",
                ),
                syntax = """
                    fun joinBadges(prefix: String = "#", vararg tags: String): String =
                        tags.joinToString(", ") { "${'$'}prefix${'$'}it" }
                """,
                syntaxSymbols = listOf(
                    "vararg" to "Accepts 0..N arguments of the parameter type.",
                    "*array" to "Spreads array elements directly into a `vararg` parameter.",
                ),
                codeTitle = "Variable-Length Averages & Spread Operator Unpacking",
                filePath = "src/main/kotlin/level05/VarargAndSpread.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun sumAll(vararg numbers: Int): Int {
                        var sum = 0
                        for (n in numbers) sum += n
                        return sum
                    }

                    fun formatCourseTags(vararg tags: String, separator: String = " | "): String =
                        tags.joinToString(separator)

                    fun main() {
                        println("0 args: ${'$'}{sumAll()}")
                        println("3 args: ${'$'}{sumAll(10, 25, 15)}")

                        val extraScores = intArrayOf(30, 20)
                        println("Combined with spread: ${'$'}{sumAll(5, *extraScores, 10)}")

                        // Parameter after vararg MUST be named:
                        println(formatCourseTags("Kotlin", "Functions", "Vararg", separator = " • "))
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–5 accept any number of `Int`s (`IntArray` inside `sumAll`).",
                    "Lines 7–8 place `separator` after `vararg tags`, requiring callers to pass `separator = ...` by name.",
                    "Line 15 mixes scalar arguments (`5`, `10`) with unpacked array `*extraScores`.",
                ),
                expectedOutput = """
                    0 args: 0
                    3 args: 50
                    Combined with spread: 65
                    Kotlin • Functions • Vararg
                """,
                androidExample = null,
                realWorldUseCase = "Factory builders (`listOf`, `setOf`, `arrayOf`), SQL query arguments, and log formatting helpers.",
                commonMistakes = listOf(
                    "Passing a `List<Int>` directly with `*myList`—spread `*` works on ARRAYS (`IntArray`, `Array<T>`), so call `myList.toTypedArray()` or `myList.toIntArray()` first!",
                    "Declaring two `vararg` parameters in the same function (forbidden by Kotlin).",
                ),
                debuggingGuide = listOf(
                    "Remember: `*` works ONLY on arrays, never directly on `List` without `.toTypedArray()`.",
                ),
                exerciseTitle = "Max of Any Count",
                exercisePrompt = "Write `fun maxValue(vararg nums: Int): Int?` returning `null` if `nums.isEmpty()`, otherwise the largest number.",
                exerciseStarterCode = """
                    // Write maxValue

                    fun main() {
                        println(maxValue())
                        println(maxValue(4, 19, 7))
                    }
                """,
                exerciseHint = "If `nums.isEmpty()` return `null`, else `var max = nums[0]; for (n in nums) if (n > max) max = n; return max`.",
                exerciseSolution = """
                    fun maxValue(vararg nums: Int): Int? {
                        if (nums.isEmpty()) return null
                        var best = nums[0]
                        for (n in nums) {
                            if (n > best) best = n
                        }
                        return best
                    }

                    fun main() {
                        println(maxValue())
                        println(maxValue(4, 19, 7))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Only one `vararg` parameter is allowed per function.",
                    "Use `*array` to spread an array into `vararg`, and named arguments for parameters following `vararg`.",
                ),
                references = listOf("Kotlin Docs: Variable Number of Arguments (vararg)"),
                topics = listOf(
                    "vararg Parameters" to "Flexible 0..N argument lists.",
                    "Spread Operator" to "Unpacking arrays with `*`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Inside `fun log(vararg items: Int)`, what is the type of `items`?",
                        options = listOf("List<Int>", "IntArray", "Set<Int>", "Sequence<Int>"),
                        correctIndices = setOf(1),
                        explanation = "A `vararg` of primitive `Int` compiles to `IntArray`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `val list = listOf(1, 2); sumAll(*list)` fail to compile?",
                        options = listOf(
                            "`sumAll` needs 3 items",
                            "The spread operator `*` only accepts arrays (`IntArray`/`Array`), not `List` (convert via `.toIntArray()`)",
                            "`*` means multiplication",
                            "`listOf` is immutable",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Spread `*` operates on Kotlin arrays, not `List` directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A single Kotlin function can declare two `vararg` parameters.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Only one `vararg` parameter is allowed per function signature.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `sumAll(5, *intArrayOf(10, 20), 5)` return?",
                        options = listOf("30", "35", "40", "Compile error"),
                        correctIndices = setOf(2),
                        explanation = "`5 + 10 + 20 + 5 = 40`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "If `separator: String` appears AFTER `vararg tags: String`, how must the caller pass `separator`?",
                        options = listOf(
                            "As the first argument",
                            "As a named argument (`separator = \", \")`",
                            "Inside an array",
                            "Impossible to call",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Any parameter after `vararg` must be supplied by name so Kotlin knows where `vararg` ends.",
                    ),
                ),
                previousLessonId = "kt-lesson-080",
                nextLessonId = "kt-lesson-082",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 8,
            title = "vararg & Spread Operator (*)",
            description = "Variable argument lists, trailing named params, and array spreading.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module09(): CourseModule {
        val modId = "kt-level-05-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-082",
                moduleId = modId,
                orderIndex = 9,
                title = "Function Overloading & Default Alternatives",
                shortDescription = "Understand when to overload by parameter types vs when default parameters are cleaner.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Identify valid overloads (differing parameter counts or types) vs invalid return-type-only changes.",
                    "Choose default parameters instead of redundant overloads when only omitting optional args.",
                    "Know `@JvmOverloads` for Java interoperability.",
                ),
                introduction = "Sometimes `format(value: Int)` and `format(value: Double)` perform genuinely different formatting for different parameter types. Function overloading gives them the same intuitive name.",
                theory = """
                    **Overloading** means multiple functions in the same scope share a name with **different parameter lists** (parameter types, count, or order).
                    • Valid: `fun parse(input: String)` and `fun parse(input: Int)`
                    • INVALID: Differing ONLY by return type (`fun x(): Int` vs `fun x(): String`)—compiler rejects conflicting overloads!

                    Rule of thumb in Kotlin:
                    • Same types, fewer arguments? -> Use **Default Parameters** (plus `@JvmOverloads` if Java callers exist).
                    • Truly different input types (`Int` vs `String` vs `List`)? -> Use **Overloading**.
                """,
                definitions = listOf(
                    "Function Overloading" to "Declaring multiple functions with the same name but distinct parameter signatures in the same scope.",
                ),
                syntax = """
                    fun area(side: Double): Double = side * side
                    fun area(width: Double, height: Double): Double = width * height
                """,
                syntaxSymbols = listOf(
                    "@JvmOverloads" to "Generates Java-visible overloaded methods from Kotlin default parameters.",
                ),
                codeTitle = "Type-Based Function Overloading & Default Preference",
                filePath = "src/main/kotlin/level05/OverloadingDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun formatAmount(cents: Int): String = "${'$'}${'$'}{cents / 100}.${'$'}{(cents % 100).toString().padStart(2, '0')}"

                    fun formatAmount(dollars: Double): String = "${'$'}${'$'}{"%.2f".format(dollars)}"

                    fun calculateFee(amount: Double, isExpress: Boolean = false): Double =
                        if (isExpress) amount * 0.05 else amount * 0.02

                    fun main() {
                        println("From cents (1250): ${'$'}{formatAmount(1250)}")
                        println("From double (19.5): ${'$'}{formatAmount(19.5)}")
                        println("Standard fee: ${'$'}{calculateFee(1000.0)}")
                        println("Express fee: ${'$'}{calculateFee(1000.0, isExpress = true)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1 and 3 overload `formatAmount` cleanly for distinct types (`Int` cents vs `Double` dollars).",
                    "Lines 5–6 use a default parameter instead of overloading `calculateFee(Double)` + `calculateFee(Double, Boolean)`.",
                    "Lines 9–12 resolve the exact matching overload at compile time.",
                ),
                expectedOutput = """
                    From cents (1250): $12.50
                    From double (19.5): $19.50
                    Standard fee: 20.0
                    Express fee: 50.0
                """,
                androidExample = null,
                realWorldUseCase = "`println(...)` overloads for primitives/objects, Canvas `drawRect` overloads, and unit-safe money formatters.",
                commonMistakes = listOf(
                    "Trying to overload solely by return type (`fun get(): Int` + `fun get(): String`).",
                    "Writing Java-style chaining overloads when Kotlin default parameters already handle it in 1 function.",
                ),
                debuggingGuide = listOf(
                    "Watch out for `Overload resolution ambiguity` when mixing default parameters with overloads sharing similar parameter lists.",
                ),
                exerciseTitle = "Overload a Perimeter Function",
                exercisePrompt = "Write two `perimeter` functions: one for square (`side: Double`) and one for rectangle (`w: Double, h: Double`).",
                exerciseStarterCode = """
                    // Declare both perimeter overloads

                    fun main() {
                        println(perimeter(5.0))
                        println(perimeter(5.0, 3.0))
                    }
                """,
                exerciseHint = "`4 * side` and `2 * (w + h)`.",
                exerciseSolution = """
                    fun perimeter(side: Double): Double = 4 * side
                    fun perimeter(w: Double, h: Double): Double = 2 * (w + h)

                    fun main() {
                        println(perimeter(5.0))
                        println(perimeter(5.0, 3.0))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Overloads must differ by parameter count or types, never by return type alone.",
                    "Use default parameters instead of duplicate overloads for optional settings.",
                ),
                references = listOf("Kotlin Docs: Overloading & JvmOverloads"),
                topics = listOf(
                    "Valid Overloading" to "Distinct parameter types or arities.",
                    "Defaults vs Overloads" to "Idiomatic Kotlin simplification.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which pair fails to compile as an invalid overload?",
                        options = listOf(
                            "fun show(x: Int) and fun show(x: String)",
                            "fun compute(a: Int): Int and fun compute(a: Int): Double",
                            "fun log(msg: String) and fun log(tag: String, msg: String)",
                            "fun area(r: Double) and fun area(w: Double, h: Double)",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Functions cannot differ solely by return type (`Int` vs `Double`) when parameters are identical.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When should you prefer default parameters over function overloading?",
                        options = listOf(
                            "When parameters are completely unrelated types like `File` vs `String`",
                            "When extra parameters are simply optional settings with sensible defaults",
                            "Never in Kotlin",
                            "Only in `main()`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Default parameters eliminate repetitive forwarding overloads cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin resolves which overloaded function to call statically at compile time based on argument types.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Overload resolution is static (compile-time).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Which `formatAmount` overload runs for `formatAmount(500)`?",
                        options = listOf("`formatAmount(Double)`", "`formatAmount(Int)` returning `$5.00`", "Ambiguity error", "Both"),
                        correctIndices = setOf(1),
                        explanation = "`500` is an `Int`, matching `formatAmount(cents: Int)` -> `$5.00`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does `@JvmOverloads` generate when placed on a Kotlin function with defaults?",
                        options = listOf(
                            "Extra Kotlin extensions",
                            "Multiple Java-callable overloaded methods for each trailing default parameter",
                            "Coroutine wrappers",
                            "Nothing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "It exposes backward-compatible overloads to Java callers.",
                    ),
                ),
                previousLessonId = "kt-lesson-081",
                nextLessonId = "kt-lesson-083",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 9,
            title = "Function Overloading & Defaults",
            description = "Type-based overloading vs default arguments and `@JvmOverloads`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
