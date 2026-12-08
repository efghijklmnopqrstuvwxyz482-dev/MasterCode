package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level6ContentPart3 {

    fun buildModules17To24(): List<CourseModule> = listOf(
        module17(),
        module18(),
        module19(),
        module20(),
        module21(),
        module22(),
        module23(),
        module24(),
    )

    private fun module17(): CourseModule {
        val modId = "kt-level-06-module-17"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-115",
                moduleId = modId,
                orderIndex = 17,
                title = "Pillar 2 Deep Dive: Inheritance & Closed-by-Default",
                shortDescription = "Understand Kotlin's closed-by-default inheritance design (`open class`), `super(...)` constructor chaining, and `Any` root.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain why Kotlin classes and methods are `final` by default (Effective Java item: design for inheritance or prohibit it).",
                    "Declare inheritable classes with `open class` and chain superclass constructors cleanly.",
                    "Know that every Kotlin class implicitly inherits `Any` (`equals`, `hashCode`, `toString`).",
                ),
                introduction = "In Java, every non-final class can be accidentally subclassed—creating fragile inheritance bugs. Kotlin flips that rule: all classes and methods are **`final` (closed)** unless explicitly opted in with **`open`**.",
                theory = """
                    Kotlin Inheritance Mechanics:
                    • Every class without an explicit superclass inherits **`kotlin.Any`** (which declares `equals()`, `hashCode()`, `toString()`).
                    • To allow subclassing, mark the parent `open class Parent(...)`.
                    • Subclass inherits via colon `:`: `class Child(...) : Parent(...)` (passing parent constructor arguments directly).
                    • Inside `Child`, `super.member` accesses the parent's implementation; `protected` members stay visible to subclasses while hidden from outside callers.
                """,
                definitions = listOf(
                    "open Modifier" to "Opt-in keyword allowing a class to be inherited or a member to be overridden.",
                    "kotlin.Any" to "The root superclass of all non-nullable classes in Kotlin.",
                ),
                syntax = """
                    open class AccountBase(val id: String, protected var balance: Double) {
                        open fun label(): String = "Account#${'$'}id"
                    }
                    class SavingsAccount(id: String, balance: Double) : AccountBase(id, balance)
                """,
                syntaxSymbols = listOf(
                    ": SuperClass(...)" to "Declares inheritance and passes arguments to the superclass constructor.",
                    "protected" to "Visible to subclasses, hidden from unrelated callers.",
                ),
                codeTitle = "open Superclass, Constructor Chaining & protected State",
                filePath = "src/main/kotlin/level06/InheritanceBasics.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    open class NotificationChannel(
                        val channelName: String,
                        protected var sentCount: Int = 0,
                    ) {
                        open fun send(message: String) {
                            sentCount++
                            println("[${'$'}channelName #${'$'}sentCount] ${'$'}message")
                        }
                    }

                    class PushNotificationChannel(
                        val appName: String,
                    ) : NotificationChannel(channelName = "FCM-Push") {
                        fun sendHighPriority(title: String) {
                            // Direct access to `protected var sentCount` from superclass:
                            sentCount++
                            println("[${'$'}appName PRIORITY #${'$'}sentCount] ${'$'}title")
                        }
                    }

                    fun main() {
                        val push = PushNotificationChannel("CodeMaster")
                        push.send("Lesson 115 unlocked")
                        push.sendHighPriority("Quiz streak expiring!")
                        println("Channel IS-A NotificationChannel? ${'$'}{push is NotificationChannel}")
                        println("Any supertype? ${'$'}{push is Any}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–9 declare an `open class` with a `protected var sentCount` accessible to subclasses.",
                    "Lines 11–18 subclass `NotificationChannel`, invoking its primary constructor directly via `: NotificationChannel(...)`.",
                    "Lines 22–26 demonstrate both inherited `send()` and specialized `sendHighPriority()`, plus `is` type relationships.",
                ),
                expectedOutput = """
                    [FCM-Push #1] Lesson 115 unlocked
                    [CodeMaster PRIORITY #2] Quiz streak expiring!
                    Channel IS-A NotificationChannel? true
                    Any supertype? true
                """,
                androidExample = null,
                realWorldUseCase = "Shared base UI states, domain entity base fields (`id`, `createdAt`), and platform adapter hierarchies.",
                commonMistakes = listOf(
                    "Attempting `class Dog : Animal()` without marking `Animal` as `open` (compile error: `This type is final, so it cannot be inherited from`).",
                    "Never calling an `open` method inside a superclass's constructor or `init` block! Subclass fields aren't initialized yet when the superclass constructor runs.",
                ),
                debuggingGuide = listOf(
                    "Never reference an `open val` or call an `open fun` inside a superclass `init` block—subclasses will observe `null` or `0` uninitialized values!",
                ),
                exerciseTitle = "Create an Inheritable Base Widget",
                exercisePrompt = "Declare `open class Widget(val id: String)` and `class LabelWidget(id: String, val text: String) : Widget(id)`.",
                exerciseStarterCode = """
                    // Declare open Widget and subclass LabelWidget

                    fun main() {
                        val w = LabelWidget("lbl-1", "Hello OOP")
                        println("${'$'}{w.id}: ${'$'}{w.text}")
                    }
                """,
                exerciseHint = "Mark `Widget` `open`, then `: Widget(id)` on `LabelWidget`.",
                exerciseSolution = """
                    open class Widget(val id: String)
                    class LabelWidget(id: String, val text: String) : Widget(id)

                    fun main() {
                        val w = LabelWidget("lbl-1", "Hello OOP")
                        println("${'$'}{w.id}: ${'$'}{w.text}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin classes and methods are `final` by default; mark parents `open` intentionally.",
                    "Every non-nullable class inherits `kotlin.Any`, and subclasses pass args straight to `: Super(...)`.",
                ),
                references = listOf("Kotlin Docs: Inheritance"),
                topics = listOf(
                    "Closed-by-Default Design" to "`final` default vs opt-in `open`.",
                    "Constructor Chaining & protected" to "Passing arguments to `: Super(...)` and subclass visibility.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if `class Dog : Animal()` is compiled when `class Animal` lacks `open`?",
                        options = listOf(
                            "Compiles with a warning",
                            "Compile error: Kotlin classes are `final` (closed) by default",
                            "Works if `Animal` has a default constructor",
                            "Fails at runtime",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Inheritance requires explicit `open class` (or `abstract`/`sealed`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the common root superclass of all non-nullable classes in Kotlin?",
                        options = listOf("Object", "Root", "Any", "Base"),
                        correctIndices = setOf(2),
                        explanation = "`kotlin.Any` defines `equals`, `hashCode`, and `toString` for every Kotlin class.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling an `open` property or `open` function inside a superclass `init` block is safe in Kotlin.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Superclass `init` runs BEFORE the subclass initializes its overridden properties, yielding `0` or `null`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `PushNotificationChannel`, why was `sentCount` `2` on `sendHighPriority`?",
                        options = listOf(
                            "`sentCount` is private",
                            "`send()` incremented `sentCount` to 1, then `sendHighPriority()` incremented the same inherited `protected` field to 2",
                            "`appName` resets it",
                            "Starts at 2",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Both methods operate on the single inherited `sentCount` property.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Where is a `protected` member accessible in Kotlin?",
                        options = listOf(
                            "Anywhere in the same package",
                            "Only inside the declaring class and its subclasses",
                            "Everywhere in the module",
                            "Nowhere",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`protected` grants access strictly to the class itself and subclasses.",
                    ),
                ),
                previousLessonId = "kt-lesson-114",
                nextLessonId = "kt-lesson-116",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 17,
            title = "Pillar 2: Inheritance & open Classes",
            description = "Closed-by-default classes, `open class`, `: Super(...)`, `protected`, and `Any`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module18(): CourseModule {
        val modId = "kt-level-06-module-18"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-116",
                moduleId = modId,
                orderIndex = 18,
                title = "Overriding & Project: Vehicle Management System",
                shortDescription = "Use `open`, mandatory `override`, `super`, and `final override` while building Project 5: Vehicle Management System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 17,
                objectives = listOf(
                    "Override superclass methods and properties explicitly using Kotlin's mandatory `override` modifier.",
                    "Reuse superclass behavior cleanly with `super.method()` and lock subclasses with `final override`.",
                    "Build Project 5: Vehicle Management System (`Vehicle`, `Car`, `ElectricCar`, `Truck`).",
                ),
                introduction = "In Java, forgetting `@Override` silently created a brand-new unrelated method when you misspelled a name. Kotlin forces **`override`** as a strict keyword—plus **`open`** on every parent member meant to be specialized—building our **Vehicle Management System** cleanly.",
                theory = """
                    Overriding rules in Kotlin:
                    1. Parent method/property MUST be marked `open` (or `abstract`).
                    2. Child MUST write `override` explicitly (prevents accidental name collisions or typos!).
                    3. A subclass overriding an `open val` CAN widen it to `override var` (not vice-versa!).
                    4. An overridden member stays `open` to grandchildren unless locked with **`final override`**.
                    5. Call `super.methodName()` to extend—rather than wipe out—parent behavior.
                """,
                definitions = listOf(
                    "override" to "Mandatory Kotlin modifier explicitly declaring that a member replaces or extends a superclass contract.",
                    "final override" to "Overrides a parent member while locking it against further overriding by grandchildren.",
                ),
                syntax = """
                    open class Vehicle(val brand: String, open val maxSpeedKmh: Int) {
                        open fun serviceNote(): String = "Standard vehicle inspection"
                    }
                    class Car(brand: String) : Vehicle(brand, maxSpeedKmh = 180) {
                        final override fun serviceNote(): String = super.serviceNote() + " + Engine oil"
                    }
                """,
                syntaxSymbols = listOf(
                    "override" to "Explicitly replaces/extends a parent `open`/`abstract` member.",
                    "final override" to "Prevents grandchildren from overriding further.",
                    "super.fn()" to "Invokes the superclass implementation cleanly.",
                ),
                codeTitle = "Practical Project 5: Vehicle Management System",
                filePath = "src/main/kotlin/level06/VehicleManagementSystem.kt",
                projectSetupNotes = "Standalone OOP hierarchy.",
                sourceCode = """
                    open class Vehicle(
                        val vin: String,
                        val model: String,
                        open val maxSpeedKmh: Int,
                    ) {
                        var currentSpeedKmh: Int = 0
                            protected set

                        open fun accelerate(delta: Int) {
                            currentSpeedKmh = (currentSpeedKmh + delta).coerceIn(0, maxSpeedKmh)
                            println("${'$'}model speed -> ${'$'}currentSpeedKmh / ${'$'}maxSpeedKmh km/h")
                        }

                        open fun maintenanceSummary(): String = "[${'$'}vin] ${'$'}model: Tires & Brakes"
                    }

                    open class Car(
                        vin: String,
                        model: String,
                        maxSpeedKmh: Int,
                        val seats: Int,
                    ) : Vehicle(vin, model, maxSpeedKmh) {
                        override fun maintenanceSummary(): String =
                            super.maintenanceSummary() + " + ${'$'}seats-Seat Cabin Check"
                    }

                    class ElectricCar(
                        vin: String,
                        model: String,
                        maxSpeedKmh: Int,
                        var batteryPercent: Int,
                    ) : Car(vin, model, maxSpeedKmh, seats = 5) {
                        // final override locks battery maintenance rule from further subclasses:
                        final override fun maintenanceSummary(): String =
                            "[${'$'}vin] ${'$'}model (EV ${'$'}batteryPercent%): Battery Health & Thermal Check"

                        override fun accelerate(delta: Int) {
                            if (batteryPercent <= 5) {
                                println("${'$'}model low battery (${'$'}batteryPercent%) — speed capped!")
                                return
                            }
                            batteryPercent -= 2
                            super.accelerate(delta)
                        }
                    }

                    class CargoTruck(
                        vin: String,
                        model: String,
                        val maxPayloadTons: Double,
                    ) : Vehicle(vin, model, maxSpeedKmh = 110) {
                        override fun maintenanceSummary(): String =
                            super.maintenanceSummary() + " + Hydraulic Axle (${'$'}maxPayloadTons t)"
                    }

                    fun main() {
                        val fleet: List<Vehicle> = listOf(
                            Car("V-101", "Sedan X", 200, seats = 5),
                            ElectricCar("V-202", "Volt EV", 220, batteryPercent = 80),
                            CargoTruck("V-303", "Hauler Pro", maxPayloadTons = 12.5),
                        )

                        fleet.forEach { v ->
                            println(v.maintenanceSummary())
                            v.accelerate(60)
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–15 define base `Vehicle` with `protected set` speed, `open fun accelerate`, and `open fun maintenanceSummary`.",
                    "Lines 17–26 extend `Vehicle` as `Car`, composing `super.maintenanceSummary()` cleanly.",
                    "Lines 28–45 specialize `Car` into `ElectricCar`, gating acceleration on `batteryPercent` and locking `maintenanceSummary` with `final override`.",
                    "Lines 56–65 iterate a polymorphic `List<Vehicle>` dispatching each subtype's overridden logic.",
                ),
                expectedOutput = """
                    [V-101] Sedan X: Tires & Brakes + 5-Seat Cabin Check
                    Sedan X speed -> 60 / 200 km/h
                    [V-202] Volt EV (EV 80%): Battery Health & Thermal Check
                    Volt EV speed -> 60 / 220 km/h
                    [V-303] Hauler Pro: Tires & Brakes + Hydraulic Axle (12.5 t)
                    Hauler Pro speed -> 60 / 110 km/h
                """,
                androidExample = null,
                realWorldUseCase = "Fleet telematics, logistics routing, and layered UI component customization.",
                commonMistakes = listOf(
                    "Writing `fun maintenanceSummary()` in a subclass WITHOUT `override` -> compile error (`hides member of supertype`).",
                    "Attempting to narrow `open var` into `override val` in a subclass (you can widen `val -> var`, never narrow `var -> val`!).",
                ),
                debuggingGuide = listOf(
                    "Check `super.accelerate(delta)` ordering inside overrides—perform precondition guards (`batteryPercent <= 5`) BEFORE delegating to `super`.",
                ),
                exerciseTitle = "Override Speed Limiter for SchoolBus",
                exercisePrompt = "Create `class SchoolBus(vin: String, model: String) : Vehicle(vin, model, maxSpeedKmh = 80)` overriding `maintenanceSummary()` to append `\" + Safety Stop Sign\"`.",
                exerciseStarterCode = """
                    // Create SchoolBus extending Vehicle (assuming Vehicle above)
                """,
                exerciseHint = "`override fun maintenanceSummary() = super.maintenanceSummary() + \" + Safety Stop Sign\"`.",
                exerciseSolution = """
                    class SchoolBus(vin: String, model: String) : Vehicle(vin, model, maxSpeedKmh = 80) {
                        override fun maintenanceSummary(): String =
                            super.maintenanceSummary() + " + Safety Stop Sign"
                    }
                """,
                miniProject = "Practical Project 5: Build a `FleetDispatcher` managing `List<Vehicle>` with `totalFleetCapacity()`, `lowBatteryEvs()`, and batch inspection printout.",
                summary = listOf(
                    "Kotlin mandates `open` on base members and `override` on child replacements—preventing silent shadowing.",
                    "`final override` stops further overriding down the hierarchy; `val` can override to `var` cleanly.",
                ),
                references = listOf("Kotlin Docs: Overriding Methods and Properties"),
                topics = listOf(
                    "open & override Rules" to "Mandatory explicit `override`, `super.`, and `final override`.",
                    "Vehicle Management System" to "Multi-level `Vehicle -> Car -> ElectricCar` + `CargoTruck` hierarchy.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if a subclass defines a method with the same signature as an `open` superclass method WITHOUT writing `override`?",
                        options = listOf(
                            "Overrides automatically",
                            "Compile error: Kotlin requires explicit `override`",
                            "Runs parent method only",
                            "Compiler warning only",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Mandatory `override` protects against accidental method hiding or typos.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A subclass can override an `open val` property with `override var`, but CANNOT override an `open var` with `override val`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Widening read-only `val` to read-write `var` adds a setter while honoring the parent's `get()` contract; dropping a setter would violate Liskov substitution.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `ElectricCar(\"V-2\", \"EV\", 200, batteryPercent = 4).accelerate(50)` print?",
                        options = listOf(
                            "EV speed -> 50 / 200 km/h",
                            "EV low battery (4%) — speed capped!",
                            "EV speed -> 0 / 200 km/h",
                            "Throws exception",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`4 <= 5` triggers the early return guard before `super.accelerate` runs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `final override fun maintenanceSummary()` prevent?",
                        options = listOf(
                            "Calling the method",
                            "Any further subclass of `ElectricCar` from overriding `maintenanceSummary()`",
                            "Calling `super`",
                            "Reading `vin`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Overridden members stay `open` by default until explicitly closed with `final override`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `Car`, what does `super.maintenanceSummary()` evaluate to?",
                        options = listOf(
                            "Empty string",
                            "\"[vin] model: Tires & Brakes\" from `Vehicle`",
                            "Infinite recursion",
                            "\"Battery Health\"",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`super` calls the immediate superclass (`Vehicle`) implementation so `Car` extends rather than duplicates it.",
                    ),
                ),
                previousLessonId = "kt-lesson-115",
                nextLessonId = "kt-lesson-117",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 18,
            title = "Overriding & Vehicle Management System",
            description = "`open`, `override`, `final override`, and Practical Project 5: Vehicle Management System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module19(): CourseModule {
        val modId = "kt-level-06-module-19"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-117",
                moduleId = modId,
                orderIndex = 19,
                title = "Pillar 3 Deep Dive: Polymorphism & Employee System",
                shortDescription = "Harness runtime polymorphism and dynamic dispatch to eliminate brittle type-checking while building Project 4: Employee Management System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 17,
                objectives = listOf(
                    "Explain compile-time (static) reference type vs runtime dynamic dispatch.",
                    "Replace brittle `if (type == \"FULL_TIME\") ... else if (type == \"CONTRACT\") ...` chains with polymorphic dispatch.",
                    "Build Project 4: Employee Management System processing heterogeneous payroll cleanly.",
                ),
                introduction = "When payroll loops through 500 workers (`FullTimeEmployee`, `ContractEmployee`, `CommissionEmployee`), writing giant `if/else` chains for each role breaks every time a new role joins. **Polymorphism** lets payroll call ONE method—`employee.calculateMonthlyPay()`—and let each object compute its own truth!",
                theory = """
                    **Polymorphism** ('many forms'):
                    • Compile-time variable type: `val staff: Employee = FullTimeEmployee(...)`
                    • Runtime object type: `FullTimeEmployee`
                    • **Dynamic Dispatch**: At runtime, the JVM inspects the *actual runtime object*, invoking `FullTimeEmployee.calculateMonthlyPay()` automatically!

                    Open/Closed payoff: Adding `InternEmployee` later requires **ZERO edits** to `PayrollProcessor.runMonthlyPayroll(staff: List<Employee>)`!
                """,
                definitions = listOf(
                    "Polymorphism" to "Treating instances of different subclasses uniformly through a common supertype reference.",
                    "Dynamic Dispatch" to "Resolving which overridden method implementation runs at runtime based on the actual object type.",
                ),
                syntax = """
                    fun printPayroll(team: List<Employee>) {
                        team.forEach { emp ->
                            println("${'$'}{emp.name}: $${'$'}{emp.calculateMonthlyPay()}")
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "List<Employee>" to "Heterogeneous collection holding mixed `Employee` subtypes uniformly.",
                ),
                codeTitle = "Practical Project 4: Polymorphic Employee Management System",
                filePath = "src/main/kotlin/level06/EmployeeManagementSystem.kt",
                projectSetupNotes = "Standalone OOP payroll system.",
                sourceCode = """
                    abstract class Employee(
                        val empId: String,
                        val name: String,
                        val department: String,
                    ) {
                        abstract fun calculateMonthlyPay(): Double
                        open fun roleLabel(): String = "Employee"

                        fun paySlipLine(): String =
                            "[${'$'}empId] ${'$'}name (${'$'}{roleLabel()}, ${'$'}department) => $${'$'}{"%.2f".format(calculateMonthlyPay())}"
                    }

                    class FullTimeEmployee(
                        empId: String,
                        name: String,
                        department: String,
                        val annualSalary: Double,
                        val annualBonus: Double = 0.0,
                    ) : Employee(empId, name, department) {
                        override fun calculateMonthlyPay(): Double = (annualSalary + annualBonus) / 12.0
                        override fun roleLabel(): String = "Full-Time"
                    }

                    class ContractorEmployee(
                        empId: String,
                        name: String,
                        department: String,
                        val hourlyRate: Double,
                        val hoursWorked: Int,
                    ) : Employee(empId, name, department) {
                        override fun calculateMonthlyPay(): Double = hourlyRate * hoursWorked
                        override fun roleLabel(): String = "Contractor"
                    }

                    class SalesCommissionEmployee(
                        empId: String,
                        name: String,
                        department: String,
                        val baseMonthly: Double,
                        val monthlySales: Double,
                        val commissionRate: Double = 0.08,
                    ) : Employee(empId, name, department) {
                        override fun calculateMonthlyPay(): Double =
                            baseMonthly + (monthlySales * commissionRate)
                        override fun roleLabel(): String = "Sales"
                    }

                    class PayrollEngine {
                        fun runPayroll(staff: List<Employee>): Double {
                            println("=== Monthly Payroll Report ===")
                            staff.forEach { println("  " + it.paySlipLine()) }
                            val totalPayout = staff.sumOf { it.calculateMonthlyPay() }
                            println("Total Payroll: $${'$'}{"%.2f".format(totalPayout)}")
                            return totalPayout
                        }
                    }

                    fun main() {
                        val team: List<Employee> = listOf(
                            FullTimeEmployee("E-01", "Aditi", "Engineering", annualSalary = 96_000.0, annualBonus = 12_000.0),
                            ContractorEmployee("E-02", "Kabir", "Design", hourlyRate = 65.0, hoursWorked = 120),
                            SalesCommissionEmployee("E-03", "Neha", "Growth", baseMonthly = 3_500.0, monthlySales = 25_000.0),
                        )

                        PayrollEngine().runPayroll(team)
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–11 define the shared `Employee` supertype with polymorphic `calculateMonthlyPay()` and template method `paySlipLine()`.",
                    "Lines 13–46 implement three distinct compensation formulas inside their respective classes.",
                    "Lines 48–55 demonstrate `PayrollEngine.runPayroll(staff)` working cleanly with ZERO `if`/`when` type-switching!",
                ),
                expectedOutput = """
                    === Monthly Payroll Report ===
                      [E-01] Aditi (Full-Time, Engineering) => $9000.00
                      [E-02] Kabir (Contractor, Design) => $7800.00
                      [E-03] Neha (Sales, Growth) => $5500.00
                    Total Payroll: $22300.00
                """,
                androidExample = """
                    // RecyclerView / Compose Adapters render heterogeneous feed items (`HeaderItem`, `LessonItem`, `QuizCardItem`) polymorphically via a shared supertype!
                """,
                realWorldUseCase = "Payroll engines, tax calculators, UI feed renderers, and multi-carrier shipping rate estimators.",
                commonMistakes = listOf(
                    "Writing `when (emp) { is FullTime -> ... is Contractor -> ... }` inside `PayrollEngine` instead of putting `calculateMonthlyPay()` polymorphically on `Employee`!",
                    "Making shared helper methods like `paySlipLine()` `open` unnecessarily when the template pattern already delegates the variable part (`calculateMonthlyPay()`).",
                ),
                debuggingGuide = listOf(
                    "If adding a new employee type forces edits in 5 `when` blocks across the app, move that varying behavior onto the polymorphic `Employee` contract.",
                ),
                exerciseTitle = "Add InternEmployee Subtype",
                exercisePrompt = "Write `class InternEmployee(empId: String, name: String, dept: String, val monthlyStipend: Double) : Employee(...)` returning `monthlyStipend` from `calculateMonthlyPay()`.",
                exerciseStarterCode = """
                    // Extend Employee cleanly without editing PayrollEngine!
                """,
                exerciseHint = "Override `calculateMonthlyPay(): Double = monthlyStipend` and `roleLabel(): String = \"Intern\"`.",
                exerciseSolution = """
                    class InternEmployee(
                        empId: String,
                        name: String,
                        department: String,
                        val monthlyStipend: Double,
                    ) : Employee(empId, name, department) {
                        override fun calculateMonthlyPay(): Double = monthlyStipend
                        override fun roleLabel(): String = "Intern"
                    }
                """,
                miniProject = "Practical Project 4: Add department filtering (`payrollForDepartment(staff, \"Engineering\")`) and highest-paid employee lookup to `PayrollEngine`.",
                summary = listOf(
                    "Polymorphism enables one loop (`staff.sumOf { it.calculateMonthlyPay() }`) to dispatch different behaviors automatically.",
                    "Template methods (`paySlipLine()`) reuse formatting while subclass overrides supply the varying computation.",
                ),
                references = listOf("Kotlin Docs: Inheritance & Polymorphism"),
                topics = listOf(
                    "Runtime Dynamic Dispatch" to "Resolving concrete subtype methods through supertype references.",
                    "Employee Management System" to "Polymorphic payroll across Full-Time, Contractor, and Sales employees.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `val e: Employee = ContractorEmployee(..., 65.0, 100)`, which `calculateMonthlyPay()` executes at runtime?",
                        options = listOf(
                            "Throws AbstractMethodError",
                            "`ContractorEmployee`'s implementation (returns 6500.0)",
                            "`FullTimeEmployee`'s implementation",
                            "Always returns 0.0",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Dynamic dispatch resolves the method based on the runtime object (`ContractorEmployee`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Adding a new `InternEmployee` subclass requires modifying `PayrollEngine.runPayroll()`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Because `PayrollEngine` programs against the polymorphic `Employee` contract, zero changes are needed there.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is Aditi's monthly payout in `main()` (`annualSalary = 96_000.0, annualBonus = 12_000.0`)?",
                        options = listOf("8000.00", "9000.00", "108000.00", "7800.00"),
                        correctIndices = setOf(1),
                        explanation = "`(96,000 + 12,000) / 12 = 9,000.00`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `paySlipLine()` inside `Employee` obtain `[E-02] Kabir (Contractor, Design) => $7800.00`?",
                        options = listOf(
                            "Hardcoded per ID",
                            "`paySlipLine()` is an inherited template method calling polymorphic `roleLabel()` and `calculateMonthlyPay()` on `this`",
                            "Reflection",
                            "`PayrollEngine` formats it manually",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Template methods inside the base class cleanly delegate variable steps to polymorphic overrides.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select benefits of polymorphic dispatch over giant `if/else` chains:",
                        options = listOf(
                            "Follows the Open/Closed Principle (open for extension, closed for modification)",
                            "Eliminates scattered type-checking code across callers",
                            "Keeps each subclass's calculation logic encapsulated inside that class",
                            "Eliminates the need for any classes",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Polymorphism localizes subtype behavior cleanly and keeps orchestrators untouched.",
                    ),
                ),
                previousLessonId = "kt-lesson-116",
                nextLessonId = "kt-lesson-118",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 19,
            title = "Pillar 3: Polymorphism & Employee System",
            description = "Dynamic dispatch, Open/Closed design, and Project 4: Employee Management System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module20(): CourseModule {
        val modId = "kt-level-06-module-20"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-118",
                moduleId = modId,
                orderIndex = 20,
                title = "Pillar 4 Deep Dive: Abstraction & abstract class",
                shortDescription = "Define incomplete template contracts with `abstract class`, shared protected state, and mandatory subclass overrides.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain Abstraction as separating *what* a component guarantees from *how* subclasses execute it.",
                    "Distinguish `abstract class` from concrete `open class` (cannot be instantiated directly!).",
                    "Combine concrete template methods with `abstract` hooks inside an `abstract class`.",
                ),
                introduction = "Nobody can create a generic 'Shape' or 'DataExporter' without knowing which shape or format it actually is! Marking such a base class **`abstract`** prevents direct instantiation while enforcing required methods on every concrete subclass.",
                theory = """
                    `abstract class ReportExporter(val title: String)`:
                    • **Cannot be instantiated directly** (`ReportExporter(\"X\")` is a compile error!).
                    • Inherently `open`—no need to write `open abstract class`.
                    • Can hold **constructors, mutable backing fields (`var`), `protected` helpers, AND concrete methods** (this is what distinguishes `abstract class` from an `interface`!).
                    • Any `abstract fun` / `abstract val` has no body `{}` and MUST be overridden by every non-abstract subclass.
                """,
                definitions = listOf(
                    "abstract class" to "A partially implemented base class holding state/constructors that cannot be instantiated directly.",
                    "Template Method Pattern" to "A concrete base method orchestrating fixed workflow steps while delegating `abstract` hooks to subclasses.",
                ),
                syntax = """
                    abstract class ReportExporter(val reportName: String) {
                        protected abstract fun formatBody(rows: List<String>): String
                        fun export(rows: List<String>): String = "=== ${'$'}reportName ===\n" + formatBody(rows)
                    }
                """,
                syntaxSymbols = listOf(
                    "abstract class" to "Cannot be instantiated directly; acts as a template for concrete subclasses.",
                    "abstract fun" to "Method contract without body that concrete subclasses MUST implement.",
                ),
                codeTitle = "Template-Method Abstraction with abstract class",
                filePath = "src/main/kotlin/level06/AbstractClassTemplate.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    abstract class DataExporter(val documentTitle: String) {
                        private var exportCount: Int = 0

                        // Concrete template workflow shared by all exporters:
                        fun export(rows: List<String>): String {
                            if (rows.isEmpty()) return "[Empty] Nothing to export for ${'$'}documentTitle"
                            exportCount++
                            val header = buildHeader()
                            val body = formatRows(rows)
                            return "${'$'}header\n${'$'}body\n(Export #${'$'}exportCount)"
                        }

                        // Concrete helper with optional override:
                        protected open fun buildHeader(): String = "Report: ${'$'}documentTitle"

                        // Mandatory abstract contract subclasses MUST supply:
                        protected abstract fun formatRows(rows: List<String>): String
                    }

                    class CsvExporter(title: String) : DataExporter(title) {
                        override fun formatRows(rows: List<String>): String =
                            rows.joinToString(",")
                    }

                    class MarkdownListExporter(title: String) : DataExporter(title) {
                        override fun buildHeader(): String = "# ${'$'}documentTitle"
                        override fun formatRows(rows: List<String>): String =
                            rows.joinToString("\n") { "- ${'$'}it" }
                    }

                    fun main() {
                        val items = listOf("Encapsulation", "Abstraction", "Polymorphism")
                        val csv: DataExporter = CsvExporter("OOP Pillars")
                        val md: DataExporter = MarkdownListExporter("OOP Pillars")

                        println(csv.export(items))
                        println("---")
                        println(md.export(items))
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–18 define `DataExporter` owning private state `exportCount` and template workflow `export()`.",
                    "Line 17 requires every concrete exporter to implement `formatRows(rows)`.",
                    "Lines 20–29 provide CSV and Markdown specializations without duplicating empty-check or counting logic.",
                ),
                expectedOutput = """
                    Report: OOP Pillars
                    Encapsulation,Abstraction,Polymorphism
                    (Export #1)
                    ---
                    # OOP Pillars
                    - Encapsulation
                    - Abstraction
                    - Polymorphism
                    (Export #1)
                """,
                androidExample = """
                    // Jetpack Room's `@Database abstract class AppDatabase : RoomDatabase()` uses `abstract class`
                    // so Room's KSP processor generates the concrete subclass automatically!
                """,
                realWorldUseCase = "Room `@Database` definitions, document exporters, payment processor templates, and network parser bases.",
                commonMistakes = listOf(
                    "Trying to call `val x = DataExporter(\"Test\")` directly (abstract classes cannot be instantiated).",
                    "Using an `abstract class` with zero state or constructors where a flexible `interface` would allow multiple inheritance.",
                ),
                debuggingGuide = listOf(
                    "Rule of thumb: Choose **`interface`** when modeling *capabilities* ('Can do X', no constructors/fields); choose **`abstract class`** when sharing *state/constructors + template skeletons* across tightly related subtypes.",
                ),
                exerciseTitle = "Create a JsonArrayExporter",
                exercisePrompt = "Extend `DataExporter` with `class JsonArrayExporter(title: String)` formatting `rows` as `[\"a\", \"b\"]`.",
                exerciseStarterCode = """
                    // Extend DataExporter cleanly
                """,
                exerciseHint = "`rows.joinToString(prefix = \"[\", postfix = \"]\") { \"\\\"\$it\\\"\" }`.",
                exerciseSolution = """
                    class JsonArrayExporter(title: String) : DataExporter(title) {
                        override fun formatRows(rows: List<String>): String =
                            rows.joinToString(prefix = "[", postfix = "]") { "\"${'$'}it\"" }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`abstract class` unifies shared state, constructors, and template workflows while deferring `abstract` hooks to subclasses.",
                    "Prefer `interface` over `abstract class` whenever shared constructor/backing-field state isn't needed.",
                ),
                references = listOf("Kotlin Docs: Abstract Classes"),
                topics = listOf(
                    "Abstraction & abstract class" to "Hiding mechanics behind template workflows.",
                    "abstract class vs interface" to "Constructors and backing fields vs multi-capability contracts.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if you write `val exp = DataExporter(\"Test\")` directly?",
                        options = listOf(
                            "Creates a default CSV exporter",
                            "Compile error: Cannot create an instance of an abstract class",
                            "Throws NullPointerException",
                            "Returns empty string",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Abstract classes are incomplete templates and cannot be instantiated directly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What can an `abstract class` contain that a Kotlin `interface` CANNOT?",
                        options = listOf(
                            "Abstract methods",
                            "Default concrete method bodies",
                            "Constructors and stateful backing fields (`private var exportCount`)",
                            "Companion objects",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Interfaces cannot store backing fields or declare constructors; abstract classes can.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Every non-abstract subclass extending `DataExporter` MUST implement `formatRows(rows)`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Concrete subclasses must implement every inherited `abstract` member.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `main()`, why did both `csv` and `md` print `(Export #1)` instead of `#2`?",
                        options = listOf(
                            "`exportCount` resets on each call",
                            "`csv` and `md` are two separate instances, each with its own `exportCount` starting at `0`",
                            "Bug in `++`",
                            "Markdown skipped increment",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Instance property `exportCount` lives per-object (`csv` = 1, `md` = 1).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `DataExporter.export(...)` kept non-`open`?",
                        options = listOf(
                            "Abstract classes forbid `open`",
                            "Protects the invariant workflow (empty-check + counter + header/body order) while subclasses customize only hooks",
                            "Faster GC",
                            "Kotlin limits overrides to 1",
                        ),
                        correctIndices = setOf(1),
                        explanation = "The Template Method pattern locks the outer skeleton and exposes targeted customization hooks.",
                    ),
                ),
                previousLessonId = "kt-lesson-117",
                nextLessonId = "kt-lesson-119",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 20,
            title = "Pillar 4: Abstraction & abstract class",
            description = "Abstract classes, constructors/state vs interfaces, and Template Method design.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module21(): CourseModule {
        val modId = "kt-level-06-module-21"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-119",
                moduleId = modId,
                orderIndex = 21,
                title = "Interfaces, Default Implementations & Multiple Contracts",
                shortDescription = "Define pure capability contracts with Kotlin `interface`s, default method bodies, `fun interface` SAMs, and multi-interface classes.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Implement multiple interfaces on a single class (`class Invoice : Printable, Exportable`).",
                    "Provide default method bodies and abstract/computed properties inside Kotlin interfaces.",
                    "Declare Single Abstract Method (`fun interface`) functional contracts.",
                ),
                introduction = "A class in Kotlin can inherit from ONLY ONE superclass (`: BaseClass`), yet it can adopt **as many `interface` capabilities as needed** (`: Cacheable, Loggable, Syncable`)—making interfaces the backbone of Clean Architecture and Android testing!",
                theory = """
                    Kotlin `interface` capabilities:
                    • Can declare abstract methods AND concrete **default method implementations**.
                    • Can declare properties—either abstract (`val id: String`) or computed with custom `get()` (`val tag get() = "ID:${'$'}id"`), **without backing fields**!
                    • Supports **single-abstract-method (`fun interface`)** allowing callers to pass a lambda cleanly instead of an `object :` block!
                    • Ideal for `Repository` boundaries (`AcademyRepository` interface -> `LocalAcademyRepository` implementation + `FakeAcademyRepository` in unit tests!).
                """,
                definitions = listOf(
                    "interface" to "A capability contract supporting abstract/default methods, stateless properties, and multiple implementation by a class.",
                    "fun interface (SAM)" to "An interface with exactly one abstract method allowing instantiation via a concise lambda (`Validator { ... }`).",
                ),
                syntax = """
                    interface Identifiable {
                        val id: String
                        fun auditLabel(): String = "[ID=${'$'}id]"
                    }
                    fun interface InputRule {
                        fun test(value: String): Boolean
                    }
                """,
                syntaxSymbols = listOf(
                    "fun interface" to "Enables SAM lambda conversion (`InputRule { it.isNotBlank() }`).",
                ),
                codeTitle = "Multi-Interface Implementation & SAM fun interface",
                filePath = "src/main/kotlin/level06/InterfacesAndSam.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    interface Searchable {
                        fun matchesQuery(query: String): Boolean
                    }

                    interface Shareable {
                        val shareTitle: String
                        fun formatShareSnippet(): String = "Check out '${'$'}shareTitle' on CodeMaster Academy!"
                    }

                    fun interface DiscountPolicy {
                        fun apply(amount: Double): Double
                    }

                    class CourseArticle(
                        override val shareTitle: String,
                        val summary: String,
                    ) : Searchable, Shareable {
                        override fun matchesQuery(query: String): Boolean =
                            shareTitle.contains(query, ignoreCase = true) ||
                                summary.contains(query, ignoreCase = true)
                    }

                    fun main() {
                        val article = CourseArticle("Kotlin Interfaces", "Decouple tests with clean contracts")
                        println("Matches 'clean'? ${'$'}{article.matchesQuery("clean")}")
                        println(article.formatShareSnippet())

                        // SAM fun interface accepts a direct lambda:
                        val student20Off = DiscountPolicy { price -> price * 0.80 }
                        println("Discounted $100 -> $${'$'}{student20Off.apply(100.0)}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–8 declare two focused interfaces (`Searchable`, `Shareable` with default `formatShareSnippet()`).",
                    "Lines 10–12 define a `fun interface` SAM contract.",
                    "Lines 14–21 implement BOTH interfaces on `CourseArticle` cleanly.",
                    "Lines 28–30 instantiate `DiscountPolicy` using a concise trailing lambda.",
                ),
                expectedOutput = """
                    Matches 'clean'? true
                    Check out 'Kotlin Interfaces' on CodeMaster Academy!
                    Discounted $100 -> $80.0
                """,
                androidExample = """
                    // Look at CodeMaster Academy's `AcademyRepository` interface & `LocalAcademyRepository` class!
                    // Using an interface allows `AcademyViewModel` to run against fake repositories in fast JVM tests!
                """,
                realWorldUseCase = "Repository interfaces, Android navigation listeners, SAM validators, and multi-capability domain traits.",
                commonMistakes = listOf(
                    "Trying to initialize a backing field inside an interface (`val count: Int = 0` -> compile error: `Property initializers are not allowed in interfaces`).",
                    "Adding a second abstract method to a `fun interface` (SAM interfaces allow strictly ONE abstract method!).",
                ),
                debuggingGuide = listOf(
                    "Need a property in an interface? Either leave it abstract (`val id: String`) for subclasses to override, OR compute it from other members (`val tag get() = ...`).",
                ),
                exerciseTitle = "Create a Timestamped Interface",
                exercisePrompt = "Declare `interface Timestamped { val createdDay: Int; fun isFresh(today: Int): Boolean = (today - createdDay) <= 7 }` and implement it in `class Note(override val createdDay: Int)`.",
                exerciseStarterCode = """
                    // Declare Timestamped and Note

                    fun main() {
                        val note = Note(createdDay = 10)
                        println(note.isFresh(today = 14))
                    }
                """,
                exerciseHint = "Put default method body directly inside `interface Timestamped`.",
                exerciseSolution = """
                    interface Timestamped {
                        val createdDay: Int
                        fun isFresh(today: Int): Boolean = (today - createdDay) <= 7
                    }

                    class Note(override val createdDay: Int) : Timestamped

                    fun main() {
                        val note = Note(createdDay = 10)
                        println(note.isFresh(today = 14))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "A Kotlin class can implement multiple interfaces while inheriting at most one superclass.",
                    "Interfaces support default method bodies and computed properties, and `fun interface` unlocks concise SAM lambdas.",
                ),
                references = listOf("Kotlin Docs: Interfaces & Functional (SAM) Interfaces"),
                topics = listOf(
                    "Interfaces & Defaults" to "Multi-interface contracts without backing fields.",
                    "SAM fun interfaces" to "Single-abstract-method lambda conversion.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How many interfaces can a single Kotlin class implement?",
                        options = listOf("At most 1", "At most 2", "As many as needed (multiple implementation)", "0 if it extends a class"),
                        correctIndices = setOf(2),
                        explanation = "Kotlin allows single class inheritance + unlimited interface implementation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `interface Counter { var clicks: Int = 0 }` fail to compile?",
                        options = listOf(
                            "Interfaces only support `String`",
                            "Interfaces have no state/backing fields, so `= 0` property initializers are forbidden",
                            "`clicks` must be `private`",
                            "Missing `open`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Declare `var clicks: Int` abstractly and let implementing classes hold the backing field.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Marking a Kotlin interface with `fun interface` allows callers to construct it directly using a lambda `{ ... }`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! SAM conversion works for any `fun interface` with exactly 1 abstract method.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `CourseArticle(\"Kotlin\", \"OOP\").formatShareSnippet()` return?",
                        options = listOf(
                            "Null",
                            "Check out 'Kotlin' on CodeMaster Academy!",
                            "Kotlin",
                            "Compile error",
                        ),
                        correctIndices = setOf(1),
                        explanation = "It uses the default method body from `Shareable` reading `override val shareTitle`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why do Clean Architecture apps define `interface AcademyRepository` instead of passing `LocalAcademyRepository` directly into `ViewModel`?",
                        options = listOf(
                            "Interfaces run faster",
                            "Decouples the ViewModel from Room/Network implementation so fast JVM unit tests can swap in a fake repository",
                            "Required by `StateFlow`",
                            "Saves APK size",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Programming to an interface makes layers testable and swappable.",
                    ),
                ),
                previousLessonId = "kt-lesson-118",
                nextLessonId = "kt-lesson-120",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 21,
            title = "Interfaces & SAM Contracts",
            description = "Multi-interface implementation, default methods, and `fun interface`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module22(): CourseModule {
        val modId = "kt-level-06-module-22"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-120",
                moduleId = modId,
                orderIndex = 22,
                title = "Resolving Interface Conflicts (super<T>)",
                shortDescription = "Resolve diamond-method collisions unambiguously using Kotlin's qualified `super<InterfaceName>.method()` syntax.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Identify why implementing two interfaces with matching default methods triggers a compiler ambiguity error.",
                    "Override the colliding method and delegate selectively via `super<InterfaceA>.fn()` and `super<InterfaceB>.fn()`.",
                ),
                introduction = "When a class implements `Auditable` and `Loggable` and BOTH define a default `fun printSummary()`, which one should run? Kotlin refuses to guess—requiring you to override `printSummary()` and resolve it explicitly with `super<Type>`!",
                theory = """
                    Diamond conflict resolution rule:
                    • If two implemented supertypes (`InterfaceA`, `InterfaceB`, or `open class Base` + `InterfaceB`) define the same method signature (at least one with a body), the subclass **MUST** `override` it!
                    • Inside your override, call either or both parent versions cleanly using angle brackets:
                      `super<InterfaceA>.action()`
                      `super<InterfaceB>.action()`
                """,
                definitions = listOf(
                    "Diamond Conflict" to "Method signature collision when a class inherits identical method signatures from two or more supertypes.",
                    "Qualified super<T>" to "Syntax explicitly targeting a specific parent interface or superclass implementation.",
                ),
                syntax = """
                    class DualLogger : ConsoleTarget, FileTarget {
                        override fun log(msg: String) {
                            super<ConsoleTarget>.log(msg)
                            super<FileTarget>.log(msg)
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "super<Type>.fn()" to "Calls `fn()` specifically from `Type` among multiple supertypes.",
                ),
                codeTitle = "Combining Two Default Interface Implementations Safely",
                filePath = "src/main/kotlin/level06/InterfaceConflictResolution.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    interface ClickTrackable {
                        fun describe(): String = "Trackable"
                        fun emitEvent() { println("[Analytics] Recorded click") }
                    }

                    interface AccessibilitySupport {
                        fun describe(): String = "Accessible"
                        fun emitEvent() { println("[TalkBack] Announced click") }
                    }

                    class SmartButton(val label: String) : ClickTrackable, AccessibilitySupport {
                        override fun describe(): String =
                            "${'$'}label (${'$'}{super<ClickTrackable>.describe()} + ${'$'}{super<AccessibilitySupport>.describe()})"

                        override fun emitEvent() {
                            super<ClickTrackable>.emitEvent()
                            super<AccessibilitySupport>.emitEvent()
                        }
                    }

                    fun main() {
                        val btn = SmartButton("Enroll Now")
                        println(btn.describe())
                        btn.emitEvent()
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–9 create two interfaces both defining default `describe()` and `emitEvent()`.",
                    "Lines 11–18 satisfy Kotlin's conflict requirement by overriding both and invoking each supertype explicitly with `super<...>`.",
                    "Lines 22–24 verify combined behavior runs cleanly.",
                ),
                expectedOutput = """
                    Enroll Now (Trackable + Accessible)
                    [Analytics] Recorded click
                    [TalkBack] Announced click
                """,
                androidExample = null,
                realWorldUseCase = "Combining analytics + accessibility mixins, dual cache + network logging traits, and state observers.",
                commonMistakes = listOf(
                    "Calling bare `super.emitEvent()` inside `SmartButton`—compiler rejects `Many supertypes available, please specify the one you mean in angle brackets`!",
                    "Assuming one interface automatically wins silently by declaration order.",
                ),
                debuggingGuide = listOf(
                    "Note that conflict resolution applies even if one interface method is abstract and the other has a default body—Kotlin still asks you to override explicitly so behavior is unambiguous.",
                ),
                exerciseTitle = "Delegate to Specific Interface",
                exercisePrompt = "Given `interface Fast { fun speed() = \"Fast\" }` and `interface Safe { fun speed() = \"Safe\" }`, create `class Hybrid : Fast, Safe` returning both via `super<Fast>` and `super<Safe>`.",
                exerciseStarterCode = """
                    interface Fast { fun speed() = "Fast" }
                    interface Safe { fun speed() = "Safe" }

                    // Declare Hybrid resolving speed()

                    fun main() {
                        println(Hybrid().speed())
                    }
                """,
                exerciseHint = "`override fun speed() = \"${'$'}{super<Fast>.speed()} & ${'$'}{super<Safe>.speed()}\"`.",
                exerciseSolution = """
                    interface Fast { fun speed() = "Fast" }
                    interface Safe { fun speed() = "Safe" }

                    class Hybrid : Fast, Safe {
                        override fun speed(): String = "${'$'}{super<Fast>.speed()} & ${'$'}{super<Safe>.speed()}"
                    }

                    fun main() {
                        println(Hybrid().speed())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin resolves multiple-interface collisions explicitly rather than picking silently.",
                    "Use `override` + `super<InterfaceName>.method()` to pick or combine supertype behaviors.",
                ),
                references = listOf("Kotlin Docs: Resolving Overriding Conflicts"),
                topics = listOf(
                    "Interface Collisions" to "Compiler enforcement of explicit conflict resolution.",
                    "Qualified super<T>" to "Selecting or combining multiple default implementations.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens when `class C : A, B` implements two interfaces that BOTH define default `fun run()`?",
                        options = listOf(
                            "`A.run()` wins automatically because `A` is listed first",
                            "`B.run()` wins",
                            "Compile error until `C` overrides `run()` explicitly",
                            "Both run in sequence automatically",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Kotlin requires explicit `override fun run()` whenever multiple supertypes declare the same signature.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which syntax calls `A`'s default `run()` inside `C`?",
                        options = listOf("A.super.run()", "super<A>.run()", "A::run()", "super(A).run()"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin uses angle-bracket qualified `super<Interface>.method()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Inside `SmartButton.emitEvent()`, you can call BOTH `super<ClickTrackable>.emitEvent()` AND `super<AccessibilitySupport>.emitEvent()`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! You may call either one, both, or completely replace them.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does `super.describe()` fail inside `SmartButton`?",
                        options = listOf(
                            "`describe()` is private",
                            "Ambiguous `super`: Kotlin doesn't know whether you mean `ClickTrackable` or `AccessibilitySupport`",
                            "Interfaces can't use `super`",
                            "`String` cannot concatenate",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Always qualify `super<ClickTrackable>.describe()` when two supertypes share that method.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `SmartButton(\"Pay\").describe()` return?",
                        options = listOf(
                            "Pay",
                            "Trackable",
                            "Pay (Trackable + Accessible)",
                            "Accessible",
                        ),
                        correctIndices = setOf(2),
                        explanation = "It interpolates `label`, `super<ClickTrackable>.describe()`, and `super<AccessibilitySupport>.describe()`.",
                    ),
                ),
                previousLessonId = "kt-lesson-119",
                nextLessonId = "kt-lesson-121",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 22,
            title = "Interface Conflicts & super<T>",
            description = "Handling multi-interface collisions cleanly with `super<InterfaceName>`.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module23(): CourseModule {
        val modId = "kt-level-06-module-23"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-121",
                moduleId = modId,
                orderIndex = 23,
                title = "Composition Over Inheritance & Liskov Substitution",
                shortDescription = "Recognize fragile inheritance hierarchies, enforce Liskov Substitution (LSP), and refactor 'Is-A' misuse into clean 'Has-A' composition.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Identify classic inheritance traps (e.g., inheriting from `ArrayList` or `Square : Rectangle`).",
                    "Understand the Liskov Substitution Principle (subtypes must never break parent guarantees).",
                    "Refactor inheritance misuse into clean composition + interface contracts.",
                ),
                introduction = "Just because two classes share 3 lines of code does NOT mean one should inherit the other! Deep, unnatural inheritance hierarchies break quickly—which is why modern Kotlin favors **Composition over Inheritance**.",
                theory = """
                    **Liskov Substitution Principle (LSP)**: Wherever code expects a `Parent`, passing any `Child` must behave safely WITHOUT throwing `UnsupportedOperationException` or breaking parent invariants!
                    • Classic LSP violation: `Penguin : FlyingBird` throwing `UnsupportedOperationException` in `fly()`!
                    • Classic Fragile Base Class bug: `CountingList : ArrayList` overrides `add()` AND `addAll()`, double-counting elements when `ArrayList.addAll()` internally calls `add()`!
                    • **Fix (Composition)**: `class CountingList(private val inner: MutableList<T>)` holds a private `MutableList` and forwards cleanly without depending on `ArrayList`'s internal implementation!
                """,
                definitions = listOf(
                    "Liskov Substitution Principle" to "Subtypes must honor all contracts and invariants promised by their supertype without surprising failures.",
                    "Fragile Base Class Problem" to "Subclass breaking silently when superclass internal implementation details change.",
                ),
                syntax = """
                    // Prefer composition (Has-A) over fragile subclassing:
                    class AuditedStorage(private val engine: StorageEngine) {
                        fun write(key: String, value: String) {
                            println("[AUDIT] Writing ${'$'}key")
                            engine.save(key, value)
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "private val dependency" to "Composes behavior cleanly via dependency injection instead of inheritance.",
                ),
                codeTitle = "Refactoring Broken Inheritance into Clean Composition",
                filePath = "src/main/kotlin/level06/CompositionOverInheritance.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    // LSP-safe capability separation instead of forcing every Bird to fly:
                    interface Bird {
                        val species: String
                    }

                    interface CanFly {
                        fun fly(): String
                    }

                    class Eagle(override val species: String = "Golden Eagle") : Bird, CanFly {
                        override fun fly(): String = "${'$'}species soars smoothly!"
                    }

                    class Penguin(override val species: String = "Emperor Penguin") : Bird {
                        fun swim(): String = "${'$'}species glides underwater!"
                    }

                    // Composition avoids fragile base-class double-counting bugs:
                    class InstrumentedBucket<T> {
                        private val items = mutableListOf<T>()
                        var totalAddedEver: Int = 0
                            private set

                        fun add(item: T) {
                            items.add(item)
                            totalAddedEver++
                        }

                        fun addAll(batch: List<T>) {
                            items.addAll(batch)
                            totalAddedEver += batch.size
                        }

                        fun snapshot(): List<T> = items.toList()
                    }

                    fun main() {
                        val fliers: List<CanFly> = listOf(Eagle())
                        fliers.forEach { println(it.fly()) }
                        println(Penguin().swim())

                        val bucket = InstrumentedBucket<String>()
                        bucket.add("Kotlin")
                        bucket.addAll(listOf("Compose", "Coroutines"))
                        println("Items=${'$'}{bucket.snapshot()} | Total added=${'$'}{bucket.totalAddedEver}")
                    }
                """,
                lineByLine = listOf(
                    "Lines 2–16 split `CanFly` out of `Bird` so `Penguin` never inherits an unfulfillable `fly()` method.",
                    "Lines 19–35 compose `mutableListOf<T>()` privately inside `InstrumentedBucket`, guaranteeing `totalAddedEver == 3` regardless of internal `ArrayList` mechanics.",
                ),
                expectedOutput = """
                    Golden Eagle soars smoothly!
                    Emperor Penguin glides underwater!
                    Items=[Kotlin, Compose, Coroutines] | Total added=3
                """,
                androidExample = """
                    // Notice Jetpack Compose itself uses Composition of small functions (`Row { Icon(); Text() }`) instead of Android's legacy deep `View -> TextView -> Button -> MaterialButton` inheritance!
                """,
                realWorldUseCase = "Clean Architecture repositories, Jetpack Compose UI composition, and capability interfaces.",
                commonMistakes = listOf(
                    "Inheriting `class AdminScreen : LoginScreen` merely to reuse 1 helper function—extract a shared helper or composable instead!",
                    "Overriding a parent method just to throw `UnsupportedOperationException`.",
                ),
                debuggingGuide = listOf(
                    "Before writing `class B : A()`, apply the true 'Is-A' + LSP test: Does EVERY behavior of `A` hold 100% faithfully for `B`?",
                ),
                exerciseTitle = "Fix a Broken Swimmable Hierarchy",
                exercisePrompt = "Split `interface Device { val name: String }` and `interface Rechargeable { fun batteryPercent(): Int }` so a corded `DesktopPc` doesn't implement `batteryPercent()`.",
                exerciseStarterCode = """
                    // Declare Device, Rechargeable, Laptop (both), DesktopPc (Device only)
                """,
                exerciseHint = "`Laptop : Device, Rechargeable` and `DesktopPc : Device`.",
                exerciseSolution = """
                    interface Device { val name: String }
                    interface Rechargeable { fun batteryPercent(): Int }

                    class Laptop(override val name: String) : Device, Rechargeable {
                        override fun batteryPercent(): Int = 85
                    }

                    class DesktopPc(override val name: String) : Device
                """,
                miniProject = null,
                summary = listOf(
                    "Favor Composition + narrow Interfaces over deep Inheritance hierarchies.",
                    "Never violate Liskov Substitution by throwing `UnsupportedOperationException` in a subclass override.",
                ),
                references = listOf("Effective Java / Kotlin Item: Favor Composition over Inheritance"),
                topics = listOf(
                    "Composition vs Inheritance" to "Avoiding fragile base-class bugs cleanly.",
                    "Liskov Substitution (LSP)" to "Honoring supertype contracts without unsupported stubs.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which violates the Liskov Substitution Principle (LSP)?",
                        options = listOf(
                            "`Penguin` implementing `Bird` while only `Eagle` implements `CanFly`",
                            "`Penguin` inheriting `FlyingBird` and throwing `UnsupportedOperationException` inside `override fun fly()`",
                            "`InstrumentedBucket` wrapping a private `MutableList`",
                            "Composing `Engine` inside `Car`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Throwing `UnsupportedOperationException` breaks callers expecting any `FlyingBird` to fly safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Jetpack Compose prefers small composable composition (`Has-A`) over deep class inheritance hierarchies.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Compose eliminates legacy `View` inheritance trees completely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can subclassing `ArrayList` break a naive `add` counter when `addAll` runs?",
                        options = listOf(
                            "`ArrayList` is `final`",
                            "If `ArrayList.addAll` calls `this.add()` internally, BOTH overridden `addAll` and `add` increment the counter—double-counting items!",
                            "`Int` overflows",
                            "Kotlin blocks `ArrayList`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Inheritance couples subclasses to parent self-calls (`addAll -> add`); composition isolates you completely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `bucket.totalAddedEver` equal after `bucket.add(\"A\"); bucket.addAll(listOf(\"B\", \"C\"))`?",
                        options = listOf("2", "3", "5", "6"),
                        correctIndices = setOf(1),
                        explanation = "`1 + 2 = 3` accurately with zero double-counting.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "When is composition strictly better than inheritance?",
                        options = listOf(
                            "When reusing helper functions or wrapping collections (`MutableList`)",
                            "When sharing behaviors selectively across unrelated classes",
                            "When needing to swap implementations at runtime (dependency injection)",
                            "Never—always inherit everything",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Composition supports flexible, decoupled, testable architectures.",
                    ),
                ),
                previousLessonId = "kt-lesson-120",
                nextLessonId = "kt-lesson-122",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 23,
            title = "Composition vs Inheritance (LSP)",
            description = "Fragile base classes, Liskov Substitution, and composition-first design.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module24(): CourseModule {
        val modId = "kt-level-06-module-24"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-122",
                moduleId = modId,
                orderIndex = 24,
                title = "Sealed Hierarchies & Project: Banking Transaction Model",
                shortDescription = "Model closed polymorphic state variants with `sealed class` / `sealed interface` while building Project 7: Banking Transaction Model.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 18,
                objectives = listOf(
                    "Contrast `enum class` (single instance per constant) with `sealed class`/`sealed interface` (rich per-variant payloads).",
                    "Enjoy exhaustive compiler-checked `when (tx)` branches with automatic smart casts.",
                    "Build Project 7: Banking Transaction Model (`Deposit`, `Withdrawal`, `Transfer`, `ServiceFee`).",
                ),
                introduction = "Enums are great when each option holds fixed constant data—but a banking `Deposit` carries `(amount, sourceBank)`, a `Transfer` carries `(amount, recipientAccount)`, and a `ServiceFee` carries `(amount, reason)`. **`sealed` hierarchies** combine polymorphism with exhaustive compiler safety!",
                theory = """
                    **Sealed Class / Sealed Interface:**
                    • Restricted hierarchy: All direct subclasses MUST live inside the **same module/package**, so the Kotlin compiler knows every possible subtype at compile time!
                    • Unlike enums, each subtype can be a `data class` (multiple instances with unique payloads), `data object` (singleton state like `Pending`), or regular class.
                    • `when (tx)` requires **NO `else` branch**—if you add a new transaction variant later, the compiler pinpoints every `when` block to update!
                    • Inside each `is BankTransaction.Deposit ->` branch, Kotlin **smart-casts `tx`** automatically!
                """,
                definitions = listOf(
                    "sealed interface / class" to "A restricted type hierarchy whose complete set of subtypes is known at compile time for exhaustive `when` matching.",
                    "Algebraic Data Type (Sum Type)" to "A closed union of distinct variants where each variant holds its own specialized fields.",
                ),
                syntax = """
                    sealed interface BankTransaction {
                        val id: String
                        val amount: Double
                        data class Deposit(override val id: String, override val amount: Double, val channel: String) : BankTransaction
                        data class Withdrawal(override val id: String, override val amount: Double, val atmId: String) : BankTransaction
                    }
                """,
                syntaxSymbols = listOf(
                    "sealed interface" to "Closed polymorphic union supporting multiple subtypes with different payloads.",
                    "is Variant ->" to "Exhaustive smart-cast branch in `when`.",
                ),
                codeTitle = "Practical Project 7: Sealed Banking Transaction Model",
                filePath = "src/main/kotlin/level06/BankingTransactionModel.kt",
                projectSetupNotes = "Standalone OOP/sealed model file.",
                sourceCode = """
                    sealed interface BankTransaction {
                        val txId: String
                        val amount: Double

                        data class Deposit(
                            override val txId: String,
                            override val amount: Double,
                            val source: String,
                        ) : BankTransaction

                        data class Withdrawal(
                            override val txId: String,
                            override val amount: Double,
                            val atmCode: String,
                        ) : BankTransaction

                        data class Transfer(
                            override val txId: String,
                            override val amount: Double,
                            val recipientAccount: String,
                            val note: String = "",
                        ) : BankTransaction

                        data class Fee(
                            override val txId: String,
                            override val amount: Double,
                            val reason: String,
                        ) : BankTransaction
                    }

                    fun applyTransactionToBalance(balance: Double, tx: BankTransaction): Double = when (tx) {
                        is BankTransaction.Deposit -> balance + tx.amount
                        is BankTransaction.Withdrawal -> balance - tx.amount
                        is BankTransaction.Transfer -> balance - tx.amount
                        is BankTransaction.Fee -> balance - tx.amount
                    }

                    fun formatReceiptLine(tx: BankTransaction): String = when (tx) {
                        is BankTransaction.Deposit -> "[${'$'}{tx.txId}] +$${'$'}{tx.amount} from ${'$'}{tx.source}"
                        is BankTransaction.Withdrawal -> "[${'$'}{tx.txId}] -$${'$'}{tx.amount} @ ATM ${'$'}{tx.atmCode}"
                        is BankTransaction.Transfer -> "[${'$'}{tx.txId}] -$${'$'}{tx.amount} -> ${'$'}{tx.recipientAccount}"
                        is BankTransaction.Fee -> "[${'$'}{tx.txId}] -$${'$'}{tx.amount} Fee (${'$'}{tx.reason})"
                    }

                    fun main() {
                        val transactions = listOf(
                            BankTransaction.Deposit("TX-01", 1000.0, "Direct Payroll"),
                            BankTransaction.Withdrawal("TX-02", 200.0, "ATM-44"),
                            BankTransaction.Transfer("TX-03", 150.0, "ACC-889", "Rent"),
                            BankTransaction.Fee("TX-04", 5.0, "Wire Fee"),
                        )

                        var runningBalance = 0.0
                        transactions.forEach { tx ->
                            runningBalance = applyTransactionToBalance(runningBalance, tx)
                            println("${'$'}{formatReceiptLine(tx)} | Bal=$${'$'}runningBalance")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–29 define a `sealed interface BankTransaction` with shared `txId`/`amount` and 4 distinct `data class` variants.",
                    "Lines 31–36 compute balance deltas exhaustively without an `else` branch.",
                    "Lines 38–43 smart-cast `tx` in each `is` branch to access `tx.source`, `tx.atmCode`, `tx.recipientAccount`, or `tx.reason` directly.",
                    "Lines 54–58 fold all 4 transactions through the ledger cleanly.",
                ),
                expectedOutput = """
                    [TX-01] +$1000.0 from Direct Payroll | Bal=$1000.0
                    [TX-02] -$200.0 @ ATM ATM-44 | Bal=$800.0
                    [TX-03] -$150.0 -> ACC-889 | Bal=$650.0
                    [TX-04] -$5.0 Fee (Wire Fee) | Bal=$645.0
                """,
                androidExample = """
                    // Look at CodeMaster Academy's `UiState`:
                    // `sealed interface UiState<out T> { Loading, Success(data), Error(message) }`
                    // Sealed hierarchies are THE idiomatic Kotlin way to model Android UI states & Banking models!
                """,
                realWorldUseCase = "Banking ledgers, Android `UiState` (`Loading`/`Success`/`Error`), Navigation routes, and API result wrappers.",
                commonMistakes = listOf(
                    "Adding `else -> balance` at the bottom of a `when (tx)` on a sealed type—this disables the compiler's exhaustiveness check if you add `Refund` later!",
                    "Using a `sealed class` with an empty constructor when `sealed interface` is lighter and lets variants also extend another class if needed.",
                ),
                debuggingGuide = listOf(
                    "Always omit `else` when matching a `sealed` hierarchy inside `when` so adding any new variant immediately highlights every place needing handling.",
                ),
                exerciseTitle = "Add a Cashback Variant Thought Exercise",
                exercisePrompt = "Write `sealed interface UiResult { data object Loading : UiResult; data class Success(val count: Int) : UiResult; data class Failure(val msg: String) : UiResult }` and format it with exhaustive `when`.",
                exerciseStarterCode = """
                    // Declare UiResult and fun render(r: UiResult): String

                    fun main() {
                        println(render(UiResult.Success(130)))
                    }
                """,
                exerciseHint = "Match `UiResult.Loading -> ...`, `is UiResult.Success -> ...`, `is UiResult.Failure -> ...` without `else`.",
                exerciseSolution = """
                    sealed interface UiResult {
                        data object Loading : UiResult
                        data class Success(val count: Int) : UiResult
                        data class Failure(val msg: String) : UiResult
                    }

                    fun render(r: UiResult): String = when (r) {
                        UiResult.Loading -> "Loading..."
                        is UiResult.Success -> "Loaded ${'$'}{r.count} items"
                        is UiResult.Failure -> "Error: ${'$'}{r.msg}"
                    }

                    fun main() {
                        println(render(UiResult.Success(130)))
                    }
                """,
                miniProject = "Practical Project 7: Add a `BankTransaction.Refund(txId, amount, originalTxId)` variant and observe how the compiler flags both `when` blocks until handled!",
                summary = listOf(
                    "`sealed` classes and interfaces represent closed sets of polymorphic variants with distinct payloads.",
                    "Exhaustive `when` + automatic smart casts eliminate casting boilerplate and missed-case bugs.",
                ),
                references = listOf("Kotlin Docs: Sealed Classes and Interfaces"),
                topics = listOf(
                    "Sealed Hierarchies" to "`sealed interface` / `sealed class` vs `enum class`.",
                    "Banking Transaction Model" to "Deposit, Withdrawal, Transfer, and Fee variants with exhaustive `when`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When should you choose a `sealed interface` over an `enum class`?",
                        options = listOf(
                            "When all variants hold identical fixed data",
                            "When different variants need different instance-specific payload fields (e.g., `Deposit(source)` vs `Transfer(recipientAccount)`)",
                            "Only for numbers",
                            "Never—enums replace sealed types",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Sealed hierarchies allow distinct `data class` variants with variant-specific fields and multiple instances.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `when (tx)`, omitting the `else` branch ensures a compile error if a new `BankTransaction.Refund` subtype is added later.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Exhaustive `when` checking guarantees every sealed variant is handled.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is the final `runningBalance` after `Deposit(1000)`, `Withdrawal(200)`, `Transfer(150)`, and `Fee(5)`?",
                        options = listOf("1000.0", "650.0", "645.0", "800.0"),
                        correctIndices = setOf(2),
                        explanation = "`1000 - 200 - 150 - 5 = 645.0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `formatReceiptLine` access `tx.atmCode` inside `is BankTransaction.Withdrawal ->` without casting manually?",
                        options = listOf(
                            "`atmCode` belongs to `BankTransaction`",
                            "Kotlin's compiler performs automatic Smart Casting inside the `is` branch",
                            "Reflection reads `atmCode`",
                            "Dynamic typing",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Once `tx is BankTransaction.Withdrawal` succeeds, Kotlin smart-casts `tx` inside that branch.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which variant syntax is preferred for a stateless sealed variant like `Loading` in Kotlin 1.9+?",
                        options = listOf("`class Loading()`", "`data object Loading`", "`enum Loading`", "`var Loading`"),
                        correctIndices = setOf(1),
                        explanation = "`data object` gives a singleton with clean `toString()` (`\"Loading\"`) and equality.",
                    ),
                ),
                previousLessonId = "kt-lesson-121",
                nextLessonId = "kt-lesson-123",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-06",
            orderIndex = 24,
            title = "Sealed Types & Banking Transaction Model",
            description = "`sealed class`/`sealed interface` exhaustive matching and Project 7: Banking Transaction Model.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
