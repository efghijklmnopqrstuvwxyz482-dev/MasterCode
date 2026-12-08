package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level7ContentPart3 {

    fun buildModules19To26(): List<CourseModule> = listOf(
        module19(),
        module20(),
        module21(),
        module22(),
        module23(),
        module24(),
        module25(),
        module26(),
    )

    private fun module19(): CourseModule {
        val modId = "kt-level-07-module-19"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-149",
                moduleId = modId,
                orderIndex = 19,
                title = "Object Declarations",
                shortDescription = "Create thread-safe singletons cleanly with Kotlin `object`, `data object`, initialization semantics, and interface conformance.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Declare lazy, thread-safe singletons using `object Name { ... }`.",
                    "Distinguish `object` singletons from `class` + companion helpers.",
                    "Avoid hidden mutable global state inside singletons.",
                ),
                introduction = "Java singletons require private constructors, volatile static fields, and double-checked locking boilerplate. Kotlin replaces all of that with one keyword: `object`—guaranteeing thread-safe lazy instantiation on first access.",
                theory = """
                    Kotlin `object` declaration facts:
                    - Initializes **lazily and thread-safely** (backed by JVM static initializer `INSTANCE`) the first time any property/method is accessed.
                    - Can inherit from classes and implement **interfaces** (`object SystemClock : Clock`).
                    - Cannot have constructors (`object Bad(val x: Int)` is illegal).
                    - **Design Warning**: Stateless objects (`QuizEvaluator`, `KotlinCurriculumCatalog`) are awesome; **mutable global `object` state** breaks unit tests and concurrency unless carefully guarded!
                """,
                definitions = listOf(
                    "Object Declaration" to "A thread-safe singleton class combined with its single instance via `object Name`.",
                ),
                syntax = """
                    object AppRegistry {
                        const val MAX_CACHE_ENTRIES = 128
                        fun buildTag(version: Int): String = "CM-v${'$'}version"
                    }
                """,
                syntaxSymbols = listOf(
                    "object" to "Declares a class and instantiates its sole singleton instance thread-safely.",
                ),
                codeTitle = "Stateless Utility & Polymorphic Object Singletons",
                filePath = "src/main/kotlin/level07/ObjectDeclarations.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    interface IdGenerator {
                        fun nextId(prefix: String): String
                    }

                    object SequentialIdGenerator : IdGenerator {
                        private var counter = 100
                        @Synchronized
                        override fun nextId(prefix: String): String = "${'$'}prefix-${'$'}{++counter}"
                    }

                    object PricingConstants {
                        const val TAX_RATE = 0.18
                        fun applyTaxCents(netCents: Long): Long = (netCents * (1.0 + TAX_RATE)).toLong()
                    }

                    fun main() {
                        println(SequentialIdGenerator.nextId("ORD"))
                        println(SequentialIdGenerator.nextId("ORD"))
                        println("Gross = ${'$'}{PricingConstants.applyTaxCents(10_000L)}c")
                    }
                """,
                lineByLine = listOf(
                    "`SequentialIdGenerator` implements `IdGenerator` cleanly so services accept `IdGenerator` and tests can still pass fake generators!",
                    "`@Synchronized` guards its counter against multi-thread races.",
                    "`PricingConstants` holds compile-time `const val` constants and pure functions.",
                ),
                expectedOutput = """
                    ORD-101
                    ORD-102
                    Gross = 11800c
                """,
                androidExample = """
                    // Look at CodeMaster Academy's own `QuizEvaluator` and `KotlinCurriculumCatalog`:
                    // Both are pure, stateless `object` declarations easy to invoke from ViewModels and JUnit tests!
                """,
                realWorldUseCase = "Pure domain evaluators, navigation route registries (`AppRoutes`), default clock providers, and stateless factories.",
                commonMistakes = listOf(
                    "Putting mutable user/session lists directly inside an `object` singleton (causes cross-test pollution and memory leaks in Android).",
                    "Trying to add constructor arguments to `object Foo(val x: Int)`.",
                ),
                debuggingGuide = listOf(
                    "If unit tests pass individually yet fail when run together, hunt down mutable `var`/collections inside `object` singletons!",
                ),
                exerciseTitle = "Create a Polymorphic Default Logger Object",
                exercisePrompt = "Define `interface Logger { fun log(msg: String) }` and `object ConsoleLogger : Logger` printing `[LOG] <msg>`.",
                exerciseStarterCode = """
                    interface Logger { fun log(msg: String) }
                    // Implement object ConsoleLogger : Logger
                """,
                exerciseHint = "Write `object ConsoleLogger : Logger { override fun log(msg: String) = println(\"[LOG] \$msg\") }`.",
                exerciseSolution = """
                    interface Logger { fun log(msg: String) }
                    object ConsoleLogger : Logger {
                        override fun log(msg: String) = println("[LOG] ${'$'}msg")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`object` provides thread-safe lazy singletons with interface support and no constructors.",
                    "Keep `object`s stateless (or test via interface abstractions) to keep tests isolated.",
                ),
                references = listOf("Kotlin Docs: Object Declarations"),
                topics = listOf(
                    "Thread-Safe Lazy Singletons" to "JVM `INSTANCE` guarantees and interface implementation.",
                    "Stateless vs Mutable Singletons" to "Why pure objects scale while mutable globals hurt testability.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin `object` declarations are initialized lazily on first access in a thread-safe manner.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. JVM class-loading mechanics guarantee thread-safe initialization on first reference.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `object Session(val token: String)` fail to compile?",
                        options = listOf(
                            "Singletons cannot declare constructors",
                            "Must be marked `data object`",
                            "Missing `private`",
                            "`String` is invalid in objects",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Object declarations have no constructors because you never instantiate them with arguments.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Can an `object` declaration implement an `interface` or extend an `open class`?",
                        options = listOf(
                            "Yes, `object DefaultClock : Clock` is valid and idiomatically testable",
                            "No, `object`s cannot inherit anything",
                            "Only `abstract` classes",
                            "Only `data object`s can",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Objects are full classes with a single instance and can inherit supertypes cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `PricingConstants.applyTaxCents(1000L)` return?",
                        options = listOf("1000", "1180", "180", "11800"),
                        correctIndices = setOf(1),
                        explanation = "`1000 * 1.18 = 1180L`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What problem arises from storing mutable user state directly inside a global `object`?",
                        options = listOf(
                            "Tests leak state between test runs and Android memory stays pinned for the process lifetime",
                            "It breaks Kotlin `when` expressions",
                            "It slows compilation",
                            "It converts `val` to `var`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Mutable singletons hinder isolation and risk leaks; prefer constructor-injected scoped state.",
                    ),
                ),
                previousLessonId = "kt-lesson-148",
                nextLessonId = "kt-lesson-150",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 19,
            title = "Object Declarations",
            description = "Master Kotlin thread-safe singletons, interface conformance, and global-state pitfalls.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module20(): CourseModule {
        val modId = "kt-level-07-module-20"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-150",
                moduleId = modId,
                orderIndex = 20,
                title = "Companion Objects",
                shortDescription = "Design factory methods, constants, interface-implementing companions, and named companion objects cleanly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Build named factory methods (`create`, `fromJson`, `parse`) on `companion object`.",
                    "Implement interfaces directly on a `companion object` (enabling polymorphic factories!).",
                    "Understand `@JvmStatic` and `const val` in companion objects.",
                ),
                introduction = "Kotlin has no `static` keyword. Instead, every class can declare a real **companion object** instance attached to the class—meaning unlike Java static methods, companions can implement interfaces, hold state, and access `private` constructors.",
                theory = """
                    Companion object capabilities:
                    - Members are invoked via `ClassName.member()` seamlessly.
                    - A companion is an actual object instance (by default named `Companion`, or give it a name like `companion object Factory : Serializer<User>`).
                    - Can access **`private` constructors and `private` members** of its enclosing class—ideal for validated factories!
                    - Keep heavy utility functions outside companions unless directly tied to creating/configuring the class.
                """,
                definitions = listOf(
                    "`companion object`" to "An object bound to its enclosing class whose members can be called directly via `ClassName.method()`.",
                ),
                syntax = """
                    interface Factory<T> { fun empty(): T }

                    class UserBadge private constructor(val label: String) {
                        companion object : Factory<UserBadge> {
                            const val DEFAULT = "Rookie"
                            override fun empty() = UserBadge(DEFAULT)
                            fun custom(name: String) = UserBadge(name.trim().ifEmpty { DEFAULT })
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "companion object : Factory<...>" to "Allows passing the class name `UserBadge` wherever a `Factory<UserBadge>` is expected!",
                ),
                codeTitle = "Polymorphic Companion Factory & Private Construction",
                filePath = "src/main/kotlin/level07/CompanionObjectsDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    interface Parser<T> {
                        fun fromRaw(raw: String): T?
                    }

                    class OrderCode private constructor(val normalized: String) {
                        companion object Factory : Parser<OrderCode> {
                            const val PREFIX = "ORD-"

                            override fun fromRaw(raw: String): OrderCode? {
                                val clean = raw.trim().uppercase()
                                return if (clean.startsWith(PREFIX) && clean.length > PREFIX.length) {
                                    OrderCode(clean)
                                } else null
                            }
                        }
                    }

                    fun <T> parseBatch(lines: List<String>, parser: Parser<T>): List<T> =
                        lines.mapNotNull { parser.fromRaw(it) }

                    fun main() {
                        // Pass OrderCode companion directly as a Parser<OrderCode>!
                        val validOrders = parseBatch(listOf(" ord-101 ", "bad", "ORD-202"), OrderCode)
                        println("Valid orders: ${'$'}{validOrders.map { it.normalized }}")
                    }
                """,
                lineByLine = listOf(
                    "`OrderCode`'s primary constructor is `private`, guaranteeing only `ORD-...` codes exist.",
                    "`companion object Factory : Parser<OrderCode>` implements `Parser<OrderCode>` directly.",
                    "`parseBatch(..., OrderCode)` passes the companion object instance polymorphically by class name!",
                ),
                expectedOutput = """
                    Valid orders: [ORD-101, ORD-202]
                """,
                androidExample = """
                    // Look at CodeMaster Academy's `AcademyDatabase.kt`:
                    // `companion object { @Volatile private var INSTANCE: AcademyDatabase? = null; fun getInstance(context: Context) ... }`
                """,
                realWorldUseCase = "Room database singletons, `Intent` factory `newIntent(context, ...)`, Retrofit/JSON factories, and validated value wrappers.",
                commonMistakes = listOf(
                    "Assuming Kotlin `companion object` compiles to zero-overhead Java `static` methods without `@JvmStatic` (it actually creates an inner `Companion` object).",
                    "Cramming unrelated helper functions inside `companion object` when top-level functions are cleaner.",
                ),
                debuggingGuide = listOf(
                    "If Java callers complain about `MyClass.Companion.helper()`, add `@JvmStatic` on that companion function.",
                ),
                exerciseTitle = "Companion Factory with Validation",
                exercisePrompt = "Create `class Percentage private constructor(val value: Int)` with `companion object { fun of(v: Int): Percentage? }` allowing only `0..100`.",
                exerciseStarterCode = """
                    class Percentage private constructor(val value: Int) {
                        // Add companion object with of(v: Int): Percentage?
                    }
                """,
                exerciseHint = "Return `if (v in 0..100) Percentage(v) else null`.",
                exerciseSolution = """
                    class Percentage private constructor(val value: Int) {
                        companion object {
                            fun of(v: Int): Percentage? = if (v in 0..100) Percentage(v) else null
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Companion objects can implement interfaces, hold `const val`s, and invoke `private` constructors.",
                    "Only one `companion object` is allowed per class.",
                ),
                references = listOf("Kotlin Docs: Companion Objects"),
                topics = listOf(
                    "Factory Methods & Private Access" to "Guarding construction cleanly inside companions.",
                    "Interface-Implementing Companions" to "Passing `ClassName` directly as a `Parser<T>` or `Factory<T>`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How many `companion object` blocks can a single Kotlin class declare?",
                        options = listOf("Unlimited", "Exactly one", "Two (one named, one unnamed)", "Zero on `data class`"),
                        correctIndices = setOf(1),
                        explanation = "A class can declare at most one `companion object`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A `companion object` can implement an interface (`companion object : Parser<T>`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Because it is a real object instance, it can implement interfaces cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `OrderCode.fromRaw(\"  ord-55 \")?.normalized` return?",
                        options = listOf("`\"ord-55\"`", "`\"ORD-55\"`", "`null`", "`\"ORD-\"`"),
                        correctIndices = setOf(1),
                        explanation = "`trim().uppercase()` produces `\"ORD-55\"` which starts with `\"ORD-\"` and length > 4.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which annotation exposes a companion function directly as a Java static method without `.Companion`?",
                        options = listOf("`@JvmInline`", "`@JvmStatic`", "`@Volatile`", "`@JvmName`"),
                        correctIndices = setOf(1),
                        explanation = "`@JvmStatic` generates a true static bridge method in JVM bytecode.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `OrderCode.Factory` invoke `OrderCode(clean)` even though `OrderCode`'s constructor is `private`?",
                        options = listOf(
                            "Companion objects share enclosing-class private visibility",
                            "`private` means `internal` in Kotlin",
                            "`Factory` is a subclass",
                            "Because `const val` unlocks constructors",
                        ),
                        correctIndices = setOf(0),
                        explanation = "A companion object is nested inside the class and can access all private constructors and members.",
                    ),
                ),
                previousLessonId = "kt-lesson-149",
                nextLessonId = "kt-lesson-151",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 20,
            title = "Companion Objects",
            description = "Master companion factories, private construction, interface conformance, and @JvmStatic.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module21(): CourseModule {
        val modId = "kt-level-07-module-21"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-151",
                moduleId = modId,
                orderIndex = 21,
                title = "Nested Classes",
                shortDescription = "Namespace helper types cleanly with default non-`inner` nested classes (zero outer-reference overhead) in Employee & Department models.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Contrast Kotlin's default nested class (NO outer reference) against Java's non-static nested default.",
                    "Organize scoped sub-models (`Department.SeatAllocation`) cleanly without memory leaks.",
                    "Instantiate nested classes using `Outer.Nested(...)`.",
                ),
                introduction = "In Java, nesting `class B` inside `class A` silently attaches an invisible pointer back to `A`—a notorious source of Android `Activity` memory leaks. Kotlin flips that default for safety: plain nested classes hold **NO reference** to the outer object!",
                theory = """
                    Kotlin nested classes (`class Nested` inside `class Outer`):
                    - Behave like Java's **`static class Nested`** by default.
                    - Cannot access outer instance properties (`Outer.x`), which prevents accidental memory retention!
                    - Great for grouping scoped helper types (`RecyclerView.ViewHolder`, `Department.CostCenter`, `UiState.Loading`).
                """,
                definitions = listOf(
                    "Nested Class" to "A class declared inside another class WITHOUT the `inner` keyword; holds no implicit reference to an outer instance.",
                ),
                syntax = """
                    class Department(val code: String) {
                        data class Policy(val maxHeadcount: Int, val remoteAllowed: Boolean)
                    }
                    val p = Department.Policy(25, true)
                """,
                syntaxSymbols = listOf(
                    "Department.Policy(...)" to "Instantiated directly via the outer class name—no outer `Department` object required.",
                ),
                codeTitle = "Nested Scoped Models in Employee & Department Management",
                filePath = "src/main/kotlin/level07/NestedDepartmentModels.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Contributes nested policy & grade structures for Project 3 (Employee and Department Management).",
                sourceCode = """
                    package level07

                    class OrgDepartment(val deptCode: String, val name: String, val budgetPolicy: BudgetPolicy) {
                        data class BudgetPolicy(val annualCapCents: Long, val requiresDirectorApproval: Boolean) {
                            fun isWithinCap(requestedCents: Long): Boolean = requestedCents <= annualCapCents
                        }
                    }

                    fun main() {
                        // Instantiate nested BudgetPolicy WITHOUT constructing OrgDepartment first!
                        val engBudget = OrgDepartment.BudgetPolicy(50_000_000L, requiresDirectorApproval = true)
                        val engineering = OrgDepartment("ENG", "Platform Engineering", engBudget)
                        println("${'$'}{engineering.name} within cap (20M)? ${'$'}{engineering.budgetPolicy.isWithinCap(20_000_000L)}")
                    }
                """,
                lineByLine = listOf(
                    "`OrgDepartment.BudgetPolicy` is a plain nested `data class` namespaced under `OrgDepartment`.",
                    "`OrgDepartment.BudgetPolicy(...)` constructs cleanly without an enclosing `OrgDepartment` instance.",
                    "Because it holds no hidden outer `this` reference, `BudgetPolicy` can be cached or passed safely without leaking `OrgDepartment`.",
                ),
                expectedOutput = """
                    Platform Engineering within cap (20M)? true
                """,
                androidExample = """
                    // Look at Android `RecyclerView.ViewHolder` or sealed UI states:
                    // `sealed interface SettingsDialog { data class FontPicker(...) }` — nested without `inner` avoids leaking fragments/activities!
                """,
                realWorldUseCase = "Namespacing scoped policies, UI events, `Builder`s, and `ViewHolder`s safely without memory leaks.",
                commonMistakes = listOf(
                    "Trying to read outer `deptCode` inside a plain nested class (add `inner` ONLY if outer state access is genuinely required).",
                ),
                debuggingGuide = listOf(
                    "Keep nested classes non-`inner` by default; pass needed values explicitly through parameters instead of holding the whole outer instance alive.",
                ),
                exerciseTitle = "Create a Nested Badge Class",
                exercisePrompt = "Define `class Certificate(val owner: String)` containing nested `data class Seal(val year: Int, val verified: Boolean)` and instantiate `Certificate.Seal`.",
                exerciseStarterCode = """
                    class Certificate(val owner: String) {
                        // Add nested Seal class
                    }
                """,
                exerciseHint = "Put `data class Seal(val year: Int, val verified: Boolean)` inside `Certificate` without `inner`.",
                exerciseSolution = """
                    class Certificate(val owner: String) {
                        data class Seal(val year: Int, val verified: Boolean)
                    }
                    fun sampleSeal() = Certificate.Seal(2026, true)
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin nested classes are static-equivalent by default (zero hidden outer reference).",
                    "Instantiate with `Outer.Nested(...)`; prefer plain nested over `inner` to prevent memory leaks.",
                ),
                references = listOf("Kotlin Docs: Nested and Inner Classes"),
                topics = listOf(
                    "Default Static-Equivalent Nesting" to "Safer default preventing unintended outer object retention.",
                    "Scoped Namespacing" to "Grouping `Outer.Helper` types cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "By default, can a nested class (without `inner`) read an instance `val` from its outer class?",
                        options = listOf(
                            "Yes always",
                            "No — plain nested classes hold NO reference to an outer instance",
                            "Only if the outer property is `private`",
                            "Only in `data class`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Plain nested classes behave like Java `static` nested classes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: You must create an instance of `OrgDepartment` before calling `OrgDepartment.BudgetPolicy(...)`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Plain nested classes instantiate via `Outer.Nested(...)` directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does Kotlin omit the implicit outer reference on nested classes by default?",
                        options = listOf(
                            "To prevent accidental memory leaks (e.g., an async helper retaining an entire destroyed Android Activity)",
                            "To save disk space in strings.xml",
                            "Because JVM lacks inner classes",
                            "To disable inheritance",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Implicit outer pointers in Java are a classic source of leaked Activities/Contexts.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `OrgDepartment.BudgetPolicy(1000L, false).isWithinCap(1500L)` return?",
                        options = listOf("true", "false", "Compile error", "null"),
                        correctIndices = setOf(1),
                        explanation = "`1500L <= 1000L` is `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `data class Policy` inside `Department` attempts to return `deptCode`?",
                        options = listOf(
                            "Compile error: unresolved reference to outer instance property `deptCode`",
                            "Returns empty string",
                            "Auto-promotes to `inner`",
                            "Throws NPE",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Without `inner`, `deptCode` is not in scope inside `Policy`.",
                    ),
                ),
                previousLessonId = "kt-lesson-150",
                nextLessonId = "kt-lesson-152",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 21,
            title = "Nested Classes",
            description = "Organize scoped sub-models safely using Kotlin's non-inner nested class default.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module22(): CourseModule {
        val modId = "kt-level-07-module-22"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-152",
                moduleId = modId,
                orderIndex = 22,
                title = "Inner Classes",
                shortDescription = "Use `inner class` deliberately when an inner helper must read outer instance state, and master qualified `this@Outer` syntax.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Declare `inner class` and instantiate it via an outer instance (`outer.Inner()`).",
                    "Disambiguate shadowed `this` references using `this@Outer`.",
                    "Recognize Android GC / memory leak risks of long-lived `inner` instances.",
                ),
                introduction = "When an inner iterator or scoped child component genuinely belongs to one live parent object and needs direct read access to parent fields—mark it `inner`. Just keep its lifetime tied strictly inside the parent's lifetime!",
                theory = """
                    `inner class` rules:
                    - Requires an active outer instance to construct: `val iterator = deck.CardView()`.
                    - Holds an implicit strong reference to its creator outer object—meaning if `CardView` escapes to a background callback, the outer `Deck` stays pinned in memory!
                    - Use `this@OuterClass` whenever an inner property/method shares a name (`name`, `id`) with an outer property/method.
                """,
                definitions = listOf(
                    "`inner class`" to "A nested class carrying an implicit reference to a specific enclosing outer instance.",
                    "`this@Outer`" to "Qualified `this` expression targeting the enclosing outer object rather than the inner instance.",
                ),
                syntax = """
                    class Playlist(val name: String) {
                        inner class Track(val name: String) {
                            fun label() = "${'$'}{this.name} inside ${'$'}{this@Playlist.name}"
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "this@Playlist" to "Targets the enclosing `Playlist` instance when both classes have a `name` property.",
                ),
                codeTitle = "Scoped Inner Cursor with Qualified this@Outer",
                filePath = "src/main/kotlin/level07/InnerClassesDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    class StudyDeck(val title: String, private val cards: List<String>) {
                        inner class SessionCursor(private val title: String = "CurrentCard") {
                            private var index = 0

                            fun currentLabel(): String {
                                val cardText = cards.getOrElse(index) { "Done" }
                                return "[${'$'}{this@StudyDeck.title} | ${'$'}title] #${'$'}{index + 1}: ${'$'}cardText"
                            }

                            fun advance() {
                                if (index < cards.size) index++
                            }
                        }

                        fun startCursor(): SessionCursor = SessionCursor()
                    }

                    fun main() {
                        val deck = StudyDeck("Level 7 Flashcards", listOf("init order", "by lazy", "sealed interface"))
                        val cursor = deck.startCursor()
                        println(cursor.currentLabel())
                        cursor.advance()
                        println(cursor.currentLabel())
                    }
                """,
                lineByLine = listOf(
                    "`SessionCursor` is `inner` so it reads `StudyDeck`'s private `cards` list without exposing `cards` publicly.",
                    "`this@StudyDeck.title` disambiguates the outer `StudyDeck.title` from `SessionCursor`'s shadowed `title`.",
                    "`deck.startCursor()` (or `deck.SessionCursor()`) binds the cursor directly to `deck`.",
                ),
                expectedOutput = """
                    [Level 7 Flashcards | CurrentCard] #1: init order
                    [Level 7 Flashcards | CurrentCard] #2: by lazy
                """,
                androidExample = """
                    // Android Leak Warning:
                    // NEVER create a long-lived background task or thread using an `inner class` inside an `Activity` or `Fragment`!
                    // Prefer static/nested classes or `viewModelScope` coroutines without holding `Activity` references.
                """,
                realWorldUseCase = "Collection iterators, builder sub-handles, and short-lived scoped views bound directly to an active parent instance.",
                commonMistakes = listOf(
                    "Trying to construct `StudyDeck.SessionCursor()` without a `StudyDeck` instance (`val deck = ...; deck.SessionCursor()`).",
                    "Passing an `inner` object into an application-wide cache, leaking the outer container.",
                ),
                debuggingGuide = listOf(
                    "If LeakCanary flags an Activity leak via `this$0`, inspect your `inner class` or anonymous `object` holding `Activity`!",
                ),
                exerciseTitle = "Use Qualified this@Outer",
                exercisePrompt = "Fix `Badge.describe()` inside `inner class Badge(val code: String)` of `class Event(val code: String)` so it returns `\"Badge: <badgeCode> for Event: <eventCode>\"`.",
                exerciseStarterCode = """
                    class Event(val code: String) {
                        inner class Badge(val code: String) {
                            fun describe(): String = "" // Use this.code and this@Event.code
                        }
                    }
                """,
                exerciseHint = "Write `\"Badge: \$code for Event: ${'$'}{this@Event.code}\"`.",
                exerciseSolution = """
                    class Event(val code: String) {
                        inner class Badge(val code: String) {
                            fun describe(): String = "Badge: ${'$'}code for Event: ${'$'}{this@Event.code}"
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`inner class` holds an implicit reference to an outer instance and instantiates as `outer.Inner()`.",
                    "Use `this@Outer` to resolve shadowed outer names, and keep `inner` lifetimes short.",
                ),
                references = listOf("Kotlin Docs: Inner Classes & Qualified this"),
                topics = listOf(
                    "Implicit Outer Reference" to "Accessing private outer members from `outer.Inner()`.",
                    "`this@Outer` Disambiguation & Leak Risks" to "Resolving shadowed names and protecting Android memory.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you instantiate an `inner class Item` belonging to `class Box`?",
                        options = listOf(
                            "`Box.Item()`",
                            "`Box().Item()` (via an outer `Box` instance)",
                            "`inner Box.Item()`",
                            "`new Item(Box)`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "An `inner` class requires an active outer instance: `outerBox.Item()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does `this@StudyDeck.title` target inside `SessionCursor`?",
                        options = listOf(
                            "`SessionCursor.title`",
                            "The enclosing `StudyDeck` instance's `title`",
                            "A global constant",
                            "Nothing—compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`this@Label` explicitly selects the enclosing `StudyDeck` receiver.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: An `inner class` can access `private` properties of its outer class instance.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Inner classes share private access with their enclosing outer object.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why are long-lived `inner` class callbacks discouraged inside Android `Activity`?",
                        options = listOf(
                            "The `inner` object holds an implicit reference to the `Activity`, preventing GC if the Activity rotates/closes",
                            "`inner` crashes on Android 14+",
                            "`inner` cannot run on the main thread",
                            "`inner` doubles APK size",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Holding `this@Activity` across background work leaks the entire destroyed Activity hierarchy.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `StudyDeck(\"K\", listOf(\"A\")).startCursor().currentLabel()` print?",
                        options = listOf("[K | CurrentCard] #1: A", "[K | CurrentCard] #0: A", "Done", "Compile error"),
                        correctIndices = setOf(0),
                        explanation = "`index` starts at `0`, displaying `#${'$'}{0 + 1}: A` -> `[K | CurrentCard] #1: A`.",
                    ),
                ),
                previousLessonId = "kt-lesson-151",
                nextLessonId = "kt-lesson-153",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 22,
            title = "Inner Classes",
            description = "Use inner classes carefully, disambiguate with this@Outer, and avoid memory leaks.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module23(): CourseModule {
        val modId = "kt-level-07-module-23"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-153",
                moduleId = modId,
                orderIndex = 23,
                title = "Anonymous Object Expressions",
                shortDescription = "Create one-off inline implementations via `object : Supertype`, capture local variables, and compare against SAM lambdas.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Instantiate one-off anonymous implementations of multi-method interfaces via `object : Interface { ... }`.",
                    "Know when a lambda (for `fun interface`) is cleaner than `object :`.",
                    "Understand anonymous return types (`private fun` vs `public fun` exposing `Any`).",
                ),
                introduction = "When an interface has TWO or more methods (so a single lambda won't fit), or you need a quick ad-hoc object combining fields and overrides right at the call site, Kotlin uses an **object expression**: `object : Callback { ... }`.",
                theory = """
                    Object expression essentials:
                    - Syntax: `val listener = object : MouseAdapter(), ClickListener { ... }` (supports extending one class + multiple interfaces!).
                    - Unlike Java anonymous classes, Kotlin object expressions can **read AND mutate non-final local `var`s** in the enclosing scope!
                    - **Important Visibility Trap**: If a `public fun` returns an anonymous `object { val x = 1 }`, callers see only its supertype (or `Any`)—custom extra properties on the anonymous object are ONLY visible if the function is **`private`**!
                """,
                definitions = listOf(
                    "Object Expression" to "Inline anonymous expression (`object : ... { ... }`) evaluated immediately each time execution reaches it.",
                ),
                syntax = """
                    interface ConnectionListener {
                        fun onConnected(host: String)
                        fun onDisconnected(code: Int)
                    }
                    val listener = object : ConnectionListener {
                        override fun onConnected(host: String) = println("Up: ${'$'}host")
                        override fun onDisconnected(code: Int) = println("Down: ${'$'}code")
                    }
                """,
                syntaxSymbols = listOf(
                    "object : SuperType" to "Creates a new anonymous instance implementing the specified interface(s)/class.",
                ),
                codeTitle = "Anonymous Multi-Method Listener & Local Capture",
                filePath = "src/main/kotlin/level07/ObjectExpressionsDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    interface TransferObserver {
                        fun onProgress(percent: Int)
                        fun onComplete(bytes: Long)
                    }

                    fun simulateUpload(observer: TransferObserver) {
                        observer.onProgress(50)
                        observer.onProgress(100)
                        observer.onComplete(4096L)
                    }

                    private fun makeAdHocPair() = object {
                        val tag = "UploadSummary"
                        val version = 2
                    }

                    fun main() {
                        var eventsLogged = 0
                        simulateUpload(object : TransferObserver {
                            override fun onProgress(percent: Int) {
                                eventsLogged++
                                println("Progress: ${'$'}percent%")
                            }

                            override fun onComplete(bytes: Long) {
                                eventsLogged++
                                println("Finished ${'$'}bytes bytes (events=${'$'}eventsLogged)")
                            }
                        })
                        val info = makeAdHocPair()
                        println("${'$'}{info.tag} v${'$'}{info.version}")
                    }
                """,
                lineByLine = listOf(
                    "`TransferObserver` has two methods (`onProgress`, `onComplete`), so an `object : TransferObserver` expression fits cleanly.",
                    "Unlike Java's `effectively final` rule, the anonymous object increments local `var eventsLogged` directly!",
                    "`makeAdHocPair()` is `private`, preserving the anonymous object's `tag` and `version` properties at the call site.",
                ),
                expectedOutput = """
                    Progress: 50%
                    Progress: 100%
                    Finished 4096 bytes (events=3)
                    UploadSummary v2
                """,
                androidExample = """
                    // Android TextWatcher / View.OnAttachStateChangeListener / ActivityResultCallback multi-method listeners:
                    // editText.addTextChangedListener(object : TextWatcher { ... })
                """,
                realWorldUseCase = "Multi-method Android SDK listeners, quick test doubles inside unit tests, and scoped one-off adapters.",
                commonMistakes = listOf(
                    "Using `object :` for a single-method SAM `fun interface` where a concise `{ ... }` lambda is far cleaner.",
                    "Returning a custom ad-hoc `object { val x = 1 }` from a `public` function and wondering why `x` won't resolve!",
                ),
                debuggingGuide = listOf(
                    "Remember: Every execution of `object :` creates a **new** instance, unlike a top-level `object` singleton which creates only one.",
                ),
                exerciseTitle = "Create an Inline Comparator Object",
                exercisePrompt = "Pass an `object : Comparator<String>` comparing strings by `length` (then alphabetically) to `sortedWith(...)`.",
                exerciseStarterCode = """
                    fun sortWords(words: List<String>): List<String> = words // Use object : Comparator<String>
                """,
                exerciseHint = "Inside `compare(a: String, b: String)`, compare `a.length.compareTo(b.length)` then `a.compareTo(b)`.",
                exerciseSolution = """
                    fun sortWords(words: List<String>): List<String> = words.sortedWith(object : Comparator<String> {
                        override fun compare(a: String, b: String): Int {
                            val byLen = a.length.compareTo(b.length)
                            return if (byLen != 0) byLen else a.compareTo(b)
                        }
                    })
                """,
                miniProject = null,
                summary = listOf(
                    "Use `object : Interface` for anonymous multi-method implementations; prefer lambdas for single-method `fun interface`s.",
                    "Anonymous object properties stay accessible only inside `local` or `private` return types.",
                ),
                references = listOf("Kotlin Docs: Object Expressions"),
                topics = listOf(
                    "Object Expressions vs Singletons" to "Per-evaluation instantiation vs lazy singletons.",
                    "Local Capture & Return Visibility" to "Mutating outer `var`s and `private` vs `public` anonymous types.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When is `object : MyInterface { ... }` more appropriate than a lambda `{ ... }`?",
                        options = listOf(
                            "When `MyInterface` has two or more abstract methods",
                            "When `MyInterface` is a `fun interface` with one method",
                            "Never in Kotlin",
                            "Only in `companion object`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "SAM lambdas support only single-abstract-method interfaces; multi-method contracts use `object :`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Unlike Java anonymous inner classes, a Kotlin object expression can modify a non-final local `var` from the enclosing function.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin boxes captured local `var`s automatically.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "If `fun build() = object { val code = 7 }` is `public` (no `private`), what does `build().code` do?",
                        options = listOf(
                            "Returns `7`",
                            "Compile error: public function returning an anonymous object exposes type `Any`, not `code`",
                            "Returns `null`",
                            "Prints `7`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Public return type of an untyped anonymous object falls back to `Any` (or its declared supertype).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "If `simulateUpload` is called twice with fresh `object : TransferObserver` expressions, how many observer instances are allocated?",
                        options = listOf("1 shared singleton", "2 distinct instances", "0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Object expressions instantiate anew each time they are evaluated.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Can a single `object :` expression extend a class AND implement an interface (`object : Base(1), Clickable`)?",
                        options = listOf("Yes", "No", "Only interfaces", "Only classes"),
                        correctIndices = setOf(0),
                        explanation = "Yes—list supertypes after `:`, passing constructor args to the superclass if needed.",
                    ),
                ),
                previousLessonId = "kt-lesson-152",
                nextLessonId = "kt-lesson-154",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 23,
            title = "Anonymous Object Expressions",
            description = "Master inline object : SuperType implementations, local capture, and visibility limits.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module24(): CourseModule {
        val modId = "kt-level-07-module-24"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-154",
                moduleId = modId,
                orderIndex = 24,
                title = "Class Relationships",
                shortDescription = "Distinguish Dependency ('uses-a'), Association ('knows-a'), Aggregation ('has-a shared'), Composition ('owns-a'), and Inheritance ('is-a').",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Identify all five OOP relationship types in Kotlin codebases.",
                    "Compare object lifetimes in Aggregation vs Composition.",
                    "Avoid coupling domain models unnecessarily.",
                ),
                introduction = "Great architecture isn't about how clever one class is—it's about how classes connect. Mixing up 'owns-a' with 'uses-a' turns clean domain code into tangled monoliths.",
                theory = """
                    The 5 OOP relationships ranked from loosest to tightest coupling:
                    1. **Dependency (`uses-a`)**: Method parameter or local helper (`fun export(formatter: CsvFormatter)`). Shortest lifetime.
                    2. **Association (`knows-a`)**: Holds a reference to an independent peer (`Instructor` <-> `Course`). Both live independently.
                    3. **Aggregation (`has-a`, shared)**: Whole references parts passed in from outside (`Department` holds `List<Employee>`; if the department merges, employees still exist!).
                    4. **Composition (`owns-a`)**: Whole creates and exclusively owns its parts (`Order` owns `OrderLineItem`s—delete the order and its line items vanish).
                    5. **Inheritance (`is-a`)**: Tightest compile-time coupling (`SavingAccount : BankAccount`).
                """,
                definitions = listOf(
                    "Composition" to "Strong 'owns-a' lifecycle relationship where the parent owns parts that have no independent life outside it.",
                    "Aggregation" to "Weaker 'has-a' container relationship where member objects can outlive the container.",
                ),
                syntax = """
                    class Employee(val id: String, val name: String) // Independent lifetime
                    class Team(val name: String, val members: MutableList<Employee>) // Aggregation
                    class Invoice(val id: String) {
                        private val lines = mutableListOf<InvoiceLine>() // Composition
                    }
                """,
                syntaxSymbols = listOf(
                    "members: MutableList<Employee>" to "Parts passed from outside -> Aggregation.",
                    "private val lines" to "Parts created and owned exclusively inside `Invoice` -> Composition.",
                ),
                codeTitle = "Mapping Relationships in Kotlin Code",
                filePath = "src/main/kotlin/level07/ClassRelationships.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`).",
                sourceCode = """
                    package level07

                    // Independent entity (outlives a single team)
                    data class StaffMember(val id: String, val name: String)

                    // Dependency ('uses-a' temporarily in a method)
                    object PayrollFormatter {
                        fun formatLine(member: StaffMember, cents: Long): String = "${'$'}{member.name}: $${'$'}{cents / 100.0}"
                    }

                    // Composition ('owns-a' LineItem) + Dependency on PayrollFormatter
                    class PayStub(val stubId: String, val member: StaffMember) { // Association with StaffMember
                        data class Deduction(val label: String, val cents: Long) // Owned by PayStub
                        private val deductions = mutableListOf<Deduction>()

                        fun addDeduction(label: String, cents: Long) {
                            deductions += Deduction(label, cents)
                        }

                        fun render(grossCents: Long): String {
                            val net = grossCents - deductions.sumOf { it.cents }
                            return "${'$'}stubId -> ${'$'}{PayrollFormatter.formatLine(member, net)}"
                        }
                    }

                    fun main() {
                        val dev = StaffMember("E-12", "Kabir Sen")
                        val janStub = PayStub("PAY-01", dev)
                        janStub.addDeduction("Tax", 15_000L)
                        println(janStub.render(120_000L))
                    }
                """,
                lineByLine = listOf(
                    "`PayStub` has an **association** with independent `StaffMember` (`val member`).",
                    "`PayStub` **composes/owns** its `Deduction` items privately via `addDeduction(...)`.",
                    "`PayStub.render(...)` has a transient **dependency** on `PayrollFormatter`.",
                ),
                expectedOutput = """
                    PAY-01 -> Kabir Sen: $1050.0
                """,
                androidExample = """
                    // Look at CodeMaster Academy:
                    // `AcademyViewModel` associates with `AcademyRepository` (Dependency Injection);
                    // `Course` composes `CourseLevel` -> `CourseModule` -> `CourseLesson`!
                """,
                realWorldUseCase = "Designing clean databases, Room foreign-key cascades (composition vs association), and decoupled domain modules.",
                commonMistakes = listOf(
                    "Deleting referenced peer objects (like `Customer`) when deleting an `Order`—confusing Association with Composition!",
                ),
                debuggingGuide = listOf(
                    "Ask the lifecycle test question: 'If A is deleted, should B cease to exist?' Yes -> Composition; No -> Aggregation/Association.",
                ),
                exerciseTitle = "Identify Relationship Types",
                exercisePrompt = "Create `class Room(val label: String)` (owned inside `House`) and `class Resident(val name: String)` (associated with `House`, outlives it).",
                exerciseStarterCode = """
                    data class Resident(val name: String)
                    class House(val address: String, val residents: List<Resident>) {
                        // Add owned Room class and create rooms inside House
                    }
                """,
                exerciseHint = "Define `data class Room(val label: String)` inside `House` and initialize `private val rooms = listOf(Room(\"Kitchen\"))`.",
                exerciseSolution = """
                    data class Resident(val name: String)
                    class House(val address: String, val residents: List<Resident>) {
                        data class Room(val label: String)
                        private val rooms = listOf(Room("Living"), Room("Kitchen"))
                        fun roomCount() = rooms.size
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Choose the loosest relationship (`Dependency` -> `Association` -> `Aggregation` -> `Composition` -> `Inheritance`) that solves the problem.",
                    "Apply the deletion lifecycle test to separate Composition from Aggregation.",
                ),
                references = listOf("UML Class Relationships in Kotlin"),
                topics = listOf(
                    "Coupling Spectrum" to "Ranking Dependency, Association, Aggregation, Composition, and Inheritance.",
                    "Lifecycle Ownership Test" to "Separating owned child entities from independent peer entities.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "If deleting a `ShoppingCart` must also delete its `CartLineItem`s (which mean nothing outside that cart), what relationship is it?",
                        options = listOf("Dependency", "Composition", "Inheritance", "Static utility"),
                        correctIndices = setOf(1),
                        explanation = "Exclusive ownership where child lifetimes die with the parent is Composition.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "A `Department` holds `List<Employee>`. When the `Department` shuts down, the `Employee` objects move to another team. This is:",
                        options = listOf("Aggregation", "Composition", "Inheritance", "Sealed nesting"),
                        correctIndices = setOf(0),
                        explanation = "Aggregation ('has-a') allows parts to survive independently of the container.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Passing `formatter: DateFormatter` as a single method parameter represents a Dependency relationship.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Short-lived usage via a method argument is a Dependency.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `janStub.render(120_000L)` print after adding a `15_000L` tax deduction?",
                        options = listOf("PAY-01 -> Kabir Sen: $1200.0", "PAY-01 -> Kabir Sen: $1050.0", "PAY-01 -> Kabir Sen: $150.0", "0"),
                        correctIndices = setOf(1),
                        explanation = "`(120_000 - 15_000) / 100.0 = 1050.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why should architecture favor Dependency/Composition over Inheritance by default?",
                        options = listOf(
                            "Lower coupling—collaborators can be swapped or tested cleanly without brittle superclass hierarchies",
                            "Kotlin forbids inheritance",
                            "Composition skips constructors",
                            "Inheritance removes `val` properties",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Composition swaps dependencies flexibly instead of hard-wiring behavior into a rigid inheritance tree.",
                    ),
                ),
                previousLessonId = "kt-lesson-153",
                nextLessonId = "kt-lesson-155",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 24,
            title = "Class Relationships",
            description = "Distinguish dependency, association, aggregation, composition, and inheritance lifecycles.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module25(): CourseModule {
        val modId = "kt-level-07-module-25"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-155",
                moduleId = modId,
                orderIndex = 25,
                title = "Composition and Object Modeling",
                shortDescription = "Build Project 3: complete Employee and Department Management system combining value objects, constructors, aggregation, and composition.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Decompose a multi-entity domain into crisp, focused classes.",
                    "Coordinate transfer, promotion, and payroll aggregation between `Department` and `Employee`.",
                    "Maintain bidirectional consistency safely without stale references.",
                ),
                introduction = "How do you prevent an employee from being listed in TWO departments at the same time when transferring teams? Through disciplined **aggregate ownership** and clear object modeling!",
                theory = """
                    Object modeling principles applied in Project 3:
                    - **`SalaryPackage`** (Value Object / `data class`): Holds validated base pay + bonus.
                    - **`Employee`** (Entity): Holds immutable `employeeId`, mutable `roleTitle`, encapsulated `salaryPackage`, and `departmentCode` reference.
                    - **`Department`** (Aggregate): Holds department ID, headcount cap, and an encapsulated employee roster (`assign()`, `remove()`, `totalPayrollCents()`).
                    - **`OrganizationManager`** (Coordinator): Executes atomic transfers between departments so neither roster goes out of sync!
                """,
                definitions = listOf(
                    "Aggregate Coordinator" to "A service/manager coordinating invariants spanning multiple entities (such as moving an employee across two departments atomically).",
                ),
                syntax = """
                    class OrgCoordinator {
                        fun transfer(emp: Employee, from: Department, to: Department): Boolean {
                            if (!to.canAccept()) return false
                            from.remove(emp.id)
                            to.add(emp)
                            return true
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "if (!to.canAccept()) return false" to "Pre-condition check before mutating EITHER department, keeping transfers atomic!",
                ),
                codeTitle = "Practical Project 3: Employee and Department Management",
                filePath = "src/main/kotlin/level07/EmployeeDepartmentSystem.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Project 3 Responsibilities: `Compensation` (value object), `Employee` (entity with role/pay invariants), `Department` (aggregates roster & enforces capacity), `HrDirectory` (coordinates atomic cross-department transfers).",
                sourceCode = """
                    package level07

                    data class Compensation(val baseCents: Long, val bonusCents: Long = 0L) {
                        init {
                            require(baseCents > 0L && bonusCents >= 0L) { "Invalid compensation" }
                        }
                        val totalCents: Long get() = baseCents + bonusCents
                    }

                    class EmployeeRecord(
                        val employeeId: String,
                        val fullName: String,
                        var title: String,
                        var compensation: Compensation,
                    ) {
                        var currentDeptCode: String? = null
                            internal set

                        fun promote(newTitle: String, raiseCents: Long) {
                            require(newTitle.isNotBlank() && raiseCents > 0L)
                            title = newTitle.trim()
                            compensation = compensation.copy(baseCents = compensation.baseCents + raiseCents)
                        }
                    }

                    class DepartmentUnit(
                        val deptCode: String,
                        val deptName: String,
                        private val maxHeadcount: Int,
                    ) {
                        private val roster = linkedMapOf<String, EmployeeRecord>()
                        val headcount: Int get() = roster.size

                        internal fun addMember(emp: EmployeeRecord): Boolean {
                            if (roster.size >= maxHeadcount && emp.employeeId !in roster) return false
                            roster[emp.employeeId] = emp
                            emp.currentDeptCode = deptCode
                            return true
                        }

                        internal fun removeMember(employeeId: String): EmployeeRecord? = roster.remove(employeeId)

                        fun totalCompensationCents(): Long = roster.values.sumOf { it.compensation.totalCents }
                    }

                    class HrDirectory {
                        fun assign(emp: EmployeeRecord, dept: DepartmentUnit): Boolean = dept.addMember(emp)

                        fun transfer(emp: EmployeeRecord, from: DepartmentUnit, to: DepartmentUnit): Boolean {
                            if (from.deptCode == to.deptCode) return true
                            if (!to.addMember(emp)) return false
                            from.removeMember(emp.employeeId)
                            return true
                        }
                    }

                    fun main() {
                        val mobile = DepartmentUnit("MOB", "Mobile Engineering", maxHeadcount = 2)
                        val platform = DepartmentUnit("PLT", "Platform Systems", maxHeadcount = 1)
                        val rhea = EmployeeRecord("E-01", "Rhea Kapoor", "Kotlin Dev", Compensation(120_000L, 10_000L))
                        val hr = HrDirectory()
                        hr.assign(rhea, mobile)
                        rhea.promote("Senior Kotlin Dev", 30_000L)
                        val moved = hr.transfer(rhea, mobile, platform)
                        println("Moved=${'$'}moved | Dept=${'$'}{rhea.currentDeptCode} | PlatformPay=${'$'}{platform.totalCompensationCents()}c | MobileCount=${'$'}{mobile.headcount}")
                    }
                """,
                lineByLine = listOf(
                    "`Compensation` validates positive base pay and computes `totalCents` via custom getter.",
                    "`EmployeeRecord.currentDeptCode` uses `internal set` so only module HR/Department mechanics mutate department membership.",
                    "`HrDirectory.transfer` adds to target BEFORE removing from source ONLY after `to.addMember(emp)` succeeds—preventing orphaned employees if `to` is full!",
                ),
                expectedOutput = """
                    Moved=true | Dept=PLT | PlatformPay=160000c | MobileCount=0
                """,
                androidExample = """
                    // Domain Coordinator Pattern mirrors Android Repository UseCases:
                    // Move business workflows spanning multiple aggregates into dedicated UseCases/Coordinators rather than bloating entities!
                """,
                realWorldUseCase = "HR software, university course seat transfers, warehouse inventory transfers, and account transfers.",
                commonMistakes = listOf(
                    "Removing the employee from `from` BEFORE checking if `to` has capacity—leaving the employee homeless on failure!",
                    "Making `EmployeeRecord.currentDeptCode` publicly mutable `var`, letting callers desync rosters.",
                ),
                debuggingGuide = listOf(
                    "Always order state transitions as 'validate all preconditions -> apply updates' so partial failures never corrupt relationships.",
                ),
                exerciseTitle = "Add Capacity Check Helper",
                exercisePrompt = "Add `fun remainingSeats(): Int` to `DepartmentUnit` returning `(maxHeadcount - headcount).coerceAtLeast(0)`.",
                exerciseStarterCode = """
                    class MiniDept(private val maxSeats: Int, private val count: Int) {
                        fun remainingSeats(): Int = 0 // TODO
                    }
                """,
                exerciseHint = "Return `(maxSeats - count).coerceAtLeast(0)`.",
                exerciseSolution = """
                    class MiniDept(private val maxSeats: Int, private val count: Int) {
                        fun remainingSeats(): Int = (maxSeats - count).coerceAtLeast(0)
                    }
                """,
                miniProject = "Project 3 (`Compensation` + `EmployeeRecord` + `DepartmentUnit` + `HrDirectory`): `Compensation` value object composes pay; `DepartmentUnit` aggregates `EmployeeRecord` rosters; `HrDirectory` coordinates atomic transfers safely.",
                summary = listOf(
                    "Use composition (`Compensation`), aggregation (`DepartmentUnit` -> `EmployeeRecord`), and coordinators (`HrDirectory`) together cleanly.",
                    "Guard multi-object updates atomically before mutating source state.",
                ),
                references = listOf("Domain-Driven Design: Entities, Value Objects & Aggregates"),
                topics = listOf(
                    "Value Objects vs Entities" to "Immutable `Compensation` values vs identity-tracked `EmployeeRecord`s.",
                    "Atomic Aggregate Transfers" to "Pre-checking destination capacity before removing from source.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `HrDirectory.transfer` call `to.addMember(emp)` BEFORE `from.removeMember(...)`?",
                        options = listOf(
                            "So if `to` is at `maxHeadcount` and returns `false`, the employee isn't removed from `from`!",
                            "Because `removeMember` deletes the employee permanently",
                            "To put the employee in both departments",
                            "For alphabetization",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Checking/adding to destination first keeps transfers atomic if the destination rejects capacity.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Starting at `120_000L` base + `10_000L` bonus, what is `compensation.totalCents` after `promote(\"Senior\", 30_000L)`?",
                        options = listOf("130000", "160000", "150000", "30000"),
                        correctIndices = setOf(1),
                        explanation = "`baseCents` becomes `150_000L`, plus `10_000L` bonus = `160_000L`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `Compensation` is a Value Object because two `Compensation(100, 10)` instances with identical values are interchangeable.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Value objects have structural value equality (`data class`) rather than unique ID identity.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What breaks if `DepartmentUnit` sets `maxHeadcount = 0` without a check?",
                        options = listOf(
                            "No employees can ever be added; add `require(maxHeadcount > 0)` in `init`",
                            "Kotlin auto-resizes it",
                            "Throws NPE",
                            "Converts to `List`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Validating positive headcount in `init` catches nonsensical configurations immediately.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why mark `currentDeptCode` with `internal set` instead of public `var`?",
                        options = listOf(
                            "External callers can read an employee's department, while only `DepartmentUnit` updates it in sync with the roster",
                            "Because `String?` cannot have public setters",
                            "To hide it from `main()` in the same module",
                            "To skip garbage collection",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`internal set` prevents arbitrary external reassignment that would corrupt `DepartmentUnit` rosters.",
                    ),
                ),
                previousLessonId = "kt-lesson-154",
                nextLessonId = "kt-lesson-156",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 25,
            title = "Composition and Object Modeling",
            description = "Build the Employee & Department Management system with value objects, aggregates, and atomic transfers.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module26(): CourseModule {
        val modId = "kt-level-07-module-26"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-156",
                moduleId = modId,
                orderIndex = 26,
                title = "Advanced Object-Oriented Design",
                shortDescription = "Unify constructors, `by lazy`, custom delegates, sealed states, companion factories, and composition in the full Capstone Student Management System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Integrate Level 7 tools seamlessly: private constructor + companion, delegates, `sealed` outcomes, and composition.",
                    "Design clear APIs with zero invalid intermediate states.",
                    "Complete Capstone Project 1: Advanced Student Management System.",
                ),
                introduction = "Individual tools shine brightest when combined intentionally. Let's bring Level 7 to life in a complete **Advanced Student Management System** combining `@JvmInline` IDs, `companion object` factories, `by lazy` GPA transcripts, `sealed interface` enrollment decisions, and composition.",
                theory = """
                    Architecture blueprint of Level 7's Capstone:
                    - **`StudentId` (`@JvmInline value class`)**: Type-safe identity wrapper.
                    - **`AcademicStanding` (`enum class`)**: Finite ordered tiers (`PROBATION`, `GOOD`, `DEANS_LIST`).
                    - **`EnrollmentResult` (`sealed interface`)**: Exhaustive outcome (`Enrolled`, `Rejected(reason)`) replacing cryptic booleans!
                    - **`StudentProfile` (Entity)**: Private constructor + `companion object.enroll(...)` factory, custom `TrimmedString` delegate, `by lazy` transcript summary, and encapsulated enrollments.
                    - **`UniversityRegistrar` (Coordinator)**: Registers students and resolves `AcademicStanding` cleanly.
                """,
                definitions = listOf(
                    "Type-Driven Design" to "Using Kotlin's type system (`value class`, `sealed interface`, `private constructor`) so business rules are checked by the compiler rather than comments.",
                ),
                syntax = """
                    sealed interface EnrollmentOutcome {
                        data class Accepted(val studentId: StudentId, val courseCode: String) : EnrollmentOutcome
                        data class Denied(val reason: String) : EnrollmentOutcome
                    }
                """,
                syntaxSymbols = listOf(
                    "sealed interface EnrollmentOutcome" to "Replaces vague `Boolean` return codes with descriptive exhaustive outcomes.",
                ),
                codeTitle = "Capstone Project 1: Advanced Student Management System",
                filePath = "src/main/kotlin/level07/AdvancedStudentCapstone.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level07`). Capstone Responsibilities: `StandingTier` enum ranks tiers; `EnrollmentOutcome` sealed contract reports registration results; `AcademyStudent` manages validated profile, delegated name, `private constructor` factory, and lazy transcript.",
                sourceCode = """
                    package level07

                    import kotlin.properties.ReadWriteProperty
                    import kotlin.reflect.KProperty

                    enum class StandingTier(val minGpa: Double, val label: String) {
                        DEANS_LIST(3.7, "Dean's List"),
                        GOOD_STANDING(2.0, "Good Standing"),
                        PROBATION(0.0, "Academic Probation");

                        companion object {
                            fun fromGpa(gpa: Double): StandingTier =
                                entries.firstOrNull { gpa >= it.minGpa } ?: PROBATION
                        }
                    }

                    sealed interface EnrollmentOutcome {
                        data class Accepted(val studentCode: String, val courseCode: String) : EnrollmentOutcome
                        data class Denied(val reason: String) : EnrollmentOutcome
                    }

                    private class CleanNameDelegate(initial: String) : ReadWriteProperty<Any?, String> {
                        private var v = initial.trim()
                        override fun getValue(thisRef: Any?, property: KProperty<*>) = v
                        override fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
                            val clean = value.trim()
                            require(clean.isNotEmpty()) { "Name cannot be blank" }
                            v = clean
                        }
                    }

                    class AcademyStudent private constructor(
                        val id: String,
                        initialName: String,
                        val entryYear: Int,
                    ) {
                        var fullName: String by CleanNameDelegate(initialName)
                        private val completedCourses = linkedMapOf<String, Double>() // courseCode -> GPA points (0..4)

                        val transcriptBanner: String by lazy {
                            "OFFICIAL TRANSCRIPT [${'$'}id • ${'$'}entryYear] — ${'$'}fullName"
                        }

                        fun recordCourse(courseCode: String, gradePoints: Double): EnrollmentOutcome {
                            if (courseCode.isBlank()) return EnrollmentOutcome.Denied("Blank course code")
                            if (gradePoints !in 0.0..4.0) return EnrollmentOutcome.Denied("Grade out of 0.0..4.0")
                            completedCourses[courseCode.trim().uppercase()] = gradePoints
                            return EnrollmentOutcome.Accepted(id, courseCode.trim().uppercase())
                        }

                        fun gpa(): Double = if (completedCourses.isEmpty()) 0.0 else completedCourses.values.average()
                        fun standing(): StandingTier = StandingTier.fromGpa(gpa())

                        companion object Factory {
                            fun register(id: String, name: String, year: Int): AcademyStudent? {
                                if (id.isBlank() || name.isBlank() || year < 2000) return null
                                return AcademyStudent(id.trim().uppercase(), name, year)
                            }
                        }
                    }

                    fun main() {
                        val s = AcademyStudent.register(" stu-707 ", "  Nidhi Joshi ", 2026) ?: return
                        val r1 = s.recordCourse("kt-oop", 3.9)
                        val r2 = s.recordCourse("kt-ds", 5.2) // Denied cleanly!
                        println(s.transcriptBanner)
                        println("r1=${'$'}r1 | r2=${'$'}r2")
                        println("GPA=${'$'}{"%.2f".format(s.gpa())} | Standing=${'$'}{s.standing().label}")
                    }
                """,
                lineByLine = listOf(
                    "`StandingTier` orders tiers descending so `entries.firstOrNull { gpa >= it.minGpa }` picks the highest match.",
                    "`AcademyStudent` uses a `private constructor` + `Factory.register`, guaranteeing only valid students enter memory.",
                    "`fullName` delegates trimming/non-blank enforcement to `CleanNameDelegate`.",
                    "`transcriptBanner` computes lazily on first request, and `recordCourse` returns an exhaustive `EnrollmentOutcome`.",
                ),
                expectedOutput = """
                    OFFICIAL TRANSCRIPT [STU-707 • 2026] — Nidhi Joshi
                    r1=Accepted(studentCode=STU-707, courseCode=KT-OOP) | r2=Denied(reason=Grade out of 0.0..4.0)
                    GPA=3.90 | Standing=Dean's List
                """,
                androidExample = """
                    // Look how this mirrors real Android ViewModels + Domain UseCases:
                    // Sealed `Outcome` drives Compose Snackbars/Error banners directly, while validated Value/Entity constructors protect Room DB invariants!
                """,
                realWorldUseCase = "Full-stack educational, fintech, and healthcare domain layers built with type-safe Kotlin idioms.",
                commonMistakes = listOf(
                    "Warning: Because `transcriptBanner` is `by lazy`, if `fullName` changes *after* `transcriptBanner` is evaluated, `transcriptBanner` holds its cached value—for dynamic strings tied to mutable properties, prefer a computed `get()` instead of `by lazy`!",
                ),
                debuggingGuide = listOf(
                    "Rule of thumb: Use `by lazy` when deriving from immutable `val`s; use computed `val ... get() = ...` when reading mutable `var`s!",
                ),
                exerciseTitle = "Handle EnrollmentOutcome Exhaustively",
                exercisePrompt = "Write `fun formatOutcome(o: EnrollmentOutcome): String` using `when (o)` with NO `else` branch.",
                exerciseStarterCode = """
                    // Implement formatOutcome(o: EnrollmentOutcome): String
                """,
                exerciseHint = "Match `is EnrollmentOutcome.Accepted` and `is EnrollmentOutcome.Denied`.",
                exerciseSolution = """
                    fun formatOutcome(o: EnrollmentOutcome): String = when (o) {
                        is EnrollmentOutcome.Accepted -> "Enrolled ${'$'}{o.studentCode} in ${'$'}{o.courseCode}"
                        is EnrollmentOutcome.Denied -> "Rejected: ${'$'}{o.reason}"
                    }
                """,
                miniProject = "Capstone Project 1 (`AcademyStudent` + `StandingTier` + `EnrollmentOutcome` + `CleanNameDelegate`): Integrates factory validation, property delegation, lazy initialization, enums, and sealed outcomes.",
                summary = listOf(
                    "Combine `private constructor` + `companion object` factories, custom delegates, `enum`, and `sealed` types for rock-solid domain modeling.",
                    "Next Level: Level 8 explores Inheritance, Interfaces, Delegation (`by`), Polymorphism, and SOLID Architecture!",
                ),
                references = listOf("Kotlin Docs: Classes, Objects & Sealed Hierarchies"),
                topics = listOf(
                    "Integrated Kotlin Domain Modeling" to "Synthesizing factories, delegates, enums, and sealed contracts.",
                    "Lazy vs Computed on Mutable State" to "Knowing when to cache with `by lazy` vs compute dynamically with `get()`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `StandingTier.fromGpa(3.8)` return?",
                        options = listOf("`GOOD_STANDING`", "`DEANS_LIST`", "`PROBATION`", "`null`"),
                        correctIndices = setOf(1),
                        explanation = "`DEANS_LIST` appears first with `minGpa = 3.7`, so `3.8 >= 3.7` matches it first.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `s.recordCourse(\"kt-ds\", 5.2)` return?",
                        options = listOf(
                            "`EnrollmentOutcome.Accepted`",
                            "`EnrollmentOutcome.Denied(\"Grade out of 0.0..4.0\")`",
                            "Throws `IllegalArgumentException`",
                            "`null`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`5.2 !in 0.0..4.0` returns `EnrollmentOutcome.Denied(...)` safely without crashing.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: If `s.fullName` is changed AFTER `s.transcriptBanner` was already read once, `s.transcriptBanner` updates automatically.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `by lazy` caches the first computed string permanently; dynamic labels should use `get()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why return `EnrollmentOutcome` instead of a plain `Boolean` from `recordCourse`?",
                        options = listOf(
                            "Callers immediately receive the structured failure reason OR accepted details cleanly",
                            "`Boolean` is slower on JVM",
                            "Sealed interfaces skip garbage collection",
                            "`Boolean` cannot be returned from `class` methods",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Rich sealed results remove ambiguity and eliminate silent failures.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all Level 7 features demonstrated in `AcademyStudent`:",
                        options = listOf(
                            "Private primary constructor with companion factory",
                            "Custom `ReadWriteProperty` delegate",
                            "Lazy property initialization (`by lazy`)",
                            "Sealed outcome hierarchy (`EnrollmentOutcome`)",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All four mechanisms combine seamlessly in `AcademyStudent`.",
                    ),
                ),
                previousLessonId = "kt-lesson-155",
                nextLessonId = "kt-lesson-157",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-07",
            orderIndex = 26,
            title = "Advanced Object-Oriented Design",
            description = "Unify factories, delegates, lazy properties, enums, and sealed outcomes in the Student Management Capstone.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
