package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level6ContentPart1 {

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
        val modId = "kt-level-06-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-099",
                moduleId = modId,
                orderIndex = 1,
                title = "OOP Philosophy & The Four Pillars",
                shortDescription = "Shift from scattered variables and parallel lists to cohesive domain objects built on Encapsulation, Inheritance, Polymorphism, and Abstraction.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Understand why scattered primitive lists break down as software scales.",
                    "Define all four OOP pillars: Encapsulation, Inheritance, Polymorphism, and Abstraction.",
                    "Spot real-world Android and backend domain objects (`Course`, `BankAccount`, `Transaction`).",
                ),
                introduction = "Imagine managing 500 students using separate `names: List<String>`, `ages: List<Int>`, and `gpas: List<Double>`. Sorting one list while forgetting another corrupts every record! Object-Oriented Programming (OOP) bundles data and valid operations together into cohesive **objects**.",
                theory = """
                    OOP models software around collaborating domain entities built on **Four Pillars**:
                    1. **Encapsulation**: Hiding internal state (`private var balance`) and exposing only safe, validated operations (`deposit()`, `withdraw()`).
                    2. **Abstraction**: Exposing *what* an object can do (`PaymentGateway.charge()`) while hiding *how* it works internally.
                    3. **Inheritance**: Sharing common structure and contracts (`open class Vehicle` -> `Car`, `Truck`).
                    4. **Polymorphism**: Treating different concrete objects uniformly through a shared supertype (`employee.calculatePay()`).
                """,
                definitions = listOf(
                    "Encapsulation" to "Bundling state and behavior together while hiding internal invariants behind controlled APIs.",
                    "Abstraction" to "Highlighting essential capabilities via contracts (`interface` / `abstract class`) while hiding implementation mechanics.",
                    "Inheritance" to "Deriving specialized subtypes from a shared base type (`:` syntax).",
                    "Polymorphism" to "Allowing one shared type reference to invoke type-specific behavior at runtime.",
                ),
                syntax = """
                    class CourseBadge(val title: String, var progressPercent: Int) {
                        fun isCompleted(): Boolean = progressPercent >= 100
                    }
                """,
                syntaxSymbols = listOf(
                    "class" to "Blueprint defining state (properties) and behavior (methods).",
                ),
                codeTitle = "Replacing Parallel Lists with a Cohesive Domain Object",
                filePath = "src/main/kotlin/level06/OopPhilosophy.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class LearnerProfile(
                        val name: String,
                        private var completedLessons: Int,
                    ) {
                        fun completeNextLesson() {
                            completedLessons++
                        }

                        fun summary(): String = "${'$'}name -> ${'$'}completedLessons lessons completed"
                    }

                    fun main() {
                        val aarav = LearnerProfile("Aarav", 98)
                        aarav.completeNextLesson()
                        println(aarav.summary())
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–4 bundle `name` and private `completedLessons` inside one `LearnerProfile` unit.",
                    "Lines 5–7 mutate `completedLessons` strictly through controlled `completeNextLesson()` behavior.",
                    "Lines 13–15 instantiate and interact with `aarav` without touching raw fields.",
                ),
                expectedOutput = """
                    Aarav -> 99 lessons completed
                """,
                androidExample = """
                    // Look at CodeMaster Academy's own `CurriculumModels.kt`:
                    // `Course`, `CourseLevel`, `CourseModule`, `CourseLesson`, and `LessonQuiz` are pure OOP domain classes!
                """,
                realWorldUseCase = "Modeling users, bank accounts, shopping carts, vehicles, employees, and Android UI state holders.",
                commonMistakes = listOf(
                    "Turning classes into passive 'anemic' bags of public `var` fields without protecting invariants.",
                    "Using inheritance everywhere before mastering clean composition and encapsulation.",
                ),
                debuggingGuide = listOf(
                    "Ask two design questions per class: (1) What state must never become invalid? (2) What actions belong on this concept?",
                ),
                exerciseTitle = "Identify the Four Pillars",
                exercisePrompt = "Create a tiny `class Timer(private var seconds: Int = 0)` with `tick()` and `read(): Int` demonstrating encapsulation.",
                exerciseStarterCode = """
                    // Create class Timer with private var seconds

                    fun main() {
                        val t = Timer()
                        t.tick()
                        t.tick()
                        println(t.read())
                    }
                """,
                exerciseHint = "Increment `seconds++` inside `tick()` and return `seconds` in `read()`.",
                exerciseSolution = """
                    class Timer(private var seconds: Int = 0) {
                        fun tick() { seconds++ }
                        fun read(): Int = seconds
                    }

                    fun main() {
                        val t = Timer()
                        t.tick()
                        t.tick()
                        println(t.read())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "OOP unifies state and behavior around four pillars: Encapsulation, Abstraction, Inheritance, Polymorphism.",
                    "Classes replace fragile parallel arrays/lists with self-protecting domain models.",
                ),
                references = listOf("Kotlin Docs: Classes and Objects"),
                topics = listOf(
                    "OOP Motivation" to "Cohesive domain objects vs scattered variables.",
                    "The Four OOP Pillars" to "Encapsulation, Abstraction, Inheritance, Polymorphism.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which OOP pillar focuses on hiding internal state (`private var`) and exposing validated methods?",
                        options = listOf("Polymorphism", "Encapsulation", "Inheritance", "Recursion"),
                        correctIndices = setOf(1),
                        explanation = "Encapsulation protects internal state invariants behind controlled public methods.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all four fundamental pillars of Object-Oriented Programming:",
                        options = listOf("Encapsulation", "Abstraction", "Inheritance", "Polymorphism"),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "Encapsulation, Abstraction, Inheritance, and Polymorphism form the four OOP pillars.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `LearnerProfile`, making `completedLessons` `private` prevents external callers from setting `aarav.completedLessons = -50`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Only controlled methods inside `LearnerProfile` can modify `completedLessons`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which pillar lets a list `List<Employee>` call `employee.calculatePay()` and run different logic for `FullTime` vs `Contractor`?",
                        options = listOf("Encapsulation", "Polymorphism", "Operator overloading", "Tail recursion"),
                        correctIndices = setOf(1),
                        explanation = "Polymorphism dispatches the appropriate concrete subtype behavior at runtime.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `aarav.summary()` print after `val aarav = LearnerProfile(\"Aarav\", 98); aarav.completeNextLesson()`?",
                        options = listOf(
                            "Aarav -> 98 lessons completed",
                            "Aarav -> 99 lessons completed",
                            "Aarav -> 100 lessons completed",
                            "Compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`98` increments by `1` to `99`.",
                    ),
                ),
                previousLessonId = "kt-lesson-098",
                nextLessonId = "kt-lesson-100",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 1,
            title = "OOP Philosophy & Four Pillars",
            description = "Overview of Encapsulation, Abstraction, Inheritance, and Polymorphism.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-06-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-100",
                moduleId = modId,
                orderIndex = 2,
                title = "Classes, Objects & Instantiation",
                shortDescription = "Distinguish class blueprints from live object instances in memory (no `new` keyword in Kotlin!).",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Contrast a `class` definition (blueprint) from an `object instance` (runtime data).",
                    "Instantiate Kotlin objects directly without a `new` keyword.",
                    "Confirm that separate instances maintain independent state.",
                ),
                introduction = "An architectural blueprint for a house is NOT a house—you can build 50 independent houses from 1 blueprint. In Kotlin, a `class` is the blueprint and each `Book(...)` call creates an independent object instance.",
                theory = """
                    • **Class**: Compile-time blueprint defining properties and functions.
                    • **Instance (Object)**: Runtime allocation created by calling `ClassName(...)`—Kotlin has **NO `new` keyword**!
                    • Modifying a `var` property on `courseA` leaves `courseB` completely untouched because each instance owns its own state on the heap.
                    • Empty classes without a body can omit braces altogether: `class EmptyMarker`.
                """,
                definitions = listOf(
                    "Class" to "A type template declaring properties (state) and functions (behavior).",
                    "Object Instance" to "A concrete runtime realization of a class created by invoking its constructor.",
                ),
                syntax = """
                    class Notebook(val title: String, var pagesUsed: Int = 0) {
                        fun writePages(count: Int) { pagesUsed += count }
                    }
                    val n1 = Notebook("Kotlin Notes") // No `new` keyword!
                """,
                syntaxSymbols = listOf(
                    "ClassName(...)" to "Instantiates a class directly without Java's `new` keyword.",
                ),
                codeTitle = "Creating Independent Object Instances from One Class Blueprint",
                filePath = "src/main/kotlin/level06/ClassesAndInstances.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class CourseTracker(val courseName: String, var lessonsDone: Int = 0) {
                        fun markLessonDone() {
                            lessonsDone++
                        }

                        fun statusLine(): String = "${'$'}courseName: ${'$'}lessonsDone completed"
                    }

                    fun main() {
                        val kotlinTrack = CourseTracker("Kotlin OOP")
                        val composeTrack = CourseTracker("Jetpack Compose", lessonsDone = 5)

                        kotlinTrack.markLessonDone()
                        kotlinTrack.markLessonDone()

                        println(kotlinTrack.statusLine())
                        println(composeTrack.statusLine())
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–7 define the `CourseTracker` blueprint.",
                    "Lines 10–11 instantiate two separate objects without `new`.",
                    "Lines 13–14 advance ONLY `kotlinTrack`, leaving `composeTrack.lessonsDone` at `5`.",
                ),
                expectedOutput = """
                    Kotlin OOP: 2 completed
                    Jetpack Compose: 5 completed
                """,
                androidExample = null,
                realWorldUseCase = "Instantiating UI models, network clients, audio players, and database entities.",
                commonMistakes = listOf(
                    "Writing `new CourseTracker(...)` from Java habit—`new` does not exist in Kotlin and causes a syntax error.",
                    "Confusing class names (`PascalCase`) with instance variable names (`camelCase`).",
                ),
                debuggingGuide = listOf(
                    "Remember: multiple variables (`val a = x; val b = x`) can point to the SAME object instance unless you construct a separate object (`CourseTracker(...)`).",
                ),
                exerciseTitle = "Instantiate Two Independent Counters",
                exercisePrompt = "Create `class StepCounter(val label: String, var steps: Int = 0)` with `add(n: Int)`, instantiate two counters, and increment only one.",
                exerciseStarterCode = """
                    // Declare StepCounter class

                    fun main() {
                        val morning = StepCounter("Morning")
                        val evening = StepCounter("Evening")
                        morning.add(1500)
                        println("${'$'}{morning.label}=${'$'}{morning.steps}, ${'$'}{evening.label}=${'$'}{evening.steps}")
                    }
                """,
                exerciseHint = "`fun add(n: Int) { if (n > 0) steps += n }`.",
                exerciseSolution = """
                    class StepCounter(val label: String, var steps: Int = 0) {
                        fun add(n: Int) {
                            if (n > 0) steps += n
                        }
                    }

                    fun main() {
                        val morning = StepCounter("Morning")
                        val evening = StepCounter("Evening")
                        morning.add(1500)
                        println("${'$'}{morning.label}=${'$'}{morning.steps}, ${'$'}{evening.label}=${'$'}{evening.steps}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin instantiates classes directly with `ClassName(...)`—no `new` keyword.",
                    "Each instance manages its own separate property state.",
                ),
                references = listOf("Kotlin Docs: Creating Instances of Classes"),
                topics = listOf(
                    "Class Blueprint vs Instance" to "Type template vs runtime memory allocation.",
                    "Zero-Boilerplate Instantiation" to "No `new` keyword and default constructor args.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How do you create an instance of `class Car(val model: String)` in Kotlin?",
                        options = listOf(
                            "new Car(\"Civic\")",
                            "Car.create(\"Civic\")",
                            "Car(\"Civic\")",
                            "alloc Car(\"Civic\")",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Kotlin omits the `new` keyword and calls `Car(...)` directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `kotlinTrack.markLessonDone()` modifies `composeTrack.lessonsDone` because they share the same class.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Every instance owns its own independent fields in memory.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `val a = StepCounter(\"A\"); val b = a; b.steps = 50; println(a.steps)` print?",
                        options = listOf("0", "50", "Compile error", "null"),
                        correctIndices = setOf(1),
                        explanation = "`a` and `b` reference the EXACT same object instance, so mutating via `b` is visible via `a`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What naming convention does Kotlin use for class declarations?",
                        options = listOf("snake_case", "PascalCase (UpperCamelCase)", "ALL_CAPS", "camelCase"),
                        correctIndices = setOf(1),
                        explanation = "Classes use `PascalCase` (`CourseTracker`), while variables/functions use `camelCase`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can an empty marker class be written simply as `class EmptyMarker` without `{}`?",
                        options = listOf(
                            "Braces are optional when a class has no body members",
                            "Kotlin forbids empty `{}`",
                            "It turns into an interface",
                            "It becomes abstract",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Kotlin lets bodyless classes omit `{}` cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-099",
                nextLessonId = "kt-lesson-101",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 2,
            title = "Classes, Objects & Instantiation",
            description = "Class blueprints, independent runtime instances, and no `new` keyword.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-06-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-101",
                moduleId = modId,
                orderIndex = 3,
                title = "Properties, Backing Fields & Custom Accessors",
                shortDescription = "Replace verbose Java getter/setter boilerplate with Kotlin properties, custom `get()`/`set()`, and `field`.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Contrast Kotlin properties with Java's manual private-field + `getX()`/`setX()` pairs.",
                    "Write custom `get()` and `set(value)` accessors safely using `field`.",
                    "Avoid infinite getter/setter recursion (`StackOverflowError`).",
                ),
                introduction = "In Java, every field required tedious `getAge()` and `setAge()` boilerplate. Kotlin gives every class property built-in accessors—while letting you intercept reads/writes with custom `get()` and `set(value)` whenever validation is needed!",
                theory = """
                    A Kotlin property (`val` or `var`) uses uniform `obj.prop` access syntax while generating getter/setter bytecode automatically.
                    • Inside a custom `get()` or `set(value)`, the special identifier **`field`** accesses the underlying stored backing field directly!
                    • **CRITICAL BUG**: Writing `var age: Int = 0; set(value) { age = value }` calls the setter recursively until **`StackOverflowError`**! Always write `field = value` inside `set(value)`.
                    • **Kotlin rule**: A backing field is generated ONLY if at least one default accessor exists OR a custom accessor references `field`.
                """,
                definitions = listOf(
                    "Property" to "A class member exposing `val`/`var` syntax backed by generated or custom `get()`/`set()` accessors.",
                    "Backing Field (`field`)" to "Contextual identifier inside `get()`/`set()` referencing the underlying memory slot without triggering recursive accessor calls.",
                ),
                syntax = """
                    var volume: Int = 50
                        set(value) {
                            field = value.coerceIn(0, 100)
                        }
                """,
                syntaxSymbols = listOf(
                    "field" to "Directly reads/writes the property's backing memory without re-invoking get/set.",
                    "private set" to "Allows public reads while restricting writes to inside the class.",
                ),
                codeTitle = "Custom Setter Clamping & Backing Field Validation",
                filePath = "src/main/kotlin/level06/PropertiesAndBackingFields.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class Thermostat(initialCelsius: Double) {
                        var targetCelsius: Double = initialCelsius.coerceIn(10.0, 35.0)
                            set(value) {
                                field = value.coerceIn(10.0, 35.0)
                            }

                        var unitTag: String = "celsius"
                            get() = field.uppercase()
                            set(value) {
                                field = value.trim()
                            }
                    }

                    fun main() {
                        val thermo = Thermostat(22.0)
                        println("Initial: ${'$'}{thermo.targetCelsius} ${'$'}{thermo.unitTag}")

                        thermo.targetCelsius = 99.0 // Clamped safely by custom setter!
                        println("After setting 99.0: ${'$'}{thermo.targetCelsius}")

                        thermo.targetCelsius = 5.0
                        println("After setting 5.0: ${'$'}{thermo.targetCelsius}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–5 intercept every assignment `thermo.targetCelsius = x` and clamp `field` safely inside `10.0..35.0`.",
                    "Lines 7–11 customize both getter (uppercase formatting) and setter (whitespace trimming) via `field`.",
                    "Lines 18–21 test upper and lower clamping automatically.",
                ),
                expectedOutput = """
                    Initial: 22.0 CELSIUS
                    After setting 99.0: 35.0
                    After setting 5.0: 10.0
                """,
                androidExample = null,
                realWorldUseCase = "Clamping audio volume/brightness sliders, normalizing trimmed strings, and firing change notifications on setters.",
                commonMistakes = listOf(
                    "Writing `targetCelsius = value.coerceIn(...)` instead of `field = ...` inside `set(value)` -> infinite recursion crash!",
                    "Using a custom `set` on a `val` (read-only `val` properties can only have `get()`, never `set()`).",
                ),
                debuggingGuide = listOf(
                    "If assigning a property throws `StackOverflowError`, inspect its `set(value)` block immediately for accidental self-assignment instead of `field = ...`.",
                ),
                exerciseTitle = "Clamped Progress Property",
                exercisePrompt = "Declare `class DownloadState { var percent: Int = 0 ... }` whose setter clamps `value` into `0..100` using `field`.",
                exerciseStarterCode = """
                    class DownloadState {
                        var percent: Int = 0
                            set(value) {
                                // Assign clamped value to field
                            }
                    }

                    fun main() {
                        val d = DownloadState()
                        d.percent = 140
                        println(d.percent)
                    }
                """,
                exerciseHint = "`field = value.coerceIn(0, 100)`.",
                exerciseSolution = """
                    class DownloadState {
                        var percent: Int = 0
                            set(value) {
                                field = value.coerceIn(0, 100)
                            }
                    }

                    fun main() {
                        val d = DownloadState()
                        d.percent = 140
                        println(d.percent)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin properties replace manual getter/setter pairs cleanly.",
                    "Inside custom `get()`/`set(value)`, always reference `field` instead of the property name itself.",
                ),
                references = listOf("Kotlin Docs: Properties — Getters and Setters"),
                topics = listOf(
                    "Property Accessors" to "Custom `get()` and `set(value)` semantics.",
                    "Backing Fields" to "Preventing infinite recursion with `field`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens when `var score = 0; set(value) { score = value.coerceIn(0, 100) }` runs `obj.score = 50`?",
                        options = listOf(
                            "Sets score to 50",
                            "Infinite setter recursion crashing with `StackOverflowError` because `score = ...` invokes `set` again!",
                            "Compile error",
                            "Ignored",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Inside `set(value)`, always assign `field = ...`, never `score = ...`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Can a `val` property have a custom `set(value)` accessor?",
                        options = listOf("Yes", "No, `val` only supports `get()`", "Only in `data class`", "Only if `private`"),
                        correctIndices = setOf(1),
                        explanation = "`val` properties are read-only and cannot be reassigned.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `Thermostat(50.0)`, the initializer `initialCelsius.coerceIn(10.0, 35.0)` runs directly, whereas custom `set` intercepts later assignments.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Property initializers assign the backing field directly without invoking `set(value)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "If `thermo.unitTag = \"  kelvin  \"`, what does `thermo.unitTag` return?",
                        options = listOf("  kelvin  ", "kelvin", "KELVIN", "CELSIUS"),
                        correctIndices = setOf(2),
                        explanation = "`set` stores `\"kelvin\"` trimmed, and `get()` returns `field.uppercase()` -> `\"KELVIN\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does adding `private set` below `var count: Int = 0` allow?",
                        options = listOf(
                            "Nobody can read `count`",
                            "External callers can read `obj.count`, while only methods inside the class can modify `count`",
                            "Disables `get()`",
                            "Makes `count` immutable everywhere",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`private set` is a foundational Kotlin encapsulation idiom.",
                    ),
                ),
                previousLessonId = "kt-lesson-100",
                nextLessonId = "kt-lesson-102",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 3,
            title = "Properties & Backing Fields",
            description = "Custom getters/setters, `field`, clamping invariants, and `private set`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-06-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-102",
                moduleId = modId,
                orderIndex = 4,
                title = "Computed Properties vs Methods & val/var Discipline",
                shortDescription = "Use fieldless computed properties (`val area get() = w * h`) instead of stale redundant stored fields.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Declare fieldless computed properties whose values stay automatically consistent.",
                    "Apply official Kotlin guidelines deciding between a computed `val` property and a `fun` method.",
                    "Understand how `private set` pairs with `val` to protect state.",
                ),
                introduction = "If `Rectangle` stores `width`, `height`, AND `var area`, changing `width` leaves `area` stale and lying! A **computed property** derives `area` on the fly with zero extra memory slot.",
                theory = """
                    `val area: Double get() = width * height`
                    • Takes **0 bytes** of backing-field storage (no `field` referenced!).
                    • Never goes out of sync when `width` or `height` changes.

                    **Kotlin Style Rule — Computed `val` Property vs `fun` Method:**
                    • Use a **property** (`val isEmpty`, `val totalPrice`) when it is cheap (O(1) / fast), throws no surprises, has zero side effects, and describes an attribute of the object.
                    • Use a **function** (`fun fetchFromNetwork()`, `fun calculateComplexReport()`) when it mutates state, performs I/O, allocates heavily, or performs slow work!
                """,
                definitions = listOf(
                    "Computed Property" to "A `val` property with a custom `get()` that calculates its value dynamically without allocating a backing field.",
                ),
                syntax = """
                    class Rectangle(val width: Double, val height: Double) {
                        val area: Double get() = width * height
                        val isSquare: Boolean get() = width == height
                    }
                """,
                syntaxSymbols = listOf(
                    "val prop get() =" to "Fieldless derived property evaluated on every read.",
                ),
                codeTitle = "Zero-Field Computed Properties on Domain Models",
                filePath = "src/main/kotlin/level06/ComputedProperties.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class QuizAttemptSummary(
                        val correctCount: Int,
                        val totalQuestions: Int,
                        val passingPercent: Int = 70,
                    ) {
                        val accuracyPercent: Int
                            get() = if (totalQuestions <= 0) 0 else (correctCount * 100) / totalQuestions

                        val isPassed: Boolean
                            get() = accuracyPercent >= passingPercent
                    }

                    fun main() {
                        val attempt1 = QuizAttemptSummary(correctCount = 4, totalQuestions = 5)
                        println("Attempt 1: ${'$'}{attempt1.accuracyPercent}% | Passed=${'$'}{attempt1.isPassed}")

                        val attempt2 = QuizAttemptSummary(correctCount = 3, totalQuestions = 5)
                        println("Attempt 2: ${'$'}{attempt2.accuracyPercent}% | Passed=${'$'}{attempt2.isPassed}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 6–10 declare two computed properties (`accuracyPercent` and `isPassed`) requiring zero backing fields.",
                    "Line 10 composes `isPassed` cleanly from `accuracyPercent`.",
                    "Lines 14–18 read both derived attributes naturally like fields.",
                ),
                expectedOutput = """
                    Attempt 1: 80% | Passed=true
                    Attempt 2: 60% | Passed=false
                """,
                androidExample = """
                    // Real CodeMaster Academy model (`CurriculumModels.kt` uses computed properties!):
                    // val Course.totalLessons: Int get() = authoredLessons.size
                    // val CourseLesson.hasQuiz: Boolean get() = quiz != null && quiz.questions.isNotEmpty()
                """,
                realWorldUseCase = "Shopping cart subtotals, quiz pass/fail flags, UI state derived booleans (`isSubmitEnabled`), and bounding box dimensions.",
                commonMistakes = listOf(
                    "Putting an expensive DB query or network call inside a property `get()` (callers expect property reads to be fast and cheap!).",
                    "Storing derived fields like `var total` manually alongside `items` instead of computing `items.sumOf { ... }`.",
                ),
                debuggingGuide = listOf(
                    "Ask: 'Could reading this property surprise a caller with slow I/O, mutation, or exceptions?' If yes, make it a `fun`, not a property.",
                ),
                exerciseTitle = "Add Computed Total to LineItem",
                exercisePrompt = "Add `val lineTotal: Double get() = unitPrice * quantity` to `class LineItem(val name: String, val unitPrice: Double, var quantity: Int)`.",
                exerciseStarterCode = """
                    class LineItem(val name: String, val unitPrice: Double, var quantity: Int) {
                        // Add computed property lineTotal
                    }

                    fun main() {
                        val item = LineItem("USB Cable", 12.5, 3)
                        println(item.lineTotal)
                    }
                """,
                exerciseHint = "`val lineTotal: Double get() = unitPrice * quantity`.",
                exerciseSolution = """
                    class LineItem(val name: String, val unitPrice: Double, var quantity: Int) {
                        val lineTotal: Double get() = unitPrice * quantity
                    }

                    fun main() {
                        val item = LineItem("USB Cable", 12.5, 3)
                        println(item.lineTotal)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Computed properties (`val x get() = ...`) consume zero backing-field memory and stay always consistent.",
                    "Reserve properties for cheap, side-effect-free attributes; use functions for actions or heavy work.",
                ),
                references = listOf("Kotlin Coding Conventions: Properties vs Functions"),
                topics = listOf(
                    "Computed Properties" to "Fieldless dynamic `get()` derivations.",
                    "Property vs Function Guidelines" to "Fast pure reads vs stateful/expensive methods.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `val area: Double get() = width * height` allocates a separate `area` backing field inside each `Rectangle` object.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Because `field` is never referenced, no backing field is generated.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which operation belongs as a `fun` method rather than a `val` computed property?",
                        options = listOf(
                            "`val isEmpty: Boolean`",
                            "`fun saveToDatabase(): Boolean`",
                            "`val fullName: String`",
                            "`val itemCount: Int`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Database I/O has side effects and latency, so it must be a `fun`, never a property.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "If `item.quantity` changes from `2` to `4` on `LineItem(\"Book\", 100.0, 2)`, what does `item.lineTotal` return?",
                        options = listOf("200.0 (stale)", "400.0", "0.0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Computed getters recalculate dynamically on every access -> `400.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `val isPassed` superior to storing `var isPassed` manually inside `QuizAttemptSummary`?",
                        options = listOf(
                            "Prevents `isPassed` from ever drifting out of sync with `correctCount` / `passingPercent`",
                            "Makes JSON invalid",
                            "Allows mutation",
                            "Required by `Int`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Derived properties eliminate stale-state synchronization bugs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why shouldn't `val fullName = \"\$first \$last\"` be used as a plain stored initializer if `first` and `last` are mutable `var`s?",
                        options = listOf(
                            "Compile error",
                            "Stored `val fullName` evaluates ONCE at construction and ignores future updates to `first` or `last`—use `get() =` instead!",
                            "Strings can't concatenate",
                            "Uses too much CPU",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Without `get()`, a `val` caches its construction-time snapshot forever.",
                    ),
                ),
                previousLessonId = "kt-lesson-101",
                nextLessonId = "kt-lesson-103",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 4,
            title = "Computed Properties vs Methods",
            description = "Fieldless `get()` derivations and deciding between properties and functions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-06-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-103",
                moduleId = modId,
                orderIndex = 5,
                title = "Primary Constructors & init Validation Blocks",
                shortDescription = "Declare compact primary constructors with `val`/`var` properties and enforce invariants inside `init { }`.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Declare properties directly inside the primary constructor header.",
                    "Understand exact execution order of property initializers and `init { ... }` blocks.",
                    "Enforce non-negotiable constructor invariants using `require(...)`.",
                ),
                introduction = "A valid `CourseOrder` should NEVER exist with `quantity = -3` or `title = \"\"`! Kotlin's primary constructor + `init` block guarantees invalid objects are rejected the instant creation is attempted.",
                theory = """
                    1. Parameters in `class Student(val id: String, var name: String)` become **class properties** immediately (`val`/`var`). Parameters without `val`/`var` (`rawTitle: String`) are available ONLY in property initializers and `init` blocks!
                    2. Execution order during instantiation:
                       • Top-to-bottom interleaved execution of **property initializers** AND **`init { ... }` blocks** in exact source order!
                    3. Guarding with `require(condition) { \"message\" }` throws `IllegalArgumentException` immediately so broken objects never enter your system.
                """,
                definitions = listOf(
                    "Primary Constructor" to "The main constructor declared right inside the class header (`class User(...)`).",
                    "init Block" to "An initialization block executed immediately during primary construction to validate or normalize arguments.",
                ),
                syntax = """
                    class Enrollment(
                        val studentId: String,
                        rawCourseCode: String,
                    ) {
                        val courseCode: String = rawCourseCode.trim().uppercase()

                        init {
                            require(studentId.isNotBlank()) { "studentId cannot be blank" }
                            require(courseCode.isNotBlank()) { "courseCode cannot be blank" }
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "init { ... }" to "Runs automatically during primary construction in declaration order.",
                    "require(cond)" to "Validates constructor arguments, throwing `IllegalArgumentException` if false.",
                ),
                codeTitle = "Constructor Property Normalization & init Invariant Guards",
                filePath = "src/main/kotlin/level06/PrimaryConstructorAndInit.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class CourseVoucher(
                        rawCode: String,
                        val discountPercent: Int,
                    ) {
                        val normalizedCode: String = rawCode.trim().uppercase()

                        init {
                            require(normalizedCode.length >= 4) {
                                "Voucher code '${'$'}normalizedCode' must be at least 4 characters"
                            }
                            require(discountPercent in 1..80) {
                                "Discount ${'$'}discountPercent% must be within 1..80%"
                            }
                            println("Created valid voucher: ${'$'}normalizedCode (-${'$'}discountPercent%)")
                        }
                    }

                    fun main() {
                        val v1 = CourseVoucher("  kotlin25 ", 25)
                        println("Normalized property: ${'$'}{v1.normalizedCode}")

                        try {
                            CourseVoucher("NO", 150)
                        } catch (e: IllegalArgumentException) {
                            println("Rejected invalid voucher: ${'$'}{e.message}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 2 keeps `rawCode` without `val` because we only want the trimmed/uppercased `normalizedCode` stored.",
                    "Line 5 runs BEFORE `init` (source order!), normalizing `rawCode`.",
                    "Lines 7–15 enforce length and percentage bounds using `require(...)`.",
                    "Lines 22–26 demonstrate catching invalid construction safely.",
                ),
                expectedOutput = """
                    Created valid voucher: KOTLIN25 (-25%)
                    Normalized property: KOTLIN25
                    Rejected invalid voucher: Voucher code 'NO' must be at least 4 characters
                """,
                androidExample = null,
                realWorldUseCase = "Validating domain IDs, non-negative prices, email value objects, and date ranges at construction time.",
                commonMistakes = listOf(
                    "Putting `init { ... }` BEFORE a property `val normalizedCode = ...` that `init` tries to read—Kotlin initializes top-to-bottom, so referencing a below-declared property fails!",
                    "Forgetting `val`/`var` on a primary constructor parameter and wondering why `obj.paramName` doesn't exist.",
                ),
                debuggingGuide = listOf(
                    "Keep `init` blocks AFTER any derived properties they inspect so initialization order stays bug-free.",
                ),
                exerciseTitle = "Validate Positive Product Price in init",
                exercisePrompt = "Create `class Product(val sku: String, val price: Double)` whose `init` block uses `require(price > 0.0)` and `require(sku.isNotBlank())`.",
                exerciseStarterCode = """
                    class Product(val sku: String, val price: Double) {
                        // Add init validation
                    }

                    fun main() {
                        val p = Product("KB-01", 49.99)
                        println("${'$'}{p.sku}: $${'$'}{p.price}")
                    }
                """,
                exerciseHint = "Add `init { require(sku.isNotBlank()); require(price > 0.0) }`.",
                exerciseSolution = """
                    class Product(val sku: String, val price: Double) {
                        init {
                            require(sku.isNotBlank()) { "SKU required" }
                            require(price > 0.0) { "Price must be positive" }
                        }
                    }

                    fun main() {
                        val p = Product("KB-01", 49.99)
                        println("${'$'}{p.sku}: $${'$'}{p.price}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Primary constructors declare properties directly via `val`/`var`.",
                    "Property initializers and `init` blocks execute top-to-bottom in source order—validate invariants early with `require`.",
                ),
                references = listOf("Kotlin Docs: Constructors & Init Blocks"),
                topics = listOf(
                    "Primary Constructor Properties" to "`val`/`var` vs constructor-only parameters.",
                    "Initialization Order & Guards" to "Top-to-bottom `init` execution and `require` checks.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `class Box(width: Int, val height: Int)`, which can be accessed outside via `box.height` / `box.width`?",
                        options = listOf(
                            "Both `width` and `height`",
                            "Only `height` (`width` is a constructor parameter, not a property)",
                            "Only `width`",
                            "Neither",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Only constructor parameters prefixed with `val` or `var` become member properties.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Property initializers and `init` blocks run in the exact top-to-bottom order they appear in the class body.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Kotlin executes initializers and `init` blocks strictly in source order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which exception does `require(price > 0)` throw when `price == -10.0`?",
                        options = listOf("NullPointerException", "IllegalStateException", "IllegalArgumentException", "IndexOutOfBoundsException"),
                        correctIndices = setOf(2),
                        explanation = "`require(...)` signals invalid arguments via `IllegalArgumentException`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `CourseVoucher(\"  vip50 \", 50).normalizedCode` hold?",
                        options = listOf("  vip50 ", "vip50", "VIP50", "Throws exception"),
                        correctIndices = setOf(2),
                        explanation = "`trim().uppercase()` converts it to `\"VIP50\"` (length 5 >= 4).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why might putting `init { println(label.length) }` ABOVE `val label = raw.trim()` fail?",
                        options = listOf(
                            "`init` cannot print strings",
                            "`label` is declared below `init`, so it is uninitialized when `init` runs!",
                            "`trim()` isn't allowed in classes",
                            "Missing `constructor` keyword",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Declare `val label` above any `init` block that reads it.",
                    ),
                ),
                previousLessonId = "kt-lesson-102",
                nextLessonId = "kt-lesson-104",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 5,
            title = "Primary Constructors & init Blocks",
            description = "Constructor properties, initialization order, and `require` invariant guards.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-06-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-104",
                moduleId = modId,
                orderIndex = 6,
                title = "Secondary Constructors & Delegation (this(...))",
                shortDescription = "Write secondary constructors with `: this(...)` delegation and know when default parameters are cleaner.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Declare a secondary `constructor(...) : this(...)` delegating to the primary constructor.",
                    "Know exact execution order: primary + `init` runs BEFORE secondary constructor body.",
                    "Prefer default parameters or factory functions over unnecessary secondary constructors.",
                ),
                introduction = "While default parameters eliminate 90% of constructor overloads, occasionally you need an alternate input format—such as constructing an `Invoice` from either `(amountCents: Long)` or `(dollarsText: String)`.",
                theory = """
                    Rules for Secondary Constructors:
                    1. Always declared inside the class body using `constructor(...)`.
                    2. If the class has a primary constructor, EVERY secondary constructor MUST delegate to it (directly or indirectly) via **`: this(...)`**!
                    3. Execution order:
                       `Primary Constructor -> init blocks -> Secondary Constructor body`.
                    4. Secondary constructors CANNOT declare `val`/`var` properties directly in their parameter list.
                """,
                definitions = listOf(
                    "Secondary Constructor" to "An auxiliary `constructor(...)` inside a class body delegating via `: this(...)`.",
                    "Constructor Delegation" to "Forwarding arguments from a secondary constructor to the primary constructor using `: this(...)`.",
                ),
                syntax = """
                    class MoneyAmount(val cents: Long, val currency: String = "USD") {
                        constructor(dollars: Double, currency: String = "USD") : this(
                            cents = kotlin.math.round(dollars * 100).toLong(),
                            currency = currency,
                        )
                    }
                """,
                syntaxSymbols = listOf(
                    "constructor(...) : this(...)" to "Secondary constructor delegating to primary constructor.",
                ),
                codeTitle = "Primary + Secondary Constructor Delegation & Execution Order",
                filePath = "src/main/kotlin/level06/SecondaryConstructors.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    class CourseSession(
                        val courseCode: String,
                        val durationMinutes: Int,
                    ) {
                        init {
                            require(durationMinutes > 0) { "Duration must be positive" }
                            println("1. init ran for ${'$'}courseCode (${'$'}durationMinutes min)")
                        }

                        // Secondary constructor converting hours -> minutes:
                        constructor(courseCode: String, hours: Double) : this(
                            courseCode = courseCode,
                            durationMinutes = (hours * 60).toInt(),
                        ) {
                            println("2. secondary constructor finished for ${'$'}hours hrs")
                        }
                    }

                    fun main() {
                        val s1 = CourseSession("KT-101", 45)
                        println("s1 = ${'$'}{s1.courseCode}: ${'$'}{s1.durationMinutes}m")

                        val s2 = CourseSession("KT-202", 1.5)
                        println("s2 = ${'$'}{s2.courseCode}: ${'$'}{s2.durationMinutes}m")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–8 define the canonical primary constructor and invariant guard inside `init`.",
                    "Lines 11–16 convert decimal `hours` into integer minutes and delegate to primary `: this(...)`.",
                    "Line 23 triggers `init` FIRST (step 1), then the secondary constructor body (step 2).",
                ),
                expectedOutput = """
                    1. init ran for KT-101 (45 min)
                    s1 = KT-101: 45m
                    1. init ran for KT-202 (90 min)
                    2. secondary constructor finished for 1.5 hrs
                    s2 = KT-202: 90m
                """,
                androidExample = """
                    // Classic Android custom View constructors often use secondary constructors (`Context`, `AttributeSet`)!
                """,
                realWorldUseCase = "Unit-conversion constructors (`hours` vs `minutes`, `dollars` vs `cents`) and Android View/Java interop.",
                commonMistakes = listOf(
                    "Writing a secondary constructor when a simple default parameter on the primary constructor works cleanly.",
                    "Putting `val` inside `constructor(val x: Int)`—secondary constructors cannot declare properties.",
                ),
                debuggingGuide = listOf(
                    "Notice why Kotlin forces `: this(...)`: it guarantees your `init` validation runs no matter WHICH constructor was called!",
                ),
                exerciseTitle = "Add String-Parsing Secondary Constructor",
                exercisePrompt = "Add a secondary constructor `constructor(rawPair: String)` to `class GridPoint(val x: Int, val y: Int)` that splits `\"3,7\"` via `:` delegation.",
                exerciseStarterCode = """
                    class GridPoint(val x: Int, val y: Int) {
                        // Add secondary constructor parsing "x,y"
                    }

                    fun main() {
                        val p = GridPoint("3,7")
                        println("(${'$'}{p.x}, ${'$'}{p.y})")
                    }
                """,
                exerciseHint = "Split `rawPair.split(\",\")`, trim, `.toInt()`, and call `: this(...)`.",
                exerciseSolution = """
                    class GridPoint(val x: Int, val y: Int) {
                        constructor(rawPair: String) : this(
                            x = rawPair.substringBefore(',').trim().toInt(),
                            y = rawPair.substringAfter(',').trim().toInt(),
                        )
                    }

                    fun main() {
                        val p = GridPoint("3,7")
                        println("(${'$'}{p.x}, ${'$'}{p.y})")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Secondary constructors must delegate to the primary constructor via `: this(...)`.",
                    "`init` runs BEFORE the secondary constructor body—keeping invariant validation unified.",
                ),
                references = listOf("Kotlin Docs: Secondary Constructors"),
                topics = listOf(
                    "Secondary Constructor Syntax" to "`constructor(...) : this(...)` delegation.",
                    "Execution Order" to "Primary + `init` before secondary constructor body.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When instantiating via a secondary constructor, in what order do `init` and the secondary body run?",
                        options = listOf(
                            "Secondary body first, then `init`",
                            "`init` block runs FIRST (after primary delegation), then the secondary body runs",
                            "Only the secondary body runs (`init` is skipped)",
                            "Order is undefined",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Delegation executes the primary constructor and all `init` blocks before entering the secondary constructor body.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `class User(val name: String) { constructor(val age: Int) : this(\"Anon\") }` fail to compile?",
                        options = listOf(
                            "`this` is invalid",
                            "Secondary constructor parameters cannot declare `val` or `var`",
                            "Missing `init`",
                            "Only one constructor is allowed",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Only primary constructor parameters may carry `val`/`var`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: If all optional variations simply omit arguments with defaults, a primary constructor with default values is cleaner than secondary constructors.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Idiomatic Kotlin avoids secondary constructors whenever default arguments suffice.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `CourseSession(\"KT-202\", 1.5).durationMinutes` evaluate to?",
                        options = listOf("1", "60", "90", "150"),
                        correctIndices = setOf(2),
                        explanation = "`(1.5 * 60).toInt() = 90` minutes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does Kotlin require every secondary constructor to delegate to `: this(...)` when a primary constructor exists?",
                        options = listOf(
                            "Saves disk space",
                            "Guarantees all primary property initializers and `init` invariants always execute cleanly",
                            "Speeds up JSON parsing",
                            "Required by `String`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Mandatory delegation ensures no object bypasses class-level initialization invariants.",
                    ),
                ),
                previousLessonId = "kt-lesson-103",
                nextLessonId = "kt-lesson-105",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 6,
            title = "Secondary Constructors & Delegation",
            description = "Secondary constructors, `: this(...)` delegation, and `init` ordering.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-06-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-105",
                moduleId = modId,
                orderIndex = 7,
                title = "Member Methods & Project: Student Management System",
                shortDescription = "Design cohesive instance methods using `this` cleanly while building Project 1: Student Management System.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Implement member methods that read/update instance state safely.",
                    "Use `this` appropriately only when disambiguating parameter shadowing.",
                    "Build Project 1: Student Management System with grade calculation and roster management.",
                ),
                introduction = "A domain class without meaningful methods is just a passive struct. In our **Student Management System**, `Student` manages its own subject marks and average, while `StudentRegistry` manages enrollment, search, and top performers.",
                theory = """
                    Member functions belong on a class when they operate directly on its encapsulated state:
                    • `student.recordScore("Kotlin", 92)` updates validated map entries.
                    • `student.averageScore()` derives GPA/percentage cleanly without duplicating formulas in callers.
                    • `this` keyword refers to the current receiver instance—omit `this.` unless a parameter shadows a property (`this.name = name`).
                """,
                definitions = listOf(
                    "Member Method" to "A function defined inside a class operating on that instance's properties via implicit `this`.",
                    "Shadowing" to "When a local parameter shares the same identifier as a class property, requiring `this.prop` to disambiguate.",
                ),
                syntax = """
                    class Student(val id: String, var name: String) {
                        fun rename(name: String) {
                            this.name = name.trim() // `this.` resolves shadowing
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "this.member" to "Explicit reference to current object instance property/method.",
                ),
                codeTitle = "Practical Project 1: Student Management System",
                filePath = "src/main/kotlin/level06/StudentManagementSystem.kt",
                projectSetupNotes = "Standalone OOP Kotlin file.",
                sourceCode = """
                    class Student(
                        val rollId: String,
                        val name: String,
                    ) {
                        private val subjectMarks = mutableMapOf<String, Int>()

                        fun recordMark(subject: String, score: Int) {
                            require(subject.isNotBlank()) { "Subject cannot be blank" }
                            require(score in 0..100) { "Score ${'$'}score must be in 0..100" }
                            subjectMarks[subject.trim()] = score
                        }

                        fun averageScore(): Double =
                            if (subjectMarks.isEmpty()) 0.0 else subjectMarks.values.average()

                        fun grade(): String {
                            val avg = averageScore()
                            return when {
                                avg >= 90 -> "A+"
                                avg >= 80 -> "A"
                                avg >= 70 -> "B"
                                avg >= 60 -> "C"
                                else -> "Needs Work"
                            }
                        }

                        fun transcriptLine(): String =
                            "[${'$'}rollId] ${'$'}name | Subjects=${'$'}{subjectMarks.size} | Avg=${'$'}{"%.1f".format(averageScore())}% | Grade=${'$'}{grade()}"
                    }

                    class StudentDirectory {
                        private val students = mutableMapOf<String, Student>()

                        fun enroll(student: Student): Boolean {
                            if (students.containsKey(student.rollId)) return false
                            students[student.rollId] = student
                            return true
                        }

                        fun findById(rollId: String): Student? = students[rollId]

                        fun topPerformer(): Student? = students.values.maxByOrNull { it.averageScore() }

                        fun printRoster() {
                            println("=== Student Management Roster (${'$'}{students.size}) ===")
                            students.values.forEach { println("  " + it.transcriptLine()) }
                        }
                    }

                    fun main() {
                        val directory = StudentDirectory()
                        val s1 = Student("S-101", "Ananya").apply {
                            recordMark("Kotlin", 95)
                            recordMark("OOP", 91)
                        }
                        val s2 = Student("S-102", "Rohan").apply {
                            recordMark("Kotlin", 78)
                            recordMark("OOP", 84)
                        }

                        directory.enroll(s1)
                        directory.enroll(s2)
                        directory.printRoster()
                        println("Top Performer: ${'$'}{directory.topPerformer()?.name}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–28 model `Student` owning its private `subjectMarks` map, validation, average calculation, and grade formatting.",
                    "Lines 30–47 model `StudentDirectory` indexing enrolled students by unique `rollId`, preventing duplicates.",
                    "Lines 50–64 enroll two students, inspect the formatted roster, and query `topPerformer()`.",
                ),
                expectedOutput = """
                    === Student Management Roster (2) ===
                      [S-101] Ananya | Subjects=2 | Avg=93.0% | Grade=A+
                      [S-102] Rohan | Subjects=2 | Avg=81.0% | Grade=A
                    Top Performer: Ananya
                """,
                androidExample = null,
                realWorldUseCase = "School/LMS portals, enterprise employee directories, and course progress trackers.",
                commonMistakes = listOf(
                    "Exposing `val subjectMarks = mutableMapOf<String, Int>()` as `public`, allowing callers to insert negative `-500` scores directly and bypass validation!",
                    "Forgetting to check duplicate IDs when enrolling into a directory.",
                ),
                debuggingGuide = listOf(
                    "Keep `MutableMap` and `MutableList` state strictly `private`; expose either controlled methods (`recordMark`) or read-only snapshots (`toMap()`).",
                ),
                exerciseTitle = "Add Subject Count Guard to Student",
                exercisePrompt = "Add `fun hasPassedAll(passScore: Int = 50): Boolean` to `Student` returning `true` when `subjectMarks` is non-empty and all scores are `>= passScore`.",
                exerciseStarterCode = """
                    // In Student:
                    // fun hasPassedAll(passScore: Int = 50): Boolean
                """,
                exerciseHint = "`subjectMarks.isNotEmpty() && subjectMarks.values.all { it >= passScore }`.",
                exerciseSolution = """
                    fun hasPassedAll(passScore: Int = 50): Boolean =
                        subjectMarks.isNotEmpty() && subjectMarks.values.all { it >= passScore }
                """,
                miniProject = "Practical Project 1: Extend `StudentDirectory` with `removeById(rollId)` and `passingStudents()` methods.",
                summary = listOf(
                    "Cohesive classes protect their mutable collections privately and expose clean domain methods.",
                    "`this` disambiguates shadowed parameter names cleanly.",
                ),
                references = listOf("Kotlin Docs: Functions & Member Scope"),
                topics = listOf(
                    "Cohesive Member Methods" to "Validating and computing directly inside the owning class.",
                    "Student Management System" to "Two-class collaboration (`Student` + `StudentDirectory`).",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why is `subjectMarks` declared `private` inside `Student`?",
                        options = listOf(
                            "Kotlin forbids public maps",
                            "Forces callers through `recordMark(...)` so invalid scores like `-10` or `150` are rejected",
                            "Makes lookup faster",
                            "Required for `mutableMapOf`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Encapsulating the map guarantees every inserted score passes `require(score in 0..100)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `directory.enroll(Student(\"S-101\", \"Duplicate\"))` return if `S-101` is already enrolled?",
                        options = listOf("true", "false", "Throws exception", "Overwrites Ananya silently"),
                        correctIndices = setOf(1),
                        explanation = "`if (students.containsKey(student.rollId)) return false` rejects duplicate IDs cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Inside a member function, `this.` is required every time you access a property of the class.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. `this.` is implicit and only needed when a local parameter shares the same name (shadowing).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What does `topPerformer()` return on an empty `StudentDirectory`?",
                        options = listOf("Throws NoSuchElementException", "null", "A blank Student", "0.0"),
                        correctIndices = setOf(1),
                        explanation = "`maxByOrNull` safely returns `null` when the collection is empty.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `recordMark(\"Math\", 105)` is called on `Student`?",
                        options = listOf(
                            "Stores 105",
                            "Clamps to 100",
                            "Throws `IllegalArgumentException` from `require(score in 0..100)`",
                            "Returns false",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Out-of-range marks fail fast with a clear diagnostic message.",
                    ),
                ),
                previousLessonId = "kt-lesson-104",
                nextLessonId = "kt-lesson-106",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 7,
            title = "Member Methods & Student Management System",
            description = "Class methods, `this` disambiguation, and Practical Project 1: Student Management System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-06-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-106",
                moduleId = modId,
                orderIndex = 8,
                title = "Visibility Modifiers & Bank Account System",
                shortDescription = "Master `public`, `private`, `protected`, and `internal` visibility while building Project 2: Bank Account Management System.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Distinguish Kotlin's four visibility modifiers (`public`, `private`, `protected`, `internal`).",
                    "Understand how `internal` restricts access to the same Gradle module (vs package-private in Java).",
                    "Build Project 2: Bank Account Management System protecting balance invariants.",
                ),
                introduction = "No banking system can allow `account.balance = 1_000_000.0` from outside! Kotlin's visibility modifiers enforce clear security boundaries around sensitive properties and internal module APIs.",
                theory = """
                    Kotlin Visibility Modifiers (default is **`public`**!):
                    • `public` (default): Visible everywhere.
                    • `private`:
                      - Inside a class -> visible ONLY inside that class.
                      - Top-level in a file -> visible ONLY inside that file.
                    • `protected`: Visible inside the class AND subclasses (NOT allowed on top-level declarations!).
                    • `internal`: Visible anywhere inside the **same Gradle compilation module** (great for hiding implementation catalogs inside `:app` or a library module!).
                """,
                definitions = listOf(
                    "public" to "Default Kotlin visibility accessible from anywhere.",
                    "private" to "Restricted strictly to the enclosing class or top-level file.",
                    "protected" to "Restricted to the declaring class and its subclasses.",
                    "internal" to "Restricted to callers within the same compilation module (e.g., `:app`).",
                ),
                syntax = """
                    class VaultAccount(val owner: String, initialDeposit: Double) {
                        var balance: Double = initialDeposit
                            private set
                    }
                """,
                syntaxSymbols = listOf(
                    "private set" to "Public getter + private setter for read-only external visibility.",
                    "internal" to "Module-scoped encapsulation.",
                ),
                codeTitle = "Practical Project 2: Bank Account Management System",
                filePath = "src/main/kotlin/level06/BankAccountSystem.kt",
                projectSetupNotes = "Standalone OOP Kotlin file.",
                sourceCode = """
                    class BankAccount(
                        val accountNumber: String,
                        val holderName: String,
                        initialBalance: Double = 0.0,
                    ) {
                        var balance: Double = initialBalance
                            private set

                        private val ledger = mutableListOf<String>()

                        init {
                            require(accountNumber.isNotBlank()) { "Account number required" }
                            require(initialBalance >= 0.0) { "Initial balance cannot be negative" }
                            if (initialBalance > 0.0) ledger.add("OPEN +$${'$'}initialBalance")
                        }

                        fun deposit(amount: Double): Boolean {
                            if (amount <= 0.0) return false
                            balance += amount
                            ledger.add("DEPOSIT +$${'$'}amount -> $${'$'}balance")
                            return true
                        }

                        fun withdraw(amount: Double): Boolean {
                            if (amount <= 0.0 || amount > balance) return false
                            balance -= amount
                            ledger.add("WITHDRAW -$${'$'}amount -> $${'$'}balance")
                            return true
                        }

                        fun transferTo(target: BankAccount, amount: Double): Boolean {
                            if (target === this || !withdraw(amount)) return false
                            target.deposit(amount)
                            return true
                        }

                        fun auditTrail(): List<String> = ledger.toList() // Defensive immutable copy!
                    }

                    fun main() {
                        val checking = BankAccount("ACC-001", "Meera", 500.0)
                        val savings = BankAccount("ACC-002", "Meera Savings", 100.0)

                        checking.deposit(250.0)
                        val overdraftOk = checking.withdraw(1200.0)
                        val transferOk = checking.transferTo(savings, 300.0)

                        println("Overdraft allowed? ${'$'}overdraftOk")
                        println("Transfer $300 ok? ${'$'}transferOk")
                        println("Checking=${'$'}{checking.balance}, Savings=${'$'}{savings.balance}")
                        println("Checking Ledger: ${'$'}{checking.auditTrail()}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 6–7 allow external callers to read `checking.balance` while forbidding direct external writes via `private set`.",
                    "Lines 17–29 validate every deposit/withdrawal against negative amounts and overdrafts.",
                    "Lines 31–35 execute an atomic-style transfer after verifying `target !== this` and sufficient funds.",
                    "Line 37 returns `ledger.toList()` so callers cannot tamper with the internal audit log.",
                ),
                expectedOutput = """
                    Overdraft allowed? false
                    Transfer $300 ok? true
                    Checking=450.0, Savings=400.0
                    Checking Ledger: [OPEN +$500.0, DEPOSIT +$250.0 -> $750.0, WITHDRAW -$300.0 -> $450.0]
                """,
                androidExample = """
                    // Look at CodeMaster Academy's own `Level3ContentPart1`, `Level4ContentPart1`, etc. —
                    // all declared `internal object` so they stay modular inside `:app` without leaking publicly!
                """,
                realWorldUseCase = "Fintech wallets, subscription credit balances, inventory stock counts, and library module boundaries.",
                commonMistakes = listOf(
                    "Returning `private val ledger` directly as `fun getLedger(): List<String> = ledger` without `.toList()`—a malicious caller could cast it back to `MutableList`!",
                    "Marking classes/methods `protected` expecting package-private behavior like Java (Kotlin has NO package-private; use `internal`!).",
                ),
                debuggingGuide = listOf(
                    "Always guard `transferTo(target, amount)` against `target === this` (self-transfer) and insufficient balance.",
                ),
                exerciseTitle = "Add Monthly Interest Credit",
                exercisePrompt = "Add `fun applyInterest(annualRatePercent: Double)` to `BankAccount` crediting `balance * (annualRatePercent / 100.0 / 12.0)` if `annualRatePercent > 0`.",
                exerciseStarterCode = """
                    // Inside BankAccount:
                    // fun applyInterest(annualRatePercent: Double)
                """,
                exerciseHint = "Compute `val interest = balance * (annualRatePercent / 100.0 / 12.0)` and call `deposit(interest)`.",
                exerciseSolution = """
                    fun applyInterest(annualRatePercent: Double) {
                        if (annualRatePercent > 0.0 && balance > 0.0) {
                            deposit(balance * (annualRatePercent / 100.0 / 12.0))
                        }
                    }
                """,
                miniProject = "Practical Project 2: Add a `BankBranch` registry class supporting `openAccount`, `totalDeposits()`, and `findAccount(accountNumber)`.",
                summary = listOf(
                    "Kotlin defaults to `public`, uses `internal` for module scoping, and `private set` for read-only properties.",
                    "Protect internal mutable lists with `.toList()` defensive copies.",
                ),
                references = listOf("Kotlin Docs: Visibility Modifiers"),
                topics = listOf(
                    "Visibility Modifiers" to "`public`, `private`, `protected`, and `internal`.",
                    "Bank Account Management System" to "Overdraft guards, `private set`, transfers, and immutable ledgers.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the default visibility modifier in Kotlin when none is specified?",
                        options = listOf("package-private", "private", "public", "internal"),
                        correctIndices = setOf(2),
                        explanation = "Unlike Java's package-private default, Kotlin declarations are `public` by default.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What scope does Kotlin's `internal` modifier restrict visibility to?",
                        options = listOf(
                            "Same `.kt` file only",
                            "Same package only",
                            "Same compilation/Gradle module (e.g., `:app`)",
                            "Subclasses only",
                        ),
                        correctIndices = setOf(2),
                        explanation = "`internal` means visible everywhere inside the same compilation module.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Returning `ledger.toList()` instead of `ledger` prevents external callers from casting and mutating the private `MutableList`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `.toList()` creates a detached defensive snapshot.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `main()`, why is `checking.balance` `450.0` instead of `750.0`?",
                        options = listOf(
                            "`withdraw(1200.0)` succeeded",
                            "`transferTo(savings, 300.0)` withdrew 300.0 from `750.0` leaving `450.0`",
                            "Interest deducted 300",
                            "Deposit failed",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`500 + 250 = 750`; `withdraw(1200)` was rejected; `transferTo(savings, 300)` deducted 300 leaving `450.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why can't an external caller write `checking.balance = 9999.0`?",
                        options = listOf(
                            "`Double` is immutable",
                            "`balance` has `private set`, allowing external reads only",
                            "`BankAccount` is a `data class`",
                            "Compile-time constant",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`private set` restricts property mutation strictly inside `BankAccount`.",
                    ),
                ),
                previousLessonId = "kt-lesson-105",
                nextLessonId = "kt-lesson-107",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 8,
            title = "Visibility & Bank Account System",
            description = "Visibility modifiers (`public`, `private`, `protected`, `internal`) and Project 2: Bank Account Management System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
