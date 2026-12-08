package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level8ContentPart2 {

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
        val modId = "kt-level-08-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-165",
                moduleId = modId,
                orderIndex = 9,
                title = "Initialization Order in Inheritance",
                shortDescription = "Trace exact Base-before-Derived initialization sequence and avoid the classic NPE bug from calling `open` members in a base `init` block.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Predict exact construction sequence across base and derived classes.",
                    "Demonstrate why reading an `open`/`abstract` member inside a base `init` returns `null`/`0`!",
                    "Fix base `init` traps using lazy computation or explicit factory/lifecycle hooks.",
                ),
                introduction = "One of the most infamous Kotlin runtime bugs—crashing with `NullPointerException` despite zero `!!` operators—happens when a superclass `init` block touches an `open` or `abstract` member overridden by a subclass!",
                theory = """
                    Exact inheritance construction sequence:
                    1. Derived constructor evaluates arguments to pass to `: Base(...)`.
                    2. **`Base` runs ALL its property initializers and `init` blocks** (top to bottom).
                    3. Only AFTER `Base` completes do **`Derived` property initializers and `init` blocks** run!
                    4. Therefore, during Step 2, every `val` declared on `Derived` is still uninitialized (`null` / `0` / `false` in JVM bytecode)!
                    - **Golden Rule**: NEVER call an `open` method or read an `open`/`abstract` property inside a superclass constructor or `init` block!
                """,
                definitions = listOf(
                    "Derived Initialization Trap" to "Calling an overridable method/property inside a base `init` block, causing the subclass override to run before subclass properties are initialized.",
                ),
                syntax = """
                    // SAFE: avoid `open`/`abstract` reads in `init`; compute lazily or via factory!
                    abstract class BaseComponent {
                        protected abstract val name: String
                        val banner: String by lazy { "Component: ${'$'}name" }
                    }
                """,
                syntaxSymbols = listOf(
                    "by lazy { ... }" to "Defers reading `abstract val name` safely until after full construction.",
                ),
                codeTitle = "Tracing Base -> Derived Order & Fixing Base init NPE",
                filePath = "src/main/kotlin/level08/InheritanceInitOrder.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    open class BaseNode(rawId: String) {
                        val baseStep1 = "1.Base-Prop(${'$'}rawId)".also(::println)
                        init { println("2.Base-Init") }
                    }

                    class ChildNode(id: String) : BaseNode(id) {
                        val childStep3 = "3.Child-Prop".also(::println)
                        init { println("4.Child-Init") }
                    }

                    // Safe pattern avoiding `open` call during init:
                    abstract class ReportBase {
                        abstract val sectionTitle: String
                        fun formattedHeader(): String = "=== ${'$'}{sectionTitle.uppercase()} ==="
                    }

                    class SalesReport(override val sectionTitle: String) : ReportBase()

                    fun main() {
                        ChildNode("N-1")
                        val r = SalesReport("Q4 Revenue")
                        println("5.Safe Header -> ${'$'}{r.formattedHeader()}")
                    }
                """,
                lineByLine = listOf(
                    "`BaseNode` property initializers and `init` execute completely (`1`, `2`) before `ChildNode` starts.",
                    "`ChildNode` properties and `init` execute strictly afterward (`3`, `4`).",
                    "`ReportBase` exposes `formattedHeader()` as a method called *after* construction instead of reading `sectionTitle` inside `init`.",
                ),
                expectedOutput = """
                    1.Base-Prop(N-1)
                    2.Base-Init
                    3.Child-Prop
                    4.Child-Init
                    5.Safe Header -> === Q4 REVENUE ===
                """,
                androidExample = """
                    // Android Activity/Fragment/View Note:
                    // Never depend on subclass `override` properties inside an `open` parent class's `init { ... }`; wait for `onCreate` or `onStart`!
                """,
                realWorldUseCase = "Preventing cryptic `NullPointerException`s inside framework base classes and view hierarchies.",
                commonMistakes = listOf(
                    "Writing `init { register(this.tag) }` inside an `abstract class` where `tag` is `abstract val tag: String`—passes `null`!",
                ),
                debuggingGuide = listOf(
                    "When a stack trace throws `NullPointerException` inside `<init>` on a non-null property, immediately look for an `open`/`abstract` member read inside a superclass `init` block!",
                ),
                exerciseTitle = "Fix Unsafe Base init Read",
                exercisePrompt = "Refactor `abstract class Plugin { abstract val id: String; init { println(id.uppercase()) } }` so calling `logId()` works safely without NPE.",
                exerciseStarterCode = """
                    abstract class UnsafePlugin {
                        abstract val id: String
                        init { println(id.uppercase()) } // BUG!
                    }
                """,
                exerciseHint = "Remove `init` and move `println(id.uppercase())` into `fun logId()` or `by lazy`.",
                exerciseSolution = """
                    abstract class SafePlugin {
                        abstract val id: String
                        fun logId() = println(id.uppercase())
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Superclass properties & `init` blocks always complete BEFORE subclass properties & `init` blocks.",
                    "Never read `open`/`abstract` members or invoke `open` methods from inside `init` or constructor arguments.",
                ),
                references = listOf("Kotlin Docs: Derived Class Initialization Order"),
                topics = listOf(
                    "Base-Before-Derived Order" to "Strict sequence of argument evaluation, base init, and derived init.",
                    "Eliminating Base-init NPEs" to "Using post-construction methods or `by lazy` instead of base `init` reads.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which runs FIRST when instantiating `ChildNode(\"N-1\")`?",
                        options = listOf(
                            "`ChildNode`'s `init` block",
                            "`BaseNode`'s property initializers & `init` block",
                            "`ChildNode`'s property initializers",
                            "They run simultaneously",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Base class initialization completes entirely before derived class properties or `init` run.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What runtime error occurs if `Base` calls an `open fun setup() { println(name.length) }` inside `Base.init` when `Derived` declares `override val name = \"Ada\"`?",
                        options = listOf(
                            "`NullPointerException` because `Derived.name` is still `null` while `Base.init` runs",
                            "Compile-time error always",
                            "Prints `3`",
                            "StackOverflowError",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Kotlin's compiler even emits a warning ('Leaking this in constructor') because `Derived.name` is `null` during `Base.init`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Using `val tag: String by lazy { ... }` in a base class prevents reading an uninitialized `abstract val` during construction.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True, as long as `tag` isn't touched until after construction completes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is the 3rd line printed by `ChildNode(\"N-1\")`?",
                        options = listOf("1.Base-Prop(N-1)", "2.Base-Init", "3.Child-Prop", "4.Child-Init"),
                        correctIndices = setOf(2),
                        explanation = "Order: Base props (`1`) -> Base init (`2`) -> Child props (`3`) -> Child init (`4`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can Kotlin produce an `NPE` with zero `!!` or nullable types when calling an `open` method inside `init`?",
                        options = listOf(
                            "JVM allocates object fields as `null`/`0` before derived initializers assign their non-null values",
                            "Because `init` turns `val` into `Any?`",
                            "Because Kotlin skips null checks in `abstract` classes",
                            "JVM disables constructors",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Before the derived initializer executes, JVM memory slots hold `null` for reference types.",
                    ),
                ),
                previousLessonId = "kt-lesson-164",
                nextLessonId = "kt-lesson-166",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 9,
            title = "Initialization Order in Inheritance",
            description = "Master Base-before-Derived initialization sequence and eliminate constructor NPE traps.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-08-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-166",
                moduleId = modId,
                orderIndex = 10,
                title = "Runtime Polymorphism",
                shortDescription = "Dispatch concrete behavior dynamically through shared supertypes and build Project 2: Employee Payroll System.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Process heterogeneous collections uniformly through a single supertype contract.",
                    "Understand JVM dynamic method dispatch (vtable lookup on runtime instance type).",
                    "Build Project 2: Employee Payroll System supporting salaried, hourly, and commission staff cleanly.",
                ),
                introduction = "When finance clicks 'Run Monthly Payroll', payroll code shouldn't contain `if (emp is Salaried) ... else if (emp is Hourly) ...`! Runtime polymorphism lets one `payrollItem.calculateMonthlyPayCents()` call execute the exact concrete rule automatically.",
                theory = """
                    How **Runtime Polymorphism (Dynamic Dispatch)** works:
                    - A variable has a **compile-time (static) type** (`val staff: PayrollEmployee`) and holds a **runtime (actual) instance** (`HourlyContractor(...)`).
                    - When calling an overridden method (`staff.calculatePayCents()`), the JVM resolves the implementation from the **actual runtime class**, NOT the reference type!
                    - Adding a 4th pay structure (`InternStipend`) requires **zero modifications** to `PayrollRunner`!
                """,
                definitions = listOf(
                    "Runtime Polymorphism" to "Dynamic method dispatch selecting the concrete override matching the actual runtime object type rather than the declared reference type.",
                ),
                syntax = """
                    fun runPayroll(staff: List<PayrollEmployee>): Long =
                        staff.sumOf { it.calculateMonthlyPayCents() } // Dynamic dispatch!
                """,
                syntaxSymbols = listOf(
                    "it.calculateMonthlyPayCents()" to "Invokes the runtime subclass implementation on every element seamlessly.",
                ),
                codeTitle = "Practical Project 2: Employee Payroll System",
                filePath = "src/main/kotlin/level08/EmployeePayrollSystem.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 2 models `PayrollEmployee` contract implemented polymorphically by `SalariedEmployee`, `HourlyContractor`, and `CommissionSalesRep`, orchestrated by `PayrollBatchRunner`.",
                sourceCode = """
                    package level08

                    abstract class PayrollEmployee(val empId: String, val fullName: String) {
                        abstract fun calculateMonthlyPayCents(): Long
                        open fun payCategory(): String = "Regular"

                        fun generatePayslipLine(): String =
                            "[${'$'}empId] ${'$'}fullName (${'$'}{payCategory()}) -> $${'$'}{"%.2f".format(calculateMonthlyPayCents() / 100.0)}"
                    }

                    class SalariedEmployee(id: String, name: String, private val annualSalaryCents: Long) :
                        PayrollEmployee(id, name) {
                        override fun payCategory() = "Salaried"
                        override fun calculateMonthlyPayCents(): Long = annualSalaryCents / 12L
                    }

                    class HourlyContractor(
                        id: String,
                        name: String,
                        private val hourlyRateCents: Long,
                        private val hoursWorked: Int,
                    ) : PayrollEmployee(id, name) {
                        override fun payCategory() = "Hourly"
                        override fun calculateMonthlyPayCents(): Long {
                            val regular = hoursWorked.coerceAtMost(160) * hourlyRateCents
                            val overtime = (hoursWorked - 160).coerceAtLeast(0) * (hourlyRateCents * 3 / 2)
                            return regular + overtime
                        }
                    }

                    class CommissionSalesRep(
                        id: String,
                        name: String,
                        private val baseMonthlyCents: Long,
                        private val closedSalesCents: Long,
                        private val commissionPercent: Int,
                    ) : PayrollEmployee(id, name) {
                        override fun payCategory() = "Commission"
                        override fun calculateMonthlyPayCents(): Long =
                            baseMonthlyCents + (closedSalesCents * commissionPercent / 100L)
                    }

                    object PayrollBatchRunner {
                        fun totalDisbursementCents(roster: List<PayrollEmployee>): Long =
                            roster.sumOf { it.calculateMonthlyPayCents() }
                    }

                    fun main() {
                        val roster: List<PayrollEmployee> = listOf(
                            SalariedEmployee("E-101", "Vikram Desai", 14_400_000L),
                            HourlyContractor("E-102", "Neha Roy", 5_000L, hoursWorked = 170),
                            CommissionSalesRep("E-103", "Arjun Shah", 300_000L, 4_000_000L, commissionPercent = 10),
                        )
                        roster.forEach { println(it.generatePayslipLine()) }
                        println("Total Payroll = $${'$'}{"%.2f".format(PayrollBatchRunner.totalDisbursementCents(roster) / 100.0)}")
                    }
                """,
                lineByLine = listOf(
                    "`PayrollEmployee` defines the polymorphic contract (`calculateMonthlyPayCents`, `payCategory`) and reuses `generatePayslipLine()`.",
                    "`HourlyContractor` encapsulates 1.5x overtime above 160 hours completely inside its own override.",
                    "`PayrollBatchRunner` computes total disbursement across mixed types without any `when`/`is` type checks!",
                ),
                expectedOutput = """
                    [E-101] Vikram Desai (Salaried) -> $12000.00
                    [E-102] Neha Roy (Hourly) -> $8750.00
                    [E-103] Arjun Shah (Commission) -> $7000.00
                    Total Payroll = $27750.00
                """,
                androidExample = """
                    // Android Heterogeneous RecyclerView/LazyColumn Items:
                    // Different `FeedItem` types dispatch `renderBadge()` or delegate into specialized ViewHolders without messy giant `when` chains where open extensibility is needed!
                """,
                realWorldUseCase = "Payroll engines, tax calculators, multi-tier pricing, and extensible plugin executors.",
                commonMistakes = listOf(
                    "Falling back to giant `if (emp is ...) ... else if (emp is ...)` blocks when the logic belongs cleanly inside a polymorphic method on the supertype!",
                ),
                debuggingGuide = listOf(
                    "When tracing dynamic dispatch, remember JVM checks the concrete object instantiated on the heap, never the declared variable type.",
                ),
                exerciseTitle = "Add InternStipend Subtype",
                exercisePrompt = "Extend `PayrollEmployee` with `class InternEmployee(id: String, name: String, private val fixedStipendCents: Long)` returning `fixedStipendCents` and category `\"Intern\"`.",
                exerciseStarterCode = """
                    // Extend PayrollEmployee with InternEmployee
                """,
                exerciseHint = "Pass `(id, name)` to `PayrollEmployee` and override both `payCategory()` and `calculateMonthlyPayCents()`.",
                exerciseSolution = """
                    class InternEmployee(id: String, name: String, private val stipendCents: Long) : PayrollEmployee(id, name) {
                        override fun payCategory() = "Intern"
                        override fun calculateMonthlyPayCents(): Long = stipendCents
                    }
                """,
                miniProject = "Project 2 (`PayrollEmployee` -> `SalariedEmployee`, `HourlyContractor`, `CommissionSalesRep` + `PayrollBatchRunner`): Eliminates conditional pay branching via runtime polymorphism.",
                summary = listOf(
                    "Runtime polymorphism routes supertype calls directly to the concrete runtime subtype's override.",
                    "`PayrollBatchRunner` scales to new employee types with zero edits to the runner itself.",
                ),
                references = listOf("Kotlin Docs: Inheritance & Polymorphism"),
                topics = listOf(
                    "Dynamic Method Dispatch" to "Resolving overridden methods based on actual runtime type.",
                    "Eliminating `is` Switch Chains" to "Moving variant behavior onto polymorphic subclasses cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Given `val e: PayrollEmployee = HourlyContractor(\"1\", \"A\", 1000, 10)`, which `calculateMonthlyPayCents()` executes?",
                        options = listOf(
                            "`PayrollEmployee`'s abstract stub",
                            "`HourlyContractor`'s override based on its runtime type",
                            "Compile-time error",
                            "Always returns `0`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Runtime polymorphism dispatches overridden methods using the actual object's class (`HourlyContractor`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `HourlyContractor(\"E\", \"N\", 5000L, 170).calculateMonthlyPayCents()` return?",
                        options = listOf("850000", "875000", "800000", "1275000"),
                        correctIndices = setOf(1),
                        explanation = "Regular `160 * 5000 = 800,000` + Overtime `10 * 7500 = 75,000` -> `875,000` cents.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Adding a new `InternEmployee` subclass forces you to modify `PayrollBatchRunner.totalDisbursementCents`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `PayrollBatchRunner` interacts purely via `PayrollEmployee`, requiring zero edits.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `generatePayslipLine()` in `PayrollEmployee` print subtype-specific pay even though `generatePayslipLine()` itself isn't overridden?",
                        options = listOf(
                            "Calls inside `PayrollEmployee` (`payCategory()`, `calculateMonthlyPayCents()`) dispatch dynamically to the runtime subclass",
                            "It uses Java reflection",
                            "It reads `Companion`",
                            "It copies subclass fields",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`this.calculateMonthlyPayCents()` inside the superclass still uses dynamic dispatch on `this`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does replacing `if (x is A) ... else if (x is B) ...` with polymorphic overrides improve?",
                        options = listOf(
                            "Extensibility—new subtypes plug cleanly into existing orchestrators",
                            "Skips type checking completely",
                            "Disables garbage collection",
                            "Prevents constructors",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Each subtype encapsulates its own rules instead of scattering branches across orchestrators.",
                    ),
                ),
                previousLessonId = "kt-lesson-165",
                nextLessonId = "kt-lesson-167",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 10,
            title = "Runtime Polymorphism",
            description = "Use dynamic dispatch across heterogeneous hierarchies and build the Employee Payroll System.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-08-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-167",
                moduleId = modId,
                orderIndex = 11,
                title = "Compile-Time and Runtime Polymorphism",
                shortDescription = "Compare static overload resolution (compile-time) vs dynamic overriding (runtime) and avoid the classic static-overload surprise.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Distinguish compile-time polymorphism (function/operator overloading) from runtime polymorphism (overriding).",
                    "Trace why overloaded functions select based on the *declared reference type* at compile time, NOT the runtime object!",
                    "Know when to replace overloaded subtype parameters with dynamic dispatch.",
                ),
                introduction = "Quick challenge: suppose you write two overloads `fun format(s: Shape)` and `fun format(c: Circle)`, then call `format(shapeVar)` where `val shapeVar: Shape = Circle()`. Which overload runs? Hint: it's NOT `Circle`!",
                theory = """
                    Compile-time vs Runtime Polymorphism:
                    - **Compile-Time Polymorphism (Overloading)**: Multiple functions share the same name with different parameter types/counts (or `operator` overloads like `+`, `[]`). Kotlin resolves **which overload to call at compile time** using the variable's **static declared type**!
                    - **Runtime Polymorphism (Overriding)**: Subclasses `override` an inherited `open`/`abstract` member. The JVM chooses **which implementation runs at runtime** using the heap object's **actual runtime type**!
                    - **Static Dispatch Warning**: Never overload `fun process(a: Base)` and `fun process(b: Sub)` expecting runtime dispatch—it dispatches purely on compile-time reference type unless you use `when (x) { is Sub -> ... }` or polymorphic overriding!
                """,
                definitions = listOf(
                    "Compile-Time Polymorphism" to "Static resolution of overloaded functions or operators determined completely from static types at compilation.",
                    "Static vs Dynamic Binding" to "Binding calls at compile time (`overload` / `extension fun`) vs runtime (`override fun`).",
                ),
                syntax = """
                    // Overloading = Static (compile-time reference type wins!)
                    fun inspect(v: Vehicle) = "Generic"
                    fun inspect(c: Car) = "Car"
                    val v: Vehicle = Car()
                    // inspect(v) prints "Generic"!
                """,
                syntaxSymbols = listOf(
                    "inspect(v: Vehicle)" to "Chosen at compile time because `v`'s declared type is `Vehicle`!",
                ),
                codeTitle = "Proving Static Overload vs Dynamic Override Dispatch",
                filePath = "src/main/kotlin/level08/CompileVsRuntimePolymorphism.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    open class AlertMessage(val body: String) {
                        open fun channelName(): String = "General" // Runtime dispatch target!
                    }

                    class SmsAlert(body: String, val phone: String) : AlertMessage(body) {
                        override fun channelName(): String = "SMS(${'$'}phone)"
                    }

                    // Compile-time overloading (Static resolution!)
                    object Dispatcher {
                        fun describe(msg: AlertMessage): String = "Overload(AlertMessage) -> body=${'$'}{msg.body}"
                        fun describe(msg: SmsAlert): String = "Overload(SmsAlert) -> phone=${'$'}{msg.phone}"
                    }

                    // Also note: Extension functions resolve STATICALLY, just like overloads!
                    fun AlertMessage.tag(): String = "EXT-Base"
                    fun SmsAlert.tag(): String = "EXT-Sms"

                    fun main() {
                        val refAsBase: AlertMessage = SmsAlert("OTP: 4821", "+91-99000")
                        val refAsSms: SmsAlert = SmsAlert("OTP: 9910", "+91-88000")

                        println("1. Dynamic override: ${'$'}{refAsBase.channelName()}")
                        println("2. Static overload (AlertMessage ref): ${'$'}{Dispatcher.describe(refAsBase)}")
                        println("3. Static overload (SmsAlert ref): ${'$'}{Dispatcher.describe(refAsSms)}")
                        println("4. Static extension (AlertMessage ref): ${'$'}{refAsBase.tag()}")
                    }
                """,
                lineByLine = listOf(
                    "Line 1 (`refAsBase.channelName()`): Runtime dispatch inspects the heap `SmsAlert` instance -> prints `SMS(+91-99000)`.",
                    "Line 2 (`Dispatcher.describe(refAsBase)`): Static dispatch sees declared type `AlertMessage` -> calls `describe(AlertMessage)`, ignoring that `refAsBase` is actually an `SmsAlert`!",
                    "Line 3 (`Dispatcher.describe(refAsSms)`): Static type is `SmsAlert` -> calls `describe(SmsAlert)`.",
                    "Line 4 (`refAsBase.tag()`): Extension functions also resolve statically on declared receiver type -> prints `EXT-Base`!",
                ),
                expectedOutput = """
                    1. Dynamic override: SMS(+91-99000)
                    2. Static overload (AlertMessage ref): Overload(AlertMessage) -> body=OTP: 4821
                    3. Static overload (SmsAlert ref): Overload(SmsAlert) -> phone=+91-88000
                    4. Static extension (AlertMessage ref): EXT-Base
                """,
                androidExample = """
                    // Extension Function Surprise in Android:
                    // `fun View.render() ...` and `fun TextView.render() ...` — if held in a `view: View`, `view.render()` ALWAYS runs `View.render()`, NEVER `TextView.render()`!
                """,
                realWorldUseCase = "Avoiding subtle dispatching bugs in visitor/renderer utilities and Kotlin extension functions.",
                commonMistakes = listOf(
                    "Expecting extension functions or overloaded functions (`fun log(v: Base)`, `fun log(v: Sub)`) to dispatch dynamically like `override` methods!",
                ),
                debuggingGuide = listOf(
                    "If the wrong helper overload executes inside a generic loop `for (item in list)`, replace overloads with a virtual `override fun` on the interface or an explicit `when (item)`.",
                ),
                exerciseTitle = "Predict Extension & Overload Dispatch",
                exercisePrompt = "Fix `fun emit(a: AlertMessage)` so `SmsAlert` instances inside `List<AlertMessage>` execute `SmsAlert`-specific handling reliably.",
                exerciseStarterCode = """
                    fun handleAll(items: List<AlertMessage>) {
                        items.forEach { println(Dispatcher.describe(it)) } // Bug: always prints Base overload!
                    }
                """,
                exerciseHint = "Use `when (it) { is SmsAlert -> Dispatcher.describe(it); else -> Dispatcher.describe(it) }` or override a method on `AlertMessage`.",
                exerciseSolution = """
                    fun handleAll(items: List<AlertMessage>) {
                        items.forEach {
                            val out = when (it) {
                                is SmsAlert -> Dispatcher.describe(it)
                                else -> Dispatcher.describe(it)
                            }
                            println(out)
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Overloading and extension functions resolve **statically at compile time** using the declared variable type.",
                    "Overriding resolves **dynamically at runtime** using the actual object instance class.",
                ),
                references = listOf("Kotlin Docs: Extensions are Resolved Statically"),
                topics = listOf(
                    "Overloading vs Overriding" to "Static reference-type resolution vs dynamic runtime dispatch.",
                    "Static Extension Function Resolution" to "Why extension functions do not behave polymorphically.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val m: AlertMessage = SmsAlert(\"Hi\", \"999\")`, what does `m.tag()` return?",
                        options = listOf("`EXT-Sms`", "`EXT-Base`", "`null`", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "Extension functions resolve statically on `m`'s declared type (`AlertMessage`), returning `EXT-Base`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Kotlin mechanism selects implementations dynamically at runtime based on the heap instance?",
                        options = listOf(
                            "Function overloading",
                            "Method overriding (`open`/`abstract` + `override`)",
                            "Extension functions",
                            "Infix functions",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Only overridden virtual/interface methods use dynamic dispatch at runtime.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Overloaded methods `describe(AlertMessage)` and `describe(SmsAlert)` pick the `SmsAlert` version even when called with a variable typed as `AlertMessage`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Overload selection happens at compile time based solely on the expression's static type.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `refAsBase.channelName()` printing `SMS(+91-99000)` while `Dispatcher.describe(refAsBase)` prints `Overload(AlertMessage)`?",
                        options = listOf(
                            "`channelName` is an overridden virtual method (dynamic dispatch), whereas `describe` is overloaded (static binding)",
                            "`channelName` is an extension function",
                            "`Dispatcher` is an `object`",
                            "Kotlin randomizes dispatch",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Virtual overrides dispatch dynamically on the receiver; overloads bind statically on argument types.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "If you have a `List<Shape>` and need specialized rendering for `Circle` vs `Rect`, what works reliably?",
                        options = listOf(
                            "Overloaded top-level `draw(Circle)` / `draw(Rect)` called directly in `list.forEach { draw(it) }`",
                            "An overridden `fun draw()` on `Shape` OR an exhaustive `when (shape)` on a `sealed` hierarchy",
                            "Extension functions `fun Circle.draw()` called on `Shape`",
                            "Changing `val` to `var`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Either virtual overriding or exhaustive `when` inspects the actual runtime subtype reliably.",
                    ),
                ),
                previousLessonId = "kt-lesson-166",
                nextLessonId = "kt-lesson-168",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 11,
            title = "Compile-Time and Runtime Polymorphism",
            description = "Contrast static overload & extension resolution with dynamic virtual dispatch.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-08-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-168",
                moduleId = modId,
                orderIndex = 12,
                title = "Interfaces Advanced",
                shortDescription = "Design decoupled domain boundaries with `interface` and `fun interface`, and build Project 3: Payment Gateway Abstraction.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Design clean architectural boundary contracts using Kotlin `interface`s.",
                    "Compare `interface` vs `abstract class` decision criteria rigorously.",
                    "Build Project 3: Payment Gateway Abstraction supporting swappable providers (`StripeGateway`, `UpiGateway`, `FakeGateway`).",
                ),
                introduction = "In professional Android and backend engineering, your checkout logic should NEVER care whether payments are processed by Stripe, Razorpay, UPI, or an in-memory unit-test fake. An `interface` draws that clean architectural boundary!",
                theory = """
                    Why interfaces beat base classes at system boundaries:
                    - Zero constructor or inheritance tax—a class can implement multiple interfaces without consuming its single superclass slot.
                    - Enables **zero-dependency Domain layers**: `domain` defines `interface PaymentGateway`; `:data` implements `StripePaymentGateway` and `FakeTestGateway`.
                    - Remember: **`fun interface`** (SAM interface) lets single-method capabilities be instantiated with `{ ... }` lambdas seamlessly!
                """,
                definitions = listOf(
                    "Boundary Interface" to "A behavior contract defined in the high-level domain layer and implemented by external infrastructure modules.",
                    "`fun interface` (SAM)" to "An interface with one single abstract method usable both as a standard class contract and via concise lambdas.",
                ),
                syntax = """
                    interface PaymentGateway {
                        val providerId: String
                        fun authorize(orderId: String, amountCents: Long): GatewayReceipt
                    }
                """,
                syntaxSymbols = listOf(
                    "interface PaymentGateway" to "Stateless boundary contract decoupling checkout flow from SDK specifics.",
                ),
                codeTitle = "Practical Project 3: Payment Gateway Abstraction",
                filePath = "src/main/kotlin/level08/PaymentGatewayAbstraction.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 3 models `PaymentGateway` interface, sealed `GatewayResult`, concrete `CardGateway` & `UpiGateway` + test fake `StubGateway`, and `CheckoutCoordinator`.",
                sourceCode = """
                    package level08

                    sealed interface GatewayResult {
                        data class Approved(val transactionId: String, val provider: String) : GatewayResult
                        data class Declined(val reason: String, val provider: String) : GatewayResult
                    }

                    interface PaymentGateway {
                        val providerId: String
                        fun charge(orderId: String, amountCents: Long): GatewayResult
                    }

                    class CardGateway(private val apiToken: String) : PaymentGateway {
                        override val providerId: String = "STRIPE_CARD"
                        override fun charge(orderId: String, amountCents: Long): GatewayResult {
                            if (apiToken.isBlank()) return GatewayResult.Declined("Missing API key", providerId)
                            if (amountCents <= 0L) return GatewayResult.Declined("Invalid amount", providerId)
                            return GatewayResult.Approved("STR-${'$'}orderId-${'$'}amountCents", providerId)
                        }
                    }

                    class UpiGateway : PaymentGateway {
                        override val providerId: String = "UPI_INSTANT"
                        override fun charge(orderId: String, amountCents: Long): GatewayResult {
                            if (amountCents > 10_000_000L) return GatewayResult.Declined("Exceeds UPI cap", providerId)
                            return GatewayResult.Approved("UPI-${'$'}orderId", providerId)
                        }
                    }

                    class CheckoutCoordinator(private val gateway: PaymentGateway) {
                        fun processOrder(orderId: String, totalCents: Long): GatewayResult {
                            return gateway.charge(orderId, totalCents)
                        }
                    }

                    fun main() {
                        val cardCheckout = CheckoutCoordinator(CardGateway("sk_live_demo"))
                        val upiCheckout = CheckoutCoordinator(UpiGateway())
                        println(cardCheckout.processOrder("ORD-71", 4900L))
                        println(upiCheckout.processOrder("ORD-72", 25_000_000L))
                    }
                """,
                lineByLine = listOf(
                    "`PaymentGateway` declares the minimal provider capability (`providerId` and `charge(...)`).",
                    "`CardGateway` and `UpiGateway` encapsulate completely unrelated vendor validation rules behind the same interface.",
                    "`CheckoutCoordinator` depends ONLY on `PaymentGateway`, making switching providers or unit testing instantaneous!",
                ),
                expectedOutput = """
                    Approved(transactionId=STR-ORD-71-4900, provider=STRIPE_CARD)
                    Declined(reason=Exceeds UPI cap, provider=UPI_INSTANT)
                """,
                androidExample = """
                    // Look at CodeMaster Academy's `AcademyRepository.kt`:
                    // `interface AcademyRepository` lets `RoomAcademyRepository` power Android while `LocalAcademyRepository` powers fast JVM unit tests!
                """,
                realWorldUseCase = "Payment gateways, repository abstractions, analytics sinks, and multiplatform expect/interface bridges.",
                commonMistakes = listOf(
                    "Putting vendor-specific fields (`stripeCustomerToken`) directly into the generic `PaymentGateway` interface (leaking implementation details across the boundary!).",
                ),
                debuggingGuide = listOf(
                    "Always pass vendor credentials (like `apiToken`) through the *concrete implementation's* constructor, keeping the shared interface clean and vendor-neutral!",
                ),
                exerciseTitle = "Create a Unit-Test FakePaymentGateway",
                exercisePrompt = "Implement `class FakePaymentGateway(var shouldApprove: Boolean = true) : PaymentGateway` for fast offline tests.",
                exerciseStarterCode = """
                    // Implement FakePaymentGateway : PaymentGateway
                """,
                exerciseHint = "Return `Approved(\"FAKE-\$orderId\", providerId)` if `shouldApprove`, else `Declined(\"Test decline\", providerId)`.",
                exerciseSolution = """
                    class FakePaymentGateway(var shouldApprove: Boolean = true) : PaymentGateway {
                        override val providerId: String = "FAKE_TEST"
                        override fun charge(orderId: String, amountCents: Long): GatewayResult =
                            if (shouldApprove) GatewayResult.Approved("FAKE-${'$'}orderId", providerId)
                            else GatewayResult.Declined("Test decline", providerId)
                    }
                """,
                miniProject = "Project 3 (`PaymentGateway` + `CardGateway` + `UpiGateway` + `CheckoutCoordinator`): Isolates checkout logic behind a clean, testable vendor-agnostic interface.",
                summary = listOf(
                    "Keep boundary interfaces vendor-neutral and inject provider secrets into concrete implementations.",
                    "Prefer `interface` over `abstract class` whenever no shared mutable state or constructor is needed.",
                ),
                references = listOf("Kotlin Docs: Interfaces & SAM Conversions"),
                topics = listOf(
                    "Vendor-Agnostic Boundary Contracts" to "Decoupling high-level coordinators from third-party SDKs.",
                    "Swappable Implementations & Test Fakes" to "Testing business workflows offline via in-memory fakes.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why should `apiToken` live on `CardGateway`'s constructor instead of `PaymentGateway`'s `charge()` method?",
                        options = listOf(
                            "Different gateways need completely different credentials; keeping `charge()` vendor-neutral avoids leaking Stripe details into UPI or tests",
                            "Interfaces cannot accept `String` parameters",
                            "`CardGateway` cannot have constructors",
                            "Kotlin forbids constructor args on classes",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Implementation-specific dependencies belong in concrete constructors, keeping abstractions clean.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Marking an interface `fun interface` is valid when it declares two abstract methods.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `fun interface` (SAM) requires strictly ONE abstract method (though any number of default methods are allowed).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `upiCheckout.processOrder(\"ORD-72\", 25_000_000L)` return?",
                        options = listOf(
                            "Approved(UPI-ORD-72)",
                            "Declined(reason=Exceeds UPI cap, provider=UPI_INSTANT)",
                            "Throws IllegalArgumentException",
                            "null",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`25_000_000L > 10_000_000L` triggers `GatewayResult.Declined`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which Android pattern in CodeMaster Academy follows this exact boundary architecture?",
                        options = listOf(
                            "`AcademyRepository` interface implemented by `RoomAcademyRepository` and `LocalAcademyRepository`",
                            "`Theme.kt` colors",
                            "`strings.xml` resources",
                            "`MainActivity` launcher icon",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Separating `AcademyRepository` from Room makes JVM testing instant and clean.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What fundamental capability can an `abstract class` have that a Kotlin `interface` CANNOT?",
                        options = listOf(
                            "Default method bodies",
                            "Constructors and property backing fields storing per-instance state",
                            "Abstract methods",
                            "Polymorphism",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Interfaces have no constructors and cannot hold backing fields.",
                    ),
                ),
                previousLessonId = "kt-lesson-167",
                nextLessonId = "kt-lesson-169",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 12,
            title = "Interfaces Advanced",
            description = "Design clean boundary interfaces, test doubles, and build the Payment Gateway Abstraction.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-08-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-169",
                moduleId = modId,
                orderIndex = 13,
                title = "Interface Default Implementations",
                shortDescription = "Compose rich shared behaviors from minimal abstract contracts using default interface methods, and build Project 4: Notification Service Architecture.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Build concrete helper methods (`sendBatch`, `formatMessage`) inside an `interface` calling abstract interface methods.",
                    "Evolve existing interfaces safely without breaking older implementations.",
                    "Build Project 4: Notification Service Architecture.",
                ),
                introduction = "In Kotlin interfaces, you don't force every implementation to rewrite `sendAll(list)` or retry wrappers! Implement shared convenience logic once as **default interface methods** built right on top of one abstract primitive.",
                theory = """
                    How interface default methods empower clean contracts:
                    - Implementers only write the minimal core primitive (`send(alert)`), getting `sendBatch(alerts)` and `sendWithTag(tag, alert)` for free!
                    - **Backward Evolution**: Adding a new method *with a default body* to a widely used `interface` preserves compatibility across all existing classes.
                    - Concrete implementers may still `override` the default method whenever they have a faster bulk path (e.g., batch HTTP endpoint!).
                """,
                definitions = listOf(
                    "Default Interface Implementation" to "A concrete function body inside an `interface` that subclasses inherit automatically unless overridden.",
                ),
                syntax = """
                    interface Notifier {
                        fun send(recipient: String, message: String): Boolean
                        fun sendAll(recipients: List<String>, message: String): Int =
                            recipients.count { send(it, message) }
                    }
                """,
                syntaxSymbols = listOf(
                    "fun sendAll(...) = ..." to "Default implementation calling the interface's abstract `send()` primitive.",
                ),
                codeTitle = "Practical Project 4: Notification Service Architecture",
                filePath = "src/main/kotlin/level08/NotificationServiceArchitecture.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 4 models `NotificationChannel` interface with default formatting/batch dispatch implemented by `EmailNotificationChannel`, `PushNotificationChannel`, and bulk-optimized `WebhookNotificationChannel`.",
                sourceCode = """
                    package level08

                    data class AlertEnvelope(val userId: String, val title: String, val message: String)

                    interface NotificationChannel {
                        val channelName: String
                        fun dispatchSingle(envelope: AlertEnvelope): Boolean

                        // Default behavior built cleanly atop `dispatchSingle`:
                        fun formatPreview(envelope: AlertEnvelope): String =
                            "[${'$'}channelName] -> ${'$'}{envelope.userId}: ${'$'}{envelope.title}"

                        fun dispatchBatch(envelopes: List<AlertEnvelope>): Int =
                            envelopes.count { dispatchSingle(it) }
                    }

                    class PushNotificationChannel : NotificationChannel {
                        override val channelName: String = "FCM_PUSH"
                        override fun dispatchSingle(envelope: AlertEnvelope): Boolean {
                            println("Sent Push: ${'$'}{formatPreview(envelope)}")
                            return envelope.title.isNotBlank()
                        }
                    }

                    class WebhookNotificationChannel(private val url: String) : NotificationChannel {
                        override val channelName: String = "WEBHOOK"
                        override fun dispatchSingle(envelope: AlertEnvelope): Boolean = url.startsWith("https://")

                        // Optimized bulk override replacing per-item default loop!
                        override fun dispatchBatch(envelopes: List<AlertEnvelope>): Int {
                            println("Bulk POST (${'$'}{envelopes.size} items) -> ${'$'}url")
                            return if (url.startsWith("https://")) envelopes.size else 0
                        }
                    }

                    fun main() {
                        val alerts = listOf(
                            AlertEnvelope("U-1", "Level 8 Unlocked", "Start OOP Design"),
                            AlertEnvelope("U-2", "Quiz Passed", "Score: 100%"),
                        )
                        val channels: List<NotificationChannel> = listOf(
                            PushNotificationChannel(),
                            WebhookNotificationChannel("https://hooks.codemaster.dev/events"),
                        )
                        channels.forEach { ch ->
                            println("${'$'}{ch.channelName} delivered=${'$'}{ch.dispatchBatch(alerts)}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "`NotificationChannel` defines `formatPreview` and `dispatchBatch` as default implementations atop `dispatchSingle`.",
                    "`PushNotificationChannel` implements only `channelName` and `dispatchSingle`, inheriting `dispatchBatch` automatically.",
                    "`WebhookNotificationChannel` overrides `dispatchBatch` to send a single bulk HTTP batch instead of N individual calls!",
                ),
                expectedOutput = """
                    Sent Push: [FCM_PUSH] -> U-1: Level 8 Unlocked
                    Sent Push: [FCM_PUSH] -> U-2: Quiz Passed
                    FCM_PUSH delivered=2
                    Bulk POST (2 items) -> https://hooks.codemaster.dev/events
                    WEBHOOK delivered=2
                """,
                androidExample = """
                    // Jetpack Compose / Coroutine Interfaces:
                    // `AcademyRepository` can provide convenience defaults like `suspend fun getActiveLessons() = ...` built on core `Flow`s!
                """,
                realWorldUseCase = "Notification pipelines, batch API uploaders, and SDK contracts needing both single and optimized bulk paths.",
                commonMistakes = listOf(
                    "Trying to override a default method inside `interface` with `private` or mutating non-existent backing state.",
                ),
                debuggingGuide = listOf(
                    "When a subclass overrides a default method and still wants the interface's default logic, invoke `super.dispatchBatch(...)`.",
                ),
                exerciseTitle = "Add Priority Filter Default Method",
                exercisePrompt = "Add `fun dispatchNonBlank(items: List<AlertEnvelope>): Int` as a default method on `NotificationChannel` filtering `it.message.isNotBlank()` before calling `dispatchBatch`.",
                exerciseStarterCode = """
                    // Add default method dispatchNonBlank to NotificationChannel
                """,
                exerciseHint = "Call `dispatchBatch(items.filter { it.message.isNotBlank() })`.",
                exerciseSolution = """
                    interface FilteredChannel : NotificationChannel {
                        fun dispatchNonBlank(items: List<AlertEnvelope>): Int =
                            dispatchBatch(items.filter { it.message.isNotBlank() })
                    }
                """,
                miniProject = "Project 4 (`NotificationChannel` -> `PushNotificationChannel` & `WebhookNotificationChannel`): Shows default interface compositions paired with optional bulk overrides.",
                summary = listOf(
                    "Default interface methods implement derived workflows atop minimal abstract primitives.",
                    "Implementations inherit defaults automatically or override them for batch optimization.",
                ),
                references = listOf("Kotlin Docs: Interfaces — Default Methods"),
                topics = listOf(
                    "Composable Interface Defaults" to "Deriving batch/helper methods from core primitives.",
                    "Safe Contract Evolution & Bulk Overrides" to "Specializing default loops when bulk transport exists.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Every concrete class implementing `NotificationChannel` MUST manually override `dispatchBatch()`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Because `dispatchBatch()` has a default implementation, overriding it is optional.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "When `WebhookNotificationChannel.dispatchBatch(alerts)` runs for 2 alerts, how many times is `WebhookNotificationChannel.dispatchSingle()` invoked?",
                        options = listOf("0 times — it overrides `dispatchBatch` with a bulk call", "2 times", "1 time", "Compile error"),
                        correctIndices = setOf(0),
                        explanation = "`WebhookNotificationChannel` overrides `dispatchBatch` cleanly to emit 1 bulk POST without looping `dispatchSingle`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How can an interface's default method stay stateless yet useful?",
                        options = listOf(
                            "By delegating to the interface's abstract methods and properties (`dispatchSingle`, `channelName`)",
                            "By declaring private `var` fields inside the interface",
                            "By creating constructors in the interface",
                            "By casting `this` to `Any`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Default methods orchestrate calls against the interface's abstract contract members.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What benefit do default methods offer when adding `dispatchBatch` to a v2 interface shipped to 20 classes?",
                        options = listOf(
                            "Existing classes continue compiling without immediate breaking changes",
                            "Automatically converts classes into `data class`",
                            "Removes `override` requirement",
                            "Bypasses ProGuard",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Providing a default body preserves source compatibility across existing implementers.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "On Android, which keyword inside a default method lets an overriding class fall back to the interface's version?",
                        options = listOf("`default.foo()`", "`super.foo()`", "`this.foo()`", "`base.foo()`"),
                        correctIndices = setOf(1),
                        explanation = "`super.methodName()` invokes the interface default implementation.",
                    ),
                ),
                previousLessonId = "kt-lesson-168",
                nextLessonId = "kt-lesson-170",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 13,
            title = "Interface Default Implementations",
            description = "Build composable default behaviors inside interfaces and implement the Notification Service Architecture.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-08-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-170",
                moduleId = modId,
                orderIndex = 14,
                title = "Interface Properties",
                shortDescription = "Declare abstract `val`/`var` properties and stateless computed `get()` properties on Kotlin interfaces without backing fields.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Declare abstract `val` and `var` properties inside Kotlin `interface`s.",
                    "Write computed default getters (`val summary: String get() = ...`) inside interfaces.",
                    "Explain why initializers (`val x = 10`) and backing `field` are prohibited in interfaces.",
                ),
                introduction = "Interfaces in Kotlin don't just declare methods—they declare **properties** too! The catch: because interfaces have no object memory state of their own, every interface property is either **abstract** or **computed on the fly**.",
                theory = """
                    Kotlin interface property rules:
                    1. `val tag: String` (abstract): Concrete classes MUST implement it (`override val tag = ...` or in constructor).
                    2. `var count: Int` (abstract): Concrete classes MUST supply both getter and setter (`override var count`).
                    3. `val displayLabel: String get() = "[${'$'}tag]"` (computed): Legal default property derived purely from other abstract members!
                    4. **Illegal**: `val limit: Int = 10` or referencing `field` inside an interface getter/setter (compile error: 'Property initializers are not allowed in interfaces').
                """,
                definitions = listOf(
                    "Stateless Interface Property" to "An abstract or computed `get()` property in an `interface` that stores zero backing fields.",
                ),
                syntax = """
                    interface Identifiable {
                        val id: String // Abstract
                        val shortId: String
                            get() = id.take(8) // Computed default!
                    }
                """,
                syntaxSymbols = listOf(
                    "val shortId: String get() =" to "Derived getter using `id`—no `= ...` initializer or backing `field`.",
                ),
                codeTitle = "Abstract & Computed Properties in Interfaces",
                filePath = "src/main/kotlin/level08/InterfaceProperties.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    interface Priceable {
                        val unitPriceCents: Long
                        val taxRatePercent: Int
                            get() = 18 // Stateless computed constant!

                        val taxCents: Long
                            get() = (unitPriceCents * taxRatePercent) / 100L

                        val totalPriceCents: Long
                            get() = unitPriceCents + taxCents
                    }

                    class CourseLicense(
                        val courseCode: String,
                        override val unitPriceCents: Long,
                    ) : Priceable

                    class TaxExemptGrant(
                        val program: String,
                        override val unitPriceCents: Long,
                    ) : Priceable {
                        override val taxRatePercent: Int get() = 0
                    }

                    fun main() {
                        val items: List<Priceable> = listOf(
                            CourseLicense("KT-PRO", 10_000L),
                            TaxExemptGrant("EDU-SCHOLAR", 10_000L),
                        )
                        items.forEach { p ->
                            println("Base=${'$'}{p.unitPriceCents}c, Tax=${'$'}{p.taxCents}c, Total=${'$'}{p.totalPriceCents}c")
                        }
                    }
                """,
                lineByLine = listOf(
                    "`Priceable` declares abstract `unitPriceCents` and computes `taxRatePercent`, `taxCents`, and `totalPriceCents` without any backing field.",
                    "`CourseLicense` only provides `unitPriceCents` in its constructor and inherits the default 18% calculation.",
                    "`TaxExemptGrant` overrides `taxRatePercent` cleanly to `0`, making `taxCents` automatically `0L`!",
                ),
                expectedOutput = """
                    Base=10000c, Tax=1800c, Total=11800c
                    Base=10000c, Tax=0c, Total=10000c
                """,
                androidExample = """
                    // Clean Domain Modeling:
                    // `Course` / `HasId` / `Searchable` interfaces declare `val id: String` + computed `val searchSlug: String get() = ...`!
                """,
                realWorldUseCase = "E-commerce pricing traits, `Identifiable` domain entities, and timestamped/auditable interfaces.",
                commonMistakes = listOf(
                    "Writing `val taxRate: Int = 18` directly in an interface instead of `val taxRate: Int get() = 18`.",
                ),
                debuggingGuide = listOf(
                    "If the compiler says 'Property initializers are not allowed in interfaces', replace `= value` with `get() = value` (or keep it abstract so classes store it).",
                ),
                exerciseTitle = "Add Computed Discount Helper to Interface",
                exercisePrompt = "Add `val isZeroTax: Boolean get() = taxRatePercent == 0` inside a `TaxInspectable : Priceable` interface or directly on an example interface.",
                exerciseStarterCode = """
                    interface TaxInspectable : Priceable {
                        // Add computed isZeroTax property
                    }
                """,
                exerciseHint = "Write `val isZeroTax: Boolean get() = taxRatePercent == 0`.",
                exerciseSolution = """
                    interface TaxInspectable : Priceable {
                        val isZeroTax: Boolean get() = taxRatePercent == 0
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Interfaces support abstract properties (`val`/`var`) and stateless computed getters (`get() = ...`).",
                    "Property initializers (`= ...`) and backing `field` are forbidden in interfaces.",
                ),
                references = listOf("Kotlin Docs: Interfaces — Properties in Interfaces"),
                topics = listOf(
                    "Abstract vs Computed Interface Properties" to "Replacing `= default` initializers with `get() = default`.",
                    "Zero Backing-Field Rules" to "Why interfaces cannot hold per-instance memory slots.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which property declaration FAILS to compile inside a Kotlin `interface`?",
                        options = listOf(
                            "`val id: String`",
                            "`var count: Int`",
                            "`val version: Int = 1`",
                            "`val version: Int get() = 1`",
                        ),
                        correctIndices = setOf(2),
                        explanation = "Interfaces forbid property initializers (`= 1`); use `get() = 1` or leave abstract.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A Kotlin `interface` property can use `field` inside its `get()` accessor.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Interfaces cannot have backing fields, so `field` does not exist inside an interface.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `TaxExemptGrant(\"EDU\", 5_000L).totalPriceCents` evaluate to?",
                        options = listOf("5000", "5900", "0", "Compile error"),
                        correctIndices = setOf(0),
                        explanation = "`TaxExemptGrant` overrides `taxRatePercent` to `0`, so `taxCents` is `0` and total is `5000`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How does `CourseLicense` satisfy `override val unitPriceCents: Long` cleanly?",
                        options = listOf(
                            "Directly inside its primary constructor parameter list (`override val unitPriceCents: Long`)",
                            "Only with `lateinit`",
                            "Only with `by lazy`",
                            "It doesn't need to override it",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Constructor `override val` is concise and stores the value directly on the implementing class.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `interface Foo { var name: String }` work even though interfaces cannot hold state?",
                        options = listOf(
                            "It requires implementing classes (which DO have backing state) to supply both a getter and a setter for `name`",
                            "Interfaces create hidden static fields",
                            "Only `data class` can implement it",
                            "`var` in interfaces turns into `val`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Abstract interface properties define getter/setter contracts fulfilled by the concrete class.",
                    ),
                ),
                previousLessonId = "kt-lesson-169",
                nextLessonId = "kt-lesson-171",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 14,
            title = "Interface Properties",
            description = "Use abstract and computed properties inside interfaces without backing field errors.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-08-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-171",
                moduleId = modId,
                orderIndex = 15,
                title = "Multiple Interface Implementation",
                shortDescription = "Compose orthogonal capabilities (`Auditable`, `Retryable`, `Cacheable`, `Exportable`) on classes without multiple-inheritance state ambiguity.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Implement multiple focused interfaces on a single class cleanly.",
                    "Explain why Kotlin permits multiple interfaces while forbidding multiple concrete superclasses (the Diamond Problem).",
                    "Design orthogonal capability mixins cleanly.",
                ),
                introduction = "Java/Kotlin prohibit inheriting from two classes (`class C : ClassA(), ClassB()` is illegal) because two superclasses create constructor & state ambiguity. With stateless interfaces, a class can adopt as many orthogonal capabilities as needed!",
                theory = """
                    Multiple interface implementation advantages:
                    - Models capabilities independently (`class ApiInvoice : Identifiable, CsvExportable, Auditable`).
                    - An **interface can also inherit multiple other interfaces**: `interface RichEntity : Identifiable, Auditable`.
                    - Because interfaces carry no constructors or backing fields, there is zero diamond-state ambiguity!
                """,
                definitions = listOf(
                    "Capability Mixin (via Interface)" to "An orthogonal, focused interface adding reusable computed/default behavior alongside a core class.",
                    "Diamond Problem" to "Ambiguity in multiple class inheritance when two base classes carry separate state/constructors for the same ancestor.",
                ),
                syntax = """
                    interface Exportable { fun toCsvRow(): String }
                    interface Cacheable { val cacheKey: String }

                    class ReportRecord(val id: String, val score: Int) : Exportable, Cacheable {
                        override val cacheKey: String get() = "report:${'$'}id"
                        override fun toCsvRow(): String = "${'$'}id,${'$'}score"
                    }
                """,
                syntaxSymbols = listOf(
                    ": Exportable, Cacheable" to "Comma-separated interface list implemented by `ReportRecord`.",
                ),
                codeTitle = "Composing Orthogonal Capabilities Across Domain Models",
                filePath = "src/main/kotlin/level08/MultipleInterfaces.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    interface KeyedEntity { val entityId: String }
                    interface JsonSerializable { fun toJson(): String }
                    interface Timestamped {
                        val createdEpochSec: Long
                        fun isNewerThan(epochSec: Long): Boolean = createdEpochSec > epochSec
                    }

                    // Interface inheriting multiple interfaces:
                    interface SyncableRecord : KeyedEntity, JsonSerializable, Timestamped

                    class CourseNote(
                        override val entityId: String,
                        val content: String,
                        override val createdEpochSec: Long,
                    ) : SyncableRecord {
                        override fun toJson(): String = "{\"id\":\"${'$'}entityId\",\"content\":\"${'$'}content\"}"
                    }

                    fun exportSyncBatch(items: List<SyncableRecord>): List<String> = items.map { it.toJson() }

                    fun main() {
                        val note = CourseNote("NOTE-12", "Interfaces enable clean composition", 1700000500L)
                        println("Newer? ${'$'}{note.isNewerThan(1700000000L)}")
                        println(exportSyncBatch(listOf(note)))
                    }
                """,
                lineByLine = listOf(
                    "`KeyedEntity`, `JsonSerializable`, and `Timestamped` are small, orthogonal contracts.",
                    "`SyncableRecord` combines all three via interface inheritance without forcing constructor coupling.",
                    "`CourseNote` implements `SyncableRecord`, inheriting `isNewerThan` cleanly and satisfying `exportSyncBatch`.",
                ),
                expectedOutput = """
                    Newer? true
                    [{"id":"NOTE-12","content":"Interfaces enable clean composition"}]
                """,
                androidExample = """
                    // Android Compose / Kotlin Multiplatform:
                    // `Parcelable` + `Comparable<T>` + `Identifiable` combined cleanly on domain/UI items!
                """,
                realWorldUseCase = "Sync engines, export pipelines, searchable/sortable collections, and domain capability mixins.",
                commonMistakes = listOf(
                    "Trying to inherit two concrete or abstract *classes* (`class C : ClassA(), ClassB()`).",
                ),
                debuggingGuide = listOf(
                    "Whenever a class wants two distinct parent behaviors, turn at least one (or both!) into focused interfaces.",
                ),
                exerciseTitle = "Combine Two Capability Interfaces",
                exercisePrompt = "Define `class Badge(val label: String) : KeyedEntity, JsonSerializable` returning `label` as `entityId` and formatted JSON.",
                exerciseStarterCode = """
                    // Implement Badge : KeyedEntity, JsonSerializable
                """,
                exerciseHint = "Implement `override val entityId get() = label` and `override fun toJson()`.",
                exerciseSolution = """
                    class Badge(val label: String) : KeyedEntity, JsonSerializable {
                        override val entityId: String get() = label
                        override fun toJson(): String = "{\"badge\":\"${'$'}label\"}"
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "A class (or interface) can extend multiple interfaces cleanly without constructor/state diamond ambiguity.",
                    "Only single inheritance is allowed for concrete/abstract classes.",
                ),
                references = listOf("Kotlin Docs: Interfaces — Inheritance & Multiple Implementation"),
                topics = listOf(
                    "Orthogonal Interface Composition" to "Mixing independent capabilities cleanly on one type.",
                    "Why Classes Stay Single-Inheritance" to "Eliminating multi-state diamond problems.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How many `class`es vs `interface`s can a Kotlin class inherit from directly?",
                        options = listOf(
                            "Multiple classes and 1 interface",
                            "At most 1 class, and any number of interfaces",
                            "Multiple classes if both are `abstract`",
                            "Only 1 interface total",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin supports single class inheritance and unlimited interface implementation.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: One `interface` can inherit from multiple other `interface`s (`interface C : A, B`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Just like `SyncableRecord : KeyedEntity, JsonSerializable, Timestamped`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `note.isNewerThan(1700000000L)` evaluate to for `createdEpochSec = 1700000500L`?",
                        options = listOf("true", "false", "1700000500", "Compile error"),
                        correctIndices = setOf(0),
                        explanation = "`1700000500L > 1700000000L` is `true`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why don't multiple interfaces trigger the classic state Diamond Problem?",
                        options = listOf(
                            "Interfaces carry no constructors and no backing fields in memory",
                            "Interfaces merge constructors randomly",
                            "Kotlin deletes duplicate properties silently",
                            "JVM forbids interfaces",
                        ),
                        correctIndices = setOf(0),
                        explanation = "With no backing fields or super constructors, multiple interface contracts merge cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What fails in `class SmartService : BaseLogger(), BaseNetworkClient()`?",
                        options = listOf(
                            "A class cannot extend two classes—make one or both an `interface`",
                            "Missing `override`",
                            "Parentheses cannot be used on classes",
                            "Names too long",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Kotlin allows extending at most one superclass.",
                    ),
                ),
                previousLessonId = "kt-lesson-170",
                nextLessonId = "kt-lesson-172",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 15,
            title = "Multiple Interface Implementation",
            description = "Compose multiple orthogonal interfaces cleanly while avoiding class-state ambiguity.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module16(): CourseModule {
        val modId = "kt-level-08-module-16"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-172",
                moduleId = modId,
                orderIndex = 16,
                title = "Interface Conflict Resolution",
                shortDescription = "Resolve method and property name collisions across two interfaces explicitly using `super<InterfaceName>`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Identify when Kotlin forces explicit disambiguation between two inherited interfaces.",
                    "Resolve method conflicts cleanly via `super<A>.method()` and `super<B>.method()`.",
                    "Resolve abstract/default signature mismatches across combined interfaces.",
                ),
                introduction = "What happens if `interface Clickable` defines `fun render() = println(\"Clickable\")` AND `interface Focusable` ALSO defines `fun render() = println(\"Focusable\")`, and a button implements both? Kotlin refuses to guess—forcing you to resolve the clash explicitly!",
                theory = """
                    Conflict resolution rules in Kotlin:
                    - Even if only ONE interface provides a default body and the OTHER declares the same signature `abstract`, Kotlin STILL requires the implementing class to override `render()` explicitly!
                    - Inside your explicit `override`, call either or both default implementations using qualified **`super<InterfaceName>.member()`** syntax!
                    - The exact same `super<InterfaceName>.prop` syntax works when resolving colliding default interface properties!
                """,
                definitions = listOf(
                    "`super<InterfaceName>`" to "Qualified super call targeting a specific super-interface's default method or property implementation.",
                ),
                syntax = """
                    interface A { fun ping() = println("Ping A") }
                    interface B { fun ping() = println("Ping B") }
                    class Dual : A, B {
                        override fun ping() {
                            super<A>.ping()
                            super<B>.ping()
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "super<A>.ping()" to "Invokes interface `A`'s default `ping()` specifically without ambiguity.",
                ),
                codeTitle = "Disambiguating Colliding Interfaces with super<Type>",
                filePath = "src/main/kotlin/level08/InterfaceConflictResolution.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    interface ConsolePrintable {
                        fun formatHeader(): String = "[CONSOLE]"
                        fun summary(): String
                    }

                    interface AuditExportable {
                        fun formatHeader(): String = "[AUDIT]"
                        fun summary(): String = "Standard audit entry"
                    }

                    class ComplianceButton(val action: String) : ConsolePrintable, AuditExportable {
                        // Required override even though summary() was abstract in one and default in the other!
                        override fun summary(): String = "${'$'}{super<AuditExportable>.summary()}: ${'$'}action"

                        override fun formatHeader(): String =
                            "${'$'}{super<ConsolePrintable>.formatHeader()}+${'$'}{super<AuditExportable>.formatHeader()}"
                    }

                    fun main() {
                        val btn = ComplianceButton("ApproveTransfer")
                        println("${'$'}{btn.formatHeader()} ${'$'}{btn.summary()}")
                    }
                """,
                lineByLine = listOf(
                    "Both `ConsolePrintable` and `AuditExportable` define `formatHeader()`, triggering a mandatory override in `ComplianceButton`.",
                    "`ComplianceButton` also must override `summary()`, even though only `AuditExportable` gave it a default body.",
                    "`super<ConsolePrintable>.formatHeader()` and `super<AuditExportable>.summary()` selectively invoke exact parent defaults cleanly.",
                ),
                expectedOutput = """
                    [CONSOLE]+[AUDIT] Standard audit entry: ApproveTransfer
                """,
                androidExample = """
                    // When combining custom domain traits with Jetpack/Lifecycle interfaces that share `onReset()` or `describe()`,
                    // `super<TraitA>.onReset()` resolves collisions explicitly in 1 line!
                """,
                realWorldUseCase = "Combining multiple feature mixins or third-party SDK interfaces whose method names overlap.",
                commonMistakes = listOf(
                    "Trying to call bare `super.formatHeader()` when two supertypes define `formatHeader()` (compiler error: many supertypes available).",
                    "Assuming an abstract method in Interface A automatically takes Interface B's default body without an explicit `override`.",
                ),
                debuggingGuide = listOf(
                    "Whenever the compiler reports `Class must override 'foo' because it inherits multiple implementations`, add `override fun foo()` and delegate explicitly with `super<DesiredInterface>.foo()`.",
                ),
                exerciseTitle = "Resolve Dual Export Collision",
                exercisePrompt = "Combine `interface CsvOut { fun tag() = \"CSV\" }` and `interface JsonOut { fun tag() = \"JSON\" }` in `class DualExporter : CsvOut, JsonOut` returning `\"CSV|JSON\"` via `super<...>`.",
                exerciseStarterCode = """
                    interface CsvOut { fun tag() = "CSV" }
                    interface JsonOut { fun tag() = "JSON" }
                    // Implement DualExporter combining both via super<...>
                """,
                exerciseHint = "Return `\"${'$'}{super<CsvOut>.tag()}|${'$'}{super<JsonOut>.tag()}\"`.",
                exerciseSolution = """
                    interface CsvOut { fun tag() = "CSV" }
                    interface JsonOut { fun tag() = "JSON" }
                    class DualExporter : CsvOut, JsonOut {
                        override fun tag(): String = "${'$'}{super<CsvOut>.tag()}|${'$'}{super<JsonOut>.tag()}"
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin requires explicit overrides whenever two supertypes declare the same member—even if one is abstract.",
                    "Use `super<InterfaceName>.member()` to invoke a specific super-interface implementation cleanly.",
                ),
                references = listOf("Kotlin Docs: Interfaces — Resolving Overriding Conflicts"),
                topics = listOf(
                    "Mandatory Disambiguation Rules" to "Why overlapping signatures always require explicit overrides.",
                    "`super<Type>` Syntax" to "Selective delegation to one or more colliding super-interfaces.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if a class implements Interface A (`fun run() = Unit`) and Interface B (`fun run()` abstract) without overriding `run()`?",
                        options = listOf(
                            "Uses Interface A's default silently",
                            "Compile error: class must explicitly override `run()` to resolve multiple inherited declarations",
                            "Throws runtime ambiguity error",
                            "Deletes `run()` from B",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin requires explicit override resolution even when only one super-interface has a default body.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which syntax calls specifically Interface B's default `save()` implementation?",
                        options = listOf("`B.super.save()`", "`super<B>.save()`", "`super.B.save()`", "`(this as B).save()`"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin uses angle-bracket syntax `super<InterfaceName>.method()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Inside `Dual`, an explicit `override` can invoke BOTH `super<A>.ping()` and `super<B>.ping()` sequentially.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! You can choose A, choose B, combine both, or supply entirely new logic.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `ComplianceButton(\"Delete\").formatHeader()` return?",
                        options = listOf("[CONSOLE]", "[AUDIT]", "[CONSOLE]+[AUDIT]", "Compile error"),
                        correctIndices = setOf(2),
                        explanation = "Concatenates both qualified super calls with `+`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What error occurs if `ComplianceButton` writes `override fun formatHeader() = super.formatHeader()`?",
                        options = listOf(
                            "Many supertypes available, so please specify the one you mean in angle brackets (`super<...>`)",
                            "`formatHeader` returns `String`",
                            "Missing `final`",
                            "Interfaces cannot return strings",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Bare `super` is ambiguous when multiple supertypes define `formatHeader()`.",
                    ),
                ),
                previousLessonId = "kt-lesson-171",
                nextLessonId = "kt-lesson-173",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 16,
            title = "Interface Conflict Resolution",
            description = "Resolve colliding super-interface contracts cleanly using super<InterfaceName>.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
