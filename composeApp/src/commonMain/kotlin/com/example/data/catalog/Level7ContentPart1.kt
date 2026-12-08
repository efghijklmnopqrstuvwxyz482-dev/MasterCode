package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level7ContentPart1 {

    fun buildModules1To9(): List<CourseModule> = listOf(
        module01(),
        module02(),
        module03(),
        module04(),
        module05(),
        module06(),
        module07(),
        module08(),
        module09(),
    )

    private fun module01(): CourseModule {
        val modId = "kt-level-07-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-131",
                moduleId = modId,
                orderIndex = 1,
                title = "Advanced Class Design",
                shortDescription = "Design high-cohesion domain classes that enforce invariants, minimize mutable surface area, and model clear object responsibilities.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Apply high cohesion and invariant enforcement to real domain classes.",
                    "Separate immutable identity properties from controlled mutable state.",
                    "Document class responsibilities, properties, constructors, methods, and relationships explicitly.",
                ),
                introduction = "In introductory code, classes often hold raw public `var` fields and rely on callers to stay disciplined. Production Kotlin reverses that responsibility: a well-designed class makes invalid states impossible to construct or mutate.",
                theory = """
                    Advanced class design centers on three rules:
                    1. **Single Clear Responsibility**: Each class owns one cohesive domain concept (e.g., `StudentRecord` owns enrollment & grades, not database SQL).
                    2. **Make Invalid States Unrepresentable**: Validate inputs on creation and encapsulate mutable lists or balances with `private` backing state.
                    3. **Explicit Relationships**: Separate value objects (`StudentId`, `CourseGrade`) from aggregate entities (`StudentRecord`, `DepartmentCohort`).
                """,
                definitions = listOf(
                    "Domain Invariant" to "A business rule that must remain true throughout an object's entire lifetime (e.g., `gpa in 0.0..4.0`).",
                    "Cohesion" to "Degree to which a class's properties and methods belong together around one focused responsibility.",
                ),
                syntax = """
                    @JvmInline value class StudentId(val raw: String)

                    class StudentRecord(
                        val id: StudentId,
                        val fullName: String,
                    ) {
                        private val _grades = mutableListOf<Double>()
                        val grades: List<Double> get() = _grades.toList()
                    }
                """,
                syntaxSymbols = listOf(
                    "private val _grades" to "Encapsulated mutable backing collection hidden from external mutation.",
                    "val grades: List<Double> get()" to "Read-only defensive snapshot exposed to callers.",
                ),
                codeTitle = "Practical Project 1 Foundation: Advanced Student Management System",
                filePath = "src/main/kotlin/level07/StudentManagementFoundation.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Class Responsibilities: `StudentId` wraps identity; `CourseEnrollment` tracks credit weight and score; `StudentRecord` aggregates grades and enforces range invariants.",
                sourceCode = """
                    package level07

                    @JvmInline
                    value class StudentId(val code: String) {
                        init { require(code.isNotBlank()) { "StudentId cannot be blank" } }
                    }

                    data class CourseGrade(val courseCode: String, val credits: Int, val score: Double) {
                        init {
                            require(credits > 0) { "Credits must be positive" }
                            require(score in 0.0..100.0) { "Score must be in 0..100" }
                        }
                    }

                    class StudentRecord(
                        val id: StudentId,
                        val fullName: String,
                    ) {
                        private val _grades = mutableListOf<CourseGrade>()
                        val grades: List<CourseGrade> get() = _grades.toList()

                        init { require(fullName.isNotBlank()) { "Name required" } }

                        fun recordGrade(grade: CourseGrade) {
                            _grades.removeAll { it.courseCode == grade.courseCode }
                            _grades += grade
                        }

                        fun weightedAverage(): Double {
                            val totalCredits = _grades.sumOf { it.credits }
                            if (totalCredits == 0) return 0.0
                            return _grades.sumOf { it.score * it.credits } / totalCredits
                        }
                    }

                    fun main() {
                        val student = StudentRecord(StudentId("STU-701"), "Ananya Rao")
                        student.recordGrade(CourseGrade("KT-101", 4, 92.0))
                        student.recordGrade(CourseGrade("KT-201", 3, 88.0))
                        println("${'$'}{student.fullName} weighted avg: ${'$'}{"%.2f".format(student.weightedAverage())}")
                    }
                """,
                lineByLine = listOf(
                    "`StudentId` validates non-blank identity at construction time with zero wrapper allocation overhead.",
                    "`CourseGrade` encapsulates per-course credits and validated score in `0.0..100.0`.",
                    "`StudentRecord` keeps `_grades` private, deduplicates course updates, and computes weighted GPA cleanly.",
                ),
                expectedOutput = """
                    Ananya Rao weighted avg: 90.29
                """,
                androidExample = """
                    // Android Domain Layer (Jetpack Compose / ViewModel state):
                    // Exposing `val grades: List<CourseGrade> get() = _grades.toList()` guarantees Compose reads an immutable snapshot.
                """,
                realWorldUseCase = "University portals, learning management systems, and enterprise domain entities where corrupt state breaks billing or transcripts.",
                commonMistakes = listOf(
                    "Exposing `val grades: MutableList<CourseGrade>` directly so callers can bypass `recordGrade()` validation.",
                ),
                debuggingGuide = listOf(
                    "Verify invariants in `init` and mutation methods first whenever downstream calculations report `NaN` or out-of-range totals.",
                ),
                exerciseTitle = "Add Attendance Threshold Check",
                exercisePrompt = "Add `fun isHonorsEligible(): Boolean` to `StudentRecord` returning `true` when `_grades.size >= 2 && weightedAverage() >= 85.0`.",
                exerciseStarterCode = """
                    class StudentProfile(private val scores: List<Double>) {
                        fun isHonorsEligible(): Boolean = false // TODO
                    }
                """,
                exerciseHint = "Check `scores.size >= 2 && scores.average() >= 85.0`.",
                exerciseSolution = """
                    class StudentProfile(private val scores: List<Double>) {
                        fun isHonorsEligible(): Boolean = scores.size >= 2 && scores.average() >= 85.0
                    }
                """,
                miniProject = "Project 1 (`StudentRecord` + `CourseGrade`): Responsibilities — `StudentId` enforces non-blank key, `CourseGrade` validates credit/score invariants, `StudentRecord` aggregates courses (`has-many` composition) and exposes safe read-only snapshots.",
                summary = listOf(
                    "Protect class invariants inside `init` and mutator methods.",
                    "Hide mutable collections behind private backing fields and return read-only copies.",
                ),
                references = listOf("Kotlin Docs: Classes", "Effective Kotlin: Item 1 — Limit Mutability"),
                topics = listOf(
                    "Domain Invariants & Cohesion" to "Keeping invalid object state unrepresentable from creation onward.",
                    "Encapsulating Collections" to "Exposing `List<T>` snapshots while hiding `MutableList<T>`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why should `StudentRecord` expose `val grades: List<CourseGrade> get() = _grades.toList()` instead of exposing `_grades` directly?",
                        options = listOf(
                            "Kotlin forbids public `MutableList` properties",
                            "So callers cannot bypass `recordGrade()` validation or mutate internal state unexpectedly",
                            "`toList()` automatically sorts items alphabetically",
                            "It makes the class inherit from `List`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Returning a read-only copy protects invariants and prevents outside mutation of internal state.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Putting `require(...)` inside an `init` block prevents creating an instance with invalid arguments.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `require(...)` throws `IllegalArgumentException` during construction if the condition fails.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What happens when `CourseGrade(\"KT\", 0, 95.0)` is constructed?",
                        options = listOf("Creates normally", "Returns null", "Throws IllegalArgumentException", "Sets credits to 1"),
                        correctIndices = setOf(2),
                        explanation = "`require(credits > 0)` fails for `0` and throws `IllegalArgumentException`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What design flaw exists in `class Wallet(var balance: Double)`?",
                        options = listOf(
                            "Missing `data` keyword",
                            "External callers can assign `wallet.balance = -500.0`, violating domain invariants",
                            "`Double` cannot be `var`",
                            "Missing `open` keyword",
                        ),
                        correctIndices = setOf(1),
                        explanation = "A public `var` allows arbitrary negative writes without validation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all practices that improve class design:",
                        options = listOf(
                            "Using `val` and value classes for IDs",
                            "Validating inputs in `init`",
                            "Making every field `public var` for convenience",
                            "Returning defensive `List` copies instead of `MutableList`",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Immutability, `init` validation, and defensive collection copies all keep invariants intact.",
                    ),
                ),
                previousLessonId = null,
                nextLessonId = "kt-lesson-132",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 1,
            title = "Advanced Class Design",
            description = "Design cohesive domain classes that guard invariants and encapsulate state.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-07-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-132",
                moduleId = modId,
                orderIndex = 2,
                title = "Class Initialization",
                shortDescription = "Understand how Kotlin guarantees definite initialization before an object reference escapes construction.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Guarantee every non-null property is definitely initialized before use.",
                    "Spot unsafe `this` leakage during object initialization.",
                    "Distinguish eager initialization from conditional/deferred setup.",
                ),
                introduction = "Null-safety in Kotlin depends on **definite assignment**: the compiler proves every non-nullable property receives a valid value before any caller can read it—unless you intentionally leak `this` mid-construction.",
                theory = """
                    Kotlin enforces strict initialization rules at compile time:
                    - All non-abstract, non-`lateinit`, non-delegated properties must be initialized inline, via primary constructor parameters, or inside an `init` block.
                    - Calling an `open` method or passing `this` to another object inside `init` can expose **uninitialized subclass or trailing fields** (`NullPointerException` risk).
                    - Prefer factory functions in a `companion object` when initialization needs I/O, parsing, or fallible multi-step setup.
                """,
                definitions = listOf(
                    "Definite Initialization" to "Compile-time guarantee that every property path assigns a valid value before the constructor finishes.",
                    "Leaking `this`" to "Passing the half-built instance (`this`) to a callback or overridable method before all properties are initialized.",
                ),
                syntax = """
                    class ConfigSnapshot(rawPort: Int) {
                        val port: Int = rawPort.coerceIn(1, 65535)
                        val endpoint: String

                        init {
                            endpoint = "https://localhost:${'$'}port"
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "val endpoint: String" to "Declared without inline value, definitely assigned inside `init`.",
                ),
                codeTitle = "Safe vs Unsafe Initialization Patterns",
                filePath = "src/main/kotlin/level07/ClassInitializationDemo.kt",
                projectSetupNotes = "Standalone Kotlin example (`package level07`).",
                sourceCode = """
                    package level07

                    class SessionToken(rawId: String, ttlSeconds: Int) {
                        val normalizedId: String = rawId.trim().uppercase()
                        val ttl: Int
                        val summary: String

                        init {
                            require(normalizedId.isNotEmpty()) { "Token ID blank" }
                            ttl = ttlSeconds.coerceAtLeast(60)
                            summary = "Session(${'$'}normalizedId, ttl=${'$'}ttl s)"
                        }
                    }

                    fun main() {
                        val token = SessionToken("  abc-91  ", 15)
                        println(token.summary)
                    }
                """,
                lineByLine = listOf(
                    "`rawId` and `ttlSeconds` are constructor parameters, not stored fields (`val`/`var` omitted).",
                    "`normalizedId` initializes inline first, then `init` validates it and assigns `ttl` and `summary`.",
                    "By the time `SessionToken(...)` returns, every `val` is guaranteed non-null and consistent.",
                ),
                expectedOutput = """
                    Session(ABC-91, ttl=60 s)
                """,
                androidExample = """
                    // Android Compose/ViewModel Note:
                    // Initialize `StateFlow` properties (`private val _state = MutableStateFlow(...)`) directly inline before `init { load() }`.
                """,
                realWorldUseCase = "Configuration objects, authentication session models, and API client builders where half-initialized state causes crashes.",
                commonMistakes = listOf(
                    "Assigning `endpoint` inside `init` *before* its backing inputs are declared lower in the class body.",
                    "Calling `open fun onReady()` inside a base class `init` block.",
                ),
                debuggingGuide = listOf(
                    "If a property reads `null` or `0` unexpectedly during construction, check declaration order from top to bottom.",
                ),
                exerciseTitle = "Assign Derived Property Safely in init",
                exercisePrompt = "Declare `val host: String` and `val port: Int` in `ServerConfig`, then assign `val url: String` inside `init` after validating `host.isNotBlank()`.",
                exerciseStarterCode = """
                    class ServerConfig(val host: String, val port: Int) {
                        val url: String
                        init {
                            // validate and assign url
                            url = ""
                        }
                    }
                """,
                exerciseHint = "Call `require(host.isNotBlank())` first, then `url = \"https://\$host:\$port\"`.",
                exerciseSolution = """
                    class ServerConfig(val host: String, val port: Int) {
                        val url: String
                        init {
                            require(host.isNotBlank()) { "Host required" }
                            url = "https://${'$'}host:${'$'}port"
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin proves definite initialization at compile time.",
                    "Never leak `this` or invoke `open` methods during `init`.",
                ),
                references = listOf("Kotlin Docs: Constructors & Initialization"),
                topics = listOf(
                    "Definite Assignment" to "Ensuring every property holds a valid value before construction returns.",
                    "Avoiding `this` Leakage" to "Preventing half-built objects from reaching callbacks or subclasses.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if a non-nullable `val title: String` is neither initialized inline nor assigned in every `init`/constructor path?",
                        options = listOf("Defaults to empty string", "Compile-time error: Property must be initialized", "Becomes null at runtime", "Turns into lateinit"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin requires definite assignment at compile time for non-abstract stored properties.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling an `open` method inside an `init` block can observe uninitialized subclass properties.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Superclass `init` runs before subclass property initializers.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `SessionToken(\"  x1 \", 10).ttl` evaluate to?",
                        options = listOf("10", "60", "0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`coerceAtLeast(60)` clamps `10` up to `60`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does reading a property declared *below* an `init` block fail?",
                        options = listOf(
                            "Properties must be `var`",
                            "Kotlin evaluates properties and `init` blocks strictly in top-to-bottom source order",
                            "`init` cannot read `val`",
                            "Only secondary constructors can initialize properties",
                        ),
                        correctIndices = setOf(1),
                        explanation = "A property declared below an `init` block has not run yet when that `init` block executes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why omit `val` on `rawPort` in `class ConfigSnapshot(rawPort: Int)`?",
                        options = listOf(
                            "To pass the input into `init`/initializers without keeping a duplicate backing field on instances",
                            "Because `Int` cannot be `val`",
                            "To make the parameter mutable",
                            "To disable null checking",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Constructor parameters without `val`/`var` are temporary construction arguments, not stored fields.",
                    ),
                ),
                previousLessonId = "kt-lesson-131",
                nextLessonId = "kt-lesson-133",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 2,
            title = "Class Initialization",
            description = "Master definite initialization guarantees and safe object setup.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-07-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-133",
                moduleId = modId,
                orderIndex = 3,
                title = "Primary Constructor Deep Dive",
                shortDescription = "Master primary constructor syntax, `val`/`var` property generation, visibility modifiers, and parameter vs property distinction.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Distinguish primary constructor parameters (`x: Int`) from stored properties (`val x: Int`).",
                    "Use the explicit `constructor` keyword when adding visibility or annotations.",
                    "Provide clean default parameter combinations instead of telescoping constructors.",
                ),
                introduction = "Kotlin's primary constructor sits right in the class header—concise for daily code, yet flexible enough for private factory construction and dependency injection annotations.",
                theory = """
                    Primary constructor mechanics:
                    - Adding `val` or `var` declares a stored property AND assigns the constructor parameter automatically.
                    - Omitting `val`/`var` makes the parameter visible only inside property initializers and `init` blocks.
                    - The `constructor` keyword is required only if you attach visibility (`private constructor`) or annotations (`@Inject constructor`).
                """,
                definitions = listOf(
                    "Primary Constructor" to "The single canonical constructor declared in the class header immediately after the class name.",
                    "Private Primary Constructor" to "A pattern restricting direct `Class(...)` calls so all instances go through factory functions.",
                ),
                syntax = """
                    class ApiEndpoint private constructor(
                        val baseUrl: String,
                        timeoutMs: Long = 5_000L,
                    ) {
                        val effectiveTimeout: Long = timeoutMs.coerceAtLeast(1_000L)
                        companion object {
                            fun create(url: String) = ApiEndpoint(url.trimEnd('/'))
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "private constructor(...)" to "Hides constructor outside the class while keeping `companion object` access.",
                    "timeoutMs: Long" to "Constructor-only parameter without `val`/`var`, dropped after initialization.",
                ),
                codeTitle = "Primary Constructor Properties, Visibility & Factory Entry",
                filePath = "src/main/kotlin/level07/PrimaryConstructorDeepDive.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    class EmailAddress private constructor(
                        val value: String,
                        val domain: String,
                    ) {
                        companion object {
                            fun parse(raw: String): EmailAddress? {
                                val clean = raw.trim().lowercase()
                                val atIdx = clean.indexOf('@')
                                if (atIdx <= 0 || atIdx == clean.lastIndex) return null
                                return EmailAddress(clean, clean.substring(atIdx + 1))
                            }
                        }
                    }

                    fun main() {
                        val email = EmailAddress.parse("  Dev@CodeMaster.IO ")
                        println("Email=${'$'}{email?.value}, Domain=${'$'}{email?.domain}")
                    }
                """,
                lineByLine = listOf(
                    "`private constructor` prevents external callers from writing invalid `EmailAddress(\"not-an-email\", \"\")`.",
                    "`value` and `domain` use `val`, generating read-only properties automatically.",
                    "`EmailAddress.parse(...)` validates and normalizes input before invoking the private primary constructor.",
                ),
                expectedOutput = """
                    Email=dev@codemaster.io, Domain=codemaster.io
                """,
                androidExample = """
                    // Hilt / Dagger ViewModel injection requires explicit `constructor`:
                    // class AcademyViewModel @Inject constructor(private val repo: AcademyRepository) : ViewModel()
                """,
                realWorldUseCase = "Validated value types (`EmailAddress`, `CurrencyAmount`) and DI-injected Android ViewModels/Repositories.",
                commonMistakes = listOf(
                    "Writing `@Inject class MyRepo(...)` without the `constructor` keyword (syntax error!).",
                    "Keeping constructor-only parameters around as unused `val` properties.",
                ),
                debuggingGuide = listOf(
                    "Whenever a class compiles with `@Inject` error in header, verify the `constructor` keyword appears between `@Inject` and `(...)`.",
                ),
                exerciseTitle = "Create a Validated HexColor via Private Constructor",
                exercisePrompt = "Make `HexColor` use `private constructor(val hex: String)` and a `companion object` `from(input: String): HexColor?` accepting `#` + 6 hex characters.",
                exerciseStarterCode = """
                    class HexColor private constructor(val hex: String) {
                        companion object {
                            fun from(input: String): HexColor? = null // TODO
                        }
                    }
                """,
                exerciseHint = "Trim/uppercase `input`, check `matches(Regex(\"#[0-9A-F]{6}\"))`, and return `HexColor(clean)`.",
                exerciseSolution = """
                    class HexColor private constructor(val hex: String) {
                        companion object {
                            fun from(input: String): HexColor? {
                                val clean = input.trim().uppercase()
                                return if (clean.matches(Regex("#[0-9A-F]{6}"))) HexColor(clean) else null
                            }
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`val`/`var` in the primary constructor creates stored properties; omitting them keeps values temporary.",
                    "Always include the `constructor` keyword when adding visibility modifiers or annotations.",
                ),
                references = listOf("Kotlin Docs: Primary Constructors"),
                topics = listOf(
                    "Constructor Parameters vs Properties" to "Choosing `val`/`var` vs initialization-only parameters.",
                    "Constructor Visibility & Annotations" to "Using `private constructor` and `@Inject constructor` cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When MUST the `constructor` keyword appear on a Kotlin primary constructor?",
                        options = listOf(
                            "Always on every class",
                            "When the primary constructor has annotations or visibility modifiers like `private`",
                            "Only inside `data class`",
                            "When a class has more than 3 parameters",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Visibility modifiers (`private`) and annotations (`@Inject`) require the `constructor` keyword.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A primary constructor in Kotlin can contain executable `println()` statements directly inside its parameter list.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Executable setup code belongs inside `init { ... }` blocks, not the parameter header.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `EmailAddress.parse(\"invalid.com\")` return?",
                        options = listOf("EmailAddress", "null", "Throws exception", "Empty string"),
                        correctIndices = setOf(1),
                        explanation = "`indexOf('@')` is `-1` (`<= 0`), so `parse` returns `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Identify the syntax error: `class Repo private (val source: String)`",
                        options = listOf(
                            "Missing `val` on `Repo`",
                            "Missing `constructor` keyword after `private`",
                            "`String` cannot be private",
                            "Missing `{}` body",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Must be written `class Repo private constructor(val source: String)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why pair a `private constructor` with a `companion object` factory?",
                        options = listOf(
                            "To guarantee all created instances passed factory validation/normalization",
                            "To double memory efficiency",
                            "Because `object` cannot have methods",
                            "To allow subclassing without `open`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "A private constructor funnels all instantiation through validated factory methods.",
                    ),
                ),
                previousLessonId = "kt-lesson-132",
                nextLessonId = "kt-lesson-134",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 3,
            title = "Primary Constructor Deep Dive",
            description = "Master primary constructors, parameter scoping, and private factories.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-07-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-134",
                moduleId = modId,
                orderIndex = 4,
                title = "Secondary Constructors",
                shortDescription = "Understand when secondary constructors are genuinely needed, how they declare properties, and how they differ from default parameters.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Write `constructor(...)` blocks inside a class body.",
                    "Remember that secondary constructors CANNOT declare `val`/`var` parameters.",
                    "Prefer default arguments over secondary constructors in pure Kotlin unless distinct initialization logic is needed.",
                ),
                introduction = "Default parameters eliminate 90% of overloaded Java-style constructors. Still, secondary constructors remain essential for custom Android `View` subclasses, legacy interop, or drastically different input shapes.",
                theory = """
                    Secondary constructor rules:
                    - Declared inside the class body using `constructor(...)`.
                    - Cannot use `val` or `var` in parameter lists—only the primary constructor declares properties directly.
                    - In a class WITH a primary constructor, every secondary constructor must delegate to it directly or indirectly via `: this(...)`.
                    - In a class WITHOUT a primary constructor (common in custom Android `View` subclasses), secondary constructors can delegate to `: super(...)`.
                """,
                definitions = listOf(
                    "Secondary Constructor" to "An additional `constructor(...)` declared inside a class body for alternate initialization entry points.",
                ),
                syntax = """
                    class LogEntry {
                        val level: String
                        val message: String

                        constructor(message: String) {
                            this.level = "INFO"
                            this.message = message
                        }

                        constructor(level: String, message: String) {
                            this.level = level
                            this.message = message
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "constructor(...)" to "Secondary constructor body declaration inside the class.",
                ),
                codeTitle = "Secondary Constructors Without a Primary Header",
                filePath = "src/main/kotlin/level07/SecondaryConstructors.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    class SupportTicket {
                        val ticketId: String
                        val priority: String
                        val notes: List<String>

                        constructor(ticketId: String, summary: String) {
                            this.ticketId = ticketId
                            this.priority = "NORMAL"
                            this.notes = listOf(summary)
                        }

                        constructor(ticketId: String, urgencyCode: Int, initialNotes: List<String>) {
                            this.ticketId = ticketId
                            this.priority = if (urgencyCode >= 3) "CRITICAL" else "ELEVATED"
                            this.notes = initialNotes.toList()
                        }
                    }

                    fun main() {
                        val quick = SupportTicket("TCK-10", "Login timeout")
                        val escalated = SupportTicket("TCK-11", 4, listOf("DB lock", "Alert sent"))
                        println("${'$'}{quick.ticketId}: ${'$'}{quick.priority} (${'$'}{quick.notes.size})")
                        println("${'$'}{escalated.ticketId}: ${'$'}{escalated.priority} (${'$'}{escalated.notes.size})")
                    }
                """,
                lineByLine = listOf(
                    "`SupportTicket` omits a primary constructor and declares uninitialized `val` properties.",
                    "Both secondary constructors assign every `val` property explicitly so Kotlin verifies definite assignment.",
                    "`this.notes = initialNotes.toList()` defensively copies caller input.",
                ),
                expectedOutput = """
                    TCK-10: NORMAL (1)
                    TCK-11: CRITICAL (2)
                """,
                androidExample = """
                    // Classic Android View subclass (requires secondary constructors with @JvmOverloads or two constructors):
                    // class BadgeView : View {
                    //     constructor(context: Context) : super(context)
                    //     constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)
                    // }
                """,
                realWorldUseCase = "Custom Android View classes (`Context` vs `AttributeSet`) and parsing disparate legacy payload shapes.",
                commonMistakes = listOf(
                    "Writing `constructor(val name: String)` inside a class body (`val`/`var` is disallowed on secondary constructors).",
                    "Writing 4 redundant secondary constructors instead of default parameters on one primary constructor.",
                ),
                debuggingGuide = listOf(
                    "If the compiler warns `Property must be initialized`, check every secondary constructor branch to confirm all properties were assigned.",
                ),
                exerciseTitle = "Add Timestamp Secondary Constructor",
                exercisePrompt = "Given `class Invoice`, add a secondary constructor taking `(id: String, cents: Int)` and a second taking `(id: String, dollars: Double)` converting dollars to cents.",
                exerciseStarterCode = """
                    class Invoice {
                        val id: String
                        val cents: Int
                        constructor(id: String, cents: Int) {
                            this.id = id
                            this.cents = cents
                        }
                        // Add second constructor accepting (id: String, dollars: Double)
                    }
                """,
                exerciseHint = "Multiply `dollars * 100` and call `.toInt()` (or delegate `: this(id, (dollars * 100).toInt())`).",
                exerciseSolution = """
                    class Invoice {
                        val id: String
                        val cents: Int
                        constructor(id: String, cents: Int) {
                            this.id = id
                            this.cents = cents
                        }
                        constructor(id: String, dollars: Double) : this(id, (dollars * 100).toInt())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Secondary constructors cannot declare `val`/`var` parameters.",
                    "Use default arguments or `companion object` factories first; reserve secondary constructors for distinct initialization contracts or Android View interop.",
                ),
                references = listOf("Kotlin Docs: Secondary Constructors"),
                topics = listOf(
                    "Secondary Constructor Syntax" to "Multiple `constructor(...)` entry points inside class bodies.",
                    "When Default Arguments Win" to "Avoiding boilerplate overloads in idiomatic Kotlin.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What fails to compile in `class User { constructor(val name: String) }`?",
                        options = listOf(
                            "`String` needs default value",
                            "`val` cannot be declared on a secondary constructor parameter",
                            "Missing `init` block",
                            "`User` must be `open`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Only primary constructors allow `val`/`var` inside their parameter list.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In pure Kotlin, default parameter values in the primary constructor can replace most overloaded secondary constructors.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Default arguments + `@JvmOverloads` cover nearly all overloads cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is `SupportTicket(\"T-9\", 2, listOf(\"A\")).priority`?",
                        options = listOf("NORMAL", "ELEVATED", "CRITICAL", "null"),
                        correctIndices = setOf(1),
                        explanation = "`2 >= 3` is `false`, so it selects `\"ELEVATED\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Android API commonly uses multiple secondary constructors calling `: super(...)`?",
                        options = listOf("`data class` DTOs", "Custom `android.view.View` subclasses", "`enum class` constants", "Top-level `object`s"),
                        correctIndices = setOf(1),
                        explanation = "Custom Views require `(Context)` and `(Context, AttributeSet?)` entry points.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When a class has NO primary constructor and two secondary constructors, where does each constructor assign properties?",
                        options = listOf(
                            "In a shared `init` block that runs after the secondary constructor",
                            "Directly inside its constructor body (or via delegating to `: this(...)`)",
                            "Only via `lateinit`",
                            "Kotlin auto-generates them",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Every constructor path must ensure non-nullable properties are assigned.",
                    ),
                ),
                previousLessonId = "kt-lesson-133",
                nextLessonId = "kt-lesson-135",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 4,
            title = "Secondary Constructors",
            description = "Use secondary constructors properly and distinguish them from default parameters.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-07-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-135",
                moduleId = modId,
                orderIndex = 5,
                title = "Constructor Delegation",
                shortDescription = "Channel all secondary constructors through `: this(...)` into a single canonical validation funnel.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Chain secondary constructors cleanly using `: this(...)`.",
                    "Trace execution order when delegating from a secondary constructor to the primary constructor.",
                    "Centralize invariants so no alternate constructor bypasses validation.",
                ),
                introduction = "Nothing creates subtle bugs faster than putting validation in constructor A and forgetting it in constructor B. Constructor delegation solves that by routing every path through one authoritative primary constructor.",
                theory = """
                    Delegation rules in Kotlin:
                    - If a class declares a primary constructor, **every** secondary constructor MUST delegate to it (directly via `: this(...)` or through another secondary constructor that does).
                    - During delegation, the **primary constructor and all `init` blocks execute BEFORE the secondary constructor body** runs!
                    - Therefore, `init` validation automatically guards objects created from any secondary constructor too.
                """,
                definitions = listOf(
                    "Constructor Delegation (`: this(...)`)" to "Forwarding construction from one constructor in the same class to another before executing the delegating body.",
                ),
                syntax = """
                    class Reservation(val roomId: String, val nights: Int) {
                        init { require(nights >= 1) { "Minimum 1 night" } }

                        constructor(roomId: String) : this(roomId, 1) {
                            println("Default 1-night reservation created")
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    ": this(...)" to "Delegates to another constructor of the exact same class before running the body block.",
                ),
                codeTitle = "Routing Secondary Constructors Through Primary Invariants",
                filePath = "src/main/kotlin/level07/ConstructorDelegation.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    class DiscountVoucher(val code: String, val percentOff: Int) {
                        init {
                            println("[1] init running for ${'$'}code (${'$'}percentOff%)")
                            require(code.isNotBlank()) { "Code required" }
                            require(percentOff in 1..90) { "Percent must be 1..90" }
                        }

                        constructor(tierName: String) : this("TIER_${'$'}{tierName.uppercase()}", 15) {
                            println("[2] secondary(tierName) body executed")
                        }

                        constructor() : this("WELCOME") {
                            println("[3] secondary() zero-arg body executed")
                        }
                    }

                    fun main() {
                        val v = DiscountVoucher()
                        println("Created: ${'$'}{v.code} -> ${'$'}{v.percentOff}%")
                    }
                """,
                lineByLine = listOf(
                    "`DiscountVoucher()` delegates to `constructor(tierName: String)` with `\"WELCOME\"`.",
                    "`constructor(\"WELCOME\")` delegates to the primary constructor with `\"TIER_WELCOME\", 15`.",
                    "Primary `init` executes FIRST (`[1]`), then `[2]`, and finally `[3]` unwinds back to `main`.",
                ),
                expectedOutput = """
                    [1] init running for TIER_WELCOME (15%)
                    [2] secondary(tierName) body executed
                    [3] secondary() zero-arg body executed
                    Created: TIER_WELCOME -> 15%
                """,
                androidExample = """
                    // Android Compose/ViewModel Helper:
                    // `constructor(savedStateHandle: SavedStateHandle) : this(savedStateHandle["courseId"] ?: DEFAULT_COURSE_ID)`
                """,
                realWorldUseCase = "Discount engines, DTO adapters converting legacy formats into canonical domain objects without duplicating checks.",
                commonMistakes = listOf(
                    "Trying to delegate conditionally inside the constructor body (delegation happens in the header `: this(...)`, before `{ ... }`).",
                    "Creating circular delegation (`A -> B -> A`), which the Kotlin compiler rejects.",
                ),
                debuggingGuide = listOf(
                    "Number logs in `init` and constructor bodies when tracing multi-hop `: this(...)` chains.",
                ),
                exerciseTitle = "Chain Convenience Constructor with Validation",
                exercisePrompt = "Add `constructor(celsius: Double) : this(...)` to `Temperature(val kelvin: Double)` converting `celsius + 273.15` while `init` enforces `kelvin >= 0.0`.",
                exerciseStarterCode = """
                    class Temperature(val kelvin: Double) {
                        init { require(kelvin >= 0.0) { "Below absolute zero" } }
                        // Add secondary constructor taking celsius: Double
                    }
                """,
                exerciseHint = "Write `constructor(celsius: Double) : this(celsius + 273.15)`.",
                exerciseSolution = """
                    class Temperature(val kelvin: Double) {
                        init { require(kelvin >= 0.0) { "Below absolute zero" } }
                        constructor(celsius: Double) : this(celsius + 273.15)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Every secondary constructor in a class with a primary constructor must delegate via `: this(...)`.",
                    "Primary `init` runs before any secondary constructor body executes.",
                ),
                references = listOf("Kotlin Docs: Constructor Delegation"),
                topics = listOf(
                    "Mandatory Delegation Chains" to "Routing all secondary entry points into the primary constructor.",
                    "Delegation Unwinding Order" to "How `init` runs first before chained bodies execute outward.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `DiscountVoucher()`, what executes FIRST?",
                        options = listOf(
                            "`[3]` zero-arg constructor body",
                            "`[2]` `tierName` constructor body",
                            "`[1]` primary constructor & `init` block",
                            "They run in parallel",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Delegation resolves inward to the primary constructor first, running `init` before any secondary body.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A class with a primary constructor may define a secondary constructor that does NOT call `: this(...)`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Every secondary constructor must delegate to the primary constructor directly or indirectly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What happens if someone calls `DiscountVoucher(\"\")` where `percentOff` defaults to `15`?",
                        options = listOf("Succeeds", "Fails in `init`? No, \"TIER_\" is non-blank so it prints `[1]` and `[2]`", "Returns null", "Skips `init`"),
                        correctIndices = setOf(1),
                        explanation = "`\"TIER_\"` is non-blank, and `init` ALWAYS runs after `: this(...)` delegation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `constructor(a: Int) { this(a, 0) }` fail to compile?",
                        options = listOf(
                            "`this(...)` must appear in the header after `:`, not inside `{ ... }`",
                            "`a` needs `val`",
                            "Missing `super`",
                            "Zero cannot be passed",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Constructor delegation syntax in Kotlin is `constructor(a: Int) : this(a, 0) { ... }`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `: this(...)` delegation safer than copy-pasting initialization logic across constructors?",
                        options = listOf(
                            "Guarantees every alternate constructor passes the exact same `init` invariants",
                            "Reduces APK file permissions",
                            "Allows modifying `val` fields later",
                            "Avoids creating classes",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Centralizing validation in the primary constructor + `init` prevents validation gaps.",
                    ),
                ),
                previousLessonId = "kt-lesson-134",
                nextLessonId = "kt-lesson-136",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 5,
            title = "Constructor Delegation",
            description = "Channel secondary constructors through `: this(...)` and centralized invariants.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-07-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-136",
                moduleId = modId,
                orderIndex = 6,
                title = "init Blocks and Initialization Order",
                shortDescription = "Trace exact top-to-bottom evaluation of property initializers, multiple `init` blocks, and secondary constructor bodies.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Predict the exact execution sequence of properties and multiple `init` blocks.",
                    "Know why source declaration order matters for dependent properties.",
                    "Combine `init` blocks cleanly without confusing control flow.",
                ),
                introduction = "When a class mixes inline property initializers with one or more `init` blocks, Kotlin does NOT magically group all properties first or all `init` blocks first—it runs them strictly from top to bottom as written in the file.",
                theory = """
                    Exact Kotlin initialization order for a single class:
                    1. Primary constructor parameter values arrive.
                    2. All property initializers and `init { ... }` blocks inside the class body execute **interleaved in textual top-to-bottom order**.
                    3. Only AFTER every property initializer and `init` block finishes does the delegated secondary constructor body run.
                """,
                definitions = listOf(
                    "Interleaved Initialization" to "Top-to-bottom source order execution mixing property declarations and `init` blocks.",
                ),
                syntax = """
                    class Pipeline(name: String) {
                        val step1 = name.uppercase()
                        init { println("After step1: ${'$'}step1") }
                        val step2 = "${'$'}step1-READY"
                        init { println("After step2: ${'$'}step2") }
                    }
                """,
                syntaxSymbols = listOf(
                    "init { ... }" to "Initializer block executed as part of the primary constructor in textual order.",
                ),
                codeTitle = "Tracing Multiple init Blocks, Properties & Secondary Constructor",
                filePath = "src/main/kotlin/level07/InitOrderTrace.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    class BuildTarget(rawName: String) {
                        val firstProp: String = "1:${'$'}rawName".also(::println)

                        init {
                            println("2:init-A sees ${'$'}firstProp")
                        }

                        val secondProp: String = "3:${'$'}firstProp-compiled".also(::println)

                        init {
                            println("4:init-B sees ${'$'}secondProp")
                        }

                        constructor(prefix: String, suffix: String) : this("${'$'}prefix-${'$'}suffix") {
                            println("5:secondary constructor body sees ${'$'}secondProp")
                        }
                    }

                    fun main() {
                        BuildTarget("android", "release")
                    }
                """,
                lineByLine = listOf(
                    "`firstProp` runs first (`1:android-release`), calling `.also(::println)`.",
                    "First `init` block runs second (`2:init-A`).",
                    "`secondProp` runs third, reading `firstProp` safely because `firstProp` appeared above it.",
                    "Second `init` runs fourth, and the secondary constructor body runs LAST (`5:...`).",
                ),
                expectedOutput = """
                    1:android-release
                    2:init-A sees 1:android-release
                    3:1:android-release-compiled
                    4:init-B sees 3:1:android-release-compiled
                    5:secondary constructor body sees 3:1:android-release-compiled
                """,
                androidExample = """
                    // ViewModel Caution:
                    // Always place `private val _uiState = MutableStateFlow(...)` ABOVE `init { refresh() }`
                    // so `refresh()` never hits an uninitialized flow if declared out of order!
                """,
                realWorldUseCase = "Avoiding initialization-order `NullPointerException` bugs in Android ViewModels, parsers, and DSL builders.",
                commonMistakes = listOf(
                    "Putting `init { setup(service) }` ABOVE `private val service = ServiceImpl()`—reading `service` before it initializes!",
                ),
                debuggingGuide = listOf(
                    "Whenever a non-nullable `val` throws an unexpected `NullPointerException` during startup, move all `init` blocks BELOW all property initializers.",
                ),
                exerciseTitle = "Fix Inverted Initialization Order",
                exercisePrompt = "Reorder the property and `init` block in `Banner` so `tag` prints `[HELLO]` instead of crashing or printing `null`.",
                exerciseStarterCode = """
                    class Banner(title: String) {
                        init { println("[${'$'}tag]") }
                        val tag = title.uppercase()
                    }
                """,
                exerciseHint = "Move `val tag = title.uppercase()` above `init`.",
                exerciseSolution = """
                    class Banner(title: String) {
                        val tag = title.uppercase()
                        init { println("[${'$'}tag]") }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Property initializers and `init` blocks execute strictly top-to-bottom in source order.",
                    "Place all properties above `init` blocks as a clean architectural convention.",
                ),
                references = listOf("Kotlin Docs: Classes — Constructors & Init Order"),
                topics = listOf(
                    "Top-to-Bottom Execution" to "Interleaved evaluation of properties and `init` blocks.",
                    "Property-Before-Init Rule" to "Preventing forward-reference NPEs during construction.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In what order do properties and multiple `init` blocks execute inside a class?",
                        options = listOf(
                            "All properties first, then all `init` blocks",
                            "Strictly top-to-bottom in the order they appear in source code",
                            "All `init` blocks first, then properties",
                            "Alphabetical order",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin interleaves property initializers and `init` blocks in textual order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "When does a secondary constructor's `{ ... }` body run relative to `init` blocks?",
                        options = listOf(
                            "Before `init`",
                            "After ALL property initializers and ALL `init` blocks finish",
                            "Interleaved between `init` blocks",
                            "Instead of `init`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "The delegated primary constructor (including all properties and `init` blocks) finishes before the secondary constructor body executes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A class in Kotlin can have more than one `init` block.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True, though grouping setup into one `init` block below properties is usually clearest.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What error causes `Variable 'tag' must be initialized` when `init { println(tag) }` precedes `val tag = \"KT\"`?",
                        options = listOf(
                            "Forward reference: `tag` is read in `init` before its declaration below",
                            "`tag` cannot be printed",
                            "`init` needs parameters",
                            "`val` must be `lateinit`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Kotlin catches forward references in `init` blocks before `tag` is initialized.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What is the safest ordering rule for ViewModels and complex classes?",
                        options = listOf(
                            "Declare all properties above `init` blocks",
                            "Put `init` at line 1 of every class",
                            "Avoid `val` properties completely",
                            "Declare `lateinit` on primitives",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Declaring properties above `init` guarantees every dependency exists when `init` executes.",
                    ),
                ),
                previousLessonId = "kt-lesson-135",
                nextLessonId = "kt-lesson-137",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 6,
            title = "init Blocks and Initialization Order",
            description = "Trace exact top-to-bottom execution order of properties, init blocks, and constructors.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-07-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-137",
                moduleId = modId,
                orderIndex = 7,
                title = "Properties and Backing Fields",
                shortDescription = "Understand when Kotlin allocates a JVM backing field (`field`) vs computed properties, and build the Bank Account Class System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Distinguish stored properties with backing fields from stateless computed properties.",
                    "Avoid infinite recursion inside getters/setters by referencing `field`.",
                    "Design the Bank Account Class System with encapsulated balance, transactions, and constructors.",
                ),
                introduction = "In Kotlin, writing `account.balance` looks like reading a plain field, yet it compiles to clean property accessors—allowing you to change storage vs computation later without breaking callers.",
                theory = """
                    How Kotlin decides whether to generate a **backing field**:
                    - A backing field is generated automatically for `val`/`var` properties with default accessors, OR whenever a custom `get()`/`set()` explicitly mentions `field`.
                    - A computed property (`val isOverdrawn: Boolean get() = balanceCents < 0`) has **no backing field** (`0` extra bytes per instance!).
                    - Never write `balance = value` inside `balance`'s own `set(value)`—that calls the setter recursively until `StackOverflowError`! Always assign `field = value`.
                """,
                definitions = listOf(
                    "Backing Field (`field`)" to "The compiler-generated private memory slot accessible strictly inside a property's custom `get()` and `set()` accessors.",
                    "Computed Property" to "A property whose `get()` derives its result dynamically on each access without storing state in memory.",
                ),
                syntax = """
                    var accountLabel: String = "Main"
                        set(value) {
                            field = value.trim().ifEmpty { "Main" }
                        }

                    val isEmptyLabel: Boolean
                        get() = accountLabel.isBlank() // No backing field!
                """,
                syntaxSymbols = listOf(
                    "field" to "Special identifier referencing the actual stored field inside `get()`/`set()`.",
                ),
                codeTitle = "Practical Project 2: Bank Account Class System",
                filePath = "src/main/kotlin/level07/BankAccountSystem.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 2 Responsibilities: `BankAccount` owns `accountNumber`, `holderName`, encapsulated `balanceCents`, immutable audit ledger `transactions`, `deposit()`, and `withdraw()`; `BankLedger` tracks accounts.",
                sourceCode = """
                    package level07

                    data class AccountTx(val type: String, val amountCents: Long, val note: String)

                    class BankAccount(
                        val accountNumber: String,
                        holderName: String,
                        initialDepositCents: Long = 0L,
                    ) {
                        var holderName: String = holderName.trim()
                            set(value) {
                                val clean = value.trim()
                                require(clean.isNotEmpty()) { "Holder name cannot be blank" }
                                field = clean
                            }

                        var balanceCents: Long = initialDepositCents
                            private set

                        private val _ledger = mutableListOf<AccountTx>()
                        val ledger: List<AccountTx> get() = _ledger.toList() // Computed, no backing field

                        val balanceDollars: Double
                            get() = balanceCents / 100.0 // Computed, no backing field

                        init {
                            require(accountNumber.isNotBlank()) { "Account number required" }
                            require(this.holderName.isNotEmpty()) { "Holder name required" }
                            require(initialDepositCents >= 0L) { "Initial deposit cannot be negative" }
                            if (initialDepositCents > 0L) {
                                _ledger += AccountTx("OPEN", initialDepositCents, "Opening deposit")
                            }
                        }

                        fun deposit(amountCents: Long, note: String = "Deposit") {
                            require(amountCents > 0L) { "Deposit must be positive" }
                            balanceCents += amountCents
                            _ledger += AccountTx("CREDIT", amountCents, note)
                        }

                        fun withdraw(amountCents: Long, note: String = "Withdrawal"): Boolean {
                            require(amountCents > 0L) { "Withdrawal must be positive" }
                            if (amountCents > balanceCents) return false
                            balanceCents -= amountCents
                            _ledger += AccountTx("DEBIT", amountCents, note)
                            return true
                        }
                    }

                    fun main() {
                        val acct = BankAccount("BK-8840", "  Rohan Verma ", 25_000L)
                        acct.deposit(5_000L, "Salary bonus")
                        val ok = acct.withdraw(12_000L, "Rent")
                        println("${'$'}{acct.holderName} | Ok=${'$'}ok | Balance=${'$'}{'$'}${'$'}{acct.balanceDollars} | Txs=${'$'}{acct.ledger.size}")
                    }
                """,
                lineByLine = listOf(
                    "`holderName` trims whitespace in its custom `set(value)` using `field = clean` (no infinite recursion).",
                    "`balanceCents` uses `private set` so outside code can read `acct.balanceCents` directly while only `deposit`/`withdraw` can mutate it.",
                    "`ledger` and `balanceDollars` are computed properties occupying zero extra instance fields.",
                    "Constructor validation in `init` guarantees no account starts with blank IDs or negative balance.",
                ),
                expectedOutput = """
                    Rohan Verma | Ok=true | Balance=$180.0 | Txs=3
                """,
                androidExample = """
                    // Android Compose UI State pattern:
                    // `val canSubmit: Boolean get() = email.isNotBlank() && password.length >= 8`
                    // Derived UI flags belong as computed getters instead of duplicated `Boolean` fields that fall out of sync!
                """,
                realWorldUseCase = "Banking ledgers, fintech wallets, and Android ViewModel UI models where derived booleans stay derived without storage bloat.",
                commonMistakes = listOf(
                    "Writing `holderName = clean` inside `holderName`'s own `set(value)` instead of `field = clean` -> `StackOverflowError`.",
                    "Forgetting `private set` on sensitive properties like `balanceCents`.",
                ),
                debuggingGuide = listOf(
                    "If you get `StackOverflowError` when assigning a property, inspect its `set(value)` immediately for an accidental self-assignment instead of `field =`.",
                ),
                exerciseTitle = "Guard Minimum Balance Property",
                exercisePrompt = "Write `var dailyLimitCents: Long = 50_000L` with a custom `set(value)` rejecting values `< 0L` using `require` and storing via `field`.",
                exerciseStarterCode = """
                    class CardSettings {
                        var dailyLimitCents: Long = 50_000L
                            // Add custom setter here
                    }
                """,
                exerciseHint = "`set(value) { require(value >= 0L); field = value }`.",
                exerciseSolution = """
                    class CardSettings {
                        var dailyLimitCents: Long = 50_000L
                            set(value) {
                                require(value >= 0L) { "Limit cannot be negative" }
                                field = value
                            }
                    }
                """,
                miniProject = "Project 2 (`BankAccount` + `AccountTx`): `BankAccount` owns `accountNumber`, validated `holderName`, `private set` `balanceCents`, and `_ledger: MutableList<AccountTx>`, supporting safe `deposit` and `withdraw` workflows.",
                summary = listOf(
                    "Use `field` inside `get()`/`set()` to read or mutate the generated storage slot.",
                    "Computed properties (`get() = ...` without `field`) require zero storage in memory.",
                ),
                references = listOf("Kotlin Docs: Properties — Backing Fields"),
                topics = listOf(
                    "Backing Field Generation" to "When Kotlin creates `field` vs stateless computed getters.",
                    "Avoiding Setter Recursion" to "Why `field = value` avoids `StackOverflowError`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if a custom `set(value)` writes `title = value` instead of `field = value`?",
                        options = listOf(
                            "Optimizes into direct access",
                            "Calls the setter recursively until `StackOverflowError`",
                            "Throws `NullPointerException`",
                            "Does nothing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Assigning the property name inside its own setter invokes the setter again endlessly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `val total: Int get() = count * price` allocates a backing field on every object instance.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Because `get()` does not reference `field`, Kotlin generates no backing field.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "With `BankAccount(\"BK-1\", \"Ada\", 25_000L)`, what does `acct.withdraw(30_000L)` return?",
                        options = listOf("true", "false", "Throws IllegalArgumentException", "-5000"),
                        correctIndices = setOf(1),
                        explanation = "`30_000L > 25_000L` returns `false` without corrupting balance.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `val age: Int get() = field` with NO initializer fail if `age` has no backing value?",
                        options = listOf(
                            "A property referencing `field` must have an initial value (or be assigned in `init`)",
                            "`Int` cannot use `field`",
                            "Getters cannot return `field`",
                            "Needs `lateinit`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "If `field` is used, Kotlin allocates a backing field that must be initialized.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does `var balanceCents: Long = 0L; private set` achieve?",
                        options = listOf(
                            "External callers can read `balanceCents` cleanly, while only methods inside `BankAccount` can modify it",
                            "Nobody can read or write `balanceCents`",
                            "Makes `balanceCents` constant forever",
                            "Exposes `balanceCents` only in subclasses",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`private set` keeps reads public while restricting writes to class internals.",
                    ),
                ),
                previousLessonId = "kt-lesson-136",
                nextLessonId = "kt-lesson-138",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 7,
            title = "Properties and Backing Fields",
            description = "Understand backing fields, computed properties, and build the Bank Account Class System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-07-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-138",
                moduleId = modId,
                orderIndex = 8,
                title = "Custom Getters and Setters",
                shortDescription = "Use custom getters/setters for normalization, clamping, and read-only projections—and build User Profile & Settings Models.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Author clean custom getters and setters with `get()` and `set(value)`.",
                    "Apply normalization and clamping cleanly inside property setters.",
                    "Build Project 6: User Profile and Settings Models with validated preferences.",
                ),
                introduction = "Unlike Java, where fields are wrapped in boilerplate `getX()`/`setX()` from day one just in case, Kotlin encourages natural property access first and lets you attach custom `get()`/`set()` logic later without changing call sites.",
                theory = """
                    Idiomatic Kotlin uses custom accessors when:
                    - **Normalizing or sanitizing** writes (trimming handles, lowercasing usernames, clamping font sizes).
                    - **Formatting or projecting** reads without duplicating stored values.
                    - **Restricting setter visibility** (`protected set` or `private set`).
                    Wait: avoid putting slow network/disk calls or throwing surprises inside `get()`—callers expect property reads to be fast and side-effect free!
                """,
                definitions = listOf(
                    "Custom Accessor" to "User-defined `get()` or `set(value)` behavior attached to a Kotlin property.",
                    "Backing Property" to "A `private val _x` paired with a public `val x` exposing a narrower read-only type (e.g., `MutableStateFlow` -> `StateFlow`).",
                ),
                syntax = """
                    var fontScale: Float = 1.0f
                        set(value) { field = value.coerceIn(0.8f, 1.6f) }

                    val displayHandle: String
                        get() = "@${'$'}username"
                """,
                syntaxSymbols = listOf(
                    "set(value)" to "Custom mutator invoked automatically on `obj.prop = value`.",
                    "get()" to "Custom accessor invoked automatically on `obj.prop`.",
                ),
                codeTitle = "Practical Project 6: User Profile and Settings Models",
                filePath = "src/main/kotlin/level07/UserProfileSettingsModels.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 6 Responsibilities: `UserSettings` clamps UI font scale and manages flags; `UserProfile` normalizes `handle`, exposes computed `displayTag`, and aggregates `UserSettings`.",
                sourceCode = """
                    package level07

                    class UserSettings {
                        var fontScale: Float = 1.0f
                            set(value) {
                                field = value.coerceIn(0.85f, 1.50f)
                            }

                        var darkModeEnabled: Boolean = true
                        var notificationsPausedUntilMs: Long = 0L
                            set(value) {
                                field = value.coerceAtLeast(0L)
                            }

                        val isQuietHoursActive: Boolean
                            get() = notificationsPausedUntilMs > 0L
                    }

                    class UserProfile(
                        val userId: String,
                        initialHandle: String,
                        val settings: UserSettings = UserSettings(),
                    ) {
                        var handle: String = normalize(initialHandle)
                            set(value) {
                                field = normalize(value)
                            }

                        val mentionTag: String
                            get() = "@${'$'}handle"

                        private fun normalize(raw: String): String {
                            val clean = raw.trim().lowercase().replace(" ", "_")
                            require(clean.isNotEmpty()) { "Handle cannot be blank" }
                            return clean
                        }
                    }

                    fun main() {
                        val profile = UserProfile("U-10", "  Aarav Mehta ")
                        profile.settings.fontScale = 3.2f
                        profile.handle = "  Aarav Dev "
                        println("${'$'}{profile.mentionTag} | scale=${'$'}{profile.settings.fontScale} | quiet=${'$'}{profile.settings.isQuietHoursActive}")
                    }
                """,
                lineByLine = listOf(
                    "`UserSettings.fontScale` clamps incoming values cleanly to `0.85f..1.50f` in `set(value)`.",
                    "`isQuietHoursActive` derives its boolean on demand from `notificationsPausedUntilMs`.",
                    "`UserProfile` normalizes `handle` identically on creation and every reassignment, exposing `@handle` via `mentionTag`.",
                ),
                expectedOutput = """
                    @aarav_dev | scale=1.5 | quiet=false
                """,
                androidExample = """
                    // Android Compose ViewModel Backing Property Pattern:
                    // private val _settings = MutableStateFlow(UserSettings())
                    // val settings: StateFlow<UserSettings> get() = _settings.asStateFlow()
                """,
                realWorldUseCase = "App settings, user handles, theme preferences, and normalized form inputs across mobile apps.",
                commonMistakes = listOf(
                    "Note that assigning a default value `var handle = normalize(initialHandle)` in the property initializer does NOT call `set(value)`—so normalize in the initializer (or `init`) as well!",
                ),
                debuggingGuide = listOf(
                    "Remember: `var prop = x` runs the backing-field initializer directly; `set(value)` runs only on subsequent `obj.prop = y` assignments!",
                ),
                exerciseTitle = "Normalize Email Property",
                exercisePrompt = "Declare `var email: String = \"user@example.com\"` with a custom `set(value)` that trims whitespace and converts to lowercase.",
                exerciseStarterCode = """
                    class ContactForm {
                        var email: String = "user@example.com"
                            // Add custom setter here
                    }
                """,
                exerciseHint = "`set(value) { field = value.trim().lowercase() }`.",
                exerciseSolution = """
                    class ContactForm {
                        var email: String = "user@example.com"
                            set(value) {
                                field = value.trim().lowercase()
                            }
                    }
                """,
                miniProject = "Project 6 (`UserProfile` + `UserSettings`): `UserProfile` has-a `UserSettings` (composition), enforces handle normalization via custom setter, and computes `mentionTag` dynamically.",
                summary = listOf(
                    "Initializers write directly to the backing slot without invoking `set(value)`.",
                    "Keep `get()` fast and pure; use `set(value)` for normalization or invariant checks.",
                ),
                references = listOf("Kotlin Docs: Getters and Setters"),
                topics = listOf(
                    "Setter Normalization & Clamping" to "Enforcing bounds automatically on reassignment.",
                    "Backing Property Idiom" to "Exposing read-only interfaces over private mutable state.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Initial property assignment `var x: Int = 5` calls `set(value)` during construction.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! The initializer writes directly into the backing field; `set(value)` only runs on explicit reassignments.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `profile.settings.fontScale` become after `profile.settings.fontScale = 3.2f`?",
                        options = listOf("3.2f", "1.5f", "1.0f", "Throws exception"),
                        correctIndices = setOf(1),
                        explanation = "`coerceIn(0.85f, 1.50f)` clamps `3.2f` down to `1.5f`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why should custom `get()` blocks avoid network calls or heavy allocations?",
                        options = listOf(
                            "Callers treat `obj.prop` reads as cheap field access; heavy `get()` logic belongs in a `fun`",
                            "Kotlin forbids function calls inside `get()`",
                            "`get()` cannot return objects",
                            "It breaks `data class`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Properties communicate fast state reads; expensive work belongs in explicitly named functions.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `UserProfile` call `normalize(initialHandle)` on `var handle` even though `set(value)` also calls `normalize(value)`?",
                        options = listOf(
                            "Because property initializers bypass `set(value)`",
                            "To execute normalization twice",
                            "Because `normalize` is private",
                            "To avoid backing fields",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Normalizing in the initializer (or `init`) guarantees the initial value matches the setter invariant.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which syntax defines a custom getter correctly?",
                        options = listOf(
                            "`val label get(): String = \"OK\"`",
                            "`val label: String get() = \"OK\"`",
                            "`get val label: String = \"OK\"`",
                            "`val label() = \"OK\"`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Return type belongs on the property (or inferred from `get()`), with `get()` placed after the declaration.",
                    ),
                ),
                previousLessonId = "kt-lesson-137",
                nextLessonId = "kt-lesson-139",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 8,
            title = "Custom Getters and Setters",
            description = "Sanitize, clamp, and project properties using custom getters/setters and backing properties.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module09(): CourseModule {
        val modId = "kt-level-07-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-139",
                moduleId = modId,
                orderIndex = 9,
                title = "Visibility Modifiers in Practice",
                shortDescription = "Apply `private`, `protected`, `internal`, and `public` thoughtfully across files, classes, and Gradle modules.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Compare visibility scopes of `private`, `protected`, `internal`, and `public`.",
                    "Remember how top-level `private` differs from class-member `private`.",
                    "Use `internal` to hide Gradle module implementation details cleanly.",
                ),
                introduction = "Visibility is architectural armor. In multi-module Android projects, exposing every helper `public` creates accidental coupling—making refactors painful. Kotlin's `internal` modifier solves module-level encapsulation natively.",
                theory = """
                    Kotlin visibility summary:
                    - **`public`** (default): Visible everywhere.
                    - **`internal`**: Visible only inside the **same Gradle compilation module** (great for `Level7ContentPart1`, Room entities/DAOs, or internal repositories!).
                    - **`protected`**: Visible inside the class and its subclasses (NOT allowed on top-level declarations!).
                    - **`private`**: Inside a class -> class-only (excluding subclasses). At top level -> visible only inside that `.kt` file!
                """,
                definitions = listOf(
                    "`internal`" to "Visibility restricted to the current compilation module (`:app`, `:core-data`, etc.).",
                    "Compilation Module" to "A group of Kotlin files compiled together (such as an Android `:app` module or library Gradle module).",
                ),
                syntax = """
                    internal class TokenCache {
                        private val store = mutableMapOf<String, String>()
                        protected fun clearAll() { /* open subclass hook if class is open */ }
                    }
                """,
                syntaxSymbols = listOf(
                    "internal" to "Visible across the same Gradle module, hidden from other modules.",
                    "private (top-level)" to "File-private declaration invisible to other files in the same package.",
                ),
                codeTitle = "Scoping Domain Contracts vs Internal Helpers",
                filePath = "src/main/kotlin/level07/VisibilityModifiersDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    private fun formatInternalTag(raw: String): String = "[SYS-${'$'}{raw.uppercase()}]"

                    internal class AuditLogger {
                        private val events = mutableListOf<String>()

                        fun record(event: String) {
                            events += formatInternalTag(event)
                        }

                        fun exportCount(): Int = events.size
                    }

                    open class BaseService(protected val serviceCode: String) {
                        protected fun signPayload(data: String): String = "${'$'}serviceCode:${'$'}data"
                    }

                    class AuthService : BaseService("AUTH-V1") {
                        fun issueToken(user: String): String = signPayload(user)
                    }

                    fun main() {
                        val logger = AuditLogger()
                        logger.record("login")
                        val auth = AuthService()
                        println("${'$'}{auth.issueToken("neha")} | logs=${'$'}{logger.exportCount()}")
                    }
                """,
                lineByLine = listOf(
                    "`formatInternalTag` is top-level `private`, so only functions/classes inside this exact file can call it.",
                    "`AuditLogger` is `internal`, usable anywhere in `:app` (notice `Level1ContentPart1`..`Level7ContentPart1` in CodeMaster Academy itself!), hidden if `:app` were a library.",
                    "`serviceCode` and `signPayload` are `protected` so `AuthService` can use them while external callers cannot.",
                ),
                expectedOutput = """
                    AUTH-V1:neha | logs=1
                """,
                androidExample = """
                    // Look at CodeMaster Academy's own `Level7ContentPart1` object:
                    // `internal object Level7ContentPart1` hides catalog builder internals from external modules while sharing across `com.example`!
                """,
                realWorldUseCase = "Modular Android Clean Architecture hiding Room DAOs, network DTOs, and mappers inside `:data` using `internal`.",
                commonMistakes = listOf(
                    "Assuming Kotlin `internal` behaves like Java's package-private (it doesn't—`internal` scopes to the entire Gradle module, and Kotlin has NO package-private modifier).",
                    "Trying to put `protected` on a top-level function or class.",
                ),
                debuggingGuide = listOf(
                    "If a Java caller unexpectedly sees an `internal` Kotlin method, note that bytecode emits `public` with a mangled name—keep sensitive secrets off public API surfaces.",
                ),
                exerciseTitle = "Choose Correct Visibility Modifier",
                exercisePrompt = "Declare a top-level file-private helper `computeHash` and a module-internal `class KeyVault` with a `private val keys` list.",
                exerciseStarterCode = """
                    // Add file-private helper and module-internal KeyVault
                """,
                exerciseHint = "Use `private fun computeHash(...)` at top level and `internal class KeyVault`.",
                exerciseSolution = """
                    private fun computeHash(input: String): Int = input.hashCode()

                    internal class KeyVault {
                        private val keys = mutableListOf<Int>()
                        fun addKey(raw: String) { keys += computeHash(raw) }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Top-level `private` limits access to the single `.kt` file.",
                    "`internal` restricts access cleanly to the same Gradle compilation module.",
                ),
                references = listOf("Kotlin Docs: Visibility Modifiers"),
                topics = listOf(
                    "Class vs Top-Level Visibility" to "How `private` and `protected` behave in each scope.",
                    "Module Encapsulation (`internal`)" to "Protecting implementation layers in multi-module Android builds.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the scope of a top-level `private fun helper()` in Kotlin?",
                        options = listOf(
                            "Accessible anywhere in the same package",
                            "Accessible only inside the exact `.kt` file where it is declared",
                            "Accessible across the entire Gradle module",
                            "Accessible only to subclasses",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Top-level `private` declarations are visible solely within the containing file.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin allows the `protected` modifier on top-level classes.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `protected` only applies to class members (visible in the class and subclasses).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which visibility modifier hides a repository implementation across Gradle module boundaries while sharing it across files in `:data`?",
                        options = listOf("`private`", "`protected`", "`internal`", "`public`"),
                        correctIndices = setOf(2),
                        explanation = "`internal` restricts visibility strictly to the same compilation module.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Inside `BaseService`, can `main()` call `AuthService().signPayload(\"hi\")` directly?",
                        options = listOf("Yes", "No — `signPayload` is `protected` so only subclasses can call it", "Only if `AuthService` is `data`", "Only in the same file"),
                        correctIndices = setOf(1),
                        explanation = "`protected` members are invisible to unrelated callers, even in the same file.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is Kotlin's default visibility `public` rather than Java's package-private?",
                        options = listOf(
                            "Concise default for libraries while using `internal` + `private` explicitly where boundaries matter",
                            "Kotlin has no packages",
                            "Because Kotlin doesn't support encapsulation",
                            "Performance optimization",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Clean APIs stay explicit; `private` and `internal` enforce encapsulation deliberately.",
                    ),
                ),
                previousLessonId = "kt-lesson-138",
                nextLessonId = "kt-lesson-140",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 9,
            title = "Visibility Modifiers in Practice",
            description = "Apply private, protected, internal, and public visibility across files and Gradle modules.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
