package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level3ContentPart2 {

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
        val modId = "kt-level-03-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-052",
                moduleId = modId,
                orderIndex = 1,
                title = "when with Multiple Conditions & Leap Year Checker",
                shortDescription = "Group multiple matching values on a single comma-separated `when` branch and validate leap years.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Combine multiple matching cases on one line using commas inside `when`.",
                    "Eliminate duplicate branch code cleanly.",
                    "Implement an accurate Gregorian Leap Year Checker.",
                ),
                introduction = "When several distinct values—such as `\"Sat\", \"Sun\"` or `4, 6, 9, 11` (30-day months)—share the exact same logic, Kotlin lets you list them comma-separated on a single branch.",
                theory = """
                    Comma-separated branch patterns (`4, 6, 9, 11 -> 30`) behave like logical OR (`||`) against the `when` subject without repeating code.

                    Practical Program — Leap Year Checker:
                    A Gregorian year `y` (`y > 0`) is a leap year if:
                    • Divisible by `400`, OR
                    • Divisible by `4` AND NOT divisible by `100` (`(y % 4 == 0 && y % 100 != 0) || (y % 400 == 0)`).
                    For example, `2000` is a leap year (`% 400 == 0`), `1900` is NOT (`% 100 == 0`), and `2024` IS (`% 4 == 0`). Combining `when` for month-days with leap-year rules accurately computes February (`28` vs `29` days)!
                """,
                definitions = listOf(
                    "Multi-Value Branch" to "Listing multiple candidate constants separated by commas (`a, b, c -> ...`) on one `when` branch.",
                ),
                syntax = """
                    when (month) {
                        1, 3, 5, 7, 8, 10, 12 -> 31
                        4, 6, 9, 11 -> 30
                        2 -> if (isLeapYear) 29 else 28
                        else -> -1
                    }
                """,
                syntaxSymbols = listOf(
                    "a, b, c ->" to "Matches if subject equals `a` OR `b` OR `c`.",
                ),
                codeTitle = "Practical Program 8: Leap Year & Calendar Days Checker",
                filePath = "src/main/kotlin/level03/LeapYearChecker.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun isLeapYear(year: Int): Boolean {
                        if (year <= 0) return false
                        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)
                    }

                    fun daysInMonth(month: Int, year: Int): String {
                        if (year <= 0 || month !in 1..12) {
                            return "Invalid calendar date: month=${'$'}month, year=${'$'}year"
                        }
                        val leap = isLeapYear(year)
                        val days = when (month) {
                            1, 3, 5, 7, 8, 10, 12 -> 31
                            4, 6, 9, 11 -> 30
                            2 -> if (leap) 29 else 28
                            else -> 0
                        }
                        return "Year ${'$'}year (leap=${'$'}leap), Month ${'$'}month -> ${'$'}days days"
                    }

                    fun main() {
                        println(daysInMonth(2, 2024))
                        println(daysInMonth(2, 1900))
                        println(daysInMonth(2, 2000))
                        println(daysInMonth(4, 2025))
                        println(daysInMonth(13, 2025))
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 verify positive `year` and apply the Gregorian 400 / 4 & !100 leap rule.",
                    "Lines 7–9 validate calendar inputs (`year > 0` and `month in 1..12`).",
                    "Lines 12–13 group all 31-day months and all 30-day months cleanly using comma lists.",
                    "Line 14 pairs February (`2`) with `isLeapYear(year)` to pick `29` vs `28`.",
                ),
                expectedOutput = """
                    Year 2024 (leap=true), Month 2 -> 29 days
                    Year 1900 (leap=false), Month 2 -> 28 days
                    Year 2000 (leap=true), Month 2 -> 29 days
                    Year 2025 (leap=false), Month 4 -> 30 days
                    Invalid calendar date: month=13, year=2025
                """,
                androidExample = null,
                realWorldUseCase = "Calendar date pickers, billing cycle calculators, and subscription renewal date validation.",
                commonMistakes = listOf(
                    "Checking only `year % 4 == 0`, which wrongly flags century years like `1900` as leap years!",
                    "Using `||` instead of commas inside `when (month) { 4, 6 -> ... }` (recall `4 || 6` does not compile on `Int`s!).",
                ),
                debuggingGuide = listOf(
                    "Always include `1900` (non-leap century) and `2000` (leap 400-century) in leap-year unit tests.",
                ),
                exerciseTitle = "Weekend vs Weekday Classifier",
                exercisePrompt = "Use comma-separated branches in `when (day)` to return `\"Weekend\"` for `\"Sat\", \"Sun\"` and `\"Weekday\"` for `\"Mon\", \"Tue\", \"Wed\", \"Thu\", \"Fri\"`.",
                exerciseStarterCode = """
                    fun classifyDay(day: String): String {
                        // Use comma-separated when branches
                        return ""
                    }

                    fun main() {
                        println(classifyDay("Sat"))
                        println(classifyDay("Wed"))
                    }
                """,
                exerciseHint = "Put `\"Sat\", \"Sun\" -> \"Weekend\"` in `when (day)`.",
                exerciseSolution = """
                    fun classifyDay(day: String): String = when (day) {
                        "Sat", "Sun" -> "Weekend"
                        "Mon", "Tue", "Wed", "Thu", "Fri" -> "Weekday"
                        else -> "Unknown day"
                    }

                    fun main() {
                        println(classifyDay("Sat"))
                        println(classifyDay("Wed"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Comma-separated `when` branches group shared outcomes cleanly.",
                    "Gregorian leap year logic requires `(year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)`.",
                ),
                references = listOf("Next Module: `when` Without an Argument (`kt-level-03-module-10`)"),
                topics = listOf(
                    "Comma-Separated when Branches" to "Grouping multiple values on one line cleanly.",
                    "Leap Year Checker" to "Century-accurate leap year and month-length evaluation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which year is NOT a leap year under the Gregorian calendar?",
                        options = listOf("2024", "2000", "1900", "2040"),
                        correctIndices = setOf(2),
                        explanation = "`1900` is divisible by `100` but NOT by `400`, so it has `365` days.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `when (month) { 4 || 6 -> 30 }` fail to compile?",
                        options = listOf(
                            "`||` works only on `Boolean`, whereas `when` multi-match syntax uses commas (`4, 6 -> 30`)",
                            "`30` must be a String",
                            "`month` cannot be `Int`",
                            "Missing semicolon",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Use commas (`4, 6 -> 30`) inside `when` with a subject.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `daysInMonth(2, 2000)` report for February days?",
                        options = listOf("28", "29", "30", "Invalid"),
                        correctIndices = setOf(1),
                        explanation = "`2000 % 400 == 0`, so `2000` is a leap year with `29` days in February.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: You can mix comma-separated constants with an `else` branch in the same `when`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Every value not matched by explicit branches falls cleanly to `else`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What happens if `year = 0` or `year = -400` is passed to `isLeapYear(year)`?",
                        options = listOf(
                            "Returns `true`",
                            "Guarded at line 2 to return `false`",
                            "Throws ArithmeticException",
                            "Never terminates",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`if (year <= 0) return false` enforces valid positive calendar years.",
                    ),
                ),
                previousLessonId = "kt-lesson-051",
                nextLessonId = "kt-lesson-053",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 9,
            title = "when with Multiple Conditions",
            description = "Combine comma-separated `when` matches and build an accurate Leap Year Checker.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-03-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-053",
                moduleId = modId,
                orderIndex = 2,
                title = "when Without an Argument & Electricity Bill Calculator",
                shortDescription = "Replace sprawling `else-if` chains with argumentless `when { ... }` Boolean branches.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Use argumentless `when { cond -> ... }` cleanly for unrelated or slab-based Boolean conditions.",
                    "Understand progressive utility slab billing calculations.",
                    "Implement a validated Electricity Bill Calculator.",
                ),
                introduction = "What if different branches need complex comparisons (`units <= 100`, `isLate && balance > 0`) rather than equality against one variable? Argumentless `when { ... }` evaluates arbitrary Boolean conditions in clean vertical order.",
                theory = """
                    `when { ... }` (with NO parentheses) acts as a clean, idiomatic replacement for long `if / else if / else` chains. Each branch condition must evaluate to a `Boolean`.

                    Practical Program — Progressive Electricity Bill Calculator:
                    Utility billing uses *progressive slabs* rather than charging a single flat rate on all units:
                    • First `100` units (`0..100`): ₹`3.0` / unit
                    • Next `100` units (`101..200`): ₹`5.0` / unit
                    • Next `100` units (`201..300`): ₹`7.0` / unit
                    • Above `300` units: ₹`10.0` / unit
                    Plus a fixed meter charge (₹`50.0`) after validating `units >= 0`.
                """,
                definitions = listOf(
                    "Argumentless when" to "A `when { }` block with no subject parameter, where each branch evaluates an independent Boolean condition.",
                    "Progressive Slab Rate" to "Billing where each usage bracket pays its respective unit tariff rather than applying the highest rate to all earlier units.",
                ),
                syntax = """
                    val slabName = when {
                        units < 0 -> "Invalid"
                        units <= 100 -> "Lifeline"
                        units <= 200 -> "Standard"
                        else -> "High Usage"
                    }
                """,
                syntaxSymbols = listOf(
                    "when {" to "Starts an argumentless `when` evaluating arbitrary Boolean predicates top-to-bottom.",
                ),
                codeTitle = "Practical Program 3: Electricity Bill Calculator",
                filePath = "src/main/kotlin/level03/ElectricityBillCalculator.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun calculateElectricityBill(units: Int): String {
                        if (units < 0) {
                            return "Error: Meter reading units cannot be negative (${'$'}units)."
                        }
                        val fixedMeterCharge = 50.0
                        val energyCharge = when {
                            units <= 100 -> units * 3.0
                            units <= 200 -> (100 * 3.0) + ((units - 100) * 5.0)
                            units <= 300 -> (100 * 3.0) + (100 * 5.0) + ((units - 200) * 7.0)
                            else -> (100 * 3.0) + (100 * 5.0) + (100 * 7.0) + ((units - 300) * 10.0)
                        }
                        val totalBill = fixedMeterCharge + energyCharge
                        return "Units: ${'$'}units | Energy: ${'$'}energyCharge + Meter: ${'$'}fixedMeterCharge = Total: ${'$'}totalBill"
                    }

                    fun main() {
                        println(calculateElectricityBill(80))
                        println(calculateElectricityBill(150))
                        println(calculateElectricityBill(250))
                        println(calculateElectricityBill(350))
                        println(calculateElectricityBill(-12))
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–4 guard against negative meter consumption.",
                    "Line 5 sets fixed monthly meter service charge `50.0`.",
                    "Lines 6–11 use argumentless `when { }` to compute progressive slab charges for `<= 100`, `<= 200`, `<= 300`, and `> 300`.",
                    "Line 12 sums meter charge and energy charge, and line 13 formats the itemized receipt.",
                ),
                expectedOutput = """
                    Units: 80 | Energy: 240.0 + Meter: 50.0 = Total: 290.0
                    Units: 150 | Energy: 550.0 + Meter: 50.0 = Total: 600.0
                    Units: 250 | Energy: 1150.0 + Meter: 50.0 = Total: 1200.0
                    Units: 350 | Energy: 2000.0 + Meter: 50.0 = Total: 2050.0
                    Error: Meter reading units cannot be negative (-12).
                """,
                androidExample = null,
                realWorldUseCase = "Progressive tax brackets, electricity/water utility invoicing, and dynamic shipping weight tariffs.",
                commonMistakes = listOf(
                    "Multiplying ALL `350` units by `10.0` (`3500.0`) instead of computing incremental slabs (`100*3 + 100*5 + 100*7 + 50*10`).",
                ),
                debuggingGuide = listOf(
                    "Verify exact slab transition boundaries (`100`, `101`, `200`, `201`)—at `100` vs `101`, total should increase smoothly by a single unit rate (`+5.0`), never jump discontinuously!",
                ),
                exerciseTitle = "Income Tax Slab Evaluator",
                exercisePrompt = "Use argumentless `when { }` on `income`: `0.0` if `<= 250000`, `5%` of amount over `250000` if `<= 500000`, else `12500 + 20%` of amount over `500000`.",
                exerciseStarterCode = """
                    fun calculateTax(income: Double): Double {
                        if (income <= 0.0) return 0.0
                        return when {
                            // Implement slabs
                            else -> 0.0
                        }
                    }

                    fun main() {
                        println(calculateTax(400_000.0))
                        println(calculateTax(600_000.0))
                    }
                """,
                exerciseHint = "First slab `income <= 250_000.0 -> 0.0`, second `income <= 500_000.0 -> (income - 250_000.0) * 0.05`.",
                exerciseSolution = """
                    fun calculateTax(income: Double): Double {
                        if (income <= 0.0) return 0.0
                        return when {
                            income <= 250_000.0 -> 0.0
                            income <= 500_000.0 -> (income - 250_000.0) * 0.05
                            else -> 12_500.0 + (income - 500_000.0) * 0.20
                        }
                    }

                    fun main() {
                        println(calculateTax(400_000.0))
                        println(calculateTax(600_000.0))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Argumentless `when { }` shines for ordered threshold slabs and compound Boolean checks.",
                    "Progressive slabs prevent sudden cliff jumps at boundary thresholds.",
                ),
                references = listOf("Next Module: Range-Based Conditions (`kt-level-03-module-11`)"),
                topics = listOf(
                    "Argumentless when" to "Evaluating arbitrary Boolean conditions in vertical order.",
                    "Electricity Bill Calculator" to "Progressive utility slab billing with fixed charge.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When should you prefer argumentless `when { }` over `when (subject)`?",
                        options = listOf(
                            "Never—they are identical syntax",
                            "When branches test different variables or inequality conditions (`a < b`, `x <= 100 && active`)",
                            "Only inside loops",
                            "Only with enums",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Argumentless `when` lets each branch carry any arbitrary Boolean predicate.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `calculateElectricityBill(150)`, what is `energyCharge`?",
                        options = listOf("750.0", "550.0", "450.0", "600.0"),
                        correctIndices = setOf(1),
                        explanation = "First `100` units at `3.0` (`300.0`) + remaining `50` units at `5.0` (`250.0`) = `550.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Adding parentheses `when () { ... }` is required for argumentless `when`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Omit parentheses completely (`when { ... }`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if an argumentless `when` branch evaluates to an `Int` like `10 -> \"Ten\"`?",
                        options = listOf(
                            "Compiles as equality check",
                            "Compiler error: incompatible types `Int` and `Boolean`",
                            "Prints Ten",
                            "Ignored silently",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Without a subject, every condition before `->` must be a `Boolean` expression.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What happens if `units = 0` in `calculateElectricityBill(0)`?",
                        options = listOf(
                            "Energy charge is `0.0` plus `50.0` meter fee = `50.0`",
                            "Returns error",
                            "Charges `300.0`",
                            "Throws exception",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`0 <= 100` yields `0 * 3.0 = 0.0` energy charge plus the fixed meter fee.",
                    ),
                ),
                previousLessonId = "kt-lesson-052",
                nextLessonId = "kt-lesson-054",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 10,
            title = "when Without an Argument",
            description = "Write clean Boolean-condition tables with an Electricity Bill Calculator.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-03-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-054",
                moduleId = modId,
                orderIndex = 3,
                title = "Range-Based Conditions (`in` & `!in`)",
                shortDescription = "Use `in min..max` and `!in min..max` cleanly inside `if` and `when` branches.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Check numeric and character membership using `in` and `!in`.",
                    "Match inclusive ranges directly inside `when (value)`.",
                ),
                introduction = "Comparing whether a number falls inside bounds with `x >= 1 && x <= 12` works, yet `x in 1..12` reads like plain English—and drops straight into `when`.",
                theory = """
                    Kotlin ranges (`..` inclusive, `..<` half-open) combine with `in` and `!in` for clean interval checks:
                    • `score in 0..100` is equivalent to `score >= 0 && score <= 100`.
                    • `score !in 0..100` is equivalent to `score < 0 || score > 100`.
                    • Inside `when (score)`: `in 90..100 -> "A"` reads cleanly without repeating `score`.
                    • Characters also support ranges: `ch in 'a'..'z'` or `ch in '0'..'9'`.
                """,
                definitions = listOf(
                    "Closed Range (`..`)" to "An interval `[start, endInclusive]` containing both endpoints.",
                    "Membership Check (`in` / `!in`)" to "Checks whether a value lies inside (`in`) or outside (`!in`) a range.",
                ),
                syntax = """
                    when (age) {
                        !in 0..130 -> "Invalid"
                        in 0..12 -> "Child"
                        in 13..19 -> "Teenager"
                        in 20..59 -> "Adult"
                        else -> "Senior"
                    }
                """,
                syntaxSymbols = listOf(
                    "in a..b" to "True if subject satisfies `a <= subject <= b`.",
                    "!in a..b" to "True if subject lies outside `a..b`.",
                ),
                codeTitle = "Range Membership inside when",
                filePath = "src/main/kotlin/level03/RangeConditions.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun inspectCharacter(ch: Char): String = when (ch) {
                        in '0'..'9' -> "'${'$'}ch' is a Digit"
                        in 'a'..'z' -> "'${'$'}ch' is Lowercase"
                        in 'A'..'Z' -> "'${'$'}ch' is Uppercase"
                        else -> "'${'$'}ch' is a Symbol or Whitespace"
                    }

                    fun classifyCreditScore(score: Int): String = when (score) {
                        !in 300..850 -> "Invalid score (${'$'}score)"
                        in 750..850 -> "Excellent (${'$'}score)"
                        in 670..749 -> "Good (${'$'}score)"
                        else -> "Needs Improvement (${'$'}score)"
                    }

                    fun main() {
                        println(inspectCharacter('K'))
                        println(inspectCharacter('7'))
                        println(classifyCreditScore(780))
                        println(classifyCreditScore(250))
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–6 classify characters using inclusive character ranges `'0'..'9'`, `'a'..'z'`, `'A'..'Z'`.",
                    "Lines 8–13 validate credit scores with `!in 300..850` right inside `when (score)`.",
                ),
                expectedOutput = """
                    'K' is Uppercase
                    '7' is a Digit
                    Excellent (780)
                    Invalid score (250)
                """,
                androidExample = null,
                realWorldUseCase = "Password strength character audits, credit score tiering, and port/HTTP status validation (`statusCode in 200..299`).",
                commonMistakes = listOf(
                    "Creating backwards closed ranges like `in 10..1`—that range is EMPTY! Use `downTo` for descending iteration, or keep `min..max` ordered ascending.",
                ),
                debuggingGuide = listOf(
                    "Ensure the left endpoint is `<=` the right endpoint in `in start..end` checks.",
                ),
                exerciseTitle = "HTTP Success Status Helper",
                exercisePrompt = "Write `isHttpSuccess(statusCode: Int): Boolean` returning `statusCode in 200..299`.",
                exerciseStarterCode = """
                    fun isHttpSuccess(statusCode: Int): Boolean = false

                    fun main() {
                        println(isHttpSuccess(204))
                        println(isHttpSuccess(404))
                    }
                """,
                exerciseHint = "Simply check `statusCode in 200..299`.",
                exerciseSolution = """
                    fun isHttpSuccess(statusCode: Int): Boolean = statusCode in 200..299

                    fun main() {
                        println(isHttpSuccess(204))
                        println(isHttpSuccess(404))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`in a..b` and `!in a..b` simplify bounds checking across `Int` and `Char` intervals.",
                ),
                references = listOf("Next Module: Logical Operators in Conditions (`kt-level-03-module-12`)"),
                topics = listOf(
                    "Range Checks" to "Readable interval testing with `in` and `!in`.",
                    "Character & Numeric Ranges" to "Matching digits, letters, and valid tiers cleanly in `when`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(5 in 10..1)` evaluate to?",
                        options = listOf("true", "false", "5", "Throws exception"),
                        correctIndices = setOf(1),
                        explanation = "`10..1` is an empty range (`start > end`), so `5 in 10..1` evaluates to `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which expression equals `code < 200 || code > 299`?",
                        options = listOf("code in 200..299", "code !in 200..299", "code in 299..200", "code == 200..299"),
                        correctIndices = setOf(1),
                        explanation = "`!in` tests exclusion outside the inclusive range `200..299`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `in 'a'..'z'` works on Kotlin `Char` values inside `when`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `Char` implements `Comparable<Char>` and supports character ranges.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which `when` branch fails to cover `score = 100` cleanly?",
                        options = listOf("in 90..100", "in 90 until 100", "in 0..100", "else"),
                        correctIndices = setOf(1),
                        explanation = "`until` is upper-exclusive (`90..99`), skipping `100`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which `..<` range covers indices of a list of size `n` safely?",
                        options = listOf("0..n", "0..<n", "1..n", "0..n+1"),
                        correctIndices = setOf(1),
                        explanation = "`0..<n` runs from `0` through `n - 1` cleanly without off-by-one errors.",
                    ),
                ),
                previousLessonId = "kt-lesson-053",
                nextLessonId = "kt-lesson-055",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 11,
            title = "Range-Based Conditions",
            description = "Write expressive interval and character range conditions with `in` and `!in`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-03-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-055",
                moduleId = modId,
                orderIndex = 4,
                title = "Logical Operators in Conditions & Login Validation",
                shortDescription = "Combine conditions with `&&`, `||`, and `!`, understand short-circuiting, and build a Login Validator.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Apply logical AND (`&&`), OR (`||`), and NOT (`!`) accurately.",
                    "Predict short-circuit evaluation order.",
                    "Build a validated Login Validation Demonstration.",
                ),
                introduction = "Most authentication checks require multiple conditions simultaneously: the username must not be blank AND the password must meet length rules AND the account must not be locked.",
                theory = """
                    Logical operators combine multiple Boolean checks:
                    • `a && b`: True ONLY if both `a` and `b` are `true`. If `a` is `false`, `b` is NOT evaluated (short-circuiting!).
                    • `a || b`: True if EITHER `a` or `b` is `true`. If `a` is `true`, `b` is NOT evaluated.
                    • `!a`: Negates `a` (`!true == false`).

                    Practical Program — Login Validation Demonstration:
                    Check blank email/username, password length (`>= 8`), account-lock status, and exact credential match in secure order.
                """,
                definitions = listOf(
                    "Short-Circuit Evaluation" to "Skipping the right-hand operand of `&&` (when left is `false`) or `||` (when left is `true`).",
                ),
                syntax = """
                    if (!isLocked && username.isNotBlank() && password.length >= 8) {
                        // Proceed with credential check
                    }
                """,
                syntaxSymbols = listOf(
                    "&&" to "Logical AND (short-circuiting).",
                    "||" to "Logical OR (short-circuiting).",
                    "!" to "Logical NOT negation.",
                ),
                codeTitle = "Practical Program 4: Login Validation Demonstration",
                filePath = "src/main/kotlin/level03/LoginValidationDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun validateLogin(
                        username: String,
                        password: String,
                        expectedUser: String,
                        expectedPass: String,
                        isAccountLocked: Boolean,
                    ): String {
                        if (isAccountLocked) {
                            return "Login blocked: Account is locked. Reset password to unlock."
                        }
                        if (username.isBlank() || password.isBlank()) {
                            return "Validation error: Username and password are required."
                        }
                        if (password.length < 8) {
                            return "Validation error: Password must be at least 8 characters."
                        }
                        return if (username == expectedUser && password == expectedPass) {
                            "Login successful! Welcome, ${'$'}username."
                        } else {
                            "Authentication failed: Invalid username or password."
                        }
                    }

                    fun main() {
                        println(validateLogin("", "secret123", "nadia", "kotlinPass1", false))
                        println(validateLogin("nadia", "short", "nadia", "kotlinPass1", false))
                        println(validateLogin("nadia", "kotlinPass1", "nadia", "kotlinPass1", true))
                        println(validateLogin("nadia", "kotlinPass1", "nadia", "kotlinPass1", false))
                    }
                """,
                lineByLine = listOf(
                    "Lines 8–10 check lock status first so locked accounts cannot brute-force passwords.",
                    "Lines 11–13 use `||` to catch empty or whitespace-only username/password inputs.",
                    "Lines 14–16 enforce minimum password length `8`.",
                    "Lines 17–21 use `&&` so both username and password must match simultaneously.",
                ),
                expectedOutput = """
                    Validation error: Username and password are required.
                    Validation error: Password must be at least 8 characters.
                    Login blocked: Account is locked. Reset password to unlock.
                    Login successful! Welcome, nadia.
                """,
                androidExample = """
                    // Compose login form submit button enable rule:
                    val canSubmit = email.isNotBlank() && password.length >= 8 && !isLoading
                    Button(onClick = onSubmit, enabled = canSubmit) { Text("Sign In") }
                """,
                realWorldUseCase = "Mobile authentication forms, permission gates, and feature-flag evaluations.",
                commonMistakes = listOf(
                    "Writing `if (user == expectedUser || pass == expectedPass)` on login—that lets an attacker in with just the username!",
                ),
                debuggingGuide = listOf(
                    "Verify De Morgan's Law when negating conditions: `!(a && b)` equals `(!a || !b)`.",
                ),
                exerciseTitle = "Form Submit Button Guard",
                exercisePrompt = "Write `isFormReady(email: String, acceptedTerms: Boolean, isSubmitting: Boolean): Boolean` returning `true` only when `email.contains(\"@\")`, `acceptedTerms` is `true`, and `isSubmitting` is `false`.",
                exerciseStarterCode = """
                    fun isFormReady(email: String, acceptedTerms: Boolean, isSubmitting: Boolean): Boolean = false

                    fun main() {
                        println(isFormReady("a@b.com", true, false))
                        println(isFormReady("a@b.com", true, true))
                    }
                """,
                exerciseHint = "Combine `email.contains(\"@\") && acceptedTerms && !isSubmitting`.",
                exerciseSolution = """
                    fun isFormReady(email: String, acceptedTerms: Boolean, isSubmitting: Boolean): Boolean =
                        email.contains("@") && acceptedTerms && !isSubmitting

                    fun main() {
                        println(isFormReady("a@b.com", true, false))
                        println(isFormReady("a@b.com", true, true))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`&&` requires every condition to pass; `||` requires at least one.",
                    "Short-circuiting prevents unnecessary evaluation once the answer is determined.",
                ),
                references = listOf("Next Module: Compound Boolean Expressions (`kt-level-03-module-13`)"),
                topics = listOf(
                    "Logical Operators" to "`&&`, `||`, `!` and short-circuit order.",
                    "Login Validation" to "Validating lock status, blank fields, length, and credential pairs.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `if (text != null && text.isNotBlank())`, why doesn't `text.isNotBlank()` crash when `text` is `null`?",
                        options = listOf(
                            "Kotlin ignores nulls everywhere",
                            "Short-circuiting skips evaluating the right side when `text != null` is `false`",
                            "`isNotBlank()` is static",
                            "Right side evaluates first",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`&&` skips the right expression immediately when the left operand is `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is the result of `true || false && false` (noting `&&` has higher precedence than `||`)?",
                        options = listOf("false", "true", "Compile error", "null"),
                        correctIndices = setOf(1),
                        explanation = "`false && false` is `false`; then `true || false` yields `true`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: By De Morgan's Law, `!(a || b)` equals `!a && !b`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Negating an OR turns it into an AND of negated terms.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What critical security flaw appears in `if (user == expected || pass == expected)`?",
                        options = listOf(
                            "Allows sign-in if ONLY the username matches without checking password",
                            "Kotlin forbids `||` on Strings",
                            "Strings require `===`",
                            "Missing return type",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Authentication must require BOTH conditions (`&&`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `validateLogin`, why check `isBlank()` instead of `isEmpty()`?",
                        options = listOf(
                            "`isBlank()` catches whitespace-only strings like `\"   \"` as well as `\"\"`",
                            "`isEmpty()` causes runtime crashes",
                            "`isBlank()` measures password length",
                            "They are identical",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`\"   \".isEmpty()` is `false`, whereas `\"   \".isBlank()` is `true`.",
                    ),
                ),
                previousLessonId = "kt-lesson-054",
                nextLessonId = "kt-lesson-056",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 12,
            title = "Logical Operators in Conditions",
            description = "Master `&&`, `||`, `!` and implement a complete Login Validation Demonstration.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-03-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-056",
                moduleId = modId,
                orderIndex = 5,
                title = "Compound Boolean Expressions & Scholarship Eligibility",
                shortDescription = "Use explicit parentheses to govern operator precedence (`&&` vs `||`) in complex multi-rule eligibility systems.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Recognize why parentheses eliminate ambiguity in mixed `&&` and `||` expressions.",
                    "Name sub-conditions into clear Boolean `val` variables.",
                    "Implement a Student Scholarship Eligibility System.",
                ),
                introduction = "Whenever a business rule mixes 'AND' with 'OR'—for instance, 'GPA >= 3.5 AND (low family income OR national sports merit)'—omitting parentheses creates subtle, expensive bugs.",
                theory = """
                    Kotlin evaluates `&&` BEFORE `||` (just like `*` before `+` in arithmetic).
                    Writing `hasGpa && hasLowIncome || hasSportsAward` parses as `(hasGpa && hasLowIncome) || hasSportsAward`, accidentally granting full scholarships to students with a failing GPA just because they have a sports award!

                    Always group mixed `&&`/`||` conditions with explicit parentheses AND extract readable intermediate Boolean `val`s.

                    Practical Program — Student Scholarship Eligibility System:
                    Requires: valid inputs (`gpa in 0.0..4.0`, `attendance in 0..100`, `income >= 0`), minimum attendance `>= 75%`, AND (`gpa >= 3.7` OR (`gpa >= 3.2 && annualIncome <= 400_000`)).
                """,
                definitions = listOf(
                    "Operator Precedence" to "The priority order governing which operators bind tighter (`!` -> relational -> `&&` -> `||`).",
                    "Explaining Variable" to "A descriptive `val` boolean (`val meetsAcademicMerit = ...`) that makes compound logic self-documenting.",
                ),
                syntax = """
                    val eligible = isEnrolled && (meetsMerit || (meetsNeedGpa && isLowIncome))
                """,
                syntaxSymbols = listOf(
                    "( ... )" to "Forces explicit grouping regardless of operator precedence.",
                ),
                codeTitle = "Practical Program 10: Student Scholarship Eligibility System",
                filePath = "src/main/kotlin/level03/ScholarshipEligibility.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun evaluateScholarship(
                        student: String,
                        gpa: Double,
                        attendancePercent: Int,
                        familyIncome: Double,
                    ): String {
                        if (gpa !in 0.0..4.0 || attendancePercent !in 0..100 || familyIncome < 0.0) {
                            return "Invalid applicant record for ${'$'}student."
                        }
                        val hasRequiredAttendance = attendancePercent >= 75
                        val fullMeritTier = gpa >= 3.7
                        val needCumMeritTier = (gpa >= 3.2) && (familyIncome <= 400_000.0)

                        return when {
                            !hasRequiredAttendance ->
                                "${'$'}student: Ineligible (attendance ${'$'}attendancePercent% < 75%)"
                            fullMeritTier ->
                                "${'$'}student: Eligible for 100% Merit Scholarship"
                            needCumMeritTier ->
                                "${'$'}student: Eligible for 50% Need-Cum-Merit Scholarship"
                            else ->
                                "${'$'}student: Not eligible under current criteria"
                        }
                    }

                    fun main() {
                        println(evaluateScholarship("Ananya", 3.85, 88, 900_000.0))
                        println(evaluateScholarship("Dev", 3.35, 82, 320_000.0))
                        println(evaluateScholarship("Sam", 3.9, 60, 250_000.0))
                        println(evaluateScholarship("Ria", 2.9, 90, 200_000.0))
                    }
                """,
                lineByLine = listOf(
                    "Lines 7–9 validate domain ranges for GPA (`0.0..4.0`), attendance (`0..100`), and non-negative income.",
                    "Lines 10–12 capture compound criteria into self-documenting Boolean `val`s with explicit parentheses.",
                    "Lines 14–23 evaluate attendance gate first, then merit tier, then need-cum-merit tier.",
                ),
                expectedOutput = """
                    Ananya: Eligible for 100% Merit Scholarship
                    Dev: Eligible for 50% Need-Cum-Merit Scholarship
                    Sam: Ineligible (attendance 60% < 75%)
                    Ria: Not eligible under current criteria
                """,
                androidExample = null,
                realWorldUseCase = "Insurance underwriting rules, university grant rules, and multi-condition e-commerce coupon stacking.",
                commonMistakes = listOf(
                    "Combining 5 relational/logical operators in a single unparenthesized line.",
                ),
                debuggingGuide = listOf(
                    "Log each explaining boolean (`hasRequiredAttendance`, `fullMeritTier`, `needCumMeritTier`) to pinpoint immediately which rule rejected an applicant.",
                ),
                exerciseTitle = "Loan Approval Compound Rule",
                exercisePrompt = "Grant a loan only when `creditScore >= 700 && (annualIncome >= 500_000 || hasCollateral)`.",
                exerciseStarterCode = """
                    fun isLoanApproved(creditScore: Int, annualIncome: Int, hasCollateral: Boolean): Boolean {
                        return false
                    }

                    fun main() {
                        println(isLoanApproved(720, 300_000, true))
                        println(isLoanApproved(650, 900_000, true))
                    }
                """,
                exerciseHint = "Wrap `(annualIncome >= 500_000 || hasCollateral)` in parentheses.",
                exerciseSolution = """
                    fun isLoanApproved(creditScore: Int, annualIncome: Int, hasCollateral: Boolean): Boolean =
                        creditScore >= 700 && (annualIncome >= 500_000 || hasCollateral)

                    fun main() {
                        println(isLoanApproved(720, 300_000, true))
                        println(isLoanApproved(650, 900_000, true))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Parenthesize mixed `&&` and `||` expressions explicitly.",
                    "Use explaining `val` booleans to keep complex business rules clear and testable.",
                ),
                references = listOf("Next Module: Conditional Validation (`kt-level-03-module-14`)"),
                topics = listOf(
                    "Operator Precedence" to "Parenthesizing mixed `&&` and `||` rules.",
                    "Scholarship Eligibility System" to "Multi-rule GPA, attendance, and income evaluation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Evaluate: `false && true || true` vs `false && (true || true)`.",
                        options = listOf("Both false", "Both true", "First is true, second is false", "First is false, second is true"),
                        correctIndices = setOf(2),
                        explanation = "Without parentheses, `(false && true) || true` is `true`! With parentheses, `false && true` is `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which operator binds tightest among `!`, `&&`, `||`?",
                        options = listOf("||", "&&", "!", "All bind equally left-to-right"),
                        correctIndices = setOf(2),
                        explanation = "Unary NOT (`!`) has highest precedence, followed by `&&`, then `||`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Extracting `val fullMeritTier = gpa >= 3.7` makes compound conditions easier to debug and maintain.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Named intermediate booleans document intent and allow easy inspection.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "In `evaluateScholarship`, what happens to an applicant with `gpa = 3.9` and `attendance = 60`?",
                        options = listOf(
                            "Receives 100% Merit Scholarship",
                            "Rejected cleanly because `!hasRequiredAttendance` is checked first",
                            "Receives 50% Scholarship",
                            "Returns Invalid record",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Attendance `>= 75%` is a mandatory prerequisite checked ahead of merit tiers.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What range syntax validated GPA in `evaluateScholarship`?",
                        options = listOf("gpa !in 0.0..4.0", "gpa != 4.0", "gpa > 0.0", "gpa < 4.0"),
                        correctIndices = setOf(0),
                        explanation = "`gpa !in 0.0..4.0` concisely rejects both negative GPAs and values above `4.0`.",
                    ),
                ),
                previousLessonId = "kt-lesson-055",
                nextLessonId = "kt-lesson-057",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 13,
            title = "Compound Boolean Expressions",
            description = "Master operator precedence and build a Student Scholarship Eligibility System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-03-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-057",
                moduleId = modId,
                orderIndex = 6,
                title = "Conditional Validation & Defensive Input Guards",
                shortDescription = "Protect functions from invalid state, blanks, out-of-range values, and boundary defects before running core logic.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Design fail-fast input validation pipelines using conditionals.",
                    "Distinguish Kotlin `require(...)` from `if-else` user-friendly validation results.",
                ),
                introduction = "Programs fail in the real world because unexpected data enters at the boundaries: empty strings, trimmed whitespace, zero divisors, or reversed date ranges (`endDate < startDate`). Conditional validation stops corrupt data early.",
                theory = """
                    Defensive validation places boundary checks at the very entry point of every function or ViewModel action.

                    Validation Checklist:
                    1. String hygiene: `.trim()` before checking `.isEmpty()` or length.
                    2. Numeric domains: `count > 0`, `percentage in 0..100`, `price >= 0.0`.
                    3. Cross-field invariants: `endDay >= startDay`, `maxPrice >= minPrice`.
                    4. `require(condition) { "Message" }`: Kotlin standard-library helper throwing `IllegalArgumentException` for internal programming contract invariants, whereas UI layers return structured `Result` / validation messages instead of crashing.
                """,
                definitions = listOf(
                    "Fail-Fast Validation" to "Rejecting invalid inputs at the start of a function before mutating state or performing calculations.",
                    "Cross-Field Invariant" to "A condition relating two inputs together, such as `maxAge >= minAge`.",
                ),
                syntax = """
                    if (endHour <= startHour) {
                        return ValidationResult.Error("End hour must be after start hour")
                    }
                """,
                syntaxSymbols = listOf(
                    "require(cond) { msg }" to "Throws `IllegalArgumentException` when developer precondition `cond` fails.",
                ),
                codeTitle = "Reservation Window Validator",
                filePath = "src/main/kotlin/level03/ConditionalValidation.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun validateBooking(
                        guestName: String,
                        guestsCount: Int,
                        checkInDay: Int,
                        checkOutDay: Int,
                    ): String {
                        val cleanedName = guestName.trim()
                        if (cleanedName.length < 2) {
                            return "Invalid guest name: must contain at least 2 non-space characters."
                        }
                        if (guestsCount !in 1..8) {
                            return "Invalid party size (${'$'}guestsCount): supports 1..8 guests."
                        }
                        if (checkInDay !in 1..31 || checkOutDay !in 1..31) {
                            return "Invalid calendar day bounds (1..31)."
                        }
                        if (checkOutDay <= checkInDay) {
                            return "Invalid stay range: check-out (${'$'}checkOutDay) must follow check-in (${'$'}checkInDay)."
                        }
                        val nights = checkOutDay - checkInDay
                        return "Booking confirmed for ${'$'}cleanedName: ${'$'}guestsCount guest(s), ${'$'}nights night(s)."
                    }

                    fun main() {
                        println(validateBooking("   ", 2, 10, 12))
                        println(validateBooking("Liam", 2, 15, 14))
                        println(validateBooking("  Ava  ", 3, 10, 14))
                    }
                """,
                lineByLine = listOf(
                    "Lines 7–10 normalize `guestName.trim()` before measuring length.",
                    "Lines 11–16 check discrete bounds for party size and calendar days.",
                    "Lines 17–19 verify cross-field ordering (`checkOutDay > checkInDay`).",
                    "Lines 20–21 safely compute `nights >= 1` knowing all invariants passed.",
                ),
                expectedOutput = """
                    Invalid guest name: must contain at least 2 non-space characters.
                    Invalid stay range: check-out (14) must follow check-in (15).
                    Booking confirmed for Ava: 3 guest(s), 4 night(s).
                """,
                androidExample = """
                    // In ViewModel form handler before calling repository:
                    fun submitCourseFilter(minLevel: Int, maxLevel: Int): String? =
                        if (minLevel > maxLevel) "Minimum level cannot exceed maximum level" else null
                """,
                realWorldUseCase = "Hotel booking date range pickers, payment forms, and API request DTO validation.",
                commonMistakes = listOf(
                    "Validating `guestName.length` before calling `.trim()`, allowing `\"   \"` to slip past!",
                ),
                debuggingGuide = listOf(
                    "Always test edge inputs: whitespace-only strings, reversed ranges, zero, and negative counts.",
                ),
                exerciseTitle = "Price Filter Range Validator",
                exercisePrompt = "Validate `minPrice >= 0`, `maxPrice >= 0`, and `maxPrice >= minPrice`, returning a status String.",
                exerciseStarterCode = """
                    fun validatePriceFilter(minPrice: Int, maxPrice: Int): String {
                        // Implement guards
                        return ""
                    }

                    fun main() {
                        println(validatePriceFilter(500, 200))
                        println(validatePriceFilter(100, 500))
                    }
                """,
                exerciseHint = "Check `if (minPrice < 0 || maxPrice < 0)` first, then `if (maxPrice < minPrice)`.",
                exerciseSolution = """
                    fun validatePriceFilter(minPrice: Int, maxPrice: Int): String {
                        if (minPrice < 0 || maxPrice < 0) return "Prices must be non-negative."
                        if (maxPrice < minPrice) return "Max price must be >= min price."
                        return "Filter active: ${'$'}minPrice..${'$'}maxPrice"
                    }

                    fun main() {
                        println(validatePriceFilter(500, 200))
                        println(validatePriceFilter(100, 500))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Sanitize with `.trim()`, guard numeric ranges, and enforce cross-field ordering before computation.",
                ),
                references = listOf("Next Module: Control Flow Best Practices (`kt-level-03-module-15`)"),
                topics = listOf(
                    "Fail-Fast Guards" to "Validating preconditions before business math runs.",
                    "Cross-Field Invariants" to "Checking relationships between two inputs.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why call `.trim()` before checking `.length` on user text input?",
                        options = listOf(
                            "To convert lowercase to uppercase",
                            "To prevent whitespace-only input like `\"   \"` from passing a length check",
                            "Because `String.length` throws without `.trim()`",
                            "To sort characters alphabetically",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Trimming strips leading/trailing spaces so blank padding cannot masquerade as real characters.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In UI forms, showing a helpful validation message is preferable to throwing an uncaught `require()` crash.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Reserve `require()` for internal programming invariants; return structured errors/messages for user input.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `validateBooking(\"Sam\", 2, 10, 10)` return?",
                        options = listOf("Booking confirmed for 0 nights", "Invalid stay range message", "Invalid party size", "Throws error"),
                        correctIndices = setOf(1),
                        explanation = "`checkOutDay <= checkInDay` rejects same-day checkout (`10 <= 10`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `nights = checkOutDay - checkInDay` runs BEFORE validating `checkOutDay > checkInDay`?",
                        options = listOf(
                            "`nights` could become negative or zero silently",
                            "Won't compile",
                            "Automatically swaps the days",
                            "Throws ArithmeticException",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Computing before validating produces corrupt negative night counts.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which exception does Kotlin's `require(false)` throw?",
                        options = listOf("NullPointerException", "IllegalArgumentException", "IndexOutOfBoundsException", "IOException"),
                        correctIndices = setOf(1),
                        explanation = "`require` validates function arguments and throws `IllegalArgumentException`.",
                    ),
                ),
                previousLessonId = "kt-lesson-056",
                nextLessonId = "kt-lesson-058",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 14,
            title = "Conditional Validation",
            description = "Build fail-fast boundary validation and protect cross-field invariants.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-03-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-058",
                moduleId = modId,
                orderIndex = 7,
                title = "Control Flow Best Practices",
                shortDescription = "Write idiomatic, flat, readable Kotlin decision logic using expressions, guard returns, and `when`.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Refactor nested `if` chains into flat, expressive Kotlin.",
                    "Eliminate redundant Boolean literals (`== true`, `? true : false`).",
                    "Choose cleanly between `if`, `when`, and guard clauses.",
                ),
                introduction = "Readable control flow prevents bugs long before tests run. Seasoned Kotlin engineers follow specific idioms that keep decision paths crisp, shallow, and impossible to misread.",
                theory = """
                    Top 6 Kotlin Control Flow Best Practices:
                    1. Return Booleans directly: write `return age >= 18`, NEVER `if (age >= 18) return true else return false`.
                    2. Never write `if (flag == true)` or `if (flag == false)` — write `if (flag)` / `if (!flag)`.
                    3. Use guard clauses (`if (invalid) return`) to eliminate nested pyramids.
                    4. Prefer `when` whenever there are 3+ branches.
                    5. Assign `val` via `if` or `when` expressions rather than declaring `var result = ""`.
                    6. Keep every branch positive/clear where possible (`if (isEnabled)` rather than `if (!isDisabled)`).
                """,
                definitions = listOf(
                    "Boolean Tautology" to "Redundant branching like `if (cond) true else false` where `cond` itself already carries the answer.",
                    "Idiomatic Kotlin" to "Code style leveraging Kotlin's expressions, `when`, and immutability cleanly.",
                ),
                syntax = """
                    // Idiomatic:
                    fun isEligible(age: Int, hasId: Boolean): Boolean = age >= 18 && hasId
                """,
                syntaxSymbols = listOf(
                    "= when (...)" to "Single-expression function powered directly by `when`.",
                ),
                codeTitle = "Refactoring Verbose Branching into Idiomatic Kotlin",
                filePath = "src/main/kotlin/level03/ControlFlowBestPractices.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    // Anti-pattern example kept in comments for comparison:
                    // var label = ""
                    // if (isReady == true) { label = "Ready" } else { label = "Idle" }

                    // Clean, idiomatic Kotlin:
                    fun formatAccessTier(isVerified: Boolean, roleCode: Int): String {
                        if (!isVerified) return "Unverified Guest"
                        return when (roleCode) {
                            1 -> "Learner"
                            2 -> "Mentor"
                            3 -> "Administrator"
                            else -> "Standard Member"
                        }
                    }

                    fun canPublishLesson(hasTitle: Boolean, sectionCount: Int): Boolean =
                        hasTitle && sectionCount == 20

                    fun main() {
                        println(formatAccessTier(false, 3))
                        println(formatAccessTier(true, 2))
                        println("Publishable: ${'$'}{canPublishLesson(true, 20)}")
                    }
                """,
                lineByLine = listOf(
                    "Line 7 checks `!isVerified` once via a flat guard clause.",
                    "Lines 8–13 return directly from a value-producing `when` expression with zero `var` mutations.",
                    "Lines 16–17 return the Boolean expression directly instead of wrapping it in `if (...) true else false`.",
                ),
                expectedOutput = """
                    Unverified Guest
                    Mentor
                    Publishable: true
                """,
                androidExample = """
                    // Real Kotlin pattern used in AcademyTopBar in this project:
                    val (icon, label) = when (themePreference) {
                        ThemePreference.DARK -> Icons.Filled.DarkMode to "Theme: Dark"
                        ThemePreference.LIGHT -> Icons.Filled.LightMode to "Theme: Light"
                        ThemePreference.SYSTEM -> Icons.Outlined.BrightnessAuto to "Theme: System"
                    }
                """,
                realWorldUseCase = "Production code reviews, Android ViewModel state mapping, and maintainable library APIs.",
                commonMistakes = listOf(
                    "Using `var temp` + mutating inside every `if-else` branch instead of `val temp = if (...)`.",
                    "Comparing booleans with `== true` or `== false`.",
                ),
                debuggingGuide = listOf(
                    "If Android Studio highlights a yellow inspection on `if (...) return true else return false`, simplify it immediately to `return (...)`.",
                ),
                exerciseTitle = "Simplify Redundant Branching",
                exercisePrompt = "Refactor `fun checkPass(score: Int): Boolean { if (score >= 70) { return true } else { return false } }` into 1 clean line.",
                exerciseStarterCode = """
                    fun checkPass(score: Int): Boolean {
                        if (score >= 70) {
                            return true
                        } else {
                            return false
                        }
                    }

                    fun main() {
                        println(checkPass(75))
                    }
                """,
                exerciseHint = "Return `score >= 70` directly.",
                exerciseSolution = """
                    fun checkPass(score: Int): Boolean = score >= 70

                    fun main() {
                        println(checkPass(75))
                    }
                """,
                miniProject = "Mini Project: Combine Modules 1–15 by writing a `SmartCampusKiosk` dispatcher that handles age check, login, grade lookup, and fee calculator cleanly with guard clauses and `when`.",
                summary = listOf(
                    "Prefer `val` expressions, direct Boolean returns, guard clauses, and `when` over deep nesting.",
                    "Next Level: Level 4 covers Loops (`for`, `while`, `do-while`, `break`, `continue`, labels).",
                ),
                references = listOf("Next Level: Level 4 — Loops and Iterations (`kt-level-04`)"),
                topics = listOf(
                    "Idiomatic Refactoring" to "Replacing mutable placeholders and Boolean tautologies.",
                    "Decision Structure Selection" to "When to use guard returns vs `if` vs `when`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which function writes a passing score check most idiomatically?",
                        options = listOf(
                            "fun pass(s: Int): Boolean { if (s >= 70) return true else return false }",
                            "fun pass(s: Int): Boolean = s >= 70",
                            "fun pass(s: Int): Boolean { var p = false; if (s >= 70) p = true; return p }",
                            "fun pass(s: Int) = if (s >= 70 == true) true else false",
                        ),
                        correctIndices = setOf(1),
                        explanation = "A relational check already produces a `Boolean`; return it directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all practices that improve Kotlin control-flow quality:",
                        options = listOf(
                            "Using guard clauses to flatten nested `if`s",
                            "Preferring `when` for 3+ conditional branches",
                            "Using `val x = if (...) ... else ...` instead of `var x`",
                            "Writing `if (isActive == true)` for extra clarity",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Guard clauses, `when`, and expression `val` assignment all improve clarity; `== true` is noisy redundancy.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Using `val` with `if` or `when` expressions prevents forgetting to initialize a branch variable.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. The compiler verifies every branch produces a value.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `formatAccessTier(false, 3)` return?",
                        options = listOf("Administrator", "Unverified Guest", "Standard Member", "null"),
                        correctIndices = setOf(1),
                        explanation = "Guard clause `!isVerified` returns `\"Unverified Guest\"` before inspecting `roleCode`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why avoid double negatives like `if (!isNotHidden)`?",
                        options = listOf(
                            "Kotlin compiler forbids `!` twice",
                            "Positive boolean naming (`if (isVisible)`) minimizes mental translation errors",
                            "Causes memory leaks",
                            "Slows CPU speed",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Double negatives (`!isNotHidden`) force readers to mentally invert twice, inviting logic bugs.",
                    ),
                ),
                previousLessonId = "kt-lesson-057",
                nextLessonId = "kt-lesson-059",
            )
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-03",
            orderIndex = 15,
            title = "Control Flow Best Practices",
            description = "Flatten conditions with guard clauses, `when` expressions, and idiomatic Boolean returns.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
