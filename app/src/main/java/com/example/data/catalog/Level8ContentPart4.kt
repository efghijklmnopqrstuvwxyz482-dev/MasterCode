package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level8ContentPart4 {

    fun buildModules24To30(): List<CourseModule> = listOf(
        module24(),
        module25(),
        module26(),
        module27(),
        module28(),
        module29(),
        module30(),
    )

    private fun module24(): CourseModule {
        val modId = "kt-level-08-module-24"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-180",
                moduleId = modId,
                orderIndex = 24,
                title = "Open/Closed Principle",
                shortDescription = "Design systems open for extension yet closed for modification, and build Project 9: Plugin Architecture Demonstration.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Identify OCP violations caused by growing `if/else` or `when (typeString)` blocks.",
                    "Replace branching switch chains with extensible Strategy/Plugin interfaces.",
                    "Build Project 9: Plugin Architecture Demonstration registering plugins without modifying the host.",
                ),
                introduction = "Imagine every time a product adds a new file export format (CSV, Markdown, JSON, PDF), engineers have to open and risk breaking the core `ReportExporter.kt` file. Open/Closed Principle (OCP) lets new formats plug in without touching `ReportExporter`!",
                theory = """
                    **Open/Closed Principle (OCP)**:
                    - *Open for extension*: Add new capabilities by writing new classes/plugins implementing a contract.
                    - *Closed for modification*: Existing tested host/orchestrator classes require zero edits when new plugins register.
                    - **Kotlin Tools for OCP**: Polymorphic `interface` plugins, higher-order function registries, and Strategy objects.
                """,
                definitions = listOf(
                    "Open/Closed Principle (OCP)" to "Design rule stating software entities should be extensible with new behavior without modifying existing working source code.",
                    "Plugin Registry" to "A host map/list holding registered contract implementations dispatched dynamically by key or priority.",
                ),
                syntax = """
                    interface ExportPlugin {
                        val formatId: String
                        fun export(title: String, rows: List<String>): String
                    }
                """,
                syntaxSymbols = listOf(
                    "interface ExportPlugin" to "Stable extension point allowing unlimited plugins without editing `PluginHost`.",
                ),
                codeTitle = "Practical Project 9: Plugin Architecture Demonstration",
                filePath = "src/main/kotlin/level08/PluginArchitectureDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 9 defines `TextTransformPlugin` contract, a closed `PluginPipelineHost`, and independent plugins (`TrimPlugin`, `MarkdownHeadingPlugin`, `ProfanityMaskPlugin`).",
                sourceCode = """
                    package level08

                    interface TextTransformPlugin {
                        val pluginId: String
                        val priority: Int get() = 100
                        fun apply(input: String): String
                    }

                    class TrimWhitespacePlugin : TextTransformPlugin {
                        override val pluginId = "trim"
                        override val priority = 10
                        override fun apply(input: String): String = input.trim().replace(Regex("\\s+"), " ")
                    }

                    class MaskTokenPlugin(private val sensitiveWord: String) : TextTransformPlugin {
                        override val pluginId = "mask-secret"
                        override val priority = 50
                        override fun apply(input: String): String = input.replace(sensitiveWord, "***", ignoreCase = true)
                    }

                    class UppercaseTitlePlugin : TextTransformPlugin {
                        override val pluginId = "uppercase"
                        override val priority = 90
                        override fun apply(input: String): String = input.uppercase()
                    }

                    // Closed for modification: never needs editing when new plugins are created!
                    class TextPipelineHost {
                        private val plugins = mutableListOf<TextTransformPlugin>()

                        fun register(plugin: TextTransformPlugin) {
                            plugins.removeAll { it.pluginId == plugin.pluginId }
                            plugins += plugin
                        }

                        fun process(raw: String): String =
                            plugins.sortedBy { it.priority }
                                .fold(raw) { acc, plugin -> plugin.apply(acc) }
                    }

                    fun main() {
                        val host = TextPipelineHost()
                        host.register(UppercaseTitlePlugin())
                        host.register(TrimWhitespacePlugin())
                        host.register(MaskTokenPlugin("secret123"))
                        println(host.process("   key   is   secret123   "))
                    }
                """,
                lineByLine = listOf(
                    "`TextTransformPlugin` establishes a minimal, priority-ordered contract.",
                    "`TextPipelineHost` sorts registered plugins by `priority` and folds input sequentially (`10` -> `50` -> `90`).",
                    "Adding a 4th `EmojiStripPlugin` requires zero changes inside `TextPipelineHost`—strictly Open/Closed!",
                ),
                expectedOutput = """
                    KEY IS ***
                """,
                androidExample = """
                    // Mirrors OkHttp `Interceptor` chains (`chain.proceed(...)`), Gradle Plugin architecture, and Coil `Fetcher`/`Decoder` registries!
                """,
                realWorldUseCase = "Compiler pipelines, OkHttp interceptors, Gradle plugins, text filters, and analytics routers.",
                commonMistakes = listOf(
                    "Hardcoding `when (pluginName) { \"trim\" -> ... \"mask\" -> ... }` inside `TextPipelineHost`—violating OCP whenever a new plugin arrives!",
                ),
                debuggingGuide = listOf(
                    "Make plugin execution order deterministic (using `sortedBy { it.priority }`) so registration order bugs never surprise users.",
                ),
                exerciseTitle = "Extend Pipeline Without Modifying Host",
                exercisePrompt = "Add `class PrefixTagPlugin(private val tag: String) : TextTransformPlugin` with `priority = 200` prepending `\"[\$tag] \"` to input.",
                exerciseStarterCode = """
                    // Add PrefixTagPlugin without touching TextPipelineHost
                """,
                exerciseHint = "Return `\"[\$tag] \$input\"` inside `apply(input)`.",
                exerciseSolution = """
                    class PrefixTagPlugin(private val tag: String) : TextTransformPlugin {
                        override val pluginId = "prefix-tag"
                        override val priority = 200
                        override fun apply(input: String): String = "[${'$'}tag] ${'$'}input"
                    }
                """,
                miniProject = "Project 9 (`TextTransformPlugin` + `TextPipelineHost`): Demonstrates pure OCP extensibility via priority-sorted plugin registration.",
                summary = listOf(
                    "Satisfy OCP by programming hosts against stable extension interfaces rather than hardcoded branch tables.",
                    "Sort or order plugins deterministically (`priority`) inside the host pipeline.",
                ),
                references = listOf("Open/Closed Principle — Clean Architecture"),
                topics = listOf(
                    "Eliminating Brittle Switch Chains" to "Replacing `when (mode)` branches with registered polymorphic plugins.",
                    "Priority-Ordered Host Pipelines" to "Deterministic execution across independently registered plugins.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What makes `TextPipelineHost` adhere to the Open/Closed Principle?",
                        options = listOf(
                            "It uses `when (id)` internally",
                            "New transformations plug in via `register(plugin)` without ever editing `TextPipelineHost.kt`",
                            "It marks all classes `open`",
                            "It stores strings in a `HashMap`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Extension happens through new `TextTransformPlugin` implementations while `TextPipelineHost` stays untouched.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `host.process(\"   key   is   secret123   \")` output?",
                        options = listOf("key is ***", "KEY IS ***", "   KEY   IS   ***   ", "KEY IS SECRET123"),
                        correctIndices = setOf(1),
                        explanation = "Priority 10 trims/collapses spaces (`key is secret123`), priority 50 masks (`key is ***`), priority 90 uppercases (`KEY IS ***`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: If `MaskTokenPlugin` ran AFTER `UppercaseTitlePlugin` and didn't specify `ignoreCase = true`, masking lowercase `\"secret123\"` would silently fail.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Deterministic plugin priority (`50` before `90`) guarantees masking runs cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which real Android library directly follows this plugin chain architecture?",
                        options = listOf("`OkHttp` `Interceptor` chains & `Coil` `Decoder` registries", "`Int` primitives", "`data class`", "`StringBuilder`"),
                        correctIndices = setOf(0),
                        explanation = "OkHttp interceptors and Coil image decoders let features plug in cleanly without editing core engine code.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `register` remove any existing plugin with the same `pluginId` first?",
                        options = listOf(
                            "Allows overriding/replacing a plugin cleanly by ID without duplicate execution",
                            "Kotlin `MutableList` forbids duplicates",
                            "Improves font rendering",
                            "Forces alphabetical order",
                        ),
                        correctIndices = setOf(0),
                        explanation = "ID-based replacement makes plugin updates idempotent.",
                    ),
                ),
                previousLessonId = "kt-lesson-179",
                nextLessonId = "kt-lesson-181",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 24,
            title = "Open/Closed Principle",
            description = "Design extensible architectures with OCP and build the Plugin Architecture Demonstration.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module25(): CourseModule {
        val modId = "kt-level-08-module-25"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-181",
                moduleId = modId,
                orderIndex = 25,
                title = "Single Responsibility Principle",
                shortDescription = "Split bloated 'God classes' along distinct actors/reasons-to-change (validation vs calculation vs formatting vs persistence).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Identify multiple conflicting responsibilities ('reasons to change') inside a single class.",
                    "Refactor mixed business-math + persistence + UI formatting into clean single-purpose units.",
                    "Avoid fragmentation antipatterns (keep genuinely cohesive operations together).",
                ),
                introduction = "SRP does NOT mean 'every class has only 1 method'! It means **a class should serve one coherent actor / one reason to change**—for instance, finance tax policy changes shouldn't force edits inside database serialization or UI formatting code!",
                theory = """
                    How to spot SRP violations in Kotlin:
                    - A class imports Room SQL entities, Retrofit DTOs, tax rate formulas, AND PDF printing strings all together!
                    - **Three clean actors in typical mobile/backend workflows**:
                      1. **Policy / Domain Calculator** (pure math/rules, zero I/O).
                      2. **Repository / Persistence** (stores and retrieves records).
                      3. **Presenter / Formatter** (maps domain values into UI or CSV text).
                    - Notice: Keep cohesive methods *together* (`BankAccount.deposit()` + `withdraw()` belong on `BankAccount` because both protect `balanceCents`!).
                """,
                definitions = listOf(
                    "Single Responsibility Principle (SRP)" to "Principle stating each module/class should own one cohesive domain or actor responsibility so unrelated changes stay isolated.",
                ),
                syntax = """
                    // Split cleanly by reason-to-change:
                    class TaxCalculator { fun calculateCents(net: Long): Long = (net * 18) / 100 }
                    class InvoiceRenderer { fun toText(id: String, tax: Long): String = "Invoice #${'$'}id tax=${'$'}tax" }
                """,
                syntaxSymbols = listOf(
                    "TaxCalculator / InvoiceRenderer" to "Policy math vs display formatting separated cleanly.",
                ),
                codeTitle = "Refactoring a God OrderManager via SRP",
                filePath = "src/main/kotlin/level08/SingleResponsibilityDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    data class OrderDraft(val id: String, val subtotalCents: Long, val memberTier: String)

                    // 1. Responsibility: Pricing policy (changes only when business pricing rules change)
                    class OrderPricingPolicy {
                        fun finalPayableCents(draft: OrderDraft): Long {
                            val discount = if (draft.memberTier == "PRO") draft.subtotalCents / 10L else 0L
                            return draft.subtotalCents - discount
                        }
                    }

                    // 2. Responsibility: Persistence (changes only when storage engine changes)
                    interface OrderStore {
                        fun save(orderId: String, payableCents: Long)
                    }

                    class MemoryOrderStore : OrderStore {
                        val saved = linkedMapOf<String, Long>()
                        override fun save(orderId: String, payableCents: Long) { saved[orderId] = payableCents }
                    }

                    // 3. Responsibility: Presentation receipt text (changes only when UI/copy changes)
                    class OrderReceiptPrinter {
                        fun formatReceipt(draft: OrderDraft, payableCents: Long): String =
                            "Order[${'$'}{draft.id}] Tier=${'$'}{draft.memberTier} -> Payable=$${'$'}{"%.2f".format(payableCents / 100.0)}"
                    }

                    fun main() {
                        val draft = OrderDraft("ORD-301", 20_000L, "PRO")
                        val payable = OrderPricingPolicy().finalPayableCents(draft)
                        val store = MemoryOrderStore()
                        store.save(draft.id, payable)
                        println(OrderReceiptPrinter().formatReceipt(draft, payable))
                        println("Persisted record=${'$'}{store.saved}")
                    }
                """,
                lineByLine = listOf(
                    "`OrderPricingPolicy` is pure Kotlin with zero I/O—trivial to unit test across discount tiers.",
                    "`OrderStore` isolates persistence concerns cleanly behind an interface.",
                    "`OrderReceiptPrinter` isolates string formatting, so redesigning receipts never risks breaking pricing math.",
                ),
                expectedOutput = """
                    Order[ORD-301] Tier=PRO -> Payable=$180.00
                    Persisted record={ORD-301=18000}
                """,
                androidExample = """
                    // Look at CodeMaster Academy's own architecture:
                    // `AcademyProgressCalculator` computes progress, `QuizEvaluator` grades quizzes, `RoomAcademyRepository` persists state, and `QuizScreen` renders Compose UI!
                """,
                realWorldUseCase = "Splitting fat Android Activities/ViewModels into pure domain calculators, repositories, and UI screens.",
                commonMistakes = listOf(
                    "Interpreting SRP blindly as '1 class per function'—over-splitting cohesive logic (like putting `deposit` and `withdraw` in separate classes!).",
                ),
                debuggingGuide = listOf(
                    "Ask: 'If marketing updates the receipt wording, do I have to re-test database writes or discount math?' If yes, separate those responsibilities!",
                ),
                exerciseTitle = "Split Validation from Persistence",
                exercisePrompt = "Extract `class EmailValidator { fun isValid(e: String) = e.contains(\"@\") && e.contains(\".\") }` from a combined `UserSaver` class.",
                exerciseStarterCode = """
                    // Define single-responsibility EmailValidator
                """,
                exerciseHint = "Keep `EmailValidator` pure with zero storage logic.",
                exerciseSolution = """
                    class EmailValidator {
                        fun isValid(email: String): Boolean = email.contains("@") && email.contains(".")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "SRP groups code by who/what causes it to change—isolating domain policy, I/O persistence, and UI formatting.",
                    "Keep truly cohesive operations together; split unrelated reasons-to-change apart.",
                ),
                references = listOf("Clean Architecture: The Single Responsibility Principle"),
                topics = listOf(
                    "Reasons-to-Change Isolation" to "Separating pure policy, persistence, and UI formatting.",
                    "Avoiding Over-Fragmentation" to "Keeping cohesive invariants together inside domain entities.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: The Single Responsibility Principle states that every class may contain at most one method.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! SRP means one cohesive actor / reason to change—a `BankAccount` naturally owns `deposit()`, `withdraw()`, and `balance` together.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `OrderPricingPolicy`, why shouldn't `finalPayableCents()` print directly to stdout or write to SQLite?",
                        options = listOf(
                            "Mixing pricing math with I/O/UI couples unrelated reasons-to-change and breaks pure unit testing",
                            "Kotlin forbids `println` in classes",
                            "SQLite can't store `Long`",
                            "Makes `data class` crash",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Separating pure policy logic from persistence/presentation maximizes reusability and test speed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `OrderPricingPolicy().finalPayableCents(OrderDraft(\"O\", 20_000L, \"PRO\"))` return?",
                        options = listOf("20000", "18000", "2000", "19000"),
                        correctIndices = setOf(1),
                        explanation = "10% discount (`20_000 / 10 = 2000`) subtracted from `20_000` equals `18_000`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In CodeMaster Academy, why does `QuizEvaluator` live as its own class separate from `QuizScreen`?",
                        options = listOf(
                            "Follows SRP: grading math stays pure, deterministic, and unit-testable independently of Jetpack Compose UI",
                            "Because Compose cannot do integer math",
                            "Because Room requires it",
                            "To skip state management",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Pure domain grading belongs outside UI composables.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which sign most clearly reveals an SRP violation in an Android `Activity`?",
                        options = listOf(
                            "Calling `setContent { ... }`",
                            "Executing raw SQL queries, HTTP JSON parsing, validation rules, and UI animations inside the same Activity class",
                            "Using `enableEdgeToEdge()`",
                            "Passing a `ViewModel`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Mixing UI, network, database, and business logic inside an Activity violates SRP.",
                    ),
                ),
                previousLessonId = "kt-lesson-180",
                nextLessonId = "kt-lesson-182",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 25,
            title = "Single Responsibility Principle",
            description = "Refactor multi-concern God classes into cohesive units isolated by reason to change.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module26(): CourseModule {
        val modId = "kt-level-08-module-26"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-182",
                moduleId = modId,
                orderIndex = 26,
                title = "Liskov Substitution Principle",
                shortDescription = "Guarantee subclasses never break caller expectations—diagnosing the classic mutable `Square : Rectangle` violation and read-only fixes.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "State Liskov Substitution (LSP) in practical contract terms.",
                    "Explain why mutable `Square : Rectangle` violates LSP and fix it cleanly with immutable `Shape`.",
                    "Stop throwing `UnsupportedOperationException` in 'degenerate' overrides.",
                ),
                introduction = "In elementary geometry, a square 'is-a' rectangle. In **mutable** object-oriented programming, `class Square : Rectangle` fails catastrophically! Setting `rect.width = 5` and `rect.height = 4` expects area `20`, NOT `16`!",
                theory = """
                    **Liskov Substitution Principle (LSP)**:
                    - Callers holding `Base` must work **100% identically** regardless of which `Sub` instance is passed—no `if (x is Square)` special cases!
                    - **Behavioral Rules of LSP**:
                      1. Subtypes cannot *strengthen preconditions* (rejecting valid inputs the base promised to accept).
                      2. Subtypes cannot *weaken postconditions* (returning `null`/broken invariants base never broke).
                      3. Subtypes must NEVER break parent invariants or throw `UnsupportedOperationException` on base methods!
                    - **Clean Kotlin Fix**: Make `Shape2D` an **immutable `interface`** (`val width`, `val height`, `fun area()`) rather than a mutable `Rectangle` base!
                """,
                definitions = listOf(
                    "Liskov Substitution Principle (LSP)" to "Subtypes must honor all behavioral contracts and invariants promised by their supertypes so callers never need subtype-specific hacks.",
                ),
                syntax = """
                    // LSP-Compliant Immutable Contract:
                    interface AreaShape { fun area(): Int }
                    data class ImmutableRect(val w: Int, val h: Int) : AreaShape { override fun area() = w * h }
                    data class ImmutableSquare(val side: Int) : AreaShape { override fun area() = side * side }
                """,
                syntaxSymbols = listOf(
                    "AreaShape" to "Shared immutable contract with zero conflicting mutator assumptions!",
                ),
                codeTitle = "Proving Mutable Square-Rectangle Violation vs Immutable LSP Fix",
                filePath = "src/main/kotlin/level08/LiskovSubstitutionDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // 1. LSP Violation (Mutable Square mutating width & height together!):
                    open class MutableRectangle {
                        open var width: Int = 1
                        open var height: Int = 1
                        fun area(): Int = width * height
                    }

                    class BadSquare : MutableRectangle() {
                        override var width: Int
                            get() = super.width
                            set(value) { super.width = value; super.height = value }
                        override var height: Int
                            get() = super.height
                            set(value) { super.width = value; super.height = value }
                    }

                    fun verifyResizeExpectation(rect: MutableRectangle): String {
                        rect.width = 5
                        rect.height = 4
                        // Caller reasonably assumes width stayed 5 while setting height=4!
                        return "Expected 20, got ${'$'}{rect.area()} (width=${'$'}{rect.width}, height=${'$'}{rect.height})"
                    }

                    // 2. LSP-Compliant Read-Only Abstraction:
                    interface PlanarShape {
                        fun area(): Int
                    }

                    data class ExactRect(val width: Int, val height: Int) : PlanarShape {
                        override fun area(): Int = width * height
                    }

                    data class ExactSquare(val side: Int) : PlanarShape {
                        override fun area(): Int = side * side
                    }

                    fun main() {
                        println("Rect  -> " + verifyResizeExpectation(MutableRectangle()))
                        println("BadSq -> " + verifyResizeExpectation(BadSquare()))

                        val shapes: List<PlanarShape> = listOf(ExactRect(5, 4), ExactSquare(4))
                        println("Safe immutable areas -> ${'$'}{shapes.map { it.area() }}")
                    }
                """,
                lineByLine = listOf(
                    "`verifyResizeExpectation` mutates `width = 5` then `height = 4` independently—true for `MutableRectangle` (`20`).",
                    "Passing `BadSquare` surprises the caller: assigning `height = 4` secretly overwrote `width = 4`, returning `16` instead of `20`!",
                    "Separating immutable `ExactRect` and `ExactSquare` under `PlanarShape` removes conflicting setter promises completely.",
                ),
                expectedOutput = """
                    Rect  -> Expected 20, got 20 (width=5, height=4)
                    BadSq -> Expected 20, got 16 (width=4, height=4)
                    Safe immutable areas -> [20, 16]
                """,
                androidExample = """
                    // Real-World LSP Bug Warning:
                    // Never pass a subclass that throws `UnsupportedOperationException("ReadOnly")` from `MutableList.add()`!
                    // Kotlin prevents this cleanly by separating read-only `List<T>` from `MutableList<T>`!
                """,
                realWorldUseCase = "Immutable collection separation (`List` vs `MutableList`), geometry modeling, and read-only vs read-write repository contracts.",
                commonMistakes = listOf(
                    "Inheriting `ReadOnlyRepo : WritableRepo` and throwing `TODO()` / `UnsupportedOperationException` inside `save()`—blatant LSP violation!",
                ),
                debuggingGuide = listOf(
                    "Whenever a subclass needs `throw UnsupportedOperationException()` to stub out an inherited method, split the parent interface into smaller capabilities instead!",
                ),
                exerciseTitle = "Fix UnsupportedOperationException LSP Violation",
                exercisePrompt = "Split `interface Store { fun read(): String; fun write(v: String) }` cleanly into `ReadableStore` and `WritableStore` so `ReadOnlyConfigStore` never needs to throw.",
                exerciseStarterCode = """
                    // Split into ReadableStore and WritableStore
                """,
                exerciseHint = "Put `fun read(): String` on `ReadableStore` and `fun write(v: String)` on `WritableStore : ReadableStore` (or standalone).",
                exerciseSolution = """
                    interface ReadableStore { fun read(): String }
                    interface WritableStore { fun write(value: String) }
                    class ReadOnlyConfigStore(private val data: String) : ReadableStore {
                        override fun read(): String = data
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "LSP requires subtypes to preserve all behavioral promises made by their supertype.",
                    "Never throw `UnsupportedOperationException` in overrides; split mutable/write contracts cleanly (just like Kotlin's `List` vs `MutableList`).",
                ),
                references = listOf("Liskov Substitution Principle", "Kotlin Collections: List vs MutableList"),
                topics = listOf(
                    "Mutable Square-Rectangle Trap" to "Why geometric `is-a` breaks under independent mutable setters.",
                    "Eliminating `UnsupportedOperationException`" to "Splitting read vs write contracts cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `BadSquare : MutableRectangle()` violate the Liskov Substitution Principle?",
                        options = listOf(
                            "Setting `height = 4` secretly mutates `width`, breaking callers' valid expectation that `width` and `height` vary independently",
                            "Squares have no area",
                            "`BadSquare` cannot inherit constructors",
                            "Properties must be `val`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`BadSquare` breaks the behavioral postcondition expected from `MutableRectangle`'s setters.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin's standard library follows LSP by keeping `List` read-only and declaring mutating methods only on `MutableList`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Unlike Java's `Arrays.asList()` throwing `UnsupportedOperationException` on `add()`, Kotlin's `List` omits `add()` altogether.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which override pattern is almost always a warning sign of an LSP violation?",
                        options = listOf(
                            "`override fun save(x: User) = throw UnsupportedOperationException(\"Read-only cache\")`",
                            "`override fun area() = width * height`",
                            "`override val id get() = rawId`",
                            "`final override fun authorize() = ...`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Throwing `UnsupportedOperationException` violates callers trusting the supertype contract.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What area does `verifyResizeExpectation(BadSquare())` report?",
                        options = listOf("20", "16", "25", "Throws exception"),
                        correctIndices = setOf(1),
                        explanation = "`height = 4` sets both `width` and `height` to `4`, yielding `4 * 4 = 16`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `ExactRect` & `ExactSquare` implementing immutable `PlanarShape` satisfy LSP cleanly?",
                        options = listOf(
                            "Both fulfill `area()` accurately without conflicting mutable width/height setters",
                            "Both inherit `BadSquare`",
                            "`ExactSquare` overrides `area()` with `0`",
                            "Because `data class` disables polymorphism",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Removing conflicting mutators aligns the abstraction strictly with `area()`.",
                    ),
                ),
                previousLessonId = "kt-lesson-181",
                nextLessonId = "kt-lesson-183",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 26,
            title = "Liskov Substitution Principle",
            description = "Honor behavioral subtype contracts and avoid mutable Square-Rectangle & UnsupportedOperation flaws.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module27(): CourseModule {
        val modId = "kt-level-08-module-27"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-183",
                moduleId = modId,
                orderIndex = 27,
                title = "Interface Segregation Principle",
                shortDescription = "Break bloated 'fat interfaces' into small, focused client-specific capabilities so classes implement only what they genuinely support.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Identify bloated interfaces forcing empty stubs or no-op overrides.",
                    "Split large multi-role contracts into focused capability interfaces.",
                    "Combine segregated interfaces when a full-featured implementation supports multiple roles.",
                ),
                introduction = "When an `AudioOnlyTrack` has to implement empty no-op `resizeVideo()` and `showSubtitles()` methods just because a huge `MediaHandler` interface lumped everything together, your code suffers from a classic **Interface Segregation** violation!",
                theory = """
                    **Interface Segregation Principle (ISP)**:
                    - *Clients should not be forced to depend on methods they do not use.*
                    - Small interfaces (`Playable`, `Seekable`, `VideoSurfaceCapable`) keep tests tiny, prevent accidental no-op/error overrides, and clarify exact dependencies!
                    - Need a combined type for full players? Compose interfaces (`interface FullVideoPlayer : Playable, Seekable, VideoSurfaceCapable`) cleanly!
                """,
                definitions = listOf(
                    "Interface Segregation Principle (ISP)" to "Splitting bloated multi-purpose interfaces into small cohesive contracts tailored to specific client needs.",
                ),
                syntax = """
                    // Segregated capabilities:
                    interface ReadableFeed { fun loadLatest(): List<String> }
                    interface WritableFeed { fun publish(item: String) }
                    class FullFeed : ReadableFeed, WritableFeed { ... }
                """,
                syntaxSymbols = listOf(
                    "ReadableFeed, WritableFeed" to "Clients needing read access depend ONLY on `ReadableFeed`.",
                ),
                codeTitle = "Refactoring a Fat Worker/Device Interface with ISP",
                filePath = "src/main/kotlin/level08/InterfaceSegregationDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // Segregated Device Capabilities instead of one huge SmartDevice interface:
                    interface Switchable {
                        fun powerOn(): String
                        fun powerOff(): String
                    }

                    interface BrightnessAdjustable {
                        fun setBrightness(percent: Int): String
                    }

                    interface ThermostatControllable {
                        fun setTargetCelsius(tempC: Double): String
                    }

                    // Simple smart plug implements ONLY Switchable (no dummy brightness methods!):
                    class SmartOutlet(val room: String) : Switchable {
                        override fun powerOn() = "Outlet(${'$'}room): ON"
                        override fun powerOff() = "Outlet(${'$'}room): OFF"
                    }

                    // Dimmable lamp adopts both Switchable + BrightnessAdjustable cleanly:
                    class SmartLamp(val room: String) : Switchable, BrightnessAdjustable {
                        override fun powerOn() = "Lamp(${'$'}room): ON"
                        override fun powerOff() = "Lamp(${'$'}room): OFF"
                        override fun setBrightness(percent: Int) = "Lamp(${'$'}room): brightness=${'$'}{percent.coerceIn(0, 100)}%"
                    }

                    fun shutDownAll(devices: List<Switchable>): List<String> = devices.map { it.powerOff() }

                    fun main() {
                        val outlet = SmartOutlet("Kitchen")
                        val lamp = SmartLamp("Study")
                        println(lamp.setBrightness(80))
                        println("Shutdown logs -> " + shutDownAll(listOf(outlet, lamp)))
                    }
                """,
                lineByLine = listOf(
                    "`Switchable`, `BrightnessAdjustable`, and `ThermostatControllable` separate unrelated device capabilities cleanly.",
                    "`SmartOutlet` implements strictly `Switchable` with zero unused stub methods.",
                    "`shutDownAll(devices: List<Switchable>)` depends ONLY on `Switchable`, accepting outlets, lamps, and future appliances seamlessly.",
                ),
                expectedOutput = """
                    Lamp(Study): brightness=80%
                    Shutdown logs -> [Outlet(Kitchen): OFF, Lamp(Study): OFF]
                """,
                androidExample = """
                    // Jetpack Repository / Analytics ISP:
                    // Pass a tiny `interface ProgressReader` into read-only Dashboard UIs rather than exposing destructive `clearDatabase()` methods from a fat Repository!
                """,
                realWorldUseCase = "IoT device controllers, user permission capabilities, and read-only vs writeable Jetpack ViewModel dependencies.",
                commonMistakes = listOf(
                    "Creating one 25-method `AppRepository` passed to every tiny helper class when `LessonLookup` only needs 1 method!",
                ),
                debuggingGuide = listOf(
                    "If you find yourself writing `override fun foo() { /* no-op */ }` or creating bloated fake implementations in unit tests, split that fat interface!",
                ),
                exerciseTitle = "Segregate Document Printer vs Scanner",
                exercisePrompt = "Create `interface Printable { fun printDoc(doc: String) }` and `interface Scannable { fun scanDoc(): String }`, then implement a `BasicPrinter : Printable` without scanner boilerplate.",
                exerciseStarterCode = """
                    // Define Printable, Scannable, and BasicPrinter : Printable
                """,
                exerciseHint = "`BasicPrinter` implements only `Printable`.",
                exerciseSolution = """
                    interface Printable { fun printDoc(doc: String): String }
                    interface Scannable { fun scanDoc(): String }
                    class BasicPrinter : Printable {
                        override fun printDoc(doc: String) = "Printed: ${'$'}doc"
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Split bloated interfaces into minimal capability roles (`Switchable`, `BrightnessAdjustable`).",
                    "Classes implement only capabilities they genuinely support, simplifying implementations and test doubles.",
                ),
                references = listOf("Interface Segregation Principle — Clean Architecture"),
                topics = listOf(
                    "Decomposing Fat Interfaces" to "Eliminating dummy no-op overrides on specialized types.",
                    "Minimal Dependency Surfaces" to "Exposing only needed methods to each consumer.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What symptom strongly indicates an Interface Segregation Principle (ISP) violation?",
                        options = listOf(
                            "Classes forced to write empty no-op overrides or throw `TODO()` for methods irrelevant to them",
                            "Having 3 small 1-method interfaces",
                            "Using `data class` for DTOs",
                            "Using constructor injection",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Unwanted no-op stubs reveal an overly broad interface bundling unrelated client capabilities.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Under ISP, a single class (`SmartLamp`) can still adopt multiple focused interfaces (`Switchable`, `BrightnessAdjustable`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! ISP keeps interfaces small so classes mix exact needed traits cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `shutDownAll(listOf(SmartOutlet(\"Hall\"), SmartLamp(\"Desk\")))` return?",
                        options = listOf(
                            "`[Outlet(Hall): OFF, Lamp(Desk): OFF]`",
                            "`[Outlet(Hall): ON, Lamp(Desk): ON]`",
                            "Compile error (`SmartOutlet` lacks brightness)",
                            "Empty list",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Both classes implement `Switchable`, so `shutDownAll` dispatches `powerOff()` cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does ISP directly help unit testing?",
                        options = listOf(
                            "Test fakes only implement the 1–2 methods the test subject actually calls instead of stubbing 20 unrelated methods",
                            "Skips JUnit entirely",
                            "Makes all fields `lateinit`",
                            "Replaces `equals()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Focused interfaces make fake/mock creation effortless and readable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How does Kotlin allow clients needing BOTH reading and printing to accept one combined contract cleanly?",
                        options = listOf(
                            "`interface AllInOne : Printable, Scannable`",
                            "Single class inheritance",
                            "`sealed enum`",
                            "`typealias` only",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Interface inheritance composes segregated contracts when a single component genuinely needs both.",
                    ),
                ),
                previousLessonId = "kt-lesson-182",
                nextLessonId = "kt-lesson-184",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 27,
            title = "Interface Segregation Principle",
            description = "Split bloated fat interfaces into focused capability roles with zero dummy overrides.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module28(): CourseModule {
        val modId = "kt-level-08-module-28"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-184",
                moduleId = modId,
                orderIndex = 28,
                title = "Dependency Inversion Principle",
                shortDescription = "Invert dependency arrows so high-level domain UseCases define abstractions implemented by volatile database/network adapters.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Distinguish Dependency Inversion Principle (DIP) from simple Dependency Injection (DI).",
                    "Keep domain business policies independent of Room SQL, Retrofit, or Android SDK classes.",
                    "Place interface ownership with the high-level domain layer rather than the low-level data driver.",
                ),
                introduction = "Many developers confuse **Dependency Injection** (passing parameters in) with **Dependency Inversion** (flipping *who owns the abstraction*!). In Clean Architecture, the Domain layer does NOT import `:data`—`:data` imports `:domain` to implement domain interfaces!",
                theory = """
                    **Dependency Inversion Principle (DIP)**:
                    1. High-level policy modules (`EnrollStudentUseCase`, `AcademyViewModel`) must NOT depend on low-level infrastructure modules (`RoomDao`, `RetrofitApi`, `DiskFileStore`). **Both must depend on abstractions!**
                    2. Abstractions belong conceptually to the **high-level policy** (`AcademyRepository`), NOT tailored to SQLite table quirks (`RoomCursorWrapper`)!
                    3. Result: You can swap SQLite for Firestore, Retrofit for Ktor, or test entire UseCases completely offline on plain JVM!
                """,
                definitions = listOf(
                    "Dependency Inversion Principle (DIP)" to "Architectural rule ensuring high-level business rules depend on domain-owned abstractions implemented by low-level adapters, inverting source-code dependencies.",
                ),
                syntax = """
                    // Domain package owns the interface:
                    interface BookmarkGateway { fun count(): Int }
                    class BookmarkSummaryUseCase(private val gateway: BookmarkGateway)
                    // Data package adapts Room/DataStore to implement BookmarkGateway!
                """,
                syntaxSymbols = listOf(
                    "BookmarkGateway" to "Owned by domain; implemented by data adapters (inverting the compile-time dependency arrow).",
                ),
                codeTitle = "Inverting Infrastructure Dependencies Cleanly",
                filePath = "src/main/kotlin/level08/DependencyInversionDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // --- High-Level Domain Policy Layer (Zero Android / SQL / HTTP imports!) ---
                    interface TelemetrySink {
                        fun emit(eventName: String, tags: Map<String, String>)
                    }

                    class CourseCompletionUseCase(
                        private val telemetry: TelemetrySink,
                    ) {
                        fun completeLesson(lessonId: String, scorePercent: Int): Boolean {
                            val passed = scorePercent >= 70
                            telemetry.emit(
                                eventName = if (passed) "lesson_passed" else "lesson_retry_needed",
                                tags = mapOf("lessonId" to lessonId, "score" to scorePercent.toString()),
                            )
                            return passed
                        }
                    }

                    // --- Low-Level Infrastructure Adapter Layer ---
                    class ConsoleTelemetryAdapter : TelemetrySink {
                        override fun emit(eventName: String, tags: Map<String, String>) {
                            println("TELEMETRY [${'$'}eventName] ${'$'}tags")
                        }
                    }

                    class RecordingTestSink : TelemetrySink {
                        val recorded = mutableListOf<Pair<String, Map<String, String>>>()
                        override fun emit(eventName: String, tags: Map<String, String>) {
                            recorded += eventName to tags
                        }
                    }

                    fun main() {
                        val testSink = RecordingTestSink()
                        val useCase = CourseCompletionUseCase(testSink)
                        val passed = useCase.completeLesson("kt-lesson-184", 95)
                        println("Passed=${'$'}passed | Recorded=${'$'}{testSink.recorded}")
                    }
                """,
                lineByLine = listOf(
                    "`TelemetrySink` is named in pure domain terms—NOT `FirebaseAnalyticsLogger` or `RoomLogDao`.",
                    "`CourseCompletionUseCase` depends strictly on `TelemetrySink`, totally unaware of Room, network HTTP, or console output.",
                    "`ConsoleTelemetryAdapter` (prod) and `RecordingTestSink` (tests) plug into the exact same domain abstraction cleanly.",
                ),
                expectedOutput = """
                    Passed=true | Recorded=[(lesson_passed, {lessonId=kt-lesson-184, score=95})]
                """,
                androidExample = """
                    // Look at CodeMaster Academy:
                    // `AcademyRepository` (abstract contract) -> `RoomAcademyRepository` (Android Room) + `LocalAcademyRepository` (JVM tests)!
                """,
                realWorldUseCase = "Multi-module Clean Architecture (`:domain` vs `:data`), Kotlin Multiplatform shared business logic, and analytics adapters.",
                commonMistakes = listOf(
                    "Putting `RoomEntity` or `Cursor` types in the `domain` interface signature (even with DI, your domain still leaks database coupling!).",
                ),
                debuggingGuide = listOf(
                    "Inspect the `import` block of your domain UseCase files: if you see `android.*`, `androidx.room.*`, or `retrofit2.*`, DIP has leaked!",
                ),
                exerciseTitle = "Invert Storage Dependency",
                exercisePrompt = "Write `interface CertificateVault { fun store(userId: String, certCode: String) }` in domain terms and implement `InMemoryVault : CertificateVault`.",
                exerciseStarterCode = """
                    // Define CertificateVault and InMemoryVault
                """,
                exerciseHint = "Keep `CertificateVault` free of SQL/Android types; store entries inside a `MutableMap` in `InMemoryVault`.",
                exerciseSolution = """
                    interface CertificateVault {
                        fun store(userId: String, certCode: String)
                    }
                    class InMemoryVault : CertificateVault {
                        val items = mutableMapOf<String, String>()
                        override fun store(userId: String, certCode: String) { items[userId] = certCode }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "DIP keeps high-level business policy free of low-level database/network/UI imports.",
                    "Name abstractions after domain needs (`BookmarkGateway`), never vendor SDKs (`FirebaseWrapper`).",
                ),
                references = listOf("Clean Architecture: The Dependency Inversion Principle"),
                topics = listOf(
                    "Inverting Dependency Arrows" to "Having `:data` implement `:domain` contracts rather than `:domain` importing `:data`.",
                    "DI vs DIP Distinction" to "Parameter passing mechanics vs abstraction ownership.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which import inside a `:domain` UseCase signals a Dependency Inversion Principle (DIP) violation?",
                        options = listOf(
                            "`com.example.domain.model.Course`",
                            "`androidx.room.Dao` or `android.content.SharedPreferences`",
                            "`kotlin.collections.List`",
                            "`kotlinx.coroutines.flow.Flow`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "High-level domain rules should depend on pure domain interfaces, not concrete Android/Room frameworks.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Passing a `RoomLearningDao` concrete Android DAO straight into a domain UseCase via its constructor still violates DIP.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! That's Dependency Injection *without* Dependency Inversion because the domain still depends on Room's concrete API.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `main()`, what is the event name recorded in `testSink.recorded` for `scorePercent = 95`?",
                        options = listOf("`lesson_retry_needed`", "`lesson_passed`", "`kt-lesson-184`", "`TELEMETRY`"),
                        correctIndices = setOf(1),
                        explanation = "`95 >= 70` yields `passed = true` -> emits `\"lesson_passed\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `TelemetrySink.emit(eventName, tags)` better than `TelemetrySink.logFirebaseEvent(bundle: Bundle)`?",
                        options = listOf(
                            "Keeps the contract free of Android `Bundle` / Firebase SDK types so KMP & pure JVM tests work effortlessly",
                            "`Bundle` cannot hold strings",
                            "`Map` cannot be iterated",
                            "Firebase requires interfaces",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Domain interfaces must speak domain types (`String`, `Map`), not platform SDK bundles.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In multi-module Gradle Android apps applying DIP, which module dependency direction is correct?",
                        options = listOf(
                            "`:domain` depends on `:data`",
                            "`:data` depends on `:domain` (to implement `:domain`'s repository interfaces)",
                            "`:domain` depends on `:app` UI",
                            "Circular `:data` <-> `:domain`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Low-level `:data` depends inward on stable `:domain` abstractions.",
                    ),
                ),
                previousLessonId = "kt-lesson-183",
                nextLessonId = "kt-lesson-185",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 28,
            title = "Dependency Inversion Principle",
            description = "Invert infrastructure dependencies cleanly so domain policies never depend on SQL, HTTP, or Android SDKs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module29(): CourseModule {
        val modId = "kt-level-08-module-29"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-185",
                moduleId = modId,
                orderIndex = 29,
                title = "Designing Reusable Class Hierarchies",
                shortDescription = "Synthesize Kotlin hierarchy rules: flat shallow trees, `sealed` vs `interface`, protected hooks, and zero-surprise contracts.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Audit class hierarchies for depth bloat (> 2–3 layers) and hidden constructor coupling.",
                    "Apply Kotlin's clean 4-tier hierarchy checklist before writing `: BaseClass`.",
                    "Design reusable, evolution-safe APIs for library or multi-feature teams.",
                ),
                introduction = "Deep 5-level inheritance trees (`Entity -> TrackableEntity -> CacheableEntity -> UserEntity -> PremiumUserEntity`) are notoriously unreadable and rigid. Learn the senior Kotlin engineer's blueprint for clean, shallow, composable hierarchies.",
                theory = """
                    Kotlin Reusable Hierarchy Checklist:
                    1. **Keep Depth Shallow (<= 2–3 levels)**: Flatten cross-cutting concerns (`Trackable`, `Cacheable`) into focused interfaces + `by` delegates instead of stacked base classes!
                    2. **Choose Sealed for Closed Variants, Interface for Open Plugins**: Never force external teams to edit core `sealed` types.
                    3. **Document & Seal Self-Use**: Make base orchestration `final` (`fun execute()`) and expose strictly `protected abstract`/`open` step hooks (`onStep()`).
                    4. **Zero `open` reads in `init`**: Guard construction completely before exposing `this`.
                """,
                definitions = listOf(
                    "Shallow Hierarchy" to "Class design limiting vertical inheritance depth to 1–2 layers while modeling horizontal capabilities via small interfaces and composition.",
                ),
                syntax = """
                    // Flat & Composable:
                    interface RetryPolicy { fun shouldRetry(attempt: Int): Boolean }
                    class SyncJob(private val retry: RetryPolicy)
                """,
                syntaxSymbols = listOf(
                    "SyncJob(retry)" to "Replaces `ExponentialBackoffSyncJob : RetryableSyncJob : BaseJob` with flat composition!",
                ),
                codeTitle = "Flattening a Deep Inheritance Tree into Clean Interfaces & Policies",
                filePath = "src/main/kotlin/level08/ReusableHierarchies.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // Instead of 4 levels of SyncTask inheritance, compose focused policies!
                    fun interface RetryPolicy {
                        fun canRetry(attempt: Int): Boolean
                    }

                    fun interface SerializationStrategy<T> {
                        fun encode(item: T): String
                    }

                    class ReliableDispatcher<T>(
                        private val taskName: String,
                        private val retryPolicy: RetryPolicy,
                        private val serializer: SerializationStrategy<T>,
                    ) {
                        fun run(payload: T, simulatedFailCount: Int): String {
                            var attempt = 0
                            while (attempt < simulatedFailCount) {
                                attempt++
                                if (!retryPolicy.canRetry(attempt)) {
                                    return "[${'$'}taskName] Aborted at attempt #${'$'}attempt"
                                }
                            }
                            return "[${'$'}taskName] Dispatched -> ${'$'}{serializer.encode(payload)}"
                        }
                    }

                    fun main() {
                        val dispatcher = ReliableDispatcher<String>(
                            taskName = "SyncQuiz",
                            retryPolicy = { attempt -> attempt <= 3 },
                            serializer = { msg -> "{\"payload\":\"${'$'}msg\"}" },
                        )
                        println(dispatcher.run("quiz-185-ok", simulatedFailCount = 2))
                        println(dispatcher.run("quiz-185-fail", simulatedFailCount = 5))
                    }
                """,
                lineByLine = listOf(
                    "`RetryPolicy` and `SerializationStrategy` turn what would be `RetryableJsonSyncTask` subclasses into tiny SAM strategies.",
                    "`ReliableDispatcher` stays concrete, `final`, and shallow—requiring zero subclassing to vary retry or format rules!",
                    "`main()` passes concise Kotlin SAM lambdas for both policies seamlessly.",
                ),
                expectedOutput = """
                    [SyncQuiz] Dispatched -> {"payload":"quiz-185-ok"}
                    [SyncQuiz] Aborted at attempt #4
                """,
                androidExample = """
                    // Retrofit `Converter.Factory` & WorkManager `BackoffPolicy`:
                    // Production Android libraries stay shallow using pluggable strategy objects rather than deep `BaseWorker` subclass matrices!
                """,
                realWorldUseCase = "SDK design, background sync engines, HTTP clients, and multi-variant business workflows.",
                commonMistakes = listOf(
                    "Creating `XmlRetrySyncJob`, `JsonRetrySyncJob`, `XmlNoRetrySyncJob`, `JsonNoRetrySyncJob` via inheritance instead of 2 injected strategies!",
                ),
                debuggingGuide = listOf(
                    "Whenever class count grows multiplicatively (`Formats x RetryModes x Loggers`), flatten the hierarchy into composed strategy interfaces immediately.",
                ),
                exerciseTitle = "Flatten Strategy Combination",
                exercisePrompt = "Pass an `ExponentialRetry` or lambda allowing up to 5 attempts into `ReliableDispatcher<Int>` formatting ints as `\"id=<n>\"`.",
                exerciseStarterCode = """
                    // Instantiate ReliableDispatcher<Int> with max 5 retries
                """,
                exerciseHint = "Pass `{ it <= 5 }` and `{ n -> \"id=\$n\" }`.",
                exerciseSolution = """
                    fun buildIntDispatcher() = ReliableDispatcher<Int>(
                        taskName = "IdSync",
                        retryPolicy = { it <= 5 },
                        serializer = { "id=${'$'}it" },
                    )
                """,
                miniProject = null,
                summary = listOf(
                    "Flatten multi-axis subclass combinations (`M x N` classes) into `M + N` composable policy interfaces.",
                    "Keep vertical inheritance shallow (1–2 levels) and concrete classes `final`.",
                ),
                references = listOf("Effective Kotlin: Strategy Pattern over Deep Hierarchies"),
                topics = listOf(
                    "Avoiding Combinatorial Class Explosion" to "Replacing `M x N` subclasses with `M + N` strategies.",
                    "Flat Sam-Lambda Policies" to "Using `fun interface` policies inside `final` orchestrators.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "If you have 3 serialization formats AND 3 retry policies, how many classes are needed with deep inheritance vs Strategy composition?",
                        options = listOf(
                            "Inheritance: ~9 combinations (`3 x 3`); Strategy composition: `3 + 3 = 6` small independent policies + 1 host",
                            "Inheritance uses fewer classes",
                            "Both need 18 classes",
                            "Composition forbids generics",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Composition turns multiplicative subclass explosion into additive, independent strategies.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "For `retryPolicy = { it <= 3 }` and `simulatedFailCount = 5`, at which attempt does `run(...)` abort?",
                        options = listOf("Attempt #3", "Attempt #4", "Attempt #5", "Dispatches normally"),
                        correctIndices = setOf(1),
                        explanation = "Attempts 1, 2, 3 pass `<= 3`; attempt 4 fails `4 <= 3`, returning `\"Aborted at attempt #4\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Using `fun interface` allows callers to supply simple policies as inline lambdas OR full stateful class implementations interchangeably.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! SAM interfaces give both lambda ergonomics and named class flexibility.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is marking `ReliableDispatcher` non-`open` (final) good API design?",
                        options = listOf(
                            "Variation points live cleanly in `retryPolicy` and `serializer`, preventing callers from fragile subclassing",
                            "Kotlin requires generic classes to be final",
                            "`final` disables null safety",
                            "Prevents `main()` calls",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Explicit strategy parameters replace fragile inheritance hooks cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is a healthy maximum inheritance depth for most application domain hierarchies?",
                        options = listOf("1 to 2 levels (`Interface`/`Abstract` -> Concrete leaf)", "5+ levels", "Unlimited", "0 interfaces"),
                        correctIndices = setOf(0),
                        explanation = "Shallow hierarchies keep reasoning, debugging, and refactoring effortless.",
                    ),
                ),
                previousLessonId = "kt-lesson-184",
                nextLessonId = "kt-lesson-186",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 29,
            title = "Designing Reusable Class Hierarchies",
            description = "Flatten deep inheritance trees into shallow, extensible, strategy-driven designs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module30(): CourseModule {
        val modId = "kt-level-08-module-30"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-186",
                moduleId = modId,
                orderIndex = 30,
                title = "Professional OOP Architecture",
                shortDescription = "Build Capstone Project 10: SOLID-Based Application Architecture uniting SRP, OCP, LSP, ISP, DIP, delegation, and sealed states.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Connect all Level 8 mechanisms into one cohesive Clean Architecture mini-application.",
                    "Trace how SRP, OCP, LSP, ISP, DIP, and `by` delegation collaborate end-to-end.",
                    "Verify testability cleanly using swappable fakes.",
                ),
                introduction = "In real production apps, principles never work in isolation. Let's assemble **Project 10: SOLID-Based Application Architecture**—a mini Course Checkout & Certificate Engine integrating every Level 8 concept in cleanly layered Kotlin!",
                theory = """
                    How all 5 SOLID principles align in Capstone Project 10:
                    - **ISP**: Segregated contracts (`EnrollmentStore` vs `ReceiptPublisher` vs `DiscountRule`).
                    - **OCP**: Plug in `PercentageDiscountRule` or `FlatDiscountRule` cleanly without touching `CourseCheckoutUseCase`.
                    - **LSP**: All `DiscountRule` and `ReceiptPublisher` subtypes respect bounds (non-negative discounts, immutable state).
                    - **DIP**: `CourseCheckoutUseCase` depends strictly on domain interfaces—in-memory test adapters plug in seamlessly alongside production decorators (`LoggingEnrollmentStore : EnrollmentStore by inner`).
                    - **SRP**: Pricing policy, storage, publishing, and orchestration remain cleanly separated!
                """,
                definitions = listOf(
                    "SOLID Architecture" to "Layered modular design where high-level use cases orchestrate segregated, interchangeable, Liskov-safe domain contracts.",
                ),
                syntax = """
                    class CourseCheckoutUseCase(
                        private val discounts: List<DiscountRule>, // OCP
                        private val store: EnrollmentStore,        // DIP + ISP
                        private val publisher: ReceiptPublisher,   // DIP + ISP
                    )
                """,
                syntaxSymbols = listOf(
                    "discounts: List<DiscountRule>" to "Extensible list of pricing rules applied cleanly without modifying the UseCase.",
                ),
                codeTitle = "Capstone Project 10: SOLID-Based Application Architecture",
                filePath = "src/main/kotlin/level08/SolidApplicationCapstone.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Complete Capstone combining `DiscountRule` (OCP/LSP), segregated `EnrollmentStore` + `ReceiptPublisher` (ISP/DIP), `AuditedEnrollmentStore` (`by` delegation), and `CourseCheckoutUseCase` (SRP).",
                sourceCode = """
                    package level08

                    // 1. ISP + DIP Contracts (High-level Domain owned):
                    interface DiscountRule {
                        val ruleName: String
                        fun discountCentsFor(baseCents: Long, studentTier: String): Long
                    }

                    interface EnrollmentStore {
                        fun saveEnrollment(studentId: String, courseCode: String, paidCents: Long)
                        fun hasEnrolled(studentId: String, courseCode: String): Boolean
                    }

                    interface ReceiptPublisher {
                        fun publish(receiptLine: String)
                    }

                    // 2. OCP + LSP Implementations:
                    class ProTierPercentDiscount(private val percent: Int) : DiscountRule {
                        init { require(percent in 0..50) }
                        override val ruleName = "Pro${'$'}percent%"
                        override fun discountCentsFor(baseCents: Long, studentTier: String): Long =
                            if (studentTier == "PRO") (baseCents * percent) / 100L else 0L
                    }

                    class LoyaltyFlatDiscount(private val offCents: Long) : DiscountRule {
                        init { require(offCents >= 0L) }
                        override val ruleName = "Loyalty-${'$'}offCents"
                        override fun discountCentsFor(baseCents: Long, studentTier: String): Long =
                            offCents.coerceAtMost(baseCents)
                    }

                    // 3. Infrastructure + `by` Delegation Decorator:
                    class InMemoryEnrollmentStore : EnrollmentStore {
                        private val records = linkedMapOf<Pair<String, String>, Long>()
                        override fun saveEnrollment(studentId: String, courseCode: String, paidCents: Long) {
                            records[studentId to courseCode] = paidCents
                        }
                        override fun hasEnrolled(studentId: String, courseCode: String): Boolean =
                            (studentId to courseCode) in records
                    }

                    class AuditedEnrollmentStore(
                        private val delegate: EnrollmentStore,
                    ) : EnrollmentStore by delegate {
                        val auditEvents = mutableListOf<String>()
                        override fun saveEnrollment(studentId: String, courseCode: String, paidCents: Long) {
                            auditEvents += "SAVE:${'$'}studentId:${'$'}courseCode=${'$'}paidCents"
                            delegate.saveEnrollment(studentId, courseCode, paidCents)
                        }
                    }

                    class ConsoleReceiptPublisher : ReceiptPublisher {
                        override fun publish(receiptLine: String) = println(receiptLine)
                    }

                    // 4. Sealed Outcome + Single-Responsibility UseCase:
                    sealed interface CheckoutOutcome {
                        data class Enrolled(val finalCents: Long) : CheckoutOutcome
                        data object AlreadyEnrolled : CheckoutOutcome
                    }

                    class CourseCheckoutUseCase(
                        private val discountRules: List<DiscountRule>,
                        private val store: EnrollmentStore,
                        private val publisher: ReceiptPublisher,
                    ) {
                        fun enroll(studentId: String, courseCode: String, listPriceCents: Long, tier: String): CheckoutOutcome {
                            if (store.hasEnrolled(studentId, courseCode)) return CheckoutOutcome.AlreadyEnrolled
                            val bestDiscount = discountRules.maxOfOrNull { it.discountCentsFor(listPriceCents, tier) } ?: 0L
                            val finalCents = (listPriceCents - bestDiscount).coerceAtLeast(0L)
                            store.saveEnrollment(studentId, courseCode, finalCents)
                            publisher.publish("ENROLLED ${'$'}studentId -> ${'$'}courseCode for ${'$'}finalCents c (saved ${'$'}bestDiscount c)")
                            return CheckoutOutcome.Enrolled(finalCents)
                        }
                    }

                    fun main() {
                        val store = AuditedEnrollmentStore(InMemoryEnrollmentStore())
                        val useCase = CourseCheckoutUseCase(
                            discountRules = listOf(ProTierPercentDiscount(20), LoyaltyFlatDiscount(1500L)),
                            store = store,
                            publisher = ConsoleReceiptPublisher(),
                        )
                        println(useCase.enroll("STU-10", "KT-LVL8", 10_000L, "PRO"))
                        println(useCase.enroll("STU-10", "KT-LVL8", 10_000L, "PRO"))
                        println("Audit log = ${'$'}{store.auditEvents}")
                    }
                """,
                lineByLine = listOf(
                    "`DiscountRule`, `EnrollmentStore`, and `ReceiptPublisher` segregate responsibilities cleanly behind domain-owned interfaces.",
                    "`AuditedEnrollmentStore` wraps `InMemoryEnrollmentStore` via `by delegate` without touching `CourseCheckoutUseCase`.",
                    "`CourseCheckoutUseCase` computes the best discount dynamically via `discountRules`, guards duplicate enrollments, persists, publishes, and returns exhaustive `CheckoutOutcome`.",
                ),
                expectedOutput = """
                    ENROLLED STU-10 -> KT-LVL8 for 8000 c (saved 2000 c)
                    Enrolled(finalCents=8000)
                    AlreadyEnrolled
                    Audit log = [SAVE:STU-10:KT-LVL8=8000]
                """,
                androidExample = """
                    // This exact pattern scales directly to Android Clean Architecture apps with Hilt/Koin, Room repositories, ViewModels, and Jetpack Compose UI!
                """,
                realWorldUseCase = "Production multi-module Kotlin/Android applications designed for longevity and unit testability.",
                commonMistakes = listOf(
                    "Bypassing interfaces with static global singletons inside `CourseCheckoutUseCase`—collapsing DIP and test isolation.",
                ),
                debuggingGuide = listOf(
                    "Next Level: Level 9 dives deep into Kotlin Collections, Sequences, Big-O complexity, Trees, Graphs, Searching, and Sorting Algorithms!",
                ),
                exerciseTitle = "Add a New StudentDiscountRule via OCP",
                exercisePrompt = "Add `class CampusPromoDiscount : DiscountRule` giving `3000L` off when `studentTier == \"CAMPUS\"` without editing `CourseCheckoutUseCase`.",
                exerciseStarterCode = """
                    // Implement CampusPromoDiscount : DiscountRule
                """,
                exerciseHint = "Return `if (studentTier == \"CAMPUS\") 3000L.coerceAtMost(baseCents) else 0L`.",
                exerciseSolution = """
                    class CampusPromoDiscount : DiscountRule {
                        override val ruleName = "CampusPromo"
                        override fun discountCentsFor(baseCents: Long, studentTier: String): Long =
                            if (studentTier == "CAMPUS") 3000L.coerceAtMost(baseCents) else 0L
                    }
                """,
                miniProject = "Capstone Project 10 (`CourseCheckoutUseCase` + `DiscountRule` + `AuditedEnrollmentStore` + `ReceiptPublisher` + `CheckoutOutcome`): Unifies all 5 SOLID principles, sealed states, and interface delegation.",
                summary = listOf(
                    "SOLID + Composition + Delegation + Sealed Types work together cleanly in modern Kotlin architecture.",
                    "Next Level: Level 9 masters Collections, Data Structures, Algorithms, and Complexity Analysis!",
                ),
                references = listOf("Clean Architecture — Robert C. Martin", "Guide to Android App Architecture"),
                topics = listOf(
                    "End-to-End SOLID Synthesis" to "Integrating SRP, OCP, LSP, ISP, and DIP seamlessly.",
                    "Testing Layered Domain UseCases" to "Verifying checkout rules offline in milliseconds.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `main()`, why did the 2nd call `useCase.enroll(\"STU-10\", \"KT-LVL8\", ...)` return `AlreadyEnrolled`?",
                        options = listOf(
                            "`store.hasEnrolled(...)` returned `true` via `AuditedEnrollmentStore` delegation to `InMemoryEnrollmentStore`",
                            "Discount exceeded price",
                            "`ConsoleReceiptPublisher` rejected it",
                            "Bug in `by` delegation",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Delegation forwards `hasEnrolled` directly to `InMemoryEnrollmentStore`, preventing duplicate enrollment!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which discount is selected when `listPriceCents = 10_000L`, `tier = \"PRO\"`, `ProTierPercentDiscount(20)`, and `LoyaltyFlatDiscount(1500L)`?",
                        options = listOf(
                            "1500c",
                            "2000c (`maxOfOrNull` picks 20% = 2000c > 1500c)",
                            "3500c",
                            "0c",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`maxOfOrNull` chooses the maximum between `2000L` and `1500L` -> `2000L`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `AuditedEnrollmentStore` had to manually implement `hasEnrolled(...)` even though it only wanted to log `saveEnrollment(...)`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `: EnrollmentStore by delegate` auto-forwarded `hasEnrolled` with zero boilerplate.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all SOLID principles clearly visible in `CourseCheckoutUseCase`:",
                        options = listOf(
                            "SRP: Pricing rules, persistence, publishing, and orchestration are cleanly separated",
                            "OCP: New `DiscountRule`s plug in with zero edits to the UseCase",
                            "ISP: Small focused `EnrollmentStore` and `ReceiptPublisher` contracts",
                            "DIP: UseCase depends on domain interfaces, not concrete database classes",
                        ),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All SOLID principles reinforce each other throughout this architecture.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `LoyaltyFlatDiscount` write `offCents.coerceAtMost(baseCents)`?",
                        options = listOf(
                            "Honors LSP/domain invariants so discount never exceeds item base price cleanly",
                            "Converts `Long` to `Int`",
                            "Bypasses `init`",
                            "Avoids `sealed interface`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Discount rules always honor clean non-negative bounded returns.",
                    ),
                ),
                previousLessonId = "kt-lesson-185",
                nextLessonId = "kt-lesson-187",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 30,
            title = "Professional OOP Architecture",
            description = "Unify SRP, OCP, LSP, ISP, DIP, delegation, and sealed outcomes in the SOLID Architecture Capstone.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
