package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level8ContentPart1 {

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
        val modId = "kt-level-08-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-157",
                moduleId = modId,
                orderIndex = 1,
                title = "Inheritance Fundamentals Review",
                shortDescription = "Evaluate when inheritance creates clean `is-a` specialization versus when the Fragile Base Class problem turns hierarchies brittle.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Distinguish true behavioral `is-a` substitutability from superficial code reuse.",
                    "Explain the Fragile Base Class problem when base implementations evolve.",
                    "Document explicit extension contracts before marking classes `open`.",
                ),
                introduction = "Level 6 introduced `: BaseClass` syntax. In Level 8, we think like system architects: inheritance creates the strongest compile-time coupling in OOP, so every hierarchy must pass strict behavioral contracts.",
                theory = """
                    Why Effective Kotlin / Effective Java warn against casual inheritance:
                    - **Fragile Base Class Problem**: When subclass `B` overrides method `m2()`, and base class `A` internally switches `m1()` to call `m2()` (or stops calling `m2()`), subclass `B` breaks unexpectedly even though `A` only refactored internal methods!
                    - True inheritance models a genuine behavioral **`is-a`** subtype where every subclass satisfies ALL assumptions callers make on the supertype.
                    - Therefore, Kotlin keeps classes and methods **`final` by default**, forcing explicit architectural intent.
                """,
                definitions = listOf(
                    "Fragile Base Class Problem" to "Vulnerability where seemingly harmless internal edits inside a base class break assumptions inside subclasses.",
                    "Behavioral Subtyping" to "Guarantee that any subtype can step in cleanly wherever callers rely on the base contract.",
                ),
                syntax = """
                    // Base class explicitly designed & documented for extension:
                    abstract class TelemetryEvent(val source: String) {
                        abstract fun serialize(): String
                    }
                """,
                syntaxSymbols = listOf(
                    "abstract class" to "Explicitly models shared base structure meant for specialized subtypes.",
                ),
                codeTitle = "Spotting Fragile Self-Use vs Clean Hook Design",
                filePath = "src/main/kotlin/level08/InheritanceReview.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // Bad pattern demonstrated safely: subclass assumes add() calls addAll() or vice-versa.
                    // Good pattern: separate fixed public orchestration from explicit protected hooks!
                    abstract class AuditRecorder {
                        private var recordedCount = 0

                        fun recordBatch(entries: List<String>) {
                            entries.forEach { entry ->
                                val formatted = formatEntry(entry) // Explicit overridable hook
                                if (formatted.isNotBlank()) {
                                    recordedCount++
                                    println("Saved #${'$'}recordedCount -> ${'$'}formatted")
                                }
                            }
                        }

                        protected abstract fun formatEntry(raw: String): String
                        fun count(): Int = recordedCount
                    }

                    class UppercaseAuditRecorder : AuditRecorder() {
                        override fun formatEntry(raw: String): String = raw.trim().uppercase()
                    }

                    fun main() {
                        val recorder = UppercaseAuditRecorder()
                        recorder.recordBatch(listOf(" login ", "", "checkout"))
                        println("Total persisted: ${'$'}{recorder.count()}")
                    }
                """,
                lineByLine = listOf(
                    "`recordBatch` is `final` (not `open`), protecting `recordedCount` invariant from inconsistent subclass overrides.",
                    "`protected abstract fun formatEntry` defines the exact safe customization hook subclasses own.",
                    "`UppercaseAuditRecorder` supplies formatting logic cleanly without touching counter bookkeeping.",
                ),
                expectedOutput = """
                    Saved #1 -> LOGIN
                    Saved #2 -> CHECKOUT
                    Total persisted: 2
                """,
                androidExample = """
                    // Android Jetpack / Adapter Pattern:
                    // `ListAdapter` keeps `submitList()` & `AsyncListDiffer` synchronization final/internal while exposing clean `onCreateViewHolder` / `onBindViewHolder` hooks!
                """,
                realWorldUseCase = "Designing SDK base classes, Android adapters, and multi-team framework extension hooks.",
                commonMistakes = listOf(
                    "Subclassing purely to inherit a couple of utility methods when composition (`private val helper = ...`) suffices.",
                ),
                debuggingGuide = listOf(
                    "Whenever a subclass override breaks base-class counters or caches, isolate non-overridable orchestration into a `final` template method.",
                ),
                exerciseTitle = "Isolate Safe Subclass Hook",
                exercisePrompt = "Keep `fun process(items: List<Int>): Int` final in `abstract class BatchProcessor` and expose `protected abstract fun transform(value: Int): Int`.",
                exerciseStarterCode = """
                    abstract class BatchProcessor {
                        // Add final process(items) and protected abstract transform(value)
                    }
                """,
                exerciseHint = "Sum `transform(item)` across `items` inside final `process(items)`.",
                exerciseSolution = """
                    abstract class BatchProcessor {
                        fun process(items: List<Int>): Int = items.sumOf { transform(it) }
                        protected abstract fun transform(value: Int): Int
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Design base classes deliberately with explicit extension hooks instead of exposing raw mutable internals.",
                    "Separate non-overridable invariants (`final`) from controlled customization points.",
                ),
                references = listOf("Effective Kotlin: Item 36 — Prefer Composition over Inheritance"),
                topics = listOf(
                    "Fragile Base Class Problem" to "How hidden internal self-calls break naive subclasses.",
                    "Explicit Extension Hooks" to "Keeping invariants `final` while abstracting targeted steps.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What causes the Fragile Base Class problem?",
                        options = listOf(
                            "Marking classes `final` by default",
                            "Internal implementation changes in a superclass silently breaking subclass overrides coupled to old self-call patterns",
                            "Using `interface` contracts",
                            "Using `val` instead of `var`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Inheritance exposes base internals to overrides unless designed with strict extension hooks.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `AuditRecorder`, subclasses can override `recordBatch()` to skip incrementing `recordedCount`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `recordBatch` is implicitly `final` in Kotlin, preserving the counter invariant.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `recorder.count()` return for `listOf(\" login \", \"\", \"checkout\")`?",
                        options = listOf("3", "2", "1", "0"),
                        correctIndices = setOf(1),
                        explanation = "The empty string `\"\"` yields `isNotBlank() == false`, so only 2 entries save.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `formatEntry` marked `protected` instead of `public`?",
                        options = listOf(
                            "Outside callers use `recordBatch()`; `formatEntry` is an internal hook strictly for subclasses",
                            "`protected` runs faster on Android",
                            "`abstract` requires `protected`",
                            "To hide it from subclasses too",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Hiding helper hooks with `protected` keeps the public API minimal and unambiguous.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When should you reject inheritance in favor of composition?",
                        options = listOf(
                            "When Class B only wants to reuse helper methods of Class A without genuinely being an A",
                            "When modeling UI states",
                            "When implementing an interface",
                            "Never",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Inheritance requires true behavioral `is-a` compatibility, not convenient utility borrowing.",
                    ),
                ),
                previousLessonId = "kt-lesson-156",
                nextLessonId = "kt-lesson-158",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 1,
            title = "Inheritance Fundamentals Review",
            description = "Evaluate inheritance coupling, the Fragile Base Class problem, and explicit hook design.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-08-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-158",
                moduleId = modId,
                orderIndex = 2,
                title = "Open Classes and Methods",
                shortDescription = "Design explicit opt-in inheritance with `open class` and `open fun`, and build Project 1: Vehicle Management Hierarchy.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Design concrete `open class` base types safely when instantiating base instances directly still makes sense.",
                    "Distinguish `open` methods from `final` helper methods inside the same class.",
                    "Build Project 1: Vehicle Management Hierarchy.",
                ),
                introduction = "Kotlin rejects Java's 'everything inheritable unless marked final' default. By forcing you to type `open` explicitly on every inheritable class and every overridable member, Kotlin turns inheritance into a conscious API promise.",
                theory = """
                    `open` design decisions:
                    - Use `open class` (instead of `abstract class`) ONLY when creating an instance of the base class itself is meaningful; otherwise prefer `abstract class` or `interface`!
                    - Only mark specific methods `open` if they are intentionally documented for overriding—leaving core helpers `final`.
                    - Every `open` method becomes part of your long-term binary & behavioral contract with subclasses.
                """,
                definitions = listOf(
                    "`open` Modifier" to "Explicit opt-in keyword allowing a Kotlin class to be subclassed or a member to be overridden.",
                ),
                syntax = """
                    open class Vehicle(val vin: String, val maxKmh: Int) {
                        open fun propulsionSummary(): String = "Standard engine (max ${'$'}maxKmh km/h)"
                        fun identityTag(): String = "VIN-${'$'}vin" // final!
                    }
                """,
                syntaxSymbols = listOf(
                    "open class" to "Permits inheritance from this class.",
                    "open fun" to "Permits subclasses to supply specialized overrides.",
                ),
                codeTitle = "Practical Project 1: Vehicle Management Hierarchy",
                filePath = "src/main/kotlin/level08/VehicleManagementHierarchy.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 1 models base `FleetVehicle` (`open`), specialized `ElectricSedan` and `CargoTruck`, and fleet dispatch range calculations.",
                sourceCode = """
                    package level08

                    open class FleetVehicle(
                        val registrationNo: String,
                        val modelName: String,
                        protected var odometerKm: Int = 0,
                    ) {
                        open val maintenanceIntervalKm: Int = 10_000

                        open fun energyCostPer100KmCents(): Int = 950

                        open fun recordTrip(distanceKm: Int): String {
                            require(distanceKm > 0) { "Distance must be positive" }
                            odometerKm += distanceKm
                            return "[${'$'}registrationNo] +${'$'}distanceKm km (total=${'$'}odometerKm km)"
                        }

                        fun needsService(): Boolean = odometerKm >= maintenanceIntervalKm
                    }

                    class ElectricSedan(
                        regNo: String,
                        model: String,
                        private val batteryKwh: Int,
                    ) : FleetVehicle(regNo, model) {
                        override val maintenanceIntervalKm: Int = 25_000

                        override fun energyCostPer100KmCents(): Int = 280

                        override fun recordTrip(distanceKm: Int): String {
                            val baseLog = super.recordTrip(distanceKm)
                            return "${'$'}baseLog • EV(${'$'}batteryKwh kWh)"
                        }
                    }

                    class CargoTruck(
                        regNo: String,
                        model: String,
                        private val maxPayloadTons: Double,
                    ) : FleetVehicle(regNo, model) {
                        override fun energyCostPer100KmCents(): Int = 1850

                        fun loadNotice(): String = "${'$'}modelName rated up to ${'$'}maxPayloadTons tons"
                    }

                    fun main() {
                        val fleet: List<FleetVehicle> = listOf(
                            ElectricSedan("EV-901", "Atto Urban", 64),
                            CargoTruck("TR-404", "Titan Hauler", 12.5),
                        )
                        fleet.forEach { v ->
                            println(v.recordTrip(320))
                            println("  100km cost=${'$'}{v.energyCostPer100KmCents()}c | needsService=${'$'}{v.needsService()}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "`FleetVehicle` is `open` with targeted `open` customization points (`maintenanceIntervalKm`, `energyCostPer100KmCents`, `recordTrip`) while keeping `needsService()` `final`.",
                    "`ElectricSedan` customizes maintenance intervals and EV cost, delegating trip odometer math back to `super.recordTrip(...)`.",
                    "`CargoTruck` adds heavy payload capability without breaking base fleet dispatch contracts.",
                ),
                expectedOutput = """
                    [EV-901] +320 km (total=320 km) • EV(64 kWh)
                      100km cost=280c | needsService=false
                    [TR-404] +320 km (total=320 km)
                      100km cost=1850c | needsService=false
                """,
                androidExample = """
                    // Android Testing / DI Note:
                    // Prefer extracting an `interface` for repositories (`AcademyRepository`) rather than marking concrete classes `open` solely for mocking!
                """,
                realWorldUseCase = "Logistics fleet trackers, domain hierarchies with specialized operational profiles, and extensible middleware classes.",
                commonMistakes = listOf(
                    "Slapping `open` on every class blindly (defeating Kotlin's safety and breaking mocking best practices—use interfaces for tests!).",
                ),
                debuggingGuide = listOf(
                    "Whenever a subclass forgets to update `odometerKm`, notice how calling `super.recordTrip(distanceKm)` inside `ElectricSedan` keeps state updates centralized.",
                ),
                exerciseTitle = "Add HybridVehicle Subclass",
                exercisePrompt = "Create `class HybridCar(regNo: String, model: String) : FleetVehicle(regNo, model)` overriding `energyCostPer100KmCents()` to return `520`.",
                exerciseStarterCode = """
                    // Extend FleetVehicle with HybridCar returning 520c per 100km
                """,
                exerciseHint = "Pass `(regNo, model)` to `FleetVehicle` and `override fun energyCostPer100KmCents() = 520`.",
                exerciseSolution = """
                    class HybridCar(regNo: String, model: String) : FleetVehicle(regNo, model) {
                        override fun energyCostPer100KmCents(): Int = 520
                    }
                """,
                miniProject = "Project 1 (`FleetVehicle` -> `ElectricSedan` & `CargoTruck`): Demonstrates selective `open` contracts paired with `final` invariants (`needsService()`).",
                summary = listOf(
                    "`open` must be explicitly opted into for classes, methods, and properties.",
                    "Leave invariant-critical helpers `final` even on `open` classes.",
                ),
                references = listOf("Kotlin Docs: Inheritance & Open Keyword"),
                topics = listOf(
                    "Selective `open` Contracts" to "Exposing intentional overrides while protecting core state.",
                    "Delegating via `super`" to "Extending superclass behavior without duplicating state updates.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In Kotlin, if a class omits `open`, `abstract`, and `sealed`, can another class inherit from it?",
                        options = listOf("Yes in same package", "No — Kotlin classes are `final` by default", "Yes in same file", "Yes for `data class`"),
                        correctIndices = setOf(1),
                        explanation = "Classes without `open`/`abstract`/`sealed` are `final` and cannot be subclassed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `FleetVehicle`, why does `ElectricSedan` NOT get to override `needsService()`?",
                        options = listOf(
                            "`needsService()` is not marked `open`, so it remains `final`",
                            "Functions returning `Boolean` cannot be overridden",
                            "Private methods can't be overridden",
                            "Syntax restriction",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Every member on an `open class` is STILL `final` unless explicitly marked `open`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Inside `ElectricSedan.recordTrip()`, forgetting `super.recordTrip(distanceKm)` skips incrementing `odometerKm`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Overriding completely replaces the superclass implementation unless `super.` is called.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is extracting an `interface` better than marking concrete classes `open` just to fake them in unit tests?",
                        options = listOf(
                            "Interfaces decouple test doubles cleanly without inheriting implementation dependencies or constructor state",
                            "Interfaces execute faster at runtime",
                            "Kotlin forbids mocking `open` classes",
                            "Interfaces skip generics",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Interfaces allow lightweight `FakeRepository` doubles cleanly without base-class coupling.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What fails in `class Car : FleetVehicle(\"1\", \"A\") { fun energyCostPer100KmCents() = 100 }`?",
                        options = listOf(
                            "Missing `override` modifier on `energyCostPer100KmCents()`",
                            "`FleetVehicle` needs `interface`",
                            "Return type `Int` missing",
                            "`Car` must be `open`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Kotlin strictly requires the `override` modifier whenever overriding an inherited open member.",
                    ),
                ),
                previousLessonId = "kt-lesson-157",
                nextLessonId = "kt-lesson-159",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 2,
            title = "Open Classes and Methods",
            description = "Design explicit open extension hooks and build the Vehicle Management Hierarchy.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-08-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-159",
                moduleId = modId,
                orderIndex = 3,
                title = "Final Classes and Members",
                shortDescription = "Lock down intermediate overrides with `final override fun` so deeper subclasses cannot alter verified intermediate behavior.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Understand why an `override` member stays `open` by default for further subclasses.",
                    "Stop downstream overriding explicitly with `final override`.",
                    "Design safe closed leaves at the bottom of extensible hierarchies.",
                ),
                introduction = "Surprise subtlety: even though Kotlin makes new declarations `final` by default, any member marked **`override`** is automatically **`open`** for grandchildren! Unless you lock it down with `final override`.",
                theory = """
                    Closing overrides down the hierarchy:
                    - `open class A { open fun run() {} }`
                    - `open class B : A() { override fun run() {} }` -> **`B.run()` IS STILL `open`!** Class `C : B()` can override `run()` again!
                    - Write **`final override fun run()`** inside `B` to stop `C` from altering `B`'s contract.
                    - Notice also that omitting `open` on `class B` automatically prevents creating `C : B()` altogether.
                """,
                definitions = listOf(
                    "`final override`" to "Combination sealing an overridden member so no deeper subclass can override it further.",
                ),
                syntax = """
                    open class BaseProcessor { open fun validate() = true }
                    open class StrictProcessor : BaseProcessor() {
                        final override fun validate(): Boolean = verifyChecksum()
                        protected open fun verifyChecksum(): Boolean = true
                    }
                """,
                syntaxSymbols = listOf(
                    "final override" to "Locks down `validate()` at `StrictProcessor` while allowing subclasses to customize `verifyChecksum()`.",
                ),
                codeTitle = "Locking Verified Validation Hooks with final override",
                filePath = "src/main/kotlin/level08/FinalOverrides.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    abstract class RequestHandler {
                        abstract fun authorize(token: String): Boolean
                    }

                    open class SignedTokenHandler(private val expectedPrefix: String) : RequestHandler() {
                        // Sealed here: subclasses cannot bypass signature prefix verification!
                        final override fun authorize(token: String): Boolean {
                            if (!token.startsWith(expectedPrefix)) return false
                            return verifyRoleClaims(token)
                        }

                        protected open fun verifyRoleClaims(token: String): Boolean = token.length > expectedPrefix.length
                    }

                    class AdminTokenHandler : SignedTokenHandler("SIG_") {
                        override fun verifyRoleClaims(token: String): Boolean = token.contains("ADMIN")
                        // Attempting `override fun authorize(...)` here would cause a COMPILE ERROR!
                    }

                    fun main() {
                        val adminHandler: RequestHandler = AdminTokenHandler()
                        println("Valid admin? ${'$'}{adminHandler.authorize("SIG_USER_ADMIN")}")
                        println("Spoofed admin? ${'$'}{adminHandler.authorize("FAKE_ADMIN")}")
                    }
                """,
                lineByLine = listOf(
                    "`SignedTokenHandler` seals `authorize()` with `final override` so no subclass can drop the `SIG_` signature check.",
                    "Instead, it offers a smaller `protected open fun verifyRoleClaims(...)` extension hook.",
                    "`AdminTokenHandler` safely refines role validation without weakening prefix security.",
                ),
                expectedOutput = """
                    Valid admin? true
                    Spoofed admin? false
                """,
                androidExample = """
                    // Android BaseActivity Pattern:
                    // Seal `final override fun onCreate(...)` in a verified framework base class and expose `protected abstract fun onContentReady(...)`!
                """,
                realWorldUseCase = "Security pipelines, authentication base handlers, and Android base classes enforcing compliance checks.",
                commonMistakes = listOf(
                    "Forgetting that `override` stays `open` inside `open` middle classes—letting downstream subclasses accidentally skip security checks!",
                ),
                debuggingGuide = listOf(
                    "Audit every `open class` hierarchy layer: attach `final override` to any contract that must stay invariant downstream.",
                ),
                exerciseTitle = "Lock Intermediate Override",
                exercisePrompt = "In `open class SecureGate : Gate()`, lock `authorize()` with `final override` so `VaultGate` cannot override it again.",
                exerciseStarterCode = """
                    open class Gate { open fun authorize() = false }
                    open class SecureGate : Gate() {
                        // Lock authorize() using final override
                    }
                """,
                exerciseHint = "Write `final override fun authorize(): Boolean = true`.",
                exerciseSolution = """
                    open class Gate { open fun authorize() = false }
                    open class SecureGate : Gate() {
                        final override fun authorize(): Boolean = true
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "An `override` member in an `open class` remains `open` to deeper subclasses unless marked `final override`.",
                    "Use `final override` + narrower `protected open` hooks to prevent security bypasses.",
                ),
                references = listOf("Kotlin Docs: Inheritance — Overriding Rules"),
                topics = listOf(
                    "Default Openness of Overrides" to "Why intermediate `override` declarations stay extensible.",
                    "Sealing with `final override`" to "Guaranteeing security and invariant checks cannot be undone by subclasses.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `open class Child : Parent()`, an `override fun work()` without `final` can still be overridden by `class GrandChild : Child()`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! A member marked `override` remains open unless sealed with `final override`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you prevent subclasses of `open class Child` from overriding `override fun authorize()`?",
                        options = listOf(
                            "Mark it `private override fun`",
                            "Mark it `final override fun`",
                            "Omit `override`",
                            "Use `sealed fun`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`final override` seals that method against any further overriding.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `AdminTokenHandler().authorize(\"FAKE_ADMIN\")` return?",
                        options = listOf("true", "false", "Throws SecurityException", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`final override fun authorize` rejects anything missing prefix `\"SIG_\"` immediately.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is `AdminTokenHandler` NOT allowed to declare `override fun authorize(...)`?",
                        options = listOf(
                            "`SignedTokenHandler` sealed `authorize` with `final override`",
                            "`authorize` returns `Boolean`",
                            "`AdminTokenHandler` isn't `open`",
                            "`RequestHandler` is `abstract`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`final override` stops downstream overrides completely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why keep concrete leaf classes non-`open` (final by default)?",
                        options = listOf(
                            "Prevents unintended subclassing and signals the hierarchy stops cleanly at concrete implementations",
                            "Allows smart casts to `Nothing`",
                            "Enables multiple inheritance",
                            "Reduces string allocation",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Closing concrete leaves prevents fragile accidental subclassing.",
                    ),
                ),
                previousLessonId = "kt-lesson-158",
                nextLessonId = "kt-lesson-160",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 3,
            title = "Final Classes and Members",
            description = "Lock down intermediate overrides using final override to preserve subclass security and invariants.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-08-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-160",
                moduleId = modId,
                orderIndex = 4,
                title = "Abstract Classes Advanced",
                shortDescription = "Design skeletal Template Method architectures sharing protected state & lifecycle steps, and build Project 5: Media Player Architecture.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Implement the Template Method pattern inside an `abstract class`.",
                    "Use `protected constructor` / encapsulated state cleanly in abstract base models.",
                    "Build Project 5: Media Player Architecture (`AudioPlayer`, `VideoPlayer`, `StreamingPlayer`).",
                ),
                introduction = "When multiple components follow the exact same multi-step lifecycle—validate source -> prepare decoder -> start playback -> release—an `abstract class` enforces that shared skeleton once while letting subclasses customize individual steps.",
                theory = """
                    Template Method architecture with `abstract class`:
                    - Put invariant workflow orchestration (`playTrack()`, `stop()`) in `final` concrete methods.
                    - Put state checks (`PlaybackState`, buffer metrics) in private/protected properties inside the abstract base.
                    - Expose `protected abstract` step hooks (`onPrepareSource`, `onRenderFrame`) for concrete players to specialize!
                    - Also remember: an `abstract class` can implement part of an `interface` and defer remaining members to subclasses.
                """,
                definitions = listOf(
                    "Template Method Pattern" to "Behavioral pattern defining a fixed algorithm skeleton in a base class while deferring concrete steps to subclasses.",
                ),
                syntax = """
                    abstract class PipelineTask {
                        fun run() { // Final template!
                            onValidate()
                            onExecute()
                        }
                        protected open fun onValidate() {}
                        protected abstract fun onExecute()
                    }
                """,
                syntaxSymbols = listOf(
                    "protected abstract fun" to "Mandatory subclass step hidden from external public callers.",
                ),
                codeTitle = "Practical Project 5: Media Player Architecture",
                filePath = "src/main/kotlin/level08/MediaPlayerArchitecture.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 5 models `BaseMediaPlayer` (`abstract class` enforcing state machine + lifecycle template) extended by `LocalAudioPlayer` and `AdaptiveVideoPlayer`.",
                sourceCode = """
                    package level08

                    enum class PlaybackState { IDLE, PREPARED, PLAYING, STOPPED }

                    abstract class BaseMediaPlayer(val mediaTitle: String) {
                        var state: PlaybackState = PlaybackState.IDLE
                            private set

                        // Final Template Method: guarantees valid lifecycle transitions!
                        fun startPlayback(sourceUri: String): String {
                            require(sourceUri.isNotBlank()) { "Media URI missing" }
                            val prepLog = onPrepareDecoder(sourceUri)
                            state = PlaybackState.PREPARED
                            val playLog = onStartOutput()
                            state = PlaybackState.PLAYING
                            return "${'$'}prepLog -> ${'$'}playLog [state=${'$'}state]"
                        }

                        fun stopPlayback() {
                            onReleaseResources()
                            state = PlaybackState.STOPPED
                        }

                        protected abstract fun onPrepareDecoder(uri: String): String
                        protected abstract fun onStartOutput(): String
                        protected open fun onReleaseResources() = println("Released base handles for ${'$'}mediaTitle")
                    }

                    class LocalAudioPlayer(title: String, private val bitrateKbps: Int) : BaseMediaPlayer(title) {
                        override fun onPrepareDecoder(uri: String) = "AudioDecoder(AAC ${'$'}bitrateKbps kbps) loaded ${'$'}uri"
                        override fun onStartOutput() = "Playing '${'$'}mediaTitle' via AudioTrack"
                    }

                    class AdaptiveVideoPlayer(title: String, private val resolution: String) : BaseMediaPlayer(title) {
                        override fun onPrepareDecoder(uri: String) = "VideoDecoder(${'$'}resolution HLS) buffered ${'$'}uri"
                        override fun onStartOutput() = "Rendering '${'$'}mediaTitle' (${'$'}resolution) via Surface"
                        override fun onReleaseResources() {
                            println("Detached video Surface")
                            super.onReleaseResources()
                        }
                    }

                    fun main() {
                        val players: List<BaseMediaPlayer> = listOf(
                            LocalAudioPlayer("Kotlin Podcast #8", 256),
                            AdaptiveVideoPlayer("OOP Architecture Talk", "1080p"),
                        )
                        players.forEach { player ->
                            println(player.startPlayback("https://cdn.codemaster.dev/${'$'}{player.mediaTitle.replace(" ", "_")}"))
                            player.stopPlayback()
                        }
                    }
                """,
                lineByLine = listOf(
                    "`BaseMediaPlayer` locks down `state` transitions inside final `startPlayback()` and `stopPlayback()`.",
                    "`onPrepareDecoder` and `onStartOutput` are `protected abstract`, forcing every player subclass to provide its decoder pipeline.",
                    "`AdaptiveVideoPlayer` overrides optional hook `onReleaseResources()` and chains back via `super.onReleaseResources()`.",
                ),
                expectedOutput = """
                    AudioDecoder(AAC 256 kbps) loaded https://cdn.codemaster.dev/Kotlin_Podcast_#8 -> Playing 'Kotlin Podcast #8' via AudioTrack [state=PLAYING]
                    Released base handles for Kotlin Podcast #8
                    VideoDecoder(1080p HLS) buffered https://cdn.codemaster.dev/OOP_Architecture_Talk -> Rendering 'OOP Architecture Talk' (1080p) via Surface [state=PLAYING]
                    Detached video Surface
                    Released base handles for OOP Architecture Talk
                """,
                androidExample = """
                    // Mirrors Android `BaseRenderer` in Media3 / ExoPlayer and `AsyncTask` / `Worker` lifecycle hooks (`doWork()`)!
                """,
                realWorldUseCase = "Media players, export pipelines, Android custom workers, and multi-step payment workflows.",
                commonMistakes = listOf(
                    "Trying to instantiate an `abstract class` directly (`BaseMediaPlayer(\"x\")` fails).",
                    "Making the template orchestration method (`startPlayback`) `open`, allowing subclasses to corrupt `PlaybackState`.",
                ),
                debuggingGuide = listOf(
                    "Keep state transitions inside the `abstract class`'s `final` template method so subclasses can never skip cleanup or leave invalid states.",
                ),
                exerciseTitle = "Add StreamBufferPlayer Hook",
                exercisePrompt = "Extend `BaseMediaPlayer` with `class VoiceNotePlayer(title: String)` returning concise decoder & output strings.",
                exerciseStarterCode = """
                    // Extend BaseMediaPlayer with VoiceNotePlayer
                """,
                exerciseHint = "Implement `onPrepareDecoder` and `onStartOutput` cleanly.",
                exerciseSolution = """
                    class VoiceNotePlayer(title: String) : BaseMediaPlayer(title) {
                        override fun onPrepareDecoder(uri: String) = "Opus voice loaded: ${'$'}uri"
                        override fun onStartOutput() = "Playing voice note: ${'$'}mediaTitle"
                    }
                """,
                miniProject = "Project 5 (`BaseMediaPlayer` -> `LocalAudioPlayer` & `AdaptiveVideoPlayer`): Implements Template Method state-machine control over abstract media hooks.",
                summary = listOf(
                    "Use `abstract class` for Template Method skeletons owning shared mutable state and lifecycle sequencing.",
                    "Keep template orchestration `final` and expose focused `protected abstract` hooks.",
                ),
                references = listOf("Kotlin Docs: Abstract Classes"),
                topics = listOf(
                    "Template Method Architecture" to "Locking workflow steps while delegating concrete step hooks.",
                    "State Machine Ownership" to "Centralizing `PlaybackState` transitions inside the base class.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In the Template Method pattern inside an `abstract class`, should the main orchestration method (`startPlayback`) be `final` or `open`?",
                        options = listOf(
                            "`final` (default in Kotlin) so subclasses cannot break the lifecycle step sequence",
                            "`open` so subclasses replace it",
                            "`abstract`",
                            "`private`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Keeping the template method non-open protects state invariants and execution order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: An `abstract class` in Kotlin can have concrete constructors, `init` blocks, and stored backing fields.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Unlike interfaces, abstract classes hold constructor parameters and backing state.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is `player.state` immediately after `player.stopPlayback()` finishes?",
                        options = listOf("`PLAYING`", "`IDLE`", "`STOPPED`", "`PREPARED`"),
                        correctIndices = setOf(2),
                        explanation = "`stopPlayback()` calls `onReleaseResources()` and transitions `state` to `PlaybackState.STOPPED`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `BaseMediaPlayer` mark `var state` with `private set` cleanly?",
                        options = listOf(
                            "Abstract classes support private state backing fields mutated exclusively by template methods",
                            "Interfaces can also hold `private set` backing fields",
                            "`PlaybackState` is an enum",
                            "Because `state` is nullable",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Encapsulating mutable state via backing fields is a key differentiator between `abstract class` and `interface`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which declaration compiles in Kotlin?",
                        options = listOf(
                            "Non-abstract `class Simple : BaseMediaPlayer(\"A\")` omitting `onStartOutput()`",
                            "`abstract class HalfMedia(t: String) : BaseMediaPlayer(t)` omitting `onStartOutput()`",
                            "`val p = BaseMediaPlayer(\"Test\")`",
                            "`abstract fun ok() { println(1) }`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "An intermediate `abstract class` may defer implementing abstract members to concrete subclasses further down.",
                    ),
                ),
                previousLessonId = "kt-lesson-159",
                nextLessonId = "kt-lesson-161",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 4,
            title = "Abstract Classes Advanced",
            description = "Design Template Method skeletons with protected hooks and build the Media Player Architecture.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-08-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-161",
                moduleId = modId,
                orderIndex = 5,
                title = "Abstract Properties and Methods",
                shortDescription = "Require subclasses to provide abstract properties (`val`/`var`) and operations, and build Project 6: Shape Calculation System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Declare and override `abstract val` and `abstract fun` contracts cleanly.",
                    "Remember you can implement an `abstract val` directly inside a subclass's primary constructor!",
                    "Build Project 6: Shape Calculation System.",
                ),
                introduction = "Instead of writing boilerplate getter methods like `abstract fun getLabel(): String`, Kotlin lets abstract classes require properties directly (`abstract val shapeName: String`)—which subclasses can satisfy in one token right inside their primary constructor!",
                theory = """
                    Abstract property & method rules:
                    - Abstract properties (`abstract val kind: String`) CANNOT have initializers or backing fields in the abstract class.
                    - A concrete subclass can satisfy `abstract val kind: String`:
                      1. Directly in its primary constructor: `class Circle(..., override val kind: String = "Circle")`.
                      2. As a stored property in the body.
                      3. As a computed getter: `override val kind: String get() = "Circle"`.
                    - Be careful NOT to read an `abstract val` inside the base class `init` block (it evaluates to null/0 before subclass init runs!).
                """,
                definitions = listOf(
                    "Abstract Property" to "A property declaration without an initializer or backing field in an `abstract class` or `interface` that concrete subclasses must implement.",
                ),
                syntax = """
                    abstract class GeometricShape {
                        abstract val shapeType: String
                        abstract fun area(): Double
                        abstract fun perimeter(): Double
                    }
                """,
                syntaxSymbols = listOf(
                    "override val shapeType" to "May be implemented via constructor parameter, stored property, or `get()`.",
                ),
                codeTitle = "Practical Project 6: Shape Calculation System",
                filePath = "src/main/kotlin/level08/ShapeCalculationSystem.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 6 defines `GeometricShape` with abstract properties & formulas implemented polymorphically by `CircleShape`, `RectangleShape`, and `RightTriangleShape`.",
                sourceCode = """
                    package level08

                    import kotlin.math.PI
                    import kotlin.math.hypot

                    abstract class GeometricShape {
                        abstract val shapeName: String
                        abstract fun area(): Double
                        abstract fun perimeter(): Double

                        fun summary(): String =
                            "${'$'}shapeName -> area=${'$'}{"%.2f".format(area())}, perimeter=${'$'}{"%.2f".format(perimeter())}"
                    }

                    class CircleShape(val radius: Double) : GeometricShape() {
                        init { require(radius > 0.0) { "Radius must be positive" } }
                        override val shapeName: String get() = "Circle(r=${'$'}radius)"
                        override fun area(): Double = PI * radius * radius
                        override fun perimeter(): Double = 2.0 * PI * radius
                    }

                    class RectangleShape(
                        val width: Double,
                        val height: Double,
                        override val shapeName: String = "Rectangle",
                    ) : GeometricShape() {
                        init { require(width > 0.0 && height > 0.0) { "Dimensions must be positive" } }
                        override fun area(): Double = width * height
                        override fun perimeter(): Double = 2.0 * (width + height)
                    }

                    class RightTriangleShape(val base: Double, val height: Double) : GeometricShape() {
                        init { require(base > 0.0 && height > 0.0) }
                        override val shapeName: String = "RightTriangle"
                        override fun area(): Double = 0.5 * base * height
                        override fun perimeter(): Double = base + height + hypot(base, height)
                    }

                    fun totalArea(shapes: List<GeometricShape>): Double = shapes.sumOf { it.area() }

                    fun main() {
                        val shapes: List<GeometricShape> = listOf(
                            CircleShape(3.0),
                            RectangleShape(4.0, 5.0),
                            RightTriangleShape(3.0, 4.0),
                        )
                        shapes.forEach { println(it.summary()) }
                        println("Combined Area = ${'$'}{"%.2f".format(totalArea(shapes))}")
                    }
                """,
                lineByLine = listOf(
                    "`GeometricShape` declares `abstract val shapeName` plus `area()` and `perimeter()`, while implementing concrete `summary()` on top of them.",
                    "`CircleShape` implements `shapeName` as a zero-backing-field computed getter (`get()`).",
                    "`RectangleShape` satisfies `override val shapeName` right inside its primary constructor header.",
                    "`totalArea` computes total geometry across heterogeneous shapes purely via the `GeometricShape` abstraction.",
                ),
                expectedOutput = """
                    Circle(r=3.0) -> area=28.27, perimeter=18.85
                    Rectangle -> area=20.00, perimeter=18.00
                    RightTriangle -> area=6.00, perimeter=12.00
                    Combined Area = 54.27
                """,
                androidExample = """
                    // Android Compose Canvas / Geometry Helpers:
                    // Defining `abstract val bounds: Rect` + `fun render(scope: DrawScope)` keeps custom vector renderers polymorphic and decoupled!
                """,
                realWorldUseCase = "CAD/geometry engines, billing calculators, chart series renderers, and polymorphic validation engines.",
                commonMistakes = listOf(
                    "Reading an `abstract val` inside the abstract base class's `init { println(shapeName) }`—prints `null` because the subclass hasn't initialized yet!",
                ),
                debuggingGuide = listOf(
                    "Never read `open` or `abstract` properties inside a superclass `init`; defer reading them until regular methods like `summary()` after construction.",
                ),
                exerciseTitle = "Implement SquareShape Extending GeometricShape",
                exercisePrompt = "Create `class SquareShape(val side: Double) : GeometricShape()` implementing `shapeName`, `area()`, and `perimeter()`.",
                exerciseStarterCode = """
                    // Implement SquareShape : GeometricShape()
                """,
                exerciseHint = "Set `override val shapeName = \"Square\"`, `area() = side * side`, `perimeter() = 4.0 * side`.",
                exerciseSolution = """
                    class SquareShape(val side: Double) : GeometricShape() {
                        init { require(side > 0.0) }
                        override val shapeName: String = "Square"
                        override fun area(): Double = side * side
                        override fun perimeter(): Double = 4.0 * side
                    }
                """,
                miniProject = "Project 6 (`GeometricShape` -> `CircleShape`, `RectangleShape`, `RightTriangleShape`): Combines abstract properties (`shapeName`) and abstract functions (`area`, `perimeter`) with polymorphic `totalArea` calculation.",
                summary = listOf(
                    "`abstract val` can be implemented via constructor `override val`, body property, or computed `get()`.",
                    "Never evaluate `abstract val` inside the abstract superclass's `init` block.",
                ),
                references = listOf("Kotlin Docs: Abstract Classes & Overriding Properties"),
                topics = listOf(
                    "Abstract Properties in Kotlin" to "Implementing contracts via constructor params or computed getters.",
                    "Avoiding Base `init` Trap" to "Why base `init` must never read uninitialized abstract members.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A subclass can satisfy an `abstract val title: String` directly in its primary constructor (`class Sub(override val title: String) : Base()`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin supports `override val` right inside the primary constructor.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `abstract class Base { abstract val tag: String; init { println(tag.length) } }` crash with `NullPointerException` when instantiating a subclass?",
                        options = listOf(
                            "`abstract val` has no backing value during superclass `init`; the subclass property initializes AFTER base `init`",
                            "`String.length` is null-safe",
                            "`init` cannot print strings",
                            "`abstract` disables `println`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Base `init` runs before subclass property initializers, reading `null` for `tag`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `RightTriangleShape(3.0, 4.0).perimeter()` return?",
                        options = listOf("7.0", "12.0", "6.0", "25.0"),
                        correctIndices = setOf(1),
                        explanation = "`3 + 4 + hypot(3, 4) = 3 + 4 + 5 = 12.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Can an `abstract val` inside an `abstract class` have an `= \"default\"` initializer?",
                        options = listOf(
                            "No — abstract properties cannot have initializers or backing fields; mark it `open val` instead if a default exists",
                            "Yes always",
                            "Only with `lateinit`",
                            "Only for `Int`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "If you want a default implementation, use `open val` rather than `abstract val`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `CircleShape` implement `override val shapeName: String get() = ...` cleanly?",
                        options = listOf(
                            "Computes the formatted string dynamically without storing an extra field on every instance",
                            "Makes `CircleShape` immutable",
                            "Bypasses `PI` calculation",
                            "Allows negative radius",
                        ),
                        correctIndices = setOf(0),
                        explanation = "A computed getter avoids storing redundant derived strings in memory.",
                    ),
                ),
                previousLessonId = "kt-lesson-160",
                nextLessonId = "kt-lesson-162",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 5,
            title = "Abstract Properties and Methods",
            description = "Master abstract property overrides and build the Shape Calculation System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-08-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-162",
                moduleId = modId,
                orderIndex = 6,
                title = "Method Overriding",
                shortDescription = "Master `override fun` rules: mandatory `override` keyword, covariant return types, `super`, and visibility widening.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Use covariant return types cleanly when overriding supertype methods.",
                    "Understand legal visibility widening (`protected` -> `public`) vs illegal narrowing.",
                    "Keep parameter types, defaults, and exception expectations compatible during overrides.",
                ),
                introduction = "Overriding a method in Kotlin obeys strict type-theory rules so callers holding a base reference never face broken signatures, missing default values, or sudden return-type mismatches.",
                theory = """
                    Method overriding rules in Kotlin:
                    1. **Mandatory `override` modifier**: Prevents accidental signature collisions when base classes add new methods later.
                    2. **Covariant Return Types**: An override can return a **more specific subtype** (`override fun clone(): Car` overriding `open fun clone(): Vehicle`).
                    3. **Default Parameters Forbidden in Overrides**: An `override fun log(msg: String = \"x\")` is illegal—default values belong strictly to the base signature!
                    4. **Visibility**: You may widen (`protected` -> `public`), never narrow (`public` -> `private`).
                """,
                definitions = listOf(
                    "Covariant Return Type" to "Returning a subtype of the superclass method's declared return type when overriding.",
                ),
                syntax = """
                    open class ReportFactory {
                        open fun create(title: String = "Summary"): Any = title
                    }
                    class TextReportFactory : ReportFactory() {
                        override fun create(title: String): String = "REPORT: ${'$'}title" // Covariant String + no default arg!
                    }
                """,
                syntaxSymbols = listOf(
                    ": String" to "Valid covariant return narrowing `Any` -> `String`.",
                ),
                codeTitle = "Covariant Return Types, Visibility Widening & Base Defaults",
                filePath = "src/main/kotlin/level08/MethodOverridingRules.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    open class Artifact(val id: String)
                    class CompiledModule(id: String, val sizeKb: Int) : Artifact(id)

                    open class ModuleBuilder {
                        protected open fun statusTag(): String = "BASE"
                        open fun build(name: String = "Core"): Artifact = Artifact("${'$'}{statusTag()}:${'$'}name")
                    }

                    class AndroidModuleBuilder : ModuleBuilder() {
                        // Legal widening: protected -> public!
                        public override fun statusTag(): String = "ANDROID"

                        // Covariant return type: CompiledModule is-a Artifact! Default param omitted legally!
                        override fun build(name: String): CompiledModule {
                            return CompiledModule("${'$'}{statusTag()}:${'$'}name", sizeKb = 512)
                        }
                    }

                    fun main() {
                        val builder = AndroidModuleBuilder()
                        val artifact: CompiledModule = builder.build() // Uses base default "Core"!
                        println("${'$'}{artifact.id} (${'$'}{artifact.sizeKb} KB) | tag=${'$'}{builder.statusTag()}")
                    }
                """,
                lineByLine = listOf(
                    "`AndroidModuleBuilder` widens `statusTag()` from `protected` to `public` legally.",
                    "`build(name: String)` inherits the `\"Core\"` default argument automatically from `ModuleBuilder` without redeclaring `= \"Core\"`.",
                    "`build()` returns `CompiledModule` (covariant subtype of `Artifact`), allowing callers holding `AndroidModuleBuilder` to read `artifact.sizeKb` with zero cast!",
                ),
                expectedOutput = """
                    ANDROID:Core (512 KB) | tag=ANDROID
                """,
                androidExample = """
                    // Android Fragment/ViewModel Factories:
                    // Covariant overrides let typed builders return exact `MyViewModel` instead of generic `ViewModel`!
                """,
                realWorldUseCase = "Typed builder hierarchies, repository factories, and API mappers narrowing return types safely.",
                commonMistakes = listOf(
                    "Writing `override fun build(name: String = \"New\")` (Kotlin compiler error: overriding function is not allowed to specify default values).",
                    "Trying to mark a `public` base method `private override` (breaks substitutability).",
                ),
                debuggingGuide = listOf(
                    "If the compiler warns `An overriding function is not allowed to specify default values for its parameters`, remove `= ...` from the override—the base default applies automatically.",
                ),
                exerciseTitle = "Override with Covariant Return Type",
                exercisePrompt = "Create `open class Engine` and `class TurboEngine : Engine()`; override `open fun supply(): Engine` in `SportsFactory` returning `TurboEngine`.",
                exerciseStarterCode = """
                    open class Engine(val label: String)
                    class TurboEngine : Engine("Turbo-V8")
                    open class BaseFactory { open fun supply(): Engine = Engine("Standard") }
                    // Implement SportsFactory returning TurboEngine
                """,
                exerciseHint = "Write `override fun supply(): TurboEngine = TurboEngine()`.",
                exerciseSolution = """
                    open class Engine(val label: String)
                    class TurboEngine : Engine("Turbo-V8")
                    open class BaseFactory { open fun supply(): Engine = Engine("Standard") }
                    class SportsFactory : BaseFactory() {
                        override fun supply(): TurboEngine = TurboEngine()
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Overrides may return more specific covariant subtypes (`CompiledModule` for `Artifact`).",
                    "Overrides inherit default argument values from the base method and may widen (never narrow) visibility.",
                ),
                references = listOf("Kotlin Docs: Inheritance — Overriding Methods"),
                topics = listOf(
                    "Covariant Return Types" to "Narrowing return types safely when specializing factories.",
                    "Defaults & Visibility Rules" to "Why default values belong once on the base declaration and visibility can only widen.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which override declaration fails to compile?",
                        options = listOf(
                            "`override fun build(name: String): CompiledModule`",
                            "`override fun build(name: String = \"App\"): Artifact`",
                            "`public override fun statusTag(): String`",
                            "`final override fun build(name: String): Artifact`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Overriding methods cannot specify default parameter values (`= \"App\"`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A subclass may override a `public open` method and restrict its visibility to `private`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Visibility can only widen (`protected` -> `public`), never narrow.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "When calling `AndroidModuleBuilder().build()` with no arguments, what is `artifact.id`?",
                        options = listOf("Compile error (no default)", "`ANDROID:Core`", "`BASE:Core`", "`null`"),
                        correctIndices = setOf(1),
                        explanation = "The override inherits the base class's `\"Core\"` default parameter automatically.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is a 'covariant return type'?",
                        options = listOf(
                            "Returning an unrelated type from an override",
                            "Overriding a method to return a specific subtype of the base method's return type",
                            "Returning `Unit` instead of `Int`",
                            "Accepting a wider parameter type",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Returning `CompiledModule` where `Artifact` is declared narrows the contract safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does Kotlin forbid silent overriding without the `override` keyword?",
                        options = listOf(
                            "Prevents accidental name collisions if the base class adds a similarly named method in future versions",
                            "Reduces bytecode size by 50%",
                            "Enables dynamic typing",
                            "Replaces constructors",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Explicit `override` makes intent verified by the compiler at both initial authoring and upgrades.",
                    ),
                ),
                previousLessonId = "kt-lesson-161",
                nextLessonId = "kt-lesson-163",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 6,
            title = "Method Overriding",
            description = "Master covariant returns, visibility widening, inherited defaults, and override safety.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-08-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-163",
                moduleId = modId,
                orderIndex = 7,
                title = "Property Overriding",
                shortDescription = "Understand `val` -> `var` overriding, why `var` CANNOT be overridden with `val`, and `super.prop` reads.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Override an open `val` property with a mutable `override var` cleanly.",
                    "Explain via Liskov Substitution why overriding a base `var` with `val` is forbidden.",
                    "Differentiate overriding stored fields vs overriding computed getters.",
                ),
                introduction = "Properties are getter/setter contracts: a `val` guarantees a `get()` method, while a `var` guarantees BOTH `get()` and `set()`. Knowing that simple rule unlocks every property-override puzzle instantly!",
                theory = """
                    Why **`val` -> `var` works** and **`var` -> `val` fails**:
                    - `open val rate: Double`: Promises callers *at least* a `getRate()`. Overriding it with **`override var rate: Double`** keeps `getRate()` AND adds `setRate()`, satisfying all read-only callers!
                    - `open var rate: Double`: Promises callers BOTH `getRate()` and `setRate()`. Overriding it with `val` would break callers holding the base type who try `baseRef.rate = 2.0`!
                    - You can also override a stored `open val` with a computed `override val ... get() = ...`!
                """,
                definitions = listOf(
                    "`val` -> `var` Override" to "Expanding a supertype read-only property contract into a read-write property in a subtype.",
                ),
                syntax = """
                    interface ConfigEntry { val timeoutMs: Long }
                    class MutableConfig(override var timeoutMs: Long) : ConfigEntry
                """,
                syntaxSymbols = listOf(
                    "override var" to "Valid override of an interface/open `val` when mutability makes sense in a concrete subtype.",
                ),
                codeTitle = "Read-Only Contract Overridden as Mutable State",
                filePath = "src/main/kotlin/level08/PropertyOverridingDemo.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    interface EndpointPolicy {
                        val maxRetries: Int
                        val label: String
                    }

                    open class ReadOnlyPolicy(
                        override val maxRetries: Int = 3,
                    ) : EndpointPolicy {
                        override val label: String
                            get() = "Fixed(${'$'}maxRetries)"
                    }

                    class AdaptivePolicy(
                        override var maxRetries: Int = 3,
                    ) : ReadOnlyPolicy(maxRetries) {
                        override val label: String
                            get() = "Adaptive(${'$'}maxRetries, base=${'$'}{super.label})"
                    }

                    fun main() {
                        val policy = AdaptivePolicy(2)
                        val readOnlyView: EndpointPolicy = policy
                        println(readOnlyView.label)
                        policy.maxRetries = 5
                        println(readOnlyView.label)
                    }
                """,
                lineByLine = listOf(
                    "`EndpointPolicy` exposes read-only `val maxRetries`.",
                    "`AdaptivePolicy` overrides `maxRetries` cleanly as a `var` in its constructor—wait: notice in `AdaptivePolicy(override var maxRetries) : ReadOnlyPolicy(maxRetries)`, calling `super.maxRetries` inside `ReadOnlyPolicy`'s slot is subtly shadowed by `AdaptivePolicy`'s own `maxRetries` field!",
                    "`super.label` accesses `ReadOnlyPolicy`'s computed getter explicitly.",
                ),
                expectedOutput = """
                    Adaptive(2, base=Fixed(2))
                    Adaptive(5, base=Fixed(2))
                """,
                androidExample = """
                    // Android Compose MutableState/Flow Backing Idiom:
                    // `interface ScreenState { val title: String }` -> `class MutableScreenState(override var title: String) : ScreenState`!
                """,
                realWorldUseCase = "Read-only domain interfaces implemented by mutable builders or form-state holders.",
                commonMistakes = listOf(
                    "Overriding a stored `open val x` inside a subclass creates a **second hidden backing field** unless carefully delegated—Notice `Fixed(2)` stayed `2` even after `policy.maxRetries = 5` because `ReadOnlyPolicy` stored its own `2` field! Avoid overriding stored `open val` fields when `abstract val` or computed `get()` works cleaner.",
                ),
                debuggingGuide = listOf(
                    "Prefer `abstract val` (zero base backing field) over `open val x = ...` whenever subclasses will override a property—avoiding two shadowed backing slots!",
                ),
                exerciseTitle = "Implement Interface val with Mutable var",
                exercisePrompt = "Declare `interface VolumeControl { val level: Int }` and `class AdjustableVolume(override var level: Int) : VolumeControl`.",
                exerciseStarterCode = """
                    interface VolumeControl { val level: Int }
                    // Implement AdjustableVolume with mutable override var level
                """,
                exerciseHint = "Put `override var level: Int` in `AdjustableVolume`'s primary constructor.",
                exerciseSolution = """
                    interface VolumeControl { val level: Int }
                    class AdjustableVolume(override var level: Int) : VolumeControl
                """,
                miniProject = null,
                summary = listOf(
                    "You can override `val` with `var`, never `var` with `val`.",
                    "Prefer `abstract val` in base classes rather than overriding concrete stored `open val` properties to avoid shadow fields.",
                ),
                references = listOf("Kotlin Docs: Overriding Properties"),
                topics = listOf(
                    "`val` to `var` Widening" to "Satisfying getter contracts while adding a setter in subtypes.",
                    "Avoiding Duplicate Backing Fields" to "Why `abstract val` beats overriding stored `open val`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which property override is LEGAL in Kotlin?",
                        options = listOf(
                            "Overriding a `val` with a `var`",
                            "Overriding a `var` with a `val`",
                            "Overriding a non-open `val`",
                            "Adding an initializer to an `interface` property",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`var` provides both getter and setter, fulfilling `val`'s getter requirement.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why did `base=Fixed(2)` stay `2` even after `policy.maxRetries = 5` in the example?",
                        options = listOf(
                            "Because `ReadOnlyPolicy` kept its own stored `2` field while `AdaptivePolicy` allocated a separate `maxRetries` field",
                            "Because `Int` is immutable",
                            "Because `super.label` caches strings",
                            "`var` doesn't update getters",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Overriding a stored property with another stored property allocates two distinct backing fields (`ReadOnlyPolicy.maxRetries` and `AdaptivePolicy.maxRetries`)!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Overriding an `open var` property with `override val` is valid if the subclass wants to freeze it.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Callers holding the base type expect to assign to the `var`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is declaring `abstract val x: Int` cleaner than `open val x: Int = 0` when subclasses always override `x`?",
                        options = listOf(
                            "`abstract val` creates NO unused backing field in the base class",
                            "`open val` cannot be read in methods",
                            "`abstract val` supports default values",
                            "Interfaces require `open`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Zero shadow fields in the base class means one single source of truth.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val v = AdjustableVolume(10); val c: VolumeControl = v; v.level = 25`, what is `c.level`?",
                        options = listOf("10", "25", "0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`c` points to the same `AdjustableVolume` object, so reading `c.level` returns `25`.",
                    ),
                ),
                previousLessonId = "kt-lesson-162",
                nextLessonId = "kt-lesson-164",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 7,
            title = "Property Overriding",
            description = "Understand val-to-var overrides, duplicate field pitfalls, and abstract property designs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-08-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-164",
                moduleId = modId,
                orderIndex = 8,
                title = "Constructor Inheritance",
                shortDescription = "Pass arguments across `: Base(...)` primary headers and `: super(...)` secondary constructors cleanly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Invoke superclass primary and secondary constructors via `: Base(...)` and `: super(...)`.",
                    "Know why constructors are NOT inherited automatically.",
                    "Combine `: this(...)` and `: super(...)` rules without ambiguity.",
                ),
                introduction = "Subclasses inherit methods and properties, **never constructors**. A subclass decides which construction parameters it exposes and explicitly forwards required arguments up to its superclass.",
                theory = """
                    Constructor inheritance syntax rules:
                    - **Subclass WITH primary constructor**: MUST initialize base class directly in header: `class Child(a: Int, val b: Int) : Base(a)`.
                    - **Subclass WITHOUT primary constructor**: Every secondary constructor must either delegate via `: super(...)` directly OR delegate to another local constructor `: this(...)` that calls `: super(...)`.
                    - **Remember**: Never repeat `val`/`var` in `Child` for properties already stored by `Base` unless intentionally overriding an `open val`.
                """,
                definitions = listOf(
                    "`: super(...)`" to "Secondary constructor delegation invoking a superclass constructor when the derived class has no primary constructor header.",
                ),
                syntax = """
                    open class NetworkClient(val baseUrl: String, val timeoutMs: Long)

                    class CustomClient : NetworkClient {
                        val region: String
                        constructor(url: String) : super(url, 5000L) { region = "GLOBAL" }
                        constructor(url: String, timeout: Long, region: String) : super(url, timeout) {
                            this.region = region
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    ": super(url, ...)" to "Calls superclass constructor when `CustomClient` omits a primary header.",
                ),
                codeTitle = "Primary & Secondary Superclass Delegation Patterns",
                filePath = "src/main/kotlin/level08/ConstructorInheritance.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    open class LedgerAccount(
                        val owner: String,
                        val currency: String = "INR",
                    ) {
                        constructor(owner: String, isEuro: Boolean) : this(owner, if (isEuro) "EUR" else "INR")
                    }

                    // 1. Standard primary delegation:
                    class SavingsLedger(owner: String, currency: String, val interestRate: Double) :
                        LedgerAccount(owner, currency)

                    // 2. No primary header -> multiple secondary super(...) entry points:
                    class TreasuryLedger : LedgerAccount {
                        val deskCode: String

                        constructor(deskCode: String, owner: String) : super(owner, "USD") {
                            this.deskCode = deskCode
                        }

                        constructor(deskCode: String, owner: String, isEuro: Boolean) : super(owner, isEuro) {
                            this.deskCode = deskCode
                        }
                    }

                    fun main() {
                        val s = SavingsLedger("Divya", "INR", 6.5)
                        val t = TreasuryLedger("FX-1", "Global Ops", isEuro = true)
                        println("${'$'}{s.owner} (${'$'}{s.currency}) @ ${'$'}{s.interestRate}%")
                        println("${'$'}{t.deskCode}: ${'$'}{t.owner} (${'$'}{t.currency})")
                    }
                """,
                lineByLine = listOf(
                    "`SavingsLedger` takes `owner` and `currency` without `val` (passing them straight to `LedgerAccount` which already stores them).",
                    "`TreasuryLedger` has no primary constructor, so both secondary constructors invoke different overloaded constructors of `LedgerAccount` via `: super(...)`.",
                    "All `val` properties (`deskCode`, `owner`, `currency`) are guaranteed initialized before `main()` prints.",
                ),
                expectedOutput = """
                    Divya (INR) @ 6.5%
                    FX-1: Global Ops (EUR)
                """,
                androidExample = """
                    // Android Custom `View` Example:
                    // class AcademyChartView : View {
                    //     constructor(ctx: Context) : super(ctx)
                    //     constructor(ctx: Context, attrs: AttributeSet?) : super(ctx, attrs)
                    // }
                """,
                realWorldUseCase = "Custom Android Views, multi-constructor Java base class wrappers, and domain sub-accounts.",
                commonMistakes = listOf(
                    "Writing `class SavingsLedger(val owner: String, ...) : LedgerAccount(owner, ...)` (compile error: hides non-open `LedgerAccount.owner` unless `open` + `override`).",
                    "Writing `class Child() : Base` forgetting parentheses `()` after `Base` (constructors require `()`, whereas interfaces omit `()`!).",
                ),
                debuggingGuide = listOf(
                    "Quick visual rule: `: MyClass()` has parentheses (calling constructor); `: MyInterface` has NO parentheses!",
                ),
                exerciseTitle = "Chain Secondary Constructor to Base",
                exercisePrompt = "Extend `open class Alert(val code: Int)` without a primary constructor on `class CriticalAlert : Alert` providing `constructor(code: Int) : super(code)` and `constructor() : this(500)`.",
                exerciseStarterCode = """
                    open class Alert(val code: Int)
                    class CriticalAlert : Alert {
                        // Add constructors calling super(code) and this(500)
                    }
                """,
                exerciseHint = "First call `: super(code)`, second call `: this(500)`.",
                exerciseSolution = """
                    open class Alert(val code: Int)
                    class CriticalAlert : Alert {
                        constructor(code: Int) : super(code)
                        constructor() : this(500)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Subclasses must explicitly initialize their superclass via header `: Base(...)` or secondary `: super(...)`.",
                    "Do not repeat `val`/`var` in subclass parameters for non-overridden superclass properties.",
                ),
                references = listOf("Kotlin Docs: Derived Class Constructors"),
                topics = listOf(
                    "Header vs Secondary `: super(...)`" to "Delegating across superclass constructor overloads.",
                    "Class `()` vs Interface Syntax" to "Distinguishing constructor calls from interface contracts.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Subclasses in Kotlin automatically inherit all constructors defined on their superclass.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Subclasses define their own constructors and explicitly pass arguments to `: Base(...)` or `: super(...)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What error happens in `open class Person(val name: String); class Student(val name: String) : Person(name)`?",
                        options = listOf(
                            "`name` hides non-open `Person.name` and fails to compile",
                            "Missing `constructor`",
                            "`Student` needs `abstract`",
                            "`Person` needs `data`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Remove `val` from `Student(name: String)` so it passes straight to `Person(name)` without redeclaring `name`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When is `: super(...)` legal inside a subclass?",
                        options = listOf(
                            "Strictly inside secondary constructors of a class that has NO primary constructor",
                            "Always inside `init` blocks",
                            "Inside `data class`",
                            "Inside `interface`s",
                        ),
                        correctIndices = setOf(0),
                        explanation = "If a class has a primary constructor, that primary constructor already calls the superclass.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `TreasuryLedger(\"FX-1\", \"Global Ops\", isEuro = true)`, what is `t.currency`?",
                        options = listOf("\"INR\"", "\"USD\"", "\"EUR\"", "null"),
                        correctIndices = setOf(2),
                        explanation = "`super(owner, true)` invokes `LedgerAccount(owner, isEuro)` which forwards `\"EUR\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which supertype list is syntactically correct?",
                        options = listOf(
                            "`class Dog : Animal(), Runnable()`",
                            "`class Dog : Animal, Runnable`",
                            "`class Dog : Animal(), Runnable`",
                            "`class Dog extends Animal implements Runnable`",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Superclasses invoke a constructor `Animal()` while interfaces omit `()` (`Runnable`).",
                    ),
                ),
                previousLessonId = "kt-lesson-163",
                nextLessonId = "kt-lesson-165",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 8,
            title = "Constructor Inheritance",
            description = "Forward arguments via : Base(...) and : super(...) cleanly without duplicating base fields.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
