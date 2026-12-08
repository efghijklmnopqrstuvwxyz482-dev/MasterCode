package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level10ContentPart1 {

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
        val modId = "kt-level-10-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-233",
                moduleId = modId,
                orderIndex = 1,
                title = "Kotlin Type System Introduction",
                shortDescription = "Explore how Kotlin's unified type hierarchy (`Nothing` -> domain types -> `Any` -> `Any?`) encodes nullability and safety directly at compile time.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Visualize Kotlin's complete type lattice from `Nothing` at the bottom to `Any?` at the top.",
                    "Distinguish clearly between `null` (absent value), `Nullable` (`T?`), `Non-Nullable` (`T`), `Unit` (single meaningful completion), `Nothing` (never returns), and `Any` (top non-null supertype).",
                    "Explain why Kotlin eliminates Tony Hoare's 'billion-dollar mistake' (`NullPointerException`) via compile-time flow typing.",
                ),
                introduction = """
                    In legacy Java, *every* reference type silently permitted `null`. A method returning `String` might hand back `"Kotlin"` or explode at runtime with `NullPointerException` three call stacks later.
                    
                    Kotlin redesigned the type system from the ground up so **nullability is part of the static type itself**. Alongside non-null `T` and nullable `T?`, Kotlin introduces special types—`Any`, `Any?`, `Unit`, `Nothing`, and `Nothing?`—giving the compiler complete knowledge of what a function accepts, returns, or whether it can return at all.
                """,
                theory = """
                    **The Five Pillars of Kotlin's Type Hierarchy**
                    • **`Any`**: Root supertype of all **non-nullable** types (`String`, `Int`, custom classes). Every value of type `Any` is guaranteed non-null!
                    • **`Any?`**: Root supertype of **all** types (both non-null and nullable). `Any` is a subtype of `Any?`.
                    • **`Unit`**: Singleton return type representing "function completed normally with no meaningful data payload" (replaces Java `void`).
                    • **`Nothing`**: The *bottom type*—a subtype of every type, having **zero values**. Expressions returning `Nothing` (`throw`, `return`, `TODO()`) never complete normally.
                    • **`null` & `Nothing?`**: `null` is the sole runtime value of `Nothing?`, which is a subtype of every nullable type `T?`.
                """,
                definitions = listOf(
                    "Static Null Safety" to "Compile-time type distinction between references guaranteed non-null (`String`) and references allowed to hold `null` (`String?`).",
                    "Any vs Any?" to "`Any` is the root of non-nullable types; `Any?` is the universal root including `null`.",
                    "Unit vs Nothing" to "`Unit` means 'finished without a return value'; `Nothing` means 'never finished normally (threw or looped forever)'.",
                ),
                syntax = """
                    val guaranteed: Any = "Always present"
                    val optional: Any? = null
                    fun logAction(msg: String): Unit = println(msg)
                    fun abort(reason: String): Nothing = throw IllegalStateException(reason)
                """,
                syntaxSymbols = listOf(
                    "Any / Any?" to "Non-nullable root vs universal nullable supertype.",
                    "Unit" to "Normal void-equivalent singleton completion.",
                    "Nothing" to "Bottom type signaling abrupt termination (`throw`/`return`).",
                ),
                codeTitle = "Exploring Kotlin's Full Type Lattice",
                filePath = "src/main/kotlin/level10/m01/TypeSystemOverview.kt",
                projectSetupNotes = "Pure Kotlin file contrasting `Non-Nullable`, `Nullable`, `Any`, `Unit`, and `Nothing`.",
                sourceCode = """
                    package level10.m01

                    fun failFast(reason: String): Nothing {
                        throw IllegalArgumentException(reason)
                    }

                    fun printStatus(label: String): Unit {
                        println("Status -> ${'$'}label")
                    }

                    fun describeValue(input: Any?): String = when (input) {
                        null -> "null (literal absence, inhabits Nothing? / Any?)"
                        is Unit -> "Unit (normal completion singleton)"
                        else -> "Non-null ${'$'}{input::class.simpleName}: ${'$'}input"
                    }

                    fun main() {
                        val nonNullText: String = "Kotlin"
                        val nullableText: String? = null
                        val unitResult: Unit = printStatus("Ready")

                        println(describeValue(nonNullText))
                        println(describeValue(nullableText))
                        println(describeValue(unitResult))

                        val safeId: String = nullableText ?: "guest" // String? -> String
                        println("Resolved non-null ID: ${'$'}safeId")
                    }
                """,
                lineByLine = listOf(
                    "Declare `failFast` returning `Nothing` so the compiler knows execution stops if invoked.",
                    "Declare `printStatus` returning `Unit` (meaningful normal finish without payload).",
                    "Accept `Any?` in `describeValue` to handle non-null values, `Unit`, and `null` cleanly in one `when`.",
                    "Show how `nullableText ?: \"guest\"` narrows `String?` cleanly back to non-null `String`.",
                ),
                expectedOutput = """
                    Status -> Ready
                    Non-null String: Kotlin
                    null (literal absence, inhabits Nothing? / Any?)
                    Unit (normal completion singleton)
                    Resolved non-null ID: guest
                """,
                androidExample = """
                    // Modeling Compose screen parameters with strict non-null vs optional props
                    data class ProfileBannerUi(val displayName: String, val bio: String?)
                """,
                realWorldUseCase = "Making API boundaries self-documenting: readers immediately know whether `bio: String?` can be omitted while `userId: String` is always guaranteed non-null.",
                commonMistakes = listOf(
                    "Making every class field nullable (`String?`) 'just in case' -> shifts burden downstream and spreads null checks everywhere.",
                    "Confusing `Unit` with `Nothing`—a `Unit` function returns and resumes the caller; a `Nothing` function never returns!",
                ),
                debuggingGuide = listOf(
                    "Compiler error `Required String, found String?`? That's Kotlin saving you from an NPE at compile time—supply a fallback (`?:`), safe call (`?.`), or explicit guard.",
                ),
                exerciseTitle = "Classify Type Roles",
                exercisePrompt = "Write `formatEntry(key: String, value: Any?): String` handling `null`, `Unit`, and non-null `Any` values distinctly.",
                exerciseStarterCode = """
                    fun formatEntry(key: String, value: Any?): String {
                        // TODO
                        return ""
                    }
                """,
                exerciseHint = "Branch on `null`, `is Unit`, and `else` inside `when (value)`.",
                exerciseSolution = """
                    fun formatEntry(key: String, value: Any?): String = when (value) {
                        null -> "${'$'}key = <missing>"
                        is Unit -> "${'$'}key = <completed>"
                        else -> "${'$'}key = ${'$'}value"
                    }

                    fun main() {
                        println(formatEntry("name", "Ada"))
                        println(formatEntry("bio", null))
                        println(formatEntry("init", Unit))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin encodes nullability directly into static types (`T` vs `T?`).",
                    "`Any` tops all non-null types; `Any?` tops all types including `null`.",
                    "`Unit` represents normal completion without payload; `Nothing` represents non-returning divergence.",
                ),
                references = listOf(
                    "Kotlin Docs: Null Safety (kotlinlang.org/docs/null-safety.html)",
                ),
                topics = listOf(
                    "Type Lattice Overview" to "`Nothing` -> subtypes -> `Any` -> `Any?`.",
                    "Key Distinctions" to "Separating `null`, nullable `T?`, non-null `T`, `Unit`, `Nothing`, and `Any`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which type is the root supertype of ALL **non-nullable** types in Kotlin?",
                        options = listOf("Object", "Any", "Any?", "Unit"),
                        correctIndices = setOf(1),
                        explanation = "`Any` sits above every non-nullable type; `Any?` sits above both nullable and non-nullable types.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which type signals that a function *never* returns normally (for example, always throws an exception)?",
                        options = listOf("Unit", "Void", "Nothing", "Null"),
                        correctIndices = setOf(2),
                        explanation = "`Nothing` has zero values and tells the compiler execution cannot continue past the call.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `Unit` is actually a real singleton object instance, whereas `null` represents the absence of a value.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `Unit` is a `data object Unit` singleton, whereas `null` indicates no object reference.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all true subtype relationships in Kotlin:",
                        options = listOf(
                            "String is a subtype of String?",
                            "String is a subtype of Any",
                            "Any is a subtype of Any?",
                            "String? is a subtype of Any",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`String?` allows `null`, so it cannot be a subtype of non-nullable `Any` (it is a subtype of `Any?`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `val x: Any = Unit` compile while `val y: Any = null` fails?",
                        options = listOf(
                            "`Unit` is a non-null singleton subtype of `Any`, whereas `null` is only permitted on nullable types like `Any?`",
                            "`Unit` is a primitive `Int`",
                            "`Any` ignores `Unit`",
                            "`null` is deprecated",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`Unit` is a valid non-null object (`Unit is Any == true`), whereas `null` cannot inhabit non-nullable `Any`.",
                    ),
                ),
                previousLessonId = "kt-lesson-232",
                nextLessonId = "kt-lesson-234",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 1,
            title = "Kotlin Type System Introduction",
            description = "Understand Kotlin's compile-time type lattice spanning Any, Any?, Unit, Nothing, nullable, and non-nullable types.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-10-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-234",
                moduleId = modId,
                orderIndex = 2,
                title = "Nullable and Non-Nullable Types",
                shortDescription = "Contrast `T` vs `T?` assignability, boxing of nullable primitives (`Int?` -> `Integer`), and why `String` can widen to `String?` but never silently shrink back.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Explain the subtyping rule: every `T` is a subtype of `T?`, never the reverse.",
                    "Understand JVM representation difference: `Int` compiles to primitive `int`, whereas `Int?` compiles to boxed `java.lang.Integer`.",
                    "Design domain classes keeping required identity fields non-null (`T`) and truly optional fields nullable (`T?`).",
                ),
                introduction = """
                    Appending `?` to *any* Kotlin type—`String?`, `Int?`, `User?`, `(Int) -> Unit?`—creates a distinct nullable supertype allowing `null` alongside values of `T`.
                    
                    Crucially, the compiler treats `String` and `String?` as different types with asymmetric capabilities: calling `.length` compiles directly on `String`, whereas calling `.length` directly on `String?` is rejected until proven non-null!
                """,
                theory = """
                    **Subtyping & Assignment Rules**
                    • `val a: String = "hi"; val b: String? = a` -> **Legal!** Widening non-null `T` to `T?` is always safe.
                    • `val c: String = b` -> **Illegal!** Narrowing `T?` to `T` requires proving `b != null`, providing a fallback `?:`, or unsafe `!!`.

                    **Nullable Primitives and Boxing on JVM**
                    • `val x: Int = 42` -> raw 32-bit JVM `int` (4 bytes, no null possible).
                    • `val y: Int? = 42` -> boxed `java.lang.Integer` so `null` reference can be represented! Same for `Int? == Int?` (`equals` compares values, NOT `===` reference identity—avoid `===` on boxed `Int?` due to JVM Integer cache `-128..127`!).
                """,
                definitions = listOf(
                    "Non-Nullable Type (`T`)" to "Type statically guaranteeing an actual instance is present; calling members directly cannot throw an unguarded NPE in pure Kotlin.",
                    "Nullable Type (`T?`)" to "Union of all values of `T` plus `null`; restricts direct dot-calls until safely unwrapped or checked.",
                    "Nullable Primitive Boxing" to "JVM compilation of `Int?`, `Boolean?`, `Double?` into `Integer`, `Boolean`, `Double` wrapper objects so `null` can be stored.",
                ),
                syntax = """
                    var requiredName: String = "CodeMaster"
                    // requiredName = null // Compile error!

                    var optionalMiddleName: String? = "K."
                    optionalMiddleName = null // Allowed
                """,
                syntaxSymbols = listOf(
                    "T" to "Non-nullable type guaranteeing `.member()` calls are safe.",
                    "T?" to "Nullable supertype requiring `?.`, `?:`, or null-check before member access.",
                ),
                codeTitle = "Asymmetric Subtyping & Boxed Nullable Int Equality",
                filePath = "src/main/kotlin/level10/m02/NullableVsNonNull.kt",
                projectSetupNotes = "Pure Kotlin file showing `T` vs `T?` compiler contracts and `==` vs `===` on `Int?`.",
                sourceCode = """
                    package level10.m02

                    data class AccountProfile(
                        val accountId: String,     // required -> non-null
                        val displayName: String,   // required -> non-null
                        val phoneExtension: Int?,  // genuinely optional -> nullable (boxed Integer on JVM)
                    )

                    fun main() {
                        val profile = AccountProfile("acc-1", "Ada", null)
                        val safeWidened: String? = profile.displayName // String -> String? always compiles!

                        println("ID length (direct safe): ${'$'}{profile.accountId.length}")
                        println("Widened copy: ${'$'}safeWidened, ext=${'$'}{profile.phoneExtension}")

                        // Always use structural == on nullable Int?, never referential ===!
                        val a: Int? = 1000
                        val b: Int? = 1000
                        println("Int? == equality: ${'$'}{a == b}")
                    }
                """,
                lineByLine = listOf(
                    "Model required properties (`accountId`, `displayName`) as non-null `String`, and genuinely optional `phoneExtension` as `Int?`.",
                    "Assign non-null `String` into `String?` cleanly without casts.",
                    "Call `.length` directly on `accountId` while safely printing nullable `phoneExtension`.",
                    "Compare two boxed `1000` `Int?` values with `==` (structural value equality, `true`).",
                ),
                expectedOutput = """
                    ID length (direct safe): 5
                    Widened copy: Ada, ext=null
                    Int? == equality: true
                """,
                androidExample = """
                    // Room @Entity columns: match SQL NOT NULL to non-null Kotlin `val` and nullable columns to `T?`
                """,
                realWorldUseCase = "Mapping SQL/JSON schemas accurately so required columns never force bogus `?: \"\"` checks across 50 UI screens while truly optional metadata (`avatarUrl: String?`) stays explicit.",
                commonMistakes = listOf(
                    "Using `===` on `Int?` or `Long?` (`val a: Int? = 200; val b: Int? = 200; a === b` is `false` outside JVM's `-128..127` cache!).",
                    "Overusing nullable properties in domain classes when a sensible non-null default (`emptyList()`, `\"\"`) eliminates optional ambiguity.",
                ),
                debuggingGuide = listOf(
                    "Unexpected `false` comparing `Int?` values `> 127`? Replace `===` with structural `==`.",
                ),
                exerciseTitle = "Spot Valid vs Invalid Assignments",
                exercisePrompt = "Write `describeLength(text: String?): Int` returning `text.length` if non-null or `0` if `null`, without using `!!`.",
                exerciseStarterCode = """
                    fun describeLength(text: String?): Int = TODO()
                """,
                exerciseHint = "Combine safe call `text?.length` with Elvis `?: 0`.",
                exerciseSolution = """
                    fun describeLength(text: String?): Int = text?.length ?: 0

                    fun main() {
                        println(describeLength("Kotlin"))
                        println(describeLength(null))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`T` is a strict subtype of `T?`: non-null widens silently to nullable, never the reverse.",
                    "Nullable primitives (`Int?`, `Boolean?`) box on the JVM—always compare with `==`, never `===`.",
                    "Keep mandatory domain fields non-nullable so guarantees travel everywhere through the compiler.",
                ),
                references = listOf(
                    "Kotlin Docs: Null Safety — Nullable and Non-Nullable Types",
                ),
                topics = listOf(
                    "Subtype Asymmetry (`T <: T?`)" to "Why widening is free and narrowing requires proof.",
                    "Boxed Nullable Primitives" to "`Int` vs `Int?` memory and equality semantics.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which statement about `String` and `String?` is true?",
                        options = listOf(
                            "`String` is a subtype of `String?`",
                            "`String?` is a subtype of `String`",
                            "They are identical at compile time",
                            "`String?` cannot hold `\"hello\"`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Every non-null `String` satisfies `String?`, making `String` a subtype of `String?`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: On Kotlin/JVM, `Int?` compiles to the same unboxed 32-bit primitive `int` as `Int`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Primitive `int` cannot store `null`, so `Int?` compiles to boxed `java.lang.Integer`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "On JVM, what does `val a: Int? = 500; val b: Int? = 500; println(a == b)` print?",
                        options = listOf("false", "true", "Compile error", "null"),
                        correctIndices = setOf(1),
                        explanation = "`==` performs structural value equality (`a?.equals(b)`), returning `true` cleanly even outside the `-128..127` Integer cache.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all declarations that compile cleanly in Kotlin:",
                        options = listOf(
                            "val a: String? = \"Kotlin\"",
                            "val b: String? = null",
                            "val c: Any? = null",
                            "val d: Int = null",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`Int` is non-nullable and rejects `null` at compile time.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `fun greet(name: String)` NOT need an `if (name == null)` check inside pure Kotlin code?",
                        options = listOf(
                            "The compiler already prevented callers in Kotlin from passing `null` (and Kotlin emits runtime null-check assertions at Java boundaries)",
                            "Kotlin auto-replaces `null` with `\"\"`",
                            "`String` cannot be checked with `== null`",
                            "`greet` returns `Unit`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Compile-time enforcement + Kotlin compiler parameter assertions guarantee `name` is non-null inside the body.",
                    ),
                ),
                previousLessonId = "kt-lesson-233",
                nextLessonId = "kt-lesson-235",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 2,
            title = "Nullable and Non-Nullable Types",
            description = "Master T vs T? subtyping, JVM primitive boxing on Int?, and clean optional field modeling.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-10-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-235",
                moduleId = modId,
                orderIndex = 3,
                title = "Nullable Variable Declaration",
                shortDescription = "Declare nullable locals, properties, default parameter values, and nullable function types cleanly without losing type inference or readability.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Understand why `var x = null` infers `Nothing?`, making explicit `: Type?` annotations essential when initializing variables to `null`.",
                    "Declare nullable parameters with `= null` defaults and nullable function types (`((Int) -> Unit)?` vs `(Int) -> Unit?`).",
                    "Guard `var` nullable properties properly across reads.",
                ),
                introduction = """
                    Writing `var title: String? = null` looks effortless—until you leave off `: String?` (`var title = null`) and get stuck with a variable whose inferred type is `Nothing?` that can *never* be assigned `"Hello"` later!
                    
                    Equally subtle are **nullable function types**—one missing pair of parentheses turns a nullable callback into a non-nullable callback returning `Unit?`.
                """,
                theory = """
                    **Why `var name = null` Fails Later Assignment**
                    `null` alone carries no domain type, so Kotlin infers `name: Nothing?`. Since `String` is *not* a subtype of `Nothing?`, `name = "Ada"` fails to compile! Always write an explicit type: `var name: String? = null`.

                    **Nullable Function Type Precedence**
                    • `val onClick: ((String) -> Unit)? = null` — the **function itself** can be `null` (must invoke with `onClick?.invoke("ok")`).
                    • `val transform: (String) -> Int?` — non-null function returning nullable `Int?`!
                """,
                definitions = listOf(
                    "Nothing?" to "Inferred type of an unannotated `val x = null`; the only value it can hold is `null`.",
                    "Nullable Function Type" to "`((Params) -> Return)?` enclosed in outer parentheses before `?`, invoked via `fn?.invoke(...)`.",
                ),
                syntax = """
                    var cachedToken: String? = null
                    var onError: ((Throwable) -> Unit)? = null
                    onError?.invoke(IllegalStateException("timeout"))
                """,
                syntaxSymbols = listOf(
                    ": Type? = null" to "Explicit nullable annotation required whenever initial value is `null`.",
                    "((A) -> B)?" to "Nullable function variable; parentheses wrap the signature before `?`.",
                    "fn?.invoke(...)" to "Safe invocation of a nullable lambda or function reference.",
                ),
                codeTitle = "Explicit Nullable Declarations & Optional Callbacks",
                filePath = "src/main/kotlin/level10/m03/NullableDeclarations.kt",
                projectSetupNotes = "Pure Kotlin file contrasting `Nothing?`, default nullable params, and `((T) -> Unit)?` callbacks.",
                sourceCode = """
                    package level10.m03

                    fun loadResource(
                        path: String,
                        fallbackText: String? = null,
                        onComplete: ((String) -> Unit)? = null,
                    ): String {
                        val content = if (path == "missing.txt") fallbackText ?: "<empty>" else "Loaded:${'$'}path"
                        onComplete?.invoke(content)
                        return content
                    }

                    fun main() {
                        var pendingNote: String? = null // explicit : String? lets reassignment work later
                        pendingNote = "Updated draft"

                        val first = loadResource("config.json", onComplete = { msg -> println("Callback got -> ${'$'}msg") })
                        val second = loadResource("missing.txt", fallbackText = "Default Config")
                        println("Results: [${'$'}first, ${'$'}second, note=${'$'}pendingNote]")
                    }
                """,
                lineByLine = listOf(
                    "Declare optional `fallbackText: String? = null` and optional callback `onComplete: ((String) -> Unit)? = null`.",
                    "Invoke optional callback cleanly with `onComplete?.invoke(content)`.",
                    "Annotate `var pendingNote: String? = null` explicitly so assigning `\"Updated draft\"` compiles.",
                ),
                expectedOutput = """
                    Callback got -> Loaded:config.json
                    Results: [Loaded:config.json, Default Config, note=Updated draft]
                """,
                androidExample = """
                    // Compose optional click handler parameter cleanly
                    @Composable
                    fun InfoRow(title: String, onClick: (() -> Unit)? = null) { ... }
                """,
                realWorldUseCase = "Optional retry/telemetry callbacks in SDK builders and lazily populated mutable form state fields.",
                commonMistakes = listOf(
                    "Writing `var user = null` without `: User?` -> fails on `user = User(...)` with `Type mismatch: Required Nothing?, found User`.",
                    "Writing `onDone: () -> Unit? = null` without outer parentheses -> `Type mismatch: () -> Unit? cannot initialize with null`!",
                ),
                debuggingGuide = listOf(
                    "Saw `Required Nothing?` in an assignment error? Add an explicit `: YourType?` annotation to the `var` initialized with `= null`.",
                ),
                exerciseTitle = "Fix Broken Declarations",
                exercisePrompt = "Fix `var answer = null; answer = \"42\"` and `val logger: (String) -> Unit = null` so both compile and invoke safely.",
                exerciseStarterCode = """
                    fun main() {
                        // var answer = null
                        // answer = "42"
                        // val logger: (String) -> Unit = null
                    }
                """,
                exerciseHint = "Add `: String?` to `answer` and wrap `((String) -> Unit)?` for `logger`.",
                exerciseSolution = """
                    fun main() {
                        var answer: String? = null
                        answer = "42"
                        val logger: ((String) -> Unit)? = { msg -> println("LOG: ${'$'}msg") }
                        logger?.invoke(answer ?: "")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Always specify `: Type?` explicitly when initializing a `var` with `= null` (otherwise Kotlin infers `Nothing?`).",
                    "Wrap function signatures in parentheses `((A) -> B)?` when the callback itself is optional.",
                ),
                references = listOf(
                    "Kotlin Docs: Function Types & Nullability",
                ),
                topics = listOf(
                    "Inferred `Nothing?` Trap" to "Why `var x = null` requires `: T?` annotations.",
                    "Nullable Function Types" to "Using `((Params) -> R)?` and `?.invoke(...)`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What type does Kotlin infer for `var score = null`?",
                        options = listOf("Int?", "Any?", "Nothing?", "Unit?"),
                        correctIndices = setOf(2),
                        explanation = "With no contextual type, `null` infers `Nothing?`, rejecting subsequent `Int` or `String` assignments.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which syntax declares a **nullable function** taking `Int` and returning `Unit`?",
                        options = listOf("(Int) -> Unit?", "((Int) -> Unit)?", "(Int?) -> Unit", "Int -> (Unit)?"),
                        correctIndices = setOf(1),
                        explanation = "Outer parentheses group the function type before `?`: `((Int) -> Unit)?`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `onComplete(value)` works directly when `onComplete` has type `((String) -> Unit)?`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Because `onComplete` is nullable, you must use `onComplete?.invoke(value)` or check `if (onComplete != null)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all valid declarations:",
                        options = listOf(
                            "var tag: String? = null",
                            "val cb: (() -> Unit)? = null",
                            "fun search(limit: Int? = null) { }",
                            "val badCb: () -> Unit? = null",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`val badCb: () -> Unit? = null` fails because outer parentheses are missing, so `?` applies to `Unit?` rather than making the function nullable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `val transform: (String) -> Int?`, what is nullable?",
                        options = listOf(
                            "Only the returned `Int?` (`transform` itself is non-null)",
                            "Both `transform` and `String`",
                            "Only `transform` itself",
                            "Nothing is nullable",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Without outer parentheses, `?` attaches strictly to the return type `Int?`.",
                    ),
                ),
                previousLessonId = "kt-lesson-234",
                nextLessonId = "kt-lesson-236",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 3,
            title = "Nullable Variable Declaration",
            description = "Annotate null-initialized vars properly to avoid Nothing? traps and declare nullable callbacks cleanly.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-10-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-236",
                moduleId = modId,
                orderIndex = 4,
                title = "Safe Call Operator (?.)",
                shortDescription = "Navigate optional object graphs concisely without nested `if (x != null)` pyramids using Kotlin's safe call operator `?.` and safe indexing.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Trace `receiver?.member` evaluation: calls `member` if non-null, or short-circuits cleanly to `null`.",
                    "Chain multi-hop navigation (`user?.company?.address?.postalCode`) where any `null` hop aborts downstream calls cleanly.",
                    "Know how safe calls interact with assignment (`user?.nickname = \"Ada\"` runs RHS only if non-null!) and nullable collections (`list?.getOrNull(0)`).",
                ),
                introduction = """
                    Deeply nested null checks (`if (order != null) { if (order.customer != null) { ... } }`) turn simple property reads into illegible pyramids of doom.
                    
                    Kotlin's **safe call operator (`?.`)** short-circuits cleanly: if the left side is non-null, evaluate the call; if the left side is `null`, skip the call (and its arguments!) and produce `null`.
                """,
                theory = """
                    **Safe Call Semantics & Return Type Propagation**
                    • If `a: Person?` and `a.age: Int`, then `a?.age` has type **`Int?`**! Once `?.` enters a chain, the entire chain result is nullable (`T?`) until unwrapped (e.g., via `?:`).
                    • **Short-Circuiting Arguments**: In `logger?.log(expensiveMessage())`, if `logger == null`, `expensiveMessage()` is **not** evaluated at all!
                    • **Safe Call on Assignment LHS**: `draft?.title = fetchTitle()` skips evaluating `fetchTitle()` when `draft == null`.
                """,
                definitions = listOf(
                    "Safe Call Operator (`?.`)" to "Null-guarded member access evaluating the call iff the receiver is non-null, returning `null` otherwise.",
                    "Short-Circuit Propagation" to "Guarantee that neither downstream chain segments nor call arguments execute once a `?.` encounters `null`.",
                ),
                syntax = """
                    val city: String? = customer?.shippingAddress?.city?.uppercase()
                    cache?.clear()
                """,
                syntaxSymbols = listOf(
                    "obj?.prop" to "Reads `prop` if `obj != null`, else evaluates to `null`.",
                    "chain?.a?.b?.c" to "Aborts at the earliest `null` link and propagates `null`.",
                ),
                codeTitle = "Multi-Hop Safe Chaining & Assignment Guard",
                filePath = "src/main/kotlin/level10/m04/SafeCallOperatorDemo.kt",
                projectSetupNotes = "Pure Kotlin file illustrating chained `?.` calls and argument short-circuiting.",
                sourceCode = """
                    package level10.m04

                    data class PostalAddress(val city: String, val zip: String?)
                    data class Employer(val name: String, val hq: PostalAddress?)
                    data class Candidate(var nickname: String?, val employer: Employer?)

                    fun computeSlowLabel(): String {
                        println("  [computed expensive label]")
                        return "Senior Engineer"
                    }

                    fun main() {
                        val c1 = Candidate(null, Employer("JetBrains", PostalAddress("Amsterdam", "1017")))
                        val c2 = Candidate(null, Employer("Startup", null))
                        val c3: Candidate? = null

                        println("c1 zip upper: ${'$'}{c1.employer?.hq?.zip?.uppercase()}")
                        println("c2 zip upper: ${'$'}{c2.employer?.hq?.zip?.uppercase()}")

                        // Short-circuits RHS on null receiver!
                        c3?.nickname = computeSlowLabel()
                        println("c3 skipped expensive RHS cleanly; c3=${'$'}c3")
                    }
                """,
                lineByLine = listOf(
                    "Navigate 3 optional layers (`employer?.hq?.zip?.uppercase()`) in one readable line.",
                    "Observe `c2` stops cleanly at `hq == null` without throwing NPE.",
                    "Call `c3?.nickname = computeSlowLabel()` on a `null` `c3` and confirm `[computed expensive label]` does NOT print!",
                ),
                expectedOutput = """
                    c1 zip upper: 1017
                    c2 zip upper: null
                    c3 skipped expensive RHS cleanly; c3=null
                """,
                androidExample = """
                    // Safe Fragment / Binding / Intent extras access without nested null ifs
                    val deepLinkId = intent?.data?.getQueryParameter("lessonId")?.trim()
                """,
                realWorldUseCase = "Traversing sparse JSON response graphs, optional UI state sub-models, and Android `Intent` / `Bundle` extras.",
                commonMistakes = listOf(
                    "Forgetting that `?.` returns a nullable type (`a?.b?.c.length` fails to compile—`c` needs `?.length` too!).",
                    "Misunderstanding chained `?.`: assuming `val x: Int = obj?.list?.size` compiles without `?: 0` at the end.",
                ),
                debuggingGuide = listOf(
                    "Compiler says `Only safe (?.) or non-null asserted (!!.) calls are allowed on a nullable receiver of type String?`? An earlier `?.` made the expression nullable, so continue with `?.` or unwrap with `?:`.",
                ),
                exerciseTitle = "Safe Nested Reader",
                exercisePrompt = "Given `data class Box(val label: String?)` and `val b: Box?`, return trimmed lowercase label length or `null` cleanly using `?.`.",
                exerciseStarterCode = """
                    data class Box(val label: String?)
                    fun trimmedLength(box: Box?): Int? = TODO()
                """,
                exerciseHint = "Chain `box?.label?.trim()?.length`.",
                exerciseSolution = """
                    data class Box(val label: String?)
                    fun trimmedLength(box: Box?): Int? = box?.label?.trim()?.length

                    fun main() {
                        println(trimmedLength(Box("  Hi  ")))
                        println(trimmedLength(Box(null)))
                        println(trimmedLength(null))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`?.` evaluates a property or method only when the receiver is non-null, yielding `null` otherwise.",
                    "Once any step uses `?.`, the entire chained expression is nullable.",
                    "Method arguments and assignment RHS expressions are short-circuited when the receiver is `null`.",
                ),
                references = listOf(
                    "Kotlin Docs: Safe Calls (?.)",
                ),
                topics = listOf(
                    "Chained Safe Calls" to "Replacing nested null ifs with concise `a?.b?.c`.",
                    "Short-Circuit Evaluation" to "Skipping arguments and RHS assignments on `null` receivers.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val s: String? = null; val len = s?.trim()?.length`, what is `len` and its type?",
                        options = listOf("0 (Int)", "null (Int?)", "Throws NPE", "null (String?)"),
                        correctIndices = setOf(1),
                        explanation = "Safe call on `null` yields `null` with static type `Int?`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `val obj: MutableObj? = null; obj?.name = computeName()`, `computeName()` still executes before being discarded.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Safe assignment checks `obj != null` first and short-circuits `computeName()` when `obj` is `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which line compiles cleanly without an Elvis fallback?",
                        options = listOf(
                            "val n: Int = user?.name?.length",
                            "val n: Int? = user?.name?.length",
                            "val n: Int = user?.name.length",
                            "val n = user?.name.length",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Chaining `?.` yields `Int?`, so `val n: Int?` compiles cleanly (or unwrap to `Int` with `?: 0`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all valid Kotlin safe-call usages:",
                        options = listOf(
                            "order?.customer?.email",
                            "callback?.invoke(result)",
                            "items?.firstOrNull()?.uppercase()",
                            "nullableInt?. == 5",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`?.` guards member calls/properties; `nullableInt == 5` compares directly without `?.`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `user?.profile?.avatarUrl` contain `?.` after `user` AND after `profile`, yet skip `?.` after `avatarUrl` if calling `.let` vs reading directly?",
                        options = listOf(
                            "`avatarUrl` itself needs `?.` if we invoke `.uppercase()` on it, because `avatarUrl` may also be `null`",
                            "`?.` is only allowed twice per line",
                            "`avatarUrl` automatically becomes non-null after two `?.`",
                            "Final property access never allows `?.`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Every nullable step in a chain requires `?.` before accessing its members.",
                    ),
                ),
                previousLessonId = "kt-lesson-235",
                nextLessonId = "kt-lesson-237",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 4,
            title = "Safe Call Operator (?.)",
            description = "Replace nested null checks with concise short-circuiting safe call chains.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-10-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-237",
                moduleId = modId,
                orderIndex = 5,
                title = "Elvis Operator (?:)",
                shortDescription = "Unwrap `T?` into guaranteed non-null `T` with defaults, early `return`, or `throw`, and build Practical Program 4: Product Price Validation.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Convert `T?` cleanly into non-null `T` using `expr ?: fallbackValue`.",
                    "Leverage `Nothing`-typed control flow on the right side of Elvis (`?: return`, `?: throw IllegalArgumentException(...)`) for clean flat guard clauses.",
                    "Trace Elvis precedence traps (`a + b ?: 0` parses as `a + (b ?: 0)` unless parenthesized!).",
                    "Build Practical Program 4: Product Price Validation validating prices, discounts, and currency codes cleanly.",
                ),
                introduction = """
                    The **Elvis operator (`?:`)**—named because tilting your head left makes `?:` look like Elvis Presley's hair—turns a nullable expression `T?` back into a guaranteed non-null `T`: evaluate the left side; if non-null, keep it; otherwise evaluate the right side.
                    
                    Because `return` and `throw` have type **`Nothing`** in Kotlin, you can write `val user = currentUser ?: return` on the right side of `?:`, giving you flat, readable early-exit validation with zero nested `if` blocks!
                """,
                theory = """
                    **Why `expr ?: return` and `expr ?: throw` Type-Check**
                    `Elvis` computes the least upper bound of LHS (`T?` stripped of null = `T`) and RHS. Since `return` and `throw` return `Nothing` (subtype of every `T`), `unify(T, Nothing) = T`! So `val price: Long = rawPrice ?: throw IllegalArgumentException()` narrows `rawPrice` from `Long?` to `Long` directly!

                    **Elvis Precedence Gotcha**
                    `?:` has *lower* precedence than arithmetic `+`/`-` and *higher* precedence than comparison `==`/`<` (or infix):
                    • `val total = base + discount ?: 0` parses as `base + (discount ?: 0)`—often what you meant, OR if `base` was nullable `(base ?: 0) + (discount ?: 0)` is required! Always parenthesize arithmetic around `?:` when ambiguous.
                """,
                definitions = listOf(
                    "Elvis Operator (`?:`)" to "Lazy null-coalescing operator returning LHS if non-null, otherwise evaluating RHS (fallback value, `return`, or `throw`).",
                    "Early-Exit Guard" to "Combining `?: return` or `?: throw` to validate nullables flatly at the top of a function.",
                ),
                syntax = """
                    val displayName = nickname?.takeIf { it.isNotBlank() } ?: "Anonymous"
                    val parsed = input.toIntOrNull() ?: return Result.failure(InvalidNumber)
                """,
                syntaxSymbols = listOf(
                    "lhs ?: fallback" to "Lazy fallback evaluated strictly when `lhs == null`.",
                    "lhs ?: return" to "Early return narrowing `lhs` to non-null for all lines below.",
                    "lhs ?: error(\"...\")" to "Throws `IllegalStateException` cleanly while narrowing `lhs`.",
                ),
                codeTitle = "Practical Program 4 — Product Price Validation",
                filePath = "src/main/kotlin/level10/m05/ProductPriceValidationProgram.kt",
                projectSetupNotes = "Practical Program 4: uses `?.`, `takeIf`, and `?:` fallbacks & early returns to validate catalog pricing safely.",
                sourceCode = """
                    package level10.m05

                    data class RawProductInput(
                        val sku: String?,
                        val basePriceInput: String?,
                        val discountPercent: Int?,
                        val currency: String?,
                    )

                    data class ValidatedProductPrice(
                        val sku: String,
                        val finalPriceCents: Long,
                        val currency: String,
                    )

                    fun validateProductPrice(raw: RawProductInput): ValidatedProductPrice? {
                        val sku = raw.sku?.trim()?.takeIf { it.isNotEmpty() } ?: return null
                        val parsedDollars = raw.basePriceInput?.trim()?.toDoubleOrNull() ?: return null
                        if (parsedDollars <= 0.0) return null

                        val baseCents = kotlin.math.round(parsedDollars * 100.0).toLong()
                        val safeDiscount = (raw.discountPercent ?: 0).coerceIn(0, 90)
                        val finalCents = (baseCents * (100 - safeDiscount)) / 100L
                        val currency = raw.currency?.trim()?.uppercase()?.takeIf { it.length == 3 } ?: "USD"

                        return ValidatedProductPrice(sku, finalCents, currency)
                    }

                    fun main() {
                        val validDefault = RawProductInput("KB-10", " 49.99 ", discountPercent = null, currency = null)
                        val validDiscount = RawProductInput("MS-22", "100.00", discountPercent = 20, currency = "eur")
                        val invalidNegative = RawProductInput("BAD-1", "-15.00", 10, "USD")
                        val missingSku = RawProductInput("   ", "25.00", 0, "USD")

                        println("1. Default fallback : ${'$'}{validateProductPrice(validDefault)}")
                        println("2. Valid 20% off    : ${'$'}{validateProductPrice(validDiscount)}")
                        println("3. Negative rejected: ${'$'}{validateProductPrice(invalidNegative)}")
                        println("4. Blank SKU        : ${'$'}{validateProductPrice(missingSku)}")
                    }
                """,
                lineByLine = listOf(
                    "Trim and reject blank `sku` cleanly with `takeIf { it.isNotEmpty() } ?: return null`—below line 1, `sku` is guaranteed non-null!",
                    "Parse `basePriceInput` safely with `toDoubleOrNull() ?: return null` and reject `<= 0.0`.",
                    "Default nullable `discountPercent` via `(raw.discountPercent ?: 0)` clamped to `[0, 90]`.",
                    "Default invalid or missing currency cleanly to `\"USD\"` via `?: \"USD\"`.",
                ),
                expectedOutput = """
                    1. Default fallback : ValidatedProductPrice(sku=KB-10, finalPriceCents=4999, currency=USD)
                    2. Valid 20% off    : ValidatedProductPrice(sku=MS-22, finalPriceCents=8000, currency=EUR)
                    3. Negative rejected: null
                    4. Blank SKU        : null
                """,
                androidExample = """
                    // Flat ViewModel intent guard without nesting ifs
                    val activeLesson = currentState.lesson ?: return
                """,
                realWorldUseCase = "Practical Program 4 models checkout price sanitizers, REST payload validators, and flat guard-clause functions throughout production Android ViewModels.",
                commonMistakes = listOf(
                    "Writing `if (sku != null && sku.isNotBlank()) ... else ...` nested 4 levels deep instead of flat `val cleanSku = sku?.takeIf { it.isNotBlank() } ?: return null` guards.",
                    "Omitting parentheses around `val total = (tax ?: 0) + subtotal` when the LHS of `+` is nullable.",
                ),
                debuggingGuide = listOf(
                    "Confusing compiler error on `a + b ?: 0`? Add parentheses `(a ?: 0) + (b ?: 0)` to make intent crystal clear.",
                ),
                exerciseTitle = "Elvis Guard Refactor",
                exercisePrompt = "Flatten nested null checks in `fun formatTag(tag: String?): String` using `takeIf` and `?: \"untagged\"` cleanly in one expression.",
                exerciseStarterCode = """
                    fun formatTag(tag: String?): String {
                        if (tag != null) {
                            val trimmed = tag.trim()
                            if (trimmed.isNotEmpty()) return "#${'$'}{trimmed.lowercase()}"
                        }
                        return "untagged"
                    }
                """,
                exerciseHint = "Chain `tag?.trim()?.takeIf { it.isNotEmpty() }?.let { \"#${'$'}{it.lowercase()}\" } ?: \"untagged\"`.",
                exerciseSolution = """
                    fun formatTag(tag: String?): String =
                        tag?.trim()?.takeIf { it.isNotEmpty() }?.let { "#${'$'}{it.lowercase()}" } ?: "untagged"

                    fun main() {
                        println(formatTag("  Kotlin "))
                        println(formatTag("   "))
                        println(formatTag(null))
                    }
                """,
                miniProject = "Practical Program 4 (Product Price Validation): Return a sealed `PriceValidationResult` (`Valid(...)` or `Invalid(reason: String)`) explaining *why* validation failed instead of plain `null`.",
                summary = listOf(
                    "Elvis (`?:`) unwraps `T?` into `T` lazily when the left side is `null`.",
                    "`?: return` and `?: throw` leverage `Nothing` to narrow nullables to non-null for the rest of the scope.",
                    "Parenthesize arithmetic expressions combined with `?:` for clarity.",
                ),
                references = listOf(
                    "Kotlin Docs: Elvis Operator (?:)",
                ),
                topics = listOf(
                    "Lazy Fallback & Control Flow" to "Using `?: fallback`, `?: return`, and `?: throw`.",
                    "Precedence & takeIf" to "Pairing `takeIf` + `?:` cleanly.",
                    "Practical Program 4" to "Building `ProductPriceValidationProgram` with flat null guards.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `val id = rawId ?: return`, what is the static type of `id` on all subsequent lines?",
                        options = listOf("String?", "String (non-null)", "Nothing", "Unit"),
                        correctIndices = setOf(1),
                        explanation = "Because `return` has type `Nothing`, the compiler proves `id` cannot be `null` after this guard line.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `a ?: expensiveFallback()`, `expensiveFallback()` always executes eagerly even when `a` is non-null.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Elvis short-circuits and evaluates its right-hand side ONLY if the left-hand side is `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val name: String? = \"   \"`, what does `name?.trim()?.takeIf { it.isNotEmpty() } ?: \"Guest\"` return?",
                        options = listOf("\"   \"", "\"\"", "\"Guest\"", "null"),
                        correctIndices = setOf(2),
                        explanation = "`trim()` gives `\"\"`, `takeIf { it.isNotEmpty() }` returns `null`, and `?:` produces `\"Guest\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which expressions are legal on the right-hand side of `?:`?",
                        options = listOf(
                            "A default value of matching type (`\"N/A\"`)",
                            "`return` / `return null`",
                            "`throw IllegalStateException(\"Missing\")`",
                            "`continue` / `break` inside a loop",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "Value fallbacks AND all `Nothing`-returning jumps (`return`, `throw`, `break`, `continue`) work seamlessly on the right side of `?:`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `val c = (a ?: 0) + (b ?: 0)` safer than `val c = a ?: 0 + b` when `a: Int?` and `b: Int`?",
                        options = listOf(
                            "`+` binds tighter than `?:`, so `a ?: 0 + b` parses as `a ?: (0 + b)` rather than adding `a + b` when `a != null`!",
                            "`0 + b` fails to compile",
                            "`?:` only accepts variables, not arithmetic",
                            "Parentheses double performance",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Arithmetic `+` has higher precedence than `?:`, so omit parentheses and `a ?: 0 + b` silently skips adding `b` when `a` is non-null!",
                    ),
                ),
                previousLessonId = "kt-lesson-236",
                nextLessonId = "kt-lesson-238",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 5,
            title = "Elvis Operator (?:)",
            description = "Unwrap nullables with lazy defaults and Nothing guards in Practical Program 4: Product Price Validation.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-10-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-238",
                moduleId = modId,
                orderIndex = 6,
                title = "Not-Null Assertion (!!)",
                shortDescription = "Understand how `!!` re-introduces runtime `NullPointerException`, why chaining `!!` is an anti-pattern, and replace `!!` with `requireNotNull`/`checkNotNull` or safe unwraps.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Explain what `x!!` actually compiles to (throwing `NullPointerException` with generic stack trace if `x == null`).",
                    "Understand why excessive `!!` destroys Kotlin's compile-time null-safety guarantees.",
                    "Replace `!!` cleanly with `?.` + `?:`, smart casts, `checkNotNull(x) { \"Clear diagnostic\" }`, or `requireNotNull`.",
                ),
                introduction = """
                    Kotlin provides the double-bang operator (`!!`) as an explicit escape hatch: *"Compiler, disable your null-safety check here—and crash with `NullPointerException` if I'm wrong."*
                    
                    Too often, learners click IDE auto-fix `Add non-null asserted (!!)` without realizing that every `!!` brings back the exact runtime crash Kotlin was invented to prevent. Worse yet, chained `a!!.b!!.c!!` hides *which* step was actually `null` in crash logs!
                """,
                theory = """
                    **Why Excessive `!!` Is Dangerous in Production**
                    1. **Breaks Static Guarantees**: A refactoring six months later may change a helper to return `null` under a rare network timeout; `?.` / `?:` forces you to handle it at compile time, while `!!` silently compiles and crashes on users' devices!
                    2. **Poor Diagnostics**: Even with Kotlin's improved NPE messages (`Cannot invoke ... because ... is null`), `requireNotNull(user) { "User must be signed in before checkout for ${'$'}orderId" }` gives domain context in Crashlytics logs, whereas `!!` does not.
                    3. **Concurrency Illusion**: Checking `if (varProp != null) varProp!!.run()` still crashes if another thread writes `null` to `varProp` between the check and `!!`! Read into a local `val local = varProp ?: return` instead.
                """,
                definitions = listOf(
                    "Not-Null Assertion (`!!`)" to "Postfix operator asserting a nullable expression is non-null at runtime and throwing `NullPointerException` otherwise.",
                    "requireNotNull / checkNotNull" to "Stdlib contract functions throwing descriptive `IllegalArgumentException` / `IllegalStateException` and smart-casting the variable to non-null.",
                ),
                syntax = """
                    // Dangerous anti-pattern:
                    // val name = intent.getStringExtra("USER")!!

                    // Idiomatic safe alternatives:
                    val safeName = intent.getStringExtra("USER") ?: "Guest"
                    val required = requireNotNull(intent.getStringExtra("USER")) {
                        "Missing mandatory USER extra"
                    }
                """,
                syntaxSymbols = listOf(
                    "expr!!" to "Throws `NullPointerException` if `expr == null`; avoid in production UI/business logic.",
                    "requireNotNull(x) { msg }" to "Throws `IllegalArgumentException(msg)` on null argument + Kotlin contract smart-casts `x`.",
                    "checkNotNull(x) { msg }" to "Throws `IllegalStateException(msg)` on null state + smart-casts `x`.",
                ),
                codeTitle = "Replacing !! Anti-Patterns With Descriptive Contracts & Safe Unwraps",
                filePath = "src/main/kotlin/level10/m06/AvoidNotNullAssertion.kt",
                projectSetupNotes = "Pure Kotlin comparison contrasting `!!` vs `checkNotNull` and safe Elvis handling.",
                sourceCode = """
                    package level10.m06

                    data class Session(val userId: String, val role: String?)

                    fun formatHeaderSafe(session: Session?): String {
                        val active = session ?: return "Not signed in"
                        val roleLabel = active.role?.uppercase() ?: "MEMBER"
                        return "User ${'$'}{active.userId} [${'$'}roleLabel]"
                    }

                    fun submitOrderStrictly(session: Session?): String {
                        val valid = checkNotNull(session) {
                            "Order submission requires an initialized Session state"
                        }
                        // `valid` is statically smart-cast to non-null Session!
                        return "Order submitted by ${'$'}{valid.userId}"
                    }

                    fun main() {
                        println(formatHeaderSafe(null))
                        println(formatHeaderSafe(Session("u-42", null)))
                        println(submitOrderStrictly(Session("u-42", "admin")))

                        val broken: String? = null
                        val outcome = runCatching { broken!!.length }.exceptionOrNull()
                        println("Using !! on null threw: ${'$'}{outcome?.javaClass?.simpleName}")
                    }
                """,
                lineByLine = listOf(
                    "Handle optional UI state cleanly with `?: return` and `?.uppercase() ?: \"MEMBER\"`—zero `!!`.",
                    "When an impossible `null` truly indicates a programming bug, use `checkNotNull(session) { ... }` for clear state exception diagnostics + automatic smart cast.",
                    "Demonstrate that `broken!!.length` explodes with `NullPointerException` at runtime.",
                ),
                expectedOutput = """
                    Not signed in
                    User u-42 [MEMBER]
                    Order submitted by u-42
                    Using !! on null threw: NullPointerException
                """,
                androidExample = """
                    // Prefer requireArguments().getString(...) ?: error("...") or Navigation Compose type-safe args over `!!`!
                """,
                realWorldUseCase = "Production Android codebases treat `!!` as a lint smell (`detekt` / `ktlint` warning)—replacing `!!` with `?:`, `requireNotNull`, or unit-test-only assertions cuts NPE crash rates close to zero.",
                commonMistakes = listOf(
                    "Clicking Android Studio's quick-fix `Add !!` just to silence a compiler error.",
                    "Writing `if (currentUser != null) currentUser!!.id` on a mutable `var currentUser`—copy `val user = currentUser ?: return` instead!",
                ),
                debuggingGuide = listOf(
                    "`NullPointerException` pointing to a line with `a!!.b!!.c`? Split and replace `!!` with `requireNotNull` or `?.`/`?:` so you know what was missing and handle it safely.",
                ),
                exerciseTitle = "Eliminate Every !! Safely",
                exercisePrompt = "Refactor `fun greetUpper(first: String?, last: String?): String = first!!.trim().uppercase() + \" \" + last!!.trim().uppercase()` with zero `!!`, returning `\"GUEST\"` if `first` is null or blank and omitting `last` if absent.",
                exerciseStarterCode = """
                    fun greetUpper(first: String?, last: String?): String {
                        // TODO: remove !! and handle null/blank gracefully
                        return ""
                    }
                """,
                exerciseHint = "Extract `val f = first?.trim()?.takeIf { it.isNotEmpty() }?.uppercase() ?: return \"GUEST\"`, then append optional `last`.",
                exerciseSolution = """
                    fun greetUpper(first: String?, last: String?): String {
                        val f = first?.trim()?.takeIf { it.isNotEmpty() }?.uppercase() ?: return "GUEST"
                        val l = last?.trim()?.takeIf { it.isNotEmpty() }?.uppercase()
                        return if (l != null) "${'$'}f ${'$'}l" else f
                    }

                    fun main() {
                        println(greetUpper(" ada ", "lovelace"))
                        println(greetUpper("ada", null))
                        println(greetUpper(null, "smith"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`!!` forces a runtime `NullPointerException` on `null`, defeating Kotlin's compile-time null safety.",
                    "Prefer `?.` + `?:`, `let`, or local `val` snapshot over `!!` in production logic.",
                    "If a `null` genuinely means a broken developer invariant, use `requireNotNull` / `checkNotNull` with a clear message (and reserve `!!` mostly for test assertions if ever).",
                ),
                references = listOf(
                    "Kotlin Docs: The !! Operator & Effective Kotlin Item on Avoiding !!",
                ),
                topics = listOf(
                    "Why !! Causes Production NPEs" to "Loss of compile-time tracking and opaque crash traces.",
                    "Better Replacements" to "`?:`, `requireNotNull`, `checkNotNull`, and local immutable captures.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens when `value!!` executes at runtime and `value` is `null`?",
                        options = listOf(
                            "Returns empty string / 0 default",
                            "Throws NullPointerException",
                            "Skips the rest of the function quietly",
                            "Converts `null` to `Unit`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`!!` immediately throws `NullPointerException` if its operand is `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which refactor safely fixes `if (mutableVar != null) mutableVar!!.length` in multi-threaded or Compose code?",
                        options = listOf(
                            "`val len = mutableVar?.length ?: 0`",
                            "`(mutableVar!!)!!.length`",
                            "`mutableVar.let { it!!.length }`",
                            "Wrapping in `try { ... } catch (e: Exception)`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Reading `mutableVar` once via `?.` (or capturing into local `val`) prevents a race condition between the check and dereference.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `checkNotNull(session) { \"Missing session\" }` both gives a clear error message AND smart-casts `session` to non-null afterward.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin stdlib contracts on `checkNotNull`/`requireNotNull` guarantee non-nullity after the call returns.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Why do production Kotlin style guides flag `!!` in code reviews?",
                        options = listOf(
                            "Future changes returning `null` compile silently and crash at runtime instead of failing compilation",
                            "Chained `a!!.b!!.c` obscures failure diagnostics",
                            "`!!` adds 10x CPU overhead",
                            "Clearer alternatives (`?.`, `?:`, `requireNotNull`) handle or document failure intentionally",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`!!` is essentially free at CPU level when non-null, yet dangerous for maintainability and crash resilience.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What exception type does `requireNotNull(arg) { \"arg missing\" }` throw when `arg == null`?",
                        options = listOf(
                            "NullPointerException",
                            "IllegalArgumentException",
                            "ClassCastException",
                            "ArithmeticException",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`requireNotNull` throws `IllegalArgumentException`; `checkNotNull` throws `IllegalStateException`.",
                    ),
                ),
                previousLessonId = "kt-lesson-237",
                nextLessonId = "kt-lesson-239",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 6,
            title = "Not-Null Assertion (!!)",
            description = "Understand why excessive !! re-introduces production NPEs and adopt safe Elvis and contract replacements.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-10-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-239",
                moduleId = modId,
                orderIndex = 7,
                title = "Safe Casting (as?)",
                shortDescription = "Contrast unsafe `as` casting (`ClassCastException`) against null-returning safe cast `as?` combined with `?:` and nullable targets.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Contrast unsafe cast `x as Target` (throws `ClassCastException` on mismatch) with safe cast `x as? Target` (returns `null` on mismatch).",
                    "Understand subtle `as String` vs `as String?` behavior when `x` is `null`.",
                    "Combine `as?` cleanly with `?:` when parsing untyped payloads (`Map<String, Any?>`).",
                ),
                introduction = """
                    Whenever receiving an untyped `Any?`—from a JSON map, `Bundle`, reflection helper, or legacy Java callback—forcing `value as Int` crashes with `ClassCastException` if a `String` arrives instead.
                    
                    Kotlin's **safe cast operator (`as?`)** returns the cast value if compatible, or `null` if either the value is `null` or of an incompatible runtime type!
                """,
                theory = """
                    **Comparing All Cast Forms**
                    Suppose `val raw: Any?`:
                    • `raw as String` -> throws **`NullPointerException`** (or `TypeCastException`) if `raw == null`, and **`ClassCastException`** if `raw = 42`!
                    • `raw as String?` -> returns `null` if `raw == null`, STILL throws `ClassCastException` if `raw = 42`!
                    • `raw as? String` -> returns `null` cleanly for **both** `null` AND `42`!

                    **Safe Numeric Trap**
                    Be careful: `val d: Double? = (42 as Int) as? Double` returns **`null`**! `as?` checks *inheritance/subtype*, NOT numeric value conversion (`Int` is not a `Double`; use `(raw as? Number)?.toDouble()` to convert across numbers safely!).
                """,
                definitions = listOf(
                    "Unsafe Cast (`as`)" to "Runtime type cast throwing `ClassCastException` (or `NullPointerException` if non-null target receives `null`).",
                    "Safe Cast (`as?`)" to "Runtime cast evaluating to `Target?`: returns cast reference if compatible, or `null` on type mismatch or `null` input.",
                ),
                syntax = """
                    val payload: Any? = map["timeoutMs"]
                    val timeout: Int = (payload as? Int) ?: 5_000
                    val flexibleNum: Double? = (payload as? Number)?.toDouble()
                """,
                syntaxSymbols = listOf(
                    "x as? T" to "Evaluates to `T?` without throwing `ClassCastException`.",
                    "x as? T ?: default" to "Safe cast unwrapped cleanly into a non-null fallback.",
                ),
                codeTitle = "Extracting Typed Settings From Dynamic Map<String, Any?>",
                filePath = "src/main/kotlin/level10/m07/SafeCastingDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing `as?` on heterogeneous payloads plus numeric `Number` bridging.",
                sourceCode = """
                    package level10.m07

                    fun readConfigInt(rawConfig: Map<String, Any?>, key: String, default: Int): Int {
                        val value = rawConfig[key]
                        return (value as? Number)?.toInt() ?: default
                    }

                    fun main() {
                        val dynamicJsonLike: Map<String, Any?> = mapOf(
                            "retries" to 3,
                            "timeoutSec" to 12.5,
                            "badRetries" to "three",
                            "nullableKey" to null
                        )

                        println("retries     : ${'$'}{readConfigInt(dynamicJsonLike, "retries", 1)}")
                        println("timeoutSec  : ${'$'}{readConfigInt(dynamicJsonLike, "timeoutSec", 30)}")
                        println("badRetries  : ${'$'}{readConfigInt(dynamicJsonLike, "badRetries", 5)}")
                        println("nullableKey : ${'$'}{readConfigInt(dynamicJsonLike, "nullableKey", 10)}")

                        // Watch out: (42 as? Double) is null because Int does not extend Double!
                        val fortyTwo: Any = 42
                        println("42 as? Double = ${'$'}{fortyTwo as? Double}, via Number = ${'$'}{(fortyTwo as? Number)?.toDouble()}")
                    }
                """,
                lineByLine = listOf(
                    "Extract `rawConfig[key]` as `Any?`.",
                    "Use `(value as? Number)?.toInt() ?: default` so `Int`, `Double`, and `Long` convert cleanly while `\"three\"` and `null` safely return `default`.",
                    "Demonstrate `(42 as? Double) == null` vs `(42 as? Number)?.toDouble() == 42.0`.",
                ),
                expectedOutput = """
                    retries     : 3
                    timeoutSec  : 12
                    badRetries  : 5
                    nullableKey : 10
                    42 as? Double = null, via Number = 42.0
                """,
                androidExample = """
                    // Safe Activity / ViewModel / SavedStateHandle casting
                    val hostActivity = context as? MainActivity
                """,
                realWorldUseCase = "Parsing untyped Firebase `Map<String, Any?>` documents safely where integers might arrive as `Long` or `Double` instead of crashing on `as Int`!",
                commonMistakes = listOf(
                    "Writing `snapshot[\"count\"] as Int` on Firestore/JSON data where `Number` arrived as `Long` -> crashes with `ClassCastException: Long cannot be cast to Integer`!",
                    "Forgetting type erasure on generics (`list as? List<String>` produces an unchecked cast warning—checking elements or reified types is safer!).",
                ),
                debuggingGuide = listOf(
                    "`ClassCastException` on an `as` line? Replace `as` with `as?` + `?:`, and for JSON/Firestore numbers cast `as? Number` before `.toInt()` / `.toLong()`.",
                ),
                exerciseTitle = "Safe String Extractor",
                exercisePrompt = "Write `extractNonBlankString(value: Any?): String?` using `as? String` and `takeIf { it.isNotBlank() }`.",
                exerciseStarterCode = """
                    fun extractNonBlankString(value: Any?): String? = TODO()
                """,
                exerciseHint = "Return `(value as? String)?.trim()?.takeIf { it.isNotEmpty() }`.",
                exerciseSolution = """
                    fun extractNonBlankString(value: Any?): String? =
                        (value as? String)?.trim()?.takeIf { it.isNotEmpty() }

                    fun main() {
                        println(extractNonBlankString("  hello "))
                        println(extractNonBlankString("   "))
                        println(extractNonBlankString(123))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`as?` returns `null` cleanly instead of throwing `ClassCastException` when types mismatch.",
                    "Combine `(x as? Target) ?: fallback` to unwrap unknown payloads safely.",
                    "`as?` checks inheritance, not value conversion—cast `(x as? Number)?.toDouble()` for JSON/Firestore numbers.",
                ),
                references = listOf(
                    "Kotlin Docs: Type Checks and Casts (is, !is, as, as?)",
                ),
                topics = listOf(
                    "Unsafe `as` vs Safe `as?`" to "Preventing `ClassCastException` and `NullPointerException`.",
                    "Type Erasure & Numeric Casts" to "Why `42 as? Double` is `null` and how `Number` solves it.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `val x: Any = 42; println(x as? String)` print?",
                        options = listOf("\"42\"", "null", "Throws ClassCastException", "0"),
                        correctIndices = setOf(1),
                        explanation = "`42` is not a `String`, so safe cast `as?` returns `null` without throwing.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `(42 as Any) as? Double` evaluate to in Kotlin?",
                        options = listOf("42.0", "null", "42", "Throws ClassCastException"),
                        correctIndices = setOf(1),
                        explanation = "`as?` performs subtype checks, not number conversion; `Int` is not a `Double`, so it returns `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `(null as Any?) as String` throw at runtime?",
                        options = listOf(
                            "Returns null",
                            "Throws NullPointerException (nullable cast `as String?` returns null; non-null `as String` fails on null!)",
                            "Returns \"null\"",
                            "Compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`null` cannot inhabit non-nullable `String`, so `null as String` throws NPE.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: When parsing Firestore/JSON `Map<String, Any?>`, `(map[\"count\"] as? Number)?.toInt()` handles `Long`, `Int`, and `Double` safely.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `Int`, `Long`, `Float`, and `Double` all extend `kotlin.Number`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why should `raw as? List<String>` be treated cautiously in Kotlin/JVM?",
                        options = listOf(
                            "Due to JVM type erasure, `as? List<String>` checks `is List<*>`, not whether every element inside is actually a `String`!",
                            "`as?` doesn't support Lists",
                            "`List<String>` converts elements to Int automatically",
                            "It sorts the list",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Generic type arguments are erased at runtime on JVM; check `(raw as? List<*>)?.filterIsInstance<String>()` to be truly type-safe.",
                    ),
                ),
                previousLessonId = "kt-lesson-238",
                nextLessonId = "kt-lesson-240",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 7,
            title = "Safe Casting (as?)",
            description = "Replace brittle as casts with null-safe as? and Number extraction patterns.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-10-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-240",
                moduleId = modId,
                orderIndex = 8,
                title = "Type Checking with is",
                shortDescription = "Perform runtime type inspection with `is` and `!is`, negated guard clauses, and star-projected generic type checks (`is List<*>`).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Check runtime types cleanly using `is` and `!is`.",
                    "Distinguish `x is String` (false on `null`!), `x is String?` (true on `null`!), and `x is Any` (acts as non-null + type check).",
                    "Handle JVM generic erasure cleanly using star projections (`is Map<*, *>`, `is List<*>`).",
                ),
                introduction = """
                    Before accessing subtype members in a `when` branch or heterogeneous event handler, you verify an object's runtime type with **`is`** (or negated **`!is`**).
                    
                    Better yet, Kotlin couples `is` directly with its flow-sensitive compiler: verifying `if (x !is String) return` doesn't just check the type—it proves `x` is a **non-null `String`** on every line below!
                """,
                theory = """
                    **Null Interaction With `is`**
                    • `null is String` -> **`false`**!
                    • `null is Any` -> **`false`**!
                    • `null is String?` -> **`true`**!
                    That's why `if (obj is SomeType)` simultaneously proves `obj != null` AND `obj` is an instance of `SomeType`.

                    **Type Erasure & Star Projections (`*`)**
                    At runtime on JVM, `List<String>` and `List<Int>` share the exact same raw `List` class. Writing `if (x is List<String>)` fails to compile (`Cannot check for instance of erased type`). Check container shape with `if (x is List<*>)` first, then inspect or filter elements (`x.filterIsInstance<String>()`).
                """,
                definitions = listOf(
                    "`is` / `!is`" to "Runtime `instanceof`-equivalent operators integrated with Kotlin's flow-sensitive smart-cast analyzer.",
                    "Star Projection Check (`is List<*>`)" to "Legal runtime check verifying container type without asserting erased element type arguments.",
                ),
                syntax = """
                    if (payload !is String) return
                    println(payload.uppercase()) // `payload` is guaranteed non-null String!

                    if (container is List<*>) {
                        val strings = container.filterIsInstance<String>()
                    }
                """,
                syntaxSymbols = listOf(
                    "x is Type" to "Returns `true` iff `x` is non-null and an instance of `Type`.",
                    "x !is Type" to "Negated type check ideal for flat early-exit guards.",
                    "is List<*>" to "Star-projected check required on erased generic containers.",
                ),
                codeTitle = "Star-Projected Type Guards & Event Routing",
                filePath = "src/main/kotlin/level10/m08/TypeCheckingIsDemo.kt",
                projectSetupNotes = "Pure Kotlin file illustrating `is`/`!is` with nulls, sealed hierarchies, and `List<*>` type erasure.",
                sourceCode = """
                    package level10.m08

                    fun inspectUnknown(item: Any?): String = when {
                        item == null -> "Null input"
                        item is String -> "String of len ${'$'}{item.length}: '${'$'}item'"
                        item is Int -> "Int doubled = ${'$'}{item * 2}"
                        item is List<*> -> "List(${'$'}{item.size}), strings=${'$'}{item.filterIsInstance<String>()}"
                        else -> "Other(${'$'}{item::class.simpleName})"
                    }

                    fun requireNonBlankText(raw: Any?): String? {
                        if (raw !is String) return null // handles BOTH null AND non-Strings cleanly!
                        return raw.trim().takeIf { it.isNotEmpty() }
                    }

                    fun main() {
                        val samples: List<Any?> = listOf(null, "Kotlin", 21, listOf("A", 99, "B"), true)
                        samples.forEach { println(inspectUnknown(it)) }
                        println("requireNonBlankText(99) = ${'$'}{requireNonBlankText(99)}")
                        println("requireNonBlankText('  hi  ') = ${'$'}{requireNonBlankText("  hi  ")}")
                    }
                """,
                lineByLine = listOf(
                    "Branch on `Any?` in `inspectUnknown` cleanly handling `null`, `String`, `Int`, and erased `List<*>`.",
                    "Inside `List<*>`, use `filterIsInstance<String>()` to extract typed elements safely at runtime.",
                    "Show `!is String` acting as a dual guard rejecting both `null` and non-`String` inputs in one check.",
                ),
                expectedOutput = """
                    Null input
                    String of len 6: 'Kotlin'
                    Int doubled = 42
                    List(3), strings=[A, B]
                    Other(Boolean)
                    requireNonBlankText(99) = null
                    requireNonBlankText('  hi  ') = hi
                """,
                androidExample = """
                    // Routing Compose / ViewModel UiAction or mixed RecyclerView ViewHolder items cleanly with `when (item)`
                """,
                realWorldUseCase = "Heterogeneous JSON/event deserializers, plugin extension routers, and defensive validators accepting `Any?` inputs.",
                commonMistakes = listOf(
                    "Writing `if (x != null && x is String)`—redundant because `x is String` is already `false` when `x == null`!",
                    "Attempting `if (x is Map<String, Int>)` -> compile error due to JVM type erasure (`is Map<*, *>` is the safe check).",
                ),
                debuggingGuide = listOf(
                    "Compiler error `Cannot check for instance of erased type: List<Int>`? Change `<Int>` to `<*>` (`is List<*>`) and verify elements.",
                ),
                exerciseTitle = "Extract Sum of Integers From Unknown",
                exercisePrompt = "Write `sumIfIntList(raw: Any?): Int` using `if (raw !is List<*>) return 0` and summing only `Int` elements inside.",
                exerciseStarterCode = """
                    fun sumIfIntList(raw: Any?): Int {
                        // TODO
                        return 0
                    }
                """,
                exerciseHint = "Guard `if (raw !is List<*>) return 0` then return `raw.filterIsInstance<Int>().sum()`.",
                exerciseSolution = """
                    fun sumIfIntList(raw: Any?): Int {
                        if (raw !is List<*>) return 0
                        return raw.filterIsInstance<Int>().sum()
                    }

                    fun main() {
                        println(sumIfIntList(listOf(10, "skip", 20)))
                        println(sumIfIntList("not a list"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`is Type` returns `false` on `null` and proves both non-nullity and subtype membership.",
                    "`if (x !is Type) return` provides clean flat guards.",
                    "Check generic containers at runtime via star projection (`is List<*>`, `is Map<*, *>`).",
                ),
                references = listOf(
                    "Kotlin Docs: Type Checks (`is` and `!is`)",
                ),
                topics = listOf(
                    "`is` / `!is` & Nulls" to "Why `null is Any` is `false` and `!is` doubles as a null guard.",
                    "Type Erasure" to "Using `is List<*>` safely on JVM generics.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `val x: Any? = null; println(x is String)` print?",
                        options = listOf("true", "false", "Throws NPE", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "A `null` value is not an instance of non-nullable `String`, so `x is String` is `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which check compiles cleanly for testing if `raw: Any?` is a `List` on Kotlin/JVM?",
                        options = listOf("raw is List<String>", "raw is List<Int>", "raw is List<*>", "raw is List<>"),
                        correctIndices = setOf(2),
                        explanation = "Star projection `List<*>` avoids checking erased element type arguments.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `if (x != null && x is Int)`, `x != null` is completely redundant.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `x is Int` already evaluates to `false` when `x == null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which expressions evaluate to `true`?",
                        options = listOf(
                            "(null as String?) is String?",
                            "\"hi\" is Any",
                            "Unit is Any",
                            "null is Any",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`null` cannot inhabit non-null `Any`, so `null is Any` is `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "After `if (raw !is String) return null`, why can the next line call `raw.trim()` directly with no cast?",
                        options = listOf(
                            "Flow analysis proves `raw` must be non-null `String` to reach the next line (smart cast)",
                            "`trim()` exists on `Any?`",
                            "Kotlin inserts a runtime `!!`",
                            "`raw` stays `Any?`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Control-flow exit on `!is String` lets the compiler smart-cast `raw` to `String` automatically.",
                    ),
                ),
                previousLessonId = "kt-lesson-239",
                nextLessonId = "kt-lesson-241",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 8,
            title = "Type Checking with is",
            description = "Use is, !is, and star-projected type checks cleanly alongside null guards.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
