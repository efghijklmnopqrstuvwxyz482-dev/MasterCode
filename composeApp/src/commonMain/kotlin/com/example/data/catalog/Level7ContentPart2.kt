package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level7ContentPart2 {

    fun buildModules10To18(): List<CourseModule> = listOf(
        module10(),
        module11(),
        module12(),
        module13(),
        module14(),
        module15(),
        module16(),
        module17(),
        module18(),
    )

    private fun module10(): CourseModule {
        val modId = "kt-level-07-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-140",
                moduleId = modId,
                orderIndex = 10,
                title = "lateinit Properties",
                shortDescription = "Defer non-null `var` initialization safely when frameworks inject dependencies after instantiation, while avoiding `UninitializedPropertyAccessException`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Use `lateinit var` only for framework lifecycle or dependency injection.",
                    "Remember all four `lateinit` restrictions (no `val`, no nullable, no primitives, no custom accessors).",
                    "Check `::prop.isInitialized` safely when needed.",
                ),
                introduction = "Sometimes you cannot supply a non-null property inside the constructor—such as `@Inject` fields in Android Activities/Services or `@Before` test fixtures. `lateinit` acts as a promise to the compiler: 'I will assign this before reading it.'",
                theory = """
                    Four strict rules of `lateinit`:
                    1. Must be **`var`** (cannot be `val`).
                    2. Must be **non-nullable** (use `var x: T? = null` instead if null is valid).
                    3. Must NOT be a **JVM primitive type** (`Int`, `Double`, `Boolean`, etc. are forbidden; `lateinit var count: Int` fails to compile!).
                    4. Must NOT have custom `get()`/`set()` accessors.
                    Wait: in regular Kotlin classes, prefer **constructor injection** over `lateinit` so initialization bugs become compile errors rather than runtime `UninitializedPropertyAccessException`.
                """,
                definitions = listOf(
                    "`lateinit`" to "Modifier deferring initialization of a non-null `var` reference property until after object construction.",
                    "`::prop.isInitialized`" to "Property-reference check verifying whether a `lateinit var` in the same enclosing class/file has been assigned.",
                ),
                syntax = """
                    class TestRunner {
                        lateinit var adapter: String
                        fun ready(): Boolean = ::adapter.isInitialized
                    }
                """,
                syntaxSymbols = listOf(
                    "::prop.isInitialized" to "Safe check accessible inside the class/file owning the `lateinit` property.",
                ),
                codeTitle = "lateinit Lifecycle & isInitialized Guard",
                filePath = "src/main/kotlin/level07/LateinitDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    class DependencyHost {
                        lateinit var analyticsTag: String

                        fun attach(tag: String) {
                            analyticsTag = tag.trim()
                        }

                        fun logEvent(name: String): String {
                            if (!::analyticsTag.isInitialized) return "[DETACHED] ${'$'}name"
                            return "[${'$'}analyticsTag] ${'$'}name"
                        }
                    }

                    fun main() {
                        val host = DependencyHost()
                        println(host.logEvent("app_start"))
                        host.attach("CodeMasterProd")
                        println(host.logEvent("lesson_opened"))
                    }
                """,
                lineByLine = listOf(
                    "`analyticsTag` starts uninitialized without needing `String?` null checks everywhere later.",
                    "`::analyticsTag.isInitialized` checks cleanly before reading inside `logEvent`.",
                    "Once `attach(...)` assigns `analyticsTag`, subsequent calls read it directly.",
                ),
                expectedOutput = """
                    [DETACHED] app_start
                    [CodeMasterProd] lesson_opened
                """,
                androidExample = """
                    // Android JUnit / Hilt Pattern:
                    // @Before fun setup() { dispatcher = StandardTestDispatcher() }
                    // Prefer constructor injection in ViewModels and use `lateinit var` only for `@Before`/Android framework entry points!
                """,
                realWorldUseCase = "JUnit `@Before` test setups, Hilt field injection in Activities/BroadcastReceivers, and Android ViewBinding lifecycle fields.",
                commonMistakes = listOf(
                    "Writing `lateinit var retryCount: Int` (primitives are disallowed on JVM—use `var retryCount: Int = 0` or `Delegates.notNull<Int>()`).",
                    "Using `lateinit` to dodge fixing messy constructor dependencies.",
                ),
                debuggingGuide = listOf(
                    "When seeing `UninitializedPropertyAccessException`, verify lifecycle hook order (`onCreate` / `@Before`) ran before accessing the property.",
                ),
                exerciseTitle = "Guard a lateinit Formatter",
                exercisePrompt = "Create `class ReportPrinter` with `private lateinit var header: String`, `fun configure(h: String)`, and `fun render(): String` checking `::header.isInitialized`.",
                exerciseStarterCode = """
                    class ReportPrinter {
                        // Add private lateinit var header: String and configure/render methods
                    }
                """,
                exerciseHint = "Return `\"Unconfigured\"` when `!::header.isInitialized`.",
                exerciseSolution = """
                    class ReportPrinter {
                        private lateinit var header: String
                        fun configure(h: String) { header = h }
                        fun render(): String = if (::header.isInitialized) header else "Unconfigured"
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`lateinit` requires `var`, non-null, non-primitive, and no custom accessors.",
                    "Prefer constructor parameters or `by lazy` over `lateinit` whenever possible.",
                ),
                references = listOf("Kotlin Docs: Late-Initialized Properties"),
                topics = listOf(
                    "Four lateinit Rules" to "`var`, non-null, non-primitive, and no custom accessors.",
                    "`::prop.isInitialized`" to "Checking initialization state safely inside the declaring scope.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which `lateinit` declaration is ILLEGAL in Kotlin?",
                        options = listOf(
                            "`lateinit var name: String`",
                            "`lateinit var age: Int`",
                            "`private lateinit var repo: Any`",
                            "`lateinit var list: List<String>`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Primitive types (`Int`, `Double`, `Boolean`, etc.) cannot be marked `lateinit`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What exception is thrown if a `lateinit` property is read before assignment?",
                        options = listOf(
                            "`NullPointerException`",
                            "`UninitializedPropertyAccessException`",
                            "`IllegalStateException`",
                            "`ClassCastException`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin throws `UninitializedPropertyAccessException` naming the exact uninitialized property.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `lateinit val config: String` is valid syntax.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `lateinit` works ONLY with `var`, never `val` (use `by lazy` for deferred `val`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `DependencyHost().logEvent(\"boot\")` return before `attach(...)` is called?",
                        options = listOf("[DETACHED] boot", "[null] boot", "Throws exception", "Empty string"),
                        correctIndices = setOf(0),
                        explanation = "`!::analyticsTag.isInitialized` evaluates `true` and returns `\"[DETACHED] boot\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "If you need deferred non-null `val` semantics, which Kotlin feature should you choose instead of `lateinit`?",
                        options = listOf("`by lazy { ... }`", "`@JvmStatic`", "`nullable var`", "`const val`"),
                        correctIndices = setOf(0),
                        explanation = "`by lazy` provides read-only deferred computation on first access.",
                    ),
                ),
                previousLessonId = "kt-lesson-139",
                nextLessonId = "kt-lesson-141",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 10,
            title = "lateinit Properties",
            description = "Understand lateinit constraints, ::prop.isInitialized checks, and constructor-first preferences.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-07-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-141",
                moduleId = modId,
                orderIndex = 11,
                title = "Lazy Initialization",
                shortDescription = "Defer expensive `val` computations until first read with `by lazy`, thread-safety modes, and build the Lazy Configuration Loader.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Use `by lazy { ... }` to compute and cache heavy read-only values on demand.",
                    "Compare `SYNCHRONIZED`, `PUBLICATION`, and `NONE` `LazyThreadSafetyMode` options.",
                    "Build Project 10: Lazy Configuration Loader.",
                ),
                introduction = "Launching an Android app shouldn't parse heavy regexes, JSON schemas, or database metadata for features the user hasn't even opened yet. `by lazy` delays creation until the very first read—and caches the result forever.",
                theory = """
                    How `by lazy` works:
                    - Applies exclusively to **`val`** properties.
                    - Executes the lambda **once** on first read, caches the return value, and returns the cached reference on all future reads.
                    - Three `LazyThreadSafetyMode` modes:
                      1. `SYNCHRONIZED` (default): Double-checked locking; single initialization across threads.
                      2. `PUBLICATION`: Multiple threads may run the lambda concurrently, first finished value wins.
                      3. `NONE`: Zero synchronization overhead—ideal on Android's UI main thread when single-threaded!
                """,
                definitions = listOf(
                    "`by lazy`" to "Standard library property delegate computing a read-only `val` lazily on first access.",
                    "`LazyThreadSafetyMode.NONE`" to "Fast unsynchronized lazy mode recommended for single-threaded UI objects.",
                ),
                syntax = """
                    val config: AppConfig by lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
                        loadHeavyConfig()
                    }
                """,
                syntaxSymbols = listOf(
                    "by lazy { ... }" to "Delegates `getValue` to a `Lazy<T>` wrapper initialized on first access.",
                ),
                codeTitle = "Practical Project 10: Lazy Configuration Loader",
                filePath = "src/main/kotlin/level07/LazyConfigurationLoader.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 10 Responsibilities: `ConfigSource` supplies raw key/value settings; `LazyConfigLoader` delays parsing into `ConfigSnapshot` until `snapshot` is accessed, keeping startup instant.",
                sourceCode = """
                    package level07

                    data class ConfigSnapshot(val apiUrl: String, val maxRetries: Int, val featureFlags: Set<String>)

                    class LazyConfigLoader(private val rawProvider: () -> Map<String, String>) {
                        var loadCount: Int = 0
                            private set

                        val snapshot: ConfigSnapshot by lazy {
                            loadCount++
                            val raw = rawProvider()
                            ConfigSnapshot(
                                apiUrl = raw["apiUrl"] ?: "https://api.codemaster.dev",
                                maxRetries = raw["maxRetries"]?.toIntOrNull() ?: 3,
                                featureFlags = raw["flags"]?.split(",")?.map { it.trim() }?.toSet().orEmpty(),
                            )
                        }
                    }

                    fun main() {
                        val loader = LazyConfigLoader {
                            println("Parsing config disk/payload ONCE...")
                            mapOf("apiUrl" to "https://prod.codemaster.dev", "maxRetries" to "5", "flags" to "offline_mode, dark_ui")
                        }
                        println("Before access -> loadCount=${'$'}{loader.loadCount}")
                        println("First read -> ${'$'}{loader.snapshot.apiUrl}, flags=${'$'}{loader.snapshot.featureFlags}")
                        println("Second read -> maxRetries=${'$'}{loader.snapshot.maxRetries}, loadCount=${'$'}{loader.loadCount}")
                    }
                """,
                lineByLine = listOf(
                    "`LazyConfigLoader` constructs instantaneously without invoking `rawProvider()`.",
                    "Printing `loadCount` before reading `snapshot` outputs `0`.",
                    "Reading `loader.snapshot` executes the `lazy` lambda once (`loadCount == 1`), and subsequent reads return the cached `ConfigSnapshot` immediately.",
                ),
                expectedOutput = """
                    Before access -> loadCount=0
                    Parsing config disk/payload ONCE...
                    First read -> https://prod.codemaster.dev, flags=[offline_mode, dark_ui]
                    Second read -> maxRetries=5, loadCount=1
                """,
                androidExample = """
                    // Android Fragment/Activity/Database Singleton:
                    // val db by lazy(LazyThreadSafetyMode.NONE) { AcademyDatabase.getInstance(applicationContext) }
                """,
                realWorldUseCase = "App configuration loaders, compiled `Regex` patterns, formatters (`DateTimeFormatter`), and heavy Room/Retrofit initialization.",
                commonMistakes = listOf(
                    "Returning mutable state from `lazy` when an exception inside the lambda can retry on next access if unhandled—avoid throwing inside lazy blocks unless deliberate.",
                    "Trying to combine `by lazy` with `var` (disallowed).",
                ),
                debuggingGuide = listOf(
                    "Note: Inside `lazy { ... }`, if an exception is thrown on the first read, Kotlin retries initialization on the next read rather than caching the failure.",
                ),
                exerciseTitle = "Create a Lazy Compiled Regex Validator",
                exercisePrompt = "Add `val usernameRegex: Regex by lazy { Regex(\"^[a-z0-9_]{3,16}$\") }` inside `AccountValidator` and `fun isValid(name: String)`.",
                exerciseStarterCode = """
                    class AccountValidator {
                        // Add lazy usernameRegex and isValid function
                    }
                """,
                exerciseHint = "Use `val usernameRegex: Regex by lazy(LazyThreadSafetyMode.NONE) { ... }`.",
                exerciseSolution = """
                    class AccountValidator {
                        private val usernameRegex: Regex by lazy(LazyThreadSafetyMode.NONE) {
                            Regex("^[a-z0-9_]{3,16}${'$'}")
                        }
                        fun isValid(name: String): Boolean = usernameRegex.matches(name)
                    }
                """,
                miniProject = "Project 10 (`LazyConfigLoader` + `ConfigSnapshot`): Accepts a deferred raw provider lambda (`has-a` functional dependency), constructs `ConfigSnapshot` once on first `snapshot` read, and avoids startup cost when unused.",
                summary = listOf(
                    "`by lazy` applies to `val` properties, computes once on first access, and caches the result.",
                    "Use `LazyThreadSafetyMode.NONE` on single-threaded UI code to eliminate lock overhead.",
                ),
                references = listOf("Kotlin Docs: Delegated Properties — Lazy"),
                topics = listOf(
                    "Deferred `val` Caching" to "Running initialization once on demand and caching results.",
                    "`LazyThreadSafetyMode`" to "Choosing `SYNCHRONIZED`, `PUBLICATION`, or `NONE`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the default `LazyThreadSafetyMode` used by `by lazy { ... }`?",
                        options = listOf("`NONE`", "`PUBLICATION`", "`SYNCHRONIZED`", "`VOLATILE`"),
                        correctIndices = setOf(2),
                        explanation = "`by lazy` defaults to `LazyThreadSafetyMode.SYNCHRONIZED` for safe multi-threaded initialization.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `LazyConfigLoader`, what is `loader.loadCount` after reading `loader.snapshot` 5 times?",
                        options = listOf("0", "1", "5", "6"),
                        correctIndices = setOf(1),
                        explanation = "The `lazy` initializer executes strictly once on the first read and caches the `ConfigSnapshot`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `var token: String by lazy { ... }` compiles cleanly.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `Lazy<T>` only implements `getValue` (not `setValue`), so it works exclusively with `val`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When should you pass `LazyThreadSafetyMode.NONE`?",
                        options = listOf(
                            "Across background worker threads sharing a cache",
                            "When the property is guaranteed to be accessed strictly on a single thread (like Android's main UI thread)",
                            "To make the lambda run on every read",
                            "To bypass garbage collection",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`NONE` skips synchronization locks safely when single-threaded usage is guaranteed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What is the key difference between `lateinit var` and `by lazy`?",
                        options = listOf(
                            "`lateinit` requires a `var` assigned later; `by lazy` works on `val` and computes via a lambda on first read",
                            "`by lazy` only works on `Int`",
                            "`lateinit` caches values automatically via lambda",
                            "They are identical",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`by lazy` pairs self-contained initialization with `val`; `lateinit` defers external injection into `var`.",
                    ),
                ),
                previousLessonId = "kt-lesson-140",
                nextLessonId = "kt-lesson-142",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 11,
            title = "Lazy Initialization",
            description = "Defer heavy read-only computations with by lazy and build the Lazy Configuration Loader.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-07-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-142",
                moduleId = modId,
                orderIndex = 12,
                title = "Delegated Properties",
                shortDescription = "Understand the `by` property delegation mechanism under the hood (`getValue`, `setValue`, `KProperty<*>`, and `Map` delegation).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain what Kotlin generates when you write `val x by delegate`.",
                    "Delegate properties cleanly to a `Map<String, Any?>` or `MutableMap`.",
                    "Understand `ReadOnlyProperty` and `ReadWriteProperty` interfaces.",
                ),
                introduction = "Before writing custom delegates or using `Delegates.observable`, understand the simple engine underneath Kotlin's `by` keyword: it simply forwards every property read/write to `getValue()` and `setValue()` on another object.",
                theory = """
                    Behind `var count: Int by MyDelegate()`:
                    - The compiler stores a hidden delegate instance (`count${'$'}delegate`) and routes:
                      - `obj.count` -> `count${'$'}delegate.getValue(obj, ::count)`
                      - `obj.count = 5` -> `count${'$'}delegate.setValue(obj, ::count, 5)`
                    - Built-in Kotlin stdlib already defines `getValue`/`setValue` extensions on **`Map<String, Any?>`** and **`MutableMap<String, Any?>`**, letting dynamic JSON/config maps back typed properties directly!
                """,
                definitions = listOf(
                    "Property Delegation (`by`)" to "Delegating a property's `get`/`set` implementation to a reusable helper object implementing `getValue`/`setValue`.",
                    "`KProperty<*>`" to "Reflection metadata descriptor passed to delegates containing the property's `name`.",
                ),
                syntax = """
                    class DynamicUser(data: MutableMap<String, Any?>) {
                        var name: String by data
                        var role: String by data
                    }
                """,
                syntaxSymbols = listOf(
                    "by data" to "Reads/writes keys matching property names (`\"name\"`, `\"role\"`) inside `data`.",
                ),
                codeTitle = "Backing Typed Properties with Map Delegation & ::Delegate",
                filePath = "src/main/kotlin/level07/DelegatedPropertiesMap.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    class BundlePayload(private val raw: MutableMap<String, Any?>) {
                        var title: String by raw
                        var maxAttempts: Int by raw

                        fun inspect(): String = "title=${'$'}title, maxAttempts=${'$'}maxAttempts, rawKeys=${'$'}{raw.keys}"
                    }

                    class ProfileSummary {
                        var alias: String = "Learner"
                        var displayName: String by ::alias // Property-to-property delegation!
                    }

                    fun main() {
                        val map = mutableMapOf<String, Any?>("title" to "Kotlin Level 7", "maxAttempts" to 3)
                        val payload = BundlePayload(map)
                        println(payload.inspect())
                        payload.maxAttempts = 5
                        println("Updated map entry: ${'$'}{map["maxAttempts"]}")

                        val summary = ProfileSummary()
                        summary.displayName = "ProCoder"
                        println("Alias via ::alias delegation = ${'$'}{summary.alias}")
                    }
                """,
                lineByLine = listOf(
                    "`title by raw` and `maxAttempts by raw` forward property reads/writes to keys `\"title\"` and `\"maxAttempts\"` inside `raw`.",
                    "Mutating `payload.maxAttempts = 5` mutates `map[\"maxAttempts\"]` directly.",
                    "`var displayName: String by ::alias` delegates one property directly to another—a clean trick for deprecating/renaming API fields without duplicating storage!",
                ),
                expectedOutput = """
                    title=Kotlin Level 7, maxAttempts=3, rawKeys=[title, maxAttempts]
                    Updated map entry: 5
                    Alias via ::alias delegation = ProCoder
                """,
                androidExample = """
                    // Android Compatibility Rename Pattern:
                    // @Deprecated("Use lessonCount", ReplaceWith("lessonCount"))
                    // val totalItems: Int by ::lessonCount
                """,
                realWorldUseCase = "Renaming deprecated properties cleanly (`by ::newProp`), dynamic key-value config wrappers, and reusable validation delegates.",
                commonMistakes = listOf(
                    "Accessing a `Map`-delegated property when its key is missing -> throws `NoSuchElementException` at runtime!",
                ),
                debuggingGuide = listOf(
                    "When delegating to a `Map`, ensure all expected keys exist before property access or wrap nullable keys cleanly.",
                ),
                exerciseTitle = "Create a Deprecated Alias via Property Delegation",
                exercisePrompt = "Rename `oldTitle` cleanly to `heading` inside `CourseCard` using `var oldTitle: String by ::heading`.",
                exerciseStarterCode = """
                    class CourseCard(var heading: String) {
                        // Forward oldTitle to heading
                    }
                """,
                exerciseHint = "Write `var oldTitle: String by ::heading`.",
                exerciseSolution = """
                    class CourseCard(var heading: String) {
                        var oldTitle: String by ::heading
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Delegated properties forward reads/writes to `getValue` and `setValue` operators.",
                    "Kotlin supports delegating directly to `Map`, `MutableMap`, and sibling properties (`by ::otherProp`).",
                ),
                references = listOf("Kotlin Docs: Delegated Properties"),
                topics = listOf(
                    "`getValue` / `setValue` Mechanics" to "How `by` compiles property access to delegate method calls.",
                    "`Map` & `::prop` Delegation" to "Built-in map storage and zero-boilerplate property forwarding.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which operator functions must a mutable `var` property delegate provide?",
                        options = listOf(
                            "`read` and `write`",
                            "`getValue` and `setValue`",
                            "`invoke` and `assign`",
                            "`load` and `save`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Mutable `var` delegates implement both `operator fun getValue(...)` and `operator fun setValue(...)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "With `val p = BundlePayload(mutableMapOf(\"title\" to \"A\", \"maxAttempts\" to 2))`, what does `map[\"maxAttempts\"]` equal after `p.maxAttempts = 9`?",
                        options = listOf("2", "9", "null", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`by raw` writes directly into the backing `MutableMap` under key `\"maxAttempts\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `var oldName: String by ::newName` forwards reads and writes of `oldName` to `newName` without allocating duplicate storage.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Kotlin supports delegating directly to another property reference (`::newName`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `BundlePayload` attempts to read `payload.title` when key `\"title\"` is missing from `raw`?",
                        options = listOf(
                            "Returns empty string",
                            "Throws `NoSuchElementException`",
                            "Returns null",
                            "Inserts default key",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`Map.getValue` uses `getOrElseNullable` / `withDefault`, throwing `NoSuchElementException` when missing.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does the `KProperty<*>` argument passed to `getValue(thisRef, property)` tell the delegate?",
                        options = listOf(
                            "The property's metadata, including `property.name`",
                            "Thread priority",
                            "Android API level",
                            "Garbage collection metrics",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`property.name` lets a single delegate work across differently named properties dynamically.",
                    ),
                ),
                previousLessonId = "kt-lesson-141",
                nextLessonId = "kt-lesson-143",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 12,
            title = "Delegated Properties",
            description = "Understand property delegation mechanics, Map backing, and ::property forwarding.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-07-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-143",
                moduleId = modId,
                orderIndex = 13,
                title = "Observable and Vetoable Delegates",
                shortDescription = "React to property changes with `Delegates.observable`, reject invalid assignments with `Delegates.vetoable`, and build the Product Inventory System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Use `Delegates.observable(initial) { prop, old, new -> ... }` for change notifications.",
                    "Use `Delegates.vetoable(initial) { prop, old, new -> ... }` to accept or reject assignments.",
                    "Build Project 4: Product Inventory System using observable alerts and vetoable invariants.",
                ),
                introduction = "Suppose you want to trigger an audit log whenever stock drops OR reject a negative price assignment before it ever touches memory. `kotlin.properties.Delegates` ships both behaviors out of the box.",
                theory = """
                    Compare the two `Delegates` helpers:
                    - **`Delegates.observable(initial) { prop, old, new -> ... }`**: Assignment ALWAYS succeeds first; lambda runs AFTER `field` updates to emit logs or UI callbacks.
                    - **`Delegates.vetoable(initial) { prop, old, new -> Boolean }`**: Lambda runs BEFORE assignment! Returning **`true`** commits `new`; returning **`false`** keeps `old` unchanged!
                    - Also note `Delegates.notNull<T>()`: a `lateinit` alternative that supports primitive types like `Int` or `Boolean`.
                """,
                definitions = listOf(
                    "`Delegates.observable`" to "Delegate invoking an after-change callback `(property, oldValue, newValue) -> Unit` on every write.",
                    "`Delegates.vetoable`" to "Delegate invoking a guard predicate returning `true` to commit the write or `false` to reject it.",
                ),
                syntax = """
                    import kotlin.properties.Delegates

                    var stock: Int by Delegates.vetoable(10) { _, _, new -> new >= 0 }
                    var status: String by Delegates.observable("IN_STOCK") { _, old, new ->
                        println("Status changed: ${'$'}old -> ${'$'}new")
                    }
                """,
                syntaxSymbols = listOf(
                    "-> new >= 0" to "Predicate returning `true` to accept the assignment or `false` to ignore it.",
                ),
                codeTitle = "Practical Project 4: Product Inventory System",
                filePath = "src/main/kotlin/level07/ProductInventorySystem.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 4 Responsibilities: `InventoryItem` guards price (`>= 1`) and quantity (`>= 0`) using `vetoable`, triggers low-stock warnings via `observable`, and `WarehouseCatalog` manages SKUs.",
                sourceCode = """
                    package level07

                    import kotlin.properties.Delegates

                    class InventoryItem(
                        val sku: String,
                        val title: String,
                        initialPriceCents: Int,
                        initialStock: Int,
                    ) {
                        val alerts = mutableListOf<String>()

                        var priceCents: Int by Delegates.vetoable(initialPriceCents.coerceAtLeast(1)) { _, old, new ->
                            if (new < 1) {
                                alerts += "Rejected invalid price ${'$'}new for ${'$'}sku (kept ${'$'}old)"
                                false
                            } else true
                        }

                        var stockQty: Int by Delegates.observable(initialStock.coerceAtLeast(0)) { _, old, new ->
                            if (new < 5 && old >= 5) {
                                alerts += "LOW STOCK WARNING [${'$'}sku]: dropped ${'$'}old -> ${'$'}new"
                            }
                        }

                        fun sell(units: Int): Boolean {
                            if (units <= 0 || units > stockQty) return false
                            stockQty -= units
                            return true
                        }
                    }

                    fun main() {
                        val keyboard = InventoryItem("KB-01", "Mechanical Keyboard", 8900, 7)
                        keyboard.priceCents = -200 // Vetoed!
                        keyboard.sell(4) // Drops from 7 -> 3, fires observable low-stock alert
                        println("Price=${'$'}{keyboard.priceCents}c, Stock=${'$'}{keyboard.stockQty}")
                        keyboard.alerts.forEach { println(it) }
                    }
                """,
                lineByLine = listOf(
                    "`priceCents` uses `Delegates.vetoable`, refusing `-200` and recording a diagnostic message while keeping `8900` intact.",
                    "`stockQty` uses `Delegates.observable` to detect crossing below threshold `5` (`old >= 5 && new < 5`).",
                    "`sell(4)` updates `stockQty` from `7` to `3`, firing the low-stock warning automatically.",
                ),
                expectedOutput = """
                    Price=8900c, Stock=3
                    Rejected invalid price -200 for KB-01 (kept 8900)
                    LOW STOCK WARNING [KB-01]: dropped 7 -> 3
                """,
                androidExample = """
                    // View/Adapter Invalidator Pattern:
                    // var items: List<LessonUi> by Delegates.observable(emptyList()) { _, old, new ->
                    //     if (old != new) notifyDataChanged()
                    // }
                """,
                realWorldUseCase = "Inventory management, live pricing guards, legacy adapter diff notifications, and analytics change listeners.",
                commonMistakes = listOf(
                    "Confusing execution timing: `observable` runs *after* `new` is saved; `vetoable` runs *before* `new` is saved.",
                    "Writing `Delegates.vetoable(initial)` without ensuring the *initial* value itself satisfies the invariant (`initial` skips the lambda!).",
                ),
                debuggingGuide = listOf(
                    "Remember that the `initialValue` passed to `observable`/`vetoable` does NOT trigger the callback—only subsequent writes do.",
                ),
                exerciseTitle = "Create a Vetoable Percentage",
                exercisePrompt = "Define `var discountPercent: Int by Delegates.vetoable(0) { _, _, new -> new in 0..50 }` and test assigning `30` then `80`.",
                exerciseStarterCode = """
                    import kotlin.properties.Delegates
                    class CartPromo {
                        // Add vetoable discountPercent 0..50
                    }
                """,
                exerciseHint = "Return `new in 0..50` from the `vetoable` lambda.",
                exerciseSolution = """
                    import kotlin.properties.Delegates
                    class CartPromo {
                        var discountPercent: Int by Delegates.vetoable(0) { _, _, new -> new in 0..50 }
                    }
                """,
                miniProject = "Project 4 (`InventoryItem`): Protects `priceCents` (`vetoable`) and monitors `stockQty` (`observable`) to track invalid price attempts and low-stock threshold crossings cleanly.",
                summary = listOf(
                    "`observable` runs after assignment for side effects/notifications.",
                    "`vetoable` runs before assignment and commits only when the predicate returns `true`.",
                ),
                references = listOf("Kotlin Docs: Standard Delegates — Observable & Vetoable"),
                topics = listOf(
                    "`Delegates.observable`" to "Post-write callbacks receiving property metadata, old value, and new value.",
                    "`Delegates.vetoable`" to "Pre-write validation gates rejecting invalid assignments cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens when a `Delegates.vetoable` lambda returns `false`?",
                        options = listOf(
                            "Throws `IllegalArgumentException`",
                            "Rejects the write and keeps the previous property value intact",
                            "Sets the property to `null`",
                            "Reverts the whole object",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Returning `false` vetoes the assignment so the previous value remains.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Passing `initialStock = 2` into `Delegates.observable(2)` triggers the observable callback on construction.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Only reassignments after construction invoke the `observable` or `vetoable` callback.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "After `val k = InventoryItem(\"K\", \"Key\", 500, 10); k.priceCents = -10; k.priceCents = 600`, what is `k.priceCents`?",
                        options = listOf("-10", "500", "600", "0"),
                        correctIndices = setOf(2),
                        explanation = "`-10` is vetoed (kept `500`), then `600 >= 1` succeeds so `priceCents` becomes `600`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which stdlib delegate supports deferred non-null initialization on a primitive `Int`?",
                        options = listOf("`lateinit var x: Int`", "`Delegates.notNull<Int>()`", "`by lazy` on `var`", "`Delegates.primitive()`"),
                        correctIndices = setOf(1),
                        explanation = "`Delegates.notNull<Int>()` works where `lateinit var` fails on primitives.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why did `InventoryItem` wrap `initialPriceCents.coerceAtLeast(1)` on initialization?",
                        options = listOf(
                            "Because `Delegates.vetoable` does not validate its `initialValue` argument automatically",
                            "To convert Int to Long",
                            "Because `vetoable` fails on positive ints",
                            "To trigger an alert immediately",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Validating the initial seed closes the gap since `vetoable` only intercepts writes.",
                    ),
                ),
                previousLessonId = "kt-lesson-142",
                nextLessonId = "kt-lesson-144",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 13,
            title = "Observable and Vetoable Delegates",
            description = "Track property changes with observable, reject bad writes with vetoable, and build Product Inventory.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-07-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-144",
                moduleId = modId,
                orderIndex = 14,
                title = "Custom Property Delegates",
                shortDescription = "Build Project 9: reusable custom property delegates using `ReadWriteProperty`, `operator fun getValue/setValue`, and `provideDelegate`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Implement `ReadOnlyProperty<T, V>` and `ReadWriteProperty<T, V>` cleanly.",
                    "Write reusable `BoundedInt` and `TrimmedNonBlank` custom delegates.",
                    "Know when `provideDelegate` helps validate property compatibility at creation time.",
                ),
                introduction = "Copying the exact same trimming or range-clamping `set(value)` across 15 properties violates DRY. Custom property delegates package that reusable getter/setter behavior into one composable building block.",
                theory = """
                    Custom delegates follow a clean contract:
                    - Implement `ReadOnlyProperty<ThisRef, Value>` (for `val`) or `ReadWriteProperty<ThisRef, Value>` (for `var`) from `kotlin.properties`—or define matching `operator fun getValue` / `operator fun setValue` directly.
                    - Each delegated property gets its own delegate object instance, holding that property's private value cleanly.
                    - Bonus: **`provideDelegate`** lets a factory inspect `property.name` / annotations when the enclosing class is constructed (before first `getValue`!).
                """,
                definitions = listOf(
                    "`ReadWriteProperty<T, V>`" to "Standard library interface requiring `getValue(thisRef: T, property: KProperty<*>): V` and `setValue(...)`.",
                    "`provideDelegate`" to "Optional operator hook invoked once when binding a delegate to a property during class instantiation.",
                ),
                syntax = """
                    class TrimmedString(initial: String) : ReadWriteProperty<Any?, String> {
                        private var stored: String = initial.trim()
                        override fun getValue(thisRef: Any?, property: KProperty<*>) = stored
                        override fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
                            stored = value.trim()
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    ": ReadWriteProperty<Any?, String>" to "Standard typed delegate contract compatible with any enclosing `var` of type `String`.",
                ),
                codeTitle = "Practical Project 9: Reusable Custom Property Delegates",
                filePath = "src/main/kotlin/level07/CustomPropertyDelegate.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 9 Responsibilities: `TrimmedString` sanitizes string fields; `ClampedRangeInt` enforces `[min, max]` invariants with `property.name` diagnostics; `CourseConfig` composes both delegates.",
                sourceCode = """
                    package level07

                    import kotlin.properties.ReadWriteProperty
                    import kotlin.reflect.KProperty

                    class TrimmedString(initial: String) : ReadWriteProperty<Any?, String> {
                        private var current: String = initial.trim()
                        override fun getValue(thisRef: Any?, property: KProperty<*>): String = current
                        override fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
                            current = value.trim()
                        }
                    }

                    class ClampedInt(
                        initial: Int,
                        private val min: Int,
                        private val max: Int,
                    ) : ReadWriteProperty<Any?, Int> {
                        private var current: Int = initial.coerceIn(min, max)
                        override fun getValue(thisRef: Any?, property: KProperty<*>): Int = current
                        override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int) {
                            val clamped = value.coerceIn(min, max)
                            if (clamped != value) {
                                println("Clamped '${'$'}{property.name}' from ${'$'}value to ${'$'}clamped")
                            }
                            current = clamped
                        }
                    }

                    class CourseDraft {
                        var title: String by TrimmedString("  Kotlin Generics  ")
                        var passingScore: Int by ClampedInt(70, min = 50, max = 100)
                    }

                    fun main() {
                        val draft = CourseDraft()
                        println("Initial: '${'$'}{draft.title}', pass=${'$'}{draft.passingScore}")
                        draft.title = "   Null Safety   "
                        draft.passingScore = 120
                        println("Updated: '${'$'}{draft.title}', pass=${'$'}{draft.passingScore}")
                    }
                """,
                lineByLine = listOf(
                    "`TrimmedString` sanitizes initial value in `current = initial.trim()` and all writes in `setValue`.",
                    "`ClampedInt` accepts bounds `(min, max)` and uses `property.name` to print a clear diagnostic whenever clamping triggers.",
                    "`CourseDraft` reuses both delegates declaratively in two one-line declarations.",
                ),
                expectedOutput = """
                    Initial: 'Kotlin Generics', pass=70
                    Clamped 'passingScore' from 120 to 100
                    Updated: 'Null Safety', pass=100
                """,
                androidExample = """
                    // Android SavedStateHandle / SharedPreferences Custom Delegate:
                    // class SavedStateString(private val handle: SavedStateHandle, private val default: String) : ReadWriteProperty<Any?, String> { ... }
                    // Makes ViewModel process-death survival as clean as `var query by SavedStateString(savedStateHandle, "")`!
                """,
                realWorldUseCase = "Android `SavedStateHandle` persistence, `SharedPreferences`/DataStore wrappers, clamping, and defensive string normalization.",
                commonMistakes = listOf(
                    "Forgetting `operator` when writing `getValue`/`setValue` manually without extending `ReadWriteProperty`.",
                    "Sharing a single mutable delegate instance across two properties (`val d = TrimmedString(\"\"); var a by d; var b by d`)—causing them to overwrite each other!",
                ),
                debuggingGuide = listOf(
                    "Ensure every delegated property constructs its own delegate instance (`by TrimmedString(...)`) unless shared state is strictly intended.",
                ),
                exerciseTitle = "Create a NonNegativeDouble Delegate",
                exercisePrompt = "Write `class NonNegativeDouble(initial: Double)` implementing `ReadWriteProperty<Any?, Double>` clamping negative writes to `0.0`.",
                exerciseStarterCode = """
                    import kotlin.properties.ReadWriteProperty
                    import kotlin.reflect.KProperty
                    class NonNegativeDouble(initial: Double) : ReadWriteProperty<Any?, Double> {
                        // Implement getValue and setValue
                        private var v = initial.coerceAtLeast(0.0)
                        override fun getValue(thisRef: Any?, property: KProperty<*>) = v
                        override fun setValue(thisRef: Any?, property: KProperty<*>, value: Double) { }
                    }
                """,
                exerciseHint = "In `setValue`, write `v = value.coerceAtLeast(0.0)`.",
                exerciseSolution = """
                    import kotlin.properties.ReadWriteProperty
                    import kotlin.reflect.KProperty
                    class NonNegativeDouble(initial: Double) : ReadWriteProperty<Any?, Double> {
                        private var v = initial.coerceAtLeast(0.0)
                        override fun getValue(thisRef: Any?, property: KProperty<*>): Double = v
                        override fun setValue(thisRef: Any?, property: KProperty<*>, value: Double) {
                            v = value.coerceAtLeast(0.0)
                        }
                    }
                """,
                miniProject = "Project 9 (`TrimmedString` + `ClampedInt` + `CourseDraft`): `ReadWriteProperty` delegates eliminate boilerplate `get()`/`set()` duplication and leverage `KProperty<*>` metadata for diagnostics.",
                summary = listOf(
                    "Extend `ReadOnlyProperty` or `ReadWriteProperty` for strongly typed reusable custom delegates.",
                    "Always allocate a fresh delegate instance per property so states don't collide.",
                ),
                references = listOf("Kotlin Docs: Delegated Properties — Implementation Requirements"),
                topics = listOf(
                    "`ReadWriteProperty` Contract" to "Implementing typed `getValue` and `setValue` cleanly.",
                    "Android `SavedStateHandle` Delegates" to "Packaging process-death or preference persistence into one-line declarations.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which two standard interfaces simplify creating custom property delegates in `kotlin.properties`?",
                        options = listOf(
                            "`Getter` and `Setter`",
                            "`ReadOnlyProperty` and `ReadWriteProperty`",
                            "`Observable` and `Vetoable`",
                            "`PropertyRef` and `BackingSlot`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`ReadOnlyProperty` handles `val`, and `ReadWriteProperty` handles `var` with full type safety.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is `draft.passingScore` after setting `draft.passingScore = 10` on `ClampedInt(70, 50, 100)`?",
                        options = listOf("10", "50", "70", "100"),
                        correctIndices = setOf(1),
                        explanation = "`10.coerceIn(50, 100)` clamps `10` up to the minimum `50`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Reusing one stateful `TrimmedString` object instance across two `var` properties makes both properties share the exact same underlying variable.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Unless each property gets its own `TrimmedString(...)` instance, both delegate calls read/write the same `current` field.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "When writing a custom delegate WITHOUT extending `ReadOnlyProperty`, what keyword is required on `getValue`?",
                        options = listOf("`inline`", "`operator`", "`infix`", "`override`"),
                        correctIndices = setOf(1),
                        explanation = "Property delegation relies on Kotlin's `operator fun getValue` / `operator fun setValue` convention.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When is `provideDelegate` useful over plain `getValue`/`setValue`?",
                        options = listOf(
                            "When you want to check property names/annotations eagerly during class instantiation",
                            "To bypass Kotlin null safety",
                            "To convert `val` to `var`",
                            "To make classes `data` classes",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`provideDelegate` executes once at binding time during object construction.",
                    ),
                ),
                previousLessonId = "kt-lesson-143",
                nextLessonId = "kt-lesson-145",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 14,
            title = "Custom Property Delegates",
            description = "Build reusable custom ReadWriteProperty delegates and eliminate getter/setter boilerplate.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-07-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-145",
                moduleId = modId,
                orderIndex = 15,
                title = "Data Classes Advanced",
                shortDescription = "Master `data class` rules, body-property exclusion from `equals`/`hashCode`, immutable updates, and Shopping Cart Data Models.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Know every compiler rule and restriction on `data class` declarations.",
                    "Understand why properties declared inside the class body are EXCLUDED from `equals`, `hashCode`, `toString`, and `copy`.",
                    "Build Project 5: Shopping Cart Data Models with pure immutable data representations.",
                ),
                introduction = "Everyone learns `data class User(val name: String)` early, yet subtle bugs strike when developers place mutable arrays inside primary constructors, put state inside the body expecting `equals()` to inspect it, or violate `hashCode` contracts in `Set`/`Map` keys.",
                theory = """
                    Critical `data class` rules & traps:
                    - Must have at least 1 primary constructor parameter, all marked `val` or `var`.
                    - Cannot be `abstract`, `open`, `sealed`, or `inner`.
                    - **Body Properties Excluded**: Fields declared inside `{ ... }` are ignored by `equals()`, `hashCode()`, `toString()`, and `copy()`!
                    - **Arrays Warning**: `Array<T>` compares by **reference** in `equals()`—use `List<T>` inside data classes instead!
                    - **Immutability Rule**: Always keep data class properties `val` so `hashCode()` never changes while stored inside a `HashSet` or `HashMap`.
                """,
                definitions = listOf(
                    "Structural Equality (`==`)" to "Equality determined by comparing primary constructor property values via generated `equals()`.",
                    "Body-Property Exclusion" to "Kotlin rule ignoring properties declared in a `data class` body during `equals`/`hashCode`/`copy`/`toString` generation.",
                ),
                syntax = """
                    data class CartItem(
                        val productId: String,
                        val title: String,
                        val unitPriceCents: Int,
                        val quantity: Int,
                    ) {
                        val subtotalCents: Int get() = unitPriceCents * quantity
                    }
                """,
                syntaxSymbols = listOf(
                    "val subtotalCents: Int get()" to "Computed property safely kept inside body—does not alter `equals`/`hashCode`.",
                ),
                codeTitle = "Practical Project 5: Shopping Cart Data Models",
                filePath = "src/main/kotlin/level07/ShoppingCartDataModels.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 5 Responsibilities: `CartLineItem` represents immutable product/price/quantity; `PromoDiscount` represents coupon rules; `ShoppingCartState` aggregates immutable items list and calculates totals cleanly for Compose UI rendering.",
                sourceCode = """
                    package level07

                    data class CartLineItem(
                        val sku: String,
                        val name: String,
                        val unitPriceCents: Int,
                        val quantity: Int,
                    ) {
                        init {
                            require(unitPriceCents >= 0) { "Negative price" }
                            require(quantity > 0) { "Quantity must be >= 1" }
                        }
                        val lineTotalCents: Int get() = unitPriceCents * quantity
                    }

                    data class ShoppingCartState(
                        val cartId: String,
                        val items: List<CartLineItem> = emptyList(),
                        val discountRatePercent: Int = 0,
                    ) {
                        val rawTotalCents: Int get() = items.sumOf { it.lineTotalCents }
                        val finalTotalCents: Int get() = rawTotalCents - (rawTotalCents * discountRatePercent / 100)

                        fun addOrIncrement(newItem: CartLineItem): ShoppingCartState {
                            val updated = if (items.any { it.sku == newItem.sku }) {
                                items.map { if (it.sku == newItem.sku) it.copy(quantity = it.quantity + newItem.quantity) else it }
                            } else {
                                items + newItem
                            }
                            return copy(items = updated)
                        }
                    }

                    fun main() {
                        val emptyCart = ShoppingCartState("CART-90", discountRatePercent = 10)
                        val cart1 = emptyCart.addOrIncrement(CartLineItem("BK-1", "Kotlin Handbook", 3000, 1))
                        val cart2 = cart1.addOrIncrement(CartLineItem("BK-1", "Kotlin Handbook", 3000, 2))
                        println("Items=${'$'}{cart2.items.size}, Qty=${'$'}{cart2.items.first().quantity}, Final=${'$'}{cart2.finalTotalCents}c")
                    }
                """,
                lineByLine = listOf(
                    "Both `CartLineItem` and `ShoppingCartState` are 100% immutable (`val` + `List`), ideal for Jetpack Compose state diffs.",
                    "`lineTotalCents`, `rawTotalCents`, and `finalTotalCents` live inside the body cleanly as derived getters.",
                    "`addOrIncrement` returns a brand-new `ShoppingCartState` using `copy(...)`, leaving `emptyCart` and `cart1` untouched.",
                ),
                expectedOutput = """
                    Items=1, Qty=3, Final=8100c
                """,
                androidExample = """
                    // Jetpack Compose Diffing Advantage:
                    // Immutable `data class ShoppingCartState` lets Compose `StateFlow` detect exact equality (`old == new`) reliably and skip unnecessary recompositions!
                """,
                realWorldUseCase = "Jetpack Compose `UiState`, MVI/Redux immutable state reducers, DTOs, and Shopping Cart models.",
                commonMistakes = listOf(
                    "Putting `var` fields inside a `data class` used as a `Map` key or Compose `StateFlow` state—mutating in place breaks equality checks!",
                    "Using `Array<String>` instead of `List<String>` in a `data class` (two identical arrays compare `false` with `==`).",
                ),
                debuggingGuide = listOf(
                    "If Jetpack Compose refuses to recompose when a UI state updates, check whether you mutated a `MutableList` inside a `data class` instead of producing a new `List` via `.copy(...)`!",
                ),
                exerciseTitle = "Immutable Cart Removal Function",
                exercisePrompt = "Add `fun removeSku(sku: String): ShoppingCartState` returning a new cart with matching items removed.",
                exerciseStarterCode = """
                    data class SimpleCart(val items: List<String>) {
                        fun removeSku(sku: String): SimpleCart = this // TODO
                    }
                """,
                exerciseHint = "Use `copy(items = items.filterNot { it == sku })`.",
                exerciseSolution = """
                    data class SimpleCart(val items: List<String>) {
                        fun removeSku(sku: String): SimpleCart = copy(items = items.filterNot { it == sku })
                    }
                """,
                miniProject = "Project 5 (`CartLineItem` + `ShoppingCartState`): Models immutable shopping cart state with validated `CartLineItem` entries, computed totals, and pure `copy()` state transitions.",
                summary = listOf(
                    "Compiler generates `equals`/`hashCode`/`toString`/`copy`/`componentN` ONLY from primary constructor properties.",
                    "Keep `data class` properties `val` and collections immutable (`List`/`Set`/`Map`).",
                ),
                references = listOf("Kotlin Docs: Data Classes"),
                topics = listOf(
                    "Generated Methods & Body Exclusion" to "Why body fields don't participate in `equals`/`hashCode`.",
                    "Immutable State Transitions" to "Replacing `var` mutations with `List` + `copy()`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which properties are included in `data class` `equals()` and `hashCode()` generation?",
                        options = listOf(
                            "Every property in the class, including body `var`s",
                            "ONLY properties declared in the primary constructor",
                            "Only `Int` and `String` properties",
                            "Only `private` properties",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Properties declared inside the class body are intentionally excluded from generated `equals`, `hashCode`, `toString`, and `copy`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `data class` can be marked `open` so subclasses inherit from it cleanly.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `data class` cannot be `open`, `abstract`, `sealed`, or `inner`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `data class Tags(val items: Array<String>)` cause bugs with `==`?",
                        options = listOf(
                            "`Array` does not override `equals` structurally, so `Tags(arrayOf(\"a\")) == Tags(arrayOf(\"a\"))` is `false`",
                            "`Array` cannot be in a constructor",
                            "`Array` crashes `toString()`",
                            "Kotlin forbids `Array` on JVM",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Use `List<String>` in data classes so structural equality works as expected.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `ShoppingCartState`, what is `cart2.finalTotalCents` for `3` items at `3000c` each with `10%` discount?",
                        options = listOf("9000", "8100", "2700", "3000"),
                        correctIndices = setOf(1),
                        explanation = "`3 * 3000 = 9000`; `9000 - (9000 * 10 / 100) = 8100`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why are immutable `data class` + `List` models essential with `StateFlow` and Jetpack Compose?",
                        options = listOf(
                            "`StateFlow` skips duplicate emissions via `equals()`, and Compose skips unchanged subtrees reliably",
                            "Mutable lists cause compile errors in Compose",
                            "`data class` runs automatically on background threads",
                            "It bypasses serialization",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Immutable snapshots make state comparisons predictable and prevent missed UI updates.",
                    ),
                ),
                previousLessonId = "kt-lesson-144",
                nextLessonId = "kt-lesson-146",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 15,
            title = "Data Classes Advanced",
            description = "Deep dive into data class equality rules, immutability, and Shopping Cart Data Models.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module16(): CourseModule {
        val modId = "kt-level-07-module-16"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-146",
                moduleId = modId,
                orderIndex = 16,
                title = "copy(), componentN() and Destructuring",
                shortDescription = "Understand shallow `copy()` behavior, positional `componentN()` destructuring, and the hidden danger of reordering properties.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Use `copy(...)` cleanly while remembering its shallow-copy nature on nested mutable objects.",
                    "Understand how `val (a, b) = obj` compiles to `component1()` and `component2()` calls.",
                    "Spot positional destructuring hazards when refactoring constructor field order.",
                ),
                introduction = "Destructuring `val (name, price) = product` feels magical—until a teammate inserts a new middle property `sku: String` into `Product`, silently turning `price` into `sku` without a compile error if both are Strings!",
                theory = """
                    Under the hood of `copy()` and `componentN()`:
                    1. **Shallow `copy()`**: `copy()` clones top-level property references. If a property points to a `MutableList`, BOTH copies still share the exact same `MutableList`!
                    2. **`component1()`, `component2()`, ...**: Generated strictly in primary constructor declaration order—completely ignoring variable names!
                    3. **Destructuring in Loops & Lambdas**: Works beautifully on `Pair`, `Map.Entry` (`for ((k, v) in map)`), and small tuples, or use `_` to skip unused positions (`val (_, role) = user`).
                """,
                definitions = listOf(
                    "Shallow Copy" to "Copying an object's top-level fields without deep-cloning nested referenced objects.",
                    "Positional Destructuring" to "Extracting `component1()..componentN()` strictly by parameter order rather than by property name.",
                ),
                syntax = """
                    data class Metric(val label: String, val value: Int)
                    val (name, score) = Metric("Accuracy", 98) // calls component1(), component2()
                    val (_, onlyScore) = Metric("Latency", 12) // skips component1() cleanly
                """,
                syntaxSymbols = listOf(
                    "_" to "Underscore skips an unwanted destructured component without calling its `componentN()` if unused.",
                ),
                codeTitle = "copy(), Nested Immutability & componentN() Pitfalls",
                filePath = "src/main/kotlin/level07/CopyAndDestructuring.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    data class Address(val city: String, val zip: String)
                    data class Customer(val id: String, val fullName: String, val address: Address)

                    class Coordinate(val x: Int, val y: Int) {
                        operator fun component1(): Int = x
                        operator fun component2(): Int = y
                    }

                    fun main() {
                        val c1 = Customer("C-1", "Meera Nair", Address("Kochi", "682001"))
                        // Deep immutable update using nested copy():
                        val c2 = c1.copy(address = c1.address.copy(city = "Bengaluru"))

                        val (id, name, addr) = c2
                        println("Moved: ${'$'}id | ${'$'}name -> ${'$'}{addr.city} (original=${'$'}{c1.address.city})")

                        // Custom class destructuring via operator fun componentN:
                        val (px, py) = Coordinate(12, 24)
                        println("Point=(${'$'}px, ${'$'}py)")
                    }
                """,
                lineByLine = listOf(
                    "`c1.copy(address = c1.address.copy(...))` shows safe nested updates across immutable `data class` trees.",
                    "`val (id, name, addr) = c2` compiles to `c2.component1()`, `c2.component2()`, `c2.component3()`.",
                    "Non-data class `Coordinate` opts into destructuring by defining `operator fun component1()` and `component2()`.",
                ),
                expectedOutput = """
                    Moved: C-1 | Meera Nair -> Bengaluru (original=Kochi)
                    Point=(12, 24)
                """,
                androidExample = """
                    // Destructuring Compose State / Map Entries:
                    // scoresByLevel.forEach { (levelTitle, percent) -> LevelRow(levelTitle, percent) }
                """,
                realWorldUseCase = "Updating deeply nested immutable UI state, unpacking `Pair`/`Map.Entry` in loops, and custom multi-value returns.",
                commonMistakes = listOf(
                    "Destructuring large 5+ field `data class`es (`val (a, b, c, d, e) = user`)—if field order ever changes, same-typed strings silently swap!",
                    "Assuming `copy()` deep-clones nested `MutableList` fields.",
                ),
                debuggingGuide = listOf(
                    "Prefer `user.email` over destructuring whenever a class has 3+ fields or multiple `String` properties.",
                ),
                exerciseTitle = "Implement Custom componentN()",
                exercisePrompt = "Add `operator fun component1()` and `operator fun component2()` to `class Money(val amount: Int, val currency: String)` and destructure it.",
                exerciseStarterCode = """
                    class Money(val amount: Int, val currency: String) {
                        // Add component1 and component2
                    }
                """,
                exerciseHint = "Return `amount` in `component1()` and `currency` in `component2()`.",
                exerciseSolution = """
                    class Money(val amount: Int, val currency: String) {
                        operator fun component1(): Int = amount
                        operator fun component2(): String = currency
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`copy()` is shallow—keep nested types immutable and chain `.copy(...)` cleanly.",
                    "Destructuring maps positionally to `component1()`, `component2()`, ...—use `_` to ignore components or avoid destructuring large same-type records.",
                ),
                references = listOf("Kotlin Docs: Destructuring Declarations"),
                topics = listOf(
                    "Shallow Copy Semantics" to "Chaining `.copy()` safely on immutable nested graphs.",
                    "Positional Destructuring Risks" to "How `componentN()` binds by order rather than property name.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if `data class User(val firstName: String, val lastName: String)` adds `val middleName: String` in the middle while callers keep `val (first, last) = user`?",
                        options = listOf(
                            "Compile-time error",
                            "`last` silently receives `middleName` instead of `lastName`!",
                            "Kotlin matches by variable name automatically",
                            "Throws runtime exception",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Destructuring uses positional `component1()` and `component2()`, completely ignoring variable names.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `data class` `copy()` automatically deep-clones nested `MutableList` properties.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `copy()` performs a shallow copy of top-level property references.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `val (_, city) = Address(\"Mumbai\", \"400001\")`, what is `city`?",
                        options = listOf("\"Mumbai\"", "\"400001\"", "\"_\"", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`_` skips `component1()` (`city` property) and binds `city` variable to `component2()` (`\"400001\"`). (Careful: positional order!)",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What modifier is missing in `class PairBox(val a: Int, val b: Int) { fun component1() = a }`?",
                        options = listOf("`inline`", "`operator`", "`infix`", "`override`"),
                        correctIndices = setOf(1),
                        explanation = "`componentN` functions require the `operator` keyword to support destructuring.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When is destructuring cleanest and safest in Kotlin?",
                        options = listOf(
                            "With `Map` loops `for ((k, v) in map)` and small 2-field `Pair`s",
                            "On 10-property DTOs with 6 `String` fields",
                            "Instead of constructors",
                            "On `sealed interface`s",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`Map` entries and `Pair` have unambiguous 2-part semantics.",
                    ),
                ),
                previousLessonId = "kt-lesson-145",
                nextLessonId = "kt-lesson-147",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 16,
            title = "copy(), componentN() and Destructuring",
            description = "Master shallow copy updates, operator componentN(), and positional destructuring tradeoffs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module17(): CourseModule {
        val modId = "kt-level-07-module-17"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-147",
                moduleId = modId,
                orderIndex = 17,
                title = "Enum Classes Advanced",
                shortDescription = "Model finite constant sets carrying typed properties, abstract per-constant methods, interface implementations, and `Enum.entries`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Attach constructor properties and helper methods to `enum class` constants.",
                    "Define abstract methods on enums overridden cleanly by each constant.",
                    "Use modern `Enum.entries` (Kotlin 1.9+) over legacy `values()` allocations.",
                ),
                introduction = "Kotlin enums aren't mere integer aliases—each enum constant is a full singleton instance that can hold metadata, implement interfaces, and override behavior polymorphically.",
                theory = """
                    Advanced enum features:
                    - **Properties & Constructors**: `enum class Tier(val multiplier: Double)` attaches constant metadata.
                    - **Anonymous Constant Classes**: Declare an `abstract fun` in the enum body and implement it separately in each constant (remember the `;` semicolon separating constants from body members!).
                    - **Implementing Interfaces**: Enums can implement `interface` contracts cleanly (`enum class Op : BinaryOp`).
                    - **`entries` vs `values()`**: Always prefer `MyEnum.entries` (returns a cached immutable `EnumEntries` list with zero array allocation!).
                """,
                definitions = listOf(
                    "`Enum.entries`" to "Kotlin standard cached immutable list of all constants in an `enum class`, replacing allocating `values()` arrays.",
                ),
                syntax = """
                    enum class TaxBracket(val rate: Double) {
                        STANDARD(0.18) { override fun label() = "Standard 18%" },
                        REDUCED(0.05) { override fun label() = "Reduced 5%" }; // <- semicolon required!
                        abstract fun label(): String
                    }
                """,
                syntaxSymbols = listOf(
                    ";" to "Mandatory semicolon separating enum constants list from member methods/properties.",
                ),
                codeTitle = "Polymorphic Enum Constants & Interface Implementation",
                filePath = "src/main/kotlin/level07/EnumClassesAdvanced.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    fun interface FeeRule {
                        fun computeFeeCents(amountCents: Long): Long
                    }

                    enum class PaymentRail(
                        val displayName: String,
                        val instantSettlement: Boolean,
                    ) : FeeRule {
                        UPI("UPI Instant", true) {
                            override fun computeFeeCents(amountCents: Long): Long = 0L
                        },
                        CARD("Credit/Debit Card", true) {
                            override fun computeFeeCents(amountCents: Long): Long = (amountCents * 2) / 100
                        },
                        WIRE("Bank Wire", false) {
                            override fun computeFeeCents(amountCents: Long): Long = 2500L
                        };

                        companion object {
                            fun instantRails(): List<PaymentRail> = entries.filter { it.instantSettlement }
                        }
                    }

                    fun main() {
                        val orderAmount = 50_000L
                        PaymentRail.entries.forEach { rail ->
                            println("${'$'}{rail.displayName}: fee=${'$'}{rail.computeFeeCents(orderAmount)}c | instant=${'$'}{rail.instantSettlement}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "`PaymentRail` implements `FeeRule` and attaches `displayName` and `instantSettlement` properties to each rail.",
                    "`UPI`, `CARD`, and `WIRE` override `computeFeeCents` individually.",
                    "A semicolon `;` closes the constant declarations before `companion object`.",
                    "`PaymentRail.entries` iterates cleanly without allocating a fresh array on each call.",
                ),
                expectedOutput = """
                    UPI Instant: fee=0c | instant=true
                    Credit/Debit Card: fee=1000c | instant=true
                    Bank Wire: fee=2500c | instant=false
                """,
                androidExample = """
                    // Look at CodeMaster Academy's `CurriculumModels.kt` & `BottomNavTab`:
                    // `enum class LessonSectionType(val displayTitle: String, val orderNumber: Int)` powers the 20-section Lesson Reader!
                """,
                realWorldUseCase = "Curriculum lesson sections, payment channels, HTTP methods, and fixed difficulty tiers.",
                commonMistakes = listOf(
                    "Forgetting the semicolon `;` after the last enum constant when declaring enum methods.",
                    "Using an enum when each variant needs *different per-instance dynamic data* (that's a `sealed class` / `sealed interface`!).",
                ),
                debuggingGuide = listOf(
                    "Note `enumValues` / `valueOf(\"BAD\")` throws `IllegalArgumentException`—always use `entries.firstOrNull { it.name == raw }` for untrusted network strings!",
                ),
                exerciseTitle = "Enum with Abstract Behavior",
                exercisePrompt = "Write `enum class ShippingSpeed(val days: Int)` (`STANDARD(5)`, `EXPRESS(1)`) implementing `abstract fun costCents(): Int` (`0` vs `999`).",
                exerciseStarterCode = """
                    enum class ShippingSpeed(val days: Int) {
                        // Add STANDARD and EXPRESS overriding costCents()
                    }
                """,
                exerciseHint = "Don't forget `;` after `EXPRESS(1) { ... };` before `abstract fun costCents(): Int`.",
                exerciseSolution = """
                    enum class ShippingSpeed(val days: Int) {
                        STANDARD(5) { override fun costCents() = 0 },
                        EXPRESS(1) { override fun costCents() = 999 };
                        abstract fun costCents(): Int
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Enums can hold properties, implement interfaces, and override methods per constant.",
                    "Prefer `Enum.entries` over `values()` and safe lookups over throwing `valueOf()`.",
                ),
                references = listOf("Kotlin Docs: Enum Classes"),
                topics = listOf(
                    "Stateful & Polymorphic Enums" to "Properties, interfaces, and per-constant overrides separated by `;`.",
                    "`Enum.entries` Lookup" to "Allocation-free enumeration and safe parsing.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which property returns a cached, non-allocating `List` of enum constants in modern Kotlin?",
                        options = listOf("`values()`", "`entries`", "`constants()`", "`all()`"),
                        correctIndices = setOf(1),
                        explanation = "`Enum.entries` returns a pre-allocated immutable `EnumEntries` list.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is the semicolon `;` required inside `enum class Mode { FAST, SAFE; fun speed() = ... }`?",
                        options = listOf(
                            "Kotlin always requires semicolons on functions",
                            "A semicolon is mandatory to separate the enum constants list from member declarations",
                            "Needed only for `Companion`",
                            "Needed when implementing interfaces only",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Enum syntax specifically requires `;` after the final constant when members follow.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `PaymentRail.CARD.computeFeeCents(20_000L)` return?",
                        options = listOf("0", "400", "2500", "200"),
                        correctIndices = setOf(1),
                        explanation = "`(20_000L * 2) / 100 = 400L`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Two separate calls to `PaymentRail.UPI` produce two distinct heap objects carrying separate per-instance fields.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Each enum constant is a singleton; use `sealed class` when variants need unique per-instance payloads.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How should you safely parse an untrusted string `raw` into an enum constant?",
                        options = listOf(
                            "`MyEnum.valueOf(raw)`",
                            "`MyEnum.entries.firstOrNull { it.name.equals(raw, ignoreCase = true) }`",
                            "`raw as MyEnum`",
                            "`MyEnum(raw)`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`valueOf` throws `IllegalArgumentException` on unknown values; `entries.firstOrNull` returns `null` cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-146",
                nextLessonId = "kt-lesson-148",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 17,
            title = "Enum Classes Advanced",
            description = "Master enum properties, interface implementation, abstract overrides, and Enum.entries.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module18(): CourseModule {
        val modId = "kt-level-07-module-18"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-148",
                moduleId = modId,
                orderIndex = 18,
                title = "Sealed Classes and Sealed Interfaces",
                shortDescription = "Build Projects 7 & 8: Notification Model & Payment Status Model using restricted `sealed` hierarchies and exhaustive `when` checks.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Compare `enum class`, `sealed class`, and `sealed interface` cleanly.",
                    "Model heterogeneous states with per-case payloads and zero-overhead `data object` branches.",
                    "Build Project 7 (Notification Model) and Project 8 (Payment Status Model).",
                ),
                introduction = "When every variant is known at compile time—like Payment Status (`Pending`, `Authorized(code)`, `Failed(reason)`) or Notification payloads—`sealed` hierarchies fuse type-safe per-variant data with compiler-enforced exhaustive `when` handling.",
                theory = """
                    Sealed hierarchy powers:
                    - All direct subclasses/implementations MUST reside in the **same Gradle module and package** at compile time.
                    - **Why `sealed interface` often beats `sealed class`**: A subtype (`data class Error(...)`) can implement MULTIPLE sealed interfaces without needing a shared constructor/superclass state!
                    - **Why `data object` beats plain `object`**: Gives clean `toString()` (e.g. `"Pending"` instead of `"Pending@4a2b3c"`).
                    - Every `when (state)` expression covering all subclasses requires NO `else` fallback—adding a new branch tomorrow triggers compile errors at every unhandled screen!
                """,
                definitions = listOf(
                    "`sealed class` / `sealed interface`" to "Restricted type hierarchy whose direct subtypes are finite and checked exhaustively by the Kotlin compiler.",
                    "`data object`" to "Singleton object generating clean human-readable `toString()` and consistent `equals`/`hashCode`.",
                ),
                syntax = """
                    sealed interface PaymentStatus {
                        data object Pending : PaymentStatus
                        data class Succeeded(val receiptId: String, val amountCents: Long) : PaymentStatus
                        data class Failed(val errorCode: String, val retryable: Boolean) : PaymentStatus
                    }
                """,
                syntaxSymbols = listOf(
                    "sealed interface" to "Closed contract enabling multi-hierarchy membership without constructor coupling.",
                    "data object" to "Stateless singleton variant with clean `toString()`.",
                ),
                codeTitle = "Practical Projects 7 & 8: Notification Model & Payment Status Model",
                filePath = "src/main/kotlin/level07/SealedNotificationsAndPayments.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 7 (`AppNotification`) models Push/Email/InApp alert variants; Project 8 (`PaymentStatus`) models Pending/Authorized/Captured/Refunded/Failed states with exhaustive `when` rendering.",
                sourceCode = """
                    package level07

                    // Project 7: Notification Model using Sealed Classes
                    sealed class AppNotification(val notificationId: String, val timestampMs: Long) {
                        class PushAlert(
                            id: String,
                            ts: Long,
                            val title: String,
                            val deepLink: String,
                        ) : AppNotification(id, ts)

                        class EmailDigest(
                            id: String,
                            ts: Long,
                            val recipient: String,
                            val unreadCount: Int,
                        ) : AppNotification(id, ts)

                        class SystemBanner(
                            id: String,
                            ts: Long,
                            val isCritical: Boolean,
                        ) : AppNotification(id, ts)
                    }

                    // Project 8: Payment Status Model using Sealed Interface + data object/data class
                    sealed interface PaymentStatus {
                        data object Pending : PaymentStatus
                        data class Authorized(val authCode: String, val holdCents: Long) : PaymentStatus
                        data class Captured(val receiptId: String, val settledCents: Long) : PaymentStatus
                        data class Failed(val reason: String, val canRetry: Boolean) : PaymentStatus
                    }

                    fun describeNotification(n: AppNotification): String = when (n) {
                        is AppNotification.PushAlert -> "[Push #${'$'}{n.notificationId}] ${'$'}{n.title} -> ${'$'}{n.deepLink}"
                        is AppNotification.EmailDigest -> "[Email] ${'$'}{n.unreadCount} unread for ${'$'}{n.recipient}"
                        is AppNotification.SystemBanner -> "[Banner] critical=${'$'}{n.isCritical}"
                    }

                    fun renderPaymentStatus(status: PaymentStatus): String = when (status) {
                        PaymentStatus.Pending -> "Processing payment..."
                        is PaymentStatus.Authorized -> "Hold ${'$'}{status.holdCents}c (auth=${'$'}{status.authCode})"
                        is PaymentStatus.Captured -> "Paid! Receipt=${'$'}{status.receiptId}"
                        is PaymentStatus.Failed -> "Failed: ${'$'}{status.reason} (retry=${'$'}{status.canRetry})"
                    }

                    fun main() {
                        val notif = AppNotification.PushAlert("N-1", 1000L, "Quiz Unlocked", "codemaster://quiz/7")
                        val p1: PaymentStatus = PaymentStatus.Pending
                        val p2: PaymentStatus = PaymentStatus.Captured("RCP-991", 4900L)
                        println(describeNotification(notif))
                        println(renderPaymentStatus(p1))
                        println(renderPaymentStatus(p2))
                    }
                """,
                lineByLine = listOf(
                    "`AppNotification` uses `sealed class` because every variant shares `notificationId` and `timestampMs` base properties.",
                    "`PaymentStatus` uses `sealed interface` + `data object Pending` + `data class` payloads cleanly.",
                    "Notice neither `when` expression needs an `else ->` branch—if a 5th `PaymentStatus` is added later, the compiler flags both renderers immediately!",
                ),
                expectedOutput = """
                    [Push #N-1] Quiz Unlocked -> codemaster://quiz/7
                    Processing payment...
                    Paid! Receipt=RCP-991
                """,
                androidExample = """
                    // Look at CodeMaster Academy's own `AcademyViewModel.kt`:
                    // `sealed interface CurriculumUiState { data object Loading; data class Success(...); data class Error(...) }`
                """,
                realWorldUseCase = "Android UI state modeling (`Loading`/`Success`/`Error`), payment lifecycles, notifications, and navigation events.",
                commonMistakes = listOf(
                    "Adding a catch-all `else ->` branch to a `when` on a sealed type—defeating compile-time exhaustiveness checks when new subtypes are added!",
                ),
                debuggingGuide = listOf(
                    "If a `sealed` subtype fails compilation across files, confirm both files sit in the exact same package and Gradle module.",
                ),
                exerciseTitle = "Add a Refunded PaymentStatus Variant",
                exercisePrompt = "Extend `PaymentStatus` with `data class Refunded(val refundId: String, val refundedCents: Long) : PaymentStatus` and handle it in `renderPaymentStatus`.",
                exerciseStarterCode = """
                    sealed interface PaymentOutcome {
                        data object Pending : PaymentOutcome
                        // Add Refunded data class
                    }
                """,
                exerciseHint = "Define `data class Refunded(val refundId: String, val refundedCents: Long) : PaymentOutcome` inside the interface.",
                exerciseSolution = """
                    sealed interface PaymentOutcome {
                        data object Pending : PaymentOutcome
                        data class Refunded(val refundId: String, val refundedCents: Long) : PaymentOutcome
                    }
                    fun formatOutcome(o: PaymentOutcome): String = when (o) {
                        PaymentOutcome.Pending -> "Pending"
                        is PaymentOutcome.Refunded -> "Refunded ${'$'}{o.refundedCents}c (${'$'}{o.refundId})"
                    }
                """,
                miniProject = "Projects 7 & 8: `AppNotification` (`sealed class` sharing base metadata) & `PaymentStatus` (`sealed interface` + `data object` + `data class`) enforce exhaustive state handling without `else` fallbacks.",
                summary = listOf(
                    "Use `sealed class` to share base constructor state; prefer `sealed interface` for lightweight stateless contracts.",
                    "Never mask new sealed cases with `else ->` inside exhaustive `when` blocks.",
                ),
                references = listOf("Kotlin Docs: Sealed Classes & Interfaces"),
                topics = listOf(
                    "`sealed class` vs `sealed interface`" to "Choosing shared base state vs flexible closed contracts.",
                    "Exhaustive `when` & `data object`" to "Compile-time safety for every finite UI/domain state.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When is `sealed class` preferred over `enum class`?",
                        options = listOf(
                            "When variants need distinct per-instance payloads (`Receipt`, `ErrorMessage`)",
                            "When all options are parameterless constants",
                            "When you need `Enum.entries`",
                            "When subclassing across unrelated external libraries",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Each `sealed` subclass/data class can carry different properties per instance.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `sealed interface` allows a single `data class` to belong to multiple sealed hierarchies simultaneously.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! A class can implement multiple `sealed interface`s cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why omit `else ->` inside `when (status)` on a `sealed interface`?",
                        options = listOf(
                            "So adding a new variant triggers a compile error everywhere `status` is handled until updated",
                            "Because `else` is illegal on sealed classes",
                            "To throw NPE faster",
                            "To skip runtime dispatch",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Compiler exhaustiveness catches missed branches immediately upon future changes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why prefer `data object Pending : PaymentStatus` over `object Pending : PaymentStatus`?",
                        options = listOf(
                            "Prints clean `Pending` in `toString()` logs instead of a hash identity string",
                            "Allows constructor arguments on `object`",
                            "Makes it mutable",
                            "Prevents thread safety",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`data object` emits clean `Pending` `toString()` and consistent structural equality.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Where MUST all direct subclasses of a `sealed` class be declared?",
                        options = listOf(
                            "Same package and same Gradle compilation module",
                            "Anywhere on the classpath",
                            "Strictly inside the superclass `{}` body",
                            "In a separate Gradle library",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Direct subtypes must belong to the same compilation unit/package and module.",
                    ),
                ),
                previousLessonId = "kt-lesson-147",
                nextLessonId = "kt-lesson-149",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 18,
            title = "Sealed Classes and Sealed Interfaces",
            description = "Build Notification & Payment Status models using sealed hierarchies and exhaustive when expressions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
