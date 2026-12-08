package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level10ContentPart2 {

    fun buildModules9To16(): List<CourseModule> = listOf(
        module09(),
        module10(),
        module11(),
        module12(),
        module13(),
        module14(),
        module15(),
        module16(),
    )

    private fun module09(): CourseModule {
        val modId = "kt-level-10-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-241",
                moduleId = modId,
                orderIndex = 9,
                title = "Smart Casts",
                shortDescription = "Leverage Kotlin's flow-sensitive compiler tracking (`!= null`, `is`, `||`/`&&` short-circuits, and `when`) to use narrowed types automatically with zero casts.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Observe automatic smart casts inside `if (x != null)`, negated guards (`if (x == null) return`), `&&` / `||` expressions, and `when` branches.",
                    "See how Kotlin contracts (`isNullOrBlank()`, `require`, `check`) extend smart casting into helper functions!",
                    "Notice how Kotlin 2.0+ K2 compiler smart-casts captured local `val`s and inline conditions even smarter.",
                ),
                introduction = """
                    In older languages, even right after writing `if (x instanceof String)`, you still had to write ugly redundant casts `((String) x).length()` on the very next line.
                    
                    Kotlin's compiler performs **data-flow analysis** automatically: once a check proves `x` cannot be `null` (or must be `Success`), the compiler **smart-casts** `x` automatically for the remainder of that branch or scope!
                """,
                theory = """
                    **Every Pattern Where Smart Casts Trigger**
                    1. **`if (x != null) use(x)`** and its dual **`if (x == null) return; use(x)`**.
                    2. **Boolean short-circuits**: `if (s != null && s.isNotEmpty())` (right side knows `s` is non-null!) and `if (s == null || s.isEmpty()) return` (right side knows `s != null` because `s == null` was false!).
                    3. **Exhaustive `when` over sealed hierarchies**: Each `is Branch` branch accesses subclass fields directly.
                    4. **Kotlin Stdlib Contracts**: Functions like `require(x != null)` and `!str.isNullOrEmpty()` tell the compiler via `contract { returns(false) implies (this@isNullOrEmpty != null) }` that `str` is safe below!
                """,
                definitions = listOf(
                    "Smart Cast" to "Automatic compile-time narrowing of a variable's type inside a scope where prior checks guarantee its runtime type or non-nullity.",
                    "Compiler Contract" to "Metadata on stdlib helpers (`require`, `check`, `isNullOrBlank`) informing data-flow analysis about guarantees upon return.",
                ),
                syntax = """
                    fun greet(name: String?): String {
                        if (name.isNullOrBlank()) return "Hello, Guest"
                        return "Hello, ${'$'}{name.trim()}" // `name` smart-cast to String via stdlib contract!
                    }
                """,
                syntaxSymbols = listOf(
                    "!= null && ..." to "Right-hand operand sees smart-cast non-null type.",
                    "isNullOrBlank()" to "Stdlib contract narrows receiver to non-null `String` when returning `false`.",
                ),
                codeTitle = "Data-Flow Smart Casts Across Conditions & Contracts",
                filePath = "src/main/kotlin/level10/m09/SmartCastsDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing `&&`/`||` smart casts, `when` narrowing, and `isNullOrBlank()` contract.",
                sourceCode = """
                    package level10.m09

                    sealed interface PaymentState
                    data class Paid(val receiptId: String, val amountCents: Long) : PaymentState
                    data class Declined(val reason: String) : PaymentState

                    fun formatMessage(input: String?): String {
                        if (input.isNullOrBlank()) return "Empty message"
                        // Contract on isNullOrBlank() smart-casts `input` from String? -> String!
                        return input.trim().uppercase()
                    }

                    fun describePayment(state: PaymentState?): String = when (state) {
                        null -> "No payment attempted"
                        is Paid -> "Paid ${'$'}{state.amountCents}c (#${'$'}{state.receiptId})"
                        is Declined -> "Declined: ${'$'}{state.reason}"
                    }

                    fun main() {
                        println(formatMessage("   kotlin rocks  "))
                        println(formatMessage("   "))

                        val coupon: String? = "SAVE20"
                        val validCoupon = coupon != null && coupon.startsWith("SAVE")
                        println("Valid SAVE coupon? ${'$'}validCoupon")
                        println(describePayment(Paid("RC-901", 4900L)))
                    }
                """,
                lineByLine = listOf(
                    "Call `input.isNullOrBlank()`: because its stdlib contract states returning `false` implies `input != null`, `input.trim()` compiles without `?.` on the next line!",
                    "Handle `PaymentState?` cleanly in one `when (state)` covering `null` plus both sealed subtypes with automatic smart casts.",
                    "Short-circuit `coupon != null && coupon.startsWith(\"SAVE\")` cleanly in one condition.",
                ),
                expectedOutput = """
                    KOTLIN ROCKS
                    Empty message
                    Valid SAVE coupon? true
                    Paid 4900c (#RC-901)
                """,
                androidExample = """
                    // Compose screen switching seamlessly over sealed UiState<T>
                    when (val state = uiState) {
                        is UiState.Loading -> LoadingIndicator()
                        is UiState.Success -> ContentList(state.items)
                        is UiState.Error -> ErrorBanner(state.message)
                    }
                """,
                realWorldUseCase = "Clean Compose state rendering, concise validation helpers without redundant `?.`, and type-safe sealed event dispatch.",
                commonMistakes = listOf(
                    "Using `!text.isNullOrBlank()` works, whereas writing a custom `fun isValid(s: String?): Boolean = !s.isNullOrBlank()` does NOT automatically smart-cast unless you add a Kotlin contract or use stdlib directly!",
                ),
                debuggingGuide = listOf(
                    "Expected a smart cast after calling your own `hasText(s)` helper? Return `s?.takeIf { ... }` or use `s.isNullOrBlank()` directly instead of wrapping in a plain Boolean helper.",
                ),
                exerciseTitle = "Short-Circuit Or Guard",
                exercisePrompt = "Write `safeFirstChar(text: String?): Char` using a single `if (text == null || text.isEmpty()) return '?'` guard and observe `text[0]` smart-cast directly!",
                exerciseStarterCode = """
                    fun safeFirstChar(text: String?): Char {
                        // TODO
                        return '?'
                    }
                """,
                exerciseHint = "Because `||` only evaluates RHS when `text == null` is `false`, `text.isEmpty()` sees non-null `text`, and lines below see non-null `text`!",
                exerciseSolution = """
                    fun safeFirstChar(text: String?): Char {
                        if (text == null || text.isEmpty()) return '?'
                        return text[0] // smart-cast to String!
                    }

                    fun main() {
                        println(safeFirstChar("Kotlin"))
                        println(safeFirstChar(null))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin tracks `!= null`, `is`, `||`/`&&` short-circuits, and `when` branches to smart-cast immutable references automatically.",
                    "Stdlib contracts (`isNullOrBlank`, `require`, `check`) propagate non-null guarantees to subsequent lines.",
                ),
                references = listOf(
                    "Kotlin Docs: Smart Casts & Contracts",
                ),
                topics = listOf(
                    "Flow-Sensitive Narrowing" to "How `if`, `when`, `&&`, and `||` eliminate manual casts.",
                    "Stdlib Contracts" to "Why `isNullOrBlank()` and `require(x != null)` unlock smart casts.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `if (text == null || text.isEmpty()) return`, why does `text.isEmpty()` compile without `?.`?",
                        options = listOf(
                            "Short-circuit `||` reaches RHS only when `text == null` is `false`, so `text` is smart-cast to `String`",
                            "`isEmpty()` accepts nullable receivers without warning",
                            "`||` turns `String?` into `Any`",
                            "It only compiles on Android",
                        ),
                        correctIndices = setOf(0),
                        explanation = "If `text == null` were `true`, `||` would immediately short-circuit to `return` without evaluating `text.isEmpty()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `if (!str.isNullOrBlank())` smart-casts `str` to non-null `String` inside the `if` body.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `CharSequence?.isNullOrBlank()` carries a Kotlin compiler contract.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "If you write your own `fun checkNonNull(s: String?): Boolean = s != null`, does `if (checkNonNull(x)) x.length` smart-cast `x` automatically?",
                        options = listOf(
                            "Yes always",
                            "No, plain user functions don't propagate smart casts unless annotated with experimental contracts",
                            "Yes for `String` only",
                            "Only in `when`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Without a contract, the compiler treats `checkNonNull(x)` as an opaque Boolean return.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all expressions where Kotlin smart-casts `x: String?` cleanly:",
                        options = listOf(
                            "val a = x ?: return; a.length",
                            "if (x != null) x.uppercase()",
                            "requireNotNull(x); x.lowercase()",
                            "val b = x.length // without checking x",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Raw `x.length` fails compilation because `x` may be `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `when (state)` on a `sealed interface PaymentState` inside `describePayment(state: PaymentState?)` require a `null ->` branch?",
                        options = listOf(
                            "`PaymentState?` includes `null` in addition to the sealed subtypes",
                            "`sealed interface` forces an `else` always",
                            "`Paid` is nullable",
                            "`when` ignores sealed hierarchies",
                        ),
                        correctIndices = setOf(0),
                        explanation = "A nullable sealed reference can hold `null`, so exhaustive `when` handles `null` plus each sealed subclass.",
                    ),
                ),
                previousLessonId = "kt-lesson-240",
                nextLessonId = "kt-lesson-242",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 9,
            title = "Smart Casts",
            description = "Harness flow-sensitive smart casts across conditions, sealed when blocks, and stdlib contracts.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-10-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-242",
                moduleId = modId,
                orderIndex = 10,
                title = "Smart Cast Limitations",
                shortDescription = "Understand *why* Kotlin refuses smart casts on mutable `var` properties, `open val`s, custom getters, and delegated properties—and fix them cleanly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Explain the 4 cases where smart cast is rejected: mutable `var` property, `var` local captured/mutated in lambdas, `open val` (subclass could override with changing getter), and custom `val` getter / delegated `val by`.",
                    "Understand the concurrency & re-entrancy soundness reason behind each restriction.",
                    "Apply the canonical fixes: local `val snapshot = prop`, `prop?.let { ... }`, or `when (val s = uiState)`!",
                ),
                introduction = """
                    Every Kotlin developer eventually hits this puzzling compiler error right after an explicit `if (currentUser != null)` check:
                    > *Smart cast to 'User' is impossible, because 'currentUser' is a mutable property that could have been changed by this time.*
                    
                    Far from a compiler limitation, this safeguard prevents subtle **TOCTOU (Time-of-Check to Time-of-Use)** race conditions! Understanding *why* it happens gives you instant one-line fixes.
                """,
                theory = """
                    **Why the Compiler Refuses Smart Casts in 4 Cases**
                    1. **Mutable `var` Properties (in a class/object/package)**: Another thread—or a method you call between `if` and usage—could overwrite `var prop = null`!
                    2. **`val` With Custom Getter or `by` Delegate**: Calling `prop` twice executes the `get()` block twice, which could return non-null the first time and `null` the second!
                    3. **`open val` Property**: A subclass could override an `open val` with a changing custom getter!
                    4. **`var` Local Variable Mutated in a Closure**: A lambda capturing a `var` boxes it in a `Ref`, meaning concurrent or re-entrant lambda calls can mutate it between check and read.

                    **The Universal Fix: Immutable Local Snapshot (`val` / `when (val s = ...)` / `?.let`)**
                    Copy the reference once into a local `val` (`val user = currentUser ?: return`, or `when (val s = uiState)`). Now the local `val` lives exclusively on the current call frame and can NEVER change!
                """,
                definitions = listOf(
                    "TOCTOU Race" to "Time-of-Check to Time-of-Use bug where a shared mutable property turns `null` or changes type after being checked.",
                    "Local Snapshot Capture" to "Assigning `val local = mutableProp` (or `when (val s = prop)`) so smart casting applies safely to the stable stack reference.",
                ),
                syntax = """
                    class AccountHolder {
                        var currentEmail: String? = null
                        val computedTag: String? get() = if (currentEmail != null) "ok" else null

                        fun send() {
                            val email = currentEmail ?: return // local val smart-casts safely!
                            println("Sending to ${'$'}email")
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "when (val s = prop)" to "Captures `prop` once into local immutable `s` cleanly for all branches.",
                    "prop?.let { safe -> ... }" to "Captures non-null value into lambda parameter `safe`.",
                ),
                codeTitle = "Fixing All 4 Smart-Cast Rejections Cleanly",
                filePath = "src/main/kotlin/level10/m10/SmartCastLimitationsDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing `var` property, `open val`, custom getter, and local snapshot fixes.",
                sourceCode = """
                    package level10.m10

                    open class BaseConfig {
                        open val endpoint: String? = "https://api.example.com"
                    }

                    class MutableSessionBox(private val config: BaseConfig) {
                        var activeToken: String? = "tok-123"
                        val dynamicNote: String?
                            get() = if (activeToken != null) "signed" else null

                        fun runDiagnostics() {
                            // Fix 1: local val capture for `var activeToken`
                            val token = activeToken
                            if (token != null) {
                                println("Token length = ${'$'}{token.length}")
                            }

                            // Fix 2: `?.let` capture for custom getter `dynamicNote`
                            dynamicNote?.let { note ->
                                println("Dynamic note upper = ${'$'}{note.uppercase()}")
                            }

                            // Fix 3: `when (val ep = ...)` capture for `open val`
                            when (val ep = config.endpoint) {
                                null -> println("No endpoint")
                                else -> println("Endpoint host prefix = ${'$'}{ep.take(12)}")
                            }
                        }
                    }

                    fun main() {
                        val box = MutableSessionBox(BaseConfig())
                        box.runDiagnostics()
                    }
                """,
                lineByLine = listOf(
                    "Capture `var activeToken` into local `val token` before checking `!= null`.",
                    "Evaluate custom getter `dynamicNote` *once* with `?.let { note -> ... }` so getter isn't invoked twice.",
                    "Capture `open val endpoint` into `val ep` inside `when (val ep = config.endpoint)`.",
                ),
                expectedOutput = """
                    Token length = 7
                    Dynamic note upper = SIGNED
                    Endpoint host prefix = https://api.
                """,
                androidExample = """
                    // In Jetpack Compose / ViewModel: ALWAYS snapshot mutable `var` or delegated `State<T>` values:
                    val message = errorMessage // val capture smart-casts cleanly inside if (message != null)
                """,
                realWorldUseCase = "Preventing NPE crashes on shared ViewModel properties, delegated Compose `by remember { mutableStateOf(...) }` states, and `open` library base classes.",
                commonMistakes = listOf(
                    "Seeing the smart-cast error on `var prop` and 'fixing' it by typing `if (prop != null) prop!!.doWork()`—that hides the race condition instead of fixing it!",
                    "Calling a custom getter twice (`if (box.next != null) use(box.next)`), accidentally popping or recomputing two different values!",
                ),
                debuggingGuide = listOf(
                    "Saw `Smart cast to X is impossible`? Capture into `val x = original` or use `original?.let { ... }`—never slap `!!` on it.",
                ),
                exerciseTitle = "Fix Three Impossible Smart Casts",
                exercisePrompt = "Rewrite a class function that uses unsafe `!!` on `var cached: String?` and `val generated: String? get() = ...` to use safe local snapshots instead.",
                exerciseStarterCode = """
                    class Cache {
                        var cached: String? = "data"
                        val generated: String? get() = cached
                        fun printLengths() {
                            // Fix cleanly without !!:
                            if (cached != null) println(cached!!.length)
                            if (generated != null) println(generated!!.length)
                        }
                    }
                """,
                exerciseHint = "Use `cached?.let { println(it.length) }` and `generated?.let { println(it.length) }` (or local `val`s).",
                exerciseSolution = """
                    class Cache {
                        var cached: String? = "data"
                        val generated: String? get() = cached
                        fun printLengths() {
                            val localCached = cached
                            if (localCached != null) println(localCached.length)
                            generated?.let { println(it.length) }
                        }
                    }

                    fun main() {
                        Cache().printLengths()
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Smart casts fail on `var` properties, custom/delegated getters, `open val`s, and closure-mutated locals because values can change after the check.",
                    "Always fix by reading once into a local `val` (`val x = prop`, `when (val x = prop)`, or `prop?.let { ... }`)—never with `!!`.",
                ),
                references = listOf(
                    "Kotlin Docs: Smart Casts — Mutability & Open Properties",
                ),
                topics = listOf(
                    "Four Smart-Cast Blockers" to "`var` properties, custom getters/`by` delegates, `open val`, and mutated closure locals.",
                    "Immutable Local Captures" to "Eliminating TOCTOU races with local `val` and `?.let`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why can't Kotlin smart-cast a `val prop: String? get() = ...` property?",
                        options = listOf(
                            "A custom getter runs code on every read, so a second read could return `null` even after the first returned non-null",
                            "Custom getters only return `Any`",
                            "Kotlin forbids `val` properties with `get()`",
                            "Smart casts ignore `String?`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Custom getters have no backing-field stability guarantee across two separate property accesses.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the cleanest, safest fix when Kotlin says `Smart cast to User is impossible because 'currentUser' is a mutable property`?",
                        options = listOf(
                            "Add `!!`: `currentUser!!.name`",
                            "Copy into an immutable local `val`: `val user = currentUser ?: return`",
                            "Change `User` to `Any`",
                            "Make `name` a `var`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Reading `currentUser` once into local `val user` eliminates any concurrent modification race and enables safe smart casting.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `open val title: String?` in an unsealed class can be smart-cast cleanly inside the base class.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! A subclass could override `open val title` with a custom `get()` returning different values on each read.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which declarations *DO* allow Kotlin smart casting directly?",
                        options = listOf(
                            "Local `val x: String?`",
                            "`private val x: String?` with default backing field in the same module",
                            "`var prop: String?` shared class property",
                            "`val x: String? by lazy { ... }` (delegated property)",
                        ),
                        correctIndices = setOf(0, 1),
                        explanation = "Local `val` and non-open backing-field `private val` in the same module are guaranteed stable; `var` and delegated `val` require local capture.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `when (val state = viewModel.uiState)`, what does `val state =` accomplish?",
                        options = listOf(
                            "Reads `uiState` once into a local immutable variable so every `is Branch` smart-casts cleanly",
                            "Turns `uiState` into a `MutableState`",
                            "Creates a deep copy of all fields",
                            "Prevents `null` from matching",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Subject-variable binding captures `uiState` once cleanly for the entire `when` block.",
                    ),
                ),
                previousLessonId = "kt-lesson-241",
                nextLessonId = "kt-lesson-243",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 10,
            title = "Smart Cast Limitations",
            description = "Diagnose why var properties, open vals, and custom getters block smart casts and fix them with local snapshots.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-10-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-243",
                moduleId = modId,
                orderIndex = 11,
                title = "Explicit Type Conversion",
                shortDescription = "Understand why Kotlin intentionally forbids implicit widening (`Int -> Long`, `Float -> Double`), requiring explicit `.toLong()` / `.toDouble()` calls.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain why Kotlin rejects `val a: Int = 5; val b: Long = a` (no silent widening!).",
                    "Understand how explicit conversion protects equality (`Int(5) == Long(5)` is illegal—preventing broken `Set`/`Map` lookups across Java types!).",
                    "Distinguish literal convenience (`val big: Long = 5`) from variable expressions (`val big: Long = intVar.toLong()`).",
                ),
                introduction = """
                    In Java and C++, assigning an `int` variable to a `long` or `double` happens silently behind your back. That convenience hides silent precision loss (`Int -> Float`, `Long -> Double`) AND causes infamous Java bugs—such as `mapOf(1L to "ok")[1]` returning `null` because `Integer(1)` and `Long(1)` aren't equal!
                    
                    Kotlin forbids implicit numeric conversions completely, requiring explicit `.toLong()`, `.toDouble()`, `.toInt()`, and `.toChar()` methods.
                """,
                theory = """
                    **Why No Implicit Widening?**
                    1. **Equality Consistency**: Boxed `Int(5) != Long(5L)`. Rejecting mixed `Int == Long` at compile time saves debugging missed `Map`/`Set` hits!
                    2. **Precision Transparency**: Converting a large `Int` (`2_147_483_647`) to 32-bit `Float` silently rounds bits; `.toFloat()` makes that trade-off visible in code.
                    3. **Arithmetic Promotion Remains Convenience**: `1L + 3` compiles because `Long.plus(Int)` overload exists cleanly!
                """,
                definitions = listOf(
                    "Explicit Type Conversion" to "Calling `.toByte()`, `.toShort()`, `.toInt()`, `.toLong()`, `.toFloat()`, `.toDouble()`, or `.toChar()` intentionally rather than relying on implicit widening.",
                ),
                syntax = """
                    val count: Int = 42
                    val totalMs: Long = count.toLong()
                    val ratio: Double = count.toDouble() / 100
                """,
                syntaxSymbols = listOf(
                    ".toLong() / .toDouble()" to "Explicit widening conversions on numeric variables.",
                    "1L + intVar" to "Mixed-type arithmetic operators work cleanly without casting both operands.",
                ),
                codeTitle = "Explicit Numeric Conversion & Division Precision",
                filePath = "src/main/kotlin/level10/m11/ExplicitConversionDemo.kt",
                projectSetupNotes = "Pure Kotlin file contrasting integer vs floating division and explicit conversions.",
                sourceCode = """
                    package level10.m11

                    fun percent(completed: Int, total: Int): Double {
                        if (total <= 0) return 0.0
                        // Explicit .toDouble() avoids integer division 3 / 4 == 0!
                        return (completed.toDouble() / total) * 100.0
                    }

                    fun main() {
                        val items: Int = 1_500_000
                        val millisPerItem: Long = 2_000L
                        val totalDurationMs: Long = items.toLong() * millisPerItem // avoids Int overflow!

                        println("Progress %: ${'$'}{percent(3, 4)}")
                        println("Total ms (Long): ${'$'}totalDurationMs")
                        println("Mixed operator 1L + 5 = ${'$'}{1L + 5}")
                    }
                """,
                lineByLine = listOf(
                    "Convert `completed.toDouble()` *before* `/` so `(3 / 4)` yields `0.75`, not integer `0`.",
                    "Convert `items.toLong()` *before* multiplying by `2_000L` so product uses 64-bit arithmetic instead of overflowing 32-bit `Int`.",
                    "Demonstrate operator overload `1L + 5` works directly.",
                ),
                expectedOutput = """
                    Progress %: 75.0
                    Total ms (Long): 3000000000
                    Mixed operator 1L + 5 = 6
                """,
                androidExample = """
                    // Canvas / Jetpack Compose animation float progress from Int counts
                    val fraction: Float = completedSteps.toFloat() / totalSteps.coerceAtLeast(1)
                """,
                realWorldUseCase = "Preventing 32-bit timestamp/byte-count integer overflows and ProgressBar `0%` integer-division bugs.",
                commonMistakes = listOf(
                    "Writing `(completed / total).toDouble()` -> divides integers to `0` first, *then* converts `0` to `0.0`! Convert at least one operand *before* `/`.",
                    "Multiplying `val ms: Long = (seconds * 1000).toLong()` where `seconds: Int` -> `seconds * 1000` still overflows in `Int` before `.toLong()` runs! Write `seconds.toLong() * 1000`.",
                ),
                debuggingGuide = listOf(
                    "Got negative duration or `0.0` progress? Move `.toLong()` / `.toDouble()` onto the *first operand inside* the multiplication/division!",
                ),
                exerciseTitle = "Fix Overflow & Integer Division",
                exercisePrompt = "Fix `fun hoursToMs(hours: Int): Long = (hours * 3600 * 1000).toLong()` so `hours = 1000` returns `3_600_000_000_000L` without 32-bit overflow.",
                exerciseStarterCode = """
                    fun hoursToMs(hours: Int): Long = (hours * 3600 * 1000).toLong()
                """,
                exerciseHint = "Multiply starting with `hours.toLong() * 3_600_000L`.",
                exerciseSolution = """
                    fun hoursToMs(hours: Int): Long = hours.toLong() * 3_600L * 1_000L

                    fun main() {
                        println("1000h in ms = ${'$'}{hoursToMs(1000)}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin requires explicit `.toLong()`, `.toDouble()`, `.toInt()` conversions instead of silent widening.",
                    "Convert operands *before* multiplying or dividing (`x.toLong() * y`, `a.toDouble() / b`) to prevent overflow or integer truncation.",
                ),
                references = listOf(
                    "Kotlin Docs: Numbers — Explicit Conversions",
                ),
                topics = listOf(
                    "Zero Implicit Widening" to "Why `val b: Long = intVar` requires `.toLong()`.",
                    "Pre-Operation Conversion" to "Avoiding `Int` multiplication overflow and `0` division.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens when compiling `val x: Int = 10; val y: Long = x` in Kotlin?",
                        options = listOf(
                            "Widens silently to `10L`",
                            "Fails to compile: Type mismatch (requires `x.toLong()`)",
                            "Throws ClassCastException at runtime",
                            "Truncates `x`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin does not implicitly widen numeric variables; call `x.toLong()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `val pct: Double = (3 / 4).toDouble()` evaluate to?",
                        options = listOf("0.75", "0.0", "1.0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Integer division `3 / 4` runs first (`0`), then `.toDouble()` converts `0` to `0.0`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `val x: Long = 100` (using an integer literal directly) compiles without `.toLong()`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin infers literal `100` cleanly as `Long` when expected type `Long` is declared, whereas a variable `val i: Int = 100; val x: Long = i` fails.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which expressions avoid 32-bit `Int` overflow when `days = 50_000` (`Int`)?",
                        options = listOf(
                            "days.toLong() * 86_400_000L",
                            "86_400_000L * days",
                            "(days * 86_400_000).toLong()",
                            "days * 86_400_000L",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`(days * 86_400_000)` has a literal exceeding `Int` or overflows 32-bit math before `.toLong()` runs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why did Kotlin designers forbid `Int(5) == Long(5)`?",
                        options = listOf(
                            "Java's `Integer.equals(Long)` returns `false` (breaking `Map`/`Set` lookups), so Kotlin catches mismatched number comparisons at compile time",
                            "`Long` cannot store small numbers",
                            "`Int` has no `equals`",
                            "To speed up bytecode by 10x",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Preventing mismatched boxed numeric types preserves `Map`/`Set` consistency.",
                    ),
                ),
                previousLessonId = "kt-lesson-242",
                nextLessonId = "kt-lesson-244",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 11,
            title = "Explicit Type Conversion",
            description = "Understand Kotlin's intentional ban on silent numeric widening and avoid pre-conversion overflow traps.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-10-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-244",
                moduleId = modId,
                orderIndex = 12,
                title = "Number Conversion",
                shortDescription = "Handle narrowing conversions (`Long.toInt()`, `Double.toInt()`), truncation vs `roundToInt()`, `Double.isNaN()`, and `coerceIn` overflow bounds safely.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Contrast truncation (`3.9.toInt() == 3`, `-3.9.toInt() == -3`) with `kotlin.math.roundToInt()` (`4`, `-4`).",
                    "Prevent silent 32-bit bit-wraparound when narrowing `Long -> Int` using `coerceIn(Int.MIN_VALUE..Int.MAX_VALUE)` or range checks.",
                    "Guard `Double.NaN` and `Infinity` before calling `.roundToInt()` (which throws `IllegalArgumentException` on `NaN`!).",
                ),
                introduction = """
                    Widening `Int -> Long` never loses data. **Narrowing** (`Long -> Int`, `Double -> Int`, `Int -> Byte`) silently truncates fractions or wraps excess high bits around!
                    
                    Production financial, animation, and sensor code converts narrowing types safely with rounding helpers and explicit range bounds instead of trusting silent bit truncation.
                """,
                theory = """
                    **Truncation vs Rounding**
                    • `3.9.toInt()` -> `3` (drops fractional bits toward zero, so `-3.9.toInt() == -3`).
                    • `3.9.roundToInt()` (from `kotlin.math`) -> `4` (rounds to nearest integer; throws `IllegalArgumentException` on `Double.NaN`!).

                    **Narrowing Bit Truncation Trap (`Long -> Int`)**
                    `(3_000_000_000L).toInt()` does *NOT* clamp to `Int.MAX_VALUE`—it keeps only the lowest 32 bits, producing **`-1294967296`**! Always check `value in Int.MIN_VALUE..Int.MAX_VALUE` or `.coerceIn(Int.MIN_VALUE.toLong(), Int.MAX_VALUE.toLong()).toInt()`.
                """,
                definitions = listOf(
                    "Truncation Toward Zero" to "Behavior of `Double.toInt()` discarding decimal fractions cleanly toward 0.",
                    "Bitwise Narrowing Wraparound" to "Drop of upper bits when converting `Long -> Int` or `Int -> Byte`, flipping signs unpredictably unless clamped first.",
                ),
                syntax = """
                    import kotlin.math.roundToInt
                    val nearest = 3.6.roundToInt() // 4
                    val safeInt = longCount.coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()
                """,
                syntaxSymbols = listOf(
                    "roundToInt()" to "Rounds `Double`/`Float` to nearest `Int` (guard `isFinite()` first!).",
                    "coerceIn(...)" to "Clamps value safely into target integer range before narrowing.",
                ),
                codeTitle = "Safe Clamping, Rounding & Finite Guards",
                filePath = "src/main/kotlin/level10/m12/NumberConversionDemo.kt",
                projectSetupNotes = "Pure Kotlin file illustrating `roundToInt`, `coerceIn` bounds, and `NaN` guards.",
                sourceCode = """
                    package level10.m12

                    import kotlin.math.roundToInt

                    fun safeLongToNonNegativeInt(value: Long): Int =
                        value.coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()

                    fun safeDoubleToInt(value: Double, fallback: Int = 0): Int =
                        if (!value.isFinite()) fallback
                        else value.coerceIn(Int.MIN_VALUE.toDouble(), Int.MAX_VALUE.toDouble()).roundToInt()

                    fun main() {
                        val hugeLong = 3_000_000_000L
                        println("Raw hugeLong.toInt() wraparound : ${'$'}{hugeLong.toInt()}")
                        println("Safe clamped to Int             : ${'$'}{safeLongToNonNegativeInt(hugeLong)}")

                        println("3.9.toInt()=${'$'}{3.9.toInt()} vs roundToInt()=${'$'}{3.9.roundToInt()}")
                        println("Safe NaN conversion             : ${'$'}{safeDoubleToInt(Double.NaN, fallback = -1)}")
                    }
                """,
                lineByLine = listOf(
                    "Clamp `Long` safely to `[0, Int.MAX_VALUE]` before calling `.toInt()`.",
                    "Check `value.isFinite()` (rejects `NaN`, `+Infinity`, `-Infinity`) before rounding `Double`.",
                    "Contrast raw `3_000_000_000L.toInt()` negative bit-wrap against safe clamped `2147483647`.",
                ),
                expectedOutput = """
                    Raw hugeLong.toInt() wraparound : -1294967296
                    Safe clamped to Int             : 2147483647
                    3.9.toInt()=3 vs roundToInt()=4
                    Safe NaN conversion             : -1
                """,
                androidExample = """
                    // Safely clamp scroll offsets or byte sizes into Compose pixel Ints without NaN crashes
                """,
                realWorldUseCase = "Preventing negative progress bars from `Long -> Int` overflows on large file downloads (`> 2.1 GB`) and guarding `NaN` chart coordinates.",
                commonMistakes = listOf(
                    "Calling `(bytesDownloaded).toInt()` on a 3 GB file download -> wraps negative!",
                    "Calling `(total / count).roundToInt()` when `count == 0` produced `Double.NaN` -> throws `IllegalArgumentException: Cannot round NaN value`!",
                ),
                debuggingGuide = listOf(
                    "`IllegalArgumentException: Cannot round NaN value`? Guard `if (value.isFinite())` before `.roundToInt()`.",
                ),
                exerciseTitle = "Safe Download Percentage",
                exercisePrompt = "Compute `percentInt(downloadedBytes: Long, totalBytes: Long): Int` cleanly returning `0..100` even for `> 2 GB` files and `totalBytes <= 0`.",
                exerciseStarterCode = """
                    fun percentInt(downloadedBytes: Long, totalBytes: Long): Int = TODO()
                """,
                exerciseHint = "Return `0` if `totalBytes <= 0`, else `(downloadedBytes.toDouble() / totalBytes * 100.0).coerceIn(0.0, 100.0).roundToInt()`.",
                exerciseSolution = """
                    import kotlin.math.roundToInt

                    fun percentInt(downloadedBytes: Long, totalBytes: Long): Int {
                        if (totalBytes <= 0L) return 0
                        return ((downloadedBytes.toDouble() / totalBytes) * 100.0)
                            .coerceIn(0.0, 100.0)
                            .roundToInt()
                    }

                    fun main() {
                        println(percentInt(3_000_000_000L, 4_000_000_000L))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`toInt()` truncates decimals toward zero; `roundToInt()` rounds nearest (requiring finite inputs).",
                    "Narrowing `Long -> Int` silently discards upper bits unless clamped first with `coerceIn`.",
                    "Guard `.isFinite()` before rounding division results from external inputs.",
                ),
                references = listOf(
                    "Kotlin Docs: kotlin.math.roundToInt & Numeric Conversions",
                ),
                topics = listOf(
                    "Truncation vs Rounding" to "`.toInt()` vs `.roundToInt()` and `NaN` guards.",
                    "Bitwise Narrowing Traps" to "Clamping `Long` / `Double` ranges before narrowing to `Int`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `(-3.9).toInt()` evaluate to in Kotlin?",
                        options = listOf("-4", "-3", "3", "Throws IllegalArgumentException"),
                        correctIndices = setOf(1),
                        explanation = "`.toInt()` truncates toward zero, dropping `.9` to give `-3`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens when `(Double.NaN).roundToInt()` executes?",
                        options = listOf("Returns 0", "Returns Int.MIN_VALUE", "Throws IllegalArgumentException", "Returns null"),
                        correctIndices = setOf(2),
                        explanation = "`roundToInt()` throws `IllegalArgumentException: Cannot round NaN value.` unless guarded with `isFinite()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `(3_000_000_000L).toInt()` clamps automatically to `Int.MAX_VALUE` (`2_147_483_647`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `.toInt()` discards upper 32 bits, wrapping around to a negative number unless clamped explicitly with `coerceIn`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which values return `false` for `Double.isFinite()`?",
                        options = listOf("Double.NaN", "Double.POSITIVE_INFINITY", "Double.NEGATIVE_INFINITY", "0.0"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`0.0` is finite; `NaN` and infinities are not.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `value.coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()` safer than `value.toInt()` on file sizes?",
                        options = listOf(
                            "Files > 2.14 GB clamp cleanly to `Int.MAX_VALUE` instead of wrapping to negative integers",
                            "Makes conversion `O(1)` vs `O(n)`",
                            "Automatically converts bytes to megabytes",
                            "Allows `null` return",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Clamping prevents silent sign wraparound when values exceed `2^31 - 1`.",
                    ),
                ),
                previousLessonId = "kt-lesson-243",
                nextLessonId = "kt-lesson-245",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 12,
            title = "Number Conversion",
            description = "Avoid narrowing bit-wraparound, truncation pitfalls, and NaN exceptions during numeric conversions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-10-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-245",
                moduleId = modId,
                orderIndex = 13,
                title = "String to Number Conversion",
                shortDescription = "Parse user input safely with `toIntOrNull()`, `toDoubleOrNull()`, `toBooleanStrictOrNull()` instead of throwing `NumberFormatException`, and build Practical Program 1: Safe User Profile Parser.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Replace exception-throwing `toInt()` / `toDouble()` with null-returning `toIntOrNull()`, `toLongOrNull()`, `toDoubleOrNull()`, and `toBooleanStrictOrNull()`.",
                    "Normalize whitespace (`trim()`) and range-validate parsed numbers before constructing domain entities.",
                    "Avoid hidden `try/catch (NumberFormatException)` boilerplate in hot parsing loops.",
                    "Build Practical Program 1: Safe User Profile Parser parsing CSV/form payloads cleanly into a sealed outcome.",
                ),
                introduction = """
                    User text fields, CSV imports, and query parameters arrive as raw `String`s—and users constantly type `"25 "` with trailing spaces, `""`, or `"abc"`. Calling `"abc".toInt()` throws `NumberFormatException` and crashes unless caught!
                    
                    Kotlin eliminates exception-based control flow with **`toIntOrNull()`**, **`toLongOrNull()`**, **`toDoubleOrNull()`**, and **`toBooleanStrictOrNull()`**—integrating parsing directly into Kotlin's null-safety operators (`?.` and `?:`)!
                """,
                theory = """
                    **Null-Safe Parsing Family**
                    • `"42".toIntOrNull()` -> `42`; `"42 ".trim().toIntOrNull()` -> `42` (Notice `"42 ".toIntOrNull()` WITHOUT `.trim()` returns `null`!)
                    • `"FF".toIntOrNull(radix = 16)` -> `255`!
                    • `"true".toBooleanStrictOrNull()` -> `true`; `"yes".toBooleanStrictOrNull()` -> `null` (unlike `.toBoolean()`, which silently turns `"maybe"` into `false`!).

                    **Locale & Input Hygiene**
                    Always `.trim()` before `.toIntOrNull()` / `.toDoubleOrNull()`, and combine with `.takeIf { it in validRange }` to reject impossible numbers cleanly in one step!
                """,
                definitions = listOf(
                    "toIntOrNull / toDoubleOrNull" to "Stdlib parsers returning the numeric value if valid or `null` if malformed/overflowing—never throwing `NumberFormatException`.",
                    "toBooleanStrictOrNull" to "Strict parser matching only exact `\"true\"` or `\"false\"` (`null` otherwise), preventing silent false coercion on typos.",
                ),
                syntax = """
                    val age = rawAge?.trim()?.toIntOrNull()?.takeIf { it in 13..120 }
                    val hexColor = rawHex.removePrefix("#").toLongOrNull(16)
                """,
                syntaxSymbols = listOf(
                    "toIntOrNull(radix = 10)" to "Returns `Int?` cleanly (also rejects integers overflowing `Int.MAX_VALUE`).",
                    "toBooleanStrictOrNull()" to "Returns `Boolean?` strictly on exact `\"true\"` / `\"false\"`.",
                ),
                codeTitle = "Practical Program 1 — Safe User Profile Parser",
                filePath = "src/main/kotlin/level10/m13/SafeUserProfileParserProgram.kt",
                projectSetupNotes = "Practical Program 1: parses messy raw text fields into validated `UserProfile` or explicit field error list without throwing.",
                sourceCode = """
                    package level10.m13

                    data class RawProfileForm(
                        val name: String?,
                        val ageText: String?,
                        val ratingText: String?,
                        val newsletterText: String?,
                    )

                    data class UserProfile(
                        val name: String,
                        val age: Int,
                        val rating: Double,
                        val subscribed: Boolean,
                    )

                    sealed interface ProfileParseOutcome {
                        data class Valid(val profile: UserProfile) : ProfileParseOutcome
                        data class Invalid(val errors: List<String>) : ProfileParseOutcome
                    }

                    fun parseUserProfile(form: RawProfileForm): ProfileParseOutcome {
                        val errors = mutableListOf<String>()

                        val name = form.name?.trim()?.takeIf { it.length >= 2 }
                        if (name == null) errors.add("Name must have at least 2 characters")

                        val age = form.ageText?.trim()?.toIntOrNull()?.takeIf { it in 13..120 }
                        if (age == null) errors.add("Age must be a whole number in 13..120")

                        val rating = form.ratingText?.trim()?.toDoubleOrNull()?.takeIf { it.isFinite() && it in 0.0..5.0 }
                        if (rating == null) errors.add("Rating must be a number in 0.0..5.0")

                        val subscribed = form.newsletterText?.trim()?.lowercase()?.toBooleanStrictOrNull() ?: false

                        return if (errors.isEmpty() && name != null && age != null && rating != null) {
                            ProfileParseOutcome.Valid(UserProfile(name, age, rating, subscribed))
                        } else {
                            ProfileParseOutcome.Invalid(errors)
                        }
                    }

                    fun main() {
                        val good = RawProfileForm(" Ada Lovelace ", " 28 ", "4.9", "TRUE")
                        val messy = RawProfileForm(" ", "twenty", "99.9", "maybe")

                        println("Good form : ${'$'}{parseUserProfile(good)}")
                        println("Messy form: ${'$'}{parseUserProfile(messy)}")
                    }
                """,
                lineByLine = listOf(
                    "Model raw unvalidated inputs completely as `String?` inside `RawProfileForm`.",
                    "Validate `name` with `?.trim()?.takeIf { it.length >= 2 }`.",
                    "Parse `age` with `?.trim()?.toIntOrNull()?.takeIf { it in 13..120 }`—no `try/catch` needed!",
                    "Parse `rating` checking `isFinite()` (`\"NaN\".toDoubleOrNull()` returns `Double.NaN` on JVM!) and `in 0.0..5.0`.",
                    "Return structured `ProfileParseOutcome.Valid` or `ProfileParseOutcome.Invalid` with all user-facing errors collected cleanly.",
                ),
                expectedOutput = """
                    Good form : Valid(profile=UserProfile(name=Ada Lovelace, age=28, rating=4.9, subscribed=true))
                    Messy form: Invalid(errors=[Name must have at least 2 characters, Age must be a whole number in 13..120, Rating must be a number in 0.0..5.0])
                """,
                androidExample = """
                    // Jetpack Compose OutlinedTextField onValueChange parsing cleanly to ViewModel State
                    val parsedQty = textInput.trim().toIntOrNull() ?: 1
                """,
                realWorldUseCase = "Practical Program 1 underpins form validation, CSV/JSON ingestion, and deep-link query parameter parsing cleanly without `try/catch` slow paths.",
                commonMistakes = listOf(
                    "Forgetting `.trim()` before `.toIntOrNull()` -> `\" 42 \".toIntOrNull()` returns `null`!",
                    "Forgetting `isFinite()` on `toDoubleOrNull()` -> `\"NaN\".toDoubleOrNull()` and `\"Infinity\".toDoubleOrNull()` return non-null special floats!",
                ),
                debuggingGuide = listOf(
                    "Valid number returned `null`? Check for leading/trailing spaces (add `.trim()`) or integer overflow (`\"9999999999\".toIntOrNull() == null`; use `toLongOrNull()`).",
                ),
                exerciseTitle = "Hex Color Parser",
                exercisePrompt = "Parse `#FF8800` or `FF8800` into an `Int?` using `removePrefix(\"#\").trim().toLongOrNull(16)?.toInt()`, rejecting invalid strings safely.",
                exerciseStarterCode = """
                    fun parseHexRgb(input: String?): Int? = TODO()
                """,
                exerciseHint = "Validate trimmed hex string length (e.g. 6 or 8 chars) and use `toLongOrNull(16)` (because 8-char `#FF112233` exceeds positive signed `Int`!).",
                exerciseSolution = """
                    fun parseHexRgb(input: String?): Int? {
                        val hex = input?.trim()?.removePrefix("#") ?: return null
                        if (hex.length != 6 && hex.length != 8) return null
                        return hex.toLongOrNull(16)?.toInt()
                    }

                    fun main() {
                        println(parseHexRgb("#FF8800"))
                        println(parseHexRgb("not-hex"))
                    }
                """,
                miniProject = "Practical Program 1 (Safe User Profile Parser): Add optional `githubHandle: String?` (stripping leading `@`) and parse batch CSV lines into `Pair<List<UserProfile>, List<String>>`.",
                summary = listOf(
                    "Use `toIntOrNull()`, `toLongOrNull()`, `toDoubleOrNull()`, and `toBooleanStrictOrNull()` instead of exception-throwing parsers.",
                    "Always `.trim()` before parsing and check `isFinite()` on parsed `Double?` values.",
                ),
                references = listOf(
                    "Kotlin Docs: String-to-Number Conversion Functions",
                ),
                topics = listOf(
                    "Exception-Free Parsing" to "Using `*OrNull` parsers with `?.` and `?:`.",
                    "Edge Cases" to "Whitespace trimming, `radix`, and `\"NaN\".toDoubleOrNull()`.",
                    "Practical Program 1" to "Complete `SafeUserProfileParserProgram`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `\" 42 \".toIntOrNull()` return (without calling `.trim()`)?",
                        options = listOf("42", "null", "0", "Throws NumberFormatException"),
                        correctIndices = setOf(1),
                        explanation = "`toIntOrNull()` rejects whitespace around digits, returning `null`—always `.trim()` user text first!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `\"NaN\".toDoubleOrNull()` evaluate to on Kotlin/JVM?",
                        options = listOf("null", "0.0", "Double.NaN (non-null!)", "Throws NumberFormatException"),
                        correctIndices = setOf(2),
                        explanation = "`\"NaN\"` and `\"Infinity\"` parse as non-null IEEE-754 floats; check `.isFinite()` too!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why is `\"FF112233\".toLongOrNull(16)?.toInt()` needed for 32-bit ARGB colors instead of `toIntOrNull(16)`?",
                        options = listOf(
                            "`0xFF112233` exceeds `Int.MAX_VALUE` (`0x7FFFFFFF`), so `toIntOrNull(16)` returns `null`",
                            "`toIntOrNull` doesn't accept hex",
                            "`toLongOrNull` strips alpha automatically",
                            "Integers cannot represent hex",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Unsigned 8-digit hex literals (`0x80000000..0xFFFFFFFF`) exceed signed `Int.MAX_VALUE` so `toLongOrNull(16)` succeeds cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `\"maybe\".toBooleanStrictOrNull()` returns `null` rather than `false`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Unlike permissive `.toBoolean()`, `.toBooleanStrictOrNull()` accepts only `\"true\"` or `\"false\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `SafeUserProfileParserProgram`, why does returning `null` inside `toIntOrNull()` outperform `try { toInt() } catch (e: NumberFormatException)`?",
                        options = listOf(
                            "Zero exception stack-trace allocation cost on invalid inputs and seamless chaining with `?.` / `?:`",
                            "Handles complex algebraic formulas",
                            "Works only on `Double`",
                            "Rounds decimals automatically",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Null-safe parsing avoids expensive stack-trace captures and composes natively with `?.`, `takeIf`, and `?:`.",
                    ),
                ),
                previousLessonId = "kt-lesson-244",
                nextLessonId = "kt-lesson-246",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 13,
            title = "String to Number Conversion",
            description = "Parse user input safely without NumberFormatException in Practical Program 1: Safe User Profile Parser.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-10-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-246",
                moduleId = modId,
                orderIndex = 14,
                title = "Any Type",
                shortDescription = "Understand `Any` (non-null root) vs `Any?` (universal root), the 3 methods on `Any` (`equals`, `hashCode`, `toString`), and why `wait`/`notify` aren't on `Any`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain how `Any` corresponds to `java.lang.Object` on JVM while remaining **non-nullable** at compile time.",
                    "Know the 3 methods defined on `Any`: `equals`, `hashCode`, and `toString` (and why `wait`/`notify` live on `(x as Object)` if ever needed).",
                    "Avoid returning raw `Any` / `Any?` in public domain APIs when `sealed interface` or generics preserve type safety.",
                ),
                introduction = """
                    Every Kotlin class you ever write—unless you declare another superclass—implicitly inherits from **`Any`**.
                    
                    Crucially, `Any` differs from Java's `Object` in two huge ways: `Any` is **guaranteed non-null** (so `Any?` is required to accept `null`), and `Any` keeps its contract minimal (`equals`, `hashCode`, `toString`) without polluting every class with JVM monitor locks like `wait`/`notify`.
                """,
                theory = """
                    **Three Methods on `kotlin.Any`**
                    1. `open operator fun equals(other: Any?): Boolean`
                    2. `open fun hashCode(): Int`
                    3. `open fun toString(): String`

                    **Why `Any` != `Any?`**
                    • `val box: Any = 42` -> Guaranteed non-null! Calling `box.toString()` or `box.hashCode()` is safe directly.
                    • `val raw: Any? = null` -> Accepts *anything* including `null` (common in reflection, logging helpers, or untyped JSON deserializers).
                """,
                definitions = listOf(
                    "kotlin.Any" to "Non-nullable root supertype of every Kotlin class and value type, providing `equals`, `hashCode`, and `toString`.",
                    "kotlin.Any?" to "Universal nullable root supertype encompassing both all `Any` instances and `null`.",
                ),
                syntax = """
                    fun logDebug(tag: String, payload: Any?) {
                        println("[${'$'}tag] ${'$'}{payload?.toString() ?: "<null>"}")
                    }
                """,
                syntaxSymbols = listOf(
                    "payload: Any?" to "Accepts any object, primitive, `Unit`, or `null`.",
                    "x: Any" to "Accepts any object or primitive, rejecting `null` at compile time.",
                ),
                codeTitle = "Comparing Any vs Any? Boundaries & Type Safe Alternatives",
                filePath = "src/main/kotlin/level10/m14/AnyTypeDemo.kt",
                projectSetupNotes = "Pure Kotlin file illustrating `Any` vs `Any?` contracts.",
                sourceCode = """
                    package level10.m14

                    fun requireAnyNonNull(item: Any): String =
                        "Non-null ${'$'}{item::class.simpleName} (hash=${'$'}{item.hashCode()})"

                    fun formatAnyOrNull(item: Any?): String = when (item) {
                        null -> "<null>"
                        else -> requireAnyNonNull(item) // item smart-cast from Any? -> Any!
                    }

                    fun main() {
                        println(formatAnyOrNull("Kotlin"))
                        println(formatAnyOrNull(123))
                        println(formatAnyOrNull(Unit))
                        println(formatAnyOrNull(null))
                    }
                """,
                lineByLine = listOf(
                    "`requireAnyNonNull(item: Any)` accepts any non-null value—never `null`—allowing direct `.hashCode()` cleanly.",
                    "`formatAnyOrNull(item: Any?)` handles `null` explicitly, smart-casting `item` to `Any` inside `else`.",
                    "Verify strings, integers, and `Unit` all inherit `Any`, while `null` requires `Any?`.",
                ),
                expectedOutput = """
                    Non-null String (hash=-2041707231)
                    Non-null Int (hash=123)
                    Non-null Unit (hash=2641095)
                    <null>
                """,
                androidExample = """
                    // Analytics attribute logging helper accepting Map<String, Any?> vs strict typed events
                """,
                realWorldUseCase = "Diagnostic loggers, generic serialization helpers, and Compose `remember(key1: Any?)` cache keys.",
                commonMistakes = listOf(
                    "Returning `Any` or `List<Any>` from domain functions where generics `<T>` or a `sealed interface` would prevent losing type information.",
                ),
                debuggingGuide = listOf(
                    "Needed `as?` casts everywhere downstream? Check whether an API returned `Any?` where a generic `<T>` or `sealed interface` belongs.",
                ),
                exerciseTitle = "Count Non-Null Types in Any? List",
                exercisePrompt = "Write `summarizeTypes(items: List<Any?>): Map<String, Int>` mapping simple class name (or `\"null\"`) to count.",
                exerciseStarterCode = """
                    fun summarizeTypes(items: List<Any?>): Map<String, Int> = TODO()
                """,
                exerciseHint = "Use `items.groupingBy { it?.let { v -> v::class.simpleName } ?: \"null\" }.eachCount()`.",
                exerciseSolution = """
                    fun summarizeTypes(items: List<Any?>): Map<String, Int> =
                        items.groupingBy { it?.let { v -> v::class.simpleName } ?: "null" }.eachCount()

                    fun main() {
                        println(summarizeTypes(listOf("hi", 1, 2, null, "ok")))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`Any` is the non-null root of all Kotlin types; `Any?` adds `null`.",
                    "`Any` exposes only `equals`, `hashCode`, and `toString`.",
                    "Prefer generics or sealed hierarchies over `Any` for type-safe domain APIs.",
                ),
                references = listOf(
                    "Kotlin Docs: Basic Types & Any",
                ),
                topics = listOf(
                    "`Any` vs `Any?`" to "Non-null root vs universal nullable supertype.",
                    "Minimal Contract" to "`equals`, `hashCode`, `toString` without Java `Object` lock clutter.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which methods exist directly on `kotlin.Any`?",
                        options = listOf(
                            "equals, hashCode, toString",
                            "equals, hashCode, toString, wait, notify",
                            "toString, clone, finalize",
                            "equals, compareTo",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`kotlin.Any` defines strictly `equals`, `hashCode`, and `toString`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `Int` and `Boolean` are subtypes of `kotlin.Any` in Kotlin's type system.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Even primitives unify under `Any` in Kotlin's type system (autoboxed only when passed as `Any`/`Any?`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `val x: Any = Unit` do?",
                        options = listOf(
                            "Compiles cleanly because `Unit` is a non-null singleton inheriting `Any`",
                            "Fails compilation because `Unit` is `void`",
                            "Sets `x` to `null`",
                            "Throws ClassCastException",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`Unit` is a regular non-null object instance implementing `Any`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which values can be assigned to a parameter typed `x: Any?`?",
                        options = listOf("\"Kotlin\"", "42", "Unit", "null"),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "`Any?` is the top type of the entire Kotlin type system.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is a `sealed interface UiEvent` preferred over `val event: Any`?",
                        options = listOf(
                            "`sealed interface` enables exhaustive compile-time `when` checking without brittle `else` or unknown casts",
                            "`Any` is slower to allocate",
                            "`Any` cannot be passed to functions",
                            "`sealed interface` prevents `toString()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Closed hierarchies give compile-time exhaustiveness and safe domain modeling.",
                    ),
                ),
                previousLessonId = "kt-lesson-245",
                nextLessonId = "kt-lesson-247",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 14,
            title = "Any Type",
            description = "Understand Any vs Any?, its minimal equals/hashCode/toString contract, and when to prefer sealed/generic types.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-10-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-247",
                moduleId = modId,
                orderIndex = 15,
                title = "Unit Type",
                shortDescription = "Understand `Unit` as Kotlin's real singleton completion type replacing Java `void`, why generic interfaces work cleanly with `Result<Unit>`, and `Unit` vs `null`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain why `Unit` is a real singleton object (`object Unit`) with exactly one value, NOT `null` and NOT keyword `void`.",
                    "See how `Unit` eliminates Java's painful `Void` (`return null;`) workaround in generic callbacks (`Callback<Unit>`, `Result<Unit>`, `Flow<Unit>`).",
                    "Avoid redundant `: Unit` return types while keeping explicit `() -> Unit` on lambda signatures.",
                ),
                introduction = """
                    In Java, `void` is a special keyword that isn't a real type—so if a generic interface `Processor<T, R>` has an action returning nothing, Java forces an awkward fake wrapper `Void` where every method still has to end with `return null;`!
                    
                    Kotlin fixes that design flaw with **`Unit`**: a real type inheriting `Any` with a single singleton value (`Unit`). Functions without an explicit return type implicitly return `Unit`, and generic containers like `Result<Unit>` or `() -> Unit` work with zero `null` hacks!
                """,
                theory = """
                    **Why `Unit` Beats Java `void`**
                    • **Real Type (`Unit : Any`)**: `Result.success(Unit)` and `Deferred<Unit>` carry a genuine non-null completion signal!
                    • **Clean Function Types**: `() -> Unit` describes every side-effect lambda (`onClick: () -> Unit`) without separate `Runnable` / `Consumer<T>` functional types.
                    • **`Unit` vs `Unit?`**: A `Unit?` expression can be `Unit` (completed) OR `null` (skipped, e.g., `user?.let { save(it) }`!). Look out for `if (x?.doSomething() == null)` vs `if (x?.doSomething() != null)`!
                """,
                definitions = listOf(
                    "kotlin.Unit" to "Singleton type (`data object Unit`) representing normal completion of a function with no meaningful result value.",
                    "Unit? Trap" to "Result of a safe call on a `Unit`-returning method (`obj?.save()` returns `Unit?`), allowing branch checks on whether `obj` was non-null.",
                ),
                syntax = """
                    interface Command<T> {
                        fun execute(input: T): T
                    }
                    class NoOpCommand : Command<Unit> {
                        override fun execute(input: Unit) { } // returns Unit seamlessly!
                    }
                """,
                syntaxSymbols = listOf(
                    "fun log(msg: String)" to "Omits `: Unit` (assumed default return type on block-body functions).",
                    "() -> Unit" to "Mandatory return type inside lambda/function type declarations.",
                ),
                codeTitle = "Generic Result<Unit> & Safe-Call Unit? Check",
                filePath = "src/main/kotlin/level10/m15/UnitTypeDemo.kt",
                projectSetupNotes = "Pure Kotlin file contrasting `Unit`, `Result<Unit>`, and `Unit?`.",
                sourceCode = """
                    package level10.m15

                    interface Task<R> {
                        fun run(): R
                    }

                    class SyncCacheTask : Task<Unit> {
                        override fun run() {
                            println("SyncCacheTask completed normally")
                        } // implicit return Unit — no `return null` needed!
                    }

                    fun saveDraftIfPresent(draft: String?): Boolean {
                        val saved: Unit? = draft?.let { println("Saved draft: ${'$'}it") }
                        return saved != null
                    }

                    fun main() {
                        val result: Unit = SyncCacheTask().run()
                        println("Result equals Unit singleton? ${'$'}{result == Unit}")
                        println("Draft 'abc' saved? ${'$'}{saveDraftIfPresent("abc")}")
                        println("Draft null saved?  ${'$'}{saveDraftIfPresent(null)}")
                    }
                """,
                lineByLine = listOf(
                    "Implement `Task<Unit>` cleanly with no return value boilerplate (`Unit` is returned implicitly).",
                    "Verify `result == Unit` evaluates `true`—there is only one singleton `Unit` instance.",
                    "Show how `draft?.let { ... }` evaluates to `Unit?`: non-null `Unit` if `draft` existed, or `null` if skipped.",
                ),
                expectedOutput = """
                    SyncCacheTask completed normally
                    Result equals Unit singleton? true
                    Saved draft: abc
                    Draft 'abc' saved? true
                    Draft null saved?  false
                """,
                androidExample = """
                    // SharedFlow<Unit> one-shot navigation events or Result<Unit> repository deletion calls
                    suspend fun deleteAccount(): Result<Unit> = Result.success(Unit)
                """,
                realWorldUseCase = "Clean repository write methods returning `Result<Unit>`, Compose click callbacks `() -> Unit`, and detecting whether `nullable?.let { ... }` ran via `Unit?`.",
                commonMistakes = listOf(
                    "Writing an expression-body `fun save() = println(\"ok\")` accidentally when returning from an override? No, `println` returns `Unit`; mistake happens when writing `fun save() = mutableList.add(x)` -> accidentally returns **`Boolean`** instead of `Unit`!",
                ),
                debuggingGuide = listOf(
                    "Compiler error `Return type is Boolean, expected Unit` on `= list.add(x)`? Expression body `=` returned `add`'s `Boolean`! Switch to block body `{ list.add(x) }` so return type stays `Unit`.",
                ),
                exerciseTitle = "Fix Accidental Boolean Return",
                exercisePrompt = "Fix `val callback: () -> Unit = { items.add(\"x\") }` and explain why `= items.add(\"x\")` fails on a `fun append(): Unit` declaration.",
                exerciseStarterCode = """
                    fun addLog(logs: MutableList<String>, msg: String): Unit = TODO()
                """,
                exerciseHint = "Change expression body `= logs.add(msg)` to block body `{ logs.add(msg) }`.",
                exerciseSolution = """
                    fun addLog(logs: MutableList<String>, msg: String) {
                        logs.add(msg) // block body returns Unit cleanly
                    }

                    fun main() {
                        val list = mutableListOf<String>()
                        addLog(list, "started")
                        println(list)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`Unit` is a real non-null singleton type representing normal completion without data payload.",
                    "Unlike Java `void`/`Void`, `Unit` fits directly into `Result<Unit>`, `Task<Unit>`, and `() -> Unit`.",
                    "Block-body functions default to `Unit`; single-expression `=` functions infer the expression's type!",
                ),
                references = listOf(
                    "Kotlin Docs: Unit Returning Functions",
                ),
                topics = listOf(
                    "Unit Singleton Semantics" to "Why `Unit` replaces `void` cleanly in generics.",
                    "Expression vs Block Return Gotcha" to "Why `= list.add(x)` infers `Boolean`, not `Unit`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `Task<Unit>` gain over Java's `Task<Void>`?",
                        options = listOf(
                            "Functions return `Unit` implicitly with no `return null;` workaround and no null-safety conflict",
                            "`Unit` holds 64-bit integers",
                            "`Unit` skips execution",
                            "`Void` is faster",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`Unit` is a real non-null singleton object, so `Result<Unit>` and `Task<Unit>` need zero `null` hacks.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `fun addTag(tags: MutableSet<String>, tag: String) = tags.add(tag)` infer as its return type?",
                        options = listOf("Unit", "Boolean", "Set<String>", "Nothing"),
                        correctIndices = setOf(1),
                        explanation = "`MutableSet.add` returns `Boolean`, so an `=` expression-body function returns `Boolean` (even if you wanted `Unit`!).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `nullableObj?.printSummary()` (where `printSummary()` returns `Unit`) produces type `Unit?`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Safe call `?.` wraps the `Unit` return type into `Unit?` (`null` if receiver was null).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select accurate statements comparing `Unit` and `null`:",
                        options = listOf(
                            "`Unit` is a concrete non-null object (`Unit is Any` is true)",
                            "`null` represents absence of a value",
                            "`val u: Unit = null` is illegal",
                            "`Unit == null` returns `true`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`Unit == null` is `false`; `Unit` is a real singleton, not `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `: Unit` optional on `fun printBanner() { ... }` yet required inside `val action: () -> Unit`?",
                        options = listOf(
                            "Function declarations default to `Unit` when omitted, whereas function type syntax `(Params) -> ReturnType` always requires an explicit return type",
                            "Lambdas cannot return `Unit`",
                            "`printBanner` actually returns `Nothing`",
                            "Function types forbid `()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Kotlin's function type syntax mandates `-> ReturnType`, making `Unit` explicit there.",
                    ),
                ),
                previousLessonId = "kt-lesson-246",
                nextLessonId = "kt-lesson-248",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 15,
            title = "Unit Type",
            description = "Understand Unit as Kotlin's real non-null completion singleton vs void, generics, and Unit? safe calls.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module16(): CourseModule {
        val modId = "kt-level-10-module-16"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-248",
                moduleId = modId,
                orderIndex = 16,
                title = "Nothing Type",
                shortDescription = "Master Kotlin's bottom type `Nothing`—why `Nothing` is a subtype of *every* type, how `TODO()` works, and how it powers exhaustive unwrapping.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Explain `Nothing` mathematically as the empty bottom type with zero instances.",
                    "Understand how returning `Nothing` signals non-return (`throw`, infinite loop, `exitProcess`) to compiler reachability and type inference.",
                    "See how stdlib `TODO()`, `error()`, `emptyList(): List<Nothing>` (via covariance `List<out E>`!) work cleanly.",
                ),
                introduction = """
                    If `Any?` sits at the absolute **top** of Kotlin's type pyramid, **`Nothing`** sits at the absolute **bottom**: it is a subtype of `String`, `Int`, `User`, and every other type—and no runtime object of type `Nothing` can ever exist!
                    
                    That tiny mathematical property unlocks huge practical magic in Kotlin: `TODO()` compiles anywhere regardless of return type, `emptyList()` returns a single reusable `List<Nothing>` compatible with `List<String>` AND `List<User>`, and helper functions like `fail()` make `val x: String = nullable ?: fail()` compile smoothly!
                """,
                theory = """
                    **Why `Nothing` Has Zero Values**
                    If `val x: Nothing` could ever hold a value, that value would simultaneously have to be a `String`, an `Int`, and a `Socket`—impossible! Therefore, any function declared `: Nothing` **cannot return normally**; it must throw an exception, return from an enclosing function, or loop forever.

                    **Two Amazing Applications of `Nothing`**
                    1. **`TODO(reason): Nothing` and `error(msg): Nothing`**: Can sit as the body of `fun calculateTax(): BigDecimal = TODO()` without changing return types!
                    2. **Covariant Empty Singletons**: `emptyList()` actually returns `EmptyList : List<Nothing>`. Because `List<out E>` is covariant, `List<Nothing>` is a subtype of `List<String>`, `List<Int>`, and `List<Lesson>`—allowing one single empty list object in memory across your entire app!
                """,
                definitions = listOf(
                    "Nothing (Bottom Type)" to "Uninhabited type that is a subtype of every type in Kotlin, representing expressions that never return normally.",
                    "Dead-Code Reachability Warning" to "Compiler warning triggered on statements immediately following a `Nothing`-typed call (`fail(); println(\"unreachable\")`).",
                ),
                syntax = """
                    fun failInvalidState(msg: String): Nothing = throw IllegalStateException(msg)
                    val requiredPort: Int = envPort?.toIntOrNull() ?: failInvalidState("PORT missing")
                """,
                syntaxSymbols = listOf(
                    ": Nothing" to "Promises the compiler this function will never return normally.",
                    "TODO(\"...\")" to "Stdlib `: Nothing` placeholder throwing `NotImplementedError`.",
                    "error(\"...\")" to "Stdlib `: Nothing` helper throwing `IllegalStateException`.",
                ),
                codeTitle = "Nothing in Covariant Empties, TODO & Early-Fail Helpers",
                filePath = "src/main/kotlin/level10/m16/NothingTypeDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing `Nothing` bottom-type behavior and covariant `emptyList()` identity.",
                sourceCode = """
                    package level10.m16

                    fun abortWithCode(code: Int, message: String): Nothing {
                        throw IllegalStateException("[E${'$'}code] ${'$'}message")
                    }

                    fun resolveHost(rawHost: String?): String =
                        rawHost?.trim()?.takeIf { it.isNotEmpty() }
                            ?: abortWithCode(400, "Host cannot be blank")

                    fun main() {
                        println("Valid host: ${'$'}{resolveHost("  academy.kotlin.org  ")}")

                        val err = runCatching { resolveHost("   ") }.exceptionOrNull()
                        println("Blank host failed with: ${'$'}{err?.message}")

                        // Covariance: one shared EmptyList (List<Nothing>) backs all empty lists!
                        val emptyStrings: List<String> = emptyList()
                        val emptyInts: List<Int> = emptyList()
                        println("Same singleton instance? ${'$'}{emptyStrings === emptyInts as Any}")
                    }
                """,
                lineByLine = listOf(
                    "Declare `abortWithCode` returning `Nothing` so it throws cleanly.",
                    "Use `?: abortWithCode(...)` inside `resolveHost`, allowing the function return type to stay strict non-null `String`!",
                    "Verify that `emptyList<String>()` and `emptyList<Int>()` reference the exact same singleton `EmptyList : List<Nothing>` on JVM.",
                ),
                expectedOutput = """
                    Valid host: academy.kotlin.org
                    Blank host failed with: [E400] Host cannot be blank
                    Same singleton instance? true
                """,
                androidExample = """
                    // Precondition / routing helper in ViewModel / Repository
                    fun missingArg(name: String): Nothing = throw IllegalArgumentException("Missing nav arg: ${'$'}name")
                """,
                realWorldUseCase = "Domain validation wrappers (`abortWithCode`), zero-allocation `emptyList()`/`emptySet()`/`emptyMap()` singletons, and compile-time unreachable-code diagnostics.",
                commonMistakes = listOf(
                    "Writing `fun fail(msg: String): Unit { throw ... }` instead of `: Nothing` -> then `val x = y ?: fail(...)` infers `x: Any` (lumping `T` and `Unit` together!) instead of narrowing to `T`!",
                    "Forgetting `Nothing` vs `Nothing?`: `val x: Nothing? = null` IS valid (its only value is `null`), whereas `val y: Nothing` can hold *nothing*!",
                ),
                debuggingGuide = listOf(
                    "`val x: String = opt ?: myErrorHelper()` failed with `Required String, found Unit`? Add explicit `: Nothing` return type to `myErrorHelper`!",
                ),
                exerciseTitle = "Fix Custom Error Helper Return Type",
                exercisePrompt = "Fix `fun missingKey(key: String) { throw NoSuchElementException(key) }` so `val v: String = map[k] ?: missingKey(k)` compiles with `v` inferred as `String`.",
                exerciseStarterCode = """
                    fun missingKey(key: String) {
                        throw NoSuchElementException("Missing ${'$'}key")
                    }
                    // Make: val v: String = mapOf("a" to "1")["b"] ?: missingKey("b") compile!
                """,
                exerciseHint = "Change `missingKey` signature to `: Nothing` and use `= throw ...` or `{ throw ... }`.",
                exerciseSolution = """
                    fun missingKey(key: String): Nothing =
                        throw NoSuchElementException("Missing ${'$'}key")

                    fun main() {
                        val map = mapOf("a" to "1")
                        val v: String = map["a"] ?: missingKey("a")
                        println("Resolved: ${'$'}v")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`Nothing` is the empty bottom type—a subtype of every type in Kotlin.",
                    "Functions returning `Nothing` never return normally, enabling clean `?: fail(...)`, `TODO()`, and unreachable-code warnings.",
                    "`Nothing` + `List<out E>` covariance lets `emptyList()` be a single zero-allocation `List<Nothing>`.",
                ),
                references = listOf(
                    "Kotlin Docs: Nothing Type & Type Inference",
                ),
                topics = listOf(
                    "Bottom Type Mechanics" to "Why `Nothing` subtypes every type while holding zero values.",
                    "Practical Uses" to "Error helpers (`: Nothing`), `TODO()`, and covariant `List<Nothing>`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `val v: String = nullableStr ?: fail(\"missing\")` fail to compile if `fail` returns `Unit` instead of `Nothing`?",
                        options = listOf(
                            "The compiler merges `String` and `Unit` to `Any`, which isn't assignable to `String`—returning `Nothing` merges `String` and `Nothing` to `String`!",
                            "`Unit` cannot throw exceptions",
                            "`?:` forbids function calls on RHS",
                            "`String` cannot hold `Any`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Lowest common supertype of `String` and `Nothing` is `String`, whereas `String` + `Unit` becomes `Any`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `val x: Nothing? = null` is valid in Kotlin, while `val y: Nothing` cannot hold any runtime value.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `Nothing?` permits the single value `null`; `Nothing` permits zero values.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which stdlib function returns `Nothing` and throws `IllegalStateException`?",
                        options = listOf("Unit()", "error(\"message\")", "println(\"message\")", "checkNotNull"),
                        correctIndices = setOf(1),
                        explanation = "`kotlin.error(message: Any): Nothing` throws `IllegalStateException(message.toString())`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all expressions in Kotlin whose static type is `Nothing`:",
                        options = listOf(
                            "`throw IllegalArgumentException()`",
                            "`return` (inside a function)",
                            "`TODO(\"implement me\")`",
                            "`Unit`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`Unit` has type `Unit` (normal completion), while `throw`, `return`, and `TODO()` have type `Nothing`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `emptyList()` work for `List<String>`, `List<Int>`, AND `List<Employee>` using a single object?",
                        options = listOf(
                            "`EmptyList` implements `List<Nothing>`, and `List<out E>` covariance makes `List<Nothing>` a subtype of `List<AnyType>`",
                            "It creates a new generic array via reflection every call",
                            "`Nothing` is a supertype of `Any`",
                            "It uses `MutableList<Any?>`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Covariance (`out E`) + bottom type (`Nothing`) means `List<Nothing> <: List<T>` for every `T`.",
                    ),
                ),
                previousLessonId = "kt-lesson-247",
                nextLessonId = "kt-lesson-249",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 16,
            title = "Nothing Type",
            description = "Master Kotlin's uninhabited bottom type Nothing for divergence, TODO(), covariant empties, and fail helpers.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
