package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level3ContentPart1 {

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
        val modId = "kt-level-03-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-044",
                moduleId = modId,
                orderIndex = 1,
                title = "Introduction to Control Flow",
                shortDescription = "Understand how sequential execution gives way to branching decisions and structured execution paths.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Contrast sequential execution against conditional branching.",
                    "Identify the primary Kotlin control-flow constructs (`if`, `when`, loops, early `return`).",
                    "Trace execution branches step-by-step on sample inputs.",
                ),
                introduction = "By default, Kotlin executes statements strictly from top to bottom. Real software, however, must respond differently depending on user input, state, permissions, or edge cases—that decision routing is called control flow.",
                theory = """
                    Control flow determines the exact order in which statements and expressions execute at runtime.

                    Three fundamental control-flow patterns exist in Kotlin:
                    1. Sequential Flow: Statements run one after another in source order.
                    2. Selection (Branching): `if`, `if-else`, and `when` choose one code path based on conditions.
                    3. Iteration (Loops): `for`, `while`, and `do-while` repeat blocks cleanly (covered in Level 4).

                    Kotlin makes selection safer than older languages by treating `if` and `when` as expressions that return typed values, reducing uninitialized mutable variables.
                """,
                definitions = listOf(
                    "Control Flow" to "The runtime path of execution through statements, branches, function calls, and loops.",
                    "Branch" to "A mutually exclusive execution path selected when a condition evaluates to `true` or matches a pattern.",
                    "Sequential Execution" to "Default top-to-bottom statement ordering inside a block or function.",
                ),
                syntax = """
                    if (condition) {
                        // Branch A
                    } else {
                        // Branch B
                    }
                """,
                syntaxSymbols = listOf(
                    "if" to "Evaluates a Boolean predicate and selects a branch.",
                    "else" to "Fallback branch executed when the preceding condition evaluates to `false`.",
                    "{ }" to "Defines the lexical block scope of statements belonging to a branch.",
                ),
                codeTitle = "Tracing Sequential vs Conditional Execution",
                filePath = "src/main/kotlin/level03/ControlFlowIntro.kt",
                projectSetupNotes = "Standalone Kotlin file (`kotlinc` / IntelliJ / Kotlin Playground).",
                sourceCode = """
                    fun main() {
                        val appVersion = 3
                        val isMaintenanceMode = false

                        println("1. Booting CodeMaster checks...")

                        if (isMaintenanceMode) {
                            println("2. Service paused for maintenance.")
                        } else {
                            println("2. App v${'$'}appVersion is online and ready.")
                        }

                        println("3. Startup routing finished.")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–3 declare configuration state (`appVersion` and `isMaintenanceMode`).",
                    "Line 5 runs unconditionally before any decision.",
                    "Line 7 tests `isMaintenanceMode`; because it is `false`, line 8 is skipped.",
                    "Lines 9–11 execute the `else` branch cleanly.",
                    "Line 14 runs regardless of which branch was chosen.",
                ),
                expectedOutput = """
                    1. Booting CodeMaster checks...
                    2. App v3 is online and ready.
                    3. Startup routing finished.
                """,
                androidExample = """
                    // In Jetpack Compose (e.g. app/src/main/java/com/example/ui/screens/):
                    @Composable
                    fun StatusBanner(isOffline: Boolean) {
                        if (isOffline) {
                            Text("Offline Mode Active")
                        } else {
                            Text("Online Sync Ready")
                        }
                    }
                """,
                realWorldUseCase = "Routing startup navigation (Onboarding vs Home Dashboard) depending on saved session state.",
                commonMistakes = listOf(
                    "Placing unconditional cleanup or shared output inside only one branch instead of after the `if-else` block.",
                    "Writing redundant `if (flag == true)` instead of concise `if (flag)`.",
                ),
                debuggingGuide = listOf(
                    "Add step-numbered trace logs before and inside each branch when verifying why an unexpected path executed.",
                ),
                exerciseTitle = "Trace a Two-Branch Check",
                exercisePrompt = "Declare `val batteryPercent = 15`. Print `\"Low battery\"` if `batteryPercent <= 20`, otherwise print `\"Battery normal\"`, then always print `\"Check complete\"`.",
                exerciseStarterCode = """
                    fun main() {
                        val batteryPercent = 15
                        // Add if-else branch here
                        println("Check complete")
                    }
                """,
                exerciseHint = "Use `if (batteryPercent <= 20) { ... } else { ... }` before the final `println`.",
                exerciseSolution = """
                    fun main() {
                        val batteryPercent = 15
                        if (batteryPercent <= 20) {
                            println("Low battery")
                        } else {
                            println("Battery normal")
                        }
                        println("Check complete")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Control flow directs execution through conditional branches rather than blindly running every line.",
                    "Only one branch executes in an `if-else` pair, then execution resumes after the closing brace.",
                ),
                references = listOf("Next Module: Boolean Expressions (`kt-level-03-module-02`)"),
                topics = listOf(
                    "Sequential vs Branching Flow" to "How conditions split linear execution into targeted paths.",
                    "Kotlin Selection Primitives" to "Overview of `if`, `else`, and `when`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which statement describes default program execution when no control-flow constructs alter it?",
                        options = listOf("Random execution", "Top-to-bottom sequential execution", "Bottom-to-top execution", "Parallel execution"),
                        correctIndices = setOf(1),
                        explanation = "Statements execute sequentially from top to bottom unless branching, looping, or calls redirect flow.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Both the `if` block and its matching `else` block can execute during a single evaluation.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. An `if-else` construct chooses strictly one branch per evaluation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is printed by the following snippet?",
                        codeSnippet = """
                            val ready = false
                            if (ready) println("Go") else println("Wait")
                            println("Done")
                        """,
                        options = listOf("Go\nDone", "Wait\nDone", "Wait", "Done"),
                        correctIndices = setOf(1),
                        explanation = "`ready` is `false`, so `Wait` executes in `else`, followed unconditionally by `Done`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does Kotlin reject `if (1) { println(\"Hi\") }`?",
                        options = listOf(
                            "`println` cannot run inside `if`",
                            "Kotlin `if` conditions must evaluate to a `Boolean`, not an `Int`",
                            "Missing `else` branch",
                            "`1` must be wrapped in quotes",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Unlike C/C++, Kotlin is strongly typed and prohibits implicit truthiness on integers.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why are `if` and `when` considered safer in Kotlin than in C-style languages?",
                        options = listOf(
                            "They skip compilation checks",
                            "They can be used as typed expressions returning values directly",
                            "They execute without conditions",
                            "They eliminate all runtime exceptions",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Using `if` or `when` as expressions lets you assign `val` directly without uninitialized mutable variables.",
                    ),
                ),
                previousLessonId = null,
                nextLessonId = "kt-lesson-045",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 1,
            title = "Introduction to Control Flow",
            description = "Understand branching execution paths and Kotlin's core selection tools.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-03-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-045",
                moduleId = modId,
                orderIndex = 2,
                title = "Boolean Expressions & Age Eligibility Checker",
                shortDescription = "Build accurate Boolean comparisons (`==`, `!=`, `<`, `<=`, `>`, `>=`) with a practical Age Eligibility Checker.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Construct relational comparisons that produce `Boolean` (`true` / `false`) values.",
                    "Distinguish value equality `==` from assignment `=`.",
                    "Implement a boundary-checked Age Eligibility Checker program.",
                ),
                introduction = "Every conditional branch hinges on a question with a yes-or-no answer. In Kotlin, those questions are Boolean expressions evaluating strictly to `true` or `false`.",
                theory = """
                    A `Boolean` expression combines variables, literals, and relational operators (`==`, `!=`, `<`, `<=`, `>`, `>=`) into a strict `Boolean` result.

                    Key Relational Operators:
                    • `a == b`: Structural equality (translates safely to `.equals(b)` in Kotlin).
                    • `a != b`: Inequality.
                    • `a < b`, `a <= b`: Strictly less than / less than or equal to.
                    • `a > b`, `a >= b`: Strictly greater than / greater than or equal to.

                    Practical Program — Age Eligibility Checker:
                    Always guard negative or unrealistic inputs (e.g., `age < 0 || age > 130`) before testing voting/driving thresholds (`age >= 18`, `age >= 21`, etc.).
                """,
                definitions = listOf(
                    "Boolean Expression" to "Any expression whose compile-time type is `Boolean` (`true` or `false`).",
                    "Relational Operator" to "An operator comparing two operands and returning a `Boolean` (`<`, `<=`, `>`, `>=`, `==`, `!=`).",
                    "Boundary Condition" to "An exact edge input (such as `age = 0`, `17`, `18`, `-1`) where eligibility behavior switches.",
                ),
                syntax = """
                    val isAdult: Boolean = age >= 18
                    val isValidAge: Boolean = age in 0..130
                """,
                syntaxSymbols = listOf(
                    ">=" to "Greater than or equal to (inclusive lower bound).",
                    "==" to "Checks equality without assigning.",
                    "!=" to "Checks inequality.",
                ),
                codeTitle = "Practical Program 1: Age Eligibility Checker",
                filePath = "src/main/kotlin/level03/AgeEligibilityChecker.kt",
                projectSetupNotes = "Standalone Kotlin file (`kotlinc` / IntelliJ).",
                sourceCode = """
                    fun checkAgeEligibility(name: String, age: Int): String {
                        if (age < 0 || age > 130) {
                            return "Invalid age (${'$'}age) for ${'$'}name: expected 0..130."
                        }
                        val canVote = age >= 18
                        val isSenior = age >= 60
                        return "${'$'}name (age ${'$'}age) -> Eligible to vote: ${'$'}canVote, Senior citizen: ${'$'}isSenior"
                    }

                    fun main() {
                        println(checkAgeEligibility("Aarav", 17))
                        println(checkAgeEligibility("Maya", 18))
                        println(checkAgeEligibility("Rohan", 65))
                        println(checkAgeEligibility("Test", -3))
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–4 validate boundaries first so nonsensical ages never reach business rules.",
                    "Line 5 stores the Boolean expression `age >= 18` into `canVote`.",
                    "Line 6 checks senior threshold `age >= 60` (`60` inclusive).",
                    "Line 7 formats the result summary string.",
                    "Lines 11–14 exercise boundary cases: `17`, exact `18`, `65`, and invalid `-3`.",
                ),
                expectedOutput = """
                    Aarav (age 17) -> Eligible to vote: false, Senior citizen: false
                    Maya (age 18) -> Eligible to vote: true, Senior citizen: false
                    Rohan (age 65) -> Eligible to vote: true, Senior citizen: true
                    Invalid age (-3) for Test: expected 0..130.
                """,
                androidExample = """
                    // Pure domain validator reusable inside an Android ViewModel or Compose screen:
                    fun isMinimumAgeMet(birthYear: Int, currentYear: Int): Boolean =
                        (currentYear - birthYear) >= 13
                """,
                realWorldUseCase = "COPPA/age-gate validation, driver license portals, and senior-discount ticket eligibility.",
                commonMistakes = listOf(
                    "Using `>` instead of `>=` and accidentally rejecting users who are exactly `18`.",
                    "Forgetting to reject negative values or unreasonably large numbers (> 130).",
                ),
                debuggingGuide = listOf(
                    "Test boundary triplets (`limit - 1`, `limit`, `limit + 1`) such as `17`, `18`, `19` to eliminate off-by-one errors.",
                ),
                exerciseTitle = "Minimum Height Ride Check",
                exercisePrompt = "Write `canRideRollerCoaster(heightCm: Int): Boolean` returning `true` only when `heightCm >= 120 && heightCm <= 220`.",
                exerciseStarterCode = """
                    fun canRideRollerCoaster(heightCm: Int): Boolean {
                        // Return true if within 120..220 cm
                        return false
                    }

                    fun main() {
                        println(canRideRollerCoaster(119))
                        println(canRideRollerCoaster(120))
                    }
                """,
                exerciseHint = "Use `heightCm >= 120 && heightCm <= 220` or `heightCm in 120..220`.",
                exerciseSolution = """
                    fun canRideRollerCoaster(heightCm: Int): Boolean =
                        heightCm in 120..220

                    fun main() {
                        println(canRideRollerCoaster(119))
                        println(canRideRollerCoaster(120))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Relational operators yield strict `Boolean` values.",
                    "Always test exact inclusivity (`>=` vs `>`) and reject invalid domain inputs.",
                ),
                references = listOf("Next Module: `if` Statement (`kt-level-03-module-03`)"),
                topics = listOf(
                    "Relational Operators" to "Comparing numbers and values with `<`, `<=`, `>`, `>=`, `==`, `!=`.",
                    "Age Eligibility Checker" to "Boundary validation and Boolean flag computation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(18 > 18)` print?",
                        options = listOf("true", "false", "18", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`18 > 18` is strictly greater than, which evaluates to `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which expression correctly checks inclusive voting eligibility (`18` and above)?",
                        options = listOf("age > 18", "age >= 18", "age == 18", "age <= 18"),
                        correctIndices = setOf(1),
                        explanation = "`>=` includes `18` as well as all integers greater than `18`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, `a == b` compares structural equality rather than memory reference only.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Kotlin compiles `==` to null-safe `.equals()`, while `===` checks referential identity.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which boundary condition is broken in `if (age > 0 || age < 130)` for rejecting invalid ages?",
                        options = listOf(
                            "It uses `||` instead of `&&` and matches virtually every integer",
                            "Kotlin forbids comparing `age` to `0`",
                            "Integers cannot exceed `100`",
                            "Nothing is wrong",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Every positive or negative number satisfies `age > 0 || age < 130`! Use `age < 0 || age > 130` for invalid rejection.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What type does `(score >= 50)` produce?",
                        options = listOf("Int", "String", "Boolean", "Unit"),
                        correctIndices = setOf(2),
                        explanation = "All relational comparisons produce a `Boolean` value.",
                    ),
                ),
                previousLessonId = "kt-lesson-044",
                nextLessonId = "kt-lesson-046",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 2,
            title = "Boolean Expressions",
            description = "Build relational comparisons and implement the Age Eligibility Checker.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-03-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-046",
                moduleId = modId,
                orderIndex = 3,
                title = "The if Statement",
                shortDescription = "Run optional guard logic or actions only when a condition holds true.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Write clean standalone `if` blocks without unnecessary `else` branches.",
                    "Apply guard-style early checks in functions.",
                ),
                introduction = "Sometimes you only want to react when a condition is true—for example logging a warning or triggering an early return—while doing nothing otherwise.",
                theory = """
                    A standalone `if (condition) { ... }` executes its block strictly when `condition` evaluates to `true`. If `false`, Kotlin jumps straight over the block.

                    Standalone `if` excels for:
                    • Precondition guards (`if (amount <= 0) return`)
                    • Optional warnings (`if (unreadCount > 0) showBadge()`)
                    • Audit logging when thresholds are exceeded.
                """,
                definitions = listOf(
                    "Standalone if" to "A single-branch conditional without an `else` clause.",
                    "Guard Clause" to "An early `if (...) return` that stops invalid execution paths immediately.",
                ),
                syntax = """
                    if (unreadMessages > 0) {
                        println("You have ${'$'}unreadMessages unread messages.")
                    }
                """,
                syntaxSymbols = listOf(
                    "if (...)" to "Evaluates a single Boolean expression inside parentheses.",
                ),
                codeTitle = "Notification & Threshold Alerts Using if",
                filePath = "src/main/kotlin/level03/IfStatementDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun processOrder(quantity: Int, balance: Double, totalCost: Double) {
                        if (quantity <= 0) {
                            println("Rejected: quantity must be positive.")
                            return
                        }
                        if (balance < totalCost) {
                            println("Rejected: insufficient balance.")
                            return
                        }
                        println("Order approved for ${'$'}quantity item(s), total ${'$'}totalCost.")
                    }

                    fun main() {
                        processOrder(0, 100.0, 20.0)
                        processOrder(2, 15.0, 40.0)
                        processOrder(3, 120.0, 90.0)
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–5 act as an early guard when `quantity <= 0`.",
                    "Lines 6–9 check funds and return early if short.",
                    "Line 10 runs only after both precondition guards pass.",
                ),
                expectedOutput = """
                    Rejected: quantity must be positive.
                    Rejected: insufficient balance.
                    Order approved for 3 item(s), total 90.0.
                """,
                androidExample = """
                    // In Jetpack Compose UI rendering:
                    @Composable
                    fun BadgeOverlay(unreadCount: Int) {
                        if (unreadCount > 0) {
                            Badge { Text("${'$'}unreadCount") }
                        }
                    }
                """,
                realWorldUseCase = "Pre-flight form validation and conditional UI banners.",
                commonMistakes = listOf(
                    "Putting a stray semicolon `if (x > 0); { ... }` which terminates the `if` immediately and runs the block unconditionally!",
                ),
                debuggingGuide = listOf(
                    "Check for accidental semicolons or missing braces on multi-line single-`if` blocks.",
                ),
                exerciseTitle = "Speed Warning Guard",
                exercisePrompt = "Print `\"Over speed limit!\"` only if `speedKmh > 80`.",
                exerciseStarterCode = """
                    fun checkSpeed(speedKmh: Int) {
                        // Print warning only when speedKmh > 80
                    }

                    fun main() {
                        checkSpeed(75)
                        checkSpeed(95)
                    }
                """,
                exerciseHint = "Use `if (speedKmh > 80) { println(\"Over speed limit!\") }`.",
                exerciseSolution = """
                    fun checkSpeed(speedKmh: Int) {
                        if (speedKmh > 80) {
                            println("Over speed limit!")
                        }
                    }

                    fun main() {
                        checkSpeed(75)
                        checkSpeed(95)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use standalone `if` for optional actions or guard returns.",
                    "Avoid stray semicolons after `if (...)` and always keep braces for multi-line clarity.",
                ),
                references = listOf("Next Module: `if-else` Statement (`kt-level-03-module-04`)"),
                topics = listOf(
                    "Standalone if" to "Single-branch conditional execution.",
                    "Early-Return Guards" to "Stopping invalid calls at the top of a function.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What happens when `x = 3` in `if (x > 10) println(\"Big\"); println(\"End\")`?",
                        options = listOf("Big\nEnd", "Big", "End", "Nothing"),
                        correctIndices = setOf(2),
                        explanation = "Without braces, only `println(\"Big\")` belongs to `if`; `println(\"End\")` runs always.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What bug hides in `if (score < 0); println(\"Invalid\")`?",
                        options = listOf(
                            "Missing `else`",
                            "Semicolon after `if (...)` creates an empty body so `Invalid` always prints",
                            "`score` must be `Double`",
                            "`println` needs return",
                        ),
                        correctIndices = setOf(1),
                        explanation = "A semicolon immediately closes an empty statement, detaching `println` from the `if` condition.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Using guard `if (...) return` reduces nested indentation.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Early returns keep the main success path unindented and readable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When is a standalone `if` (no `else`) most appropriate?",
                        options = listOf(
                            "Assigning a value to a non-nullable `val`",
                            "Validating an error condition and returning early",
                            "Matching 6 different enum cases",
                            "Looping 10 times",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Standalone `if` suits optional side effects or guard returns; value-producing `if` requires `else`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `if (count > 0) { count-- }`, what happens if `count` starts at `0`?",
                        options = listOf("Becomes -1", "Remains 0", "Throws exception", "Won't compile if `count` is `val` only"),
                        correctIndices = setOf(1),
                        explanation = "`0 > 0` is `false`, so `{ count-- }` does not execute and `count` stays `0`.",
                    ),
                ),
                previousLessonId = "kt-lesson-045",
                nextLessonId = "kt-lesson-047",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 3,
            title = "if Statement",
            description = "Master single-branch conditionals and guard-clause preconditions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-03-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-047",
                moduleId = modId,
                orderIndex = 4,
                title = "if-else Statement & Temperature Category Checker",
                shortDescription = "Choose between two mutually exclusive execution paths cleanly.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Implement binary decisions with `if-else`.",
                    "Build a validated Temperature Category Checker supporting freezing, normal, and extreme alerts.",
                ),
                introduction = "When every input must produce exactly one of two outcomes—authenticated vs guest, pass vs fail, freezing vs above freezing—`if-else` guarantees neither case is missed.",
                theory = """
                    An `if-else` block splits execution into two complementary paths:
                    • If the Boolean condition is `true`, the `if` branch runs.
                    • Otherwise (`false`), the `else` branch runs.

                    Because `if` and `else` cover all possible Boolean outcomes (`true` or `false`), execution is guaranteed to choose strictly one path.
                """,
                definitions = listOf(
                    "Mutual Exclusion" to "Only one branch of `if-else` can execute for a given input.",
                    "Fallback Branch" to "The `else` block that handles every case where the condition is `false`.",
                ),
                syntax = """
                    if (celsius <= 0.0) {
                        println("Freezing temperature")
                    } else {
                        println("Above freezing")
                    }
                """,
                syntaxSymbols = listOf(
                    "else" to "Always paired immediately after `if { ... }`.",
                ),
                codeTitle = "Practical Program 7: Temperature Category Checker",
                filePath = "src/main/kotlin/level03/TemperatureCategoryChecker.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun classifyTemperature(celsius: Double): String {
                        if (celsius < -90.0 || celsius > 65.0) {
                            return "Sensor reading ${'$'}celsius°C out of realistic Earth bounds (-90..65°C)."
                        }
                        val status = if (celsius <= 0.0) {
                            "Freezing (${'$'}celsius°C) — Ice hazard alert"
                        } else if (celsius < 18.0) {
                            "Cool (${'$'}celsius°C) — Jacket recommended"
                        } else if (celsius <= 30.0) {
                            "Comfortable (${'$'}celsius°C)"
                        } else {
                            "Hot (${'$'}celsius°C) — Stay hydrated"
                        }
                        return status
                    }

                    fun main() {
                        println(classifyTemperature(-4.5))
                        println(classifyTemperature(14.0))
                        println(classifyTemperature(24.0))
                        println(classifyTemperature(38.5))
                        println(classifyTemperature(120.0))
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–4 reject corrupted telemetry readings outside `-90.0..65.0`°C.",
                    "Lines 5–13 classify valid readings into Freezing, Cool, Comfortable, or Hot.",
                    "Line 14 returns the descriptive classification.",
                    "Lines 18–22 test every zone plus a faulty sensor reading.",
                ),
                expectedOutput = """
                    Freezing (-4.5°C) — Ice hazard alert
                    Cool (14.0°C) — Jacket recommended
                    Comfortable (24.0°C)
                    Hot (38.5°C) — Stay hydrated
                    Sensor reading 120.0°C out of realistic Earth bounds (-90..65°C).
                """,
                androidExample = """
                    // Weather card status color selection inside Compose:
                    val isFreezing = celsius <= 0.0
                    val label = if (isFreezing) "Freeze Warning" else "Normal Conditions"
                """,
                realWorldUseCase = "IoT thermostat rules, cold-chain vaccine monitoring alerts, and weather apps.",
                commonMistakes = listOf(
                    "Writing two separate `if` statements (`if (c <= 0)` and `if (c > 0)`) instead of a single guaranteed `if-else`.",
                ),
                debuggingGuide = listOf(
                    "Check exact threshold `0.0`: verify whether `0.0` belongs in Freezing (`<= 0.0`) or Cool (`> 0.0`).",
                ),
                exerciseTitle = "Pass or Retry Classifier",
                exercisePrompt = "Write `examStatus(score: Int): String` using `if-else` to return `\"Passed\"` for `score >= 60` and `\"Needs Review\"` otherwise (and reject `< 0 || > 100`).",
                exerciseStarterCode = """
                    fun examStatus(score: Int): String {
                        // Validate 0..100, then return Passed or Needs Review
                        return ""
                    }

                    fun main() {
                        println(examStatus(60))
                        println(examStatus(59))
                    }
                """,
                exerciseHint = "Validate `if (score < 0 || score > 100) return \"Invalid score\"` first.",
                exerciseSolution = """
                    fun examStatus(score: Int): String {
                        if (score < 0 || score > 100) return "Invalid score"
                        return if (score >= 60) "Passed" else "Needs Review"
                    }

                    fun main() {
                        println(examStatus(60))
                        println(examStatus(59))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`if-else` handles complementary binary choices cleanly.",
                    "Validate extreme sensor/user inputs before applying classification rules.",
                ),
                references = listOf("Next Module: `else-if` Chains (`kt-level-03-module-05`)"),
                topics = listOf(
                    "if-else Branching" to "Choosing between two guaranteed execution paths.",
                    "Temperature Category Checker" to "Validated weather classification across temperature thresholds.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `if (temp <= 0) \"Cold\" else \"Warm\"`, what does `temp = 0` return?",
                        options = listOf("\"Warm\"", "\"Cold\"", "null", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`0 <= 0` is `true`, so the `if` branch returns `\"Cold\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Replacing `if (a) ... if (!a) ...` with `if (a) ... else ...` avoids evaluating the condition twice.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `else` automatically covers `!a` without re-evaluating `a`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints when `celsius = -100.0` in `classifyTemperature(-100.0)`?",
                        options = listOf("Freezing", "Out of bounds sensor error message", "Hot", "Nothing"),
                        correctIndices = setOf(1),
                        explanation = "The boundary guard `-100.0 < -90.0` triggers immediately and returns the out-of-bounds message.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is `if (x > 5) println(\"A\") else println(\"B\")` valid without braces, while two statements per branch fails?",
                        options = listOf(
                            "Single-statement bodies don't require braces, whereas multiple statements require `{ ... }`",
                            "Kotlin forbids `println` in `else`",
                            "`else` never allows braces",
                            "`x` must be `Long`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Adding a second statement without `{ }` detaches it from the `if`/`else` block.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which boundary inputs should you test for `celsius <= 0.0` vs `celsius > 0.0`?",
                        options = listOf("-0.1, 0.0, 0.1", "50.0 only", "0.0 only", "100.0 only"),
                        correctIndices = setOf(0),
                        explanation = "Testing right below, exactly at, and right above `0.0` proves the threshold operator (`<=` vs `<`) is exact.",
                    ),
                ),
                previousLessonId = "kt-lesson-046",
                nextLessonId = "kt-lesson-048",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 4,
            title = "if-else Statement",
            description = "Master complementary branching with a validated Temperature Category Checker.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-03-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-048",
                moduleId = modId,
                orderIndex = 5,
                title = "else-if Chains & Student Grading System",
                shortDescription = "Order multi-tier thresholds from highest to lowest cleanly with a Student Grading System.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Build ordered `else if` decision ladders.",
                    "Avoid shadowed conditions caused by incorrect threshold ordering.",
                    "Implement a validated Student Grading System.",
                ),
                introduction = "When classifying values across 4 or 5 ordered tiers—like letter grades `A` through `F`—you chain `else if` clauses so evaluation stops at the first matching tier.",
                theory = """
                    An `else if` ladder evaluates conditions strictly from top to bottom and stops on the *first* `true` condition.

                    Critical Ordering Rule:
                    Always order descending (`>= 90`, `>= 80`, `>= 70`) OR ascending (`< 60`, `< 70`, `< 80`)—never put `>= 60` before `>= 90`, because `95 >= 60` is `true` and would award a `D` instead of an `A`!

                    Practical Program — Student Grading System:
                    Validate marks in `0..100` before assigning grades `A+`, `A`, `B`, `C`, `D`, or `F`.
                """,
                definitions = listOf(
                    "Shadowed Branch" to "An unreachable `else if` branch hidden behind an earlier broader condition.",
                ),
                syntax = """
                    val grade = if (score >= 90) "A"
                    else if (score >= 80) "B"
                    else if (score >= 70) "C"
                    else if (score >= 60) "D"
                    else "F"
                """,
                syntaxSymbols = listOf(
                    "else if" to "Tests the next mutually exclusive tier only if all earlier branches were `false`.",
                ),
                codeTitle = "Practical Program 2: Student Grading System",
                filePath = "src/main/kotlin/level03/StudentGradingSystem.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun evaluateStudentGrade(studentName: String, score: Int): String {
                        if (score < 0 || score > 100) {
                            return "Error: Score ${'$'}score for ${'$'}studentName is invalid (must be 0..100)."
                        }
                        val grade = if (score >= 90) {
                            "A (Outstanding)"
                        } else if (score >= 80) {
                            "B (Very Good)"
                        } else if (score >= 70) {
                            "C (Good)"
                        } else if (score >= 60) {
                            "D (Pass)"
                        } else {
                            "F (Needs Improvement)"
                        }
                        return "${'$'}studentName | Score: ${'$'}score -> Grade: ${'$'}grade"
                    }

                    fun main() {
                        val samples = listOf("Zara" to 94, "Kabir" to 82, "Elena" to 70, "Leo" to 45, "Err" to 105)
                        for ((name, score) in samples) {
                            println(evaluateStudentGrade(name, score))
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–4 guard against negative or >100 scores.",
                    "Lines 5–15 evaluate descending cutoffs (`90`, `80`, `70`, `60`), falling through cleanly to `F`.",
                    "Line 16 formats the student report.",
                    "Lines 20–23 evaluate sample boundary scores plus invalid `105`.",
                ),
                expectedOutput = """
                    Zara | Score: 94 -> Grade: A (Outstanding)
                    Kabir | Score: 82 -> Grade: B (Very Good)
                    Elena | Score: 70 -> Grade: C (Good)
                    Leo | Score: 45 -> Grade: F (Needs Improvement)
                    Error: Score 105 for Err is invalid (must be 0..100).
                """,
                androidExample = """
                    // Mapping quiz percentage inside AcademyViewModel or QuizScreen:
                    val tierMessage = if (percentage >= 90) "Distinction"
                    else if (percentage >= 70) "Passed"
                    else "Review Lesson"
                """,
                realWorldUseCase = "Academic transcript generators, credit risk tiers, and loyalty membership brackets.",
                commonMistakes = listOf(
                    "Putting `score >= 60` first so `score = 95` matches `>= 60` and never reaches `>= 90`.",
                    "Omitting the `else` fallback when assigning a value, causing a Kotlin compiler error.",
                ),
                debuggingGuide = listOf(
                    "Test the exact lower bound of every tier (`90`, `80`, `70`, `60`, `59`) to verify zero gaps or misordered branches.",
                ),
                exerciseTitle = "Shipping Tier Ladder",
                exercisePrompt = "Compute shipping fee: free (`0`) if `orderTotal >= 500`, `40` if `orderTotal >= 200`, else `75`. Reject negative totals cleanly.",
                exerciseStarterCode = """
                    fun shippingFee(orderTotal: Int): String {
                        // Implement else-if ladder
                        return ""
                    }

                    fun main() {
                        println(shippingFee(550))
                        println(shippingFee(250))
                        println(shippingFee(90))
                    }
                """,
                exerciseHint = "Order cutoffs descending: `>= 500`, then `>= 200`, else `75`.",
                exerciseSolution = """
                    fun shippingFee(orderTotal: Int): String {
                        if (orderTotal < 0) return "Invalid order total"
                        val fee = if (orderTotal >= 500) 0
                        else if (orderTotal >= 200) 40
                        else 75
                        return "Shipping fee: ${'$'}fee"
                    }

                    fun main() {
                        println(shippingFee(550))
                        println(shippingFee(250))
                        println(shippingFee(90))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`else if` stops at the first matching condition from top to bottom.",
                    "Always order range comparisons monotonically (`90 -> 80 -> 70 -> 60`).",
                ),
                references = listOf("Next Module: `if` as an Expression (`kt-level-03-module-06`)"),
                topics = listOf(
                    "else-if Chains" to "Multi-tier ordered decision ladders.",
                    "Student Grading System" to "Validated 0..100 score-to-grade evaluator.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does this misordered chain print when `score = 95`?\n`if (score >= 60) println(\"D\") else if (score >= 90) println(\"A\")`",
                        options = listOf("A", "D", "D\nA", "Nothing"),
                        correctIndices = setOf(1),
                        explanation = "`95 >= 60` matches first, prints `\"D\"`, and skips `else if (score >= 90)` completely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In a descending grading ladder (`>= 90`, `>= 80`, `>= 70`, `>= 60`, `else`), which tier handles `score = 60`?",
                        options = listOf("C", "D", "F", "Invalid"),
                        correctIndices = setOf(1),
                        explanation = "`60` fails `>= 90`, `>= 80`, `>= 70`, and matches `>= 60`, awarding `D`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: An `else if` chain stops checking remaining branches once one branch is `true`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Only the first matching branch runs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `score = -5` in a grading function without a negative-input check?",
                        options = listOf(
                            "It crashes immediately with ArithmeticException",
                            "It silently falls into `else` and awards grade `F` for invalid input",
                            "It won't compile",
                            "It prints `A`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Without an explicit `0..100` validation guard, `-5` falls through to `else` (`F`), hiding bad input.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which construct often makes long `else if` chains even cleaner in Kotlin?",
                        options = listOf("`when` expression", "`do-while` loop", "`try-finally`", "`init` block"),
                        correctIndices = setOf(0),
                        explanation = "`when` expresses multi-branch mappings and ranges cleanly without repeating `else if`.",
                    ),
                ),
                previousLessonId = "kt-lesson-047",
                nextLessonId = "kt-lesson-049",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 5,
            title = "else-if Chains",
            description = "Build ordered multi-branch ladders and implement the Student Grading System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-03-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-049",
                moduleId = modId,
                orderIndex = 6,
                title = "if as an Expression & Shopping Discount Calculator",
                shortDescription = "Replace mutable temporary `var` variables and ternary operators with Kotlin `if-else` expressions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Assign immutable `val` variables directly from `if-else` expressions.",
                    "Understand why Kotlin has no ternary `cond ? a : b` operator.",
                    "Implement a Shopping Discount Calculator with tax/subtotal validation.",
                ),
                introduction = "In Java or C++, developers need a separate `?:` ternary operator because `if` is only a statement. Kotlin unifies both ideas: every `if-else` can evaluate directly to a value.",
                theory = """
                    When used as an expression, the *last expression* inside whichever branch runs becomes the returned value.

                    Rules for `if` Expressions:
                    1. Both `if` and `else` MUST be present when returning a value (otherwise what would the value be if `false`?).
                    2. All branches should return compatible types (e.g., both `Double` or both `String`).
                    3. Eliminates error-prone `var discount = 0.0` initialization boilerplate.

                    Practical Program — Shopping Discount Calculator:
                    Compute tier discounts directly via an `if-else` expression after validating `cartAmount >= 0.0` and member flags.
                """,
                definitions = listOf(
                    "Expression" to "A construct that evaluates to a typed value (contrast with a statement that only performs an action).",
                    "Ternary Operator Absence" to "Kotlin omits `cond ? a : b` because `if (cond) a else b` is equally concise and far more readable.",
                ),
                syntax = """
                    val discountRate = if (total >= 5000.0) 0.20 else if (total >= 2000.0) 0.10 else 0.0
                """,
                syntaxSymbols = listOf(
                    "= if (...) ... else ..." to "Binds the branch result straight to an immutable `val`.",
                ),
                codeTitle = "Practical Program 6: Shopping Discount Calculator",
                filePath = "src/main/kotlin/level03/ShoppingDiscountCalculator.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun calculateDiscountedTotal(cartAmount: Double, isVipMember: Boolean): String {
                        if (cartAmount < 0.0) {
                            return "Invalid cart amount: ${'$'}cartAmount"
                        }
                        val tierDiscountRate = if (cartAmount >= 5000.0) {
                            0.20
                        } else if (cartAmount >= 2000.0) {
                            0.10
                        } else {
                            0.0
                        }
                        val vipBonusRate = if (isVipMember) 0.05 else 0.0
                        val effectiveRate = (tierDiscountRate + vipBonusRate).coerceAtMost(0.30)
                        val discountSaved = cartAmount * effectiveRate
                        val finalPayable = cartAmount - discountSaved

                        return "Cart: ${'$'}cartAmount | Discount: ${'$'}{(effectiveRate * 100).toInt()}% (-${'$'}discountSaved) | Final: ${'$'}finalPayable"
                    }

                    fun main() {
                        println(calculateDiscountedTotal(1500.0, false))
                        println(calculateDiscountedTotal(2500.0, true))
                        println(calculateDiscountedTotal(6000.0, true))
                        println(calculateDiscountedTotal(-50.0, false))
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–4 guard against negative cart totals.",
                    "Lines 5–11 assign `tierDiscountRate` immutably using an `if-else` expression.",
                    "Line 12 uses concise single-line `if-else` expression syntax (replaces Java's ternary).",
                    "Line 13 caps combined discounts at 30% using `.coerceAtMost(0.30)`.",
                    "Lines 14–17 compute savings and return the formatted invoice summary.",
                ),
                expectedOutput = """
                    Cart: 1500.0 | Discount: 0% (-0.0) | Final: 1500.0
                    Cart: 2500.0 | Discount: 15% (-375.0) | Final: 2125.0
                    Cart: 6000.0 | Discount: 25% (-1500.0) | Final: 4500.0
                    Invalid cart amount: -50.0
                """,
                androidExample = """
                    // Compose button label expression:
                    Text(if (isCompleted) "Completed ✓" else "Mark Completed")
                """,
                realWorldUseCase = "E-commerce checkout pricing, promo-code evaluators, and UI state-to-text mapping.",
                commonMistakes = listOf(
                    "Trying to write Java's `cond ? a : b` syntax (doesn't compile in Kotlin).",
                    "Forgetting the `else` branch when assigning `val x = if (...) ...`.",
                ),
                debuggingGuide = listOf(
                    "If the compiler warns of inferred `Any` type on `val x = if (...) 10 else \"ten\"`, annotate the explicit `val` type and unify branch return types.",
                ),
                exerciseTitle = "Max of Two Using if Expression",
                exercisePrompt = "Assign `val maxVal = if (a >= b) a else b` inside `findMax(a: Int, b: Int): Int`.",
                exerciseStarterCode = """
                    fun findMax(a: Int, b: Int): Int {
                        // Return larger number using an if expression
                        return 0
                    }

                    fun main() {
                        println(findMax(12, 27))
                    }
                """,
                exerciseHint = "Return `if (a >= b) a else b` directly.",
                exerciseSolution = """
                    fun findMax(a: Int, b: Int): Int = if (a >= b) a else b

                    fun main() {
                        println(findMax(12, 27))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`if-else` expressions eliminate mutable placeholders and ternary syntax.",
                    "Always include `else` whenever the result of `if` is assigned or returned.",
                ),
                references = listOf("Next Module: Nested `if` Conditions (`kt-level-03-module-07`)"),
                topics = listOf(
                    "Expression Semantics" to "Returning the last value from the chosen branch.",
                    "Shopping Discount Calculator" to "Immutable discount rate evaluation and validation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if you omit `else` in `val label = if (ok) \"Yes\"`?",
                        options = listOf(
                            "`label` becomes `null` when `ok` is `false`",
                            "Compiler error: `'if' must have both main and 'else' branches if used as an expression`",
                            "`label` becomes `Unit`",
                            "Prints empty string",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Every `if` expression yielding a value must exhaustively provide an `else` value.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin supports C-style ternary expressions like `val max = (a > b) ? a : b`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Kotlin uses `if (a > b) a else b` instead.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is the value of `result`?",
                        codeSnippet = """
                            val n = 7
                            val result = if (n % 2 == 0) {
                                println("even")
                                10
                            } else {
                                println("odd")
                                20
                            }
                            println(result)
                        """,
                        options = listOf("even\n10", "odd\n20", "odd\nUnit", "20"),
                        correctIndices = setOf(1),
                        explanation = "The `else` branch prints `odd` and returns its final line (`20`) to `result`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all valid statements about `if` as an expression in Kotlin:",
                        options = listOf(
                            "Allows `val` immutability instead of pre-declaring `var`",
                            "Requires both `if` and `else` branches when returning a value",
                            "Can contain multiple statements in a block where the last expression is returned",
                            "Allows leaving out `else` if the variable is an `Int`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`if` expressions promote `val` immutability, require `else`, and yield the last expression of the chosen block.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What type does Kotlin infer for `val x = if (flag) 1 else \"one\"`?",
                        options = listOf("Int", "String", "Comparable<*> & Serializable (common supertype)", "Compile error"),
                        correctIndices = setOf(2),
                        explanation = "When branches return unrelated types, Kotlin infers their closest common supertype, which is usually unintended—keep branches consistently typed.",
                    ),
                ),
                previousLessonId = "kt-lesson-048",
                nextLessonId = "kt-lesson-050",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 6,
            title = "if as an Expression",
            description = "Write immutable value-returning branches and build the Shopping Discount Calculator.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-03-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-050",
                moduleId = modId,
                orderIndex = 7,
                title = "Nested if Conditions & ATM Withdrawal Validation",
                shortDescription = "Structure multi-stage sequential validations (and learn when to flatten deep nesting) using an ATM Withdrawal simulator.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Trace outer and inner `if` conditions cleanly.",
                    "Implement strict multi-step checks in an ATM Withdrawal Validation program.",
                    "Compare nested `if` against flattened guard clauses.",
                ),
                introduction = "Real-world workflows often verify prerequisites in order: before checking a bank balance, an ATM must verify your PIN is valid, the withdrawal amount is positive and a multiple of ₹100/\$10, and daily limits aren't exceeded.",
                theory = """
                    A nested `if` places an inner `if` inside the outer `if` (or `else`) block. The inner condition only executes if the outer condition succeeded.

                    When Nesting Helps vs Hurts:
                    • Helpful: Step-by-step dependent checks where checking the inner rule wouldn't make sense unless the outer gate passed.
                    • Harmful (>3 levels deep): Creates an unreadable "arrowhead" of indentation. Guard clauses (`if (!valid) return ...`) keep code flat once you understand nesting mechanics.

                    Practical Program — ATM Withdrawal Validation:
                    Verify PIN match -> positive amount -> ATM denomination multiple (`% 100 == 0`) -> sufficient account balance -> daily cap.
                """,
                definitions = listOf(
                    "Nested Conditional" to "An `if` statement placed inside the body of another `if` or `else` statement.",
                    "Arrowhead Anti-Pattern" to "Deeply indented nested `if` blocks that obscure normal program flow.",
                ),
                syntax = """
                    if (isPinValid) {
                        if (amount > 0 && amount <= balance) {
                            // Dispense cash
                        } else {
                            // Amount or balance failure
                        }
                    } else {
                        // Invalid PIN
                    }
                """,
                syntaxSymbols = listOf(
                    "% 100 == 0" to "Divisibility check ensuring notes match ATM cassette denominations.",
                ),
                codeTitle = "Practical Program 5: ATM Withdrawal Validation",
                filePath = "src/main/kotlin/level03/AtmWithdrawalValidation.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun processAtmWithdrawal(
                        enteredPin: String,
                        expectedPin: String,
                        accountBalance: Int,
                        requestAmount: Int,
                        dailyLimit: Int = 20_000,
                    ): String {
                        if (enteredPin == expectedPin) {
                            if (requestAmount <= 0) {
                                return "Declined: Withdrawal amount must be greater than 0."
                            } else if (requestAmount % 100 != 0) {
                                return "Declined: Enter amount in multiples of 100."
                            } else if (requestAmount > dailyLimit) {
                                return "Declined: Exceeds daily limit of ${'$'}dailyLimit."
                            } else if (requestAmount > accountBalance) {
                                return "Declined: Insufficient balance (available: ${'$'}accountBalance)."
                            } else {
                                val remaining = accountBalance - requestAmount
                                return "Approved: Dispensed ${'$'}requestAmount. Remaining balance: ${'$'}remaining."
                            }
                        } else {
                            return "Declined: Incorrect PIN."
                        }
                    }

                    fun main() {
                        println(processAtmWithdrawal("0000", "4821", 15_000, 1_000))
                        println(processAtmWithdrawal("4821", "4821", 15_000, 250))
                        println(processAtmWithdrawal("4821", "4821", 15_000, 18_000))
                        println(processAtmWithdrawal("4821", "4821", 15_000, 2_500))
                    }
                """,
                lineByLine = listOf(
                    "Line 8 verifies authentication (`enteredPin == expectedPin`) before touching financial rules.",
                    "Lines 9–17 reject invalid non-positive amounts, non-multiples of 100, daily-cap violations, and overdrafts.",
                    "Lines 18–19 deduct the valid amount and return the transaction receipt.",
                    "Lines 21–22 handle wrong PINs without leaking account balance!",
                ),
                expectedOutput = """
                    Declined: Incorrect PIN.
                    Declined: Enter amount in multiples of 100.
                    Declined: Insufficient balance (available: 15000).
                    Approved: Dispensed 2500. Remaining balance: 12500.
                """,
                androidExample = null,
                realWorldUseCase = "Banking ATMs, payment gateways, and multi-stage checkout verification where sensitive balances shouldn't be revealed before auth.",
                commonMistakes = listOf(
                    "Checking balance *before* PIN verification—leaks whether an account has money even when PIN fails!",
                    "Nesting 4–5 levels deep instead of returning early on failure.",
                ),
                debuggingGuide = listOf(
                    "Trace which outer `else` matches which `if` by inspecting brace alignment; prefer explicit braces always.",
                ),
                exerciseTitle = "Flatten Nested ATM Checks",
                exercisePrompt = "Rewrite the PIN check using a guard clause (`if (enteredPin != expectedPin) return ...`) so the inner `if-else` shifts one indent level left.",
                exerciseStarterCode = """
                    fun withdrawFlat(enteredPin: String, expectedPin: String, balance: Int, amount: Int): String {
                        // Add guard check for PIN first
                        return "TODO"
                    }

                    fun main() {
                        println(withdrawFlat("1234", "1234", 5000, 500))
                    }
                """,
                exerciseHint = "Put `if (enteredPin != expectedPin) return \"Declined: Incorrect PIN.\"` at the top.",
                exerciseSolution = """
                    fun withdrawFlat(enteredPin: String, expectedPin: String, balance: Int, amount: Int): String {
                        if (enteredPin != expectedPin) return "Declined: Incorrect PIN."
                        if (amount <= 0 || amount % 100 != 0) return "Declined: Invalid amount."
                        if (amount > balance) return "Declined: Insufficient balance."
                        return "Approved: Remaining ${'$'}{balance - amount}"
                    }

                    fun main() {
                        println(withdrawFlat("1234", "1234", 5000, 500))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Nested `if` enforces strict dependency order (auth before balance checks).",
                    "Flattening deep nesting with guard clauses makes validation code dramatically easier to audit.",
                ),
                references = listOf("Next Module: `when` Expression (`kt-level-03-module-08`)"),
                topics = listOf(
                    "Nested Conditionals" to "Layered dependent decision checks.",
                    "ATM Withdrawal Validation" to "PIN, denomination, daily limit, and balance verification.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `processAtmWithdrawal`, why must the PIN check happen *before* checking `accountBalance`?",
                        options = listOf(
                            "Kotlin requires Strings before Ints",
                            "To avoid revealing balance insufficiency to someone who entered the wrong PIN",
                            "To make the program slower",
                            "Modulo `%` only works inside nested blocks",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Security hygiene dictates rejecting unauthenticated users before evaluating or exposing account balance details.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints when `a = true` and `b = false`?",
                        codeSnippet = """
                            if (a) {
                                if (b) println("AB") else println("A-only")
                            } else {
                                println("Neither")
                            }
                        """,
                        options = listOf("AB", "A-only", "Neither", "AB\nNeither"),
                        correctIndices = setOf(1),
                        explanation = "Outer `a` is `true`, inner `b` is `false`, so inner `else` prints `A-only`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Guard clauses (`if (invalid) return ...`) can often eliminate deep nested `if` pyramids.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Handling failure cases immediately with early `return` flattens the remainder of the function.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "With `requestAmount = 250` in `processAtmWithdrawal`, which guard rejects it?",
                        options = listOf(
                            "Incorrect PIN",
                            "`requestAmount <= 0`",
                            "`requestAmount % 100 != 0`",
                            "Insufficient balance",
                        ),
                        correctIndices = setOf(2),
                        explanation = "`250 % 100` equals `50` (`!= 0`), triggering the denomination multiple check.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When `requestAmount = 0`, what should an ATM validator return?",
                        options = listOf("Approved: Dispensed 0", "Declined because amount must be > 0", "Ask for another PIN", "Crash"),
                        correctIndices = setOf(1),
                        explanation = "Zero or negative amounts are invalid withdrawal requests and must be rejected explicitly.",
                    ),
                ),
                previousLessonId = "kt-lesson-049",
                nextLessonId = "kt-lesson-051",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 7,
            title = "Nested if Conditions",
            description = "Structure dependent multi-stage checks with an ATM Withdrawal Validation program.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-03-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-051",
                moduleId = modId,
                orderIndex = 8,
                title = "when Expression & Menu-Based Calculator",
                shortDescription = "Replace verbose switch-case and long `else-if` chains with Kotlin's concise `when` expression.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Write value-matching `when (subject)` expressions with `else`.",
                    "Note that Kotlin `when` does NOT fall through between branches.",
                    "Build a Menu-Based Calculator supporting `+`, `-`, `*`, `/`, and division-by-zero protection.",
                ),
                introduction = "Kotlin replaces C/Java's error-prone `switch` statement (where forgetting `break;` causes accidental fall-through bugs) with the expressive, safe `when` construct.",
                theory = """
                    `when (x)` compares `x` against each branch sequentially from top to bottom and executes ONLY the first matching branch—no `break` keyword is needed.

                    Key Advantages over Java `switch`:
                    1. Zero accidental fall-through between cases.
                    2. Works directly as an expression returning a typed value.
                    3. Supports arbitrary expressions, Strings, Chars, enums, ranges, and `is` type checks.

                    Practical Program — Menu-Based Calculator:
                    Route menu choice (`1: Add`, `2: Subtract`, `3: Multiply`, `4: Divide`, `5: Modulo`) cleanly inside `when (choice)` with zero-divisor protection.
                """,
                definitions = listOf(
                    "when Expression" to "Kotlin's multi-branch pattern matcher replacing `switch` with automatic branch isolation.",
                    "Exhaustiveness" to "Providing branches (or `else`) covering every possible input value when `when` is used as an expression.",
                ),
                syntax = """
                    val result = when (choice) {
                        1 -> a + b
                        2 -> a - b
                        else -> 0.0
                    }
                """,
                syntaxSymbols = listOf(
                    "->" to "Separates branch condition/pattern from the branch body.",
                    "else" to "Default fallback branch required when `when` returns a value over open types (`Int`, `String`).",
                ),
                codeTitle = "Practical Program 9: Menu-Based Calculator",
                filePath = "src/main/kotlin/level03/MenuBasedCalculator.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun runCalculatorMenu(choice: Int, a: Double, b: Double): String {
                        return when (choice) {
                            1 -> "Add: ${'$'}a + ${'$'}b = ${'$'}{a + b}"
                            2 -> "Subtract: ${'$'}a - ${'$'}b = ${'$'}{a - b}"
                            3 -> "Multiply: ${'$'}a * ${'$'}b = ${'$'}{a * b}"
                            4 -> if (b == 0.0) {
                                "Error: Division by zero is undefined."
                            } else {
                                "Divide: ${'$'}a / ${'$'}b = ${'$'}{a / b}"
                            }
                            5 -> if (b == 0.0) {
                                "Error: Modulo by zero is undefined."
                            } else {
                                "Remainder: ${'$'}a % ${'$'}b = ${'$'}{a % b}"
                            }
                            else -> "Unknown menu option (${'$'}choice). Choose 1..5."
                        }
                    }

                    fun main() {
                        println("=== Kotlin Calculator Menu ===")
                        println(runCalculatorMenu(1, 12.0, 4.0))
                        println(runCalculatorMenu(3, 6.0, 7.0))
                        println(runCalculatorMenu(4, 10.0, 0.0))
                        println(runCalculatorMenu(4, 15.0, 3.0))
                        println(runCalculatorMenu(9, 1.0, 1.0))
                    }
                """,
                lineByLine = listOf(
                    "Line 2 enters `when (choice)` and returns whichever branch matches.",
                    "Lines 3–5 map menu numbers `1`, `2`, `3` cleanly without `break`.",
                    "Lines 6–15 guard against `b == 0.0` before executing division or modulo.",
                    "Line 16 catches invalid menu selections via `else`.",
                ),
                expectedOutput = """
                    === Kotlin Calculator Menu ===
                    Add: 12.0 + 4.0 = 16.0
                    Multiply: 6.0 * 7.0 = 42.0
                    Error: Division by zero is undefined.
                    Divide: 15.0 / 3.0 = 5.0
                    Unknown menu option (9). Choose 1..5.
                """,
                androidExample = """
                    // Routing navigation actions in Jetpack Compose:
                    val icon = when (tab) {
                        BottomNavTab.HOME -> Icons.Filled.Home
                        BottomNavTab.LANGUAGES -> Icons.Filled.Code
                        BottomNavTab.SEARCH -> Icons.Filled.Search
                        BottomNavTab.BOOKMARKS -> Icons.Filled.Bookmarks
                    }
                """,
                realWorldUseCase = "State machine transitions, navigation dispatch, HTTP status handlers, and CLI/UI menu routing.",
                commonMistakes = listOf(
                    "Omitting `else` on an open `Int` or `String` when returning a value from `when`.",
                    "Putting `break` inside a `when` branch (unnecessary and invalid unless exiting a surrounding loop).",
                ),
                debuggingGuide = listOf(
                    "If compiler says `'when' expression must be exhaustive`, add an `else -> ...` branch.",
                ),
                exerciseTitle = "HTTP Status Code Classifier",
                exercisePrompt = "Map `200 -> \"OK\"`, `404 -> \"Not Found\"`, `500 -> \"Server Error\"`, `else -> \"Other Status\"` using `when (code)`.",
                exerciseStarterCode = """
                    fun httpMessage(code: Int): String {
                        // Return message using when (code)
                        return ""
                    }

                    fun main() {
                        println(httpMessage(200))
                        println(httpMessage(404))
                    }
                """,
                exerciseHint = "Return `when (code) { 200 -> \"OK\"; ...; else -> \"Other Status\" }`.",
                exerciseSolution = """
                    fun httpMessage(code: Int): String = when (code) {
                        200 -> "OK"
                        404 -> "Not Found"
                        500 -> "Server Error"
                        else -> "Other Status"
                    }

                    fun main() {
                        println(httpMessage(200))
                        println(httpMessage(404))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`when` replaces `switch` safely with zero fall-through.",
                    "Always handle division/modulo by zero inside calculator branches and provide `else`.",
                ),
                references = listOf("Next Module: `when` with Multiple Conditions (`kt-level-03-module-09`)"),
                topics = listOf(
                    "when (subject)" to "Value matching without fall-through or `break`.",
                    "Menu-Based Calculator" to "Arithmetic menu dispatch with zero-divisor validation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Does Kotlin `when` automatically fall through to the next branch if `break` is omitted?",
                        options = listOf(
                            "Yes, just like C/Java switch",
                            "No, only the first matching branch executes",
                            "Only for `Int` subjects",
                            "Only if `else` is missing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin `when` branches never fall through implicitly; `break` is not needed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints for `runCalculatorMenu(4, 12.0, 0.0)`?",
                        options = listOf("Infinity", "0.0", "Error: Division by zero is undefined.", "ArithmeticException"),
                        correctIndices = setOf(2),
                        explanation = "The `b == 0.0` guard catches zero before dividing and prints the error message.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: When `when` is used to assign a `val` over an `Int` argument, an `else` branch is mandatory.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `Int` has billions of values, so the compiler requires `else` for exhaustiveness.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What causes a compile error in `val x = when (day) { 1 -> \"Mon\"; 2 -> \"Tue\" }`?",
                        options = listOf(
                            "Cannot return Strings from `when`",
                            "Missing `else` branch in an expression `when` over `Int`",
                            "Semicolons aren't allowed",
                            "Need `break` after `Mon`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Because `x` expects a value for every possible `Int`, `else` must be supplied.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which symbol connects a branch pattern to its action inside `when`?",
                        options = listOf("=>", ":", "->", "::"),
                        correctIndices = setOf(2),
                        explanation = "Kotlin `when` uses the arrow operator `->`.",
                    ),
                ),
                previousLessonId = "kt-lesson-050",
                nextLessonId = "kt-lesson-052",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 8,
            title = "when Expression",
            description = "Replace switch statements cleanly with `when` and build a Menu-Based Calculator.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
