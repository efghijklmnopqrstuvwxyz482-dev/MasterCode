package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level2ContentPart1 {

    fun buildModules1To10(): List<CourseModule> = listOf(
        module01(),
        module02(),
        module03(),
        module04(),
        module05(),
        module06(),
        module07(),
        module08(),
        module09(),
        module10(),
    )

    private fun module01(): CourseModule {
        val modId = "kt-level-02-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-021",
                moduleId = modId,
                orderIndex = 1,
                title = "Expressions vs Statements in Kotlin",
                shortDescription = "Learn why Kotlin treats if, when, and try as value-producing expressions rather than plain statements.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Distinguish value-returning expressions from side-effect statements.",
                    "Explain why Kotlin omits Java's ternary `? :` operator in favor of `if` expressions.",
                ),
                introduction = "One of Kotlin's defining design choices is expression-oriented programming: constructs that only performed control flow in older languages return values cleanly in Kotlin.",
                theory = """
                    • Statement: Performs an action (`println("Hi")`, `var x = 10`, `for (...)`) and does not produce a value you can assign to a variable. Note that variable assignments (`x = 5`) are statements in Kotlin—you cannot write `a = b = 5`.
                    • Expression: Evaluates to a value (`2 + 3`, `maxOf(4, 9)`, `if (ok) "Yes" else "No"`).

                    Because `if` and `when` are expressions in Kotlin, you don't need a separate ternary operator (`condition ? a : b`). Instead, write `val label = if (passed) "Pass" else "Fail"`.
                """,
                definitions = listOf(
                    "Expression" to "A construct that evaluates to a typed value.",
                    "Statement" to "An instruction executed for its effect without returning a value.",
                ),
                syntax = """
                    val status = if (score >= 70) "Passed" else "Needs Review"
                """,
                syntaxSymbols = listOf(
                    "if (...) a else b" to "Evaluates to `a` when true or `b` when false.",
                ),
                codeTitle = "Expression-Oriented Kotlin",
                filePath = "src/main/kotlin/level02/ExpressionsVsStatements.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val rawScore = 84
                        // Expression: produces a String directly
                        val outcome = if (rawScore >= 70) "Passed" else "Retry"

                        // Block expression: last line in the block is its value
                        val bonusPoints = run {
                            val base = 5
                            base * 2
                        }

                        // Statement: performs output side-effect
                        println("Outcome: ${'$'}outcome, Bonus: ${'$'}bonusPoints")
                    }
                """,
                lineByLine = listOf(
                    "Line 4 evaluates an `if` expression and assigns the winning String to immutable `outcome`.",
                    "Lines 7–10 use a block expression where the final line `base * 2` becomes the block's result (`10`).",
                    "Line 13 executes a `println` statement.",
                ),
                expectedOutput = """
                    Outcome: Passed, Bonus: 10
                """,
                androidExample = "In Jetpack Compose, UI labels often use `if` expressions directly inside `Text(if (isSaved) \"Saved\" else \"Save\")`.",
                realWorldUseCase = "Avoiding mutable `var result = \"\"` placeholders before `if/else` blocks by assigning directly to an immutable `val`.",
                commonMistakes = listOf(
                    "Trying to chain assignments (`a = b = 0`)—assignments are statements in Kotlin, not expressions.",
                    "Trying to write Java's ternary `x > 0 ? 1 : -1`—Kotlin rejects `? :` ternary syntax.",
                ),
                debuggingGuide = listOf(
                    "Compiler error 'Assignments are not expressions' -> split `a = b = 0` onto two lines.",
                ),
                exerciseTitle = "Convert Mutable Statement to Expression",
                exercisePrompt = "Replace the mutable `var tag` with a single `val tag = if (...) ... else ...` expression.",
                exerciseStarterCode = """
                    fun main() {
                        val battery = 18
                        var tag = ""
                        if (battery < 20) {
                            tag = "Low Battery"
                        } else {
                            tag = "Normal"
                        }
                        println(tag)
                    }
                """,
                exerciseHint = "Assign `val tag = if (battery < 20) \"Low Battery\" else \"Normal\"`.",
                exerciseSolution = """
                    fun main() {
                        val battery = 18
                        val tag = if (battery < 20) "Low Battery" else "Normal"
                        println(tag)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Expressions evaluate to values; statements perform actions.",
                    "Assignments are statements; `if` and `when` are expressions.",
                ),
                references = listOf("Next Module: Operators in Depth"),
                topics = listOf(
                    "Statements vs Expressions" to "Value-producing constructs vs side-effect instructions.",
                    "No Ternary Operator" to "Why `if (...) a else b` replaces `? :`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, `a = b = 10` is valid because assignment returns the assigned value.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Assignments in Kotlin are statements, not expressions, so chained assignments do not compile.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which construct replaces the ternary operator `cond ? a : b` in Kotlin?",
                        options = listOf("cond ?? a : b", "if (cond) a else b", "switch(cond)", "match cond"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin uses `if (cond) a else b` directly as an expression.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 1,
            title = "Expressions and Statements",
            description = "Distinguishing value-returning expressions from statements and writing immutable expression-first Kotlin.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-02-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-022",
                moduleId = modId,
                orderIndex = 1,
                title = "Operators in Depth: Short-Circuiting, Reference Equality & Bitwise Helpers",
                shortDescription = "Explore structural vs referential equality, short-circuit evaluation, and Kotlin's infix bitwise functions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Differentiate structural equality (`==`) from referential equality (`===`).",
                    "Explain how short-circuiting (`&&`, `||`) prevents unsafe evaluations.",
                    "Use Kotlin's named bitwise functions (`shl`, `shr`, `and`, `or`, `xor`) instead of C symbols.",
                ),
                introduction = "Beyond basic math, understanding operator semantics prevents subtle identity bugs and makes guard clauses safe.",
                theory = """
                    1. Equality:
                    • `a == b`: Structural equality (safe even when `a` or `b` is `null`).
                    • `a === b`: Referential equality—true only if both variables point to the exact same object instance in memory.

                    2. Short-Circuit Evaluation:
                    In `denominator != 0 && (total / denominator) > 2`, if `denominator == 0`, Kotlin stops immediately at the left side and never executes `total / 0`.

                    3. Named Bitwise Operators (for `Int` and `Long`):
                    Instead of `&`, `|`, `<<`, Kotlin uses readable infix functions: `and`, `or`, `xor`, `inv()`, `shl` (shift left), `shr` (shift right).
                """,
                definitions = listOf(
                    "Referential Equality (===)" to "Checks whether two references point to the identical object instance in memory.",
                    "Infix Function" to "A function callable without dots or parentheses, e.g., `flags and mask`.",
                ),
                syntax = """
                    val safeRatio = count > 0 && (sum / count) >= 5
                    val masked = 0b1010 and 0b1100
                """,
                syntaxSymbols = listOf(
                    "===" to "Referential equality check.",
                    "and / or / shl" to "Kotlin bitwise infix operators.",
                ),
                codeTitle = "Equality, Short-Circuit & Bitwise Demo",
                filePath = "src/main/kotlin/level02/OperatorsInDepth.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    data class Box(val value: Int)

                    fun main() {
                        val b1 = Box(42)
                        val b2 = Box(42)
                        val b3 = b1

                        println("Structural b1 == b2: ${'$'}{b1 == b2}")
                        println("Referential b1 === b2: ${'$'}{b1 === b2}")
                        println("Referential b1 === b3: ${'$'}{b1 === b3}")

                        val items = 0
                        val total = 100
                        val hasHighAverage = items > 0 && (total / items) > 10
                        println("Safe short-circuit result: ${'$'}hasHighAverage")

                        val permissions = 0b0101 or 0b0010 // 0b0111 = 7
                        println("Combined flags: ${'$'}permissions, shifted left by 1: ${'$'}{1 shl 3}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 4–6 create two separate `Box(42)` instances (`b1`, `b2`) and an alias `b3`.",
                    "Lines 8–10 show `==` is true for equal contents, while `===` is true only for the same instance (`b1` and `b3`).",
                    "Line 14 relies on `&&` short-circuiting to avoid division by zero when `items == 0`.",
                    "Lines 17–18 combine binary flags with `or` and shift `1` left by 3 bits (`8`).",
                ),
                expectedOutput = """
                    Structural b1 == b2: true
                    Referential b1 === b2: false
                    Referential b1 === b3: true
                    Safe short-circuit result: false
                    Combined flags: 7, shifted left by 1: 8
                """,
                androidExample = "Android `Intent` flags and `WindowInsets` bitmasks use `or` and `and` in Kotlin (e.g., `Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP`).",
                realWorldUseCase = "Guard clauses protecting division or null checks, and Android bitmask permission flags.",
                commonMistakes = listOf(
                    "Using `|` or `&` bitwise symbols expecting C syntax—Kotlin requires `or` and `and`.",
                    "Using `===` to compare `String` text instead of `==`.",
                ),
                debuggingGuide = listOf(
                    "Always verify guard conditions appear on the LEFT of `&&` (`divisor != 0 && x / divisor > 1`).",
                ),
                exerciseTitle = "Guard Division with Short-Circuiting",
                exercisePrompt = "Write `isAverageAbove(sum: Int, count: Int, threshold: Int): Boolean` safely using `&&` so `count == 0` returns `false` without throwing.",
                exerciseStarterCode = """
                    fun isAverageAbove(sum: Int, count: Int, threshold: Int): Boolean {
                        return false
                    }

                    fun main() {
                        println(isAverageAbove(100, 0, 10))
                        println(isAverageAbove(90, 3, 25))
                    }
                """,
                exerciseHint = "Return `count > 0 && (sum / count) > threshold`.",
                exerciseSolution = """
                    fun isAverageAbove(sum: Int, count: Int, threshold: Int): Boolean {
                        return count > 0 && (sum / count) > threshold
                    }

                    fun main() {
                        println(isAverageAbove(100, 0, 10))
                        println(isAverageAbove(90, 3, 25))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`==` compares structural equality; `===` compares object identity.",
                    "Short-circuiting (`&&`, `||`) prevents unnecessary or unsafe right-hand evaluation.",
                    "Bitwise operations use named functions (`and`, `or`, `shl`, `shr`).",
                ),
                references = listOf("Next Module: Conditions & Positive/Negative Number Checker"),
                topics = listOf(
                    "Structural vs Referential Equality" to "`==` vs `===`.",
                    "Short-Circuiting & Bitwise Ops" to "Safe guards and `and`/`or`/`shl`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(1 shl 2)` output?",
                        options = listOf("2", "3", "4", "8"),
                        correctIndices = setOf(2),
                        explanation = "Shifting binary `0001` left by 2 positions yields `0100` which is `4`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which operator checks if two variables reference the EXACT same object in memory?",
                        options = listOf("==", "===", "!=", "equals()"),
                        correctIndices = setOf(1),
                        explanation = "`===` checks referential identity.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 2,
            title = "Operators in Depth",
            description = "Structural vs referential equality, short-circuit evaluation, and Kotlin bitwise operators.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-02-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-023",
                moduleId = modId,
                orderIndex = 1,
                title = "Boolean Conditions & Positive/Negative Number Checker",
                shortDescription = "Formulate clear boolean conditions and build a complete Positive/Negative/Zero number classifier.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Translate domain rules into clean boolean conditions.",
                    "Implement and verify a Positive / Negative / Zero number checker.",
                ),
                introduction = "Conditions are questions your code asks at runtime (`is the balance negative?`, `is the input zero?`) before choosing an execution branch.",
                theory = """
                    A condition is any expression producing a `Boolean` (`true` or `false`).
                    When classifying mutually exclusive numeric states—such as Positive (`> 0`), Negative (`< 0`), and Zero (`== 0`)—ordered conditional branches ensure every possible integer is handled with zero gaps.
                """,
                definitions = listOf(
                    "Condition" to "A boolean expression evaluated to decide which code branch executes.",
                    "Exhaustive Classification" to "Covering every possible case (`> 0`, `< 0`, `== 0`) so no input falls through unhandled.",
                ),
                syntax = """
                    if (number > 0) {
                        "Positive"
                    } else if (number < 0) {
                        "Negative"
                    } else {
                        "Zero"
                    }
                """,
                syntaxSymbols = listOf(
                    "> 0 / < 0" to "Relational comparisons testing sign.",
                    "else" to "Fallback branch catching the remaining `0` case.",
                ),
                codeTitle = "Practical Program: Positive / Negative / Zero Checker",
                filePath = "src/main/kotlin/level02/SignChecker.kt",
                projectSetupNotes = "Standard Kotlin console program.",
                sourceCode = """
                    fun classifySign(number: Int): String {
                        return if (number > 0) {
                            "Positive"
                        } else if (number < 0) {
                            "Negative"
                        } else {
                            "Zero"
                        }
                    }

                    fun main() {
                        val testNumbers = listOf(15, -8, 0, 42, -1)
                        for (value in testNumbers) {
                            println("${'$'}value is ${'$'}{classifySign(value)}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–9 define `classifySign(number: Int)` returning a clear String label.",
                    "Line 2 tests `number > 0` first.",
                    "Line 4 tests `number < 0` next.",
                    "Line 6 handles the only remaining integer case (`0`) cleanly.",
                    "Lines 12–15 run five test inputs covering positive, negative, and boundary zero cases.",
                ),
                expectedOutput = """
                    15 is Positive
                    -8 is Negative
                    0 is Zero
                    42 is Positive
                    -1 is Negative
                """,
                androidExample = null,
                realWorldUseCase = "Financial ledger displays coloring positive credits green, negative debits red, and zero balances neutral gray.",
                commonMistakes = listOf(
                    "Using `>= 0` for Positive, which misclassifies `0` as Positive instead of Zero.",
                ),
                debuggingGuide = listOf(
                    "Always test boundary inputs (`-1`, `0`, `1`) whenever writing numeric conditions.",
                ),
                exerciseTitle = "Double Sign & Magnitude Classifier",
                exercisePrompt = "Extend `classifySign` to also report `\"Zero\"` for `0.0` on `Double` values.",
                exerciseStarterCode = """
                    fun classifyDouble(n: Double): String {
                        return "TODO"
                    }

                    fun main() {
                        println(classifyDouble(-0.5))
                        println(classifyDouble(0.0))
                        println(classifyDouble(3.2))
                    }
                """,
                exerciseHint = "Use `if (n > 0.0) \"Positive\" else if (n < 0.0) \"Negative\" else \"Zero\"`.",
                exerciseSolution = """
                    fun classifyDouble(n: Double): String {
                        return if (n > 0.0) "Positive" else if (n < 0.0) "Negative" else "Zero"
                    }

                    fun main() {
                        println(classifyDouble(-0.5))
                        println(classifyDouble(0.0))
                        println(classifyDouble(3.2))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Conditions evaluate to `Boolean` values.",
                    "Always test boundary values like `0` when classifying numbers.",
                ),
                references = listOf("Next Module: if and if-else & Even/Odd Checker"),
                topics = listOf(
                    "Boolean Conditions" to "Writing clear relational and logical expressions.",
                    "Positive/Negative Checker" to "Classifying positive, negative, and zero values.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `classifySign(0)` return in the lesson program?",
                        options = listOf("Positive", "Negative", "Zero", "null"),
                        correctIndices = setOf(2),
                        explanation = "`0 > 0` is false and `0 < 0` is false, so execution enters the `else` branch returning `Zero`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which boundary value is most critical to test in a positive/negative number checker?",
                        options = listOf("100", "0", "42", "999"),
                        correctIndices = setOf(1),
                        explanation = "`0` sits on the boundary between positive and negative numbers.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 3,
            title = "Conditions",
            description = "Formulating boolean conditions, boundary testing, and the Positive/Negative/Zero number checker.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-02-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-024",
                moduleId = modId,
                orderIndex = 1,
                title = "if, if-else Statements & Even/Odd Checker",
                shortDescription = "Master two-way branching with if and if-else, and build an Even/Odd number checker.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Branch execution with `if` and `if-else` blocks.",
                    "Use the modulo operator `% 2 == 0` to implement an Even/Odd checker.",
                ),
                introduction = "When an application must pick between two mutually exclusive paths—such as even vs odd, or unlocked vs locked—`if-else` provides clear branching.",
                theory = """
                    • `if (condition) { ... }`: Runs the block only if `condition` is `true`.
                    • `if (condition) { ... } else { ... }`: Guarantees one of the two blocks always executes.

                    An integer `n` is even if dividing by `2` leaves remainder `0` (`n % 2 == 0`). Notice that in Kotlin, `-4 % 2` is `0` (even) and `-3 % 2` is `-1` (non-zero, odd)—so checking `n % 2 == 0` works correctly for negative integers too! (Checking `n % 2 == 1` would fail for `-3`!)
                """,
                definitions = listOf(
                    "Branching" to "Directing program execution down one path or another based on a condition.",
                ),
                syntax = """
                    if (number % 2 == 0) {
                        println("Even")
                    } else {
                        println("Odd")
                    }
                """,
                syntaxSymbols = listOf(
                    "n % 2 == 0" to "Reliable evenness test working for positive, zero, and negative integers.",
                ),
                codeTitle = "Practical Program: Even / Odd Checker",
                filePath = "src/main/kotlin/level02/EvenOddChecker.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun checkEvenOrOdd(number: Int): String {
                        if (number % 2 == 0) {
                            return "${'$'}number is Even"
                        } else {
                            return "${'$'}number is Odd"
                        }
                    }

                    fun main() {
                        val inputs = listOf(0, 7, 14, -3, -8)
                        for (n in inputs) {
                            println(checkEvenOrOdd(n))
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 2 checks `number % 2 == 0` rather than `== 1` so negative odd numbers behave properly.",
                    "Lines 3 & 5 return the formatted classification.",
                    "Lines 10–13 test `0`, positive, and negative integers.",
                ),
                expectedOutput = """
                    0 is Even
                    7 is Odd
                    14 is Even
                    -3 is Odd
                    -8 is Even
                """,
                androidExample = null,
                realWorldUseCase = "Alternating zebra-stripe row backgrounds in tables/lists (`index % 2 == 0`) and parity validation.",
                commonMistakes = listOf(
                    "Checking `n % 2 == 1` to detect odd numbers—for `-3`, `-3 % 2` equals `-1`, causing `== 1` to return `false`! Use `n % 2 != 0` or test `n % 2 == 0` in the `if` branch.",
                ),
                debuggingGuide = listOf(
                    "Test negative integers (`-3`, `-4`) whenever using `%` for parity checks.",
                ),
                exerciseTitle = "Even Sum Counter",
                exercisePrompt = "Check each integer in `listOf(2, 5, 8, 11)` and print only the even ones using `if`.",
                exerciseStarterCode = """
                    fun main() {
                        val nums = listOf(2, 5, 8, 11)
                        for (n in nums) {
                            // Print n only if even
                        }
                    }
                """,
                exerciseHint = "Use `if (n % 2 == 0) println(n)`.",
                exerciseSolution = """
                    fun main() {
                        val nums = listOf(2, 5, 8, 11)
                        for (n in nums) {
                            if (n % 2 == 0) println(n)
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`if-else` chooses between two mutually exclusive paths.",
                    "Use `n % 2 == 0` for reliable even/odd detection across negative and positive integers.",
                ),
                references = listOf("Next Module: if as an Expression"),
                topics = listOf(
                    "if and if-else" to "Two-way conditional branching.",
                    "Even/Odd Checker" to "Safe parity logic with `% 2 == 0`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `-3 % 2 == 1` evaluate to in Kotlin?",
                        options = listOf("true", "false", "0", "Throws exception"),
                        correctIndices = setOf(1),
                        explanation = "`-3 % 2` equals `-1`, so `-1 == 1` is `false`. Always check `n % 2 == 0` or `n % 2 != 0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Zero (`0`) is classified as an even integer because `0 % 2 == 0`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `0 % 2` equals `0`.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 4,
            title = "if and if-else",
            description = "Two-way conditional branching and building a negative-safe Even/Odd checker.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-02-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-025",
                moduleId = modId,
                orderIndex = 1,
                title = "Using if as an Expression",
                shortDescription = "Return values directly from if-else blocks and guarantee branch exhaustiveness.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Assign the result of an `if-else` expression directly to a `val`.",
                    "Explain why `else` is mandatory when `if` is used as a value-producing expression.",
                ),
                introduction = "When `if` acts as an expression, the compiler guarantees every branch yields a compatible value—eliminating uninitialized-variable bugs.",
                theory = """
                    Rules of `if` as an Expression:
                    1. Both `if` and `else` MUST be present so the expression always evaluates to a value regardless of whether the condition is true or false.
                    2. If a branch uses `{ ... }`, the **last expression** inside the block is the value returned by that branch.
                    3. Both branches should return compatible types (or `Nothing` such as `throw`), and the expression's inferred type is their common supertype.
                """,
                definitions = listOf(
                    "Exhaustive Expression" to "An expression whose every execution path returns a value (requiring `else` for `if`).",
                ),
                syntax = """
                    val max = if (a > b) {
                        println("Choosing a")
                        a
                    } else {
                        println("Choosing b")
                        b
                    }
                """,
                syntaxSymbols = listOf(
                    "Last line of block" to "Implicitly becomes the branch's return value (do not write `return` inside expression blocks unless exiting the enclosing function!).",
                ),
                codeTitle = "if Expression Discount Calculator",
                filePath = "src/main/kotlin/level02/IfExpression.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val orderTotal = 120.0
                        val isProMember = true

                        val discountRate = if (isProMember && orderTotal >= 100.0) {
                            println("Applying 20% Pro discount")
                            0.20
                        } else if (orderTotal >= 100.0) {
                            println("Applying 10% standard discount")
                            0.10
                        } else {
                            0.0
                        }

                        val finalTotal = orderTotal * (1.0 - discountRate)
                        println("Final total: ${'$'}finalTotal")
                    }
                """,
                lineByLine = listOf(
                    "Lines 5–13 compute `discountRate` directly as a `val` using a multi-branch `if-else` expression.",
                    "Lines 7, 10, and 12 are the last expressions of their blocks and supply `0.20`, `0.10`, or `0.0`.",
                    "Lines 15–16 calculate and display the discounted order total.",
                ),
                expectedOutput = """
                    Applying 20% Pro discount
                    Final total: 96.0
                """,
                androidExample = "In Compose `Theme.kt`, color scheme selection uses expression syntax: `val colors = if (darkTheme) DarkColorScheme else LightColorScheme`.",
                realWorldUseCase = "Computing discount tiers, theme palettes, and badge labels directly into immutable `val`s.",
                commonMistakes = listOf(
                    "Omitting the `else` branch when assigning `val x = if (cond) 1` (`'if' must have both main and 'else' branches if used as an expression`).",
                ),
                debuggingGuide = listOf(
                    "If the inferred type of `val x = if (...) 1 else \"two\"` becomes `Any`, make sure both branches return the same type.",
                ),
                exerciseTitle = "Minimum of Two Numbers",
                exercisePrompt = "Compute `val minVal` of `x = 19` and `y = 12` using a single `if-else` expression.",
                exerciseStarterCode = """
                    fun main() {
                        val x = 19
                        val y = 12
                        // val minVal = ...
                    }
                """,
                exerciseHint = "Write `val minVal = if (x < y) x else y`.",
                exerciseSolution = """
                    fun main() {
                        val x = 19
                        val y = 12
                        val minVal = if (x < y) x else y
                        println("Min is ${'$'}minVal")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`if` expressions require an `else` branch.",
                    "The last expression inside each `{ ... }` block becomes that branch's value.",
                ),
                references = listOf("Next Module: when Expressions, Grade Calculator & Simple Calculator"),
                topics = listOf(
                    "if as Expression" to "Assigning `if-else` values directly to `val`.",
                    "Block Return Values" to "Last-expression semantics and mandatory `else`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `val status = if (score > 50) \"Pass\"` fail to compile?",
                        options = listOf(
                            "Strings cannot be returned by `if`",
                            "An `if` expression requires an `else` branch",
                            "`score > 50` needs parentheses around `50`",
                            "Nothing is wrong",
                        ),
                        correctIndices = setOf(1),
                        explanation = "When `if` produces a value for `val status`, Kotlin requires an `else` branch so `status` is always initialized.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `val r = if (false) { 10 } else { 20; 30 }; println(r)` output?",
                        options = listOf("10", "20", "30", "Compile error"),
                        correctIndices = setOf(2),
                        explanation = "The `else` block runs and its final expression (`30`) is returned.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 5,
            title = "if as an Expression",
            description = "Assigning values directly from if-else expressions and block return rules.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-02-module-06"
        val l1 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-026",
                moduleId = modId,
                orderIndex = 1,
                title = "when Expressions & Grade Calculator",
                shortDescription = "Replace verbose if-else-if chains with clean when branching and build a Grade Calculator.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Use `when` with single values, comma-separated values, ranges (`in`), and subjectless conditions.",
                    "Build a complete Grade Calculator handling boundary scores cleanly.",
                ),
                introduction = "Kotlin's `when` is far more powerful than Java's `switch`: it needs no `break` statements, matches ranges and multiple values, and works as an expression.",
                theory = """
                    Forms of `when`:
                    1. With a subject: `when (score) { in 90..100 -> "A" ... }`
                    2. Multiple values per branch: `6, 7 -> "Weekend"`
                    3. Without a subject (replaces `if-else-if` chains): `when { score < 0 -> ... }`

                    Branches are checked top-to-bottom and stop at the first match—no `break` keyword needed!
                """,
                definitions = listOf(
                    "when Expression" to "Kotlin's multi-branch pattern matching construct replacing `switch` and long `if-else-if` ladders.",
                ),
                syntax = """
                    val grade = when (score) {
                        in 90..100 -> "A"
                        in 80..89 -> "B"
                        else -> "C"
                    }
                """,
                syntaxSymbols = listOf(
                    "->" to "Separates a branch condition from its resulting expression or block.",
                    "in a..b" to "Matches if the subject falls inclusively between `a` and `b`.",
                ),
                codeTitle = "Practical Program: Grade Calculator",
                filePath = "src/main/kotlin/level02/GradeCalculator.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun calculateGrade(score: Int): String {
                        return when (score) {
                            !in 0..100 -> "Invalid Score"
                            in 90..100 -> "Grade A (Excellent)"
                            in 80..89 -> "Grade B (Strong)"
                            in 70..79 -> "Grade C (Passing)"
                            in 60..69 -> "Grade D (Needs Work)"
                            else -> "Grade F (Retake)"
                        }
                    }

                    fun main() {
                        val scores = listOf(95, 83, 70, 52, 105)
                        for (s in scores) {
                            println("Score ${'$'}s -> ${'$'}{calculateGrade(s)}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 3 guards invalid out-of-range scores using `!in 0..100` first.",
                    "Lines 4–7 match inclusive score bands cleanly with `in`.",
                    "Line 8 handles passing/failing scores below 60 with `else`.",
                    "Lines 12–16 verify valid, boundary (`70`), and invalid (`105`) scores.",
                ),
                expectedOutput = """
                    Score 95 -> Grade A (Excellent)
                    Score 83 -> Grade B (Strong)
                    Score 70 -> Grade C (Passing)
                    Score 52 -> Grade F (Retake)
                    Score 105 -> Invalid Score
                """,
                androidExample = "Bottom navigation icons and status badges in `AcademyComponents.kt` use `when (status)` to map states to colors and labels.",
                realWorldUseCase = "HTTP status code routing (`in 200..299 -> Success`), shipping fee tiers, and UI state rendering.",
                commonMistakes = listOf(
                    "Putting broader ranges before narrower ones—because `when` stops at the first match, `in 0..100` before `in 90..100` would shadow the `A` grade.",
                ),
                debuggingGuide = listOf(
                    "Always place validation/guard branches (like `!in 0..100`) at the top of `when`.",
                ),
                exerciseTitle = "Day Type Classifier",
                exercisePrompt = "Write `dayType(day: Int): String` using `when` returning `\"Weekday\"` for `1..5`, `\"Weekend\"` for `6, 7`, and `\"Invalid\"` otherwise.",
                exerciseStarterCode = """
                    fun dayType(day: Int): String {
                        return "TODO"
                    }

                    fun main() {
                        println(dayType(3))
                        println(dayType(7))
                        println(dayType(9))
                    }
                """,
                exerciseHint = "Use `in 1..5 -> \"Weekday\"` and `6, 7 -> \"Weekend\"`.",
                exerciseSolution = """
                    fun dayType(day: Int): String = when (day) {
                        in 1..5 -> "Weekday"
                        6, 7 -> "Weekend"
                        else -> "Invalid"
                    }

                    fun main() {
                        println(dayType(3))
                        println(dayType(7))
                        println(dayType(9))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`when` stops at the first matching branch without needing `break`.",
                    "Combine `in` ranges, comma-separated options, and `else` for readable multi-branch logic.",
                ),
                references = listOf("Next Lesson: Simple Calculator with when"),
                topics = listOf(
                    "when Syntax & Ranges" to "Matching values, lists, ranges, and `else`.",
                    "Grade Calculator" to "Handling valid bands and out-of-range guards.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin's `when` requires a `break` keyword at the end of every branch to avoid fall-through.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Unlike Java `switch`, `when` never falls through between branches.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `calculateGrade(70)` return?",
                        options = listOf("Grade B (Strong)", "Grade C (Passing)", "Grade D (Needs Work)", "Invalid Score"),
                        correctIndices = setOf(1),
                        explanation = "`70..79` is inclusive, so `70` matches `Grade C (Passing)`.",
                    ),
                ),
                nextLessonId = "kt-lesson-027",
            )
        )

        val l2 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-027",
                moduleId = modId,
                orderIndex = 2,
                title = "Practical Program: Simple Calculator with when",
                shortDescription = "Build a safe arithmetic calculator supporting +, -, *, /, %, and division-by-zero protection.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Dispatch arithmetic operations cleanly using `when (operator)`.",
                    "Guard against division/modulo by zero and unsupported operators.",
                ),
                introduction = "A command calculator shows how `when` expressions and null/error handling combine into a reliable utility function.",
                theory = """
                    A clean calculator separates computation from printing:
                    • Accept `(left: Double, operator: Char, right: Double)`.
                    • Match `+`, `-`, `*`, `/`, `%` in a `when` block.
                    • Check `right == 0.0` before dividing or taking modulo so the result never produces `Infinity` or `NaN` silently.
                """,
                definitions = listOf(
                    "Guard Clause" to "An early check preventing invalid operations like division by zero.",
                ),
                syntax = """
                    when (op) {
                        '+' -> a + b
                        '/' -> if (b == 0.0) null else a / b
                        else -> null
                    }
                """,
                syntaxSymbols = listOf(
                    "'+' / '-'" to "Single-quoted `Char` operator tokens matched in `when`.",
                ),
                codeTitle = "Practical Program: Simple Calculator",
                filePath = "src/main/kotlin/level02/SimpleCalculator.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun calculate(left: Double, op: Char, right: Double): String {
                        val result: Double? = when (op) {
                            '+' -> left + right
                            '-' -> left - right
                            '*' -> left * right
                            '/' -> if (right != 0.0) left / right else null
                            '%' -> if (right != 0.0) left % right else null
                            else -> null
                        }
                        return if (result != null) {
                            "${'$'}left ${'$'}op ${'$'}right = ${'$'}result"
                        } else {
                            "Error evaluating: ${'$'}left ${'$'}op ${'$'}right"
                        }
                    }

                    fun main() {
                        println(calculate(12.0, '+', 8.0))
                        println(calculate(15.0, '*', 3.0))
                        println(calculate(10.0, '/', 0.0))
                        println(calculate(9.0, '^', 2.0))
                    }
                """,
                lineByLine = listOf(
                    "Line 2 dispatches on `op` and stores a `Double?` (`null` on error).",
                    "Lines 6–7 protect `/` and `%` against `right == 0.0`.",
                    "Line 8 rejects unknown operators cleanly.",
                    "Lines 10–14 format either the equation or an informative error string.",
                ),
                expectedOutput = """
                    12.0 + 8.0 = 20.0
                    15.0 * 3.0 = 45.0
                    Error evaluating: 10.0 / 0.0
                    Error evaluating: 9.0 ^ 2.0
                """,
                androidExample = null,
                realWorldUseCase = "Expression evaluators, unit converters, and billing engines.",
                commonMistakes = listOf(
                    "Forgetting that `10.0 / 0.0` in floating-point arithmetic returns `Infinity` instead of throwing, so you should explicitly guard `right == 0.0`.",
                ),
                debuggingGuide = listOf(
                    "If output prints `Infinity` or `NaN`, add an explicit `right != 0.0` check.",
                ),
                exerciseTitle = "Add Power or Difference Operator",
                exercisePrompt = "Extend `calculate` so `'d'` computes the absolute difference `kotlin.math.abs(left - right)`.",
                exerciseStarterCode = """
                    import kotlin.math.abs

                    fun calculate(left: Double, op: Char, right: Double): Double? {
                        return when (op) {
                            '+' -> left + right
                            // Add 'd' branch
                            else -> null
                        }
                    }

                    fun main() {
                        println(calculate(4.0, 'd', 11.0))
                    }
                """,
                exerciseHint = "Add `'d' -> abs(left - right)` inside `when`.",
                exerciseSolution = """
                    import kotlin.math.abs

                    fun calculate(left: Double, op: Char, right: Double): Double? {
                        return when (op) {
                            '+' -> left + right
                            'd' -> abs(left - right)
                            else -> null
                        }
                    }

                    fun main() {
                        println(calculate(4.0, 'd', 11.0))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`when` maps operator characters cleanly to arithmetic branches.",
                    "Always guard floating-point `/` and `%` against `0.0`.",
                ),
                references = listOf("Next Module: Nested Conditions"),
                topics = listOf(
                    "Simple Calculator" to "Dispatching operators with `when` and error guards.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens in Kotlin when `10.0 / 0.0` is evaluated without a guard?",
                        options = listOf("Returns 0.0", "Evaluates to Double.POSITIVE_INFINITY", "Always crashes with ArithmeticException", "Returns null"),
                        correctIndices = setOf(1),
                        explanation = "IEEE-754 floating-point division by `0.0` produces `Infinity` rather than throwing, so an explicit `right == 0.0` guard is good practice.",
                    ),
                ),
                previousLessonId = "kt-lesson-026",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 6,
            title = "when Expressions",
            description = "when branching, range/multi-value matching, Grade Calculator, and Simple Calculator programs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l1, l2),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-02-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-028",
                moduleId = modId,
                orderIndex = 1,
                title = "Nested Conditions & Flattening Deep Nesting",
                shortDescription = "Write nested conditional checks clearly and refactor deep nesting using early returns and when.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Trace execution through nested `if` blocks.",
                    "Flatten deep " + "\"arrow code\"" + " using early returns or subjectless `when`.",
                ),
                introduction = "Real business rules often check multiple layered criteria (e.g., age, then membership, then balance). Knowing both how nested conditions work and when to flatten them keeps code clean.",
                theory = """
                    A nested condition places one `if` inside another `if` or `else` block. While small 2-level nesting is clear, 4–5 levels of indentation ("arrow code") become hard to debug.

                    Clean Refactoring Techniques:
                    1. Early `return` guard clauses for invalid inputs.
                    2. Subjectless `when { ... }` listing flat conditions in priority order.
                """,
                definitions = listOf(
                    "Nested Condition" to "An `if`/`when` statement placed inside the body of an outer conditional.",
                    "Early Return" to "Exiting a function immediately when a precondition fails to avoid extra indentation.",
                ),
                syntax = """
                    if (isLoggedIn) {
                        if (hasAccess) {
                            println("Granted")
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "when { ... }" to "Subjectless `when` evaluating arbitrary boolean conditions flatly.",
                ),
                codeTitle = "Nested Conditions vs Flat Guard Clauses",
                filePath = "src/main/kotlin/level02/NestedConditions.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun evaluateLoanEligibility(age: Int, hasIncome: Boolean, creditScore: Int): String {
                        if (age < 18) return "Denied: Must be 18+"
                        if (!hasIncome) return "Denied: Stable income required"

                        return if (creditScore >= 720) {
                            "Approved: Prime Rate"
                        } else if (creditScore >= 640) {
                            "Approved: Standard Rate"
                        } else {
                            "Denied: Credit score below 640"
                        }
                    }

                    fun main() {
                        println(evaluateLoanEligibility(17, true, 750))
                        println(evaluateLoanEligibility(26, true, 740))
                        println(evaluateLoanEligibility(26, true, 600))
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–3 use flat early-return guards for age and income.",
                    "Lines 5–11 classify credit tiers cleanly without 3 levels of braces.",
                    "Lines 15–17 exercise denied and approved branches.",
                ),
                expectedOutput = """
                    Denied: Must be 18+
                    Approved: Prime Rate
                    Denied: Credit score below 640
                """,
                androidExample = null,
                realWorldUseCase = "Checkout validation, form submission rules, and multi-factor authentication checks.",
                commonMistakes = listOf(
                    "Stacking 4+ nested `if` blocks so it's unclear which `else` matches which `if`.",
                ),
                debuggingGuide = listOf(
                    "If an `else` branch runs unexpectedly, verify indentation and curly braces `{}` match your intended outer vs inner `if`.",
                ),
                exerciseTitle = "Flatten Nested Ticket Check",
                exercisePrompt = "Rewrite a nested age/ticket check using early returns so max nesting depth is 1.",
                exerciseStarterCode = """
                    fun canEnter(hasTicket: Boolean, age: Int): String {
                        if (hasTicket) {
                            if (age >= 13) {
                                return "Welcome"
                            } else {
                                return "Too young"
                            }
                        } else {
                            return "Need ticket"
                        }
                    }

                    fun main() {
                        println(canEnter(true, 15))
                    }
                """,
                exerciseHint = "Check `if (!hasTicket) return \"Need ticket\"` first.",
                exerciseSolution = """
                    fun canEnter(hasTicket: Boolean, age: Int): String {
                        if (!hasTicket) return "Need ticket"
                        if (age < 13) return "Too young"
                        return "Welcome"
                    }

                    fun main() {
                        println(canEnter(true, 15))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Nested conditions check layered criteria.",
                    "Prefer early returns and subjectless `when` to keep indentation shallow.",
                ),
                references = listOf("Next Module: Range Operators"),
                topics = listOf(
                    "Nested Conditions" to "Tracing multi-level `if` logic.",
                    "Guard Clauses" to "Flattening deep nesting cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which technique best eliminates deeply nested `if` blocks inside a function?",
                        options = listOf("Adding more semicolons", "Early return guard clauses", "Using global variables", "Wrapping in try-catch"),
                        correctIndices = setOf(1),
                        explanation = "Early return guard clauses exit on invalid preconditions immediately, keeping the main path flat.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 7,
            title = "Nested Conditions",
            description = "Layered decision logic and refactoring deep nesting into readable guard clauses.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-02-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-029",
                moduleId = modId,
                orderIndex = 1,
                title = "Range Operators: .., until, ..<, downTo, step & in",
                shortDescription = "Express numeric and character intervals cleanly using Kotlin range operators.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Create inclusive (`..`) and half-open (`until` / `..<`) ranges.",
                    "Create descending (`downTo`) and stepped (`step`) progressions.",
                    "Test membership with `in` and `!in`.",
                ),
                introduction = "Kotlin replaces error-prone C-style `for (i = 0; i < n; i++)` boilerplate with expressive ranges and progressions.",
                theory = """
                    • `1..5` -> `1, 2, 3, 4, 5` (inclusive at both ends)
                    • `1 until 5` or `1..<5` (Kotlin 1.9+) -> `1, 2, 3, 4` (excludes upper bound `5` — great for 0-based indices `0..<list.size`!)
                    • `5 downTo 1` -> `5, 4, 3, 2, 1` (descending!)
                    • `0..10 step 2` -> `0, 2, 4, 6, 8, 10` (`step` must always be positive!)
                    • `'a'..'z'` -> Character range!
                    • `x in 1..10` / `x !in 1..10` -> Membership checks.
                """,
                definitions = listOf(
                    "Closed Range (..)" to "Includes both start and end values.",
                    "Progression" to "An arithmetic sequence with a start, end, and step (`downTo`, `step`).",
                ),
                syntax = """
                    val inBounds = index in 0..<size
                    for (n in 10 downTo 2 step 2) { ... }
                """,
                syntaxSymbols = listOf(
                    ".." to "Inclusive range.",
                    "..< / until" to "Half-open range excluding the upper bound.",
                    "downTo" to "Descending range from higher to lower value.",
                    "step" to "Positive increment/decrement stride.",
                ),
                codeTitle = "Ranges & Progressions Demo",
                filePath = "src/main/kotlin/level02/RangeOperators.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        println("Inclusive 1..5: ${'$'}{(1..5).toList()}")
                        println("Half-open 0..<5: ${'$'}{(0..<5).toList()}")
                        println("Countdown 5 downTo 1: ${'$'}{(5 downTo 1).toList()}")
                        println("Evens 0..10 step 2: ${'$'}{(0..10 step 2).toList()}")

                        val letter = 'K'
                        println("Is 'K' uppercase A..Z? ${'$'}{letter in 'A'..'Z'}")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 builds an inclusive range `1..5`.",
                    "Line 3 builds an open-ended range `0..<5` (0 through 4).",
                    "Line 4 builds a descending progression `5 downTo 1`.",
                    "Line 5 skips by 2 across `0..10`.",
                    "Lines 7–8 test character range membership with `in 'A'..'Z'`.",
                ),
                expectedOutput = """
                    Inclusive 1..5: [1, 2, 3, 4, 5]
                    Half-open 0..<5: [0, 1, 2, 3, 4]
                    Countdown 5 downTo 1: [5, 4, 3, 2, 1]
                    Evens 0..10 step 2: [0, 2, 4, 6, 8, 10]
                    Is 'K' uppercase A..Z? true
                """,
                androidExample = null,
                realWorldUseCase = "Validating input limits (`age in 1..120`), iterating list indices (`0..<items.size`), and pagination windows.",
                commonMistakes = listOf(
                    "Writing `5..1` expecting a countdown—`5..1` is an *empty* range! You MUST use `5 downTo 1`.",
                    "Passing a negative number to `step` (`step -1` throws `IllegalArgumentException`).",
                ),
                debuggingGuide = listOf(
                    "If a `for (i in a..b)` loop executes 0 times unexpectedly, check if `a > b` (use `downTo` for descending).",
                ),
                exerciseTitle = "Odd Countdown",
                exercisePrompt = "Print all odd numbers from 9 down to 1 using `downTo` and `step`.",
                exerciseStarterCode = """
                    fun main() {
                        // Loop 9 downTo 1 step 2
                    }
                """,
                exerciseHint = "Use `for (n in 9 downTo 1 step 2) println(n)`.",
                exerciseSolution = """
                    fun main() {
                        for (n in 9 downTo 1 step 2) {
                            println(n)
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`..` is inclusive; `..<` / `until` exclude the upper bound.",
                    "Use `downTo` for descending ranges and positive `step` values.",
                ),
                references = listOf("Next Module: for Loops, Multiplication Table & Factorial"),
                topics = listOf(
                    "Range Operators" to "`..`, `until`, `..<`, `downTo`, `step`, and `in`/`!in`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How many times does `for (i in 5..1) print(i)` execute?",
                        options = listOf("5 times", "4 times", "0 times (empty range)", "Infinite loop"),
                        correctIndices = setOf(2),
                        explanation = "`5..1` is an ascending range where start > end, so it is empty. Use `5 downTo 1` to count downward.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which range excludes the number `10`?",
                        options = listOf("1..10", "1 until 10", "10 downTo 1", "1..10 step 1"),
                        correctIndices = setOf(1),
                        explanation = "`until` (and `..<`) is half-open and excludes the upper bound `10`.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 8,
            title = "Range Operators",
            description = "Inclusive ranges, half-open ranges, descending progressions, steps, and membership checks.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module09(): CourseModule {
        val modId = "kt-level-02-module-09"
        val l1 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-030",
                moduleId = modId,
                orderIndex = 1,
                title = "for Loops & Practical Program: Multiplication Table",
                shortDescription = "Iterate over ranges and collections with for loops and build a Multiplication Table generator.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Iterate over ranges, lists, and indexed collections (`withIndex()`, `indices`) using `for`.",
                    "Implement a formatted Multiplication Table program.",
                ),
                introduction = "`for` loops repeat a block deterministically for each element in a range or collection.",
                theory = """
                    Kotlin's `for` loop iterates anything providing an iterator:
                    • Over a range: `for (i in 1..10) { ... }`
                    • Over a collection: `for (item in items) { ... }`
                    • With index and value: `for ((index, item) in items.withIndex()) { ... }`
                """,
                definitions = listOf(
                    "Iteration" to "One complete pass through the body of a loop.",
                    "withIndex()" to "Collection helper yielding `(index, value)` pairs for destructuring in a `for` loop.",
                ),
                syntax = """
                    for (multiplier in 1..10) {
                        println("${'$'}number x ${'$'}multiplier = ${'$'}{number * multiplier}")
                    }
                """,
                syntaxSymbols = listOf(
                    "in" to "Reads each sequential element from a range or collection.",
                ),
                codeTitle = "Practical Program: Multiplication Table",
                filePath = "src/main/kotlin/level02/MultiplicationTable.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun printMultiplicationTable(number: Int, limit: Int = 10) {
                        println("--- Table of ${'$'}number ---")
                        for (i in 1..limit) {
                            println("${'$'}number x ${'$'}i = ${'$'}{number * i}")
                        }
                    }

                    fun main() {
                        printMultiplicationTable(7, 5)

                        val topics = listOf("Ranges", "for Loop", "Tables")
                        for ((index, topic) in topics.withIndex()) {
                            println("[${'$'}{index + 1}] ${'$'}topic")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–6 define `printMultiplicationTable` looping `i` from `1` through `limit`.",
                    "Line 4 formats and prints each product.",
                    "Line 9 generates the 7-times table up to 5.",
                    "Lines 11–14 iterate `topics` with their 0-based index via `withIndex()`.",
                ),
                expectedOutput = """
                    --- Table of 7 ---
                    7 x 1 = 7
                    7 x 2 = 14
                    7 x 3 = 21
                    7 x 4 = 28
                    7 x 5 = 35
                    [1] Ranges
                    [2] for Loop
                    [3] Tables
                """,
                androidExample = null,
                realWorldUseCase = "Processing lists of API items, aggregating cart totals, and printing tabular reports.",
                commonMistakes = listOf(
                    "Using `0..list.size` instead of `0..<list.size` or `list.indices`—causes `IndexOutOfBoundsException` on the final element.",
                ),
                debuggingGuide = listOf(
                    "Prefer `for (item in list)` or `list.withIndex()` instead of manual index arithmetic to avoid off-by-one bugs.",
                ),
                exerciseTitle = "Sum of 1 to N",
                exercisePrompt = "Use a `for` loop to compute the sum of integers from `1` to `10` (`55`).",
                exerciseStarterCode = """
                    fun main() {
                        var sum = 0
                        // Add 1..10 using for loop
                        println("Sum = ${'$'}sum")
                    }
                """,
                exerciseHint = "Write `for (i in 1..10) { sum += i }`.",
                exerciseSolution = """
                    fun main() {
                        var sum = 0
                        for (i in 1..10) {
                            sum += i
                        }
                        println("Sum = ${'$'}sum")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin `for` iterates ranges, collections, and `withIndex()` cleanly.",
                    "Use `..<` or `indices` to avoid off-by-one indexing errors.",
                ),
                references = listOf("Next Lesson: Practical Program — Factorial Calculation"),
                topics = listOf(
                    "for Loops" to "Looping over ranges, collections, and `withIndex()`.",
                    "Multiplication Table" to "Deterministic table generation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `var s = 0; for (i in 1..4) s += i; println(s)` print?",
                        options = listOf("6", "10", "4", "15"),
                        correctIndices = setOf(1),
                        explanation = "1 + 2 + 3 + 4 = 10.",
                    ),
                ),
                nextLessonId = "kt-lesson-031",
            )
        )

        val l2 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-031",
                moduleId = modId,
                orderIndex = 2,
                title = "Practical Program: Factorial Calculation with Loops",
                shortDescription = "Compute factorials iteratively using Long accumulators and handle 0! and negative input guards.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Use an accumulator variable inside a `for` loop to compute `n!`.",
                    "Guard negative inputs and use `Long` to delay integer overflow.",
                ),
                introduction = "Accumulating products inside a loop—such as `n! = 1 * 2 * ... * n`—is a foundational algorithmic pattern.",
                theory = """
                    Factorial Definition:
                    • `0! = 1` (by mathematical definition)
                    • `n! = 1 * 2 * 3 * ... * n` for `n >= 1`
                    • Undefined for negative integers (`n < 0`).

                    Because factorials grow rapidly (`13!` already overflows 32-bit `Int`, whereas `20!` fits in 64-bit `Long`), always accumulate into a `Long` initialized to `1L`.
                """,
                definitions = listOf(
                    "Accumulator" to "A `var` initialized to an identity value (`0` for sums, `1L` for products) updated on each loop pass.",
                ),
                syntax = """
                    var result = 1L
                    for (i in 2..n) {
                        result *= i
                    }
                """,
                syntaxSymbols = listOf(
                    "*=" to "Multiplies the accumulator by `i` on each iteration.",
                ),
                codeTitle = "Practical Program: Factorial Calculator",
                filePath = "src/main/kotlin/level02/FactorialCalculator.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun factorial(n: Int): Long? {
                        if (n < 0 || n > 20) return null // Prevent negative & Long overflow
                        var result = 1L
                        for (i in 2..n) {
                            result *= i
                        }
                        return result
                    }

                    fun main() {
                        for (n in listOf(-1, 0, 1, 5, 10)) {
                            val fact = factorial(n)
                            println("${'$'}n! = ${'$'}{fact ?: "Out of supported range (0..20)"}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 2 rejects negative values and `> 20` (which overflows 64-bit `Long`).",
                    "Line 3 initializes `result` to `1L` (which automatically covers `0!` and `1!`).",
                    "Lines 4–6 multiply `2..n` into `result` (`2..0` is empty, leaving `1L`).",
                    "Lines 11–14 print results for `-1`, `0`, `1`, `5`, and `10`.",
                ),
                expectedOutput = """
                    -1! = Out of supported range (0..20)
                    0! = 1
                    1! = 1
                    5! = 120
                    10! = 3628800
                """,
                androidExample = null,
                realWorldUseCase = "Combinatorics, probability formulas, and iterative accumulator patterns.",
                commonMistakes = listOf(
                    "Initializing `var result = 0` for a product—multiplying anything by `0` keeps the result `0` forever!",
                    "Using `Int` instead of `Long`, causing `13!` to overflow silently.",
                ),
                debuggingGuide = listOf(
                    "If product accumulation always returns `0`, check the initial value (`1L`, not `0`).",
                ),
                exerciseTitle = "Power Calculator (base^exponent)",
                exercisePrompt = "Compute `power(base: Int, exp: Int): Long` using a `for` loop and a `1L` accumulator.",
                exerciseStarterCode = """
                    fun power(base: Int, exp: Int): Long {
                        var result = 1L
                        // Multiply base exp times
                        return result
                    }

                    fun main() {
                        println(power(2, 5))
                    }
                """,
                exerciseHint = "Loop `for (i in 1..exp) result *= base`.",
                exerciseSolution = """
                    fun power(base: Int, exp: Int): Long {
                        var result = 1L
                        for (i in 1..exp) {
                            result *= base
                        }
                        return result
                    }

                    fun main() {
                        println(power(2, 5))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Multiplicative accumulators start at `1L`, additive accumulators start at `0`.",
                    "Guard boundaries (`0!` and overflow limits) cleanly.",
                ),
                references = listOf("Next Module: while Loops & Number Guessing Logic"),
                topics = listOf(
                    "Factorial Calculation" to "Loop accumulators, `0!`, and `Long` overflow prevention.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What must the accumulator variable be initialized to when computing factorial?",
                        options = listOf("0", "1L", "-1", "n"),
                        correctIndices = setOf(1),
                        explanation = "Multiplying by `1L` preserves the product and handles `0! == 1` automatically.",
                    ),
                ),
                previousLessonId = "kt-lesson-030",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 9,
            title = "for Loops",
            description = "Iterating ranges and collections, Multiplication Table, and iterative Factorial calculation.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l1, l2),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-02-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-032",
                moduleId = modId,
                orderIndex = 1,
                title = "while Loops & Practical Program: Number Guessing Logic",
                shortDescription = "Repeat work while a condition remains true and build a Number Guessing loop.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Use `while` loops when the exact iteration count is not known upfront.",
                    "Ensure loop state advances toward termination to prevent infinite loops.",
                    "Implement deterministic Number Guessing feedback logic.",
                ),
                introduction = "When you don't know beforehand how many attempts a task will take—such as guessing a secret number or polling until a queue empties—`while` is the right loop.",
                theory = """
                    A `while (condition)` loop checks `condition` BEFORE each pass:
                    • If `condition` is initially `false`, the loop body executes 0 times.
                    • Inside the loop body, variables involved in `condition` MUST change so the loop eventually terminates.
                """,
                definitions = listOf(
                    "Pre-Test Loop" to "A loop (`while`) that evaluates its condition before running each iteration.",
                    "Infinite Loop" to "A loop whose condition never becomes `false`.",
                ),
                syntax = """
                    while (attempts < maxAttempts && !found) {
                        attempts++
                    }
                """,
                syntaxSymbols = listOf(
                    "while (cond)" to "Repeats body as long as `cond` evaluates to `true`.",
                ),
                codeTitle = "Practical Program: Number Guessing Logic",
                filePath = "src/main/kotlin/level02/NumberGuessing.kt",
                projectSetupNotes = "Standard Kotlin file simulating deterministic guesses cleanly without blocking stdin.",
                sourceCode = """
                    fun playGuessingSession(secret: Int, guesses: List<Int>) {
                        var index = 0
                        var solved = false

                        while (index < guesses.size && !solved) {
                            val guess = guesses[index]
                            val attemptNumber = index + 1
                            when {
                                guess < secret -> println("Attempt ${'$'}attemptNumber (${'$'}guess): Too low")
                                guess > secret -> println("Attempt ${'$'}attemptNumber (${'$'}guess): Too high")
                                else -> {
                                    println("Attempt ${'$'}attemptNumber (${'$'}guess): Correct!")
                                    solved = true
                                }
                            }
                            index++
                        }

                        if (!solved) {
                            println("Out of guesses. Secret was ${'$'}secret")
                        }
                    }

                    fun main() {
                        playGuessingSession(secret = 42, guesses = listOf(20, 60, 42, 50))
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–3 track the current guess `index` and whether `solved` is reached.",
                    "Line 5 runs the `while` loop until guesses run out OR `solved` becomes `true`.",
                    "Lines 8–15 compare `guess` against `secret` and give Too low / Too high / Correct! feedback.",
                    "Line 16 increments `index` so the loop always terminates.",
                    "Line 25 passes a list of guesses—notice `50` is never reached because `42` sets `solved = true`.",
                ),
                expectedOutput = """
                    Attempt 1 (20): Too low
                    Attempt 2 (60): Too high
                    Attempt 3 (42): Correct!
                """,
                androidExample = null,
                realWorldUseCase = "Retry loops with max-attempt caps, binary search bounds (`while (low <= high)`), and queue draining.",
                commonMistakes = listOf(
                    "Forgetting `index++` inside a `while` loop, creating an infinite loop.",
                ),
                debuggingGuide = listOf(
                    "If a `while` loop hangs, print the condition variables at the top of each iteration and verify progress toward termination.",
                ),
                exerciseTitle = "Digit Counter with while",
                exercisePrompt = "Count how many digits are in a positive integer `n = 9482` by repeatedly dividing `n /= 10` in a `while (n > 0)` loop.",
                exerciseStarterCode = """
                    fun main() {
                        var n = 9482
                        var digits = 0
                        // Count digits using while
                        println("Digits: ${'$'}digits")
                    }
                """,
                exerciseHint = "Inside `while (n > 0)`, run `n /= 10; digits++`.",
                exerciseSolution = """
                    fun main() {
                        var n = 9482
                        var digits = 0
                        while (n > 0) {
                            n /= 10
                            digits++
                        }
                        println("Digits: ${'$'}digits")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`while` tests its condition before every iteration (0 or more runs).",
                    "Always advance loop state so termination is guaranteed.",
                ),
                references = listOf("Next Module: do-while Loops"),
                topics = listOf(
                    "while Loops" to "Pre-test iteration and termination guarantees.",
                    "Number Guessing Logic" to "Stateful multi-attempt feedback loop.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the minimum number of times a `while` loop body can execute?",
                        options = listOf("1", "0", "2", "Depends on `break`"),
                        correctIndices = setOf(1),
                        explanation = "Because `while` checks its condition before entering the body, if the condition starts `false`, the body runs `0` times.",
                    ),
                ),
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-02",
            orderIndex = 10,
            title = "while Loops",
            description = "Pre-test while loops, termination guards, and Number Guessing game logic.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
