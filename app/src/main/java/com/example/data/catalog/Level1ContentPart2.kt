package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level1ContentPart2 {

    fun buildModules6To10(): List<CourseModule> = listOf(
        module06(),
        module07(),
        module08(),
        module09(),
        module10(),
    )

    private fun module06(): CourseModule {
        val modId = "kt-level-01-module-06"
        val l11 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-011",
                moduleId = modId,
                orderIndex = 1,
                title = "Numeric & Unsigned Integer Data Types",
                shortDescription = "Master Byte, Short, Int, Long, Float, Double, and Kotlin's unsigned integer types.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Choose the right signed numeric type (`Byte`, `Short`, `Int`, `Long`, `Float`, `Double`) for a given range and precision.",
                    "Use unsigned integer types (`UByte`, `UShort`, `UInt`, `ULong`) with `u` suffixes for non-negative values.",
                ),
                introduction = "In Kotlin, everything is an object at the language level—there are no separate Java `int` vs `Integer` primitives in your source syntax—and the compiler automatically optimizes them to JVM primitives whenever possible.",
                theory = """
                    Signed Integer Types:
                    • `Byte`: 8-bit (-128 to 127)
                    • `Short`: 16-bit (-32,768 to 32,767)
                    • `Int`: 32-bit (-2,147,483,648 to 2,147,483,647) — default for whole numbers
                    • `Long`: 64-bit (-9e18 to 9e18) — use `L` suffix (e.g., `10_000_000_000L`)

                    Floating-Point Types:
                    • `Float`: 32-bit single precision (6–7 decimal digits) — requires `f` or `F` suffix (`3.14f`)
                    • `Double`: 64-bit double precision (15–16 decimal digits) — default for decimal literals (`3.14`)

                    Unsigned Integer Types:
                    • `UByte` (0..255, `255u`), `UShort` (0..65,535), `UInt` (0..4.29B, `42u`), `ULong` (`42uL`). Ideal for color channels, byte buffers, ports, and bitmasks.
                """,
                definitions = listOf(
                    "Precision" to "The number of significant digits a floating-point type can represent accurately.",
                    "Unsigned Type" to "An integer type whose entire bit range stores zero and positive values only.",
                ),
                syntax = """
                    val smallByte: Byte = 120
                    val largeLong = 9_000_000_000L
                    val piFloat = 3.1415f
                    val alphaChannel: UByte = 255u
                """,
                syntaxSymbols = listOf(
                    "_" to "Digit separator improving readability (`1_000_000`).",
                    "L" to "Literal suffix marking an integer as `Long`.",
                    "f / F" to "Literal suffix marking a decimal as `Float` instead of `Double`.",
                    "u / uL" to "Literal suffix marking an integer as unsigned (`UInt` / `ULong`).",
                ),
                codeTitle = "Numeric & Unsigned Types Showcase",
                filePath = "src/main/kotlin/level01/NumericTypes.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val byteVal: Byte = 127
                        val shortVal: Short = 32_000
                        val intVal: Int = 2_000_000
                        val longVal: Long = 8_500_000_000L
                        val floatVal: Float = 9.81f
                        val doubleVal: Double = 3.14159265358979
                        val port: UShort = 8080u
                        val hexColorAlpha: UByte = 0xFFu

                        println("Signed ints: ${'$'}byteVal, ${'$'}shortVal, ${'$'}intVal, ${'$'}longVal")
                        println("Decimals: Float=${'$'}floatVal, Double=${'$'}doubleVal")
                        println("Unsigned: port=${'$'}port, alpha=${'$'}hexColorAlpha")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–5 declare all four signed integer types with appropriate bounds and `L` suffix for `Long`.",
                    "Lines 6–7 declare a 32-bit `Float` (`f` suffix) and a 64-bit `Double`.",
                    "Lines 8–9 declare unsigned `UShort` and `UByte` values using `u`.",
                    "Lines 11–13 print each group cleanly.",
                ),
                expectedOutput = """
                    Signed ints: 127, 32000, 2000000, 8500000000
                    Decimals: Float=9.81, Double=3.14159265358979
                    Unsigned: port=8080, alpha=255
                """,
                androidExample = "In Jetpack Compose, `dp` measurements use `Float` under the hood (`16f`), while timestamps (`System.currentTimeMillis()`) use `Long`.",
                realWorldUseCase = "Financial calculations avoid binary float drift by storing integer cents in `Long` or using `BigDecimal`, while timestamps and file sizes always use `Long` to prevent 32-bit overflow.",
                commonMistakes = listOf(
                    "Writing `val f: Float = 3.14` without `f` — Kotlin rejects assigning a `Double` literal directly to `Float`.",
                    "Using `Int` for millisecond timestamps (`System.currentTimeMillis()` exceeds `Int.MAX_VALUE`).",
                ),
                debuggingGuide = listOf(
                    "Error 'The floating-point literal does not conform to the expected type Float' -> append `f` (`3.14f`).",
                ),
                exerciseTitle = "Model File Size & Rating",
                exercisePrompt = "Declare a `Long` for `fileSizeBytes = 5_000_000_000L`, a `Float` for `rating = 4.9f`, and a `UByte` for `percent = 100u`, then print them.",
                exerciseStarterCode = """
                    fun main() {
                        // Declare Long, Float, UByte
                    }
                """,
                exerciseHint = "Use suffixes `L`, `f`, and `u`.",
                exerciseSolution = """
                    fun main() {
                        val fileSizeBytes: Long = 5_000_000_000L
                        val rating: Float = 4.9f
                        val percent: UByte = 100u
                        println("Size=${'$'}fileSizeBytes, Rating=${'$'}rating, Done=${'$'}percent%")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Whole-number literals default to `Int`; decimals default to `Double`.",
                    "Use `L` for `Long`, `f` for `Float`, and `u` for unsigned integers.",
                ),
                references = listOf("Next Lesson: Char, Boolean, String & Type Inference"),
                topics = listOf(
                    "Signed Integers & Floating-Point" to "Byte, Short, Int, Long, Float, and Double ranges.",
                    "Unsigned Integer Types" to "UByte, UShort, UInt, and ULong.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which type is inferred for `val distance = 1500`?",
                        options = listOf("Short", "Int", "Long", "UInt"),
                        correctIndices = setOf(1),
                        explanation = "Whole numbers fitting in 32 bits default to `Int`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which declaration fails to compile?",
                        codeSnippet = """
                            val a: Float = 2.5f
                            val b: Float = 2.5
                        """,
                        options = listOf("Line 1", "Line 2 (missing `f` suffix on Float literal)", "Both lines", "Neither line"),
                        correctIndices = setOf(1),
                        explanation = "`2.5` is a `Double` literal and cannot be assigned directly to `Float` without `f`.",
                    ),
                ),
                nextLessonId = "kt-lesson-012",
            )
        )

        val l12 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-012",
                moduleId = modId,
                orderIndex = 2,
                title = "Char, Boolean, String & Explicit vs Inferred Types",
                shortDescription = "Work with characters, true/false flags, strings, and type-safe annotations.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Distinguish single-quoted `Char` literals from double-quoted `String` values.",
                    "Use `Boolean` flags cleanly in state and logic.",
                ),
                introduction = "Beyond numbers, programs represent text (`Char`, `String`) and logical truth (`Boolean`).",
                theory = """
                    • `Char`: Represents a single 16-bit Unicode character enclosed in single quotes: `'K'`, `'9'`, `'\n'`. Unlike C/Java, a `Char` in Kotlin is NOT a number—you cannot directly do `'A' + 1 == 66` without `.code`.
                    • `Boolean`: Holds `true` or `false` only (never `1` or `0`). Supports logical operators `&&`, `||`, and `!`.
                    • `String`: An immutable sequence of characters enclosed in double quotes `"Kotlin"`.
                """,
                definitions = listOf(
                    "Char" to "Single Unicode character enclosed in single quotes `'a'`.",
                    "Boolean" to "Logical type with exactly two values: `true` and `false`.",
                ),
                syntax = """
                    val grade: Char = 'A'
                    val isEnrolled: Boolean = true
                    val track: String = "Kotlin"
                """,
                syntaxSymbols = listOf(
                    "'A'" to "Single quotes denote a `Char` literal.",
                    "\"A\"" to "Double quotes denote a `String` literal.",
                ),
                codeTitle = "Char, Boolean & String Demo",
                filePath = "src/main/kotlin/level01/CharBooleanString.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val initial: Char = 'K'
                        val isOfflineReady = true
                        val language = "Kotlin"
                        val unicodeCode = initial.code

                        println("Language=${'$'}language, Initial=${'$'}initial (Unicode=${'$'}unicodeCode)")
                        println("Offline ready=${'$'}isOfflineReady, Not offline=${'$'}{!isOfflineReady}")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 declares a `Char` literal `'K'`.",
                    "Line 3 infers `Boolean` as `true`.",
                    "Line 4 infers `String` as \"Kotlin\".",
                    "Line 5 reads the integer Unicode value using `.code`.",
                    "Lines 7–8 print the character code and negated boolean.",
                ),
                expectedOutput = """
                    Language=Kotlin, Initial=K (Unicode=75)
                    Offline ready=true, Not offline=false
                """,
                androidExample = "UI toggles such as `isDarkTheme: Boolean` and `isBookmarked: Boolean` drive Compose switch and icon states.",
                realWorldUseCase = "Feature flags, form validation states (`isEmailValid`), and currency/grade symbols (`'$'`, `'A'`) rely on `Boolean` and `Char`.",
                commonMistakes = listOf(
                    "Using double quotes for a `Char` (`val c: Char = \"K\"`) or single quotes for a multi-letter `String` (`'Kotlin'`).",
                    "Comparing a `Boolean` to `true` redundantly (`if (isReady == true)` instead of `if (isReady)`).",
                ),
                debuggingGuide = listOf(
                    "Error 'Too many characters in a character literal' -> change single quotes `'...'` to double quotes `\"...\"`.",
                ),
                exerciseTitle = "Learner Badge Profile",
                exercisePrompt = "Create `grade: Char`, `passed: Boolean`, and `course: String` and print a status line.",
                exerciseStarterCode = """
                    fun main() {
                        // Declare grade, passed, course
                    }
                """,
                exerciseHint = "Use `'A'`, `true`, and `\"Kotlin\"`.",
                exerciseSolution = """
                    fun main() {
                        val grade: Char = 'A'
                        val passed = true
                        val course = "Kotlin"
                        println("Course=${'$'}course | Grade=${'$'}grade | Passed=${'$'}passed")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`Char` uses single quotes (`'K'`); `String` uses double quotes (`\"Kotlin\"`).",
                    "`Boolean` holds strictly `true` or `false`.",
                ),
                references = listOf("Next Module: Strings in Kotlin"),
                topics = listOf(
                    "Char & Boolean" to "Single characters, `.code`, and true/false logic.",
                    "String & Type Inference" to "Immutable text literals and static typing.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println('A'.code)` print?",
                        options = listOf("A", "65", "97", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Uppercase `'A'` has Unicode/ASCII code point `65`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, `val flag: Boolean = 1` is valid.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `Boolean` accepts only `true` or `false`.",
                    ),
                ),
                previousLessonId = "kt-lesson-011",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 6,
            title = "Data Types",
            description = "Signed numeric types, floating-point types, unsigned integers, Char, Boolean, String, and type inference.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l11, l12),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-01-module-07"
        val l13 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-013",
                moduleId = modId,
                orderIndex = 1,
                title = "Strings, Templates & Interpolation",
                shortDescription = "Create strings cleanly and embed variables and expressions with $ and ${'$'}{...}.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Embed variables directly into strings using `${'$'}variable`.",
                    "Evaluate arbitrary expressions inside strings using `${'$'}{expression}`.",
                ),
                introduction = "Concatenating text with `+` quickly becomes unreadable. Kotlin string templates let you embed variables and expressions directly inside quotes.",
                theory = """
                    A `String` in Kotlin is immutable: every transformation returns a new `String` rather than mutating characters in place.

                    String Templates:
                    • Simple variable: `"Hello, ${'$'}name"`
                    • Property or expression: `"Length is ${'$'}{name.length}"` or `"Total: ${'$'}{price * qty}"`
                    • Escaping a literal dollar sign inside normal strings: `"\$99"` or `"${'$'}{'$'}99"`.
                """,
                definitions = listOf(
                    "String Interpolation" to "Substituting variable values or expression results directly inside a string literal.",
                    "Immutability" to "Once created, a `String`'s characters cannot be altered in place.",
                ),
                syntax = """
                    val greeting = "Level ${'$'}levelNumber: ${'$'}{title.uppercase()}"
                """,
                syntaxSymbols = listOf(
                    "${'$'}var" to "Interpolates a single variable identifier.",
                    "${'$'}{expr}" to "Evaluates an expression (math, property access, function call) inside a string.",
                ),
                codeTitle = "String Templates & Interpolation",
                filePath = "src/main/kotlin/level01/StringTemplates.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val course = "Kotlin"
                        val completed = 3
                        val total = 10
                        val percent = (completed * 100) / total

                        println("Course: ${'$'}course")
                        println("Progress: ${'$'}completed/${'$'}total (${'$'}percent%)")
                        println("Remaining lessons: ${'$'}{total - completed}")
                        println("Uppercase tag: ${'$'}{course.uppercase()}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–5 initialize course name, lesson counts, and percentage.",
                    "Line 7–8 embed simple variable templates (`${'$'}course`, `${'$'}completed`).",
                    "Line 9 evaluates subtraction inside `${'$'}{total - completed}`.",
                    "Line 10 calls `.uppercase()` inside `${'$'}{...}`.",
                ),
                expectedOutput = """
                    Course: Kotlin
                    Progress: 3/10 (30%)
                    Remaining lessons: 7
                    Uppercase tag: KOTLIN
                """,
                androidExample = "Compose UI labels frequently format dynamic state: `Text(\"${'$'}{progress.completedLessons}/${'$'}{progress.totalLessons} lessons\")`.",
                realWorldUseCase = "Building readable log entries, formatted receipts, and UI status messages without `+` concatenation clutter.",
                commonMistakes = listOf(
                    "Writing `\"${'$'}user.name\"` when you meant `\"${'$'}{user.name}\"` — without braces, Kotlin interpolates `${'$'}user` followed by literal `.name`.",
                ),
                debuggingGuide = listOf(
                    "If output prints a memory address followed by `.title`, add curly braces: `${'$'}{item.title}`.",
                ),
                exerciseTitle = "Receipt Line Formatter",
                exercisePrompt = "Given `val item = \"Notebook\"`, `val qty = 3`, `val unitPrice = 120`, print `3x Notebook = 360` using a single string template.",
                exerciseStarterCode = """
                    fun main() {
                        val item = "Notebook"
                        val qty = 3
                        val unitPrice = 120
                        // Print formatted line using string template
                    }
                """,
                exerciseHint = "Use `${'$'}{qty * unitPrice}` inside `println(...)`.",
                exerciseSolution = """
                    fun main() {
                        val item = "Notebook"
                        val qty = 3
                        val unitPrice = 120
                        println("${'$'}qtyx ${'$'}item = ${'$'}{qty * unitPrice}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Prefer string templates (`${'$'}x`, `${'$'}{expr}`) over `+` concatenation.",
                    "Always wrap dot-access or math expressions in `${'$'}{...}`.",
                ),
                references = listOf("Next Lesson: Escape Characters, Multiline Strings & String Operations"),
                topics = listOf(
                    "String Creation & Templates" to "Immutable strings and `${'$'}variable` syntax.",
                    "Expression Interpolation" to "Evaluating expressions with `${'$'}{...}`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does this code print?",
                        codeSnippet = """
                            val word = "Kotlin"
                            println("${'$'}word.length")
                        """,
                        options = listOf("6", "Kotlin.length", "Kotlin6", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Without `${'$'}{...}`, `${'$'}word` is interpolated and `.length` stays literal text: `Kotlin.length`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you interpolate `a + b` inside a Kotlin string?",
                        options = listOf("\"(a + b)\"", "${'$'}(a + b)", "${'$'}{a + b}", "%{a + b}"),
                        correctIndices = setOf(2),
                        explanation = "Kotlin expression interpolation requires curly braces: `${'$'}{a + b}`.",
                    ),
                ),
                nextLessonId = "kt-lesson-014",
            )
        )

        val l14 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-014",
                moduleId = modId,
                orderIndex = 2,
                title = "Escape Characters, Multiline Strings & String Operations",
                shortDescription = "Format raw multiline strings with trimIndent(), use escapes, and apply core String methods.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Use standard escape sequences (`\\n`, `\\t`, `\\\"`, `\\\\`).",
                    "Write clean multiline blocks with triple quotes `\"\"\"` and `.trimIndent()`.",
                    "Apply common `String` operations (`length`, `trim()`, `contains()`, `replace()`, `substring()`).",
                ),
                introduction = "Real programs parse user text, build JSON/SQL snippets, and format multi-line reports cleanly.",
                theory = """
                    Escape Sequences in escaped strings (`"..."`):
                    • `\n` -> Newline
                    • `\t` -> Tab
                    • `\"` -> Double quote
                    • `\\` -> Literal backslash

                    Raw / Multiline Strings (`\"\"\"...\"\"\"`):
                    Triple-quoted strings preserve newlines literally without needing `\n`. Because code indentation inside functions adds leading spaces, call `.trimIndent()` to strip common leading whitespace cleanly.

                    Essential String Operations:
                    • `text.length`, `text.isEmpty()`, `text.isBlank()` (true for whitespace-only strings!)
                    • `text.trim()`, `text.lowercase()`, `text.uppercase()`
                    • `text.contains("kt", ignoreCase = true)`, `text.startsWith("Ko")`, `text.replace("a", "b")`
                """,
                definitions = listOf(
                    "Raw String" to "A triple-quoted `\"\"\"...\"\"\"` string that treats newlines and backslashes literally.",
                    "isBlank()" to "Returns true if the string is empty or contains only whitespace characters.",
                ),
                syntax = """
                    val block = \"\"\"
                        Line 1
                        Line 2
                    \"\"\".trimIndent()
                """,
                syntaxSymbols = listOf(
                    "\"\"\"...\"\"\"" to "Triple quotes starting and ending a multiline raw string.",
                    "trimIndent()" to "Removes common minimal leading indentation across all lines.",
                ),
                codeTitle = "Escapes, Multiline & String Operations",
                filePath = "src/main/kotlin/level01/StringOperations.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val escaped = "Column1\tColumn2\n\"Kotlin\"\tActive"
                        println(escaped)

                        val summaryCard = ${"\"\"\""}
                            |Course: Kotlin
                            |Status: Ready
                        ${"\"\"\""}.trimMargin()
                        println(summaryCard)

                        val rawInput = "   CodeMaster Academy   "
                        val cleaned = rawInput.trim()
                        println("Cleaned: '${'$'}cleaned' (length=${'$'}{cleaned.length})")
                        println("Contains Academy: ${'$'}{cleaned.contains("Academy", ignoreCase = true)}")
                        println("Replaced: ${'$'}{cleaned.replace("Academy", "Pro")}")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 demonstrates `\t`, `\n`, and `\"` inside a standard string.",
                    "Lines 5–8 build a multiline string and strip margin prefixes with `trimMargin()`.",
                    "Lines 11–12 remove outer spaces using `.trim()`.",
                    "Lines 13–15 inspect length, perform case-insensitive search, and replace text.",
                ),
                expectedOutput = """
                    Column1	Column2
                    "Kotlin"	Active
                    Course: Kotlin
                    Status: Ready
                    Cleaned: 'CodeMaster Academy' (length=18)
                    Contains Academy: true
                    Replaced: CodeMaster Pro
                """,
                androidExample = "Search filtering (`title.contains(query, ignoreCase = true)`) powers the live Search screen in CodeMaster Academy.",
                realWorldUseCase = "Validating user search queries (`query.trim().isNotBlank()`), formatting SQL queries, and cleaning imported CSV text.",
                commonMistakes = listOf(
                    "Checking `isEmpty()` instead of `isBlank()` on user input—`\"   \".isEmpty()` is `false`!",
                    "Forgetting `.trimIndent()` on multiline strings, leaving ugly extra indentation in output.",
                ),
                debuggingGuide = listOf(
                    "If leading spaces appear in multiline logs, chain `.trimIndent()` right after the closing `\"\"\"`.",
                ),
                exerciseTitle = "Sanitize & Inspect Input",
                exercisePrompt = "Trim `\"  kotlin_basics  \"`, convert it to uppercase, and print whether it starts with `\"KOTLIN\"`.",
                exerciseStarterCode = """
                    fun main() {
                        val raw = "  kotlin_basics  "
                        // Trim, uppercase, and check startsWith
                    }
                """,
                exerciseHint = "Chain `raw.trim().uppercase()` and then `.startsWith(\"KOTLIN\")`.",
                exerciseSolution = """
                    fun main() {
                        val raw = "  kotlin_basics  "
                        val formatted = raw.trim().uppercase()
                        println(formatted)
                        println(formatted.startsWith("KOTLIN"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Escape characters (`\\n`, `\\t`, `\\\"`) format standard strings.",
                    "Use `\"\"\"...\"\"\".trimIndent()` for readable multiline text.",
                    "Prefer `isBlank()` when checking user input for whitespace-only text.",
                ),
                references = listOf("Next Module: Basic Input and Output"),
                topics = listOf(
                    "Escape Sequences & Multiline Strings" to "Escapes, `\"\"\"`, `trimIndent()`, and `trimMargin()`.",
                    "String Operations" to "`trim()`, `isBlank()`, `contains()`, `replace()`, and case conversion.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What do `\"   \".isEmpty()` and `\"   \".isBlank()` return respectively?",
                        options = listOf("true, true", "false, true", "true, false", "false, false"),
                        correctIndices = setOf(1),
                        explanation = "`isEmpty()` checks `length == 0` (`false` for 3 spaces), whereas `isBlank()` treats whitespace-only strings as blank (`true`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which function strips common leading indentation from a triple-quoted string?",
                        options = listOf("stripSpaces()", "trimIndent()", "cleanLines()", "indentZero()"),
                        correctIndices = setOf(1),
                        explanation = "`trimIndent()` removes common minimal leading whitespace from multiline strings.",
                    ),
                ),
                previousLessonId = "kt-lesson-013",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 7,
            title = "Strings",
            description = "String creation, templates, expression interpolation, escape characters, multiline strings, trimIndent(), and string operations.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l13, l14),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-01-module-08"
        val l15 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-015",
                moduleId = modId,
                orderIndex = 1,
                title = "Output Formatting & Reading Input with readLine() / readlnOrNull()",
                shortDescription = "Read console input safely without crashing when input streams end or return null.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Read a line of text from standard input using `readLine()` or `readlnOrNull()`.",
                    "Provide safe fallback defaults when standard input returns `null`.",
                ),
                introduction = "Interactive CLI tools accept input from the user. Because standard input can close (EOF) or return empty text, safe handling is essential.",
                theory = """
                    Reading Console Input in Kotlin:
                    • `readLine()` (all Kotlin versions) and `readlnOrNull()` (Kotlin 1.6+) return `String?` — meaning they return `null` if the input stream reaches EOF without a line.
                    • `readln()` returns a non-null `String` directly, but throws `RuntimeException` on EOF, so `readlnOrNull()` / `readLine()` with an Elvis fallback (`?: ""`) is safer in automated/embedded runners.

                    Combining `print("Prompt: ")` (without newline) before reading input keeps the cursor on the same line for clean terminal ergonomics.
                """,
                definitions = listOf(
                    "EOF (End of File)" to "Condition when an input stream has no more data to read, causing `readLine()` to return `null`.",
                    "Elvis Operator (?:)" to "Returns the left-hand expression if non-null, otherwise evaluates the right-hand fallback.",
                ),
                syntax = """
                    print("Enter your name: ")
                    val name = readLine()?.trim().orEmpty()
                """,
                syntaxSymbols = listOf(
                    "?." to "Safe-call operator: invokes `.trim()` only if `readLine()` is not `null`.",
                    "orEmpty()" to "Converts a `String?` to `\"\"` when `null`.",
                ),
                codeTitle = "Safe Console Input Prompt",
                filePath = "src/main/kotlin/level01/ConsoleInput.kt",
                projectSetupNotes = "In interactive terminals, type a name and press Enter. In non-interactive runners where EOF occurs immediately, the fallback runs cleanly.",
                sourceCode = """
                    fun greetUser(rawInput: String?): String {
                        val name = rawInput?.trim()?.takeIf { it.isNotEmpty() } ?: "Guest"
                        return "Hello, ${'$'}name! Ready for Kotlin?"
                    }

                    fun main() {
                        print("Enter your name: ")
                        val input = readLine() // Safe if null/EOF
                        println(greetUser(input))
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 define a pure helper `greetUser` accepting nullable `String?` input.",
                    "Line 2 trims spaces, checks non-empty via `takeIf`, and falls back to `\"Guest\"`.",
                    "Lines 7–9 prompt the user, read `readLine()`, and print the safe greeting.",
                ),
                expectedOutput = """
                    Enter your name: (user types "Maya" or EOF occurs)
                    Hello, Maya! Ready for Kotlin? (or "Hello, Guest! Ready for Kotlin?")
                """,
                androidExample = "On Android, user text comes from Compose `OutlinedTextField(value, onValueChange)` rather than console `readLine()`, though the same `.trim()` and fallback validation principles apply.",
                realWorldUseCase = "CLI installers, interactive setup wizards, and stdin pipe processors.",
                commonMistakes = listOf(
                    "Calling `readLine()!!` with the not-null assertion `!!`—if stdin is closed, the app crashes with `NullPointerException`.",
                ),
                debuggingGuide = listOf(
                    "Always test your input function with both `null` and `\"   \"` inputs inside unit tests.",
                ),
                exerciseTitle = "Safe Language Prompt",
                exercisePrompt = "Write a function `resolveTopic(input: String?): String` that returns the trimmed input or `\"Kotlin Basics\"` when null/blank.",
                exerciseStarterCode = """
                    fun resolveTopic(input: String?): String {
                        return "TODO"
                    }

                    fun main() {
                        println(resolveTopic(null))
                        println(resolveTopic("  Coroutines  "))
                    }
                """,
                exerciseHint = "Use `input?.trim()?.takeIf { it.isNotEmpty() } ?: \"Kotlin Basics\"`.",
                exerciseSolution = """
                    fun resolveTopic(input: String?): String {
                        return input?.trim()?.takeIf { it.isNotEmpty() } ?: "Kotlin Basics"
                    }

                    fun main() {
                        println(resolveTopic(null))
                        println(resolveTopic("  Coroutines  "))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`readLine()` / `readlnOrNull()` return `String?`.",
                    "Use `?.trim()` and `?:` fallbacks instead of `!!`.",
                ),
                references = listOf("Next Lesson: Safe Numeric Parsing (toIntOrNull & toDoubleOrNull)"),
                topics = listOf(
                    "Output & Console Input" to "`print()` prompts and `readLine()` / `readlnOrNull()`.",
                    "Null-Safe Input Handling" to "Using `?.` and `?:` fallbacks on EOF/blank input.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What return type does `readLine()` have in Kotlin?",
                        options = listOf("String", "String?", "Int", "CharSequence"),
                        correctIndices = setOf(1),
                        explanation = "`readLine()` returns `String?` because standard input can reach EOF and return `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Using `readLine()!!` is safe even when stdin is closed.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `!!` throws `NullPointerException` whenever `readLine()` returns `null`.",
                    ),
                ),
                nextLessonId = "kt-lesson-016",
            )
        )

        val l16 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-016",
                moduleId = modId,
                orderIndex = 2,
                title = "Safe Input Parsing: toIntOrNull() & toDoubleOrNull()",
                shortDescription = "Parse user-entered numbers safely without crashing on typos or letters.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Replace crash-prone `toInt()` on raw user strings with `toIntOrNull()` and `toDoubleOrNull()`.",
                    "Handle invalid user input gracefully with clear feedback.",
                ),
                introduction = "Users frequently type `\"abc\"` or `\"12a\"` into numeric fields. Safe parsing prevents `NumberFormatException` crashes.",
                theory = """
                    When converting user text to numbers:
                    • `\"42\".toInt()` throws `NumberFormatException` if the text is `\"hello\"` or `\"\"`.
                    • `\"42\".toIntOrNull()` returns `42` (`Int?`), and returns `null` cleanly for `\"hello\"`!
                    • `\"3.5\".toDoubleOrNull()` returns `3.5` (`Double?`), and returns `null` for invalid text.

                    Always pair `toIntOrNull()` / `toDoubleOrNull()` with `.trim()` and an Elvis `?:` check or early return so your app never crashes on bad input.
                """,
                definitions = listOf(
                    "toIntOrNull()" to "Parses a string as a signed `Int` or returns `null` if it is not a valid integer.",
                    "toDoubleOrNull()" to "Parses a string as a `Double` or returns `null` if it is not a valid decimal number.",
                ),
                syntax = """
                    val parsedAge: Int? = rawText.trim().toIntOrNull()
                    val age = parsedAge ?: 0
                """,
                syntaxSymbols = listOf(
                    "Int?" to "Nullable integer type that can hold an `Int` or `null`.",
                    "?:" to "Provides a fallback value or executes `return` when parsing yields `null`.",
                ),
                codeTitle = "Safe Numeric Input Parser",
                filePath = "src/main/kotlin/level01/SafeInputParsing.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun parsePrice(rawInput: String): String {
                        val price = rawInput.trim().toDoubleOrNull()
                        return if (price == null || price < 0.0) {
                            "Invalid price input: '${'$'}rawInput'"
                        } else {
                            "Accepted price: ${'$'}price"
                        }
                    }

                    fun main() {
                        val samples = listOf(" 199.50 ", "free", "-5", "42")
                        for (sample in samples) {
                            println(parsePrice(sample))
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 2 trims whitespace and safely parses a `Double?` via `toDoubleOrNull()`.",
                    "Lines 3–7 reject null or negative prices with a clear error message, otherwise accept the price.",
                    "Lines 10–14 run four realistic valid and invalid samples without crashing.",
                ),
                expectedOutput = """
                    Accepted price: 199.5
                    Invalid price input: 'free'
                    Invalid price input: '-5'
                    Accepted price: 42.0
                """,
                androidExample = "In Jetpack Compose forms (e.g., budget/expense inputs), parse `textFieldValue.trim().toDoubleOrNull()` inside the ViewModel before updating totals.",
                realWorldUseCase = "E-commerce quantity boxes, calculator apps, and configuration file parsers.",
                commonMistakes = listOf(
                    "Forgetting `.trim()` before `.toIntOrNull()` on older inputs or padded strings (`\" 42 \".toIntOrNull()` returns `null` if spaces remain).",
                    "Calling `.toInt()` directly on raw user input and crashing the app.",
                ),
                debuggingGuide = listOf(
                    "If valid-looking input returns `null` from `toIntOrNull()`, print `'${'$'}raw'` with single quotes to spot hidden spaces or commas.",
                ),
                exerciseTitle = "Safe Age Validator",
                exercisePrompt = "Write `parseValidAge(raw: String): Int?` that returns the parsed integer only if it is between `1` and `120`, otherwise `null`.",
                exerciseStarterCode = """
                    fun parseValidAge(raw: String): Int? {
                        return null
                    }

                    fun main() {
                        println(parseValidAge(" 25 "))
                        println(parseValidAge("abc"))
                        println(parseValidAge("200"))
                    }
                """,
                exerciseHint = "Use `raw.trim().toIntOrNull()?.takeIf { it in 1..120 }`.",
                exerciseSolution = """
                    fun parseValidAge(raw: String): Int? {
                        return raw.trim().toIntOrNull()?.takeIf { it in 1..120 }
                    }

                    fun main() {
                        println(parseValidAge(" 25 "))
                        println(parseValidAge("abc"))
                        println(parseValidAge("200"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Always prefer `toIntOrNull()` and `toDoubleOrNull()` over throwing `toInt()`/`toDouble()` for untrusted text.",
                    "Trim input before parsing and validate domain bounds.",
                ),
                references = listOf("Next Module: Basic Operators"),
                topics = listOf(
                    "Safe Input Parsing" to "`toIntOrNull()` and `toDoubleOrNull()`.",
                    "Invalid Input Handling" to "Graceful error messages and domain range checks.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `\"12x\".toIntOrNull()` evaluate to?",
                        options = listOf("12", "0", "null", "Throws NumberFormatException"),
                        correctIndices = setOf(2),
                        explanation = "`toIntOrNull()` safely returns `null` when the string is not a valid integer.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why should you call `.trim()` before `.toIntOrNull()`?",
                        options = listOf(
                            "To convert lowercase to uppercase",
                            "Because leading/trailing spaces cause `toIntOrNull()` to return null",
                            "Because `toIntOrNull()` only accepts 3 characters",
                            "It is not needed",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Surrounding spaces make `toIntOrNull()` return `null`; `.trim()` strips them cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-015",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 8,
            title = "Basic Input and Output",
            description = "Console output, reading input safely with readLine()/readlnOrNull(), and parsing with toIntOrNull()/toDoubleOrNull().",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l15, l16),
        )
    }

    private fun module09(): CourseModule {
        val modId = "kt-level-01-module-09"
        val l17 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-017",
                moduleId = modId,
                orderIndex = 1,
                title = "Arithmetic, Assignment & Increment/Decrement Operators",
                shortDescription = "Perform math calculations, compound assignments, and understand prefix vs postfix ++/--.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Use `+`, `-`, `*`, `/`, and `%` accurately, including integer vs floating-point division.",
                    "Distinguish prefix (`++x`) from postfix (`x++`) increment/decrement behavior.",
                ),
                introduction = "Operators let programs calculate scores, remainders, counters, and totals concisely.",
                theory = """
                    Arithmetic Operators:
                    • `+` (addition), `-` (subtraction), `*` (multiplication), `/` (division), `%` (modulo / remainder).
                    • Crucial Rule — Integer Division: Dividing two `Int` values (`7 / 2`) produces an `Int` (`3`, truncating the decimal), NOT `3.5`! At least one operand must be `Double`/`Float` (`7.0 / 2`) to get `3.5`.

                    Compound Assignment Operators:
                    • `+=`, `-=`, `*=`, `/=`, `%=` (e.g., `score += 10` means `score = score + 10`).

                    Increment & Decrement (`++`, `--`):
                    • Postfix (`x++`): returns the *old* value first, then increments `x`.
                    • Prefix (`++x`): increments `x` first, then returns the *new* value.
                """,
                definitions = listOf(
                    "Modulo (%)" to "Returns the integer remainder after division (`10 % 3 == 1`).",
                    "Integer Division" to "Division where both operands are integers, discarding any fractional remainder.",
                ),
                syntax = """
                    var count = 5
                    count += 3      // 8
                    val before = count++ // before = 8, count = 9
                """,
                syntaxSymbols = listOf(
                    "%" to "Remainder (modulo) operator.",
                    "+=" to "Adds right value to variable and stores result.",
                    "++ / --" to "Increases or decreases a `var` by 1.",
                ),
                codeTitle = "Arithmetic, Assignment & ++/-- Demo",
                filePath = "src/main/kotlin/level01/BasicOperators.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val a = 7
                        val b = 2
                        println("Int division 7 / 2 = ${'$'}{a / b}")
                        println("Decimal division 7.0 / 2 = ${'$'}{7.0 / b}")
                        println("Remainder 7 % 2 = ${'$'}{a % b}")

                        var score = 10
                        score += 5
                        println("After += 5: ${'$'}score")

                        val post = score++
                        println("Postfix score++ returned ${'$'}post, score is now ${'$'}score")

                        val pre = ++score
                        println("Prefix ++score returned ${'$'}pre, score is now ${'$'}score")
                    }
                """,
                lineByLine = listOf(
                    "Lines 4–6 contrast integer division (`3`), floating-point division (`3.5`), and modulo (`1`).",
                    "Lines 8–10 demonstrate compound addition `score += 5`.",
                    "Lines 12–13 show postfix `score++` returning 15 while updating `score` to 16.",
                    "Lines 15–16 show prefix `++score` updating `score` to 17 and returning 17.",
                ),
                expectedOutput = """
                    Int division 7 / 2 = 3
                    Decimal division 7.0 / 2 = 3.5
                    Remainder 7 % 2 = 1
                    After += 5: 15
                    Postfix score++ returned 15, score is now 16
                    Prefix ++score returned 17, score is now 17
                """,
                androidExample = null,
                realWorldUseCase = "Modulo (`totalSeconds % 60`) splits raw seconds into `MM:SS` timers; integer division computes page counts (`(items + pageSize - 1) / pageSize`).",
                commonMistakes = listOf(
                    "Computing percentages with `completed / total * 100` using integers—`3 / 10` becomes `0`, so `0 * 100` gives `0`! Multiply first `(completed * 100) / total` or convert to `Double`.",
                ),
                debuggingGuide = listOf(
                    "If a percentage or average unexpectedly evaluates to `0`, inspect for integer division `intA / intB`.",
                ),
                exerciseTitle = "Seconds to Minutes & Seconds",
                exercisePrompt = "Given `val totalSeconds = 135`, calculate `minutes` and `remainingSeconds` using `/` and `%`.",
                exerciseStarterCode = """
                    fun main() {
                        val totalSeconds = 135
                        // Calculate minutes and remainingSeconds
                    }
                """,
                exerciseHint = "Use `totalSeconds / 60` and `totalSeconds % 60`.",
                exerciseSolution = """
                    fun main() {
                        val totalSeconds = 135
                        val minutes = totalSeconds / 60
                        val remainingSeconds = totalSeconds % 60
                        println("${'$'}minutes min ${'$'}remainingSeconds sec")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Dividing two `Int`s truncates toward zero; use a `Double` operand for fractional results.",
                    "Prefix `++x` increments before returning; postfix `x++` returns before incrementing.",
                ),
                references = listOf("Next Lesson: Comparison, Logical Operators & Precedence"),
                topics = listOf(
                    "Arithmetic & Assignment" to "`+`, `-`, `*`, `/`, `%`, and compound assignments.",
                    "Increment & Decrement" to "Prefix vs postfix `++` and `--`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(9 / 4)` output in Kotlin?",
                        options = listOf("2.25", "2", "3", "1"),
                        correctIndices = setOf(1),
                        explanation = "Both `9` and `4` are `Int`, so integer division truncates `2.25` to `2`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does this snippet print?",
                        codeSnippet = """
                            var x = 4
                            val y = x++
                            println("${'$'}y,${'$'}x")
                        """,
                        options = listOf("4,4", "4,5", "5,5", "5,4"),
                        correctIndices = setOf(1),
                        explanation = "Postfix `x++` returns the original value `4` to `y`, then increments `x` to `5`.",
                    ),
                ),
                nextLessonId = "kt-lesson-018",
            )
        )

        val l18 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-018",
                moduleId = modId,
                orderIndex = 2,
                title = "Comparison, Logical Operators & Operator Precedence",
                shortDescription = "Combine boolean conditions cleanly and control evaluation order with precedence and parentheses.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Use `==`, `!=`, `<`, `<=`, `>`, `>=` to compare values.",
                    "Combine conditions using short-circuiting `&&`, `||`, and `!`.",
                    "Apply operator precedence rules and parentheses to prevent subtle logic bugs.",
                ),
                introduction = "Decision making depends on accurate boolean expressions. Knowing how Kotlin evaluates `==`, `&&`, `||`, and arithmetic precedence ensures your conditions behave exactly as intended.",
                theory = """
                    Comparison Operators (produce `Boolean`):
                    • `==` (structural equality — calls `.equals()` safely even on nulls!), `!=` (not equal)
                    • `<`, `<=`, `>`, `>=`

                    Logical Operators (with short-circuiting):
                    • `&&` (AND): `true` only if BOTH sides are `true`. Stops early if the left side is `false`.
                    • `||` (OR): `true` if EITHER side is `true`. Stops early if the left side is `true`.
                    • `!` (NOT): inverts a boolean (`!true == false`).

                    Operator Precedence (highest to lowest among common operators):
                    1. Postfix/Prefix (`++`, `--`, `!`)
                    2. Multiplicative (`*`, `/`, `%`)
                    3. Additive (`+`, `-`)
                    4. Comparisons (`<`, `>`, `<=`, `>=`, `==`, `!=`)
                    5. Logical AND (`&&`)
                    6. Logical OR (`||`)
                    7. Assignment (`=`, `+=`)

                    When in doubt, always use parentheses `(...)` to make precedence unmistakable!
                """,
                definitions = listOf(
                    "Structural Equality (==)" to "Compares value contents (unlike Java `==` on objects which compares memory references).",
                    "Short-Circuit Evaluation" to "Skipping evaluation of the right-hand operand in `&&` or `||` when the left-hand side already determines the final result.",
                ),
                syntax = """
                    val canStartQuiz = isEnrolled && (progress >= 0 || isPreviewMode)
                """,
                syntaxSymbols = listOf(
                    "==" to "Checks whether two values are structurally equal.",
                    "&&" to "Logical AND (higher precedence than `||`).",
                    "||" to "Logical OR.",
                ),
                codeTitle = "Comparisons, Logic & Precedence",
                filePath = "src/main/kotlin/level01/LogicalPrecedence.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val mathResult = 2 + 3 * 4
                        val groupedResult = (2 + 3) * 4
                        println("2 + 3 * 4 = ${'$'}mathResult, (2 + 3) * 4 = ${'$'}groupedResult")

                        val score = 82
                        val hasSubmitted = true
                        val hasPenalty = false

                        val passed = hasSubmitted && score >= 70 && !hasPenalty
                        println("Passed course check: ${'$'}passed")

                        val a = "Kotlin"
                        val b = String(charArrayOf('K', 'o', 't', 'l', 'i', 'n'))
                        println("Structural equality (==): ${'$'}{a == b}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–4 show `*` binding tighter than `+`, and how `(...)` overrides order.",
                    "Lines 6–10 combine boolean checks using `&&`, `>=`, and `!`.",
                    "Lines 12–14 demonstrate that `==` checks structural content equality (`true`) even for two separate String instances.",
                ),
                expectedOutput = """
                    2 + 3 * 4 = 14, (2 + 3) * 4 = 20
                    Passed course check: true
                    Structural equality (==): true
                """,
                androidExample = null,
                realWorldUseCase = "Access control rules (`isAuthenticated && (isOwner || isAdmin)`) require explicit parentheses because `&&` binds tighter than `||`.",
                commonMistakes = listOf(
                    "Mixing `&&` and `||` without parentheses, accidentally grouping `A || B && C` as `A || (B && C)` when `(A || B) && C` was intended.",
                ),
                debuggingGuide = listOf(
                    "Break complex boolean conditions into named `val` booleans (e.g., `val isEligible = ...`) so you can print or inspect each part.",
                ),
                exerciseTitle = "Access Eligibility Expression",
                exercisePrompt = "Evaluate whether a user can unlock a badge: `lessonsDone >= 5 && (quizScore >= 70 || hasBonus)`.",
                exerciseStarterCode = """
                    fun main() {
                        val lessonsDone = 6
                        val quizScore = 65
                        val hasBonus = true
                        // Compute unlocked Boolean and print it
                    }
                """,
                exerciseHint = "Keep parentheses around `quizScore >= 70 || hasBonus`.",
                exerciseSolution = """
                    fun main() {
                        val lessonsDone = 6
                        val quizScore = 65
                        val hasBonus = true
                        val unlocked = lessonsDone >= 5 && (quizScore >= 70 || hasBonus)
                        println("Badge unlocked: ${'$'}unlocked")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin `==` performs safe structural equality; `===` checks reference identity.",
                    "`&&` has higher precedence than `||`—use parentheses for clarity.",
                ),
                references = listOf("Next Module: Type Conversion"),
                topics = listOf(
                    "Comparison & Logical Operators" to "`==`, `!=`, `<`, `>`, `&&`, `||`, `!`.",
                    "Operator Precedence" to "Evaluation order and grouping with parentheses.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(true || false && false)` output?",
                        options = listOf("true", "false", "null", "Compile error"),
                        correctIndices = setOf(0),
                        explanation = "`&&` has higher precedence than `||`, so `false && false` evaluates to `false`, and `true || false` evaluates to `true`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In Kotlin, what does `stringA == stringB` compare?",
                        options = listOf("Memory addresses only", "Structural content equality", "Hash codes only", "String lengths only"),
                        correctIndices = setOf(1),
                        explanation = "`==` in Kotlin translates to structural `.equals()` safely.",
                    ),
                ),
                previousLessonId = "kt-lesson-017",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 9,
            title = "Basic Operators",
            description = "Arithmetic, assignment, comparison, logical operators, increment/decrement, and operator precedence.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l17, l18),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-01-module-10"
        val l19 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-019",
                moduleId = modId,
                orderIndex = 1,
                title = "Explicit Type Conversions: toInt(), toLong(), toDouble(), toString()",
                shortDescription = "Convert between numeric types and strings explicitly using Kotlin's conversion methods.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Understand why Kotlin forbids implicit numeric widening (e.g., `Int` to `Long`).",
                    "Use `.toInt()`, `.toLong()`, `.toFloat()`, `.toDouble()`, and `.toString()` accurately.",
                ),
                introduction = "Many bugs in C or Java stem from silent implicit conversions that lose precision or change signs. Kotlin makes every type conversion explicit and visible.",
                theory = """
                    No Implicit Widening:
                    In Java, `int a = 5; long b = a;` compiles silently. In Kotlin, `val a: Int = 5; val b: Long = a` is a compile-time error! You must explicitly write `a.toLong()`.

                    Every Kotlin numeric type provides explicit conversion methods:
                    • `.toByte()`, `.toShort()`, `.toInt()`, `.toLong()`, `.toFloat()`, `.toDouble()`, `.toString()`

                    Note: Arithmetic between mixed types (e.g., `5 + 2.5`) works because the `+` operator is overloaded for `Int + Double`, returning `Double`. Assignment between variables of different types still requires explicit conversion.
                """,
                definitions = listOf(
                    "Explicit Conversion" to "Calling a conversion method like `.toDouble()` or `.toLong()` directly in code.",
                ),
                syntax = """
                    val count: Int = 42
                    val countLong: Long = count.toLong()
                    val countDouble: Double = count.toDouble()
                    val label: String = count.toString()
                """,
                syntaxSymbols = listOf(
                    ".toLong()" to "Converts a numeric value explicitly to a 64-bit `Long`.",
                    ".toDouble()" to "Converts a value explicitly to a 64-bit `Double`.",
                ),
                codeTitle = "Explicit Conversions in Practice",
                filePath = "src/main/kotlin/level01/ExplicitConversions.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val completed: Int = 3
                        val total: Int = 4

                        // Convert one operand to Double before dividing
                        val fraction: Double = completed.toDouble() / total
                        val percent: Int = (fraction * 100).toInt()
                        val totalLong: Long = total.toLong()
                        val displayText: String = percent.toString() + "%"

                        println("Fraction=${'$'}fraction, Percent=${'$'}displayText, TotalLong=${'$'}totalLong")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–3 declare integer progress counts.",
                    "Line 6 converts `completed` to `Double` before dividing so `3.0 / 4` produces `0.75`.",
                    "Line 7 converts `75.0` back to `Int` (`75`).",
                    "Lines 8–9 demonstrate `.toLong()` and `.toString()`.",
                ),
                expectedOutput = """
                    Fraction=0.75, Percent=75%, TotalLong=4
                """,
                androidExample = "Progress bars in Compose (`LinearProgressIndicator(progress = { completed.toFloat() / total.toFloat() })`) convert integer lesson counts to `Float` explicitly.",
                realWorldUseCase = "Calculating percentage bars, converting database integer IDs to `Long`, and formatting numeric metrics for UI labels.",
                commonMistakes = listOf(
                    "Assigning an `Int` variable directly to a `Long` or `Double` parameter without `.toLong()` / `.toDouble()`.",
                ),
                debuggingGuide = listOf(
                    "Compiler error 'Argument type mismatch: actual type is Int, but Long was expected' -> append `.toLong()`.",
                ),
                exerciseTitle = "Convert & Compute Average",
                exercisePrompt = "Given `val sum = 19` and `val count = 4`, compute the exact `Double` average using `.toDouble()`.",
                exerciseStarterCode = """
                    fun main() {
                        val sum = 19
                        val count = 4
                        // Compute exact Double average
                    }
                """,
                exerciseHint = "Write `val avg = sum.toDouble() / count`.",
                exerciseSolution = """
                    fun main() {
                        val sum = 19
                        val count = 4
                        val avg = sum.toDouble() / count
                        println("Average = ${'$'}avg")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin requires explicit conversion calls between numeric types.",
                    "Convert integers with `.toDouble()` or `.toFloat()` before dividing when fractional precision is needed.",
                ),
                references = listOf("Next Lesson: Handling Conversion Truncation & Errors"),
                topics = listOf(
                    "Explicit Conversions" to "Why Kotlin forbids implicit numeric conversions.",
                    "Standard Conversion Methods" to "`.toInt()`, `.toLong()`, `.toDouble()`, `.toString()`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does this code fail to compile?",
                        codeSnippet = """
                            val lessons: Int = 10
                            val id: Long = lessons
                        """,
                        options = listOf(
                            "Int cannot hold 10",
                            "Kotlin does not allow implicit widening from Int to Long; use `lessons.toLong()`",
                            "`Long` must be nullable",
                            "Missing semicolon",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin forbids implicit widening between numeric variables; explicit `.toLong()` is required.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `9.99.toInt()` rounds up to `10`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `.toInt()` truncates the fractional part toward zero, producing `9`.",
                    ),
                ),
                nextLessonId = "kt-lesson-020",
            )
        )

        val l20 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-020",
                moduleId = modId,
                orderIndex = 2,
                title = "Numeric Truncation, Overflow & Safe Conversion Errors",
                shortDescription = "Avoid silent precision loss, integer overflow, and NumberFormatException during conversions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Predict what happens during narrowing conversions (`Long.toInt()`, `Double.toInt()`).",
                    "Prevent `NumberFormatException` when converting strings to numbers.",
                ),
                introduction = "Explicit conversions don't automatically mean lossless conversions. Converting a huge `Long` to `Int` or a malformed string to `Int` can silently corrupt data or crash.",
                theory = """
                    Three conversion pitfalls to watch for:
                    1. Fractional Truncation: `3.99.toInt()` drops `.99` and yields `3` (use `kotlin.math.roundToInt()` if rounding is desired).
                    2. Narrowing Overflow: Converting a `Long` larger than `Int.MAX_VALUE` (`2_147_483_647`) via `.toInt()` wraps bits into a negative or unexpected integer!
                    3. String Parsing Failures: `\"12.5\".toInt()` throws `NumberFormatException`. Always validate with `.toIntOrNull()` / `.toDoubleOrNull()`.
                """,
                definitions = listOf(
                    "Truncation" to "Discarding fractional digits or high-order bits during conversion.",
                    "Overflow" to "When a value exceeds the maximum range of its target numeric type.",
                ),
                syntax = """
                    val rounded = kotlin.math.round(3.8).toInt()
                    val safeInt = text.toIntOrNull()
                """,
                syntaxSymbols = listOf(
                    "toIntOrNull()" to "Safe string-to-Int conversion returning `null` instead of throwing.",
                ),
                codeTitle = "Safe vs Unsafe Conversions",
                filePath = "src/main/kotlin/level01/ConversionErrors.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    import kotlin.math.roundToInt

                    fun safeLongToInt(value: Long): Int? {
                        return if (value in Int.MIN_VALUE..Int.MAX_VALUE) value.toInt() else null
                    }

                    fun main() {
                        val scoreDouble = 89.7
                        println("Truncated toInt(): ${'$'}{scoreDouble.toInt()}")
                        println("Rounded roundToInt(): ${'$'}{scoreDouble.roundToInt()}")

                        println("Safe 500L -> Int: ${'$'}{safeLongToInt(500L)}")
                        println("Safe 5_000_000_000L -> Int: ${'$'}{safeLongToInt(5_000_000_000L)}")
                        println("Safe parse '42.0' as Int?: ${'$'}{"42.0".toIntOrNull()}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 3–5 check `Int.MIN_VALUE..Int.MAX_VALUE` before narrowing a `Long` to `Int`.",
                    "Lines 9–10 contrast truncation (`89`) vs rounding (`90`).",
                    "Lines 12–14 show safe range-checked narrowing and `toIntOrNull()` rejecting decimal string `\"42.0\"`.",
                ),
                expectedOutput = """
                    Truncated toInt(): 89
                    Rounded roundToInt(): 90
                    Safe 500L -> Int: 500
                    Safe 5000000000L -> Int: null
                    Safe parse '42.0' as Int?: null
                """,
                androidExample = null,
                realWorldUseCase = "Validating server JSON numeric fields and preventing 32-bit integer wrap-around on user IDs or byte counts.",
                commonMistakes = listOf(
                    "Assuming `\"42.0\".toIntOrNull()` returns `42`—it returns `null` because `.0` is not valid integer syntax (parse with `toDoubleOrNull()?.toInt()` if decimals are allowed).",
                ),
                debuggingGuide = listOf(
                    "If a large positive `Long` suddenly becomes negative after `.toInt()`, check for 32-bit overflow.",
                ),
                exerciseTitle = "Range-Checked Byte Converter",
                exercisePrompt = "Write `toSafeByte(n: Int): Byte?` returning `n.toByte()` only if `n in Byte.MIN_VALUE..Byte.MAX_VALUE`, else `null`.",
                exerciseStarterCode = """
                    fun toSafeByte(n: Int): Byte? {
                        return null
                    }

                    fun main() {
                        println(toSafeByte(100))
                        println(toSafeByte(300))
                    }
                """,
                exerciseHint = "Use `if (n in Byte.MIN_VALUE..Byte.MAX_VALUE) n.toByte() else null`.",
                exerciseSolution = """
                    fun toSafeByte(n: Int): Byte? {
                        return if (n in Byte.MIN_VALUE..Byte.MAX_VALUE) n.toByte() else null
                    }

                    fun main() {
                        println(toSafeByte(100))
                        println(toSafeByte(300))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use `roundToInt()` instead of `.toInt()` when rounding decimals.",
                    "Guard narrowing conversions (`Long` -> `Int`) against overflow.",
                    "Use `toIntOrNull()` / `toDoubleOrNull()` for string parsing.",
                ),
                references = listOf("Level 1 Complete! Continue to Level 2: Basic Programming Concepts"),
                topics = listOf(
                    "Truncation & Rounding" to "`.toInt()` truncation vs `roundToInt()`.",
                    "Overflow & Safe Parsing" to "Range checks and `toIntOrNull()`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `println(7.9.toInt())` print?",
                        options = listOf("8", "7", "7.9", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`.toInt()` truncates toward zero, returning `7`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which expression safely parses `\"99\"` without ever throwing `NumberFormatException`?",
                        options = listOf("\"99\".toInt()", "\"99\".toIntOrNull()", "\"99\" as Int", "Int(\"99\")"),
                        correctIndices = setOf(1),
                        explanation = "`toIntOrNull()` returns `null` on invalid text instead of throwing an exception.",
                    ),
                ),
                previousLessonId = "kt-lesson-019",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 10,
            title = "Type Conversion",
            description = "Explicit numeric conversions, toInt(), toLong(), toDouble(), toString(), truncation, and safe conversion error handling.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l19, l20),
        )
    }
}
