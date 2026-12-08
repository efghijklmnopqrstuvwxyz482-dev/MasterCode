package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level6ContentPart4 {

    fun buildModules25To32(): List<CourseModule> = listOf(
        module25(),
        module26(),
        module27(),
        module28(),
        module29(),
        module30(),
        module31(),
        module32(),
    )

    private fun module25(): CourseModule {
        val modId = "kt-level-06-module-25"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-123",
                moduleId = modId,
                orderIndex = 25,
                title = "Type Checks (is), Smart Casts & Safe Cast (as?)",
                shortDescription = "Inspect runtime types safely with `is` / `!is`, leverage compiler Smart Casts, and avoid `ClassCastException` with `as?`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Check runtime types cleanly with `is` and `!is`.",
                    "Know when Smart Cast works (`val` local variables) vs when it fails (`var` properties or cross-module `open val`).",
                    "Prefer `as?` + Elvis `?:` over crashing unsafe casts `as`.",
                ),
                introduction = "In Java you had to write `if (obj instanceof String) { String s = (String) obj; s.length(); }`. Kotlin's compiler tracks your `is` checks and **smart-casts** automatically—plus provides `as?` so bad casts never crash with `ClassCastException`!",
                theory = """
                    Type-check and casting operators:
                    • `x is String` -> checks runtime type and smart-casts `x` to `String` inside the true branch (and even after `if (x !is String) return`!).
                    • `x as String` -> **UNSAFE** cast (throws `ClassCastException` if `x` isn't a `String`).
                    • `x as? String` -> **SAFE** cast (returns `String?`: `null` on mismatch instead of crashing!).

                    **When Smart Cast Cannot Apply**:
                    A mutable `var` property or `open val` getter could change between the check and usage—fix by copying into a local `val current = obj` first!
                """,
                definitions = listOf(
                    "Smart Cast" to "Automatic compiler narrowing of a variable's type after an `is` / `!is` / `!= null` check.",
                    "Safe Cast (`as?`)" to "Attempts a runtime cast and returns `null` rather than throwing `ClassCastException` on mismatch.",
                ),
                syntax = """
                    if (payload !is String) return
                    println(payload.uppercase()) // Smart-cast to String!

                    val maybeInt: Int? = rawValue as? Int
                """,
                syntaxSymbols = listOf(
                    "is / !is" to "Runtime type test enabling automatic smart casts.",
                    "as?" to "Safe nullable cast returning `null` if incompatible.",
                ),
                codeTitle = "Smart Cast Guard Clauses & Safe Cast Fallbacks",
                filePath = "src/main/kotlin/level06/TypeChecksAndCasts.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class PacketHolder(var payload: Any) // Mutable `var` blocks direct smart cast!

                    fun inspectPayload(item: Any) {
                        if (item is String && item.isNotBlank()) {
                            // Smart-cast inside same `&&` expression AND block:
                            println("Text (${'$'}{item.length} chars): ${'$'}{item.trim()}")
                            return
                        }

                        val numeric = (item as? Number)?.toDouble()
                        if (numeric != null) {
                            println("Numeric value = ${'$'}numeric")
                        } else {
                            println("Other object type: ${'$'}{item::class.simpleName}")
                        }
                    }

                    fun main() {
                        inspectPayload("  Kotlin Smart Casts ")
                        inspectPayload(42)
                        inspectPayload(listOf(1, 2, 3))

                        val holder = PacketHolder("Hello Safe Copy")
                        // Local `val` snapshot unlocks smart cast even when source is a mutable property:
                        val snap = holder.payload
                        if (snap is String) {
                            println("Snapshot upper: ${'$'}{snap.uppercase()}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 4–8 demonstrate `is` smart-casting `item` right inside the right-hand side of `&&` and inside the `if` body.",
                    "Line 10 safely converts `Int`/`Double`/`Long` via `(item as? Number)` without risking `ClassCastException`.",
                    "Lines 25–28 snapshot mutable `holder.payload` into local `val snap` so smart cast works reliably.",
                ),
                expectedOutput = """
                    Text (21 chars): Kotlin Smart Casts
                    Numeric value = 42.0
                    Other object type: ArrayList
                    Snapshot upper: HELLO SAFE COPY
                """,
                androidExample = """
                    // In Android Jetpack Compose / ViewModels, `as?` safely extracts optional extras or Activity interfaces without crashes:
                    // val host = context as? MainHost ?: return
                """,
                realWorldUseCase = "Deserialized mixed JSON payloads, Android Context/Bundle extraction, and sealed state checks.",
                commonMistakes = listOf(
                    "Using bare `as` (`val s = extra as String`) on untyped `Any?` inputs -> `ClassCastException` crashes in production.",
                    "Wondering why `if (this.prop is String)` fails to smart-cast when `prop` is a `var` or has a custom `get()`—capture `val local = prop` first!",
                ),
                debuggingGuide = listOf(
                    "Whenever compiler reports `Smart cast to 'X' is impossible, because 'y' is a mutable property`, assign `val localY = y` or use `y?.let { ... }`.",
                ),
                exerciseTitle = "Safe String Length Extractor",
                exercisePrompt = "Write `fun extractLengthOrZero(input: Any?): Int` using `as?` + Elvis `?: 0` so Strings return `.length` and anything else returns `0`.",
                exerciseStarterCode = """
                    fun extractLengthOrZero(input: Any?): Int {
                        // Use `as? String` cleanly
                        return 0
                    }

                    fun main() {
                        println(extractLengthOrZero("Kotlin"))
                        println(extractLengthOrZero(123))
                    }
                """,
                exerciseHint = "`return (input as? String)?.length ?: 0`.",
                exerciseSolution = """
                    fun extractLengthOrZero(input: Any?): Int =
                        (input as? String)?.length ?: 0

                    fun main() {
                        println(extractLengthOrZero("Kotlin"))
                        println(extractLengthOrZero(123))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use `is` / `!is` for smart casting and `as?` for crash-free nullable casting.",
                    "Copy mutable `var` properties into local `val`s whenever smart casting is blocked.",
                ),
                references = listOf("Kotlin Docs: Type Checks and Casts"),
                topics = listOf(
                    "is & Smart Casts" to "Compile-time type narrowing after checks.",
                    "Safe Cast as?" to "Eliminating `ClassCastException` crashes.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `42 as? String` evaluate to?",
                        options = listOf("\"42\"", "null", "Throws ClassCastException", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Safe cast `as?` returns `null` when the target type does not match.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why can't Kotlin smart-cast `holder.payload` directly when `var payload: Any` is a mutable class property?",
                        options = listOf(
                            "`Any` forbids casting",
                            "Another thread or function could change `holder.payload` between the `is` check and usage",
                            "`holder` isn't a `data class`",
                            "Missing `open`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Smart casts are guaranteed sound only for immutable local `val`s or private final `val`s.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: After `if (obj !is String) return`, Kotlin smart-casts `obj` to `String` for all remaining lines of that function.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Guard clauses with `!is ... return` trigger smart casts for the rest of the scope.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `val name = rawExtra as String` runs when `rawExtra` is `123`?",
                        options = listOf(
                            "Returns \"123\"",
                            "Throws `ClassCastException`",
                            "Returns `null`",
                            "Skipped",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Unsafe `as` throws `ClassCastException`; use `as?` unless type is guaranteed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `extractLengthOrZero(null)` return?",
                        options = listOf("null", "0", "-1", "Throws NullPointerException"),
                        correctIndices = setOf(1),
                        explanation = "`(null as? String)?.length` evaluates to `null`, and `?: 0` returns `0`.",
                    ),
                ),
                previousLessonId = "kt-lesson-122",
                nextLessonId = "kt-lesson-124",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 25,
            title = "Type Checks, Smart Casts & as?",
            description = "`is`/`!is`, smart cast rules, and crash-safe `as?` conversions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module26(): CourseModule {
        val modId = "kt-level-06-module-26"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-124",
                moduleId = modId,
                orderIndex = 26,
                title = "Equality (== vs ===) & Custom equals / hashCode",
                shortDescription = "Distinguish structural equality (`==`) from referential identity (`===`) and implement the `equals`/`hashCode` contract cleanly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Contrast Kotlin `==` (structural `equals()`) against Java `==` (referential) and Kotlin `===`.",
                    "Understand the golden `equals`/`hashCode` contract for `Set` and `Map` keys.",
                    "Implement custom `equals` and `hashCode` when identity depends on a single key like `id`.",
                ),
                introduction = "In Java, comparing Strings with `==` broke silently (`new String(\"a\") == \"a\"` was false!). Kotlin fixed that cleanly: **`==` ALWAYS calls `.equals()` safely (even on nulls!)**, while **`===`** checks whether two variables point to the exact same object in memory.",
                theory = """
                    • **`a == b`**: Null-safe structural equality (`a?.equals(b) ?: (b === null)`).
                    • **`a === b`**: Referential equality (true ONLY if `a` and `b` point to the exact same memory instance).
                    • **Plain `class` default**: Inherits `Any.equals` (which checks `===` reference identity!).
                    • **`data class`**: Auto-generates structural `equals` + `hashCode` from primary constructor fields.
                    • **Golden Rule**: If two objects are `a == b`, they **MUST** return identical `a.hashCode() == b.hashCode()`, otherwise `HashSet` and `HashMap` silently lose them!
                """,
                definitions = listOf(
                    "Structural Equality (`==`)" to "Null-safe call to `.equals()`, comparing object values/data.",
                    "Referential Equality (`===`)" to "Checks whether two references point to the exact same object instance in memory.",
                ),
                syntax = """
                    override fun equals(other: Any?): Boolean =
                        this === other || (other is CourseKey && this.code == other.code)

                    override fun hashCode(): Int = code.hashCode()
                """,
                syntaxSymbols = listOf(
                    "==" to "Null-safe structural equality (translates to `.equals()`).",
                    "===" to "Referential identity check (same heap pointer).",
                ),
                codeTitle = "Custom Key Equality & HashSet Lookup Contract",
                filePath = "src/main/kotlin/level06/EqualityAndHashCode.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class CourseEntity(val id: String, var title: String) {
                        // Two CourseEntity objects represent the same course whenever their `id` matches!
                        override fun equals(other: Any?): Boolean {
                            if (this === other) return true
                            if (other !is CourseEntity) return false
                            return id == other.id
                        }

                        override fun hashCode(): Int = id.hashCode()

                        override fun toString(): String = "CourseEntity(id=${'$'}id, title=${'$'}title)"
                    }

                    fun main() {
                        val c1 = CourseEntity("KT-01", "Kotlin Intro")
                        val c2 = CourseEntity("KT-01", "Kotlin Intro (Renamed)")
                        val c3 = c1

                        println("c1 == c2 (structural ID match): ${'$'}{c1 == c2}")
                        println("c1 === c2 (same instance?): ${'$'}{c1 === c2}")
                        println("c1 === c3 (alias instance?): ${'$'}{c1 === c3}")

                        val catalogSet = hashSetOf(c1)
                        println("HashSet contains c2? ${'$'}{c2 in catalogSet}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 3–7 compare `id` structurally while ignoring mutable `title`.",
                    "Line 9 overrides `hashCode()` using ONLY `id.hashCode()` to honor the `equals`/`hashCode` contract.",
                    "Lines 19–24 show `==` vs `===` and prove `HashSet` finds `c2` cleanly.",
                ),
                expectedOutput = """
                    c1 == c2 (structural ID match): true
                    c1 === c2 (same instance?): false
                    c1 === c3 (alias instance?): true
                    HashSet contains c2? true
                """,
                androidExample = """
                    // Android `DiffUtil` & Jetpack Compose `LazyColumn(items, key = { it.id })` depend on accurate `equals` & `id` keys to skip unnecessary UI redraws!
                """,
                realWorldUseCase = "Entity identity models, `HashSet`/`HashMap` keys, Compose `LazyColumn` diffing, and assertion checks.",
                commonMistakes = listOf(
                    "Overriding `equals()` WITHOUT overriding `hashCode()`—two equal objects get different hash buckets, causing `HashSet.contains()` to wrongly return `false`!",
                    "Using mutable `var` fields inside `hashCode()` and mutating them while the object is stored inside a `HashSet`.",
                ),
                debuggingGuide = listOf(
                    "If `item in mySet` returns `false` for objects that print `a == b == true`, you forgot to override `hashCode()` to match `equals()`!",
                ),
                exerciseTitle = "Fix Missing hashCode()",
                exercisePrompt = "Complete `hashCode()` on `class TagKey(val raw: String)` whose `equals` compares `raw.lowercase()`.",
                exerciseStarterCode = """
                    class TagKey(val raw: String) {
                        override fun equals(other: Any?): Boolean =
                            other is TagKey && raw.equals(other.raw, ignoreCase = true)

                        // Override hashCode() consistently!
                    }

                    fun main() {
                        val set = hashSetOf(TagKey("Kotlin"))
                        println(TagKey("KOTLIN") in set)
                    }
                """,
                exerciseHint = "`override fun hashCode(): Int = raw.lowercase().hashCode()`.",
                exerciseSolution = """
                    class TagKey(val raw: String) {
                        override fun equals(other: Any?): Boolean =
                            other is TagKey && raw.equals(other.raw, ignoreCase = true)

                        override fun hashCode(): Int = raw.lowercase().hashCode()
                    }

                    fun main() {
                        val set = hashSetOf(TagKey("Kotlin"))
                        println(TagKey("KOTLIN") in set)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`==` tests null-safe structural equality; `===` tests reference identity.",
                    "Always keep `equals()` and `hashCode()` synchronized on the exact same immutable fields.",
                ),
                references = listOf("Kotlin Docs: Equality"),
                topics = listOf(
                    "Structural == vs Referential ===" to "How Kotlin improves on Java's `==`.",
                    "equals & hashCode Contract" to "Keeping `HashSet` and `HashMap` lookups reliable.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `a == b` evaluate to when comparing two distinct `String` objects containing identical characters `\"Kotlin\"`?",
                        options = listOf("false", "true", "Throws NullPointerException", "Depends on JVM"),
                        correctIndices = setOf(1),
                        explanation = "In Kotlin, `==` delegates to null-safe `.equals()`, returning `true` for equal characters.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What bug occurs if `CourseEntity` overrides `equals()` by `id`, forgets to override `hashCode()`, and is placed in a `HashSet`?",
                        options = listOf(
                            "Compile error",
                            "`c1 == c2` is `true` yet `c2 in hashSetOf(c1)` returns `false` because their default memory-address `hashCode()` values differ!",
                            "App crashes immediately",
                            "Title gets erased",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Equal objects MUST produce equal `hashCode()` values for hash collections to work.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, `null == null` evaluates to `true` safely without throwing `NullPointerException`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin's `==` is explicitly null-safe.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "For `val p1 = Pair(1, 2)` and `val p2 = Pair(1, 2)`, what is `(p1 == p2)` and `(p1 === p2)`?",
                        options = listOf("true, true", "true, false", "false, false", "false, true"),
                        correctIndices = setOf(1),
                        explanation = "`Pair` is a `data class` (structural `==` is `true`), while two separate allocations are `===` `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When should you implement custom `equals`/`hashCode` on a plain `class` instead of using `data class`?",
                        options = listOf(
                            "Whenever equality depends ONLY on primary ID (ignoring mutable display fields) or when inheriting an `open`/`abstract` class",
                            "Never",
                            "Only for enums",
                            "To disable `toString()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "ID-based entities or inherited hierarchies require explicit `equals`/`hashCode`.",
                    ),
                ),
                previousLessonId = "kt-lesson-123",
                nextLessonId = "kt-lesson-125",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 26,
            title = "Equality (== vs ===) & hashCode",
            description = "Structural vs referential equality and the `equals`/`hashCode` contract.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module27(): CourseModule {
        val modId = "kt-level-06-module-27"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-125",
                moduleId = modId,
                orderIndex = 27,
                title = "lateinit var vs by lazy Initialization",
                shortDescription = "Choose safely between dependency-injected `lateinit var` and thread-safe on-demand `by lazy`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Contrast `lateinit var` (mutable, non-primitive, injected later) with `val ... by lazy` (immutable, computed once on first read).",
                    "Avoid `UninitializedPropertyAccessException` using `::prop.isInitialized` or preferring `by lazy`.",
                    "Know why `lateinit` forbids primitive types (`Int`, `Boolean`) and nullable types (`String?`).",
                ),
                introduction = "Not every property can be computed in the constructor: Android `Activity` views/dependencies arrive in `onCreate()`, while expensive regex/database caches shouldn't run unless actually read. Kotlin gives us **`lateinit var`** and **`by lazy`**!",
                theory = """
                    Compare side-by-side:
                    1. **`lateinit var service: ApiService`**
                       • Must be **`var`**, **non-null**, and **non-primitive** (no `Int`/`Boolean`/`Double`!).
                       • Assigned later by external lifecycle (`onCreate`, DI framework, `@Before` test setup).
                       • Reading before assignment throws `UninitializedPropertyAccessException`! Check safely with `this::service.isInitialized`.
                    2. **`val formatter: Regex by lazy { ... }`**
                       • Must be **`val`** (read-only). Works with ANY type (including primitives and nullables!).
                       • Computed **once** on first read, thread-safely (`LazyThreadSafetyMode.SYNCHRONIZED` by default), then cached forever!
                """,
                definitions = listOf(
                    "lateinit var" to "Non-null mutable property whose initialization is deferred to external lifecycle/setup code after construction.",
                    "by lazy" to "Property delegate computing a `val` value thread-safely once upon its first read.",
                ),
                syntax = """
                    lateinit var sessionToken: String
                    val heavyIndex: Map<String, Int> by lazy { buildIndex() }
                """,
                syntaxSymbols = listOf(
                    "lateinit var" to "Deferred non-primitive `var` assigned before first read.",
                    "by lazy { }" to "Read-only lazy computation cached on first access.",
                    "::prop.isInitialized" to "Reflection-free check testing whether a `lateinit` property was set.",
                ),
                codeTitle = "Deferred Dependency Injection vs Lazy Computation",
                filePath = "src/main/kotlin/level06/LateinitVsLazy.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class SearchEngine {
                        // Computed ONLY if `performSearch` is ever called:
                        val stopWords: Set<String> by lazy {
                            println("[Lazy] Building stop-words cache once...")
                            setOf("the", "and", "of", "in")
                        }

                        // Injected externally after construction (e.g. test setup or Android lifecycle):
                        lateinit var engineName: String

                        fun describeStatus(): String {
                            val nameReady = ::engineName.isInitialized
                            return if (nameReady) "Engine='${'$'}engineName'" else "Engine not initialized yet"
                        }

                        fun filterMeaningfulWords(sentence: String): List<String> =
                            sentence.lowercase().split(" ").filter { it !in stopWords && it.isNotBlank() }
                    }

                    fun main() {
                        val search = SearchEngine()
                        println("Before setup: ${'$'}{search.describeStatus()}")

                        search.engineName = "OfflineCurriculumSearch"
                        println("After setup: ${'$'}{search.describeStatus()}")

                        println("Pass 1: ${'$'}{search.filterMeaningfulWords("Kotlin in the Academy")}")
                        println("Pass 2 (cached!): ${'$'}{search.filterMeaningfulWords("OOP and Control Flow")}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 3–6 defer building `stopWords` until first access and cache the result for subsequent calls.",
                    "Line 9 declares `lateinit var engineName` without making it `String?`.",
                    "Lines 11–14 safely check `::engineName.isInitialized` before reading.",
                    "Lines 27–28 prove `[Lazy] Building stop-words cache once...` runs only on Pass 1.",
                ),
                expectedOutput = """
                    Before setup: Engine not initialized yet
                    After setup: Engine='OfflineCurriculumSearch'
                    [Lazy] Building stop-words cache once...
                    Pass 1: [kotlin, academy]
                    Pass 2 (cached!): [oop, control, flow]
                """,
                androidExample = """
                    // Common Android ViewModel/Activity usage:
                    // `@Before lateinit var repository: FakeRepository` in JUnit/Robolectric tests!
                    // `val viewModel: AcademyViewModel by viewModels()` uses property delegation just like `by lazy`!
                """,
                realWorldUseCase = "JUnit `@Before` test fixtures, heavy regex/lookup table caches (`by lazy`), and Android lifecycle-bound fields.",
                commonMistakes = listOf(
                    "Trying `lateinit var count: Int`—JVM `Int` can't hold a `null` sentinel internally, so `lateinit` rejects primitive types (use `Delegates.notNull<Int>()` or nullable `Int?`).",
                    "Using `lateinit var` where `val ... by lazy` works cleanly (always prefer immutable `by lazy` when the class itself knows how to compute the value!).",
                ),
                debuggingGuide = listOf(
                    "Never use `lateinit` on regular domain state (`User.email`) just to dodge constructor arguments—missing values should be required in constructors or explicit nullable/sealed state!",
                ),
                exerciseTitle = "Lazy Configuration Loader",
                exercisePrompt = "Add `val bannerText: String by lazy { \"Ready:${'$'}{computeCode()}\" }` to `class AppBoot` and read it twice.",
                exerciseStarterCode = """
                    class AppBoot {
                        private fun computeCode(): Int {
                            println("Computing...")
                            return 2026
                        }
                        // Add val bannerText: String by lazy
                    }

                    fun main() {
                        val b = AppBoot()
                        println(b.bannerText)
                        println(b.bannerText)
                    }
                """,
                exerciseHint = "`val bannerText: String by lazy { \"Ready:${'$'}{computeCode()}\" }`.",
                exerciseSolution = """
                    class AppBoot {
                        private fun computeCode(): Int {
                            println("Computing...")
                            return 2026
                        }
                        val bannerText: String by lazy { "Ready:${'$'}{computeCode()}" }
                    }

                    fun main() {
                        val b = AppBoot()
                        println(b.bannerText)
                        println(b.bannerText)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use `by lazy` for read-only deferred initialization computed internally on first access.",
                    "Reserve `lateinit var` strictly for externally injected non-primitive `var` dependencies (e.g., DI or `@Before` tests).",
                ),
                references = listOf("Kotlin Docs: Delegated Properties & Late-Initialized Properties"),
                topics = listOf(
                    "lateinit var Rules" to "Non-null, non-primitive `var` and `::prop.isInitialized`.",
                    "by lazy Delegation" to "Thread-safe cached read-once initialization.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which declaration fails to compile?",
                        options = listOf(
                            "lateinit var repo: AcademyRepository",
                            "lateinit var retryLimit: Int",
                            "val retryLimit: Int by lazy { 3 }",
                            "var retryLimit: Int? = null",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`lateinit` cannot be applied to primitive types (`Int`, `Double`, `Boolean`, etc.).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How many times does the `{ ... }` lambda inside `val x by lazy { ... }` execute if `x` is read 5 times?",
                        options = listOf("0 times", "1 time (on the first read, then cached)", "5 times", "Once per thread"),
                        correctIndices = setOf(1),
                        explanation = "`by lazy` runs once on first access and returns the cached result afterward.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `by lazy` can only be applied to `val` properties, whereas `lateinit` must be used with `var`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `by lazy` computes an immutable `val`; `lateinit` requires `var`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What exception occurs if you read a `lateinit var` property before anyone assigns it?",
                        options = listOf(
                            "NullPointerException",
                            "UninitializedPropertyAccessException",
                            "IllegalArgumentException",
                            "Returns empty string",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin throws descriptive `UninitializedPropertyAccessException`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why prefer `by lazy` over `lateinit var` whenever a class already knows how to construct the property itself?",
                        options = listOf(
                            "Shorter variable names",
                            "Immutable (`val`), impossible to forget initialization, thread-safe by default, and supports primitives",
                            "Runs on GPU",
                            "Avoids interfaces",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`by lazy` eliminates uninitialized-read bugs cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-124",
                nextLessonId = "kt-lesson-126",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 27,
            title = "lateinit var vs by lazy",
            description = "Deferred initialization, `::prop.isInitialized`, and thread-safe lazy delegates.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module28(): CourseModule {
        val modId = "kt-level-06-module-28"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-126",
                moduleId = modId,
                orderIndex = 28,
                title = "Interface Delegation (by) & Decorator Pattern",
                shortDescription = "Use Kotlin's built-in `by` class delegation to implement decorators with zero forwarding boilerplate.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Forward an entire interface automatically to a composed delegate object via `: Interface by delegate`.",
                    "Override ONLY the methods you want to intercept/decorate while delegating all others.",
                    "Build clean logging, caching, and instrumentation decorators without fragile inheritance.",
                ),
                introduction = "Remember earlier when Composition beat Inheritance, yet manually forwarding 15 `List` methods in a wrapper class felt tedious? Kotlin's **`by` interface delegation** generates every forwarding method for you in 2 words!",
                theory = """
                    Syntax:
                    `class LoggingRepository(private val inner: CourseRepo) : CourseRepo by inner { ... }`
                    • Every method of `CourseRepo` you do NOT override forwards straight to `inner` automatically!
                    • Override ONLY the methods you want to decorate (e.g., logging or counting calls on `save(...)`).
                    • **Zero** inheritance coupling, 100% composition safety!
                """,
                definitions = listOf(
                    "Interface Delegation (`by`)" to "Kotlin language support generating forwarding methods for an interface backed by a composed delegate object.",
                    "Decorator Pattern" to "Wrapping an object implementing the same interface to add cross-cutting behavior (logging, caching, metrics) transparently.",
                ),
                syntax = """
                    class AuditedStore(
                        private val delegate: KeyValueStore,
                    ) : KeyValueStore by delegate {
                        override fun put(key: String, value: String) {
                            println("[AUDIT] put(${'$'}key)")
                            delegate.put(key, value)
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    ": Interface by obj" to "Delegates all non-overridden `Interface` members to `obj`.",
                ),
                codeTitle = "Zero-Boilerplate Logging Decorator via Interface Delegation",
                filePath = "src/main/kotlin/level06/InterfaceDelegation.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    interface LessonStorage {
                        fun save(id: String, title: String)
                        fun findTitle(id: String): String?
                        fun count(): Int
                    }

                    class InMemoryLessonStorage : LessonStorage {
                        private val data = mutableMapOf<String, String>()
                        override fun save(id: String, title: String) { data[id] = title }
                        override fun findTitle(id: String): String? = data[id]
                        override fun count(): Int = data.size
                    }

                    // Decorator overrides ONLY `save`, delegating `findTitle` and `count` automatically via `by`!
                    class LoggingLessonStorage(
                        private val inner: LessonStorage,
                    ) : LessonStorage by inner {
                        var writeCount: Int = 0
                            private set

                        override fun save(id: String, title: String) {
                            writeCount++
                            println("[LOG #${'$'}writeCount] Saving ${'$'}id -> ${'$'}title")
                            inner.save(id, title)
                        }
                    }

                    fun main() {
                        val storage = LoggingLessonStorage(InMemoryLessonStorage())
                        storage.save("L126", "Interface Delegation")
                        storage.save("L127", "Extensions")
                        println("Find L126 (delegated): ${'$'}{storage.findTitle("L126")}")
                        println("Total count (delegated): ${'$'}{storage.count()}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–12 define a storage interface and in-memory implementation.",
                    "Lines 15–26 implement `LessonStorage by inner`, forwarding `findTitle` and `count` automatically.",
                    "Lines 21–25 intercept ONLY `save` to increment `writeCount` and emit a log before calling `inner.save`.",
                ),
                expectedOutput = """
                    [LOG #1] Saving L126 -> Interface Delegation
                    [LOG #2] Saving L127 -> Extensions
                    Find L126 (delegated): Interface Delegation
                    Total count (delegated): 2
                """,
                androidExample = """
                    // Clean Architecture feature modules use `: Repository by localRepo` when layering analytics or caching decorators around Repositories!
                """,
                realWorldUseCase = "Repository caching/logging decorators, instrumentation wrappers, and composition-first SDK adapters.",
                commonMistakes = listOf(
                    "Remembering a subtle detail: if `inner` calls ANOTHER method of its own via `this.otherMethod()`, it calls `inner`'s version, NOT the outer decorator's override!",
                    "Using `by` with an `open class` instead of an `interface` (Kotlin `by` class delegation works ONLY with interfaces).",
                ),
                debuggingGuide = listOf(
                    "Because delegation wraps any `LessonStorage`, you can stack decorators cleanly: `TimingStorage(LoggingLessonStorage(InMemoryLessonStorage()))`!",
                ),
                exerciseTitle = "Counting MutableSet Decorator",
                exercisePrompt = "Write `class CountingSet<T>(private val inner: MutableSet<T> = mutableSetOf()) : MutableSet<T> by inner` overriding `add(element: T)` to increment `var addedCount = 0`.",
                exerciseStarterCode = """
                    class CountingSet<T>(
                        private val inner: MutableSet<T> = mutableSetOf(),
                    ) : MutableSet<T> by inner {
                        var addedCount: Int = 0
                            private set
                        // Override add(element: T)
                    }

                    fun main() {
                        val s = CountingSet<String>()
                        s.add("Kotlin")
                        s.add("OOP")
                        println("size=${'$'}{s.size}, addedCount=${'$'}{s.addedCount}")
                    }
                """,
                exerciseHint = "`override fun add(element: T): Boolean { addedCount++; return inner.add(element) }`.",
                exerciseSolution = """
                    class CountingSet<T>(
                        private val inner: MutableSet<T> = mutableSetOf(),
                    ) : MutableSet<T> by inner {
                        var addedCount: Int = 0
                            private set

                        override fun add(element: T): Boolean {
                            addedCount++
                            return inner.add(element)
                        }
                    }

                    fun main() {
                        val s = CountingSet<String>()
                        s.add("Kotlin")
                        s.add("OOP")
                        println("size=${'$'}{s.size}, addedCount=${'$'}{s.addedCount}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`: Interface by delegate` makes Composition + Decorator patterns concise and zero-boilerplate.",
                    "Kotlin interface delegation works strictly on interfaces, never classes.",
                ),
                references = listOf("Kotlin Docs: Delegation"),
                topics = listOf(
                    "by Interface Delegation" to "Forwarding interface methods with zero boilerplate.",
                    "Decorator Pattern" to "Wrapping logging, metrics, or caching cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `class LoggingLessonStorage(private val inner: LessonStorage) : LessonStorage by inner`, how does `storage.count()` work?",
                        options = listOf(
                            "Compile error because `count()` isn't overridden",
                            "Kotlin compiler automatically generates a forwarding `count()` calling `inner.count()`",
                            "Returns 0 by default",
                            "Uses reflection at runtime",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`by inner` generates zero-overhead compile-time forwarding for every non-overridden interface method.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin allows `: BaseClass by instance` to delegate an `open class` (not just an `interface`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Implementation by delegation supports ONLY `interface`s in Kotlin.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "After calling `storage.save(...)` twice in `main()`, what is `storage.writeCount` and `storage.count()`?",
                        options = listOf("0 and 2", "2 and 2", "2 and 0", "1 and 2"),
                        correctIndices = setOf(1),
                        explanation = "`save` incremented `writeCount` twice (2) and forwarded both saves into `inner` (`count() == 2`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which design pattern does `LoggingLessonStorage` implement cleanly with `by`?",
                        options = listOf("Singleton", "Decorator Pattern", "Tail Recursion", "Visitor"),
                        correctIndices = setOf(1),
                        explanation = "Wrapping an interface to intercept/enhance selected operations is the Decorator pattern.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Wait: what happens if `override fun save(id, title)` inside `LoggingLessonStorage` forgets to call `inner.save(id, title)`?",
                        options = listOf(
                            "Compiler inserts `inner.save` automatically",
                            "`findTitle(id)` returns `null` because data was never forwarded to `inner`!",
                            "Throws StackOverflowError",
                            "Nothing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "When overriding a delegated method, you control whether and when `inner.method(...)` is invoked.",
                    ),
                ),
                previousLessonId = "kt-lesson-125",
                nextLessonId = "kt-lesson-127",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 28,
            title = "Interface Delegation (by)",
            description = "Zero-boilerplate composition and Decorator wrappers via `: Interface by`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module29(): CourseModule {
        val modId = "kt-level-06-module-29"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-127",
                moduleId = modId,
                orderIndex = 29,
                title = "Extension Functions & Operator Basics on Models",
                shortDescription = "Extend closed classes cleanly with extension functions and overload expressive domain operators (`+`, `in`).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Add clean domain helpers to existing or external classes via extension functions (`Receiver.fn()`).",
                    "Know that extensions are resolved statically (no runtime polymorphism, cannot access `private` members).",
                    "Implement `operator fun plus` (`+`) and `operator fun contains` (`in`) on domain models cleanly.",
                ),
                introduction = "Want `\"kotlin\".toTitleCase()` or `moneyA + moneyB` without subclassing `String` or cluttering core domain models with UI formatting? Kotlin extension functions and operator overloading make code read like natural English!",
                theory = """
                    1. **Extension Function**: `fun String.wordCount(): Int = trim().split(Regex(\"\\\\s+\")).size`
                       • Does NOT modify `String` bytecode—resolved statically as a top-level function taking `String` as first parameter!
                       • Cannot access `private` or `protected` members of the receiver.
                    2. **Operator Overloading**: Marking specific function names with `operator`:
                       • `a + b` -> `a.plus(b)`
                       • `x in range` -> `range.contains(x)`
                       • Keep operators intuitive (`Money + Money` makes sense; `User + Order` does NOT!).
                """,
                definitions = listOf(
                    "Extension Function" to "A function declared outside a class that can be called with `receiver.method()` syntax.",
                    "operator Modifier" to "Keyword enabling standard operators (`+`, `-`, `in`, `[]`) to invoke named member/extension functions.",
                ),
                syntax = """
                    data class WalletAmount(val cents: Long) {
                        operator fun plus(other: WalletAmount): WalletAmount =
                            WalletAmount(cents + other.cents)
                    }
                    fun WalletAmount.formattedUsd(): String = "$${'$'}{cents / 100}.${'$'}{(cents % 100).toString().padStart(2, '0')}"
                """,
                syntaxSymbols = listOf(
                    "Receiver.fn()" to "Extension function attached to `Receiver`.",
                    "operator fun plus" to "Powers `+` addition syntax on domain types.",
                ),
                codeTitle = "Domain Extensions & Expressive +, in Operators",
                filePath = "src/main/kotlin/level06/ExtensionsAndOperators.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    data class WalletMoney(val cents: Long) {
                        operator fun plus(other: WalletMoney): WalletMoney =
                            WalletMoney(cents + other.cents)
                    }

                    // Keep display formatting as a clean extension instead of cluttering the domain entity:
                    fun WalletMoney.formatUsd(): String {
                        val whole = cents / 100
                        val frac = kotlin.math.abs(cents % 100).toString().padStart(2, '0')
                        return "$${'$'}whole.${'$'}frac"
                    }

                    class ScoreBand(val min: Int, val max: Int) {
                        operator fun contains(score: Int): Boolean = score in min..max
                    }

                    fun main() {
                        val bonus = WalletMoney(1550)
                        val refund = WalletMoney(450)
                        val total = bonus + refund // invokes plus()
                        println("Total Wallet: ${'$'}{total.formatUsd()}")

                        val honorsBand = ScoreBand(85, 100)
                        println("92 in honors? ${'$'}{92 in honorsBand}")
                        println("78 in honors? ${'$'}{78 in honorsBand}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 overload `+` naturally for `WalletMoney`.",
                    "Lines 7–11 attach presentation helper `formatUsd()` as an extension keeping `WalletMoney` focused.",
                    "Lines 13–15 enable idiomatic `score in honorsBand` syntax via `operator fun contains`.",
                ),
                expectedOutput = """
                    Total Wallet: $20.00
                    92 in honors? true
                    78 in honors? false
                """,
                androidExample = """
                    // Android KTX & Jetpack Compose rely heavily on extensions (`Modifier.padding(16.dp)`) and `+` / `dp` extensions!
                """,
                realWorldUseCase = "Display formatters (`Date.toReadable()`), Compose `Modifier` extensions, and domain math (`Money + Money`, `Duration + Duration`).",
                commonMistakes = listOf(
                    "Expecting extension functions to dispatch dynamically like overridden virtual methods—extensions are resolved STATICALLY by compile-time variable type!",
                    "Abusing `+` or `*` for unrelated actions (`database + user` instead of `database.insert(user)`).",
                ),
                debuggingGuide = listOf(
                    "If both a member method and an extension function share the exact same name and signature, the **member method ALWAYS wins**!",
                ),
                exerciseTitle = "Add a Subtraction Operator & Extension",
                exercisePrompt = "Add `operator fun minus(other: WalletMoney): WalletMoney = WalletMoney(cents - other.cents)` and test `WalletMoney(2000) - WalletMoney(750)`.",
                exerciseStarterCode = """
                    // Add operator fun minus on WalletMoney
                """,
                exerciseHint = "`operator fun minus(other: WalletMoney) = WalletMoney(cents - other.cents)`.",
                exerciseSolution = """
                    operator fun minus(other: WalletMoney): WalletMoney =
                        WalletMoney(cents - other.cents)
                """,
                miniProject = null,
                summary = listOf(
                    "Extensions separate formatting/utility conveniences cleanly without bloating core domain models.",
                    "Use `operator fun` (`plus`, `contains`) only where mathematical or membership meaning is crystal clear.",
                ),
                references = listOf("Kotlin Docs: Extensions & Operator Overloading"),
                topics = listOf(
                    "Extension Functions" to "Extending closed types statically.",
                    "Domain Operators" to "Clean `+` (`plus`) and `in` (`contains`) overloading.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which operator triggers `operator fun contains(item)`?",
                        options = listOf("`+`", "`==`", "`in` / `!in`", "`[]`"),
                        correctIndices = setOf(2),
                        explanation = "`x in container` compiles to `container.contains(x)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: An extension function written outside `class BankAccount` can directly read `private` properties of `BankAccount`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Extensions respect normal visibility rules and cannot bypass `private` or `protected`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "If `class Box` has a member `fun show()` AND an extension `fun Box.show()` has the same signature, which runs on `Box().show()`?",
                        options = listOf(
                            "The extension function",
                            "The class's own member function always wins",
                            "Compile error",
                            "Random",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin specifies that a member always takes precedence over a matching extension.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `(WalletMoney(525) + WalletMoney(475)).formatUsd()` output?",
                        options = listOf("$10.0", "$10.00", "1000", "$9.99"),
                        correctIndices = setOf(1),
                        explanation = "`525 + 475 = 1000` cents -> `\"$10.00\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Extension functions are resolved statically by the expression's compile-time type, not dynamically at runtime.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Dynamic dispatch requires `open` member methods.",
                    ),
                ),
                previousLessonId = "kt-lesson-126",
                nextLessonId = "kt-lesson-128",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 29,
            title = "Extensions & Domain Operators",
            description = "Static extension helpers and intuitive `+`, `in` operator overloading.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module30(): CourseModule {
        val modId = "kt-level-06-module-30"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-128",
                moduleId = modId,
                orderIndex = 30,
                title = "Type-Safe Domain Wrappers (@JvmInline value class)",
                shortDescription = "Eliminate swapped-ID bugs (`studentId` vs `courseId`) with zero runtime allocation overhead using `@JvmInline value class`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Identify 'Primitive Obsession' bugs where raw `String`/`Int` IDs get swapped silently.",
                    "Wrap a single immutable `val` in `@JvmInline value class` for compile-time type safety.",
                    "Know that value classes inline to their underlying primitive at runtime without heap wrapper overhead.",
                ),
                introduction = "Imagine `fun enroll(studentId: String, courseId: String)`! Pass `enroll(courseId, studentId)` by accident and the compiler happily compiles the bug. **`@JvmInline value class`** stops swapped IDs at compile time with zero heap overhead!",
                theory = """
                    `@JvmInline value class StudentId(val value: String)`
                    • **Compile time**: `StudentId` and `CourseId` are completely distinct types—passing one where the other is expected fails compilation immediately!
                    • **Runtime**: Inlines straight down to raw `String` (or `Long` / `Int`) in most call sites—no wrapper heap allocation!
                    • Supports `init { require(value.isNotBlank()) }` validation and domain methods inside the value class!
                    • Constraint: Must hold **exactly 1 `val` primary constructor property**.
                """,
                definitions = listOf(
                    "Primitive Obsession" to "Using raw `String`/`Int`/`Long` everywhere for distinct concepts (IDs, emails, currencies) instead of strong domain types.",
                    "@JvmInline value class" to "A single-property wrapper providing compile-time type safety that unboxes/inlines to the underlying type at runtime.",
                ),
                syntax = """
                    @JvmInline
                    value class StudentId(val raw: String) {
                        init { require(raw.startsWith("STU-")) }
                    }
                """,
                syntaxSymbols = listOf(
                    "@JvmInline value class" to "Single-`val` type-safe domain wrapper with zero-overhead inlining.",
                ),
                codeTitle = "Preventing Swapped IDs with @JvmInline value class",
                filePath = "src/main/kotlin/level06/ValueClassesDemo.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    @JvmInline
                    value class StudentId(val value: String) {
                        init { require(value.isNotBlank()) { "StudentId cannot be blank" } }
                    }

                    @JvmInline
                    value class CourseId(val value: String) {
                        init { require(value.isNotBlank()) { "CourseId cannot be blank" } }
                    }

                    @JvmInline
                    value class Percentage(val value: Int) {
                        init { require(value in 0..100) { "Percentage must be 0..100" } }
                        fun isPassing(): Boolean = value >= 70
                    }

                    fun enrollLearner(studentId: StudentId, courseId: CourseId, score: Percentage) {
                        println("Enrolled ${'$'}{studentId.value} in ${'$'}{courseId.value} | Score=${'$'}{score.value}% (pass=${'$'}{score.isPassing()})")
                    }

                    fun main() {
                        val sid = StudentId("STU-42")
                        val cid = CourseId("KT-LEVEL-06")
                        val pct = Percentage(88)

                        // enrollLearner(cid, sid, pct) <-- Compile error! Impossible to swap IDs!
                        enrollLearner(sid, cid, pct)
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–15 wrap `StudentId`, `CourseId`, and `Percentage` into strong, self-validating types.",
                    "Line 17 makes swapping `studentId` and `courseId` impossible at compile time.",
                    "Lines 22–27 construct validated domain values and invoke `enrollLearner` cleanly.",
                ),
                expectedOutput = """
                    Enrolled STU-42 in KT-LEVEL-06 | Score=88% (pass=true)
                """,
                androidExample = """
                    // Jetpack Compose `Color` (`@Immutable @JvmInline value class Color(val value: ULong)`)
                    // and `Dp` (`@Immutable @JvmInline value class Dp(val value: Float)`) use value classes for zero-allocation type safety!
                """,
                realWorldUseCase = "Compose `Dp`/`Color`, strong database/API IDs (`UserId`, `LessonId`), and validated quantities (`Percentage`, `Cents`).",
                commonMistakes = listOf(
                    "Trying to put 2 properties inside a `value class` (currently restricted to 1 `val` property on Kotlin/JVM; use `data class` for 2+ fields).",
                    "Using `typealias StudentId = String` thinking it prevents swaps—`typealias` is just an alias for `String`, NOT a distinct type!",
                ),
                debuggingGuide = listOf(
                    "Remember the crucial contrast: **`typealias`** provides zero type safety (`String == StudentId`); **`@JvmInline value class`** provides full compile-time type safety!",
                ),
                exerciseTitle = "Create a Validated EmailAddress Value Class",
                exercisePrompt = "Declare `@JvmInline value class EmailAddress(val value: String)` with `init { require('@' in value) }`.",
                exerciseStarterCode = """
                    // Declare @JvmInline value class EmailAddress

                    fun main() {
                        val email = EmailAddress("dev@codemaster.io")
                        println(email.value)
                    }
                """,
                exerciseHint = "Annotate `@JvmInline value class EmailAddress(val value: String) { init { require('@' in value) } }`.",
                exerciseSolution = """
                    @JvmInline
                    value class EmailAddress(val value: String) {
                        init {
                            require('@' in value) { "Invalid email: ${'$'}value" }
                        }
                    }

                    fun main() {
                        val email = EmailAddress("dev@codemaster.io")
                        println(email.value)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`@JvmInline value class` prevents ID-swapping bugs at compile time with near-zero runtime allocation.",
                    "Unlike `typealias`, `value class` creates a genuinely distinct type checked by the compiler.",
                ),
                references = listOf("Kotlin Docs: Inline Value Classes"),
                topics = listOf(
                    "Primitive Obsession Fix" to "Replacing raw `String`/`Int` IDs with strong types.",
                    "value class vs typealias" to "True compiler enforcement vs simple aliasing.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why doesn't `typealias StudentId = String` prevent passing a `CourseId` into a `StudentId` parameter?",
                        options = listOf(
                            "`typealias` throws at runtime",
                            "`typealias` creates NO new type—both remain interchangeable `String`s to the compiler!",
                            "`typealias` only works for `Int`",
                            "Kotlin ignores `typealias` in functions",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Use `@JvmInline value class` when you want true compile-time type separation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `@JvmInline value class` must declare exactly one read-only `val` property in its primary constructor.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True on Kotlin/JVM (`1` primary `val` field).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What happens if `Percentage(120)` is constructed?",
                        options = listOf("Clamps to 100", "Throws `IllegalArgumentException` from `init`", "Returns null", "Prints warning"),
                        correctIndices = setOf(1),
                        explanation = "`require(value in 0..100)` fails fast on `120`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which core Jetpack Compose types rely on `@JvmInline value class`?",
                        options = listOf("`String` and `Int`", "`Dp` and `Color`", "`Button` and `Text`", "`ViewModel`"),
                        correctIndices = setOf(1),
                        explanation = "`Dp(Float)` and `Color(ULong)` avoid allocating millions of wrapper objects per UI frame.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `@JvmInline value class` achieve high performance on the JVM?",
                        options = listOf(
                            "Runs on GPU",
                            "Inlines down to the underlying primitive/reference directly in bytecode when not boxed",
                            "Compresses strings",
                            "Skips constructors",
                        ),
                        correctIndices = setOf(1),
                        explanation = "No wrapper object allocation is needed in standard direct calls.",
                    ),
                ),
                previousLessonId = "kt-lesson-127",
                nextLessonId = "kt-lesson-129",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 30,
            title = "Inline Value Classes (@JvmInline)",
            description = "Type-safe IDs, zero-allocation wrappers, and `value class` vs `typealias`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module31(): CourseModule {
        val modId = "kt-level-06-module-31"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-129",
                moduleId = modId,
                orderIndex = 31,
                title = "Project 8: Real Android MVVM OOP Model Architecture",
                shortDescription = "See all 4 OOP pillars come alive in a complete Real Android MVVM Model Example (Domain, Repository Interface, Fake/Local Impl, and State Holder).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 18,
                objectives = listOf(
                    "Connect `data class`, `sealed interface` (`UiState`), `interface` (`Repository`), and `class` (`ViewModel` state holder) into clean MVVM.",
                    "See Encapsulation (`private` repository + immutable `UiState`), Abstraction (`Repository` contract), Polymorphism (Fake vs Local repo), and Composition in action.",
                    "Understand how CodeMaster Academy itself is architected using these exact Level 6 OOP patterns.",
                ),
                introduction = "Every single concept in Level 6—`data class`, `sealed interface`, `interface` contracts, `private` encapsulation, and composition—powers real modern Android MVVM architecture! Let's build **Project 8: Real Android MVVM Model Example** end-to-end.",
                theory = """
                    How the 4 OOP Pillars power Android MVVM:
                    1. **Abstraction**: `interface TaskRepository` hides Room/Network storage details from the ViewModel.
                    2. **Polymorphism**: Swap `InMemoryTaskRepository` in tests vs `RoomTaskRepository` in production seamlessly!
                    3. **Encapsulation**: ViewModel owns mutable state privately and exposes read-only immutable `TaskUiState` (`sealed interface` + `data class`).
                    4. **Composition**: ViewModel *has-a* `TaskRepository` via constructor injection (never inherits Repository!).
                """,
                definitions = listOf(
                    "MVVM (Model-View-ViewModel)" to "Unidirectional UI architecture separating domain models/repositories, state-holding ViewModels, and declarative Views.",
                    "Constructor Injection" to "Passing dependencies (`repo: TaskRepository`) into a class's primary constructor instead of hardcoding implementations inside.",
                ),
                syntax = """
                    sealed interface TaskUiState {
                        data object Loading : TaskUiState
                        data class Ready(val tasks: List<StudyTask>, val completedCount: Int) : TaskUiState
                        data class Error(val message: String) : TaskUiState
                    }
                """,
                syntaxSymbols = listOf(
                    "sealed interface UiState" to "Models mutually exclusive screen states safely.",
                ),
                codeTitle = "Practical Project 8: Real Android MVVM Model Architecture",
                filePath = "src/main/kotlin/level06/AndroidMvvmModelExample.kt",
                projectSetupNotes = "Pure-Kotlin MVVM architectural blueprint matching CodeMaster Academy's `:app` architecture.",
                sourceCode = """
                    // 1. Domain Model (data class + computed/immutable discipline)
                    data class StudyTask(
                        val id: String,
                        val title: String,
                        val isCompleted: Boolean = false,
                    )

                    // 2. Abstraction Boundary (Repository Interface)
                    interface StudyTaskRepository {
                        fun loadTasks(): List<StudyTask>
                        fun toggleComplete(taskId: String): List<StudyTask>
                    }

                    // 3. Concrete Implementation (Encapsulates mutable storage privately)
                    class LocalStudyTaskRepository : StudyTaskRepository {
                        private val tasks = mutableListOf(
                            StudyTask("T1", "Master Level 6 OOP"),
                            StudyTask("T2", "Finish Level 6 Quizzes"),
                        )

                        override fun loadTasks(): List<StudyTask> = tasks.toList()

                        override fun toggleComplete(taskId: String): List<StudyTask> {
                            val idx = tasks.indexOfFirst { it.id == taskId }
                            if (idx >= 0) {
                                val current = tasks[idx]
                                tasks[idx] = current.copy(isCompleted = !current.isCompleted)
                            }
                            return tasks.toList()
                        }
                    }

                    // 4. Closed UI State Hierarchy (Sealed Interface)
                    sealed interface StudyBoardUiState {
                        data object Loading : StudyBoardUiState
                        data class Content(
                            val tasks: List<StudyTask>,
                            val filterCompletedOnly: Boolean = false,
                        ) : StudyBoardUiState {
                            val visibleTasks: List<StudyTask>
                                get() = if (filterCompletedOnly) tasks.filter { it.isCompleted } else tasks
                            val doneCount: Int
                                get() = tasks.count { it.isCompleted }
                        }
                        data class Error(val reason: String) : StudyBoardUiState
                    }

                    // 5. ViewModel-style State Holder (Composition + Encapsulation)
                    class StudyBoardStateHolder(
                        private val repository: StudyTaskRepository,
                    ) {
                        var currentState: StudyBoardUiState = StudyBoardUiState.Loading
                            private set

                        fun start() {
                            val loaded = repository.loadTasks()
                            currentState = StudyBoardUiState.Content(tasks = loaded)
                        }

                        fun onToggleTask(taskId: String) {
                            val existing = currentState as? StudyBoardUiState.Content ?: return
                            val updated = repository.toggleComplete(taskId)
                            currentState = existing.copy(tasks = updated)
                        }

                        fun onFilterChange(completedOnly: Boolean) {
                            val existing = currentState as? StudyBoardUiState.Content ?: return
                            currentState = existing.copy(filterCompletedOnly = completedOnly)
                        }
                    }

                    fun renderScreen(state: StudyBoardUiState) {
                        when (state) {
                            StudyBoardUiState.Loading -> println("[UI] Loading...")
                            is StudyBoardUiState.Error -> println("[UI] Error: ${'$'}{state.reason}")
                            is StudyBoardUiState.Content -> {
                                println("[UI] Tasks (${'$'}{state.doneCount}/${'$'}{state.tasks.size} done):")
                                state.visibleTasks.forEach { t ->
                                    println("  [${'$'}{if (t.isCompleted) "x" else " "}] ${'$'}{t.title}")
                                }
                            }
                        }
                    }

                    fun main() {
                        val vm = StudyBoardStateHolder(LocalStudyTaskRepository())
                        renderScreen(vm.currentState)
                        vm.start()
                        vm.onToggleTask("T1")
                        renderScreen(vm.currentState)
                        vm.onFilterChange(completedOnly = true)
                        renderScreen(vm.currentState)
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–6 define immutable `StudyTask` domain model.",
                    "Lines 9–12 define `StudyTaskRepository` abstraction so `StudyBoardStateHolder` never depends on concrete storage.",
                    "Lines 34–46 model closed `StudyBoardUiState` with computed properties (`visibleTasks`, `doneCount`).",
                    "Lines 49–69 demonstrate constructor-injected composition, `private set` encapsulation, and immutable `.copy(...)` transitions.",
                    "Lines 72–82 render all states exhaustively just like a Jetpack Compose `@Composable` screen!",
                ),
                expectedOutput = """
                    [UI] Loading...
                    [UI] Tasks (1/2 done):
                      [x] Master Level 6 OOP
                      [ ] Finish Level 6 Quizzes
                    [UI] Tasks (1/2 done):
                      [x] Master Level 6 OOP
                """,
                androidExample = """
                    // Look at CodeMaster Academy's real `AcademyViewModel.kt`, `AcademyRepository.kt`, and `UiState.kt` —
                    // they use this exact constructor-injected Interface + Sealed UiState + Immutable Snapshot architecture!
                """,
                realWorldUseCase = "Production Android MVVM screens, Jetpack Compose state holders, and testable multi-layer architecture.",
                commonMistakes = listOf(
                    "Instantiating `LocalStudyTaskRepository()` inside `StudyBoardStateHolder` instead of injecting `: StudyTaskRepository` via the constructor (blocks unit testing!).",
                    "Putting UI framework `Context` or `TextView` references inside domain models or repositories.",
                ),
                debuggingGuide = listOf(
                    "To unit test `StudyBoardStateHolder` cleanly, pass a 5-line fake `StudyTaskRepository` into its constructor—zero Android framework required!",
                ),
                exerciseTitle = "Add a Fake Failing Repository Test",
                exercisePrompt = "Create `class EmptyStudyRepo : StudyTaskRepository` returning `emptyList()` for both methods and verify `StudyBoardStateHolder(EmptyStudyRepo())` renders `0/0 done`.",
                exerciseStarterCode = """
                    // Implement EmptyStudyRepo : StudyTaskRepository
                """,
                exerciseHint = "Override `loadTasks()` and `toggleComplete(taskId)` returning `emptyList()`.",
                exerciseSolution = """
                    class EmptyStudyRepo : StudyTaskRepository {
                        override fun loadTasks(): List<StudyTask> = emptyList()
                        override fun toggleComplete(taskId: String): List<StudyTask> = emptyList()
                    }
                """,
                miniProject = "Practical Project 8: Compare this pure-Kotlin state holder directly with `AcademyViewModel.kt` in CodeMaster Academy to see `StateFlow` wired in!",
                summary = listOf(
                    "Real Android MVVM architecture is built straight out of Level 6 OOP tools: `data class`, `sealed interface`, `interface`, constructor injection, and encapsulation.",
                    "Constructor injection enables effortless swapping of local, remote, and fake test repositories.",
                ),
                references = listOf("Android Docs: Guide to App Architecture (MVVM)"),
                topics = listOf(
                    "Android MVVM OOP Blueprint" to "Domain + Repository Interface + StateHolder + Sealed UiState.",
                    "Constructor Injection" to "Decoupling storage from UI state logic.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `StudyBoardStateHolder` accept `repository: StudyTaskRepository` (the interface) in its constructor instead of creating `LocalStudyTaskRepository()` inside?",
                        options = listOf(
                            "Interfaces take less RAM",
                            "Decouples ViewModel from concrete storage so real DB, network, or fake test repositories swap cleanly (Dependency Inversion)",
                            "Kotlin forbids creating objects inside classes",
                            "Required by `sealed`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Programming to an abstraction enables modular testing and clean architecture.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `main()`, why does the final `[UI] Tasks (1/2 done):` list show only `[x] Master Level 6 OOP` while still reporting `1/2 done`?",
                        options = listOf(
                            "Task T2 was deleted",
                            "`visibleTasks` filters completed items when `filterCompletedOnly == true`, while `doneCount` and `tasks.size` reflect all tasks",
                            "T2 failed to load",
                            "Bug in `toggleComplete`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Keeping raw `tasks` separate from computed `visibleTasks` preserves accurate totals while filtering display!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `StudyBoardUiState` combines all four OOP concepts—Encapsulation, Abstraction, Inheritance (`:` subtypes), and Polymorphism (`when` dispatch).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Modern Kotlin MVVM showcases OOP in everyday production practice.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What happens if `vm.onToggleTask(\"T1\")` is called BEFORE `vm.start()` while `currentState` is still `Loading`?",
                        options = listOf(
                            "Throws ClassCastException",
                            "`as? StudyBoardUiState.Content ?: return` safely ignores the tap until content is loaded",
                            "Forces `Loading` to crash",
                            "Creates a fake task",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Safe cast `as?` guards state transitions against mismatched lifecycle states.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which OOP tools appear inside `AndroidMvvmModelExample.kt`?",
                        options = listOf(
                            "`data class` immutable domain & state models",
                            "`interface` repository abstraction + concrete class implementation",
                            "`sealed interface` + `data object` for exhaustive `UiState`",
                            "`private set` encapsulation + computed properties",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All four Level 6 tools work together harmoniously in MVVM.",
                    ),
                ),
                previousLessonId = "kt-lesson-128",
                nextLessonId = "kt-lesson-130",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 31,
            title = "Real Android MVVM Model Example",
            description = "Practical Project 8: Combining Domain, Repository Interface, StateHolder, and Sealed UiState.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module32(): CourseModule {
        val modId = "kt-level-06-module-32"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-130",
                moduleId = modId,
                orderIndex = 32,
                title = "Level 6 Capstone: Clean OOP Domain Architecture",
                shortDescription = "Consolidate Encapsulation, Inheritance, Polymorphism, and Abstraction into a complete modular OOP design checklist.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Choose the right Kotlin type (`class`, `data class`, `enum class`, `sealed interface`, `object`, `value class`) for any requirement.",
                    "Audit classes for invariant protection, composition-first modularity, and SOLID polymorphism.",
                    "Reflect on all 8 practical Level 6 OOP projects completed.",
                ),
                introduction = "Across 32 modules of Level 6, you went from declaring your first `class` all the way to sealed banking transactions, interface delegation, and Android MVVM state architecture. Let's unify the complete Kotlin OOP decision guide!",
                theory = """
                    **Kotlin OOP Type Selection Guide:**
                    • Immutable data record needing `equals`/`copy`/`toString` -> **`data class`**
                    • Fixed set of constant values -> **`enum class`**
                    • Closed set of variants with different payloads -> **`sealed interface` / `sealed class`**
                    • Single shared stateless/registry instance -> **`object`**
                    • Single-property ID/unit with compile-time type safety -> **`@JvmInline value class`**
                    • Capability contract / testable repository boundary -> **`interface`** (plus `by` delegation)
                    • Shared state + template skeleton -> **`abstract class`**
                    • Rich stateful entity protecting private invariants -> **`class`** (`private set` + `init` guards)
                """,
                definitions = listOf(
                    "SOLID OOP Design" to "Engineering guidelines (Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion) applied cleanly in Kotlin.",
                ),
                syntax = """
                    // Selecting clean Kotlin constructs intentionally:
                    @JvmInline value class AccountId(val raw: String)
                    sealed interface SettlementStatus { data object Settled : SettlementStatus; data class Failed(val reason: String) : SettlementStatus }
                    interface SettlementGateway { fun settle(accountId: AccountId, cents: Long): SettlementStatus }
                """,
                syntaxSymbols = listOf(
                    "sealed + interface + value class" to "Idiomatic modern Kotlin domain modeling triad.",
                ),
                codeTitle = "Capstone Showcase: Type-Safe Domain + Sealed + Polymorphic Gateway",
                filePath = "src/main/kotlin/level06/OopArchitectureCapstone.kt",
                projectSetupNotes = "Final Level 6 synthesis file integrating `value class`, `data class`, `sealed interface`, `interface`, and `object`.",
                sourceCode = """
                    @JvmInline
                    value class MemberCode(val value: String) {
                        init { require(value.isNotBlank()) }
                    }

                    sealed interface PaymentOutcome {
                        data class Approved(val receiptCode: String) : PaymentOutcome
                        data class Declined(val reason: String) : PaymentOutcome
                    }

                    interface PaymentProcessor {
                        val providerName: String
                        fun charge(member: MemberCode, amountCents: Long): PaymentOutcome
                    }

                    class InstantUpiProcessor : PaymentProcessor {
                        override val providerName: String = "UPI-Instant"
                        override fun charge(member: MemberCode, amountCents: Long): PaymentOutcome =
                            if (amountCents <= 0) PaymentOutcome.Declined("Amount must be positive")
                            else PaymentOutcome.Approved("UPI-${'$'}{member.value}-${'$'}amountCents")
                    }

                    class CheckoutCoordinator(private val processor: PaymentProcessor) {
                        fun completePurchase(member: MemberCode, amountCents: Long): String =
                            when (val outcome = processor.charge(member, amountCents)) {
                                is PaymentOutcome.Approved ->
                                    "[${'$'}{processor.providerName}] Paid! Receipt=${'$'}{outcome.receiptCode}"
                                is PaymentOutcome.Declined ->
                                    "[${'$'}{processor.providerName}] Declined: ${'$'}{outcome.reason}"
                            }
                    }

                    fun main() {
                        val coordinator = CheckoutCoordinator(InstantUpiProcessor())
                        println(coordinator.completePurchase(MemberCode("MEM-09"), 49900))
                        println(coordinator.completePurchase(MemberCode("MEM-09"), -100))
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 protect `MemberCode` via `@JvmInline value class`.",
                    "Lines 6–9 define exhaustive `sealed interface PaymentOutcome`.",
                    "Lines 11–21 demonstrate Abstraction (`PaymentProcessor`) and Polymorphism (`InstantUpiProcessor`).",
                    "Lines 23–31 compose `PaymentProcessor` inside `CheckoutCoordinator` and match outcomes exhaustively.",
                ),
                expectedOutput = """
                    [UPI-Instant] Paid! Receipt=UPI-MEM-09-49900
                    [UPI-Instant] Declined: Amount must be positive
                """,
                androidExample = """
                    // You now understand the complete architectural foundation behind CodeMaster Academy:
                    // `domain/model` (`CurriculumModels.kt`), `domain/repository` (`AcademyRepository.kt`),
                    // `data/repository` (`LocalAcademyRepository.kt`), and `ui/AcademyViewModel.kt`!
                """,
                realWorldUseCase = "Production fintech gateways, modular Android apps, KMP shared business cores, and technical architecture interviews.",
                commonMistakes = listOf(
                    "Defaulting to `class` + public `var`s for everything instead of picking `data class`, `enum`, `sealed`, `value class`, or `interface` deliberately.",
                    "Hardcoding concrete `InstantUpiProcessor()` inside `CheckoutCoordinator` instead of constructor-injecting `: PaymentProcessor`.",
                ),
                debuggingGuide = listOf(
                    "Review every new class with 3 questions: (1) Should this be immutable `data class` / `sealed`? (2) Are invariants enforced in `init` / `private set`? (3) Should dependencies pass via interfaces?",
                ),
                exerciseTitle = "Add a MockCardProcessor Implementation",
                exercisePrompt = "Implement `class MockCardProcessor : PaymentProcessor` declining amounts `> 100_000` cents with `\"Card limit exceeded\"`.",
                exerciseStarterCode = """
                    // Implement MockCardProcessor : PaymentProcessor
                """,
                exerciseHint = "Return `PaymentOutcome.Declined(\"Card limit exceeded\")` when `amountCents > 100_000`, else `Approved(...)`.",
                exerciseSolution = """
                    class MockCardProcessor : PaymentProcessor {
                        override val providerName: String = "MockCard"
                        override fun charge(member: MemberCode, amountCents: Long): PaymentOutcome =
                            if (amountCents > 100_000) {
                                PaymentOutcome.Declined("Card limit exceeded")
                            } else {
                                PaymentOutcome.Approved("CARD-${'$'}{member.value}-${'$'}amountCents")
                            }
                    }
                """,
                miniProject = "Level 6 Capstone Complete! You have built Student, Bank Account, Library, Employee, Vehicle, Shopping Cart, Banking Transaction, and Android MVVM OOP systems.",
                summary = listOf(
                    "Congratulations! All 32 modules of Level 6 (Object-Oriented Programming) and all 130 lessons across Levels 1–6 are complete!",
                    "Upcoming Levels 7–46 remain outlined in the curriculum roadmap for future batches.",
                ),
                references = listOf("Kotlin Docs: Classes, Objects, Interfaces, Sealed Types"),
                topics = listOf(
                    "Kotlin OOP Decision Matrix" to "Choosing `class`, `data class`, `enum`, `sealed`, `object`, `value class`, and `interface`.",
                    "Four Pillars Synthesis" to "Combining Encapsulation, Abstraction, Inheritance, and Polymorphism cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Kotlin construct best models a closed set of outcomes (`Approved(receipt)` vs `Declined(reason)`) carrying different data?",
                        options = listOf("`enum class`", "`sealed interface` / `sealed class`", "`@JvmInline value class`", "`open class`"),
                        correctIndices = setOf(1),
                        explanation = "Sealed hierarchies model closed unions whose variants hold distinct payloads.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Kotlin construct prevents accidentally swapping `MemberCode` with `OrderCode` with minimal heap overhead?",
                        options = listOf("`typealias`", "`@JvmInline value class`", "`enum class`", "`object`"),
                        correctIndices = setOf(1),
                        explanation = "`@JvmInline value class` provides distinct compile-time types while inlining away wrapper allocations.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Dependency inversion via `CheckoutCoordinator(processor: PaymentProcessor)` lets unit tests plug in fake/mock payment processors without touching checkout code.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Constructor-injected interfaces make domain coordinators cleanly testable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `coordinator.completePurchase(MemberCode(\"MEM-09\"), -100)` return?",
                        options = listOf(
                            "[UPI-Instant] Paid! Receipt=UPI-MEM-09--100",
                            "[UPI-Instant] Declined: Amount must be positive",
                            "Throws IllegalArgumentException",
                            "null",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`amountCents <= 0` returns `PaymentOutcome.Declined(\"Amount must be positive\")` cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all four OOP pillars reinforced across Level 6:",
                        options = listOf(
                            "Encapsulation (`private set`, `init`, private collections)",
                            "Abstraction (`interface`, `abstract class` contracts)",
                            "Inheritance (`open`, `override`, `sealed` hierarchies)",
                            "Polymorphism (dynamic dispatch across subtypes)",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All four pillars work together throughout idiomatic Kotlin.",
                    ),
                ),
                previousLessonId = "kt-lesson-129",
                nextLessonId = null,
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 32,
            title = "Capstone: Clean OOP Domain Architecture",
            description = "Unifying all 4 OOP pillars, Kotlin type selection matrix, and capstone checkout architecture.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
