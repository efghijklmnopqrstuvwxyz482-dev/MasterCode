package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level6ContentPart2 {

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
        val modId = "kt-level-06-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-107",
                moduleId = modId,
                orderIndex = 9,
                title = "Pillar 1 Deep Dive: Encapsulation & Invariants",
                shortDescription = "Master true encapsulation ('Tell, Don't Ask'), protect domain invariants, and return defensive copies.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Distinguish true encapsulation from simply wrapping every public field in trivial getters/setters.",
                    "Apply the 'Tell, Don't Ask' principle to keep state transitions coherent.",
                    "Safeguard collections against external mutation via defensive copies.",
                ),
                introduction = "Many beginners think making a field `private` and generating blind `getX()` / `setX()` methods is encapsulation. Real encapsulation hides *representation* and enforces *business invariants* so objects can never enter an illegal state.",
                theory = """
                    Compare weak vs strong encapsulation:
                    • **Weak**: Public `var status: String` + `var shippedAtMillis: Long?` — caller can set `status = \"SHIPPED\"` while forgetting `shippedAtMillis`!
                    • **Strong ('Tell, Don't Ask')**: Keep mutators `private` and expose `order.markShipped(timestampMillis)` which updates BOTH together atomically!

                    Every encapsulated class should protect:
                    1. Cross-field invariants (`endDate >= startDate`).
                    2. State-machine transitions (cannot cancel a delivered order).
                    3. Private mutable collections (`toList()` / `toMap()` read-only snapshots).
                """,
                definitions = listOf(
                    "Invariant" to "A condition across an object's properties that must ALWAYS remain true before and after every method call.",
                    "Tell, Don't Ask" to "Design rule encouraging callers to tell objects what domain action to perform rather than pulling fields out to compute externally.",
                ),
                syntax = """
                    class DateRange private constructor(val startDay: Int, val endDay: Int) {
                        companion object {
                            fun create(start: Int, end: Int): DateRange? =
                                if (start <= end) DateRange(start, end) else null
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "private constructor" to "Forces creation through validated factory methods or helpers.",
                ),
                codeTitle = "State-Transition Encapsulation on an Order State Machine",
                filePath = "src/main/kotlin/level06/EncapsulationInvariants.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class ParcelOrder(val orderId: String) {
                        var status: String = "PENDING"
                            private set

                        var trackingCode: String? = null
                            private set

                        fun ship(tracking: String): Boolean {
                            if (status != "PENDING" || tracking.isBlank()) return false
                            status = "SHIPPED"
                            trackingCode = tracking.trim()
                            return true
                        }

                        fun deliver(): Boolean {
                            if (status != "SHIPPED") return false
                            status = "DELIVERED"
                            return true
                        }

                        fun cancel(): Boolean {
                            if (status == "DELIVERED") return false
                            status = "CANCELLED"
                            return true
                        }
                    }

                    fun main() {
                        val order = ParcelOrder("ORD-77")
                        println("Deliver before ship? ${'$'}{order.deliver()}")
                        println("Ship valid? ${'$'}{order.ship("TRK-909")} -> ${'$'}{order.status} (${'$'}{order.trackingCode})")
                        println("Cancel after deliver? ${'$'}{order.deliver()} / cancel=${'$'}{order.cancel()}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–6 expose `status` and `trackingCode` read-only (`private set`) so neither can get out of sync.",
                    "Lines 8–13 transition from `PENDING` to `SHIPPED` ONLY when a non-blank tracking code exists.",
                    "Lines 15–25 enforce valid lifecycle rules (`PENDING -> SHIPPED -> DELIVERED`).",
                ),
                expectedOutput = """
                    Deliver before ship? false
                    Ship valid? true -> SHIPPED (TRK-909)
                    Cancel after deliver? true / cancel=false
                """,
                androidExample = """
                    // In Android ViewModels, `_uiState: MutableStateFlow` is strictly `private`,
                    // while `uiState: StateFlow = _uiState.asStateFlow()` prevents Views from mutating state directly!
                """,
                realWorldUseCase = "Order lifecycles, ViewModel `MutableStateFlow` vs `StateFlow` exposure, and license/subscription transitions.",
                commonMistakes = listOf(
                    "Exposing `_uiState` publicly instead of read-only `StateFlow`.",
                    "Letting callers manipulate dependent flags (`isShipped`, `trackingCode`) separately.",
                ),
                debuggingGuide = listOf(
                    "If invalid object states keep appearing in logs, search for every `public var` property and convert it to `private set` + domain transition methods.",
                ),
                exerciseTitle = "Encapsulate Seat Capacity",
                exercisePrompt = "Create `class Workshop(val capacity: Int)` with `var enrolled: Int = 0 (private set)` and `fun reserveSeat(): Boolean` rejecting overbooking.",
                exerciseStarterCode = """
                    class Workshop(val capacity: Int) {
                        var enrolled: Int = 0
                            private set
                        // Add reserveSeat(): Boolean
                    }

                    fun main() {
                        val w = Workshop(2)
                        println("${'$'}{w.reserveSeat()}, ${'$'}{w.reserveSeat()}, ${'$'}{w.reserveSeat()}")
                    }
                """,
                exerciseHint = "`if (enrolled >= capacity) return false; enrolled++; return true`.",
                exerciseSolution = """
                    class Workshop(val capacity: Int) {
                        var enrolled: Int = 0
                            private set

                        fun reserveSeat(): Boolean {
                            if (enrolled >= capacity) return false
                            enrolled++
                            return true
                        }
                    }

                    fun main() {
                        val w = Workshop(2)
                        println("${'$'}{w.reserveSeat()}, ${'$'}{w.reserveSeat()}, ${'$'}{w.reserveSeat()}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Encapsulation means protecting multi-field invariants and valid state transitions, not merely hiding syntax.",
                    "Always expose read-only `StateFlow` / `List` views while keeping mutable state `private`.",
                ),
                references = listOf("Kotlin Docs: Visibility & Encapsulation"),
                topics = listOf(
                    "Invariant Protection" to "Keeping coupled fields consistent together.",
                    "Tell, Don't Ask" to "Domain-driven state transitions inside the class.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which design best demonstrates true OOP encapsulation in an Android ViewModel?",
                        options = listOf(
                            "`val uiState = MutableStateFlow(State())` public for all Screens",
                            "`private val _uiState = MutableStateFlow(State())` + `val uiState: StateFlow<State> = _uiState.asStateFlow()`",
                            "Global mutable `var` fields",
                            "Disabling `private` modifiers",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Exposing read-only `StateFlow` while keeping `MutableStateFlow` private prevents UI layers from mutating state directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `ParcelOrder`, what does `order.ship(\"   \")` return?",
                        options = listOf("true", "false", "Throws exception", "SHIPPED"),
                        correctIndices = setOf(1),
                        explanation = "`tracking.isBlank()` rejects empty tracking codes before changing `status`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Making a field `private` and adding completely unchecked public `get()`/`set()` accomplishes real invariant protection.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Unvalidated public setters leave invariants exposed just like public fields.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What is the invariant protected by `ship()` in `ParcelOrder`?",
                        options = listOf(
                            "Every order stays `PENDING` forever",
                            "`status == \"SHIPPED\"` can ONLY happen from `PENDING` and ALWAYS guarantees non-blank `trackingCode`",
                            "Orders can never cancel",
                            "`orderId` becomes mutable",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`status` and `trackingCode` transition together atomically.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select valid techniques for enforcing strong encapsulation in Kotlin:",
                        options = listOf(
                            "`private set` on state properties",
                            "Defensive `.toList()` snapshots when returning internal collections",
                            "Cross-field validation in `init` and transition methods",
                            "Making all fields `public var`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Controlled setters, defensive copies, and transition guards preserve invariants.",
                    ),
                ),
                previousLessonId = "kt-lesson-106",
                nextLessonId = "kt-lesson-108",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 9,
            title = "Pillar 1: Encapsulation & Invariants",
            description = "Deep dive into domain invariants, Tell-Don't-Ask, and defensive exposure.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-06-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-108",
                moduleId = modId,
                orderIndex = 10,
                title = "data class Essentials (equals, copy, destructuring)",
                shortDescription = "Auto-generate `equals()`, `hashCode()`, `toString()`, `copy()`, and `componentN()` cleanly with `data class`.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "List the 5 methods Kotlin auto-generates for a `data class`.",
                    "Use `.copy(...)` for safe immutable updates.",
                    "Know important `data class` rules (at least 1 primary constructor `val`/`var`, cannot be `open`/`abstract`, body properties excluded from `equals`).",
                ),
                introduction = "In Java, modeling a simple value record like `CourseTopic(id, title)` meant 70+ lines of `equals`, `hashCode`, `toString`, and getters. In Kotlin, prefixing `data class` generates all of them cleanly in 1 line!",
                theory = """
                    `data class Book(val isbn: String, val title: String, val price: Double)` automatically generates:
                    1. `equals()` & `hashCode()` (structural value equality!)
                    2. `toString()` (`Book(isbn=..., title=..., price=...)`)
                    3. `copy(...)` (clone with selective field overrides!)
                    4. `component1()`, `component2()`... (destructuring `val (isbn, title) = book`!)

                    **Important Rules**:
                    • Primary constructor MUST have >= 1 `val`/`var` parameter.
                    • Properties declared INSIDE `{ ... }` body (not in primary constructor) are **EXCLUDED** from `equals`, `hashCode`, `toString`, and `copy`!
                    • `data class` cannot be `abstract`, `open`, `sealed`, or `inner`.
                """,
                definitions = listOf(
                    "data class" to "A class primarily holding data for which Kotlin generates structural equality, `toString`, `copy`, and destructuring components.",
                    "Shallow Copy" to "`copy()` duplicates primitive/reference fields as-is; nested mutable collections stay shared unless copied explicitly.",
                ),
                syntax = """
                    data class CourseTopic(
                        val id: String,
                        val title: String,
                        val minutes: Int = 10,
                    )
                    val updated = topic.copy(minutes = 15)
                """,
                syntaxSymbols = listOf(
                    ".copy(...)" to "Creates a new `data class` instance changing only named fields.",
                    "val (a, b) =" to "Positional destructuring via `component1()`, `component2()`.",
                ),
                codeTitle = "Value Equality, Immutable copy(), and Destructuring",
                filePath = "src/main/kotlin/level06/DataClassEssentials.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    data class QuizCard(
                        val id: String,
                        val question: String,
                        val points: Int = 10,
                    ) {
                        // Body property excluded from equals/hashCode/toString/copy:
                        var timesViewed: Int = 0
                    }

                    fun main() {
                        val c1 = QuizCard("Q-1", "What is Kotlin?", points = 10)
                        val c2 = QuizCard("Q-1", "What is Kotlin?", points = 10)
                        c2.timesViewed = 5

                        // Structural equality ignores body property `timesViewed`:
                        println("c1 == c2? ${'$'}{c1 == c2}")
                        println("c1 toString: ${'$'}c1")

                        // Immutable update with copy():
                        val c3 = c1.copy(points = 20)
                        println("c3 copied: ${'$'}c3")

                        // Positional destructuring:
                        val (id, text, pts) = c3
                        println("Destructured -> id=${'$'}id, pts=${'$'}pts, text=${'$'}text")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–8 declare a `data class` with 3 primary properties plus 1 body property (`timesViewed`).",
                    "Lines 15–16 confirm `c1 == c2` is `true` because structural equality compares only primary constructor properties.",
                    "Lines 19–24 demonstrate `.copy(...)` and destructuring `(id, text, pts)`.",
                ),
                expectedOutput = """
                    c1 == c2? true
                    c1 toString: QuizCard(id=Q-1, question=What is Kotlin?, points=10)
                    c3 copied: QuizCard(id=Q-1, question=What is Kotlin?, points=20)
                    Destructured -> id=Q-1, pts=20, text=What is Kotlin?
                """,
                androidExample = """
                    // Look at `HomeUiState`, `QuizAttempt`, `CourseLesson` in CodeMaster Academy —
                    // Compose uses `data class` + `.copy(...)` everywhere so StateFlow emits crisp immutable UI updates!
                """,
                realWorldUseCase = "Compose UI state classes, API DTOs, Room entities, Set/Map keys, and immutable domain snapshots.",
                commonMistakes = listOf(
                    "Putting `Array<Int>` inside a `data class` (`equals` checks array reference identity, NOT contents—prefer `List<Int>`!).",
                    "Renaming or reordering primary constructor fields carelessly when callers use positional destructuring `val (a, b) = obj`.",
                ),
                debuggingGuide = listOf(
                    "Never put a `MutableList` inside a `data class` used as a `HashSet` or `Map` key—mutating the list changes `hashCode()` and breaks lookups!",
                ),
                exerciseTitle = "Create an Immutable ScreenUiState data class",
                exercisePrompt = "Declare `data class LessonUiState(val title: String, val isLoading: Boolean = false, val isBookmarked: Boolean = false)` and update `isBookmarked` via `.copy()`.",
                exerciseStarterCode = """
                    // Declare LessonUiState

                    fun main() {
                        val s1 = LessonUiState("Data Classes")
                        val s2 = s1.copy(isBookmarked = true)
                        println("${'$'}s1 -> ${'$'}s2")
                    }
                """,
                exerciseHint = "Include all 3 `val` properties inside `data class LessonUiState(...)`.",
                exerciseSolution = """
                    data class LessonUiState(
                        val title: String,
                        val isLoading: Boolean = false,
                        val isBookmarked: Boolean = false,
                    )

                    fun main() {
                        val s1 = LessonUiState("Data Classes")
                        val s2 = s1.copy(isBookmarked = true)
                        println("${'$'}s1 -> ${'$'}s2")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`data class` auto-generates `equals`, `hashCode`, `toString`, `copy`, and `componentN()` from primary constructor properties.",
                    "Prefer `val` immutable properties (and `List` over `Array`) inside `data class` models.",
                ),
                references = listOf("Kotlin Docs: Data Classes"),
                topics = listOf(
                    "Generated Methods" to "`equals`, `hashCode`, `toString`, `copy`, `componentN`.",
                    "Rules & Gotchas" to "Body properties, arrays, and destructuring safety.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which properties does Kotlin use when generating `equals()` and `hashCode()` for a `data class`?",
                        options = listOf(
                            "All properties including body properties",
                            "ONLY properties declared in the primary constructor",
                            "Only `var` properties",
                            "Only `String` properties",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Properties declared inside `{ ... }` body are intentionally omitted from `equals`, `hashCode`, `toString`, and `copy`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A `data class` can be declared `open` so other classes can inherit from it.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `data class` cannot be `open`, `abstract`, `sealed`, or `inner`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What breaks if `data class Tag(val name: String, val scores: Array<Int>)` compares two instances with identical `[1, 2]` arrays?",
                        options = listOf(
                            "Compile error",
                            "`Array.equals` compares reference identity instead of elements, returning `false`—prefer `List<Int>`!",
                            "`hashCode` crashes",
                            "Prints empty",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Prefer `List<Int>` in data classes so structural element equality works as expected.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val a = QuizCard(\"1\", \"Hi\", 10)` and `val b = a.copy(points = 25)`, what is `a.points`?",
                        options = listOf("25", "10", "0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`copy()` creates a brand-new instance without touching `a`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all methods generated automatically by `data class`:",
                        options = listOf("`equals` & `hashCode`", "`toString`", "`copy`", "`component1`..`componentN`"),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "Kotlin generates all four sets automatically for primary constructor properties.",
                    ),
                ),
                previousLessonId = "kt-lesson-107",
                nextLessonId = "kt-lesson-109",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 10,
            title = "data class Essentials",
            description = "Structural equality, `.copy()`, destructuring, and `data class` constraints.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-06-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-109",
                moduleId = modId,
                orderIndex = 11,
                title = "enum class with Properties, Methods & Exhaustive when",
                shortDescription = "Replace brittle magic strings with type-safe `enum class` constants carrying custom data and behavior.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Define `enum class` constants with constructor properties and methods.",
                    "Iterate `entries` (modern Kotlin 1.9+ replacement for `values()`) and parse safely.",
                    "Write exhaustive `when (enumVal)` expressions checked at compile time.",
                ),
                introduction = "Never store statuses like `\"PENDING\"` or `\"beginner\"` as raw `String`s where a typo `\"Begginer\"` compiles silently! Kotlin `enum class` defines a closed set of named constants that can even carry properties and methods.",
                theory = """
                    Kotlin enums are full-featured classes:
                    • Constants are singletons listed at the top, separated from body methods by a **semicolon `;`**.
                    • Each constant can hold properties (`val label: String`, `val weight: Int`).
                    • **Modern Kotlin**: Use `DifficultyTier.entries` (faster, returns immutable `List`) instead of legacy `values()`.
                    • `when (tier)` is **compiler-verified exhaustive** with zero `else` branch needed—adding a new enum entry later immediately flags every `when` that needs updating!
                """,
                definitions = listOf(
                    "enum class" to "A type representing a fixed compile-time set of named constant instances.",
                    ".entries" to "Modern Kotlin property returning an unmodifiable list of all enum constants in declaration order.",
                ),
                syntax = """
                    enum class Priority(val rank: Int, val label: String) {
                        LOW(1, "Low"),
                        MEDIUM(2, "Medium"),
                        HIGH(3, "High");

                        fun isUrgent(): Boolean = rank >= 3
                    }
                """,
                syntaxSymbols = listOf(
                    ";" to "Required separator between the last enum constant and any enum methods.",
                    "EnumName.entries" to "Iterates all constants cleanly without allocating a fresh array.",
                ),
                codeTitle = "Rich Enums with Properties, Methods & Exhaustive when",
                filePath = "src/main/kotlin/level06/EnumClassMastery.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    enum class MembershipTier(val discountPercent: Int, val displayLabel: String) {
                        FREE(0, "Free Learner"),
                        PRO(20, "Pro Member"),
                        ENTERPRISE(35, "Team Enterprise");

                        fun netAmount(basePrice: Double): Double =
                            basePrice * (1.0 - discountPercent / 100.0)
                    }

                    fun badgeIconName(tier: MembershipTier): String = when (tier) {
                        MembershipTier.FREE -> "badge_outline"
                        MembershipTier.PRO -> "badge_star"
                        MembershipTier.ENTERPRISE -> "badge_crown"
                    }

                    fun main() {
                        MembershipTier.entries.forEach { tier ->
                            println("${'$'}{tier.displayLabel}: 1000 -> $${'$'}{tier.netAmount(1000.0)} (${'$'}{badgeIconName(tier)})")
                        }

                        val parsed = MembershipTier.entries.firstOrNull { it.name == "PRO" }
                        println("Safe parse 'PRO': ${'$'}parsed")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 declare three constants each initialized with `(discountPercent, displayLabel)`, ending with `;`.",
                    "Lines 6–7 attach domain logic `netAmount` directly onto the enum.",
                    "Lines 10–14 handle all constants exhaustively without `else`.",
                    "Lines 17–22 inspect `.entries` and perform exception-safe string lookup.",
                ),
                expectedOutput = """
                    Free Learner: 1000 -> $1000.0 (badge_outline)
                    Pro Member: 1000 -> $800.0 (badge_star)
                    Team Enterprise: 1000 -> $650.0 (badge_crown)
                    Safe parse 'PRO': PRO
                """,
                androidExample = """
                    // Look at CodeMaster Academy's own `DifficultyTier`, `QuizQuestionType`, and `ThemePreference`!
                    // All are rich Kotlin `enum class` definitions with `label` / `isMultiSelect` / `orderNumber`!
                """,
                realWorldUseCase = "Difficulty tiers, UI theme preferences, HTTP status categories, and card network types.",
                commonMistakes = listOf(
                    "Forgetting the `;` semicolon after the last enum constant before writing a method.",
                    "Calling `Enum.valueOf(untrustedInput)` without guarding—unmatched strings throw `IllegalArgumentException`! Use `.entries.firstOrNull { ... }`.",
                    "Adding a wildcard `else -> ...` inside `when (enumVal)` unnecessarily—removing `else` lets the compiler warn you whenever a new enum entry is added!",
                ),
                debuggingGuide = listOf(
                    "Always omit `else` in `when (myEnum)` expressions so future enum additions fail compilation wherever handling is missing.",
                ),
                exerciseTitle = "TrafficSignal Enum with Next Transition",
                exercisePrompt = "Create `enum class Signal(val waitSeconds: Int) { RED(30), GREEN(25), YELLOW(5); fun next(): Signal = ... }` returning `RED -> GREEN -> YELLOW -> RED`.",
                exerciseStarterCode = """
                    // Declare Signal enum with next()

                    fun main() {
                        println(Signal.RED.next())
                    }
                """,
                exerciseHint = "Use `when (this) { RED -> GREEN; GREEN -> YELLOW; YELLOW -> RED }`.",
                exerciseSolution = """
                    enum class Signal(val waitSeconds: Int) {
                        RED(30),
                        GREEN(25),
                        YELLOW(5);

                        fun next(): Signal = when (this) {
                            RED -> GREEN
                            GREEN -> YELLOW
                            YELLOW -> RED
                        }
                    }

                    fun main() {
                        println(Signal.RED.next())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`enum class` models closed sets of constants with attached properties, methods, and exhaustive `when` checks.",
                    "Prefer `.entries` over `.values()` and omit `else` in enum `when` blocks for compile-time safety.",
                ),
                references = listOf("Kotlin Docs: Enum Classes"),
                topics = listOf(
                    "Rich Enum Constants" to "Constructor parameters, `;`, and member methods.",
                    "Safe Lookup & Exhaustiveness" to "`.entries` and compile-checked `when`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What punctuation is required after the last constant of an `enum class` before declaring member methods?",
                        options = listOf("Colon `:`", "Semicolon `;`", "Comma `,`", "Arrow `->`"),
                        correctIndices = setOf(1),
                        explanation = "A semicolon `;` separates enum constants from methods/properties in the class body.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Leaving out `else` in `when (difficultyTier)` causes the compiler to catch any missed cases if you later add a new constant.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Exhaustive `when` without `else` turns forgotten cases into immediate compile errors.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why can `MembershipTier.valueOf(userInput)` crash in production?",
                        options = listOf(
                            "`valueOf` always returns null",
                            "Unknown or lowercase input throws `IllegalArgumentException` unless searched safely via `.entries.firstOrNull`",
                            "Enums have no names",
                            "Slow performance",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`valueOf` throws on mismatch; search `.entries.firstOrNull { it.name.equals(input, ignoreCase = true) }` safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `MembershipTier.ENTERPRISE.netAmount(200.0)` return?",
                        options = listOf("160.0", "130.0", "70.0", "200.0"),
                        correctIndices = setOf(1),
                        explanation = "35% off 200 leaves `200.0 * 0.65 = 130.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which modern Kotlin property replaces `EnumClass.values()` for iterating constants?",
                        options = listOf(".items", ".entries", ".all", ".constants"),
                        correctIndices = setOf(1),
                        explanation = "`.entries` returns an unmodifiable `EnumEntries` list without copying a fresh array each call.",
                    ),
                ),
                previousLessonId = "kt-lesson-108",
                nextLessonId = "kt-lesson-110",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 11,
            title = "enum class & Exhaustive when",
            description = "Enums with properties/methods, `.entries`, and compile-checked `when`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-06-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-110",
                moduleId = modId,
                orderIndex = 12,
                title = "object Singletons & Anonymous Object Expressions",
                shortDescription = "Create thread-safe `object` singletons natively and instantiate one-off anonymous `object :` implementations.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Declare a thread-safe Singleton directly via Kotlin's `object` declaration.",
                    "Create anonymous interface/class instances inline via `object : Interface { ... }`.",
                    "Know that `object` declarations cannot have constructors (`init` runs on first access).",
                ),
                introduction = "In Java, implementing a thread-safe Singleton required private constructors, volatile fields, and double-checked locking. Kotlin reduces the entire pattern to ONE keyword: **`object`**!",
                theory = """
                    Kotlin uses `object` in two ways:
                    1. **Object Declaration (Singleton)**: `object AppMetrics { ... }`
                       • Lazily initialized, **thread-safe** by the JVM classloader on first access!
                       • Cannot declare constructors (`class` vs `object`). Can inherit classes/interfaces (`object EmptyState : UiState`).
                    2. **Object Expression (Anonymous Class)**: `val listener = object : OnClickListener { override fun onClick() = ... }`
                       • Creates a fresh instance immediately on execution (great for multi-method interfaces where a single lambda doesn't apply!).
                """,
                definitions = listOf(
                    "object Declaration" to "A first-class Kotlin singleton instantiated lazily and thread-safely on first access.",
                    "object Expression" to "An inline anonymous object (`object : SuperType { ... }`) created on the fly.",
                ),
                syntax = """
                    object QuizStatsRegistry {
                        var attemptsRecorded: Int = 0
                            private set
                        fun record() { attemptsRecorded++ }
                    }
                """,
                syntaxSymbols = listOf(
                    "object Name" to "Thread-safe singleton declaration (no constructor allowed).",
                    "object : Interface" to "Anonymous inline class implementation expression.",
                ),
                codeTitle = "Singleton Registry & Anonymous Object Expression",
                filePath = "src/main/kotlin/level06/ObjectsAndSingletons.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    interface ProgressObserver {
                        fun onStep(step: Int)
                        fun onFinished(total: Int)
                    }

                    object GlobalConfig {
                        const val MAX_RETRY_ATTEMPTS = 3
                        var environmentName: String = "Offline"
                            private set

                        fun switchMode(mode: String) {
                            environmentName = mode
                        }
                    }

                    fun runTrackedSteps(count: Int, observer: ProgressObserver) {
                        for (s in 1..count) observer.onStep(s)
                        observer.onFinished(count)
                    }

                    fun main() {
                        println("Config max retries = ${'$'}{GlobalConfig.MAX_RETRY_ATTEMPTS}")
                        GlobalConfig.switchMode("Production")
                        println("Mode = ${'$'}{GlobalConfig.environmentName}")

                        // Anonymous object implementing a 2-method interface inline:
                        runTrackedSteps(3, object : ProgressObserver {
                            override fun onStep(step: Int) = println("  Step ${'$'}step completed")
                            override fun onFinished(total: Int) = println("All ${'$'}total steps done!")
                        })
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 define a 2-method interface (cannot be replaced by a single SAM lambda!).",
                    "Lines 6–14 declare singleton `GlobalConfig` accessed directly by class name without `()`.",
                    "Lines 27–30 construct an inline `object : ProgressObserver` implementation right at the call site.",
                ),
                expectedOutput = """
                    Config max retries = 3
                    Mode = Production
                      Step 1 completed
                      Step 2 completed
                      Step 3 completed
                    All 3 steps done!
                """,
                androidExample = """
                    // Look at CodeMaster Academy's `KotlinCurriculumCatalog`, `QuizEvaluator`, and `LessonContentBuilder` —
                    // all declared as Kotlin `object` singletons!
                """,
                realWorldUseCase = "Stateless evaluators/parsers, singleton catalogs, Android `Activity` callbacks, and sealed state objects (`object Loading : UiState`).",
                commonMistakes = listOf(
                    "Trying to write `val cfg = GlobalConfig()`—an `object` is ALREADY an instance; never invoke it with `()`!",
                    "Putting heavy mutable global state inside `object` singletons (makes unit tests leak state between tests unless reset).",
                ),
                debuggingGuide = listOf(
                    "Use `data object Loading : UiState` (Kotlin 1.9+) in sealed hierarchies so `Loading.toString()` prints cleanly as `Loading` instead of `Loading@6a1b`!",
                ),
                exerciseTitle = "Create a Singleton IdGenerator",
                exercisePrompt = "Declare `object IdGenerator` with `private var next = 1` and `fun nextId(): String` returning `\"ID-1\"`, `\"ID-2\"`...",
                exerciseStarterCode = """
                    // Declare object IdGenerator

                    fun main() {
                        println(IdGenerator.nextId())
                        println(IdGenerator.nextId())
                    }
                """,
                exerciseHint = "Increment `next++` inside `nextId()` and format `\"ID-${'$'}{next++}\"`.",
                exerciseSolution = """
                    object IdGenerator {
                        private var next = 1
                        fun nextId(): String = "ID-${'$'}{next++}"
                    }

                    fun main() {
                        println(IdGenerator.nextId())
                        println(IdGenerator.nextId())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`object Name` creates a thread-safe lazy singleton; never instantiate it with `()`.",
                    "`object : SuperType` creates an anonymous class instance inline for multi-method interfaces.",
                ),
                references = listOf("Kotlin Docs: Object Expressions and Declarations"),
                topics = listOf(
                    "object Singletons" to "Lazy, thread-safe single-instance declarations.",
                    "Anonymous object :" to "Inline interface/abstract class implementations.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you call a method `evaluate()` on `object QuizEvaluator`?",
                        options = listOf(
                            "QuizEvaluator().evaluate()",
                            "new QuizEvaluator().evaluate()",
                            "QuizEvaluator.evaluate()",
                            "QuizEvaluator::evaluate()",
                        ),
                        correctIndices = setOf(2),
                        explanation = "An `object` declaration already IS the singleton instance; access members directly by its name.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A Kotlin `object` declaration can define constructors like `object Config(val url: String)`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Singletons cannot take constructor arguments; use `init` or properties instead.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A Kotlin `object` declaration is initialized lazily and thread-safely upon first access.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. JVM static initialization guarantees thread-safe lazy instantiation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When is an anonymous `object : ProgressObserver { ... }` expression initialized?",
                        options = listOf(
                            "Lazily on first method call",
                            "Immediately when the expression executes at that line",
                            "At app startup",
                            "Never",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Object *expressions* execute and instantiate immediately where written, unlike lazy *declarations*.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What advantage does `data object Loading` have over plain `object Loading`?",
                        options = listOf(
                            "Takes constructor args",
                            "Auto-generates a clean readable `toString()` (`\"Loading\"`) and proper `equals`/`hashCode`",
                            "Runs on background threads",
                            "Allows inheritance",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`data object` prints `Loading` instead of `Loading@1a2b3c` in logs and UI tests.",
                    ),
                ),
                previousLessonId = "kt-lesson-109",
                nextLessonId = "kt-lesson-111",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 12,
            title = "object Singletons & Expressions",
            description = "Thread-safe `object` singletons, `data object`, and anonymous `object :` implementations.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-06-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-111",
                moduleId = modId,
                orderIndex = 13,
                title = "companion object, Factories & Constants",
                shortDescription = "Replace Java `static` members cleanly using `companion object` constants and named factory methods.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Declare `const val` constants and shared factory functions inside a `companion object`.",
                    "Name factory methods (`fromCents`, `createOrNull`) paired with a `private constructor`.",
                    "Understand that a `companion object` is a real object capable of implementing interfaces.",
                ),
                introduction = "Kotlin doesn't have Java's `static` keyword! Instead, constants and factory constructors belonging to a class sit cleanly inside its **`companion object`**.",
                theory = """
                    Inside `class User private constructor(...)`:
                    • `companion object { fun createGuest(): User = ... }` lets callers invoke `User.createGuest()` directly on the class name.
                    • Use `const val MAX_ITEMS = 50` for compile-time primitive/String constants.
                    • Unlike Java `static`, a `companion object` IS a real singleton object at runtime—it can even implement an interface (`companion object : Factory<User>`)!
                    • Prefer top-level `private const val` or functions when you don't need tight coupling to the class's private constructor.
                """,
                definitions = listOf(
                    "companion object" to "A singleton object tied to a class whose members are accessible via `ClassName.member`.",
                    "Factory Method" to "A descriptive static-like creation function (`fromString`, `guest`) returning class instances.",
                ),
                syntax = """
                    class Temperature private constructor(val celsius: Double) {
                        companion object {
                            const val ABSOLUTE_ZERO_C = -273.15
                            fun fromFahrenheit(f: Double): Temperature =
                                Temperature((f - 32.0) * 5.0 / 9.0)
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "companion object" to "Class-scoped singleton replacing Java `static` members.",
                    "const val" to "Compile-time inline primitive/String constant.",
                ),
                codeTitle = "Factory Companion Object with Private Constructor",
                filePath = "src/main/kotlin/level06/CompanionFactories.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class ApiToken private constructor(
                        val rawValue: String,
                        val role: String,
                    ) {
                        fun masked(): String = rawValue.take(4) + "****"

                        companion object {
                            const val MIN_LENGTH = 8

                            fun createOrNull(token: String, role: String = "LEARNER"): ApiToken? {
                                val clean = token.trim()
                                if (clean.length < MIN_LENGTH) return null
                                return ApiToken(clean, role)
                            }

                            fun guest(): ApiToken = ApiToken("GUEST0000", "GUEST")
                        }
                    }

                    fun main() {
                        println("Min token length: ${'$'}{ApiToken.MIN_LENGTH}")

                        val invalid = ApiToken.createOrNull("abc")
                        val valid = ApiToken.createOrNull("KT99887766", role = "ADMIN")
                        val guest = ApiToken.guest()

                        println("Invalid -> ${'$'}invalid")
                        println("Valid -> ${'$'}{valid?.masked()} (${'$'}{valid?.role})")
                        println("Guest -> ${'$'}{guest.masked()} (${'$'}{guest.role})")
                    }
                """,
                lineByLine = listOf(
                    "Line 1 marks `private constructor`, preventing callers from bypassing length validation.",
                    "Line 8 defines compile-time constant `MIN_LENGTH` inside `companion object`.",
                    "Lines 10–16 expose descriptive factory methods `createOrNull` (returning `null` on bad input rather than throwing) and `guest()`.",
                ),
                expectedOutput = """
                    Min token length: 8
                    Invalid -> null
                    Valid -> KT99**** (ADMIN)
                    Guest -> GUES**** (GUEST)
                """,
                androidExample = """
                    // Android Jetpack ViewModel factories & Intent argument keys (`EXTRA_LESSON_ID`) commonly live inside `companion object`!
                """,
                realWorldUseCase = "Validated value factories (`createOrNull`), Android Intent/Navigation argument keys, and domain presets (`Money.ZERO`).",
                commonMistakes = listOf(
                    "Making `const val` hold a `List` or object (`const val` only supports primitives and `String`).",
                    "Creating a `companion object` solely for private helpers inside one file where top-level `private fun` avoids instantiating a companion class.",
                ),
                debuggingGuide = listOf(
                    "Notice how pairing `private constructor` + `companion object` factory methods makes creating an invalid `ApiToken` impossible anywhere in the codebase.",
                ),
                exerciseTitle = "Create a Dollar-to-Cent Money Factory",
                exercisePrompt = "Declare `class PriceCents private constructor(val cents: Long)` with `companion object { fun ofDollars(d: Double): PriceCents }`.",
                exerciseStarterCode = """
                    class PriceCents private constructor(val cents: Long) {
                        // Add companion object with ofDollars(d: Double)
                    }

                    fun main() {
                        val p = PriceCents.ofDollars(19.99)
                        println(p.cents)
                    }
                """,
                exerciseHint = "`companion object { fun ofDollars(d: Double) = PriceCents(kotlin.math.round(d * 100).toLong()) }`.",
                exerciseSolution = """
                    class PriceCents private constructor(val cents: Long) {
                        companion object {
                            fun ofDollars(d: Double): PriceCents =
                                PriceCents(kotlin.math.round(d * 100).toLong())
                        }
                    }

                    fun main() {
                        val p = PriceCents.ofDollars(19.99)
                        println(p.cents)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`companion object` hosts class-level constants (`const val`) and readable factory methods.",
                    "Combine `private constructor` with `createOrNull` factories when construction can fail cleanly without throwing exceptions.",
                ),
                references = listOf("Kotlin Docs: Companion Objects"),
                topics = listOf(
                    "Companion Objects" to "Class-attached constants and factories replacing `static`.",
                    "Safe Factory Patterns" to "`private constructor` + `createOrNull()`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which modifier pair forces callers to use `ApiToken.createOrNull(...)` instead of `ApiToken(...)` directly?",
                        options = listOf(
                            "`open constructor`",
                            "`private constructor` + `companion object` factory",
                            "`internal class`",
                            "`abstract constructor`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "A `private constructor` restricts instantiation solely to inside the class / its `companion object`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `const val DEFAULT_ITEMS = listOf(1, 2, 3)` compiles cleanly inside a `companion object`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `const val` only supports primitives (`Int`, `Double`, `Boolean`, etc.) and `String`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Unlike Java `static` blocks, a Kotlin `companion object` can implement an `interface`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! A companion object is a real runtime singleton object.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `ApiToken.createOrNull(\"short\")` return?",
                        options = listOf("An ApiToken with \"short\"", "null", "GUEST0000", "Throws exception"),
                        correctIndices = setOf(1),
                        explanation = "`\"short\".length == 5 < MIN_LENGTH (8)`, so `createOrNull` returns `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why name a factory `fromFahrenheit(98.6)` instead of having multiple overloaded numeric constructors?",
                        options = listOf(
                            "Overloaded constructors don't work in Kotlin",
                            "Explicit method names clarify units (`Celsius` vs `Fahrenheit`) so callers never confuse values",
                            "Saves memory",
                            "Faster arithmetic",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Named factories self-document units and semantics even when parameter types (`Double`) match.",
                    ),
                ),
                previousLessonId = "kt-lesson-110",
                nextLessonId = "kt-lesson-112",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 13,
            title = "companion object & Factories",
            description = "Class constants, `private constructor` + factory methods, and static replacements.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-06-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-112",
                moduleId = modId,
                orderIndex = 14,
                title = "Nested vs inner Classes & Memory Safety",
                shortDescription = "Understand Kotlin's safe nested-by-default classes vs `inner class` holding a reference to `this@Outer`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Contrast plain `class Nested` (static, holds NO outer reference) with `inner class` (holds implicit `this@Outer`).",
                    "Prevent Android `Activity` / `Fragment` memory leaks caused by unnecessary `inner` classes.",
                    "Access outer members explicitly with qualified `this@Outer`.",
                ),
                introduction = "In Java, a class written inside another class silently captured a hidden reference to the outer class—a notorious source of Android `Activity` memory leaks! Kotlin flipped the default to keep nested classes safe and detached unless you explicitly write **`inner`**.",
                theory = """
                    • **Plain Nested Class** (`class Inner` inside `class Outer`):
                      - Holds **ZERO reference** to `Outer`.
                      - Cannot access `Outer`'s instance properties.
                      - Instantiated via `Outer.Inner()` directly!
                    • **`inner class`** (`inner class Sub` inside `class Outer`):
                      - Holds an implicit reference to a specific `Outer` instance.
                      - Can read/modify `Outer` properties (disambiguate with `this@Outer`).
                      - Instantiated via an instance: `outerInstance.Sub()`.
                """,
                definitions = listOf(
                    "Nested Class" to "A class declared inside another class without the `inner` keyword; independent of any outer instance.",
                    "inner class" to "A nested class retaining an explicit reference (`this@Outer`) to an enclosing outer instance.",
                ),
                syntax = """
                    class CourseShell(val title: String) {
                        class StaticMetadata(val version: Int) // no outer reference
                        inner class LiveSession {
                            fun label() = "Session in ${'$'}{this@CourseShell.title}"
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "inner class" to "Opt-in keyword linking nested instances to an enclosing outer instance.",
                    "this@Outer" to "Qualified reference to the enclosing outer class instance.",
                ),
                codeTitle = "Detached Nested Config vs Instance-Bound inner Class",
                filePath = "src/main/kotlin/level06/NestedVsInnerClasses.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class Classroom(val roomCode: String) {
                        // Safe nested class: holds NO reference to any Classroom instance
                        data class SeatSpec(val rows: Int, val cols: Int) {
                            fun totalSeats(): Int = rows * cols
                        }

                        // inner class: bound to a specific Classroom instance
                        inner class AttendanceBell {
                            fun ring(): String = "Bell ringing in room ${'$'}{this@Classroom.roomCode}!"
                        }
                    }

                    fun main() {
                        // Nested class instantiated WITHOUT a Classroom object:
                        val spec = Classroom.SeatSpec(rows = 5, cols = 6)
                        println("Seat capacity: ${'$'}{spec.totalSeats()}")

                        // inner class REQUIRES an outer Classroom instance:
                        val labA = Classroom("LAB-302")
                        val bell = labA.AttendanceBell()
                        println(bell.ring())
                    }
                """,
                lineByLine = listOf(
                    "Lines 3–5 define a static-like nested `SeatSpec` usable without creating a `Classroom`.",
                    "Lines 8–10 define `inner class AttendanceBell` accessing `roomCode` via `this@Classroom`.",
                    "Lines 15–21 show the instantiation syntax difference: `Classroom.SeatSpec(...)` vs `labA.AttendanceBell()`.",
                ),
                expectedOutput = """
                    Seat capacity: 30
                    Bell ringing in room LAB-302!
                """,
                androidExample = """
                    // In Android RecyclerView Adapters / ViewModels:
                    // Keep ViewHolders plain `class` (NOT `inner`) unless they truly need Adapter state, avoiding accidental Context/Activity leaks!
                """,
                realWorldUseCase = "Nested UI State sub-classes (`ProfileUiState.Header`), Builder patterns, and iterators (`inner class`).",
                commonMistakes = listOf(
                    "Marking every nested class `inner` when it never touches `Outer` properties (wastes a pointer and risks retaining destroyed Android screens in memory!).",
                    "Trying to call `Outer.Inner()` when `Inner` was marked `inner`.",
                ),
                debuggingGuide = listOf(
                    "If a nested class compiles fine WITHOUT `inner`, never add `inner`!",
                ),
                exerciseTitle = "Qualified Outer Access in inner Class",
                exercisePrompt = "Write `class Deck(val name: String) { inner class Card(val title: String) { fun describe() = ... } }` returning `\"<title> from <name>\"`.",
                exerciseStarterCode = """
                    class Deck(val name: String) {
                        inner class Card(val title: String) {
                            fun describe(): String = ""
                        }
                    }

                    fun main() {
                        val c = Deck("Kotlin OOP").Card("Inner Classes")
                        println(c.describe())
                    }
                """,
                exerciseHint = "`\"\$title from ${'$'}{this@Deck.name}\"`.",
                exerciseSolution = """
                    class Deck(val name: String) {
                        inner class Card(val title: String) {
                            fun describe(): String = "${'$'}title from ${'$'}{this@Deck.name}"
                        }
                    }

                    fun main() {
                        val c = Deck("Kotlin OOP").Card("Inner Classes")
                        println(c.describe())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin nested classes are detached by default (safe from hidden outer memory references).",
                    "Use `inner class` ONLY when the child strictly needs access to the parent instance via `this@Outer`.",
                ),
                references = listOf("Kotlin Docs: Nested and Inner Classes"),
                topics = listOf(
                    "Nested Classes (Default)" to "Zero outer-instance coupling (`Outer.Nested()`).",
                    "inner Classes" to "Qualified `this@Outer` access and Android leak awareness.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "By default, does a plain class declared inside `class Outer` hold a reference to an `Outer` instance?",
                        options = listOf(
                            "Yes, always",
                            "No—Kotlin nested classes hold NO outer reference unless marked `inner`",
                            "Only if `Outer` is `open`",
                            "Only for `data class`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin reverses Java's default: nested classes are static/detached unless marked `inner`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "How do you instantiate `SeatSpec` declared as a plain nested class inside `Classroom`?",
                        options = listOf(
                            "Classroom(\"A\").SeatSpec(5, 6)",
                            "Classroom.SeatSpec(5, 6)",
                            "SeatSpec(5, 6)",
                            "new Classroom.SeatSpec(5, 6)",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Plain nested classes require no outer instance: call `Classroom.SeatSpec(...)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Unnecessary `inner` classes inside Android Activities or async callbacks can hold references to closed UI instances, causing memory leaks.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Avoiding `inner` when outer state isn't needed keeps memory clean.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you disambiguate `Outer`'s `title` inside `inner class Child(val title: String)`?",
                        options = listOf("super.title", "outer.title", "this@Outer.title", "parent.title"),
                        correctIndices = setOf(2),
                        explanation = "Qualified `this@Outer` selects the enclosing outer instance.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `Classroom.AttendanceBell()` fail to compile when `AttendanceBell` is an `inner class`?",
                        options = listOf(
                            "`AttendanceBell` has no constructor",
                            "An `inner class` requires an actual `Classroom` instance (`labA.AttendanceBell()`)",
                            "Missing `private`",
                            "Needs `object`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Every `inner` instance must attach to an outer instance.",
                    ),
                ),
                previousLessonId = "kt-lesson-111",
                nextLessonId = "kt-lesson-113",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 14,
            title = "Nested vs inner Classes",
            description = "Static-by-default nested classes, `inner class`, and Android memory safety.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-06-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-113",
                moduleId = modId,
                orderIndex = 15,
                title = "Object Composition & Project: Library Management System",
                shortDescription = "Build collaborating multi-object systems ('Has-A' relationships) with Project 3: Library Management System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 18,
                objectives = listOf(
                    "Model real-world systems by composing focused classes (`Book`, `Member`, `LoanRecord`, `Library`).",
                    "Keep business rules inside the owning domain aggregate rather than scattered in `main()`.",
                    "Build Project 3: Library Management System handling borrowing, copy limits, and returns.",
                ),
                introduction = "Real software isn't 1 mega-class—it's small, focused objects collaborating cleanly! In a **Library Management System**, a `Library` *has* `LibraryBook` copies and `LibraryMember` accounts connected via explicit checkout/return methods.",
                theory = """
                    Object Composition ('Has-A') connects small specialists:
                    • `LibraryBook` tracks `isbn`, `title`, `totalCopies`, and `availableCopies`.
                    • `LibraryMember` tracks `memberId`, `name`, and borrowed ISBNs (capped at `maxBorrowLimit = 3`).
                    • `LibraryCatalog` coordinates checkouts and returns safely across both objects so counts stay consistent!
                """,
                definitions = listOf(
                    "Composition (Has-A)" to "Building complex objects out of collaborating simpler objects rather than deep inheritance.",
                    "Aggregate Coordinator" to "A coordinating object (`LibraryCatalog`) preserving consistency across related child objects (`Book`, `Member`).",
                ),
                syntax = """
                    class LibraryCatalog {
                        private val books = mutableMapOf<String, LibraryBook>()
                        private val members = mutableMapOf<String, LibraryMember>()
                    }
                """,
                syntaxSymbols = listOf(
                    "mutableMapOf<Id, Entity>" to "Fast O(1) lookup index for domain aggregates.",
                ),
                codeTitle = "Practical Project 3: Library Management System",
                filePath = "src/main/kotlin/level06/LibraryManagementSystem.kt",
                projectSetupNotes = "Standalone multi-class OOP Kotlin file.",
                sourceCode = """
                    class LibraryBook(
                        val isbn: String,
                        val title: String,
                        val totalCopies: Int,
                    ) {
                        var availableCopies: Int = totalCopies
                            private set

                        init {
                            require(totalCopies > 0) { "Total copies must be positive" }
                        }

                        fun checkoutCopy(): Boolean {
                            if (availableCopies <= 0) return false
                            availableCopies--
                            return true
                        }

                        fun returnCopy(): Boolean {
                            if (availableCopies >= totalCopies) return false
                            availableCopies++
                            return true
                        }
                    }

                    class LibraryMember(val memberId: String, val name: String, val borrowLimit: Int = 2) {
                        private val borrowedIsbns = mutableListOf<String>()

                        fun canBorrow(isbn: String): Boolean =
                            borrowedIsbns.size < borrowLimit && isbn !in borrowedIsbns

                        fun recordBorrow(isbn: String) { borrowedIsbns.add(isbn) }
                        fun recordReturn(isbn: String): Boolean = borrowedIsbns.remove(isbn)
                        fun activeLoans(): List<String> = borrowedIsbns.toList()
                    }

                    class LibraryManager {
                        private val catalog = mutableMapOf<String, LibraryBook>()
                        private val members = mutableMapOf<String, LibraryMember>()

                        fun addBook(book: LibraryBook) { catalog[book.isbn] = book }
                        fun registerMember(member: LibraryMember) { members[member.memberId] = member }

                        fun borrowBook(memberId: String, isbn: String): String {
                            val member = members[memberId] ?: return "Error: Member not found"
                            val book = catalog[isbn] ?: return "Error: Book not found"
                            if (!member.canBorrow(isbn)) return "Denied: Borrow limit reached or duplicate book"
                            if (!book.checkoutCopy()) return "Denied: Out of stock for '${'$'}{book.title}'"

                            member.recordBorrow(isbn)
                            return "Success: ${'$'}{member.name} borrowed '${'$'}{book.title}'"
                        }

                        fun returnBook(memberId: String, isbn: String): String {
                            val member = members[memberId] ?: return "Error: Member not found"
                            val book = catalog[isbn] ?: return "Error: Book not found"
                            if (!member.recordReturn(isbn)) return "Denied: Member did not borrow '${'$'}{book.title}'"
                            book.returnCopy()
                            return "Returned: '${'$'}{book.title}' (available=${'$'}{book.availableCopies}/${'$'}{book.totalCopies})"
                        }
                    }

                    fun main() {
                        val lib = LibraryManager()
                        lib.addBook(LibraryBook("ISBN-1", "Kotlin in Action", totalCopies = 1))
                        lib.addBook(LibraryBook("ISBN-2", "Clean Code", totalCopies = 2))
                        lib.registerMember(LibraryMember("M-01", "Kavya"))
                        lib.registerMember(LibraryMember("M-02", "Dev"))

                        println(lib.borrowBook("M-01", "ISBN-1"))
                        println(lib.borrowBook("M-02", "ISBN-1")) // Out of stock!
                        println(lib.returnBook("M-01", "ISBN-1"))
                        println(lib.borrowBook("M-02", "ISBN-1")) // Now available!
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–24 encapsulate copy counts inside `LibraryBook` (`checkoutCopy` / `returnCopy`).",
                    "Lines 26–35 encapsulate per-member loan caps and duplicate checks inside `LibraryMember`.",
                    "Lines 37–59 compose books and members inside `LibraryManager`, verifying both member eligibility AND book stock before mutating either!",
                ),
                expectedOutput = """
                    Success: Kavya borrowed 'Kotlin in Action'
                    Denied: Out of stock for 'Kotlin in Action'
                    Returned: 'Kotlin in Action' (available=1/1)
                    Success: Dev borrowed 'Kotlin in Action'
                """,
                androidExample = null,
                realWorldUseCase = "Library portals, equipment checkout apps, hotel room booking engines, and course enrollment managers.",
                commonMistakes = listOf(
                    "Decrementing `book.availableCopies` BEFORE checking `member.canBorrow(isbn)`, leaving book stock lost if the member is blocked!",
                    "Checking out the same ISBN twice without tracking which member holds it.",
                ),
                debuggingGuide = listOf(
                    "Validate ALL preconditions (`member exists`, `book exists`, `member.canBorrow`, `availableCopies > 0`) BEFORE performing any state mutation.",
                ),
                exerciseTitle = "Search Available Books in LibraryManager",
                exercisePrompt = "Write `fun availableTitles(): List<String>` on `LibraryManager` returning titles of books with `availableCopies > 0`.",
                exerciseStarterCode = """
                    // In LibraryManager:
                    // fun availableTitles(): List<String>
                """,
                exerciseHint = "`catalog.values.filter { it.availableCopies > 0 }.map { it.title }`.",
                exerciseSolution = """
                    fun availableTitles(): List<String> =
                        catalog.values.filter { it.availableCopies > 0 }.map { it.title }
                """,
                miniProject = "Practical Project 3: Extend `LibraryManager` with overdue tracking (`LoanRecord(isbn, memberId, dueDay)`) and `listMemberLoans(memberId)`.",
                summary = listOf(
                    "Composition connects focused single-responsibility classes cleanly.",
                    "Always verify all preconditions across composed objects before mutating state.",
                ),
                references = listOf("Kotlin Docs: Classes & Object Collaboration"),
                topics = listOf(
                    "Object Composition" to "Connecting `LibraryBook`, `LibraryMember`, and `LibraryManager`.",
                    "Library Management System" to "Atomic multi-object borrow/return coordination.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "When `M-02` tries to borrow `ISBN-1` (1 copy) while `M-01` still holds it, what happens?",
                        options = listOf(
                            "Borrow succeeds with -1 copies",
                            "Returns `Denied: Out of stock for 'Kotlin in Action'` leaving copies at 0",
                            "Throws exception",
                            "Forces `M-01` to return",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`book.checkoutCopy()` returns `false` when `availableCopies <= 0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What bug happens if `borrowBook` calls `book.checkoutCopy()` BEFORE checking `member.canBorrow(isbn)`?",
                        options = listOf(
                            "Compile error",
                            "If `member.canBorrow` fails, a book copy is decremented even though the member never received it!",
                            "Member gets 2 books",
                            "Nothing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Always check all guards before mutating any state.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `LibraryBook` owning `availableCopies` (`private set`) prevents callers from inflating copies above `totalCopies`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `returnCopy()` checks `if (availableCopies >= totalCopies) return false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What relationship connects `LibraryManager` to `LibraryBook`?",
                        options = listOf("Inheritance ('Is-A')", "Composition ('Has-A')", "Recursion", "Inline expansion"),
                        correctIndices = setOf(1),
                        explanation = "`LibraryManager` *has* `LibraryBook` instances rather than inheriting from `LibraryBook`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why return `borrowedIsbns.toList()` from `activeLoans()` instead of `borrowedIsbns`?",
                        options = listOf(
                            "Sorts strings",
                            "Returns an immutable snapshot so external callers cannot add/remove loans behind `LibraryMember`'s back",
                            "Converts to Set",
                            "Required by `MutableList`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Defensive copying preserves invariant control inside `LibraryMember`.",
                    ),
                ),
                previousLessonId = "kt-lesson-112",
                nextLessonId = "kt-lesson-114",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 15,
            title = "Composition & Library Management System",
            description = "Has-A object collaboration and Practical Project 3: Library Management System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module16(): CourseModule {
        val modId = "kt-level-06-module-16"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-114",
                moduleId = modId,
                orderIndex = 16,
                title = "Immutable Models & Project: Shopping Cart Object Model",
                shortDescription = "Compare mutable vs immutable domain snapshots while building Project 6: Shopping Cart Object Model.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 17,
                objectives = listOf(
                    "Compare in-place mutable object models with immutable `data class` transformation models.",
                    "Explain why Jetpack Compose & `StateFlow` strongly favor immutable snapshots (`copy`).",
                    "Build Project 6: Shopping Cart Object Model with add, remove, quantity update, coupon, and totals.",
                ),
                introduction = "When a Compose UI listens to `StateFlow<ShoppingCart>`, mutating a `MutableList` in place gives `StateFlow` the *exact same object reference*, so the UI won't even recompose! Immutable `data class` snapshots fix this completely.",
                theory = """
                    **Mutable Model** vs **Immutable Value Snapshot**:
                    • Mutable `cart.addItem(...)` changes internal lists in place (fine for local backend loops, risky for concurrent UI state!).
                    • **Immutable `ShoppingCart`**: `val nextCart = cart.addItem(item)` returns a **brand-new `ShoppingCart`** leaving `cart` untouched!
                    • Benefits:
                      1. Automatic `StateFlow` change detection & Compose smart recomposition!
                      2. Effortless Undo / History stacks (`val history = listOf(cart1, cart2)`).
                      3. Thread safety—readers never crash with `ConcurrentModificationException`.
                """,
                definitions = listOf(
                    "Immutable Object Model" to "A model whose properties (`val`) and lists (`List`) never change after creation; updates produce a new copy.",
                ),
                syntax = """
                    data class ShoppingCart(val items: List<CartItem> = emptyList()) {
                        fun addItem(newItem: CartItem): ShoppingCart = copy(items = items + newItem)
                    }
                """,
                syntaxSymbols = listOf(
                    "copy(items = ...)" to "Produces an updated immutable snapshot safely.",
                ),
                codeTitle = "Practical Project 6: Immutable Shopping Cart Object Model",
                filePath = "src/main/kotlin/level06/ShoppingCartModel.kt",
                projectSetupNotes = "Standalone immutable OOP model ready for Compose `StateFlow`.",
                sourceCode = """
                    data class CartItem(
                        val productId: String,
                        val title: String,
                        val unitPrice: Double,
                        val quantity: Int = 1,
                    ) {
                        init {
                            require(unitPrice >= 0.0) { "Negative price invalid" }
                            require(quantity > 0) { "Quantity must be >= 1" }
                        }

                        val subtotal: Double get() = unitPrice * quantity
                    }

                    data class ShoppingCart(
                        val items: List<CartItem> = emptyList(),
                        val discountPercent: Double = 0.0,
                    ) {
                        val itemCount: Int get() = items.sumOf { it.quantity }
                        val rawSubtotal: Double get() = items.sumOf { it.subtotal }
                        val discountAmount: Double get() = rawSubtotal * (discountPercent.coerceIn(0.0, 90.0) / 100.0)
                        val payableTotal: Double get() = rawSubtotal - discountAmount

                        fun addOrIncrement(newItem: CartItem): ShoppingCart {
                            val existing = items.firstOrNull { it.productId == newItem.productId }
                            val updatedList = if (existing == null) {
                                items + newItem
                            } else {
                                items.map { item ->
                                    if (item.productId == newItem.productId) {
                                        item.copy(quantity = item.quantity + newItem.quantity)
                                    } else item
                                }
                            }
                            return copy(items = updatedList)
                        }

                        fun removeProduct(productId: String): ShoppingCart =
                            copy(items = items.filterNot { it.productId == productId })

                        fun applyDiscount(percent: Double): ShoppingCart =
                            copy(discountPercent = percent.coerceIn(0.0, 90.0))
                    }

                    fun main() {
                        val v1 = ShoppingCart()
                        val v2 = v1
                            .addOrIncrement(CartItem("P1", "Kotlin Handbook", 40.0, 1))
                            .addOrIncrement(CartItem("P2", "Mechanical Keycap Set", 25.0, 2))
                            .addOrIncrement(CartItem("P1", "Kotlin Handbook", 40.0, 1)) // merges qty -> 2!
                            .applyDiscount(10.0)

                        println("v1 (original still empty) count = ${'$'}{v1.itemCount}")
                        println("v2 count=${'$'}{v2.itemCount} | raw=$${'$'}{v2.rawSubtotal} | discount=$${'$'}{v2.discountAmount} | total=$${'$'}{v2.payableTotal}")
                        val v3 = v2.removeProduct("P2")
                        println("v3 after removing P2 -> total=$${'$'}{v3.payableTotal}, items=${'$'}{v3.items.map { it.title + \" x\" + it.quantity }}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–13 model immutable `CartItem` with `init` validation and computed `subtotal`.",
                    "Lines 15–23 compute cart totals dynamically from `items` and `discountPercent`.",
                    "Lines 25–36 merge quantities for matching `productId` or append new items, returning a fresh `ShoppingCart`.",
                    "Lines 46–55 prove `v1` stays intact while `v2` and `v3` evolve cleanly as distinct snapshots.",
                ),
                expectedOutput = """
                    v1 (original still empty) count = 0
                    v2 count=4 | raw=$130.0 | discount=$13.0 | total=$117.0
                    v3 after removing P2 -> total=$72.0, items=[Kotlin Handbook x2]
                """,
                androidExample = """
                    // Directly compatible with Android ViewModel + Jetpack Compose:
                    // private val _cart = MutableStateFlow(ShoppingCart())
                    // fun onAdd(item: CartItem) { _cart.update { it.addOrIncrement(item) } }
                """,
                realWorldUseCase = "Compose MVI/MVVM UI state, e-commerce checkouts, undo/redo editors, and concurrent pipelines.",
                commonMistakes = listOf(
                    "Forgetting to assign the return value (`cart.addOrIncrement(item)` without `cart = ...`) on immutable models.",
                    "Inserting duplicate `CartItem` rows for the same `productId` instead of incrementing quantity cleanly.",
                ),
                debuggingGuide = listOf(
                    "With immutable models, every state transition returns a new object—if UI didn't update, verify `_state.update { it.method(...) }` captured the new instance!",
                ),
                exerciseTitle = "Add clearCart() and updateQuantity()",
                exercisePrompt = "Write `fun clear(): ShoppingCart` resetting `items = emptyList()` and `discountPercent = 0.0`.",
                exerciseStarterCode = """
                    // Inside ShoppingCart:
                    // fun clear(): ShoppingCart
                """,
                exerciseHint = "`return ShoppingCart()` (or `copy(items = emptyList(), discountPercent = 0.0)`).",
                exerciseSolution = """
                    fun clear(): ShoppingCart = ShoppingCart()
                """,
                miniProject = "Practical Project 6: Wrap `ShoppingCart` inside a `CartUndoController` storing a `List<ShoppingCart>` history stack with `undo()`!",
                summary = listOf(
                    "Immutable `data class` snapshots power clean Undo, thread safety, and Compose `StateFlow` updates.",
                    "Always store or emit the newly returned snapshot from immutable transition methods.",
                ),
                references = listOf("Android Docs: StateFlow and Unidirectional Data Flow"),
                topics = listOf(
                    "Mutable vs Immutable Models" to "Why UI state and concurrent domains prefer immutable `.copy()` snapshots.",
                    "Shopping Cart Object Model" to "Merging quantities, removing items, coupons, and totals.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `StateFlow` + Jetpack Compose strongly prefer immutable `ShoppingCart` snapshots over mutating a `MutableList` inside one cart object?",
                        options = listOf(
                            "`MutableList` doesn't exist in Android",
                            "Mutating in place keeps the same object reference (`==`), so `StateFlow` skips emitting UI updates!",
                            "Immutable classes take 0 memory",
                            "`copy()` runs on GPU",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`StateFlow` deduplicates equal emissions; returning a new immutable `ShoppingCart` guarantees distinct state detection.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `main()`, why is `v1.itemCount` still `0` after `v2 = v1.addOrIncrement(...)`?",
                        options = listOf(
                            "Adding failed",
                            "`addOrIncrement` returns a NEW `ShoppingCart` leaving `v1` completely unmodified",
                            "`v1` cleared itself",
                            "Quantity was 0",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Immutability guarantees old snapshots remain unchanged.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is `v3.payableTotal` after removing `P2` from `v2` (`Kotlin Handbook x2` @ $40, 10% discount)?",
                        options = listOf("80.0", "72.0", "117.0", "36.0"),
                        correctIndices = setOf(1),
                        explanation = "`2 * 40.0 = 80.0`; minus 10% (`8.0`) = `$72.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: When adding `P1` twice via `addOrIncrement`, `ShoppingCart` merges the quantities into 1 line item (`x2`) instead of duplicating `P1`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Matching `productId` updates the existing `CartItem`'s quantity cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if a developer writes `val c = ShoppingCart(); c.addOrIncrement(item); println(c.itemCount)`?",
                        options = listOf(
                            "Prints 1",
                            "Prints `0` because `c.addOrIncrement(item)` returned a new cart that was discarded!",
                            "Compile error",
                            "Crashes",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Capture the returned snapshot: `val updated = c.addOrIncrement(item)`.",
                    ),
                ),
                previousLessonId = "kt-lesson-113",
                nextLessonId = "kt-lesson-115",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 16,
            title = "Immutable Models & Shopping Cart",
            description = "Mutable vs immutable `data class` snapshots and Project 6: Shopping Cart Object Model.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
