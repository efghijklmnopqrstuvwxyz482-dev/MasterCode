package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level10ContentPart3 {

    fun buildModules17To23(): List<CourseModule> = listOf(
        module17(),
        module18(),
        module19(),
        module20(),
        module21(),
        module22(),
        module23(),
    )

    private fun module17(): CourseModule {
        val modId = "kt-level-10-module-17"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-249",
                moduleId = modId,
                orderIndex = 17,
                title = "Nothing and Exception Handling",
                shortDescription = "Contrast `Nothing`, `Unit`, `Any`, and `null` inside `throw`, `return`, `try/catch` expressions, and `Result` / `runCatching` pipelines.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Compare `null`, `Unit`, `Nothing`, and `Any` cleanly across return values, expressions, and control flow.",
                    "Trace why `val x: Int = try { parse() } catch (e: Exception) { throw ... }` preserves `Int` rather than widening to `Any`.",
                    "Compose exception-free error propagation cleanly using `runCatching` / `Result<T>` and `?: throw`.",
                ),
                introduction = """
                    In Kotlin, `try { ... } catch { ... }` and `throw` are **expressions**, not bare statements. That lets you compute values directly out of error-handling blocks—and because `throw` has type **`Nothing`**, a `catch` block that logs and rethrows never pollutes the `try` block's return type!
                """,
                theory = """
                    **Comparing `null`, `Unit`, `Nothing`, and `Any` Side-by-Side**
                    • **`Any`**: Guaranteed non-null root supertype of every class/value.
                    • **`null`**: Runtime literal representing an absent reference (inhabits `T?`).
                    • **`Unit`**: Singleton object representing "completed normally with no payload".
                    • **`Nothing`**: Uninhabited bottom type representing "never completed normally (`throw`/`return`)".

                    **Type Unification in `try/catch` and `when`**
                    If `try` returns `Int` and `catch` returns `throw DomainError()` (`Nothing`), `unify(Int, Nothing) == Int`! Whereas if `catch` ended with `println(e)` (`Unit`) without returning a fallback `Int`, `unify(Int, Unit)` degrades to `Any`!
                """,
                definitions = listOf(
                    "Type Unification (Least Upper Bound)" to "Compiler algorithm determining the result type of `if`/`when`/`try`/`?:` from branch types (`T` + `Nothing` = `T`).",
                    "runCatching" to "Stdlib inline helper executing a lambda and returning `Result<T>` encapsulating success value or caught `Throwable`.",
                ),
                syntax = """
                    val port: Int = try {
                        raw.toInt()
                    } catch (e: NumberFormatException) {
                        throw IllegalArgumentException("Invalid port: ${'$'}raw", e)
                    } // inferred strictly as Int!
                """,
                syntaxSymbols = listOf(
                    "try { T } catch { Nothing }" to "Expression type stays strictly `T`.",
                    "runCatching { ... }" to "Converts throwing call cleanly into `Result<T>` (`getOrNull()`, `getOrElse {}`).",
                ),
                codeTitle = "Clean try-catch Expressions & Exception Mapping",
                filePath = "src/main/kotlin/level10/m17/NothingExceptionHandling.kt",
                projectSetupNotes = "Pure Kotlin file contrasting `Nothing` throw branches vs fallback recovery branches.",
                sourceCode = """
                    package level10.m17

                    class ConfigurationException(message: String, cause: Throwable? = null) : RuntimeException(message, cause)

                    fun parseStrictPort(raw: String?): Int {
                        val trimmed = raw?.trim() ?: throw ConfigurationException("PORT environment variable missing")
                        return try {
                            val parsed = trimmed.toInt()
                            require(parsed in 1..65535) { "Out of TCP port bounds: ${'$'}parsed" }
                            parsed
                        } catch (e: Exception) {
                            throw ConfigurationException("Invalid PORT '${'$'}trimmed'", e) // type Nothing keeps try-catch type Int!
                        }
                    }

                    fun main() {
                        println("Parsed valid port: ${'$'}{parseStrictPort(" 8080 ")}")

                        val err = runCatching { parseStrictPort("99999") }.exceptionOrNull()
                        println("Wrapped error: ${'$'}{err?.javaClass?.simpleName} -> ${'$'}{err?.message}")

                        // Recover cleanly with Result.getOrElse:
                        val portOrDefault = runCatching { parseStrictPort(null) }.getOrElse { 80 }
                        println("Recovered default port: ${'$'}portOrDefault")
                    }
                """,
                lineByLine = listOf(
                    "Narrow nullable `raw?.trim()` directly to non-null `String` with `?: throw ConfigurationException(...)`.",
                    "Return `Int` directly from `try { ... } catch { throw ... }`: `Nothing` keeps result type `Int`.",
                    "Demonstrate wrapping throwing parsers into non-throwing `runCatching { ... }.getOrElse { 80 }` cleanly.",
                ),
                expectedOutput = """
                    Parsed valid port: 8080
                    Wrapped error: ConfigurationException -> Invalid PORT '99999'
                    Recovered default port: 80
                """,
                androidExample = """
                    // Repository safe call wrapping Retrofit/Room exceptions into Result<User> cleanly
                    suspend fun fetchUser(): Result<String> = runCatching { "User-101" }
                """,
                realWorldUseCase = "Mapping low-level parsing or I/O exceptions into clean domain exceptions at module boundaries while keeping strong return types.",
                commonMistakes = listOf(
                    "Catching `CancellationException` inside `runCatching { ... }` inside suspend coroutines without rethrowing it! (Always let `CancellationException` propagate cleanly.)",
                    "Putting `logError(e)` (`Unit`) at the end of a `catch` branch in an `if`/`try` expression instead of returning a fallback or rethrowing `Nothing`.",
                ),
                debuggingGuide = listOf(
                    "Variable initialized by `try { 42 } catch (e: Exception) { log(e) }` inferred `Any`? `log(e)` returned `Unit`, so Kotlin merged `Int` and `Unit` into `Any`! Return a fallback `Int` or `throw` (`Nothing`).",
                ),
                exerciseTitle = "Preserve Return Type via Rethrow",
                exercisePrompt = "Fix `val num = try { s.toInt() } catch (e: Exception) { println(e.message) }` so `num` infers `Int` cleanly by either returning `-1` or throwing.",
                exerciseStarterCode = """
                    fun safeOrFail(s: String): Int {
                        // TODO: fix catch so type stays Int
                        return -1
                    }
                """,
                exerciseHint = "Return a fallback `-1` in `catch`, or `throw IllegalArgumentException(...)` (`Nothing`).",
                exerciseSolution = """
                    fun parseOrNegative(s: String): Int = try {
                        s.toInt()
                    } catch (e: NumberFormatException) {
                        println("Recovering from invalid input: ${'$'}{e.message}")
                        -1
                    }

                    fun main() {
                        println(parseOrNegative("12"))
                        println(parseOrNegative("oops"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`throw` and `return` have type `Nothing`, keeping `?: throw` and `try { T } catch { throw }` typed cleanly as `T`.",
                    "Avoid accidentally returning `Unit` in an error branch unless `Any` was intended—return fallback `T` or throw `Nothing`.",
                ),
                references = listOf(
                    "Kotlin Docs: Exceptions & Nothing Type",
                ),
                topics = listOf(
                    "Comparing `null`, `Unit`, `Nothing`, `Any`" to "Clear matrix of meaning, values, and branch unification.",
                    "`try`/`catch` Expressions" to "Why rethrowing preserves `T` while logging without fallback widens to `Any`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What type does Kotlin infer for `val r = try { \"42\".toInt() } catch (e: Exception) { println(e) }`?",
                        options = listOf("Int", "Int?", "Any (because `Int` and `Unit` unify to `Any`)", "Nothing"),
                        correctIndices = setOf(2),
                        explanation = "`println(e)` evaluates to `Unit`, so merging `Int` and `Unit` produces `Any`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What type does Kotlin infer for `val r = try { \"42\".toInt() } catch (e: Exception) { throw e }`?",
                        options = listOf("Int", "Any", "Nothing", "Throwable"),
                        correctIndices = setOf(0),
                        explanation = "Rethrowing has type `Nothing`, and merging `Int` with bottom type `Nothing` keeps `Int`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `Result<T>` from `runCatching` lets callers recover cleanly via `.getOrNull()` or `.getOrElse { ... }`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `Result<T>` wraps either success `T` or caught `Throwable`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select accurate distinctions across Kotlin's special concepts:",
                        options = listOf(
                            "`Any`: root supertype of all non-null types",
                            "`Unit`: singleton normal completion with no value",
                            "`Nothing`: uninhabited bottom type for divergence (`throw`)",
                            "`null`: literal absence value belonging to nullable `T?`",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All four definitions accurately distinguish these core Kotlin type concepts.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `val port = raw ?: throw MissingPortException()` let `port` be used directly as `Int` (not `Int?`)?",
                        options = listOf(
                            "`throw` has type `Nothing`, proving execution never reaches downstream lines when `raw == null`",
                            "`throw` converts `null` to `0`",
                            "`MissingPortException` inherits `Int`",
                            "Elvis always removes `?` even if RHS is `null`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Dead-end control flow via `Nothing` eliminates the `null` possibility below the Elvis expression.",
                    ),
                ),
                previousLessonId = "kt-lesson-248",
                nextLessonId = "kt-lesson-250",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 17,
            title = "Nothing and Exception Handling",
            description = "Unify try-catch expressions cleanly with Nothing, Result, and clear Any/Unit/Nothing/null distinctions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module18(): CourseModule {
        val modId = "kt-level-10-module-18"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-250",
                moduleId = modId,
                orderIndex = 18,
                title = "Type Inference",
                shortDescription = "Understand local vs return type inference, contextual lambda inference, SAM ambiguity limits, and when explicit annotations prevent unintended public API drift.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Distinguish local variable inference (`val x = 42`) from single-expression function inference.",
                    "Spot accidental type widening via inference (e.g., inferring `MutableList<Impl>` instead of `MutableList<Interface>`, or inferring Java platform types!).",
                    "Understand recursive function & block-body rules: block-body functions (`{ ... }`) require explicit return types when returning non-`Unit`.",
                ),
                introduction = """
                    Kotlin's bidirectional type inference lets you drop verbose repetition (`val items = listOf("a", "b")`) while preserving strict static typing.
                    
                    Yet inference isn't magic—or always desirable! Letting a public function infer a Java platform type (`String!`) or an internal concrete implementation class instead of an interface can leak fragile contracts across modules.
                """,
                theory = """
                    **Where Inference Works vs Requires Help**
                    • **Local `val`/`var`**: Inferred from initializer (`val count = 10` -> `Int`, `val flag = true` -> `Boolean`). Context-sensitive calls like `emptyList()` infer `<T>` from declared target (`val names: List<String> = emptyList()`).
                    • **Single-expression functions**: `fun double(x: Int) = x * 2` infers `Int`. Recursive single-expression functions, however, **MUST** declare an explicit return type!
                    • **API Hygiene Rule**: Always annotate **public functions/properties** explicitly when inference could leak a subtype, Java platform type, or surprising `Any` union!
                """,
                definitions = listOf(
                    "Type Inference" to "Compile-time deduction of expression types from initializers, expected return targets, and generic constraints without runtime dynamism.",
                    "Bidirectional Inference" to "Inferring type arguments both bottom-up (`listOf(1, 2)` -> `List<Int>`) and top-down (`val ids: Set<String> = emptySet()`).",
                ),
                syntax = """
                    // Contextual empty collection inference:
                    val emptyIds: Set<String> = emptySet()
                    // Explicit type prevents accidental platform or subtype leak:
                    fun publicSummary(): String = helperExpression()
                """,
                syntaxSymbols = listOf(
                    "val names: List<String> = emptyList()" to "Target type guides `<T>` inference on `emptyList()`.",
                    "fun fib(n: Int): Long =" to "Explicit return type required for recursive expression functions.",
                ),
                codeTitle = "Recognizing Accidental Inference Widening & Platform Leaks",
                filePath = "src/main/kotlin/level10/m18/TypeInferenceRules.kt",
                projectSetupNotes = "Pure Kotlin file contrasting unintended vs explicit API return types.",
                sourceCode = """
                    package level10.m18

                    sealed interface SyncOutcome
                    data class SyncOk(val count: Int) : SyncOutcome
                    data object SyncSkipped : SyncOutcome

                    // Good: explicit `: SyncOutcome` public API contract
                    fun runSync(enabled: Boolean): SyncOutcome =
                        if (enabled) SyncOk(5) else SyncSkipped

                    // Pitfall demo: returning Java System.getProperty without explicit nullable String?
                    fun readEnvSafe(key: String): String? = System.getProperty(key)

                    fun main() {
                        val tags: Set<String> = emptySet() // inferred from target type!
                        val numbers = listOf(1, 2.5, 3L)   // inferred common supertype List<Number>!

                        println("tags=${'$'}tags, numbers=${'$'}numbers")
                        println("sync=${'$'}{runSync(true)}")
                        println("env=${'$'}{readEnvSafe("MISSING_KEY_XYZ")}")
                    }
                """,
                lineByLine = listOf(
                    "Annotate `runSync` explicitly with `: SyncOutcome` so adding a new subtype later doesn't silently alter inferred public return type.",
                    "Wrap Java's nullable-at-runtime `System.getProperty(key)` (`String!`) inside explicit `: String?` immediately at the boundary!",
                    "Observe `listOf(1, 2.5, 3L)` infers common supertype `List<Number>` (`Comparable<*> & Number` intersection simplified to `Number`).",
                ),
                expectedOutput = """
                    tags=[], numbers=[1, 2.5, 3]
                    sync=SyncOk(count=5)
                    env=null
                """,
                androidExample = """
                    // Always type ViewModel public StateFlow explicitly: val uiState: StateFlow<LessonUiState>
                """,
                realWorldUseCase = "Library design (`explicitApi()` mode in Kotlin compiler flags requires explicit visibility and return types on public declarations!).",
                commonMistakes = listOf(
                    "Writing `fun getToken() = javaSdk.getToken()` without `: String?` -> silently exports Java platform type `String!` to callers!",
                    "Omitting return type on `fun factorial(n: Int) = if (n <= 1) 1 else n * factorial(n - 1)` -> fails compilation because recursive expression functions require explicit `: Int` or `: Long`.",
                ),
                debuggingGuide = listOf(
                    "`Not enough information to infer type variable T` on `emptyList()`? Supply target type `val list: List<Foo> = emptyList()` or type arg `emptyList<Foo>()`.",
                ),
                exerciseTitle = "Fix Missing Type Info & Recursive Return",
                exercisePrompt = "Fix `val cache = mutableMapOf()` and `fun fact(n: Int) = if (n <= 1) 1L else n * fact(n - 1)` so both compile cleanly.",
                exerciseStarterCode = """
                    // val cache = mutableMapOf()
                    // fun fact(n: Int) = if (n <= 1) 1L else n * fact(n - 1)
                """,
                exerciseHint = "Supply `<String, Int>` on `mutableMapOf<String, Int>()` and `: Long` on `fact`.",
                exerciseSolution = """
                    fun fact(n: Int): Long = if (n <= 1) 1L else n * fact(n - 1)

                    fun main() {
                        val cache = mutableMapOf<String, Int>()
                        cache["fact5"] = fact(5).toInt()
                        println(cache)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Type inference stays 100% statically typed—zero runtime ambiguity.",
                    "Explicitly annotate public API return types, Java interop boundaries (`String?`), and recursive expression functions.",
                ),
                references = listOf(
                    "Kotlin Coding Conventions & Explicit API Mode",
                ),
                topics = listOf(
                    "Bidirectional Inference" to "Contextual empty collections vs literal defaults.",
                    "Public API Safety" to "Preventing accidental subtype/platform-type leaks.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Does Kotlin type inference make variables dynamically typed like Python or JavaScript?",
                        options = listOf(
                            "Yes, variable types can change freely at runtime",
                            "No, inferred types are locked statically at compile time",
                            "Only for `var`, not `val`",
                            "Only inside lambdas",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin inference computes exact static compile-time types.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `fun getHost() = javaConfig.host()` (`host()` written in Java) create risk if return type is left inferred?",
                        options = listOf(
                            "Kotlin exposes a Java platform type (`String!`), bypassing compile-time null checks if Java returns `null`",
                            "Kotlin turns it into `Unit`",
                            "Java methods cannot be called in expression bodies",
                            "It slows bytecode down",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Explicitly writing `: String?` (or `: String`) eliminates platform-type leakage immediately at the boundary.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A recursive single-expression function (`fun sumDown(n: Int) = if (n == 0) 0 else n + sumDown(n - 1)`) compiles without an explicit return type.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Kotlin requires an explicit return type (`: Int`) on recursive expression-body functions.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select valid ways to resolve `Not enough information to infer type variable T` on `emptyMap()`:",
                        options = listOf(
                            "`val headers: Map<String, String> = emptyMap()`",
                            "`val headers = emptyMap<String, String>()`",
                            "`val headers = emptyMap()`",
                            "Return `emptyMap()` inside a function explicitly typed `: Map<String, String>`",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Either explicit type argument `<K, V>` or contextual target type resolves `T` cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What type does Kotlin infer for `val mixed = listOf(1, 2.5, 3L)`?",
                        options = listOf("List<Int>", "List<Double>", "List<Number>", "List<Any?>"),
                        correctIndices = setOf(2),
                        explanation = "All three numeric literals inherit `Number`, so Kotlin infers `List<Number>`.",
                    ),
                ),
                previousLessonId = "kt-lesson-249",
                nextLessonId = "kt-lesson-251",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 18,
            title = "Type Inference",
            description = "Understand Kotlin's static bidirectional inference and when explicit types harden API boundaries.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module19(): CourseModule {
        val modId = "kt-level-10-module-19"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-251",
                moduleId = modId,
                orderIndex = 19,
                title = "Type Annotations",
                shortDescription = "Write crisp type annotations for public APIs, complex lambda types, `typealias` readability wrappers, and upper generic bounds cleanly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Annotate function signatures, higher-order lambda types (`(Event) -> Unit`), and nullable receivers clearly.",
                    "Simplify complex repeated signatures cleanly with `typealias` (while understanding `typealias` creates NO distinct runtime type unlike `value class`!).",
                    "Keep local code uncluttered by annotating selectively when it boosts human comprehension or prevents bugs.",
                ),
                introduction = """
                    Even though Kotlin infers local variable types cleanly, strategic **type annotations** turn complex codebases from guesswork into self-documenting contracts.
                    
                    Knowing *where* to place explicit annotations (public methods, complex lambdas, `StateFlow` properties, nullable initializers) and how `typealias` cleans up bulky generic function types elevates codebase readability.
                """,
                theory = """
                    **Where Explicit Annotations Shine**
                    1. **Public Properties & Methods**: Locks API binary/source compatibility (`val items: List<Item>` rather than exposing internal mutable subtypes).
                    2. **Function Types & Typealiases**:
                       `typealias Validator<T> = (T) -> ValidationResult`
                       Remember: `typealias` is pure compile-time aliasing (`Validator<String>` IS identical to `(String) -> ValidationResult`). If you need strict compile-time separation like `UserId` vs `OrderId`, use `@JvmInline value class UserId(val raw: String)` instead!
                    3. **Disambiguating Numeric Literals**: `val timeoutMs: Long = 5_000` cleanly self-documents intent.
                """,
                definitions = listOf(
                    "Type Annotation" to "Explicit `: Type` specification on a parameter, variable, property, or function return type.",
                    "typealias" to "Compile-time synonym giving a readable short name to a long generic or function type without introducing a new wrapper class.",
                ),
                syntax = """
                    typealias RetryPolicy = (attempt: Int, error: Throwable) -> Boolean

                    val exponentialCap: RetryPolicy = { attempt, _ -> attempt < 3 }
                """,
                syntaxSymbols = listOf(
                    "typealias Name = Target" to "Named alias for complex function or generic signatures (zero runtime cost).",
                    "(param: Type) -> Return" to "Named parameter hints inside function types improve IDE autocomplete.",
                ),
                codeTitle = "Readable Function Typealiases & Public Interface Annotations",
                filePath = "src/main/kotlin/level10/m19/TypeAnnotationsDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing `typealias` function signatures and interface-typed public collections.",
                sourceCode = """
                    package level10.m19

                    typealias InputValidator<T> = (candidate: T) -> String?
                    typealias LessonIndex = Map<String, List<String>>

                    class FormField<T>(
                        val label: String,
                        private val validators: List<InputValidator<T>>,
                    ) {
                        fun firstError(value: T): String? =
                            validators.firstNotNullOfOrNull { rule -> rule(value) }
                    }

                    fun main() {
                        val notBlank: InputValidator<String> = { v -> if (v.isBlank()) "Required" else null }
                        val minLen: InputValidator<String> = { v -> if (v.trim().length < 4) "Min 4 chars" else null }

                        val usernameField = FormField("Username", listOf(notBlank, minLen))
                        println("Blank error : ${'$'}{usernameField.firstError("  ")}")
                        println("Short error : ${'$'}{usernameField.firstError("abc")}")
                        println("Valid error : ${'$'}{usernameField.firstError("ada_lovelace")}")

                        val index: LessonIndex = mapOf("L10" to listOf("Annotations", "Generics"))
                        println("Index: ${'$'}index")
                    }
                """,
                lineByLine = listOf(
                    "Alias `(candidate: T) -> String?` to clean domain name `InputValidator<T>` and `Map<String, List<String>>` to `LessonIndex`.",
                    "Use `firstNotNullOfOrNull` to run validators lazily and return the earliest error message (`String?`).",
                    "Observe IDE-friendly named parameter hints (`candidate`) preserved inside `InputValidator`.",
                ),
                expectedOutput = """
                    Blank error : Required
                    Short error : Min 4 chars
                    Valid error : null
                    Index: {L10=[Annotations, Generics]}
                """,
                androidExample = """
                    // Navigation callback typealias in Compose screens
                    typealias OnLessonClick = (lessonId: String) -> Unit
                """,
                realWorldUseCase = "Cleanly naming Compose UI callbacks (`OnItemSelected`), validation rule types, and nested map tables.",
                commonMistakes = listOf(
                    "Expecting `typealias Email = String` and `typealias Username = String` to prevent passing a `Username` into an `Email` parameter—`typealias` does NOT enforce type distinctness (use `value class Email(val value: String)` for strict safety!).",
                ),
                debuggingGuide = listOf(
                    "Compiler allowed swapping `UserId` and `CourseId` accidentally? You used `typealias`; switch to `@JvmInline value class` for zero-overhead distinct types.",
                ),
                exerciseTitle = "Refactor Verbose Map & Callback Signature",
                exercisePrompt = "Create a `typealias` for `(score: Int, maxScore: Int) -> Boolean` named `PassEvaluator` and test it with `>= 70%`.",
                exerciseStarterCode = """
                    // TODO: typealias PassEvaluator = ...
                """,
                exerciseHint = "`typealias PassEvaluator = (score: Int, maxScore: Int) -> Boolean`.",
                exerciseSolution = """
                    typealias PassEvaluator = (score: Int, maxScore: Int) -> Boolean

                    fun main() {
                        val passes70: PassEvaluator = { score, max -> max > 0 && score * 100 >= max * 70 }
                        println("7/10 passes: ${'$'}{passes70(7, 10)}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Annotate public signatures, nullable-initialized vars, and numeric/lambda edge cases clearly.",
                    "`typealias` simplifies complex generic/function signatures cleanly with zero runtime cost—but does NOT create a distinct type boundary like `value class`.",
                ),
                references = listOf(
                    "Kotlin Docs: Type Aliases (kotlinlang.org/docs/type-aliases.html)",
                ),
                topics = listOf(
                    "Selective Annotations" to "Balancing concise inference with crystal-clear public signatures.",
                    "Typealias Semantics" to "Readable synonyms vs `@JvmInline value class` nominal wrappers.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: If `typealias UserId = String` and `typealias CourseId = String`, the Kotlin compiler rejects passing a `CourseId` into a `UserId` parameter.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `typealias` merely creates an alias for `String`—they remain interchangeable at compile time. Use `value class` for strict separation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What runtime allocation overhead does a `typealias` introduce?",
                        options = listOf("One wrapper object per value", "Zero runtime overhead (erased completely at compile time)", "Reflection proxy", "Boxing as `Any`"),
                        correctIndices = setOf(1),
                        explanation = "`typealias` expands to its underlying target type during compilation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which `typealias` correctly declares a nullable listener taking a `String` ID and returning `Unit`?",
                        options = listOf(
                            "typealias ClickListener = ((id: String) -> Unit)?",
                            "typealias ClickListener = (id: String) -> Unit?",
                            "typealias ClickListener = String -> Unit",
                            "typealias ClickListener(id: String): Unit",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Wrapping in outer parentheses before `?` makes the listener function itself nullable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Where are explicit `: Type` annotations most valuable in Kotlin codebases?",
                        options = listOf(
                            "Public function & property signatures",
                            "`var` initialized with `= null`",
                            "Recursive expression-body functions",
                            "Every trivial local `val count: Int = 0` inside short functions",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Redundant `: Int` on `val count = 0` adds clutter; focus annotations on API contracts, null-initialized vars, and recursion.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What benefit does `firstNotNullOfOrNull { rule -> rule(value) }` provide in `FormField`?",
                        options = listOf(
                            "Runs validators in order and stops immediately at the first non-null error string",
                            "Collects every error into a list",
                            "Throws if a validator returns `null`",
                            "Mutates `validators`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`firstNotNullOfOrNull` evaluates lazily and returns the first non-null error cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-250",
                nextLessonId = "kt-lesson-252",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 19,
            title = "Type Annotations",
            description = "Write clean public API annotations and typealias readability shortcuts without nominal safety illusions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module20(): CourseModule {
        val modId = "kt-level-10-module-20"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-252",
                moduleId = modId,
                orderIndex = 20,
                title = "Nullable Generic Types",
                shortDescription = "Understand why Kotlin's unconstrained `<T>` defaults to `<T : Any?>` (allowing nullable `T`!), how `<T : Any>` enforces non-null type parameters, and `T & Any`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Explain why `fun <T> inspect(item: T)` secretly has upper bound `Any?` so `T` MAY resolve to `String?`!",
                    "Restrict generics strictly to non-null types via `class Cache<T : Any>` or `fun <T : Any> save(item: T)`.",
                    "Use Kotlin's definitely non-nullable intersection type `T & Any` when adapting Java `@NotNull` generic overrides.",
                ),
                introduction = """
                    Here is one of the subtler corners of Kotlin's type system: if you declare `fun <T> printHash(value: T)`, can someone legally pass `null`? **Yes!**
                    
                    Because an unconstrained generic parameter `<T>` defaults to upper bound **`<T : Any?>`**, `T` itself can instantiate as `String?` or `Nothing?`—meaning `value.hashCode()` fails or behaves unexpectedly unless you restrict `<T : Any>` explicitly!
                """,
                theory = """
                    **Implicit `<T : Any?>` vs Explicit `<T : Any>`**
                    • `class Box<T>(val value: T)`: `Box<String?>(null)` is 100% legal! Inside `Box`, `value` is treated as possibly nullable unless bounded.
                    • `class NonNullBox<T : Any>(val value: T)`: `NonNullBox<String?>(null)` is **rejected at compile time**! Every instance inside `NonNullBox` is guaranteed non-null.

                    **Definitely Non-Nullable Types (`T & Any`)**
                    Suppose `fun <T> wrapNonNull(input: T): List<T & Any>` accepts a generic `T` (which might be `String?`), strips `null`, and guarantees elements in the output are strictly non-null! (`filterNotNull()` conceptually bridges `Iterable<T?>` -> `List<T>` or `T & Any`).
                """,
                definitions = listOf(
                    "Implicit Bound `<T : Any?>`" to "Default generic upper bound in Kotlin allowing both nullable and non-nullable type arguments.",
                    "Non-Null Bound `<T : Any>`" to "Explicit upper bound rejecting nullable type arguments like `String?` at compile time.",
                    "Definitely Non-Nullable Type (`T & Any`)" to "Kotlin 1.7+ type intersection representing guaranteed non-null `T` even when `T`'s upper bound is `Any?`.",
                ),
                syntax = """
                    class SafeRepository<T : Any> { // rejects T = User? at compile time!
                        fun store(item: T) { println(item.hashCode()) } // guaranteed non-null!
                    }

                    fun <T> requirePresent(value: T): T & Any =
                        value ?: throw IllegalArgumentException("Expected non-null value")
                """,
                syntaxSymbols = listOf(
                    "<T : Any>" to "Constrains generic parameter strictly to non-nullable types.",
                    "T & Any" to "Strips nullability from an unconstrained generic `T`.",
                ),
                codeTitle = "Non-Null Generic Bounds (<T : Any>) & T & Any Intersection",
                filePath = "src/main/kotlin/level10/m20/NullableGenericsDemo.kt",
                projectSetupNotes = "Pure Kotlin file contrasting `<T>` (`Any?` bound), `<T : Any>`, and `T & Any`.",
                sourceCode = """
                    package level10.m20

                    class FlexibleHolder<T>(val value: T) { // T defaults to <T : Any?>
                        fun describe(): String = value?.toString() ?: "<null generic>"
                    }

                    class NonNullCache<K : Any, V : Any> { // Both K and V guaranteed non-null!
                        private val store = hashMapOf<K, V>()
                        fun put(key: K, value: V) { store[key] = value }
                        fun get(key: K): V? = store[key]
                    }

                    fun <T> ensureNonNull(item: T): T & Any =
                        item ?: throw IllegalStateException("Generic value was null")

                    fun main() {
                        val nullableGeneric = FlexibleHolder<String?>(null)
                        println(nullableGeneric.describe())

                        val cache = NonNullCache<String, Int>()
                        cache.put("score", 95)
                        println("Cache hit: ${'$'}{cache.get("score")}")

                        val strictStr: String = ensureNonNull("Kotlin" as String?)
                        println("Definitely non-null: ${'$'}{strictStr.uppercase()}")
                    }
                """,
                lineByLine = listOf(
                    "`FlexibleHolder<T>` permits `<String?>`, so accessing `value` safely requires `value?.toString()`.",
                    "`NonNullCache<K : Any, V : Any>` prevents callers from ever instantiating `NonNullCache<String, Int?>`!",
                    "`ensureNonNull<T>` accepts any `T` (including `String?`) and returns `T & Any`, narrowing `" + "\"Kotlin\" as String?" + "` cleanly back to `String`!",
                ),
                expectedOutput = """
                    <null generic>
                    Cache hit: 95
                    Definitely non-null: KOTLIN
                """,
                androidExample = """
                    // Sealed UiState / Resource classes often constrain <out T : Any> so UiState.Success<User?> is impossible!
                    sealed interface UiResult<out T : Any> {
                        data class Success<out T : Any>(val data: T) : UiResult<T>
                    }
                """,
                realWorldUseCase = "Preventing `Result<T?>` / `UiState.Success<User?>` double-optionality bugs by constraining `<T : Any>` on state holders and caches.",
                commonMistakes = listOf(
                    "Writing `sealed interface UiState<out T>` without `: Any`, accidentally allowing `UiState.Success(null)` instead of using an `Empty` state!",
                    "Assuming `<T>` inside `fun <T> foo(x: T)` cannot be `null` -> inside `foo`, `x` is nullable (`x: T` where `T : Any?`)!",
                ),
                debuggingGuide = listOf(
                    "Need `T` in a class or function to reject `null`? Add `: Any` (`<T : Any>`) right inside the angle brackets.",
                ),
                exerciseTitle = "Harden a Generic Result Wrapper",
                exercisePrompt = "Update `class Loaded<T>(val data: T)` so `Loaded<String?>(null)` is forbidden at compile time while `Loaded(\"ok\")` works.",
                exerciseStarterCode = """
                    class Loaded<T>(val data: T)
                """,
                exerciseHint = "Change `<T>` to `<T : Any>`.",
                exerciseSolution = """
                    class Loaded<T : Any>(val data: T) {
                        fun dataLengthIfString(): Int? = (data as? String)?.length
                    }

                    fun main() {
                        val item = Loaded("Verified")
                        println("Loaded non-null: ${'$'}{item.data}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Unconstrained `<T>` defaults to `<T : Any?>`—nullable type arguments like `String?` are allowed.",
                    "Declare `<T : Any>` on caches, `UiState`, and domain wrappers whenever stored values must never be `null`.",
                    "`T & Any` guarantees non-nullity when transforming a possibly nullable generic `T`.",
                ),
                references = listOf(
                    "Kotlin Docs: Generics Upper Bounds & Definitely Non-Nullable Types",
                ),
                topics = listOf(
                    "`<T : Any?>` vs `<T : Any>`" to "Preventing accidental `Result<User?>` double-nullability.",
                    "`T & Any`" to "Definitely non-nullable intersection types in Kotlin.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the default implicit upper bound of `<T>` in `class Box<T>`?",
                        options = listOf("Any", "Any?", "Nothing", "Object"),
                        correctIndices = setOf(1),
                        explanation = "Unconstrained `<T>` implicitly means `<T : Any?>`, permitting nullable type arguments like `Box<Int?>`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you forbid `UiState.Success<User?>(null)` at compile time?",
                        options = listOf(
                            "Constrain the type parameter with `: Any` (`data class Success<T : Any>(val data: T)`)",
                            "Put `!!` inside the constructor",
                            "Use `var data`",
                            "Use `<T : Nothing>`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`<T : Any>` rejects nullable type arguments like `User?` during compilation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Inside `fun <T> inspect(value: T)`, calling `value.toString()` directly without `?.` or `?:` treats `value` as potentially `null` (calling `Any?.toString()` extension, whereas `value.hashCode()` won't compile!).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `Any?.toString()` exists for `null` (`\"null\"`), while `value.hashCode()` fails on unconstrained `<T>` without `?.` because `T` can be nullable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which declarations forbid nullable type arguments such as `String?`?",
                        options = listOf(
                            "class Repo<T : Any>",
                            "fun <T : Comparable<T>> sortMax(a: T)",
                            "class Box<T>(val v: T)",
                            "class Cache<K : Any, V : Any>",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`Comparable<T>` also implicitly inherits `Any`, whereas `<T>` alone defaults to `Any?`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does `fun <T> unwrap(x: T): T & Any` express in its signature?",
                        options = listOf(
                            "Accepts any `T` (even nullable `String?`) and guarantees a strictly non-null `T` return",
                            "Converts `T` into `Any` throwing away `T`'s methods",
                            "Requires `T` to inherit `Unit`",
                            "Returns `T?`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Intersection type `T & Any` preserves `T`'s specific type while stripping nullability.",
                    ),
                ),
                previousLessonId = "kt-lesson-251",
                nextLessonId = "kt-lesson-253",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 20,
            title = "Nullable Generic Types",
            description = "Understand <T : Any?> default bounds vs <T : Any> non-null constraints and T & Any types.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module21(): CourseModule {
        val modId = "kt-level-10-module-21"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-253",
                moduleId = modId,
                orderIndex = 21,
                title = "Platform Types",
                shortDescription = "Understand Java interop platform types (`String!`), why Kotlin cannot infer nullability without Java annotations, and how to neutralize `String!` immediately.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Recognize platform type notation `T!` in IDE hints and compiler diagnostics (meaning 'Java type of unknown nullability').",
                    "Explain why Kotlin treats `T!` permissively (allowing both `.length` AND `?:`) yet generates fail-fast runtime null-check intrinsics when assigned to non-null `T`.",
                    "Guard every unannotated Java call at the boundary by storing into an explicit `val x: T?` or immediate `?:` fallback.",
                ),
                introduction = """
                    Kotlin compiles cleanly against millions of lines of Java libraries—JDK APIs, Android framework classes, and third-party SDKs—many of which have zero `@Nullable` or `@NonNull` annotations.
                    
                    Because forcing `?.` on *every* unannotated Java method would make Java interop miserable (and guessing non-null everywhere would crash silently), Kotlin introduces **platform types** written `String!` (not writable directly in Kotlin syntax, visible in IDE hints): *"Nullability unknown—treat responsibly at the boundary!"*
                """,
                theory = """
                    **How Platform Types (`String!`) Behave**
                    Suppose Java defines `String findUser(int id)` with *no* nullability annotation:
                    1. `val s1: String? = findUser(1)` -> **Safe!** Treats Java result defensively as nullable.
                    2. `val s2: String = findUser(1)` -> Compiles, **AND Kotlin injects `Intrinsics.checkNotNullExpressionValue`** immediately on assignment so it fails *right there* with an explicit `NullPointerException: findUser(1) must not be null` instead of propagating hidden `null` deeper!
                    3. **Danger Zone**: `fun getEnv() = System.getenv("TOKEN")` infers return type `String!` and leaks platform uncertainty across your whole Kotlin codebase! Always write explicit `: String?`!
                """,
                definitions = listOf(
                    "Platform Type (`T!`)" to "Kotlin compiler representation of a type coming from unannotated Java code whose nullability cannot be proven statically.",
                    "Boundary Defensive Typing" to "Explicitly assigning Java interop outputs to `: T?` (or validating immediately with `?:`) so `T!` never leaks downstream.",
                ),
                syntax = """
                    // Java: System.getProperty("foo") has platform type String!
                    // Bad: fun readProp() = System.getProperty("foo") // leaks String!

                    // Good boundary hardening:
                    fun readProp(key: String): String? = System.getProperty(key)
                """,
                syntaxSymbols = listOf(
                    "String!" to "IDE/compiler notation for Java `String` lacking nullability annotations (cannot be typed in code).",
                    ": String?" to "Explicit boundary annotation neutralizing `String!` immediately.",
                ),
                codeTitle = "Hardening Java Platform Types at the Kotlin Boundary",
                filePath = "src/main/kotlin/level10/m21/PlatformTypesBoundary.kt",
                projectSetupNotes = "Kotlin/JVM example calling unannotated `java.lang.System` and `java.util.Properties` safely.",
                sourceCode = """
                    package level10.m21

                    fun readSystemPropertySafe(key: String): String? =
                        System.getProperty(key) // neutralizes String! into explicit String? immediately

                    fun readNonBlankProperty(key: String, fallback: String): String =
                        System.getProperty(key)?.trim()?.takeIf { it.isNotEmpty() } ?: fallback

                    fun main() {
                        val props = java.util.Properties().apply {
                            setProperty("env", "production")
                        }

                        // Explicit String? neutralizes Java Map/Properties null risk:
                        val envValue: String? = props.getProperty("env")
                        val missingValue: String? = props.getProperty("region")

                        println("env=${'$'}envValue, missing=${'$'}missingValue")
                        println("Safe fallback: ${'$'}{readNonBlankProperty("app.missing.prop", "local-dev")}")

                        // Dangerous: assigning unguarded Java null directly into non-null String triggers eager check!
                        val eagerCheckErr = runCatching {
                            val unsafeAssign: String = System.getProperty("definitely.absent.key")
                            unsafeAssign
                        }.exceptionOrNull()
                        println("Assigning Java null to non-null String failed with: ${'$'}{eagerCheckErr?.javaClass?.simpleName}")
                    }
                """,
                lineByLine = listOf(
                    "Explicitly type `readSystemPropertySafe` as `: String?` so callers receive genuine null-safe Kotlin `String?` instead of `String!`.",
                    "Read `Properties.getProperty` into explicit `String?` variables cleanly.",
                    "Demonstrate that forcing `val unsafeAssign: String = System.getProperty(\"absent\")` triggers a fail-fast Kotlin null-check exception right at the assignment site.",
                ),
                expectedOutput = """
                    env=production, missing=null
                    Safe fallback: local-dev
                    Assigning Java null to non-null String failed with: NullPointerException
                """,
                androidExample = """
                    // Android Bundle/Intent/Activity legacy Java getters often return platform types (`String!`):
                    val extraTitle: String? = intent?.getStringExtra("title")
                """,
                realWorldUseCase = "Wrapping Android SDK getters (`Bundle`, `Intent`, `SharedPreferences`, `Calendar`) and legacy Java libraries cleanly without letting `T!` poison domain layers.",
                commonMistakes = listOf(
                    "Writing `val text: String = javaMap.get(key)` without checking—throws `NullPointerException: javaMap.get(key) must not be null` at runtime when key is missing!",
                    "Using expression bodies (`fun prop(k: String) = System.getProperty(k)`) that propagate `String!` to callers.",
                ),
                debuggingGuide = listOf(
                    "Crash log shows `must not be null` right after calling a Java method? You assigned a `T!` platform type directly to non-null `T`—change target type to `T?` and supply `?:`.",
                ),
                exerciseTitle = "Harden a Java Interop Wrapper",
                exercisePrompt = "Wrap `java.lang.System.getenv(name)` inside `fun envOrNull(name: String): String?` and `fun envOrDefault(name: String, default: String): String`.",
                exerciseStarterCode = """
                    // TODO: write envOrNull and envOrDefault with explicit non-platform return types
                """,
                exerciseHint = "Explicit `: String?` converts `String!` safely; `envOrNull(name) ?: default` unwraps it.",
                exerciseSolution = """
                    fun envOrNull(name: String): String? = System.getenv(name)
                    fun envOrDefault(name: String, default: String): String =
                        envOrNull(name)?.takeIf { it.isNotBlank() } ?: default

                    fun main() {
                        println("Custom key: ${'$'}{envOrDefault("NON_EXISTENT_ENV_VAR_99", "default-mode")}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Platform types (`T!`) come from unannotated Java APIs and represent unknown nullability.",
                    "Always assign platform outputs to explicit `T?` or apply `?.` / `?:` immediately at the boundary.",
                    "Never leak `T!` via inferred expression-body public functions.",
                ),
                references = listOf(
                    "Kotlin Docs: Calling Java from Kotlin — Null-Safety and Platform Types",
                ),
                topics = listOf(
                    "Understanding `T!`" to "Why platform types exist and what runtime checks Kotlin inserts.",
                    "Boundary Hardening" to "Converting `T!` into strict `T?` or `T` via `?:` at interop wrappers.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `String!` mean when displayed by IntelliJ/Android Studio or Kotlin compiler messages?",
                        options = listOf(
                            "A forced non-null assertion `!!`",
                            "A Java platform type whose nullability is unknown to Kotlin",
                            "A mutable `StringBuilder`",
                            "A regex literal",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`String!` represents a Java `String` lacking `@Nullable`/`@NonNull` annotations.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if an unannotated Java method returns `null` and you assign it to `val s: String = javaObj.getTitle()`?",
                        options = listOf(
                            "Kotlin converts `null` to `\"\"`",
                            "Fails immediately at the assignment site with `NullPointerException: ... must not be null`",
                            "Nothing happens until `s` is printed",
                            "Compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin emits an assertion (`Intrinsics.checkNotNullExpressionValue`) right at the assignment when storing a platform type into a non-null variable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: You can manually write `val x: String! = \"hello\"` in your Kotlin source code.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Platform-type syntax `T!` cannot be written explicitly in Kotlin code—it only arises from Java interop.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which practices eliminate Java platform-type crashes?",
                        options = listOf(
                            "Annotating interop wrapper return types explicitly (`: String?`)",
                            "Assigning into `val v: T? = javaCall()` or chaining `javaCall()?.trim()`",
                            "Adding `@Nullable` / `@NonNull` annotations to Java code you own",
                            "Leaving wrapper functions as `fun wrap() = javaCall()` without return types",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Omitting return types on expression-body wrappers propagates `T!` silently!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `val v: String? = props.getProperty(\"k\")` safer than `val v = props.getProperty(\"k\")`?",
                        options = listOf(
                            "Declaring `: String?` forces the compiler to treat `v` as nullable so unguarded `v.length` fails at compile time instead of crashing at runtime",
                            "`String?` makes `getProperty` faster",
                            "Implicit `v` becomes `Any`",
                            "`getProperty` returns `Int` otherwise",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Adding `: String?` discards the relaxed `String!` behavior and restores full compile-time null checks on `v`.",
                    ),
                ),
                previousLessonId = "kt-lesson-252",
                nextLessonId = "kt-lesson-254",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 21,
            title = "Platform Types",
            description = "Understand Java platform types (T!), Intrinsics assertions, and defensive interop boundaries.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module22(): CourseModule {
        val modId = "kt-level-10-module-22"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-254",
                moduleId = modId,
                orderIndex = 22,
                title = "Java Interoperability and Nullability",
                shortDescription = "Learn how AndroidX/JetBrains/JSpecify `@Nullable` & `@NonNull` shape Kotlin types, how Kotlin enforces parameter assertions for Java callers, and `@JvmOverloads`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Know how Kotlin maps Java `@Nullable` -> `T?` and `@NonNull` / JSpecify `@NullMarked` -> non-null `T` cleanly (eliminating `T!`!).",
                    "Understand how Kotlin protects `fun greet(name: String)` from Java callers passing `null` via compiler-generated `Intrinsics.checkNotNullParameter`.",
                    "Know `@JvmOverloads` and `@JvmStatic` ergonomics when Java code consumes Kotlin APIs cleanly.",
                ),
                introduction = """
                    Platform types (`T!`) only appear when Java omits nullability metadata. Modern AndroidX, Jetpack, Guava, and JetBrains libraries annotate Java declarations with **`@Nullable`** and **`@NonNull`** (or JSpecify `@NullMarked`) so Kotlin sees exact `String?` and `String` types automatically!
                    
                    Conversely, whenever *Java* calls *Kotlin*, the Kotlin compiler automatically inserts runtime guard checks on every non-null parameter (`name: String`) so bad Java `null`s fail fast at method entry rather than corrupting state deep inside Kotlin.
                """,
                theory = """
                    **Two-Way Nullability Contract**
                    1. **Java -> Kotlin**:
                       • `@Nullable String` -> `String?`
                       • `@NonNull String` (AndroidX, JetBrains, JSpecify `@NullMarked`, Jakarta, etc.) -> `String`!
                       • Unannotated `String` -> `String!` (platform type).
                    2. **Kotlin -> Java**:
                       • Kotlin emits `@NotNull` / `@Nullable` annotations into `.class` bytecode automatically for Java IDEs/static analyzers!
                       • Kotlin emits `Intrinsics.checkNotNullParameter(param, "param")` at the start of every public function with non-null parameters—throwing descriptive `NullPointerException: Parameter specified as non-null is null` immediately if Java passes `null`.
                    3. **`@JvmOverloads`**: Generates Java telescoping overloads for Kotlin functions with default argument values (`fun connect(host: String, timeoutMs: Int = 5000)`).
                """,
                definitions = listOf(
                    "Nullability Annotations" to "Java metadata annotations (`androidx.annotation.NonNull`, `org.jetbrains.annotations.Nullable`, `org.jspecify.annotations.NullMarked`) enabling Kotlin to treat Java signatures as strict `T` or `T?`.",
                    "Intrinsics.checkNotNullParameter" to "Compiler-inserted runtime assertion at non-null Kotlin function boundaries validating arguments arriving from Java.",
                ),
                syntax = """
                    @JvmOverloads
                    fun formatBanner(title: String, subtitle: String? = null): String =
                        if (subtitle != null) "${'$'}title — ${'$'}subtitle" else title
                """,
                syntaxSymbols = listOf(
                    "@JvmOverloads" to "Generates overloaded methods for Java callers so default params remain optional.",
                    "@Throws(IOException::class)" to "Exposes checked exceptions explicitly to Java callers.",
                ),
                codeTitle = "Java-Friendly Kotlin APIs & Boundary Diagnostics",
                filePath = "src/main/kotlin/level10/m22/JavaInteropNullability.kt",
                projectSetupNotes = "Kotlin/JVM module demonstrating `@JvmOverloads` and interop nullability with `java.util.Objects`.",
                sourceCode = """
                    package level10.m22

                    class KotlinBridgeService @JvmOverloads constructor(
                        val serviceName: String,
                        val fallbackTag: String? = "default",
                    ) {
                        @JvmOverloads
                        fun buildGreeting(userName: String, titlePrefix: String? = null): String {
                            val prefix = titlePrefix?.trim()?.takeIf { it.isNotEmpty() }
                            return if (prefix != null) "${'$'}prefix ${'$'}userName" else "Hello, ${'$'}userName"
                        }
                    }

                    fun main() {
                        val svc = KotlinBridgeService("AcademyAuth")
                        println(svc.buildGreeting("Ada"))
                        println(svc.buildGreeting("Lovelace", "Dr."))

                        // Standard JDK Objects.requireNonNull / null-annotated checks pair cleanly:
                        val checked: String = java.util.Objects.requireNonNull("SafeToken")
                        println("Checked token: ${'$'}checked")
                    }
                """,
                lineByLine = listOf(
                    "Annotate constructor and method with `@JvmOverloads` so Java callers can invoke `new KotlinBridgeService(\"AcademyAuth\")` cleanly without passing `fallbackTag`.",
                    "Keep `userName` strict `String` and `titlePrefix` nullable `String?`—Kotlin emits `@NotNull`/`@Nullable` bytecode annotations automatically.",
                    "Show `Objects.requireNonNull` interoperating smoothly to guarantee non-null strings.",
                ),
                expectedOutput = """
                    Hello, Ada
                    Dr. Lovelace
                    Checked token: SafeToken
                """,
                androidExample = """
                    // AndroidX Jetpack libraries (`@NonNull View`, `@Nullable Bundle`) translate directly to `View` and `Bundle?` in Kotlin!
                    // Custom Views written in Kotlin benefit from `@JvmOverloads constructor(...)` when inflated from XML!
                """,
                realWorldUseCase = "Writing mixed Java+Kotlin Android apps, custom Android `View` constructors inflated by LayoutInflater (`@JvmOverloads`), and migrating legacy Java repositories incrementally.",
                commonMistakes = listOf(
                    "Overriding a Java interface method in Kotlin where Java didn't annotate `@Nullable`, blindly keeping generated `override fun handle(msg: String)` instead of `msg: String?` -> crashes whenever Java passes `null`!",
                ),
                debuggingGuide = listOf(
                    "Crash `NullPointerException: Parameter specified as non-null is null: method onResult, parameter data`? A Java callback passed `null` into your Kotlin override! Change `data: Data` to `data: Data?`.",
                ),
                exerciseTitle = "Harden Java Callback Override",
                exercisePrompt = "Explain why changing `override fun onSuccess(payload: String)` to `override fun onSuccess(payload: String?)` fixes runtime crashes when overriding an unannotated Java SAM interface.",
                exerciseStarterCode = """
                    fun interface JavaResponseCallback {
                        fun onResponse(body: String?) // always type overrides defensively as nullable if Java could pass null!
                    }
                """,
                exerciseHint = "Because Java can pass `null` to unannotated `String`, typing Kotlin override `String?` avoids `Intrinsics.checkNotNullParameter` NPE.",
                exerciseSolution = """
                    fun main() {
                        val callback = java.util.function.Consumer<String?> { body ->
                            println("Safely received: ${'$'}{body ?: "<empty>"}")
                        }
                        callback.accept(null)
                        callback.accept("200 OK")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Java `@Nullable` / `@NonNull` annotations convert platform `T!` into safe Kotlin `T?` / `T`.",
                    "Kotlin automatically protects non-null parameters with fail-fast runtime checks when called from Java.",
                    "When implementing unannotated Java callbacks that *might* pass `null`, declare parameter types as `T?`!",
                ),
                references = listOf(
                    "Kotlin Docs: Calling Java from Kotlin & Calling Kotlin from Java",
                ),
                topics = listOf(
                    "Nullability Annotations" to "How `@Nullable`, `@NonNull`, and JSpecify bridge Java and Kotlin.",
                    "Kotlin Bytecode Guards" to "`checkNotNullParameter` and `@JvmOverloads` for Java callers.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does Kotlin infer when calling a Java method annotated with `@androidx.annotation.Nullable String getEmail()`?",
                        options = listOf("String!", "String?", "String", "Any?"),
                        correctIndices = setOf(1),
                        explanation = "Recognized `@Nullable` annotations convert platform `String!` directly into compile-time checked `String?`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `override fun onResult(data: String)` crash immediately on `Parameter specified as non-null is null` when invoked with `null` from Java?",
                        options = listOf(
                            "Kotlin generated an entry check `checkNotNullParameter(data, \"data\")`—fix by typing `data: String?` if Java can pass null",
                            "Java forbids strings",
                            "`override` always throws on Java interfaces",
                            "`String` cannot be overridden",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Because `data` was declared non-null in Kotlin, the compiler enforces non-nullity at entry.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `@JvmOverloads` generates Java-compatible overloaded methods when Kotlin parameters have default values.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Java lacks default argument syntax, so `@JvmOverloads` synthesizes telescoping overloads.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which Java annotations let Kotlin treat a Java type safely *without* falling back to platform type `T!`?",
                        options = listOf(
                            "`androidx.annotation.Nullable` / `NonNull`",
                            "`org.jetbrains.annotations.Nullable` / `NotNull`",
                            "`org.jspecify.annotations.NullMarked` / `Nullable`",
                            "`@Deprecated`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Kotlin recognizes AndroidX, JetBrains, JSpecify, Jakarta/javax, FindBugs, and other standard nullability annotations.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why do Android custom `View` subclasses written in Kotlin put `@JvmOverloads constructor(...)` on constructors?",
                        options = listOf(
                            "Android XML LayoutInflater invokes constructors from Java reflection expecting specific 2- or 3-argument overloads",
                            "Improves Compose frame rate",
                            "Avoids inheritance from `View`",
                            "Makes constructors `private`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "XML inflation looks for `View(Context, AttributeSet)` signatures on the class.",
                    ),
                ),
                previousLessonId = "kt-lesson-253",
                nextLessonId = "kt-lesson-255",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 22,
            title = "Java Interoperability and Nullability",
            description = "Master @Nullable/@NonNull Java interop, parameter null guards, and @JvmOverloads ergonomics.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module23(): CourseModule {
        val modId = "kt-level-10-module-23"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-255",
                moduleId = modId,
                orderIndex = 23,
                title = "Null Safety in Collections",
                shortDescription = "Distinguish `List<String?>`, `List<String>?`, and `List<String?>?`, avoid nullable elements where possible, and build Practical Program 2: Nullable Student Records.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Distinguish all 4 combinations: `List<T>`, `List<T?>`, `List<T>?`, and `List<T?>?`.",
                    "Default nullable collections cleanly with `.orEmpty()` and sanitize nullable elements cleanly with `.filterNotNull()`.",
                    "Handle `Map<K, V?>` ambiguity cleanly (`containsKey` vs `map[k] == null`).",
                    "Build Practical Program 2: Nullable Student Records aggregating incomplete/optional transcripts cleanly.",
                ),
                introduction = """
                    Placement of `?` completely changes what is allowed to be `null` in a collection:
                    • `List<String?>`: list itself is **never null**, yet individual items *can* be `null`.
                    • `List<String>?`: list reference *can* be `null`, yet when present every item is guaranteed non-null.
                    • `List<String?>?`: **both** the list and its items can be `null`!
                    
                    Sanitizing `List<T?>?` early into clean `List<T>` via `.orEmpty().filterNotNull()` keeps downstream UI and business logic pure.
                """,
                theory = """
                    **Collection Nullability Matrix**
                    • `val a: List<String>? = null`: iterate cleanly using `a.orEmpty().forEach { ... }`!
                    • `val b: List<String?> = listOf("Ada", null)`: strip nulls via `b.filterNotNull()` -> `List<String>`.
                    • `val c: List<String?>? = null`: sanitize cleanly once via `c.orEmpty().filterNotNull()` -> `List<String>`!

                    **Map Value Nullability Subtlety**
                    On `val m: Map<String, Int?> = mapOf("a" to null)`: `m["a"]` returns `null` AND `m["missing"]` returns `null`! When distinguishing *present-with-null* from *absent key* matters, test `key in m` (`m.containsKey(key)`). Even better: avoid storing `null` values in Maps when absent keys already convey "no value"!
                """,
                definitions = listOf(
                    "List<T?>" to "Non-null list container permitting `null` elements.",
                    "List<T>?" to "Nullable list container whose elements (if list exists) are guaranteed non-null `T`.",
                    "orEmpty()" to "Kotlin stdlib extension converting nullable `List<T>?` / `Set<T>?` / `Map<K, V>?` into `emptyList()` / `emptySet()` / `emptyMap()` when `null`.",
                ),
                syntax = """
                    val sanitized: List<Student> = nullableListOfNullableStudents
                        .orEmpty()
                        .filterNotNull()
                """,
                syntaxSymbols = listOf(
                    ".orEmpty()" to "Safely turns `Collection<T>?` into non-null `Collection<T>`.",
                    ".filterNotNull()" to "Strips `null` elements, narrowing `Iterable<T?>` -> `List<T>`.",
                ),
                codeTitle = "Practical Program 2 — Nullable Student Records",
                filePath = "src/main/kotlin/level10/m23/NullableStudentRecordsProgram.kt",
                projectSetupNotes = "Practical Program 2: sanitizes messy `List<RawStudent?>?` imports with optional grades into clean `List<CleanStudent>`.",
                sourceCode = """
                    package level10.m23

                    data class RawStudentRecord(
                        val id: String?,
                        val fullName: String?,
                        val examScores: List<Int?>?, // nullable list holding nullable scores!
                    )

                    data class CleanStudentSummary(
                        val id: String,
                        val name: String,
                        val completedExams: Int,
                        val averageScore: Double,
                    )

                    fun sanitizeStudentRecords(rawBatch: List<RawStudentRecord?>?): List<CleanStudentSummary> {
                        return rawBatch.orEmpty()
                            .filterNotNull()
                            .mapNotNull { record ->
                                val id = record.id?.trim()?.takeIf { it.isNotEmpty() } ?: return@mapNotNull null
                                val name = record.fullName?.trim()?.takeIf { it.isNotEmpty() } ?: "Unnamed Student"
                                val validScores = record.examScores.orEmpty()
                                    .filterNotNull()
                                    .filter { it in 0..100 }

                                val avg = if (validScores.isEmpty()) 0.0 else validScores.average()
                                CleanStudentSummary(id, name, validScores.size, avg)
                            }
                    }

                    fun main() {
                        val incoming: List<RawStudentRecord?> = listOf(
                            RawStudentRecord("S-01", "Ada Lovelace", listOf(95, null, 85)),
                            null,
                            RawStudentRecord(" ", "Broken No-ID", listOf(70)),
                            RawStudentRecord("S-02", null, null)
                        )

                        val clean = sanitizeStudentRecords(incoming)
                        println("Sanitized (${'$'}{clean.size} valid):")
                        clean.forEach { println("  ${'$'}{it.id} | ${'$'}{it.name} | exams=${'$'}{it.completedExams} | avg=${'$'}{it.averageScore}") }
                        println("Null batch -> ${'$'}{sanitizeStudentRecords(null)}")
                    }
                """,
                lineByLine = listOf(
                    "Guard outer `rawBatch: List<RawStudentRecord?>?` seamlessly with `.orEmpty().filterNotNull()`.",
                    "Inside `mapNotNull`, skip records missing a valid `id` by returning `@mapNotNull null`, while defaulting missing names cleanly.",
                    "Unwrap doubly-nullable `record.examScores: List<Int?>?` with `.orEmpty().filterNotNull().filter { it in 0..100 }`.",
                    "Verify empty/null batches return `emptyList()` safely with zero exceptions.",
                ),
                expectedOutput = """
                    Sanitized (2 valid):
                      S-01 | Ada Lovelace | exams=2 | avg=90.0
                      S-02 | Unnamed Student | exams=0 | avg=0.0
                    Null batch -> []
                """,
                androidExample = """
                    // Prefer `val tags: List<String> = emptyList()` over `List<String>? = null` in Compose UI state!
                """,
                realWorldUseCase = "Practical Program 2 models sanitizing sparse JSON/Firestore arrays (`List<Item?>?`) at the DTO-to-Domain mapper layer.",
                commonMistakes = listOf(
                    "Designing Kotlin domain models with `val items: List<Item>? = null`—an empty list (`emptyList()`) represents 'zero items' without forcing callers to check *both* `null` AND `isEmpty()`!",
                    "Calling `.filterNotNull()` on `List<T>?` without `.orEmpty()` first -> `.filterNotNull()` fails on a nullable `List` receiver!",
                ),
                debuggingGuide = listOf(
                    "Unresolved reference or nullable error on `list.filterNotNull()`? `list` itself was `List<T?>?`, so write `list.orEmpty().filterNotNull()`.",
                ),
                exerciseTitle = "Sanitize Doubly-Nullable Tag List",
                exercisePrompt = "Write `cleanTags(raw: List<String?>?): List<String>` that handles `null` list and `null`/blank entries, trimming and lowercasing distinct tags.",
                exerciseStarterCode = """
                    fun cleanTags(raw: List<String?>?): List<String> = TODO()
                """,
                exerciseHint = "`raw.orEmpty().filterNotNull().mapNotNull { it.trim().lowercase().takeIf { t -> t.isNotEmpty() } }.distinct()`.",
                exerciseSolution = """
                    fun cleanTags(raw: List<String?>?): List<String> =
                        raw.orEmpty()
                            .filterNotNull()
                            .mapNotNull { it.trim().lowercase().takeIf { t -> t.isNotEmpty() } }
                            .distinct()

                    fun main() {
                        println(cleanTags(listOf(" Kotlin ", null, "  ", "kotlin", "Null-Safety")))
                        println(cleanTags(null))
                    }
                """,
                miniProject = "Practical Program 2 (Nullable Student Records): Add a `Map<String, List<Int>>` exam matrix and report students who have zero completed exams (`completedExams == 0`).",
                summary = listOf(
                    "Distinguish `List<T?>` (nullable elements), `List<T>?` (nullable container), and `List<T?>?` (both).",
                    "Prefer non-null `emptyList()` over nullable `List<T>?` in domain/UI models.",
                    "Sanitize external `List<T?>?` cleanly with `.orEmpty().filterNotNull()` at the boundary.",
                ),
                references = listOf(
                    "Kotlin Docs: Nullability in Collections",
                ),
                topics = listOf(
                    "`List<T?>` vs `List<T>?`" to "Placement of `?` and sanitizing external arrays cleanly.",
                    "Practical Program 2" to "Cleaning sparse `NullableStudentRecords` batches into typed summaries.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which type represents a **non-null list** that can contain `null` `String` elements?",
                        options = listOf("List<String>?", "List<String?>", "List<String?>?", "MutableList<String>"),
                        correctIndices = setOf(1),
                        explanation = "`?` inside angle brackets (`List<String?>`) makes the elements nullable while the list reference itself is non-null.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val raw: List<Int>? = null`, what does `raw.orEmpty().size` return?",
                        options = listOf("null", "0", "Throws NPE", "1"),
                        correctIndices = setOf(1),
                        explanation = "`orEmpty()` converts a `null` list into `emptyList()`, whose `.size` is `0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In domain and Compose UI state classes, `val tags: List<String> = emptyList()` is preferred over `val tags: List<String>? = null`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Using `emptyList()` eliminates redundant `null` vs `empty` branching across every UI consumer.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all true statements about `val scores: List<Int?>?`:",
                        options = listOf(
                            "`scores` itself may be `null`",
                            "Elements inside `scores` may be `null`",
                            "`scores.orEmpty().filterNotNull()` yields non-null `List<Int>`",
                            "`scores?.sum()` compiles directly without filtering nulls",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`sum()` only exists on non-null numeric collections, so `.orEmpty().filterNotNull()` is required first.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `map[\"a\"] == null` be ambiguous on `val map: Map<String, Int?>`?",
                        options = listOf(
                            "Key `\"a\"` might be absent OR present with value `null` (use `\"a\" in map` to distinguish)",
                            "Maps forbid `null` values in Kotlin",
                            "`map[\"a\"]` throws NPE on missing key",
                            "`in` checks values instead of keys",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`Map.get` returns `null` in both cases; avoid nullable values in Maps whenever absence suffices.",
                    ),
                ),
                previousLessonId = "kt-lesson-254",
                nextLessonId = "kt-lesson-256",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 23,
            title = "Null Safety in Collections",
            description = "Master List<T?> vs List<T>? vs List<T?>?, .orEmpty(), and Practical Program 2: Nullable Student Records.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
