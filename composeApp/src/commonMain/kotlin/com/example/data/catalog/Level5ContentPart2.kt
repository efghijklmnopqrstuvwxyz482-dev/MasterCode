package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level5ContentPart2 {

    fun buildModules10To17(): List<CourseModule> = listOf(
        module10(),
        module11(),
        module12(),
        module13(),
        module14(),
        module15(),
        module16(),
        module17(),
    )

    private fun module10(): CourseModule {
        val modId = "kt-level-05-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-083",
                moduleId = modId,
                orderIndex = 10,
                title = "Local Functions, Scope & Reusable Validators",
                shortDescription = "Encapsulate helper checks cleanly inside local functions and build Reusable Validation Functions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Declare local helper functions nested inside an enclosing function.",
                    "Access outer function parameters from a local function cleanly.",
                    "Build Reusable Validation Functions for email, password strength, and signup forms.",
                ),
                introduction = "When a helper routine makes sense ONLY inside one parent algorithm—or needs repeated access to the parent's local parameters without forwarding 5 arguments—Kotlin lets you declare functions right inside functions!",
                theory = """
                    A **local function** is declared inside the body of another function:
                    • Invisible outside its enclosing function (zero namespace clutter!).
                    • Can read variables and parameters of the outer function directly (lexical scoping).
                    • Useful for extracting repeated sub-checks inside a validator or graph traversal (`dfs`).

                    At the same time, domain rules reused across screens (like `isValidEmail`, `isStrongPassword`) belong as clean top-level/shared **Reusable Validation Functions**.
                """,
                definitions = listOf(
                    "Local Function" to "A function declared inside another function's scope, hidden from callers outside.",
                    "Lexical Scope" to "Visibility rules where inner blocks/functions can read outer variables.",
                ),
                syntax = """
                    fun validateSignup(email: String, password: String): List<String> {
                        val errors = mutableListOf<String>()
                        fun requireRule(condition: Boolean, message: String) {
                            if (!condition) errors.add(message)
                        }
                        requireRule(email.contains("@"), "Invalid email")
                        return errors
                    }
                """,
                syntaxSymbols = listOf(
                    "inner fun" to "Local function accessing outer `errors` directly.",
                ),
                codeTitle = "Practical Program: Reusable Validation Functions & Local Helper",
                filePath = "src/main/kotlin/level05/ReusableValidators.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun isValidEmail(email: String): Boolean {
                        val trimmed = email.trim()
                        val atIndex = trimmed.indexOf('@')
                        return atIndex > 0 && trimmed.indexOf('.', atIndex) > atIndex + 1 && !trimmed.contains(' ')
                    }

                    fun isStrongPassword(password: String): Boolean =
                        password.length >= 8 &&
                            password.any { it.isDigit() } &&
                            password.any { it.isUpperCase() }

                    fun validateRegistration(name: String, email: String, password: String): List<String> {
                        val issues = mutableListOf<String>()

                        // Local helper avoids repeating `if (!cond) issues.add(...)`
                        fun check(passed: Boolean, reason: String) {
                            if (!passed) issues.add(reason)
                        }

                        check(name.trim().length >= 2, "Name must be at least 2 characters")
                        check(isValidEmail(email), "Email format is invalid")
                        check(isStrongPassword(password), "Password needs 8+ chars, 1 digit, 1 uppercase")
                        return issues
                    }

                    fun main() {
                        val badIssues = validateRegistration("A", "bad-email", "weak")
                        println("Bad form issues (${'$'}{badIssues.size}): ${'$'}badIssues")

                        val goodIssues = validateRegistration("Riya", "riya@academy.dev", "Kotlin99")
                        println("Valid form issues (${'$'}{goodIssues.size}): ${'$'}goodIssues")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–10 define reusable top-level validators (`isValidEmail`, `isStrongPassword`).",
                    "Lines 15–18 declare local function `check(...)` capturing `issues` cleanly.",
                    "Lines 20–22 compose all domain checks into an ordered error list.",
                ),
                expectedOutput = """
                    Bad form issues (3): [Name must be at least 2 characters, Email format is invalid, Password needs 8+ chars, 1 digit, 1 uppercase]
                    Valid form issues (0): []
                """,
                androidExample = """
                    // In Android ViewModels, pure validation functions test instantly on the JVM without Context:
                    val isSubmitEnabled = isValidEmail(uiState.email) && isStrongPassword(uiState.password)
                """,
                realWorldUseCase = "Signup/login forms, checkout address validators, and multi-field API request validation.",
                commonMistakes = listOf(
                    "Defining a local function BEFORE the local variable it captures (Kotlin requires captured locals like `issues` to be declared above).",
                    "Trapping genuinely shared validators inside local scope where other screens cannot call them.",
                ),
                debuggingGuide = listOf(
                    "Return `List<String>` of all failed rules rather than returning on the first error so users can fix everything in one pass.",
                ),
                exerciseTitle = "Add a Reusable Age Validator",
                exercisePrompt = "Write `fun isEligibleAge(age: Int, minAge: Int = 18): Boolean = age in minAge..120` and verify `16` and `21`.",
                exerciseStarterCode = """
                    // Write isEligibleAge

                    fun main() {
                        println(isEligibleAge(16))
                        println(isEligibleAge(21))
                    }
                """,
                exerciseHint = "`fun isEligibleAge(age: Int, minAge: Int = 18): Boolean = age in minAge..120`.",
                exerciseSolution = """
                    fun isEligibleAge(age: Int, minAge: Int = 18): Boolean = age in minAge..120

                    fun main() {
                        println(isEligibleAge(16))
                        println(isEligibleAge(21))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Local functions reduce internal repetition without polluting package namespaces.",
                    "Share domain rules (`isValidEmail`, `isStrongPassword`) as reusable functions testable on the JVM.",
                ),
                references = listOf("Kotlin Docs: Local Functions"),
                topics = listOf(
                    "Local Functions" to "Encapsulating helper logic inside an enclosing function.",
                    "Reusable Validators" to "Composable boolean and error-list validation rules.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Where can a local function declared inside `validateRegistration(...)` be called?",
                        options = listOf(
                            "From any file in the module",
                            "Only inside `validateRegistration(...)` after its declaration",
                            "From `main()` directly",
                            "Only from subclasses",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Local functions are scoped strictly to their enclosing function.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A local function can directly access variables and parameters of its enclosing function.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Local functions capture outer lexical variables cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is putting `isValidEmail` ONLY as a local function inside `LoginScreen` bad design?",
                        options = listOf(
                            "Kotlin forbids local boolean functions",
                            "Other flows like `Signup` or `ProfileEdit` cannot reuse it without duplicating logic",
                            "Local functions are slower",
                            "Causes memory leak",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Cross-screen validators belong as shared top-level or utility functions.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `isStrongPassword(\"Kotlin99\")` return?",
                        options = listOf("true", "false", "null", "Compile error"),
                        correctIndices = setOf(0),
                        explanation = "Length is 8 (`>= 8`), contains digits (`9`), and contains uppercase (`K`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why return `List<String>` instead of stopping on the first error in `validateRegistration`?",
                        options = listOf(
                            "Faster CPU speed",
                            "Users receive all validation messages at once rather than playing whack-a-mole per submit",
                            "Mandatory in Kotlin",
                            "Prevents string allocation",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Collecting every failed rule gives complete UX feedback immediately.",
                    ),
                ),
                previousLessonId = "kt-lesson-082",
                nextLessonId = "kt-lesson-084",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 10,
            title = "Local Functions & Reusable Validators",
            description = "Lexical scope, local helper functions, and Reusable Validation Functions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-05-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-084",
                moduleId = modId,
                orderIndex = 11,
                title = "Top-Level Functions vs Member Functions",
                shortDescription = "Know when to write top-level package functions instead of Java-style `*Utils` wrapper classes.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Contrast Kotlin top-level functions against Java static `Utils` classes.",
                    "Organize top-level utilities safely with `internal` and `private` visibility.",
                    "Distinguish stateless top-level helpers from object-state member methods.",
                ),
                introduction = "Java forced developers to invent empty helper classes like `StringUtils` or `MathHelper` full of `static` methods. Kotlin lets functions live cleanly at file top-level inside a package!",
                theory = """
                    • **Top-Level Function**: Declared directly in a `.kt` file outside any `class`. Compiled cleanly to static methods on a `*Kt` JVM class automatically.
                    • **Member Function**: Declared inside a `class` or `object` because it operates on that object's properties/state.
                    • Use `private fun` for file-private helpers and `internal fun` for module-only helpers so public APIs stay focused.
                """,
                definitions = listOf(
                    "Top-Level Function" to "A function declared directly inside a file/package rather than wrapped inside a class.",
                    "Member Function" to "A function belonging to a class or object instance with access to `this` state.",
                ),
                syntax = """
                    package com.example.utils

                    fun clampPercent(value: Int): Int = value.coerceIn(0, 100)
                    private fun internalHelper() { /* visible only in this file */ }
                """,
                syntaxSymbols = listOf(
                    "private fun" to "Restricts top-level helper visibility strictly to the current `.kt` file.",
                ),
                codeTitle = "Stateless Top-Level Helpers vs Stateful Member Methods",
                filePath = "src/main/kotlin/level05/TopLevelVsMember.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    // Stateless top-level utility — no wrapper class needed!
                    fun slugifyTitle(raw: String): String =
                        raw.trim().lowercase().replace(Regex("[^a-z0-9]+"), "-").trim('-')

                    private fun formatLine(label: String, value: String): String = "  ${'$'}label -> ${'$'}value"

                    class CourseCounter(private var count: Int = 0) {
                        // Member function: operates on instance state `count`
                        fun incrementAndLabel(prefix: String): String {
                            count++
                            return formatLine(prefix, count.toString())
                        }
                    }

                    fun main() {
                        println("Slug: ${'$'}{slugifyTitle("Level 5: Functions & Lambdas!")}")
                        val counter = CourseCounter()
                        println(counter.incrementAndLabel("Completed"))
                        println(counter.incrementAndLabel("Completed"))
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–3 declare a stateless package-level helper `slugifyTitle` cleanly without any `StringUtils` class.",
                    "Line 5 marks `formatLine` `private`, visible only inside `TopLevelVsMember.kt`.",
                    "Lines 7–13 define member function `incrementAndLabel` because it reads and mutates `this.count`.",
                ),
                expectedOutput = """
                    Slug: level-5-functions-lambdas
                      Completed -> 1
                      Completed -> 2
                """,
                androidExample = """
                    // In this very CodeMaster Academy project, `QuizEvaluator.kt` & `Theme.kt` use clean top-level functions and object helpers instead of bloated Utility classes!
                """,
                realWorldUseCase = "Domain formatters, Compose helper components, extension-ready converters, and modular package utilities.",
                commonMistakes = listOf(
                    "Creating empty `class MathUtils { companion object { fun add(...) } }` from Java habit when top-level `fun` is simpler and faster.",
                    "Putting two public top-level functions with identical names and signatures in the same package across different files (causes redeclaration error).",
                ),
                debuggingGuide = listOf(
                    "If you hit `Conflicting overloads` between two helper files in the same package, mark internal implementation helpers `private` or rename unambiguously.",
                ),
                exerciseTitle = "Convert Static-Style Helper to Top-Level",
                exercisePrompt = "Write a clean top-level function `fun initialsOf(fullName: String): String` returning e.g. `\"CA\"` for `\"CodeMaster Academy\"`.",
                exerciseStarterCode = """
                    // Write top-level initialsOf

                    fun main() {
                        println(initialsOf("CodeMaster Academy"))
                    }
                """,
                exerciseHint = "Split by `' '`, filter non-empty words, take `.first().uppercaseChar()`, and join.",
                exerciseSolution = """
                    fun initialsOf(fullName: String): String =
                        fullName.trim().split(Regex("\\s+"))
                            .filter { it.isNotEmpty() }
                            .joinToString("") { it.first().uppercaseChar().toString() }

                    fun main() {
                        println(initialsOf("CodeMaster Academy"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Prefer Kotlin top-level functions for stateless helpers instead of empty `*Utils` classes.",
                    "Use `private` / `internal` modifiers to keep file/module namespaces tidy.",
                ),
                references = listOf("Kotlin Coding Conventions: Functions"),
                topics = listOf(
                    "Top-Level Functions" to "Clean package-level helpers without Java static wrappers.",
                    "Visibility Control" to "File-private helpers vs public APIs.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When should a function be a member of a `class` rather than a top-level function?",
                        options = listOf(
                            "Whenever it computes `a + b`",
                            "When it directly accesses or modifies an instance's state/properties",
                            "Always—Kotlin forbids top-level functions",
                            "Only for `Boolean` returns",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Stateless operations fit top-level/extension functions; stateful behavior belongs on classes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Marking a top-level function `private` limits its visibility to that `.kt` file.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. File-level `private` hides helpers from every other file in the package.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `slugifyTitle(\"  Kotlin 101! \")` return?",
                        options = listOf("Kotlin 101", "kotlin-101", "-kotlin-101-", "KOTLIN_101"),
                        correctIndices = setOf(1),
                        explanation = "Lowercases, replaces non-alphanumeric runs with `-`, and trims leading/trailing `-`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `FileA.kt` and `FileB.kt` in package `com.example` both declare `fun formatId(id: Int): String`?",
                        options = listOf(
                            "Kotlin merges them",
                            "Compile error: Redeclaration / Conflicting overloads in the same package",
                            "Runtime picks `FileA` randomly",
                            "Works if return values match",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Public top-level functions share the package namespace regardless of which file defines them.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why doesn't Kotlin need `public static` utility classes like Java's `Collections`?",
                        options = listOf(
                            "Kotlin runs without JVM",
                            "Kotlin supports top-level functions and extension functions directly inside packages",
                            "Classes cannot have functions in Kotlin",
                            "`object` fails on JVM",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Top-level functions provide clean static-like calls without boilerplate wrapper classes.",
                    ),
                ),
                previousLessonId = "kt-lesson-083",
                nextLessonId = "kt-lesson-085",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 11,
            title = "Top-Level vs Member Functions",
            description = "Stateless top-level helpers, visibility modifiers, and package hygiene.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-05-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-085",
                moduleId = modId,
                orderIndex = 12,
                title = "Recursion Basics & Recursive Factorial",
                shortDescription = "Understand base cases, recursive steps, call stack frames, and implement Recursive Factorial.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Identify the Base Case and Recursive Step in any recursive function.",
                    "Trace call stack expansion and unwinding step by step.",
                    "Implement Recursive Factorial and understand StackOverflowError risks.",
                ),
                introduction = "When a problem naturally divides into a smaller copy of itself (trees, folders, factorial `n * (n-1)!`), a function calling itself—**recursion**—expresses the math in just 2 lines.",
                theory = """
                    Every sound recursive function needs TWO parts:
                    1. **Base Case**: Condition that stops recursion immediately without another self-call (e.g., `if (n <= 1) return 1L`).
                    2. **Recursive Step**: Moves strictly closer to the base case (`n * factorialRec(n - 1)`).

                    Call Stack Trace for `factorialRec(4)`:
                    • `factorialRec(4)` waits for `4 * factorialRec(3)`
                    • `factorialRec(3)` waits for `3 * factorialRec(2)`
                    • `factorialRec(2)` waits for `2 * factorialRec(1)`
                    • `factorialRec(1)` returns `1L` (base case!)
                    • Unwinds: `2 * 1 = 2` -> `3 * 2 = 6` -> `4 * 6 = 24`.

                    Deep recursion (> ~10,000 frames) without `tailrec` overflows the JVM call stack (`StackOverflowError`).
                """,
                definitions = listOf(
                    "Base Case" to "The non-recursive terminal condition ending further recursive calls.",
                    "Call Stack Frame" to "Memory allocated per active function invocation holding parameters and return address.",
                ),
                syntax = """
                    fun factorialRec(n: Int): Long {
                        if (n <= 1) return 1L
                        return n * factorialRec(n - 1)
                    }
                """,
                syntaxSymbols = listOf(
                    "n - 1" to "Progresses argument strictly toward the base case (`<= 1`).",
                ),
                codeTitle = "Practical Program: Recursive Factorial & Call-Depth Trace",
                filePath = "src/main/kotlin/level05/RecursiveFactorial.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun factorialRecursive(n: Int, depth: Int = 0): Long {
                        require(n >= 0) { "Negative factorial undefined" }
                        val indent = "  ".repeat(depth)
                        println("${'$'}indent-> call factorial(${'$'}n)")
                        if (n <= 1) {
                            println("${'$'}indent<- base case returns 1")
                            return 1L
                        }
                        val sub = factorialRecursive(n - 1, depth + 1)
                        val result = n * sub
                        println("${'$'}indent<- factorial(${'$'}n) returns ${'$'}result")
                        return result
                    }

                    fun sumDownToOne(n: Int): Int =
                        if (n <= 0) 0 else n + sumDownToOne(n - 1)

                    fun main() {
                        val f5 = factorialRecursive(5)
                        println("Final 5! = ${'$'}f5")
                        println("Recursive sum 1..6 = ${'$'}{sumDownToOne(6)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 4–7 handle the base case `n <= 1` cleanly, stopping recursion.",
                    "Lines 9–10 defer multiplication until `factorialRecursive(n - 1)` unwinds back.",
                    "Lines 15–16 show a single-expression recursive function (explicit `: Int` required!).",
                ),
                expectedOutput = """
                    -> call factorial(5)
                      -> call factorial(4)
                        -> call factorial(3)
                          -> call factorial(2)
                            -> call factorial(1)
                            <- base case returns 1
                          <- factorial(2) returns 2
                        <- factorial(3) returns 6
                      <- factorial(4) returns 24
                    <- factorial(5) returns 120
                    Final 5! = 120
                    Recursive sum 1..6 = 21
                """,
                androidExample = null,
                realWorldUseCase = "Nested JSON/UI view tree traversal, file-system directory walking, and divide-and-conquer sorting.",
                commonMistakes = listOf(
                    "Omitting or miswriting the base case (`if (n == 0)` called with negative `n = -1`), causing infinite recursion -> `StackOverflowError`.",
                    "Using naive double recursion `fib(n-1) + fib(n-2)` for `n = 45` (O(2^n) exponential explosion!).",
                ),
                debuggingGuide = listOf(
                    "Ensure every recursive call strictly shrinks toward the base case AND reject invalid negative inputs upfront with `require`.",
                ),
                exerciseTitle = "Recursive Power Function",
                exercisePrompt = "Write `fun powerRec(base: Long, exp: Int): Long` with base case `exp <= 0 -> 1L`.",
                exerciseStarterCode = """
                    fun powerRec(base: Long, exp: Int): Long {
                        // Base case + recursive step
                        return 1L
                    }

                    fun main() {
                        println(powerRec(3L, 4))
                    }
                """,
                exerciseHint = "`if (exp <= 0) 1L else base * powerRec(base, exp - 1)`.",
                exerciseSolution = """
                    fun powerRec(base: Long, exp: Int): Long =
                        if (exp <= 0) 1L else base * powerRec(base, exp - 1)

                    fun main() {
                        println(powerRec(3L, 4))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Recursion requires a reachable Base Case and strict progression toward it.",
                    "Deep linear recursion should use loops or `tailrec` (next module) to prevent `StackOverflowError`.",
                ),
                references = listOf("Kotlin Docs: Recursive Functions"),
                topics = listOf(
                    "Base Case & Recursive Step" to "Anatomy of self-calling functions.",
                    "Recursive Factorial" to "Tracing stack expansion and return unwinding.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if a recursive function lacks a reachable base case?",
                        options = listOf(
                            "Returns `0` automatically",
                            "Fills the call stack until `StackOverflowError` crashes the thread",
                            "Automatically converts to a `for` loop",
                            "Returns `Unit`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Every unreturned call pushes a new stack frame until stack memory exhausts.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How many total calls to `factorialRecursive` execute for `factorialRecursive(4)`?",
                        options = listOf("3", "4", "5", "8"),
                        correctIndices = setOf(1),
                        explanation = "Calls run for `n = 4, 3, 2, 1` (4 calls total).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `n * factorial(n - 1)`, multiplication happens BEFORE the recursive call runs.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `factorial(n - 1)` must evaluate and return first before multiplying by `n`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What breaks in `fun badFact(n: Int): Long = if (n == 0) 1L else n * badFact(n - 1)` if called with `-3`?",
                        options = listOf(
                            "Returns 1",
                            "Calls `-4, -5, -6...` endlessly and throws `StackOverflowError`",
                            "Returns 0",
                            "Compiler stops it",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`-3` skips `== 0`, recursing downward forever. Use `n <= 1` + `require(n >= 0)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which problem is naturally cleaner with recursion than simple flat loops?",
                        options = listOf(
                            "Adding `1..100`",
                            "Walking nested directory folders of unknown depth",
                            "Printing a 1D array",
                            "Multiplying two integers",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Arbitrarily nested trees and folder hierarchies match recursion naturally.",
                    ),
                ),
                previousLessonId = "kt-lesson-084",
                nextLessonId = "kt-lesson-086",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 12,
            title = "Recursion & Recursive Factorial",
            description = "Base cases, call stack unwinding, and Recursive Factorial.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-05-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-086",
                moduleId = modId,
                orderIndex = 13,
                title = "Tail Recursion (tailrec) Optimization",
                shortDescription = "Use `tailrec` so the Kotlin compiler rewrites recursive algorithms into stack-safe loops.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Identify what makes a recursive call in true tail position.",
                    "Convert non-tail recursion (`n * fact(n - 1)`) using an accumulator parameter.",
                    "Apply `tailrec` to prevent `StackOverflowError` on 100,000+ steps.",
                ),
                introduction = "Standard recursion (`n * factorial(n - 1)`) cannot finish multiplying until the child returns, keeping all stack frames alive. Adding an accumulator lets `tailrec` compile recursion into an ultra-fast `while` loop!",
                theory = """
                    A recursive call is in **tail position** ONLY when it is the **very last operation** performed—nothing waits to multiply, add, or wrap its result!
                    • NOT tail recursive: `return n * fact(n - 1)` (multiplication happens *after* call!)
                    • **Tail recursive**: `tailrec fun factTail(n: Int, acc: Long = 1L): Long = if (n <= 1) acc else factTail(n - 1, n * acc)`

                    When marked `tailrec`, the Kotlin compiler emits bytecode equivalent to an O(1)-stack `while` loop, preventing `StackOverflowError`!
                """,
                definitions = listOf(
                    "Tail Position" to "When a recursive call's return value is immediately returned untouched without pending arithmetic or wrapper calls.",
                    "tailrec" to "Kotlin modifier instructing the compiler to optimize tail-recursive functions into iterative bytecode.",
                ),
                syntax = """
                    tailrec fun sumTail(n: Long, acc: Long = 0L): Long =
                        if (n <= 0) acc else sumTail(n - 1, acc + n)
                """,
                syntaxSymbols = listOf(
                    "tailrec" to "Eliminates call-stack growth when the self-call is the final operation.",
                ),
                codeTitle = "Stack-Safe Tail-Recursive Factorial & Deep Summation",
                filePath = "src/main/kotlin/level05/TailRecOptimization.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    tailrec fun factorialTail(n: Int, accumulator: Long = 1L): Long {
                        if (n <= 1) return accumulator
                        return factorialTail(n - 1, accumulator * n)
                    }

                    tailrec fun sumUpTo(n: Long, acc: Long = 0L): Long =
                        if (n <= 0L) acc else sumUpTo(n - 1L, acc + n)

                    tailrec fun gcd(a: Int, b: Int): Int =
                        if (b == 0) a else gcd(b, a % b)

                    fun main() {
                        println("10! (tailrec) = ${'$'}{factorialTail(10)}")
                        // 100,000 depth would crash regular recursion, runs instantly with tailrec:
                        println("Sum 1..100000 = ${'$'}{sumUpTo(100_000L)}")
                        println("GCD(48, 18) = ${'$'}{gcd(48, 18)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 pass the running product forward in `accumulator`, making `factorialTail(...)` the final action.",
                    "Lines 6–7 safely compute depth 100,000 in constant stack space.",
                    "Lines 9–10 express Euclid's GCD natively in tail position.",
                ),
                expectedOutput = """
                    10! (tailrec) = 3628800
                    Sum 1..100000 = 5000050000
                    GCD(48, 18) = 6
                """,
                androidExample = null,
                realWorldUseCase = "Binary search, Euclid GCD, immutable state-machine interpreters, and deep pagination traversals.",
                commonMistakes = listOf(
                    "Adding `tailrec` to `n * fact(n - 1)`—compiler warns `A function is marked as tail-recursive but no tail calls are found` and does NOT optimize!",
                    "Using `tailrec` inside `try-catch` (Kotlin disallows tail-call optimization inside `try/catch/finally` blocks).",
                ),
                debuggingGuide = listOf(
                    "Always watch for compiler warnings on `tailrec`: any leftover operation (`+ 1`, `* n`, `!!`) after the recursive call breaks tail position.",
                ),
                exerciseTitle = "Convert to tailrec Fibonacci",
                exercisePrompt = "Write `tailrec fun fibTail(n: Int, a: Long = 0L, b: Long = 1L): Long` returning the `n`-th Fibonacci number.",
                exerciseStarterCode = """
                    tailrec fun fibTail(n: Int, a: Long = 0L, b: Long = 1L): Long {
                        // Base case n == 0 -> a; else recurse
                        return 0L
                    }

                    fun main() {
                        println(fibTail(10))
                    }
                """,
                exerciseHint = "`if (n <= 0) a else fibTail(n - 1, b, a + b)`.",
                exerciseSolution = """
                    tailrec fun fibTail(n: Int, a: Long = 0L, b: Long = 1L): Long =
                        if (n <= 0) a else fibTail(n - 1, b, a + b)

                    fun main() {
                        println(fibTail(10))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`tailrec` turns tail-position recursion into a stackless loop at compile time.",
                    "Move pending math (`n * ...`) into an accumulator parameter to put the self-call last.",
                ),
                references = listOf("Kotlin Docs: Tail Recursive Functions"),
                topics = listOf(
                    "Tail Position" to "Why post-call arithmetic disables optimization.",
                    "Accumulator Pattern" to "Enabling constant-stack `tailrec` execution.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which function has a true tail-recursive call?",
                        options = listOf(
                            "fun f(n: Int): Int = if (n == 0) 1 else n * f(n - 1)",
                            "fun f(n: Int): Int = if (n == 0) 0 else 1 + f(n - 1)",
                            "tailrec fun f(n: Int, acc: Int = 1): Int = if (n <= 1) acc else f(n - 1, acc * n)",
                            "fun f(n: Int): Int = f(n - 1) + f(n - 2)",
                        ),
                        correctIndices = setOf(2),
                        explanation = "`f(n - 1, acc * n)` is returned directly with no pending work afterward.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `tailrec` compiles eligible tail recursion into loop-equivalent bytecode so stack depth stays O(1).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. This prevents `StackOverflowError` even at 100,000+ iterations.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does the Kotlin compiler warn on `tailrec fun f(n: Int): Int = if (n <= 1) 1 else n * f(n - 1)`?",
                        options = listOf(
                            "`tailrec` only works on `String`",
                            "The multiplication `n * ...` happens AFTER `f(n - 1)` returns, so the call is NOT in tail position",
                            "`1` must be `1L`",
                            "`if` cannot be single-expression",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Pending work (`n *`) prevents tail-call elimination.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `gcd(48, 18)` evaluate to?",
                        options = listOf("18", "12", "6", "3"),
                        correctIndices = setOf(2),
                        explanation = "`gcd(48, 18) -> gcd(18, 12) -> gcd(12, 6) -> gcd(6, 0) -> 6`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What role does `accumulator` play in `tailrec` functions?",
                        options = listOf(
                            "Logs output",
                            "Carries partial computed state forward into each call so nothing needs to happen on stack unwind",
                            "Allocates arrays",
                            "Enables multithreading",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Carrying partial results forward removes the need to remember earlier stack frames.",
                    ),
                ),
                previousLessonId = "kt-lesson-085",
                nextLessonId = "kt-lesson-087",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 13,
            title = "Tail Recursion (tailrec)",
            description = "Tail-position eligibility, accumulators, and stack-safe recursion.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-05-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-087",
                moduleId = modId,
                orderIndex = 14,
                title = "Function Types Explained (() -> Unit to (String) -> Boolean)",
                shortDescription = "Read and write Kotlin function type signatures fluently: `() -> Unit`, `() -> String`, `(Int) -> Int`, `(Int, Int) -> Int`, `(String) -> Boolean`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Read every function type signature `(InputTypes) -> OutputType` effortlessly.",
                    "Store functions/lambdas inside variables and invoke them with `()` or `.invoke()`.",
                    "Contrast `() -> Unit`, `() -> String`, `(Int) -> Int`, `(Int, Int) -> Int`, and `(String) -> Boolean`.",
                ),
                introduction = "In Kotlin, functions are first-class citizens—just like an `Int` or `String`, a function itself has a type, can be stored in a `val`, passed into another function, or returned from a function!",
                theory = """
                    Every function type has the exact anatomy `(ParamTypes) -> ReturnType`:
                    1. `() -> Unit`: Takes 0 arguments, performs an action, returns `Unit` (classic click listener!).
                    2. `() -> String`: Takes 0 arguments, supplies a `String` (lazy title/UUID supplier).
                    3. `(Int) -> Int`: Takes 1 `Int`, returns 1 `Int` (e.g., `square`, `double`).
                    4. `(Int, Int) -> Int`: Takes 2 `Int`s, returns 1 `Int` (binary arithmetic operations `+`, `-`, `*`).
                    5. `(String) -> Boolean`: Takes a `String`, tests a predicate and returns `Boolean` (validators!).

                    Nullable function type: `((Int) -> Unit)?` (parentheses required around the whole signature!) invoked safely via `callback?.invoke(5)`.
                """,
                definitions = listOf(
                    "Function Type" to "A first-class type signature describing parameters and return type, e.g. `(Int, Int) -> Int`.",
                    "Predicate Type" to "A function type returning `Boolean`, such as `(String) -> Boolean`.",
                ),
                syntax = """
                    val onClick: () -> Unit = { println("Clicked!") }
                    val getGreeting: () -> String = { "Hello Kotlin" }
                    val doubleIt: (Int) -> Int = { x -> x * 2 }
                    val add: (Int, Int) -> Int = { a, b -> a + b }
                    val isNonBlank: (String) -> Boolean = { text -> text.isNotBlank() }
                """,
                syntaxSymbols = listOf(
                    "->" to "Separates parameter types on the left from return type on the right.",
                    "((...) -> R)?" to "Nullable function type; invoke via `fn?.invoke(...)`.",
                ),
                codeTitle = "Storing & Invoking All 5 Core Function Types",
                filePath = "src/main/kotlin/level05/FunctionTypesMastery.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        // 1. () -> Unit : Action with no inputs or meaningful output
                        val notifyReady: () -> Unit = { println("[Action] Engine ready!") }

                        // 2. () -> String : Zero-arg producer / supplier
                        val provideVersionTag: () -> String = { "CodeMaster-v3.0" }

                        // 3. (Int) -> Int : Single-input unary transformation
                        val square: (Int) -> Int = { n -> n * n }

                        // 4. (Int, Int) -> Int : Two-input binary operation
                        val multiply: (Int, Int) -> Int = { a, b -> a * b }

                        // 5. (String) -> Boolean : String predicate / validator
                        val isCourseCodeValid: (String) -> Boolean = { code ->
                            code.startsWith("KT-") && code.length >= 6
                        }

                        // Optional nullable callback:
                        val onFinish: ((String) -> Unit)? = { msg -> println("Callback: ${'$'}msg") }

                        notifyReady()
                        println("Supplier: ${'$'}{provideVersionTag()}")
                        println("square(7) = ${'$'}{square(7)}")
                        println("multiply(6, 9) = ${'$'}{multiply(6, 9)}")
                        println("Valid 'KT-101'? ${'$'}{isCourseCodeValid("KT-101")}")
                        onFinish?.invoke("Done")
                    }
                """,
                lineByLine = listOf(
                    "Line 3 stores a zero-arg `Unit` action.",
                    "Line 6 stores a zero-arg `String` supplier.",
                    "Line 9 stores a unary `(Int) -> Int` math transformer.",
                    "Line 12 stores a binary `(Int, Int) -> Int` combiner.",
                    "Lines 15–17 store a `(String) -> Boolean` validation predicate.",
                    "Line 20 demonstrates safe invocation `onFinish?.invoke(...)` on a nullable function type.",
                ),
                expectedOutput = """
                    [Action] Engine ready!
                    Supplier: CodeMaster-v3.0
                    square(7) = 49
                    multiply(6, 9) = 54
                    Valid 'KT-101'? true
                    Callback: Done
                """,
                androidExample = """
                    // Real Android Compose parameter types:
                    // onClick: () -> Unit
                    // onQueryChange: (String) -> Unit
                    // validator: (String) -> Boolean
                """,
                realWorldUseCase = "UI click listeners, form validation strategies, dependency factories, and arithmetic dispatch maps.",
                commonMistakes = listOf(
                    "Writing `() -> Int?` (returns nullable Int) when you meant `(() -> Int)?` (nullable function itself!).",
                    "Omitting parentheses around input types (`Int -> Int` does NOT compile; must be `(Int) -> Int`).",
                ),
                debuggingGuide = listOf(
                    "Read function types aloud left-to-right: `(String) -> Boolean` = 'takes a String, returns a Boolean'.",
                ),
                exerciseTitle = "Declare a Binary Difference Function Variable",
                exercisePrompt = "Declare `val subtractOp: (Int, Int) -> Int` and `val isAdultName: (String) -> Boolean` (true if length >= 3) and invoke both.",
                exerciseStarterCode = """
                    fun main() {
                        // Declare subtractOp and isAdultName
                    }
                """,
                exerciseHint = "`val subtractOp: (Int, Int) -> Int = { a, b -> a - b }`.",
                exerciseSolution = """
                    fun main() {
                        val subtractOp: (Int, Int) -> Int = { a, b -> a - b }
                        val isAdultName: (String) -> Boolean = { s -> s.trim().length >= 3 }
                        println(subtractOp(20, 7))
                        println(isAdultName("Ananya"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Function types always wrap parameter types in `(...) -> ReturnType`.",
                    "Know the 5 everyday signatures: `() -> Unit`, `() -> String`, `(Int) -> Int`, `(Int, Int) -> Int`, `(String) -> Boolean`.",
                ),
                references = listOf("Kotlin Docs: Function Types"),
                topics = listOf(
                    "Function Type Anatomy" to "Reading and declaring `(Params) -> Return`.",
                    "Five Core Function Signatures" to "Actions, suppliers, transforms, binary ops, and predicates.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which function type describes a validator taking a `String` and returning `true`/`false`?",
                        options = listOf("() -> String", "(Boolean) -> String", "(String) -> Boolean", "String -> Unit"),
                        correctIndices = setOf(2),
                        explanation = "Input `String` goes on the left, `Boolean` return type on the right.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `() -> Unit` represent?",
                        options = listOf(
                            "Takes a `Unit` and returns nothing",
                            "Takes zero parameters and performs an action returning `Unit`",
                            "Takes any number of parameters",
                            "Invalid syntax",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`()` = 0 parameters; `-> Unit` = returns `Unit` (ideal for callbacks like `onClick`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `val f: Int -> Int = { it + 1 }` fail to compile?",
                        options = listOf(
                            "`it` is forbidden",
                            "Parameter types MUST always be wrapped in parentheses: `(Int) -> Int`",
                            "`Int` cannot be returned",
                            "Missing `fun`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Even single-parameter function types require parentheses around parameter types.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What is the difference between `() -> String?` and `(() -> String)?`?",
                        options = listOf(
                            "Identical types",
                            "First is a non-null function returning nullable `String?`; second is a nullable function reference returning non-null `String`",
                            "Second never compiles",
                            "First requires `invoke`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Outer parentheses wrap the entire function type before `?` makes the function variable itself nullable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "If `val op: (Int, Int) -> Int = { x, y -> x * 2 + y }`, what does `op(5, 3)` return?",
                        options = listOf("8", "13", "11", "16"),
                        correctIndices = setOf(1),
                        explanation = "`5 * 2 + 3 = 13`.",
                    ),
                ),
                previousLessonId = "kt-lesson-086",
                nextLessonId = "kt-lesson-088",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 14,
            title = "Function Types Mastery",
            description = "Mastering `() -> Unit`, `() -> String`, `(Int) -> Int`, `(Int, Int) -> Int`, and `(String) -> Boolean`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-05-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-088",
                moduleId = modId,
                orderIndex = 15,
                title = "Lambda Expressions, Syntax & Implicit it",
                shortDescription = "Write crisp anonymous lambda literals, understand last-expression return rules, and use `it` responsibly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Write full lambda expressions `{ params -> body }`.",
                    "Know when Kotlin supplies the implicit parameter `it` and when explicit names are clearer.",
                    "Understand why the last expression inside a lambda is its return value (never bare `return`!).",
                ),
                introduction = "A **lambda expression** is simply an anonymous function literal wrapped in `{ ... }`. Instead of declaring named functions for every tiny one-off rule, lambdas let you express behavior inline.",
                theory = """
                    Full lambda syntax: `{ param1: Type, param2: Type -> body }`
                    Rules:
                    1. Curly braces `{ }` ALWAYS surround a lambda.
                    2. Parameter types are optional when Kotlin infers them from context: `val add: (Int, Int) -> Int = { a, b -> a + b }`.
                    3. Single-parameter lambdas with inferred type automatically name that parameter **`it`** (`list.filter { it > 10 }`).
                    4. Unused parameters should be named **`_`** (`map.forEach { _, value -> println(value) }`).
                    5. The **last expression** in the lambda is its return value—NEVER write bare `return` inside a lambda unless you mean to exit the enclosing function!
                """,
                definitions = listOf(
                    "Lambda Expression" to "An unnamed function value written inline between `{ }` braces.",
                    "Implicit `it`" to "Auto-generated parameter name for single-argument lambdas whose parameter list is omitted.",
                ),
                syntax = """
                    val triple: (Int) -> Int = { it * 3 }
                    val greet: (String, Int) -> String = { name, level ->
                        "Hi ${'$'}name, welcome to Level ${'$'}level"
                    }
                """,
                syntaxSymbols = listOf(
                    "->" to "Separates lambda parameter names from lambda body statements.",
                    "it" to "Implicit single parameter name when only 1 parameter exists.",
                    "_" to "Destructuring/lambda placeholder ignoring an unused parameter.",
                ),
                codeTitle = "Lambda Syntax, Implicit it, Multi-Line Return & Unused _",
                filePath = "src/main/kotlin/level05/LambdaSyntaxDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        // Implicit `it` on single-arg lambda:
                        val isLongWord: (String) -> Boolean = { it.length >= 6 }

                        // Explicit name improves clarity in multi-line lambdas:
                        val formatPassStatus: (Int) -> String = { score ->
                            val status = if (score >= 70) "PASS" else "RETRY"
                            "Score=${'$'}score -> ${'$'}status" // last expression is returned!
                        }

                        // Unused parameter replaced with `_`:
                        val keepSecondOnly: (Int, Int) -> Int = { _, second -> second * 10 }

                        println("Kotlin >=6? ${'$'}{isLongWord("Kotlin")}")
                        println(formatPassStatus(82))
                        println("Second * 10 = ${'$'}{keepSecondOnly(999, 4)}")
                    }
                """,
                lineByLine = listOf(
                    "Line 3 uses `it` because `(String) -> Boolean` fixes the single parameter type.",
                    "Lines 6–9 name `score` explicitly and return the final string expression without `return`.",
                    "Line 12 ignores the first `Int` cleanly with `_`.",
                ),
                expectedOutput = """
                    Kotlin >=6? true
                    Score=82 -> PASS
                    Second * 10 = 40
                """,
                androidExample = null,
                realWorldUseCase = "Compose modifiers (`clickable { ... }`), RecyclerView/LazyColumn item keys, and stream predicates.",
                commonMistakes = listOf(
                    "Writing `{ x -> x + 1 }` inside `val f = { it + 1 }` without specifying the parameter type—compiler cannot infer `it`'s type out of thin air!",
                    "Overusing nested `it` across chained lambdas (`items.filter { it.modules.any { it.isActive } }`), hiding which `it` refers to what.",
                ),
                debuggingGuide = listOf(
                    "Whenever a lambda spans > 1 line or nests inside another lambda, replace `it` with explicit descriptive names (`lesson -> ...`, `module -> ...`).",
                ),
                exerciseTitle = "Write a Multi-Line Discount Lambda",
                exercisePrompt = "Declare `val netPrice: (Double, Double) -> Double` that subtracts `discount` and clamps to `>= 0.0`.",
                exerciseStarterCode = """
                    fun main() {
                        // Declare netPrice: (Double, Double) -> Double
                    }
                """,
                exerciseHint = "`{ price, discount -> (price - discount).coerceAtLeast(0.0) }`.",
                exerciseSolution = """
                    fun main() {
                        val netPrice: (Double, Double) -> Double = { price, discount ->
                            (price - discount).coerceAtLeast(0.0)
                        }
                        println(netPrice(250.0, 40.0))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Lambdas return their last expression automatically.",
                    "Use `it` only for short, flat single-parameter lambdas; name parameters explicitly in multi-line or nested lambdas.",
                ),
                references = listOf("Kotlin Docs: Lambda Expressions"),
                topics = listOf(
                    "Lambda Literals" to "Braces, parameter arrow `->`, and implicit last-expression returns.",
                    "Implicit `it` & `_`" to "Readable single-parameter shorthand and unused parameter placeholders.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What determines the return value of a lambda `{ a: Int, b: Int -> val s = a + b; s * 2 }`?",
                        options = listOf(
                            "It returns `Unit` unless `return` is added",
                            "The last expression (`s * 2`) is automatically its return value",
                            "The first statement `val s = a + b`",
                            "Compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "The final expression in a lambda block becomes its return value.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `val f = { it * 2 }` fail to compile?",
                        options = listOf(
                            "`it` is reserved",
                            "There is no target function type (`(Int) -> Int`) from which Kotlin can infer what type `it` has",
                            "`*` doesn't work in lambdas",
                            "Must use `fun`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Type inference needs either explicit parameter type `{ x: Int -> x * 2 }` or variable type `: (Int) -> Int`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Using `_` for an unused lambda parameter prevents compiler unused-parameter clutter and improves clarity.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `_` signals intentionally ignored parameters.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `keepSecondOnly(999, 4)` output?",
                        options = listOf("9990", "40", "999", "4"),
                        correctIndices = setOf(1),
                        explanation = "First parameter `_` is ignored; `4 * 10 = 40`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When should you avoid `it` and give the parameter a real name?",
                        options = listOf(
                            "In single-line `nums.filter { it > 0 }`",
                            "In nested or multi-line lambdas where `it` obscures what object is being processed",
                            "Whenever returning `Boolean`",
                            "Always",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Nested `it` values are hard to read; explicit names like `module ->` keep intent obvious.",
                    ),
                ),
                previousLessonId = "kt-lesson-087",
                nextLessonId = "kt-lesson-089",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 15,
            title = "Lambda Syntax & Implicit it",
            description = "Anonymous function literals, last-expression returns, `it`, and `_`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module16(): CourseModule {
        val modId = "kt-level-05-module-16"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-089",
                moduleId = modId,
                orderIndex = 16,
                title = "Closures & Variable Capturing",
                shortDescription = "Understand how lambdas capture—and even mutate—outer `var` variables safely.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Explain what a closure is in Kotlin.",
                    "Know that Kotlin lambdas can both read outer `val` AND mutate outer `var` variables (unlike Java!).",
                    "Avoid subtle bugs when capturing mutable state across delayed callbacks.",
                ),
                introduction = "When a lambda references a variable declared outside its own `{ ... }` braces, it doesn't merely copy a number—it forms a **closure** capturing that variable's environment!",
                theory = """
                    A **closure** is a lambda paired with references to non-local variables from its enclosing scope.
                    • In Java, lambdas can only capture `final` / effectively-final variables.
                    • In **Kotlin**, a lambda CAN read `val` AND mutate outer `var` variables directly (the Kotlin compiler wraps captured `var`s in a `Ref` wrapper automatically).
                    • **Caution**: Capturing a changing loop `var` in a stored async callback can surprise you—copy into a `val snapshot = loopVar` if the lambda runs later!
                """,
                definitions = listOf(
                    "Closure" to "A function/lambda that remembers and accesses variables from the scope where it was created.",
                ),
                syntax = """
                    var clickCount = 0
                    val recordClick: () -> Int = {
                        clickCount++
                        clickCount
                    }
                """,
                syntaxSymbols = listOf(
                    "clickCount++" to "Outer `var` mutated inside a Kotlin closure.",
                ),
                codeTitle = "Stateful Counter Closure & Safe Loop Snapshot",
                filePath = "src/main/kotlin/level05/ClosuresDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun createMultiplier(factor: Int): (Int) -> Int {
                        // Returned lambda closes over `factor` even after createMultiplier returns!
                        return { value -> value * factor }
                    }

                    fun main() {
                        val timesThree = createMultiplier(3)
                        println("timesThree(8) = ${'$'}{timesThree(8)}")

                        var totalProcessed = 0
                        val items = listOf(10, 20, 30)
                        items.forEach { amount ->
                            totalProcessed += amount
                        }
                        println("Closure accumulated total = ${'$'}totalProcessed")

                        // Safe snapshot in delayed callbacks:
                        val actions = mutableListOf<() -> String>()
                        for (step in 1..3) {
                            val stepCopy = step
                            actions.add { "Executed step #${'$'}stepCopy" }
                        }
                        actions.forEach { println(it()) }
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 create a factory function whose returned lambda keeps `factor = 3` alive after `createMultiplier` exits.",
                    "Lines 10–15 mutate an outer `var totalProcessed` directly inside `forEach`.",
                    "Lines 18–23 preserve each loop step cleanly into a stored callback list.",
                ),
                expectedOutput = """
                    timesThree(8) = 24
                    Closure accumulated total = 60
                    Executed step #1
                    Executed step #2
                    Executed step #3
                """,
                androidExample = """
                    // In Jetpack Compose `remember { mutableStateOf(0) }`, button `onClick = { count++ }` is a closure over state!
                """,
                realWorldUseCase = "Event counters, parameterized factory functions, Compose `onClick` state closures, and UI animations.",
                commonMistakes = listOf(
                    "Accidentally capturing a mutable `var i` outside a `for` loop inside stored callbacks, causing every callback to observe the final loop value.",
                    "Mutating shared `var` inside concurrent background threads without synchronization.",
                ),
                debuggingGuide = listOf(
                    "In Kotlin, `for (step in 1..3)` binds a fresh `val step` per iteration automatically—unlike `var i = 0; while (i < 3)` where `val snapshot = i` is needed!",
                ),
                exerciseTitle = "Stateful Step Counter Closure",
                exercisePrompt = "Write `fun makeCounter(start: Int = 0): () -> Int` returning a closure that increments and returns a `var current = start` on each call.",
                exerciseStarterCode = """
                    fun makeCounter(start: Int = 0): () -> Int {
                        var current = start
                        // Return closure incrementing and returning current
                        return { 0 }
                    }

                    fun main() {
                        val nextId = makeCounter(100)
                        println(nextId())
                        println(nextId())
                    }
                """,
                exerciseHint = "`return { ++current }`.",
                exerciseSolution = """
                    fun makeCounter(start: Int = 0): () -> Int {
                        var current = start
                        return { ++current }
                    }

                    fun main() {
                        val nextId = makeCounter(100)
                        println(nextId())
                        println(nextId())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin closures can read `val` and mutate outer `var` variables seamlessly.",
                    "Snapshot mutable `var`s into `val` before storing delayed callbacks.",
                ),
                references = listOf("Kotlin Docs: Closures"),
                topics = listOf(
                    "Lexical Closures" to "Capturing variables beyond the factory function's lifetime.",
                    "Mutable Capture Safety" to "Kotlin vs Java rules and snapshot hygiene.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Unlike Java lambdas, Kotlin lambdas can modify non-final `var` variables from their enclosing scope.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Kotlin boxes captured mutable variables automatically behind the scenes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "If `val fn = createMultiplier(5)`, what does `fn(4)` return even though `createMultiplier` already returned?",
                        options = listOf("Compile error", "Null", "20", "9"),
                        correctIndices = setOf(2),
                        explanation = "The returned closure retains `factor = 5` and returns `4 * 5 = 20`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if two closures are created by separate calls `val c1 = makeCounter(0)` and `val c2 = makeCounter(0)`?",
                        options = listOf(
                            "They share the same `current` variable",
                            "Each call creates its own independent `current` state",
                            "Compile error",
                            "`c2` resets `c1`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Each invocation of `makeCounter` allocates a fresh closure scope.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why snapshot `var i` into `val captured = i` before adding a delayed callback inside a `while` loop?",
                        options = listOf(
                            "Faster execution",
                            "Prevents every callback from reading the post-loop final value of `i`",
                            "Required for `Int` types",
                            "Saves RAM",
                        ),
                        correctIndices = setOf(1),
                        explanation = "A `val` snapshot freezes the value for that specific pass.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What risk arises when two background threads both run a closure mutating `var sharedCounter = 0` without synchronization?",
                        options = listOf(
                            "None—closures are automatically atomic",
                            "Race condition / lost increments on `sharedCounter`",
                            "Kotlin won't compile it",
                            "`sharedCounter` becomes immutable",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Plain `var` mutation across threads requires synchronization (`AtomicInteger` or single-thread confinement).",
                    ),
                ),
                previousLessonId = "kt-lesson-088",
                nextLessonId = "kt-lesson-090",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 16,
            title = "Closures & Variable Capturing",
            description = "Capturing `val`/`var` state, factory closures, and snapshot safety.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module17(): CourseModule {
        val modId = "kt-level-05-module-17"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-090",
                moduleId = modId,
                orderIndex = 17,
                title = "Higher-Order Functions & Higher-Order Calculator",
                shortDescription = "Design functions that accept or return other functions, and build the Higher-Order Calculator.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Define higher-order functions accepting function parameters or returning functions.",
                    "Decouple strategy (`how` to compute) from orchestration (`when` / `where` to run).",
                    "Build a complete Higher-Order Calculator supporting custom pluggable operations.",
                ),
                introduction = "Suppose a calculator engine handles logging, validation, and formatting identically for +, -, ×, and custom operations like `max` or `power`. A **Higher-Order Function** accepts the operation itself as a parameter!",
                theory = """
                    A **Higher-Order Function (HOF)** is any function that:
                    • Takes one or more functions as parameters (e.g., `operation: (Int, Int) -> Int`), OR
                    • Returns a function as its result.

                    Benefits:
                    • Eliminates duplicated scaffolding (`try/catch`, timing, formatting, retries).
                    • Implements the Strategy Pattern without creating 6 verbose interface subclasses!
                """,
                definitions = listOf(
                    "Higher-Order Function" to "A function accepting a function as an argument or returning a function.",
                    "Strategy Parameter" to "A pluggable behavior lambda passed into a higher-order function.",
                ),
                syntax = """
                    fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int =
                        operation(a, b)
                """,
                syntaxSymbols = listOf(
                    "operation: (Int, Int) -> Int" to "Function parameter accepting any compatible two-Int operation.",
                ),
                codeTitle = "Practical Program: Higher-Order Calculator & Timing Wrapper",
                filePath = "src/main/kotlin/level05/HigherOrderCalculator.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    // Program: Higher-Order Calculator
                    fun applyOperation(
                        label: String,
                        a: Int,
                        b: Int,
                        operation: (Int, Int) -> Int,
                    ): Int {
                        val result = operation(a, b)
                        println("[${'$'}label] (${'$'}a, ${'$'}b) => ${'$'}result")
                        return result
                    }

                    fun operationSelector(symbol: String): (Int, Int) -> Int = when (symbol) {
                        "+" -> { x, y -> x + y }
                        "-" -> { x, y -> x - y }
                        "*" -> { x, y -> x * y }
                        "max" -> { x, y -> if (x >= y) x else y }
                        else -> { _, _ -> 0 }
                    }

                    fun main() {
                        applyOperation("Add", 15, 5) { x, y -> x + y }
                        applyOperation("Diff", 15, 5) { x, y -> x - y }
                        applyOperation("Custom Avg", 15, 5) { x, y -> (x + y) / 2 }

                        val op = operationSelector("max")
                        applyOperation("Dynamic Max", 18, 42, op)
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–11 define `applyOperation` which logs, executes `operation(a, b)`, and returns the integer result.",
                    "Lines 13–19 define an HOF returning a `(Int, Int) -> Int` strategy based on a symbol string.",
                    "Lines 22–27 inject both inline lambdas and dynamically selected operations cleanly.",
                ),
                expectedOutput = """
                    [Add] (15, 5) => 20
                    [Diff] (15, 5) => 10
                    [Custom Avg] (15, 5) => 10
                    [Dynamic Max] (18, 42) => 42
                """,
                androidExample = """
                    // Jetpack Compose slots & callbacks are Higher-Order Functions!
                    // fun PrimaryCard(title: String, onTap: () -> Unit, content: @Composable () -> Unit)
                """,
                realWorldUseCase = "Pluggable pricing calculators, network retry wrappers, permission launchers, and Compose UI slots.",
                commonMistakes = listOf(
                    "Putting the function parameter in the middle instead of at the end when intending trailing-lambda syntax.",
                    "Trying to handle 10 `when` cases inside a helper when accepting a `(T) -> R` lambda handles infinitely many strategies.",
                ),
                debuggingGuide = listOf(
                    "Place the primary function parameter LAST so callers can use clean trailing-lambda `{ ... }` blocks.",
                ),
                exerciseTitle = "Higher-Order String Formatter",
                exercisePrompt = "Write `fun formatList(items: List<String>, formatter: (String) -> String): List<String>` applying `formatter` to each item via a loop.",
                exerciseStarterCode = """
                    fun formatList(items: List<String>, formatter: (String) -> String): List<String> {
                        val out = mutableListOf<String>()
                        // Apply formatter to every item
                        return out
                    }

                    fun main() {
                        println(formatList(listOf("kotlin", "compose")) { it.uppercase() })
                    }
                """,
                exerciseHint = "`for (item in items) out.add(formatter(item))`.",
                exerciseSolution = """
                    fun formatList(items: List<String>, formatter: (String) -> String): List<String> {
                        val out = mutableListOf<String>()
                        for (item in items) {
                            out.add(formatter(item))
                        }
                        return out
                    }

                    fun main() {
                        println(formatList(listOf("kotlin", "compose")) { it.uppercase() })
                    }
                """,
                miniProject = "Practical Lab: Extend `HigherOrderCalculator` to support unary operations `(Int) -> Int` (square, abs, factorial) alongside binary `(Int, Int) -> Int`.",
                summary = listOf(
                    "Higher-order functions parameterize behavior (`(A, B) -> R`), not just data.",
                    "They power Kotlin stdlib collection operators and all Jetpack Compose APIs.",
                ),
                references = listOf("Kotlin Docs: Higher-Order Functions"),
                topics = listOf(
                    "Functions as Parameters" to "Accepting `(Int, Int) -> Int` strategies cleanly.",
                    "Functions Returning Functions" to "Selecting and returning behavior factories dynamically.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What makes `applyOperation` a higher-order function?",
                        options = listOf(
                            "It uses `println`",
                            "It takes a function `(Int, Int) -> Int` as a parameter",
                            "It has 4 parameters",
                            "It returns `Int`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Any function taking or returning a function is higher-order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `applyOperation(\"Avg\", 10, 20) { x, y -> (x + y) / 2 }` return?",
                        options = listOf("30", "15", "10", "20"),
                        correctIndices = setOf(1),
                        explanation = "`(10 + 20) / 2 = 15`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Higher-order functions can BOTH accept functions as parameters AND return functions.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Both directions qualify.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `operationSelector(\"*\")` execute multiplication?",
                        options = listOf(
                            "It multiplies immediately inside `operationSelector`",
                            "It returns a `(Int, Int) -> Int` lambda `{ x, y -> x * y }` that the caller invokes later",
                            "It mutates global state",
                            "It requires `inline`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`operationSelector` selects and returns the strategy function without running it yet.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Where in Kotlin do higher-order functions appear daily?",
                        options = listOf(
                            "`list.filter { ... }` and `list.map { ... }`",
                            "Jetpack Compose `Button(onClick = { ... }) { ... }`",
                            "Custom retry and timing wrappers",
                            "Plain `val x = 5` declarations",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Collections, Compose callbacks/slots, and wrappers all rely on HOFs.",
                    ),
                ),
                previousLessonId = "kt-lesson-089",
                nextLessonId = "kt-lesson-091",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-05",
            orderIndex = 17,
            title = "Higher-Order Functions & Calculator",
            description = "Accepting & returning functions, Strategy pattern, and Higher-Order Calculator.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
