package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level8ContentPart3 {

    fun buildModules17To23(): List<CourseModule> = listOf(
        module17(),
        module18(),
        module19(),
        module20(),
        module21(),
        module22(),
        module23(),
    )

    private fun module17(): CourseModule {
        val modId = "kt-level-08-module-17"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-173",
                moduleId = modId,
                orderIndex = 17,
                title = "Interface Delegation",
                shortDescription = "Wrap, decorate, and extend existing implementations with zero forwarding boilerplate, and build Project 8: Extensible Authentication Provider.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Design Decorator wrappers using interface delegation cleanly.",
                    "Layer logging, rate-limiting, or caching transparently around core providers.",
                    "Build Project 8: Extensible Authentication Provider (`AuthProvider`, `TokenAuthProvider`, `AuditedAuthProvider`).",
                ),
                introduction = "When a repository or authenticator already works great and you want to wrap it with telemetry or caching, inheritance locks you to a single concrete class—whereas **Interface Delegation** wraps *any* `AuthProvider` implementation cleanly!",
                theory = """
                    Why Interface Delegation shines for Decorators & Extensible Providers:
                    - Accepts ANY implementation via constructor parameter (`private val delegate: AuthProvider`).
                    - Adds cross-cutting concerns (`rate-limiting`, `audit logs`, `caching`, `metrics`) cleanly outside the core provider.
                    - Multiple decorators compose dynamically at runtime (`RateLimitedAuth(AuditedAuth(OAuthProvider()))`)—something static inheritance can never do cleanly!
                """,
                definitions = listOf(
                    "Decorator via Interface Delegation" to "Wrapping an interface implementation inside another class implementing the exact same interface to add behavior cleanly.",
                ),
                syntax = """
                    class AuditedAuthProvider(
                        private val inner: AuthProvider,
                    ) : AuthProvider by inner {
                        override fun authenticate(user: String, secret: String): AuthOutcome {
                            println("Audit: attempting login for ${'$'}user via ${'$'}{inner.providerName}")
                            return inner.authenticate(user, secret)
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    ": AuthProvider by inner" to "Auto-generates forwarding methods for every un-overridden member of `AuthProvider`.",
                ),
                codeTitle = "Practical Project 8: Extensible Authentication Provider",
                filePath = "src/main/kotlin/level08/ExtensibleAuthProvider.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 8 layers `PasswordAuthProvider` -> `AuditedAuthProvider` -> `RateLimitedAuthProvider` dynamically via Kotlin `by` interface delegation.",
                sourceCode = """
                    package level08

                    sealed interface AuthOutcome {
                        data class Authenticated(val userId: String, val provider: String) : AuthOutcome
                        data class Denied(val reason: String) : AuthOutcome
                    }

                    interface AuthProvider {
                        val providerName: String
                        fun supportsMfa(): Boolean
                        fun authenticate(username: String, credential: String): AuthOutcome
                    }

                    class PasswordAuthProvider(private val validPass: String) : AuthProvider {
                        override val providerName: String = "LOCAL_PASSWORD"
                        override fun supportsMfa(): Boolean = false
                        override fun authenticate(username: String, credential: String): AuthOutcome =
                            if (username.isNotBlank() && credential == validPass) {
                                AuthOutcome.Authenticated(username.trim(), providerName)
                            } else AuthOutcome.Denied("Invalid credentials")
                    }

                    class RateLimitedAuthProvider(
                        private val delegate: AuthProvider,
                        private val maxFailures: Int = 2,
                    ) : AuthProvider by delegate {
                        private val failuresByUser = mutableMapOf<String, Int>()

                        override fun authenticate(username: String, credential: String): AuthOutcome {
                            val fails = failuresByUser[username] ?: 0
                            if (fails >= maxFailures) return AuthOutcome.Denied("Account temporarily locked")
                            val result = delegate.authenticate(username, credential)
                            if (result is AuthOutcome.Denied) failuresByUser[username] = fails + 1
                            else failuresByUser.remove(username)
                            return result
                        }
                    }

                    class AuditedAuthProvider(
                        private val delegate: AuthProvider,
                        val auditLog: MutableList<String> = mutableListOf(),
                    ) : AuthProvider by delegate {
                        override fun authenticate(username: String, credential: String): AuthOutcome {
                            val res = delegate.authenticate(username, credential)
                            auditLog += "${'$'}{delegate.providerName} | user=${'$'}username -> ${'$'}res"
                            return res
                        }
                    }

                    fun main() {
                        val provider = AuditedAuthProvider(
                            RateLimitedAuthProvider(PasswordAuthProvider("kotlin-2026"), maxFailures = 2)
                        )
                        println(provider.authenticate("kiran", "wrong"))
                        println(provider.authenticate("kiran", "wrong"))
                        println(provider.authenticate("kiran", "kotlin-2026")) // Locked on 3rd try!
                        println("Supports MFA? ${'$'}{provider.supportsMfa()} | Audit count=${'$'}{provider.auditLog.size}")
                    }
                """,
                lineByLine = listOf(
                    "`RateLimitedAuthProvider` uses `: AuthProvider by delegate`, automatically forwarding `providerName` and `supportsMfa()` without manual boilerplate.",
                    "`AuditedAuthProvider` wraps `RateLimitedAuthProvider` dynamically, recording every attempt regardless of the underlying provider!",
                    "Composing decorators works with `PasswordAuthProvider`, `OAuthProvider`, or test fakes identically.",
                ),
                expectedOutput = """
                    Denied(reason=Invalid credentials)
                    Denied(reason=Invalid credentials)
                    Denied(reason=Account temporarily locked)
                    Supports MFA? false | Audit count=3
                """,
                androidExample = """
                    // Real-World Android OkHttp / Repository Decorator Pattern:
                    // Wrap `NetworkRepository` with `CachedRepository(inner)` and `TelemetryRepository(inner)` cleanly using `: AcademyRepository by inner`!
                """,
                realWorldUseCase = "Authentication pipelines, OkHttp/repository caching decorators, rate limiters, and telemetry wrappers.",
                commonMistakes = listOf(
                    "Writing subclass combinations like `AuditedRateLimitedPasswordAuthProvider` via inheritance—leading to combinatorial class explosion!",
                ),
                debuggingGuide = listOf(
                    "When chaining decorators, remember execution flows outer -> inner on request, and inner -> outer on return (`Audited` wraps `RateLimited` wraps `Password`).",
                ),
                exerciseTitle = "Add MFA-Capable Biometric Provider Wrapper",
                exercisePrompt = "Create `class BiometricAuthProvider(private val enrolledUser: String) : AuthProvider` and wrap it in `AuditedAuthProvider` cleanly.",
                exerciseStarterCode = """
                    // Implement BiometricAuthProvider : AuthProvider supporting MFA
                """,
                exerciseHint = "Set `supportsMfa() = true` and verify `username == enrolledUser && credential == \"BIO_TOKEN\"`.",
                exerciseSolution = """
                    class BiometricAuthProvider(private val enrolledUser: String) : AuthProvider {
                        override val providerName: String = "BIOMETRIC"
                        override fun supportsMfa(): Boolean = true
                        override fun authenticate(username: String, credential: String): AuthOutcome =
                            if (username == enrolledUser && credential == "BIO_TOKEN") {
                                AuthOutcome.Authenticated(username, providerName)
                            } else AuthOutcome.Denied("Biometric mismatch")
                    }
                """,
                miniProject = "Project 8 (`AuthProvider` -> `PasswordAuthProvider` -> `RateLimitedAuthProvider` -> `AuditedAuthProvider`): Stackable interface decorators built with `by` delegation.",
                summary = listOf(
                    "Interface delegation turns the Decorator pattern into concise, zero-boilerplate Kotlin.",
                    "Compose orthogonal concerns (`RateLimited`, `Audited`, `Cached`) dynamically at runtime.",
                ),
                references = listOf("Kotlin Docs: Implementation by Delegation"),
                topics = listOf(
                    "Stackable Decorators" to "Composing cross-cutting features (`RateLimit` + `Audit`) dynamically.",
                    "Zero-Boilerplate Forwarding" to "Auto-forwarding un-overridden contract members via `by`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In `class AuditedAuthProvider(private val delegate: AuthProvider) : AuthProvider by delegate`, which methods must you write manually?",
                        options = listOf(
                            "Every method of `AuthProvider`",
                            "ONLY the members whose behavior you want to override/intercept (`authenticate`)",
                            "Only properties, never functions",
                            "Only `toString()`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Kotlin automatically generates forwarding stubs for all non-overridden `AuthProvider` members.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "On the 3rd attempt in `main()`, why does `authenticate(\"kiran\", \"kotlin-2026\")` still return `Denied`?",
                        options = listOf(
                            "Wrong password",
                            "2 prior failures reached `maxFailures = 2`, so `RateLimitedAuthProvider` locks the account",
                            "`AuditedAuthProvider` blocks 3 calls",
                            "`PasswordAuthProvider` crashed",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Rate limiting intercepts the call before `delegate.authenticate` runs when `fails >= maxFailures`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `RateLimitedAuthProvider` can wrap `PasswordAuthProvider`, `OAuthProvider`, or a test `FakeAuthProvider` without changing a single line of `RateLimitedAuthProvider`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! It depends purely on the `AuthProvider` interface.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does interface delegation scale better than subclassing `PasswordAuthProvider` to add rate limiting?",
                        options = listOf(
                            "Subclassing binds rate-limiting strictly to passwords; delegation applies it universally to any `AuthProvider`",
                            "Inheritance disables `MutableMap`",
                            "Delegation runs faster than arithmetic",
                            "Kotlin forbids subclassing `AuthProvider`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Composition + interface delegation decouples orthogonal behaviors cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which design pattern does `AuditedAuthProvider(RateLimitedAuthProvider(PasswordAuthProvider(...)))` implement?",
                        options = listOf("Singleton", "Decorator", "Prototype", "Template Method"),
                        correctIndices = setOf(1),
                        explanation = "Wrapping an interface object inside another implementation of the same interface is the Decorator pattern.",
                    ),
                ),
                previousLessonId = "kt-lesson-172",
                nextLessonId = "kt-lesson-174",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 17,
            title = "Interface Delegation",
            description = "Build stackable Decorators with by delegation and implement the Extensible Authentication Provider.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module18(): CourseModule {
        val modId = "kt-level-08-module-18"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-174",
                moduleId = modId,
                orderIndex = 18,
                title = "Class Delegation using by",
                shortDescription = "Understand `class Wrapper(inner: T) : T by inner` compiler mechanics, including the crucial `this`-forwarding self-call rule.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Delegate multiple interfaces in one class (`class Service(a: Logger, b: Cache) : Logger by a, Cache by b`).",
                    "Understand the critical `this` limitation of `by` delegation when `inner` calls its own methods.",
                    "Know when `by` delegation prevents fragile base-class bugs cleanly.",
                ),
                introduction = "Kotlin's `by` class delegation looks almost too clean—just watch out for **one subtle semantic detail**: when `inner` calls `this.otherMethod()` internally, it calls `inner`'s implementation, NOT the wrapper's override!",
                theory = """
                    Important mechanics of `class Wrapper(val inner: Foo) : Foo by inner`:
                    1. **Multi-Interface Composition**: You can delegate multiple roles simultaneously (`: AuthService by auth, Analytics by metrics`)!
                    2. **Delegate Parameter Scoping**: An overridden property in `Wrapper` is NOT visible inside `inner` because `inner` runs with its own `this`!
                    3. **Self-Invocation Rule (Why this is a FEATURE!)**: If `inner.addAll()` calls `inner.add()`, it invokes `inner.add()`—NOT `Wrapper.add()`! That solves Effective Java's classic `InstrumentedHashSet` double-counting bug automatically!
                """,
                definitions = listOf(
                    "Self-Invocation Isolation" to "Fact that calls made internally by a delegate object (`this.foo()`) stay on the delegate and do NOT dispatch back to the outer wrapper's override.",
                ),
                syntax = """
                    class CombinedEngine(
                        private val reader: DataReader,
                        private val writer: DataWriter,
                    ) : DataReader by reader, DataWriter by writer
                """,
                syntaxSymbols = listOf(
                    ": DataReader by reader, DataWriter by writer" to "Composes two independent components into one facade class with zero glue code.",
                ),
                codeTitle = "Multi-Interface Delegation & Self-Invocation Safety",
                filePath = "src/main/kotlin/level08/ClassDelegationMechanics.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    interface Greeter {
                        val prefix: String
                        fun greet(name: String): String
                    }

                    class StandardGreeter : Greeter {
                        override val prefix: String = "Hello"
                        override fun greet(name: String): String = "${'$'}prefix, ${'$'}name!"
                    }

                    class FormalGreeterWrapper(private val inner: Greeter) : Greeter by inner {
                        // Note: overriding `prefix` here changes `wrapper.prefix`,
                        // NOT `inner.prefix` inside `inner.greet(name)`!
                        override val prefix: String = "Greetings"
                    }

                    // Composing multiple orthogonal delegates cleanly:
                    interface Searchable { fun search(q: String): List<String> }
                    interface BookmarkStore { fun saveId(id: String) }

                    class SimpleSearch(private val items: List<String>) : Searchable {
                        override fun search(q: String) = items.filter { it.contains(q, ignoreCase = true) }
                    }

                    class SimpleBookmarks : BookmarkStore {
                        private val saved = linkedSetOf<String>()
                        override fun saveId(id: String) { saved += id }
                        fun all(): Set<String> = saved
                    }

                    class AcademyFacade(
                        searcher: Searchable,
                        private val bookmarks: SimpleBookmarks,
                    ) : Searchable by searcher, BookmarkStore by bookmarks

                    fun main() {
                        val g = FormalGreeterWrapper(StandardGreeter())
                        println("Wrapper prefix=${'$'}{g.prefix} | greet=${'$'}{g.greet("Aria")}")

                        val bookmarks = SimpleBookmarks()
                        val facade = AcademyFacade(SimpleSearch(listOf("Kotlin OOP", "Delegation", "Generics")), bookmarks)
                        facade.saveId("kt-lesson-174")
                        println("Matches=${'$'}{facade.search("Delegation")} | Saved=${'$'}{bookmarks.all()}")
                    }
                """,
                lineByLine = listOf(
                    "`FormalGreeterWrapper` overrides `prefix`, yet `g.greet(\"Aria\")` forwards directly to `inner.greet(\"Aria\")`, which reads `StandardGreeter`'s own `prefix` (`Hello`)!",
                    "`AcademyFacade` combines `Searchable` and `BookmarkStore` delegates in a 3-line class header.",
                    "Any caller using `facade` sees both `search()` and `saveId()` directly as first-class methods.",
                ),
                expectedOutput = """
                    Wrapper prefix=Greetings | greet=Hello, Aria!
                    Matches=[Delegation] | Saved=[kt-lesson-174]
                """,
                androidExample = """
                    // Android Compose / ViewModel Facade Pattern:
                    // `class HomeFeatureViewModel(auth: AuthController by ..., filter: FilterState by ...) : ViewModel(), AuthController by auth`!
                """,
                realWorldUseCase = "Feature facades combining multiple sub-stores, safe decorator counters, and Kotlin Multiplatform bridges.",
                commonMistakes = listOf(
                    "Expecting `override val prefix = \"Greetings\"` inside `FormalGreeterWrapper` to alter how `StandardGreeter.greet()` formats its string!",
                ),
                debuggingGuide = listOf(
                    "If a delegate method must obey an overridden helper/property, override that outer method in the wrapper too—never assume `inner` sees wrapper overrides.",
                ),
                exerciseTitle = "Build a Counting MutableSet Wrapper",
                exercisePrompt = "Wrap `MutableSet<String>` using `class CountingSet(private val inner: MutableSet<String> = hashSetOf()) : MutableSet<String> by inner` tracking `var addedCount = 0` on both `add` and `addAll` cleanly.",
                exerciseStarterCode = """
                    class CountingSet(private val inner: MutableSet<String> = hashSetOf()) : MutableSet<String> by inner {
                        var addedCount = 0
                            private set
                        // Override add and addAll
                    }
                """,
                exerciseHint = "Increment `addedCount` by `1` in `add` and by `elements.size` in `addAll` (no double counting because `inner.addAll` never loops back to `CountingSet.add`!).",
                exerciseSolution = """
                    class CountingSet(private val inner: MutableSet<String> = hashSetOf()) : MutableSet<String> by inner {
                        var addedCount = 0
                            private set
                        override fun add(element: String): Boolean {
                            addedCount++
                            return inner.add(element)
                        }
                        override fun addAll(elements: Collection<String>): Boolean {
                            addedCount += elements.size
                            return inner.addAll(elements)
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "A single class can delegate multiple interfaces via `: A by a, B by b`.",
                    "Self-calls inside `inner` stay on `inner`, eliminating Fragile Base Class double-counting bugs.",
                ),
                references = listOf("Kotlin Docs: Delegation", "Effective Kotlin: Prefer Composition over Inheritance"),
                topics = listOf(
                    "Multi-Interface Delegation" to "Composing clean facades from specialized delegates.",
                    "Self-Invocation Semantics" to "Why `inner`'s internal `this` stays isolated from wrapper overrides.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `FormalGreeterWrapper(StandardGreeter())`, what does `g.greet(\"Aria\")` return?",
                        options = listOf("\"Greetings, Aria!\"", "\"Hello, Aria!\"", "Compile error", "\"null, Aria!\""),
                        correctIndices = setOf(1),
                        explanation = "`greet` delegates to `inner.greet`, where `inner.prefix` is still `\"Hello\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `CountingSet : MutableSet<String> by inner`, calling `inner.addAll(listOf(\"a\", \"b\"))` invokes `CountingSet.add()` twice, doubling `addedCount`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Unlike subclassing `HashSet`, `inner.addAll` calls `inner.add`, never `CountingSet.add`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Can Kotlin's class `by` delegation delegate to a concrete *class* instead of an `interface`?",
                        options = listOf(
                            "Yes, any open class",
                            "No — class delegation (`: Contract by delegate`) works ONLY with `interface`s",
                            "Only `abstract class`",
                            "Only `data class`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Implementation-by-delegation supports interfaces only (`interface` contracts).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `AcademyFacade : Searchable by searcher, BookmarkStore by bookmarks` preferred over deep inheritance?",
                        options = listOf(
                            "Composes orthogonal features cleanly with swappable dependencies and no diamond hierarchy",
                            "Skips constructors",
                            "Generates SQL automatically",
                            "Makes everything `open`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Facade composition keeps sub-components small, independent, and easy to swap.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What happens if `class Wrapper(a: ContractA, b: ContractA) : ContractA by a, ContractA by b` delegates the SAME interface twice?",
                        options = listOf(
                            "Compile error: supertype `ContractA` appears twice",
                            "Merges automatically",
                            "Calls both in order",
                            "Uses `b` only",
                        ),
                        correctIndices = setOf(0),
                        explanation = "A class cannot implement/delegate the exact same interface twice.",
                    ),
                ),
                previousLessonId = "kt-lesson-173",
                nextLessonId = "kt-lesson-175",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 18,
            title = "Class Delegation using by",
            description = "Master multi-interface by delegation, facades, and self-invocation isolation rules.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module19(): CourseModule {
        val modId = "kt-level-08-module-19"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-175",
                moduleId = modId,
                orderIndex = 19,
                title = "Composition vs Inheritance",
                shortDescription = "Apply a rigorous decision framework comparing composition, delegation, and inheritance—solving classic subclass traps cleanly.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Demonstrate the classic `InstrumentedHashSet` inheritance failure vs the Composition fix.",
                    "Apply clear architectural heuristics for choosing Composition vs Inheritance.",
                    "Refactor rigid multi-tier inheritance hierarchies into flat composable modules.",
                ),
                introduction = "'Favor composition over inheritance' isn't an abstract slogan—it's a practical engineering defense against exploding class counts, leaked parent internals, and broken assumptions when dependencies evolve.",
                theory = """
                    Compare Composition vs Inheritance directly:
                    - **Inheritance (`class B : A()`)**
                      - Tightly bound at compile time (cannot change parent at runtime!).
                      - Inherits *all* public & protected methods of `A`, even methods `B` shouldn't expose (like `Stack` inheriting `Vector.insertAt()` in legacy Java!).
                      - Vulnerable to base-class self-use changes (e.g., `HashSet.addAll()` calling `add()` internally!).
                    - **Composition (`class B(private val a: ContractA)`)**
                      - Loose coupling behind an interface; swap implementations (`FakeA`, `CachedA`) anytime!
                      - Exposes ONLY the exact API methods `B` chooses to offer.
                    - **When Inheritance Wins**: True behavioral **`is-a`** specialization with sealed closed variants (`sealed class UiState`) or tight framework Template Methods (`BaseMediaPlayer`).
                """,
                definitions = listOf(
                    "API Leakage" to "Unintentionally exposing irrelevant superclass methods to callers when subclassing solely for implementation reuse.",
                ),
                syntax = """
                    // Instead of `class StringStack : ArrayList<String>()` (which leaks get(index)/removeAt!):
                    class SafeStack<T> {
                        private val storage = mutableListOf<T>()
                        fun push(item: T) { storage += item }
                        fun pop(): T? = storage.removeLastOrNull()
                    }
                """,
                syntaxSymbols = listOf(
                    "private val storage" to "Encapsulates list internals so callers can ONLY `push`/`pop`, never `removeAt(0)`!",
                ),
                codeTitle = "Fixing the Classic CountingHashSet & Stack Inheritance Bugs",
                filePath = "src/main/kotlin/level08/CompositionVsInheritance.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // 1. Classic Inheritance Bug Demonstration:
                    open class BrokenCountingSet<E> : HashSet<E>() {
                        var addAttempts = 0
                            private set

                        override fun add(element: E): Boolean {
                            addAttempts++
                            return super.add(element)
                        }

                        override fun addAll(elements: Collection<E>): Boolean {
                            addAttempts += elements.size
                            // HashSet.addAll() internally calls this.add() for each item -> DOUBLE COUNTS!
                            return super.addAll(elements)
                        }
                    }

                    // 2. Composition + Delegation Fix:
                    class SafeCountingSet<E>(
                        private val inner: MutableSet<E> = hashSetOf(),
                    ) : MutableSet<E> by inner {
                        var addAttempts = 0
                            private set

                        override fun add(element: E): Boolean {
                            addAttempts++
                            return inner.add(element)
                        }

                        override fun addAll(elements: Collection<E>): Boolean {
                            addAttempts += elements.size
                            return inner.addAll(elements) // Calls inner.add(), NEVER double counts!
                        }
                    }

                    fun main() {
                        val broken = BrokenCountingSet<String>()
                        broken.addAll(listOf("A", "B", "C"))

                        val safe = SafeCountingSet<String>()
                        safe.addAll(listOf("A", "B", "C"))

                        println("Broken addAttempts (expected 3) = ${'$'}{broken.addAttempts}")
                        println("Safe addAttempts (expected 3)   = ${'$'}{safe.addAttempts}")
                    }
                """,
                lineByLine = listOf(
                    "`BrokenCountingSet` inherits `HashSet`, assuming `addAll` doesn't call `add`—wrong! Adding 3 items increments `addAttempts` to **6**!",
                    "`SafeCountingSet` composes `inner: MutableSet<E>` via `by inner`; `inner.addAll(...)` executes entirely on `inner`, keeping `addAttempts` exact at **3**!",
                    "`SafeCountingSet` also accepts *any* `MutableSet` (`linkedSetOf()`, `TreeSet()`) via constructor injection.",
                ),
                expectedOutput = """
                    Broken addAttempts (expected 3) = 6
                    Safe addAttempts (expected 3)   = 3
                """,
                androidExample = """
                    // Android Compose UI Pattern:
                    // Compose builds UIs exclusively through **Composition** (passing `content: @Composable () -> Unit`, `Modifier`, and small state objects)—zero deep `BaseScreenActivity` inheritance trees!
                """,
                realWorldUseCase = "Jetpack Compose UI composition, wrapper/decorator collections, and modular Android ViewModels.",
                commonMistakes = listOf(
                    "Inheriting from `ArrayList` or `HashMap` to create domain lists (`class CartItems : ArrayList<Item>()`)—leaking `clear()`, `removeAt()`, etc.",
                ),
                debuggingGuide = listOf(
                    "Ask before extending: 'Does Class B want ALL public methods of A AND remain valid under every base change?' If not, wrap A privately with Composition!",
                ),
                exerciseTitle = "Fix Leaking Stack Inheritance",
                exercisePrompt = "Rewrite `class BrokenStack : ArrayList<String>()` using private composition so ONLY `push`, `pop`, `peek`, and `size` are exposed.",
                exerciseStarterCode = """
                    // Replace ArrayList inheritance with private MutableList composition
                """,
                exerciseHint = "Keep `private val data = mutableListOf<String>()` and expose `push`, `pop`, `peek`, `val size`.",
                exerciseSolution = """
                    class CleanStack {
                        private val data = mutableListOf<String>()
                        val size: Int get() = data.size
                        fun push(v: String) { data += v }
                        fun pop(): String? = data.removeLastOrNull()
                        fun peek(): String? = data.lastOrNull()
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Composition protects you from Fragile Base Class internals (`BrokenCountingSet`) and unwanted API leakage (`Stack : ArrayList`).",
                    "Reserve inheritance strictly for true behavioral `is-a` hierarchies you own and document.",
                ),
                references = listOf("Effective Java Item 18 / Effective Kotlin Item 36"),
                topics = listOf(
                    "The `CountingSet` Double-Count Proof" to "Why subclassing external concrete classes breaks silently.",
                    "Preventing API Surface Leakage" to "Wrapping `MutableList` privately instead of inheriting it.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `BrokenCountingSet<String>().apply { addAll(listOf(\"A\", \"B\", \"C\")) }.addAttempts` print?",
                        options = listOf("3", "6", "0", "9"),
                        correctIndices = setOf(1),
                        explanation = "`addAll` adds `3`, then `HashSet.addAll` calls overridden `add()` 3 times -> `6`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why is `class UserStack : ArrayList<User>()` considered bad OOP design?",
                        options = listOf(
                            "It leaks arbitrary list operations like `removeAt(0)` and `clear()` that violate LIFO stack encapsulation",
                            "`ArrayList` is `final` in Kotlin",
                            "`ArrayList` doesn't support `User`",
                            "Composition is slower",
                        ),
                        correctIndices = setOf(0),
                        explanation = "A stack IS NOT a general indexed array list; wrap `MutableList` privately instead.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: With composition (`SafeCountingSet`), you can swap `hashSetOf()` for `linkedSetOf()` or `TreeSet()` at runtime without changing `SafeCountingSet`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Constructor-injecting the `MutableSet<E>` collaborator makes the backing structure swappable.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In Jetpack Compose, how are reusable UI components extended (adding badges, loading overlays, custom actions)?",
                        options = listOf(
                            "Subclassing `Button` 5 levels deep",
                            "Composition: wrapping composable slots (`@Composable () -> Unit`) and `Modifier` chains",
                            "Multiple class inheritance",
                            "Reflection",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Jetpack Compose embraces pure UI composition instead of View inheritance.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When DOES inheritance beat composition cleanly?",
                        options = listOf(
                            "When modeling closed `sealed` domain states or genuine `is-a` hierarchies you control end-to-end",
                            "Whenever you want to reuse one helper function quickly",
                            "Every time a class uses `HashMap`",
                            "To avoid constructors",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Controlled `sealed` ADTs and explicit `is-a` frameworks benefit genuinely from inheritance.",
                    ),
                ),
                previousLessonId = "kt-lesson-174",
                nextLessonId = "kt-lesson-176",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 19,
            title = "Composition vs Inheritance",
            description = "Compare composition and inheritance rigorously and solve classic subclass double-count & API leak traps.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module20(): CourseModule {
        val modId = "kt-level-08-module-20"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-176",
                moduleId = modId,
                orderIndex = 20,
                title = "Association and Aggregation",
                shortDescription = "Design clean object collaborations across independent entities, and build Project 7: E-commerce Product & Payment Models.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Model catalog Associations (`Product` -> `Category`) and Order Aggregations cleanly.",
                    "Snapshot immutable pricing on order checkout so future catalog edits never rewrite historical receipts!",
                    "Build Project 7: E-commerce Product and Payment Models.",
                ),
                introduction = "In e-commerce, if a `Product`'s price drops next month, should an `Order` placed *yesterday* suddenly show today's lower price? Never! Understanding Association vs Composition snapshots prevents catastrophic billing bugs.",
                theory = """
                    E-commerce domain modeling boundaries:
                    - **`StoreCatalog` aggregates `CatalogProduct`s**: Deleting a promotion bundle or category doesn't necessarily destroy independent products.
                    - **`Order` associates with `Customer`**, yet **snapshots `OrderLineSnapshot(sku, title, unitPriceAtPurchaseCents, qty)`** via Composition at checkout time!
                    - **`Order` associates with `PaymentTransaction`** (`interface PaymentMethod`) cleanly without hardcoding card numbers inside `Order`.
                """,
                definitions = listOf(
                    "Historical Snapshot Composition" to "Copying volatile attributes (like product price at checkout) into owned immutable line-item snapshots inside an `Order`.",
                ),
                syntax = """
                    data class CatalogProduct(val sku: String, val name: String, var currentPriceCents: Long)
                    data class PurchasedLine(val sku: String, val nameSnapshot: String, val paidUnitCents: Long, val qty: Int)
                """,
                syntaxSymbols = listOf(
                    "paidUnitCents: Long" to "Frozen price snapshot insulating past orders from future catalog changes.",
                ),
                codeTitle = "Practical Project 7: E-commerce Product and Payment Models",
                filePath = "src/main/kotlin/level08/EcommerceProductPaymentModels.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`). Project 7 combines `CatalogCategory`, `CatalogProduct` (associated with category), `StoreInventory` (aggregation), `OrderSnapshot` (composition of purchased lines), and `CheckoutPaymentMethod` polymorphism.",
                sourceCode = """
                    package level08

                    data class CatalogCategory(val id: String, val title: String)

                    class CatalogProduct(
                        val sku: String,
                        val title: String,
                        val category: CatalogCategory, // Association
                        var priceCents: Long,
                    )

                    sealed interface CheckoutPaymentMethod {
                        val methodLabel: String
                        fun payLabel(totalCents: Long): String
                    }

                    data class WalletPay(val walletId: String) : CheckoutPaymentMethod {
                        override val methodLabel: String = "DigitalWallet"
                        override fun payLabel(totalCents: Long) = "Paid ${'$'}totalCents c via Wallet(${'$'}walletId)"
                    }

                    data class CardPay(val lastFour: String) : CheckoutPaymentMethod {
                        override val methodLabel: String = "Card"
                        override fun payLabel(totalCents: Long) = "Paid ${'$'}totalCents c via Card(****${'$'}lastFour)"
                    }

                    data class OrderLineSnapshot(
                        val sku: String,
                        val titleAtPurchase: String,
                        val unitPriceAtPurchaseCents: Long,
                        val quantity: Int,
                    ) {
                        val subtotalCents: Long get() = unitPriceAtPurchaseCents * quantity
                    }

                    class StoreOrder(
                        val orderId: String,
                        val paymentMethod: CheckoutPaymentMethod,
                        productsWithQty: List<Pair<CatalogProduct, Int>>,
                    ) {
                        // Composition: Order owns frozen snapshots, insulated from later CatalogProduct price edits!
                        val lines: List<OrderLineSnapshot> = productsWithQty.map { (product, qty) ->
                            require(qty > 0)
                            OrderLineSnapshot(product.sku, product.title, product.priceCents, qty)
                        }

                        val totalCents: Long get() = lines.sumOf { it.subtotalCents }
                        fun receipt(): String = "${'$'}orderId (${'$'}{lines.size} lines): ${'$'}{paymentMethod.payLabel(totalCents)}"
                    }

                    fun main() {
                        val books = CatalogCategory("CAT-BK", "Engineering Books")
                        val kotlinBook = CatalogProduct("SKU-1", "Kotlin Architecture", books, priceCents = 4500L)
                        val order = StoreOrder("ORD-501", CardPay("4242"), listOf(kotlinBook to 2))

                        // Catalog updates price next week:
                        kotlinBook.priceCents = 2900L
                        println("Order receipt (frozen at 4500c each): ${'$'}{order.receipt()}")
                        println("Live catalog price now: ${'$'}{kotlinBook.priceCents}c")
                    }
                """,
                lineByLine = listOf(
                    "`CatalogProduct` holds an association to `CatalogCategory` without owning the category's lifetime.",
                    "`StoreOrder` takes `List<Pair<CatalogProduct, Int>>` and snapshots each item's title and price into owned `OrderLineSnapshot`s.",
                    "Even after `kotlinBook.priceCents` drops to `2900L`, `order.totalCents` remains immutable at `9000L`!",
                ),
                expectedOutput = """
                    Order receipt (frozen at 4500c each): ORD-501 (1 lines): Paid 9000 c via Card(****4242)
                    Live catalog price now: 2900c
                """,
                androidExample = """
                    // Room Database E-Commerce Pattern:
                    // `OrderLineEntity` stores `unitPriceCents` as a column copy rather than reading `ProductEntity.price` via JOIN for past receipts!
                """,
                realWorldUseCase = "Online stores, invoicing platforms, ticket booking receipts, and financial ledgers.",
                commonMistakes = listOf(
                    "Linking `OrderLine` directly to live `CatalogProduct` by reference only—causing past order totals to mutate whenever prices change!",
                ),
                debuggingGuide = listOf(
                    "Audit historical models: anytime an entity represents a point-in-time record (Order, Invoice, Transcript), snapshot mutable reference fields at creation time.",
                ),
                exerciseTitle = "Aggregate Storefront Catalog",
                exercisePrompt = "Create `class Storefront(private val catalog: MutableList<CatalogProduct>)` with `fun productsInCategory(catId: String)` returning matching titles.",
                exerciseStarterCode = """
                    // Implement Storefront aggregating CatalogProduct items
                """,
                exerciseHint = "Filter `catalog.filter { it.category.id == catId }.map { it.title }`.",
                exerciseSolution = """
                    class Storefront(private val catalog: MutableList<CatalogProduct>) {
                        fun productsInCategory(catId: String): List<String> =
                            catalog.filter { it.category.id == catId }.map { it.title }
                    }
                """,
                miniProject = "Project 7 (`CatalogCategory` + `CatalogProduct` + `CheckoutPaymentMethod` + `OrderLineSnapshot` + `StoreOrder`): Combines catalog association with frozen order composition snapshots.",
                summary = listOf(
                    "Use Association for independent peer links (`Product` -> `Category`).",
                    "Use Composition snapshots (`OrderLineSnapshot`) whenever point-in-time records must not change with future catalog edits.",
                ),
                references = listOf("Domain Modeling: Snapshots, Associations & Aggregates"),
                topics = listOf(
                    "Association vs Point-in-Time Snapshots" to "Protecting past orders from live catalog price edits.",
                    "E-Commerce Payment Polymorphism" to "Pairing `sealed interface CheckoutPaymentMethod` with orders.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "After `kotlinBook.priceCents = 2900L` runs, what does `order.totalCents` equal?",
                        options = listOf("5800", "9000", "4500", "2900"),
                        correctIndices = setOf(1),
                        explanation = "`OrderLineSnapshot` captured `4500L` at checkout (`4500 * 2 = 9000L`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why shouldn't `StoreOrder` hold mutable references to `CatalogProduct` directly for pricing?",
                        options = listOf(
                            "Future catalog price changes or deletions would corrupt historical order totals and receipts",
                            "Kotlin forbids lists of objects",
                            "`CatalogProduct` isn't a `data class`",
                            "Makes receipts unreadable",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Financial and transactional records require immutable point-in-time snapshots.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `CatalogProduct.category` is an Association because deleting one product does not delete the `CatalogCategory` shared by 50 other products.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Categories exist independently of individual products.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does `CheckoutPaymentMethod` benefit `StoreOrder`?",
                        options = listOf(
                            "Polymorphically formats/executes payment logic for Wallet, Card, or future methods without bloating `StoreOrder`",
                            "Converts `Long` to `Double`",
                            "Stores SQL queries",
                            "Prevents `copy()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Polishing payment behavior behind `CheckoutPaymentMethod` keeps `StoreOrder` focused strictly on order lines.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What prevents passing `0` or `-2` quantity into `StoreOrder`?",
                        options = listOf(
                            "Kotlin's `require(qty > 0)` invariant guard during line snapshot mapping",
                            "`Pair` forbids negative ints",
                            "`data class` throws automatically",
                            "Nothing checks it",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`require(qty > 0)` validates every quantity before completing construction.",
                    ),
                ),
                previousLessonId = "kt-lesson-175",
                nextLessonId = "kt-lesson-177",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 20,
            title = "Association and Aggregation",
            description = "Design clean domain associations and build the E-commerce Product & Payment Models.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module21(): CourseModule {
        val modId = "kt-level-08-module-21"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-177",
                moduleId = modId,
                orderIndex = 21,
                title = "Dependency Relationships",
                shortDescription = "Compare hard-coded instantiation, constructor injection, method injection, and factory dependencies for testable OOP systems.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Identify hidden internal `new` / concrete constructor dependencies that block testing.",
                    "Compare Constructor Dependency Injection vs Method-Parameter Injection.",
                    "Provide sensible default factories (`clock: () -> Long = System::currentTimeMillis`) cleanly in Kotlin.",
                ),
                introduction = "Look at `LocalAcademyRepository(clockProvider = { System.currentTimeMillis() })` in CodeMaster Academy itself! Passing `clockProvider` as a dependency lets tests freeze time deterministically (`clockProvider = { 5000L }`) without touching production clocks.",
                theory = """
                    Three levels of Dependency coupling:
                    1. **Hard-coded Internal Dependency (Anti-pattern)**: `class OrderService { private val api = StripeGateway("live_key") }` -> Impossible to test offline without hitting real servers!
                    2. **Constructor Injection (Best for class collaborators)**: `class OrderService(private val gateway: PaymentGateway, private val clock: () -> Long = System::currentTimeMillis)`. Explicit dependencies, swappable in 1 line in tests!
                    3. **Method-Parameter Dependency**: `fun export(formatter: CsvFormatter)` -> Great when a collaborator is needed for only one operation, not the object's lifetime.
                """,
                definitions = listOf(
                    "Constructor Injection" to "Supplying an object's required dependencies cleanly through its primary constructor parameters rather than instantiating them inside the class.",
                ),
                syntax = """
                    class CertificateIssuer(
                        private val idGen: () -> String,
                        private val clockMs: () -> Long = { System.currentTimeMillis() },
                    )
                """,
                syntaxSymbols = listOf(
                    "clockMs: () -> Long = ..." to "Injected dependency with a convenient production default overridable in unit tests.",
                ),
                codeTitle = "Refactoring Hidden Dependencies into Testable Constructor/Method Injection",
                filePath = "src/main/kotlin/level08/DependencyRelationships.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    interface ReceiptFormatter {
                        fun format(orderId: String, timestampMs: Long): String
                    }

                    object CompactFormatter : ReceiptFormatter {
                        override fun format(orderId: String, timestampMs: Long) = "[#${'$'}orderId @ ${'$'}timestampMs]"
                    }

                    // Testable Constructor + Default Dependency + Method Dependency:
                    class ReceiptService(
                        private val clockMs: () -> Long = { System.currentTimeMillis() }, // Constructor DI
                    ) {
                        fun createReceipt(orderId: String, formatter: ReceiptFormatter = CompactFormatter): String { // Method DI
                            return formatter.format(orderId, clockMs())
                        }
                    }

                    fun main() {
                        // Deterministic unit-test call with frozen time:
                        val testService = ReceiptService(clockMs = { 1_700_000_000_000L })
                        println(testService.createReceipt("ORD-88"))
                    }
                """,
                lineByLine = listOf(
                    "`ReceiptService` injects `clockMs` via constructor with a production default lambda.",
                    "`createReceipt` accepts `formatter: ReceiptFormatter` strictly as a method dependency—only that single method needs formatting.",
                    "`main()` freezes `clockMs = { 1_700_000_000_000L }`, yielding 100% deterministic output in unit tests.",
                ),
                expectedOutput = """
                    [#ORD-88 @ 1700000000000]
                """,
                androidExample = """
                    // CodeMaster Academy's own pattern:
                    // `LocalAcademyRepository(clockProvider = { 5000L })` and `AcademyViewModel(repository: AcademyRepository)`!
                """,
                realWorldUseCase = "Deterministic time/UUID testing, ViewModels, UseCases, and clean multi-module DI graphs.",
                commonMistakes = listOf(
                    "Calling `System.currentTimeMillis()` or `UUID.randomUUID()` inline inside business methods instead of injecting them—making unit tests flaky!",
                ),
                debuggingGuide = listOf(
                    "If a class is hard to instantiate inside a fast JUnit test without Robolectric or network access, extract its hidden dependencies into constructor parameters.",
                ),
                exerciseTitle = "Inject Time Provider Cleanly",
                exercisePrompt = "Refactor `class TokenExpirer { fun isExpired(expMs: Long) = System.currentTimeMillis() > expMs }` to accept `private val nowMs: () -> Long = System::currentTimeMillis`.",
                exerciseStarterCode = """
                    class TokenExpirer {
                        fun isExpired(expMs: Long): Boolean = System.currentTimeMillis() > expMs
                    }
                """,
                exerciseHint = "Pass `private val nowMs: () -> Long = System::currentTimeMillis` in the constructor.",
                exerciseSolution = """
                    class TokenExpirer(private val nowMs: () -> Long = System::currentTimeMillis) {
                        fun isExpired(expMs: Long): Boolean = nowMs() > expMs
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Never hide external I/O, clocks, or random generators inside classes—inject them cleanly via constructors or method parameters.",
                    "Default Kotlin parameters let production callers omit defaults while tests plug in deterministic fakes effortlessly.",
                ),
                references = listOf("Android Guide: Manual Dependency Injection"),
                topics = listOf(
                    "Constructor vs Method Injection" to "Choosing lifetime collaborators vs per-call helpers.",
                    "Deterministic Testing via Injected Clocks" to "Eliminating flaky time/random dependencies.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why shouldn't `OrderProcessor` instantiate `StripeNetworkClient()` directly inside `private val client = StripeNetworkClient()`?",
                        options = listOf(
                            "Hard-coding concrete I/O dependencies makes offline unit testing impossible without network calls",
                            "Kotlin forbids private properties",
                            "Constructors cannot call functions",
                            "Slows CPU loops",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Injecting a `PaymentGateway` interface through the constructor decouples tests cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "With `val exp = TokenExpirer { 2000L }`, what does `exp.isExpired(1500L)` return?",
                        options = listOf("true", "false", "2000", "Compile error"),
                        correctIndices = setOf(0),
                        explanation = "`nowMs()` returns `2000L`, and `2000L > 1500L` is `true`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: When a dependency (`formatter`) is only used inside one export function, passing it as a method parameter creates looser coupling than storing it as a class field.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Method injection keeps class state minimal when lifetime sharing isn't required.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How do Kotlin default parameters improve manual dependency injection?",
                        options = listOf(
                            "Production code can omit common defaults while tests explicitly supply fakes cleanly",
                            "They eliminate interfaces",
                            "They bypass type checking",
                            "They convert constructors into singletons",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Default parameters (`clockMs = { ... }`) give convenience without sacrificing testability.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In CodeMaster Academy, which constructor pattern allows `AcademyViewModel` to run both with Room and with `LocalAcademyRepository`?",
                        options = listOf(
                            "Global singleton `object` access",
                            "Constructor injection accepting `repository: AcademyRepository`",
                            "Inheritance from `RoomAcademyRepository`",
                            "`lateinit var` in `MainActivity`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`AcademyViewModel(private val repository: AcademyRepository)` depends strictly on the repository interface.",
                    ),
                ),
                previousLessonId = "kt-lesson-176",
                nextLessonId = "kt-lesson-178",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 21,
            title = "Dependency Relationships",
            description = "Design clean constructor and method dependencies for deterministic, decoupled testing.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module22(): CourseModule {
        val modId = "kt-level-08-module-22"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-178",
                moduleId = modId,
                orderIndex = 22,
                title = "Sealed Hierarchies",
                shortDescription = "Choose accurately between closed `sealed` algebraic hierarchies and `open` extensible hierarchies based on rate of change.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Compare adding new *operations* cleanly (where `sealed` + `when` shines) vs adding new *data variants* cleanly (where `open`/`interface` polymorphism shines).",
                    "Combine `sealed interface` hierarchies cleanly for nested UI/domain state machines.",
                    "Know when sealed prevents unauthorized external subclassing cleanly.",
                ),
                introduction = "When should you pick a **`sealed` hierarchy + exhaustive `when`** versus an **open `interface` + runtime polymorphic `override`**? There's a timeless software engineering trade-off known as the **Expression Problem**!",
                theory = """
                    Choosing `sealed` vs open `interface` polymorphism:
                    - **Choose `sealed` hierarchy + `when`** when the **set of subtypes is fixed/known** (`UiState`: `Loading`, `Success`, `Error`), and you frequently add **new operations** (`renderBanner`, `toAnalyticsEvent`, `retryAction`) across screens without editing domain models!
                    - **Choose open `interface` + polymorphic methods** when **external teams/plugins add NEW subtypes** frequently (`PaymentGateway`, `LogExporter`) while the operations (`charge()`, `export()`) remain stable!
                """,
                definitions = listOf(
                    "Closed Algebraic Hierarchy" to "A `sealed` hierarchy whose variant set is closed at compile time, enabling safe exhaustive pattern matching.",
                    "Open Polymorphic Hierarchy" to "An `interface` / `abstract class` hierarchy allowing unlimited external subtypes without modifying existing callers.",
                ),
                syntax = """
                    // Closed UI states -> Sealed:
                    sealed interface SyncUiState {
                        data object Idle : SyncUiState
                        data class Syncing(val percent: Int) : SyncUiState
                        data class Failed(val error: String) : SyncUiState
                    }
                """,
                syntaxSymbols = listOf(
                    "sealed interface SyncUiState" to "Ideal when subtypes stay closed and UI screens branch exhaustively.",
                ),
                codeTitle = "Modeling Nested Closed Domain Pipelines with Sealed Hierarchies",
                filePath = "src/main/kotlin/level08/SealedHierarchiesComparison.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // Closed set of domain failures:
                    sealed interface DomainError {
                        data class NetworkTimeout(val host: String) : DomainError
                        data class ValidationFailed(val field: String, val detail: String) : DomainError
                        data object Unauthorized : DomainError
                    }

                    // Adding multiple independent operations cleanly without touching DomainError subclasses!
                    fun DomainError.userMessage(): String = when (this) {
                        is DomainError.NetworkTimeout -> "Could not reach ${'$'}host. Check connection."
                        is DomainError.ValidationFailed -> "Fix ${'$'}field: ${'$'}detail"
                        DomainError.Unauthorized -> "Please sign in again."
                    }

                    fun DomainError.isRetryable(): Boolean = when (this) {
                        is DomainError.NetworkTimeout -> true
                        is DomainError.ValidationFailed, DomainError.Unauthorized -> false
                    }

                    fun main() {
                        val errors = listOf(
                            DomainError.NetworkTimeout("api.codemaster.dev"),
                            DomainError.ValidationFailed("email", "missing @"),
                            DomainError.Unauthorized,
                        )
                        errors.forEach { err ->
                            println("${'$'}{err.userMessage()} | retryable=${'$'}{err.isRetryable()}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "`DomainError` captures a known finite set of application failure categories.",
                    "`userMessage()` (UI layer concern) and `isRetryable()` (retry-policy concern) live cleanly as independent exhaustive `when` functions!",
                    "Adding a 4th error type tomorrow guarantees compile errors in BOTH `userMessage()` and `isRetryable()` until handled.",
                ),
                expectedOutput = """
                    Could not reach api.codemaster.dev. Check connection. | retryable=true
                    Fix email: missing @ | retryable=false
                    Please sign in again. | retryable=false
                """,
                androidExample = """
                    // Android MVI / Clean Architecture:
                    // Domain returns `sealed interface Result` -> Presentation maps `Result` exhaustively to Compose snackbars/dialogs without coupling domain classes to Android strings!
                """,
                realWorldUseCase = "Error modeling, AST expressions, navigation commands, and MVI/Redux state machines.",
                commonMistakes = listOf(
                    "Making a plugin system `sealed` (blocking external feature modules from registering plugins!)—OR making UI states an open `interface` (losing compiler exhaustiveness!).",
                ),
                debuggingGuide = listOf(
                    "Ask: 'Do external modules add new subtypes, or do screens add new `when` handlers?' External subtypes -> `interface`; new `when` handlers -> `sealed`.",
                ),
                exerciseTitle = "Add HTTP 404 Sealed Error Variant",
                exercisePrompt = "Extend a sealed `FetchState` (`Loading`, `Loaded(val data: String)`, `NotFound(val path: String)`) with an exhaustive `describe(s: FetchState): String` function.",
                exerciseStarterCode = """
                    sealed interface FetchState {
                        data object Loading : FetchState
                        // Add Loaded and NotFound
                    }
                """,
                exerciseHint = "Define `data class Loaded` and `data class NotFound` implementing `FetchState`.",
                exerciseSolution = """
                    sealed interface FetchState {
                        data object Loading : FetchState
                        data class Loaded(val data: String) : FetchState
                        data class NotFound(val path: String) : FetchState
                    }
                    fun describe(s: FetchState): String = when (s) {
                        FetchState.Loading -> "Loading"
                        is FetchState.Loaded -> "Data: ${'$'}{s.data}"
                        is FetchState.NotFound -> "Missing: ${'$'}{s.path}"
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use `sealed` hierarchies for closed variant sets needing exhaustive compile-time `when` matching.",
                    "Use open `interface` polymorphism for extensible plugin/module architectures.",
                ),
                references = listOf("Kotlin Docs: Sealed Classes", "The Expression Problem in Kotlin"),
                topics = listOf(
                    "Sealed vs Open Extension Trade-Offs" to "Adding new operations vs adding new subtypes across modules.",
                    "Clean Layer Separation via Exhaustive `when`" to "Mapping domain errors cleanly in presentation code.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "You are building a payment plugin SDK where 3rd-party Gradle modules register new providers. Should the plugin contract be `sealed` or an open `interface`?",
                        options = listOf(
                            "`sealed interface`",
                            "Regular open `interface`, because external modules cannot implement a `sealed` type",
                            "`enum class`",
                            "`data class`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Sealed hierarchies prohibit implementations outside the defining module/package.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Keeping UI text logic (`userMessage()`) in an extension `when` outside `DomainError` keeps domain models cleanly decoupled from UI formatting.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Each layer writes its own exhaustive `when` mapper without polluting the domain class.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `DomainError.ValidationFailed(\"email\", \"bad\").isRetryable()` return?",
                        options = listOf("true", "false", "null", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`ValidationFailed` matches the `false` branch because retrying invalid input without user edits won't help.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `sealed interface DomainError` great when multiple modules read errors across different screens?",
                        options = listOf(
                            "Adding a new error case flags every exhaustive `when` across the codebase at compile time",
                            "It auto-translates errors",
                            "It bypasses serialization",
                            "It allows inheriting multiple classes",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Exhaustiveness eliminates forgotten error cases.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Can a `sealed` hierarchy combine `data object`, `data class`, and regular `class` subclasses?",
                        options = listOf("Yes", "No, all subclasses must be `data class`", "Only `object`s", "Only inside `enum`"),
                        correctIndices = setOf(0),
                        explanation = "A sealed type can mix `data object`, `data class`, `class`, or even nested `sealed` sub-hierarchies cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-177",
                nextLessonId = "kt-lesson-179",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 22,
            title = "Sealed Hierarchies",
            description = "Choose accurately between closed sealed algebraic hierarchies and open polymorphic interfaces.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module23(): CourseModule {
        val modId = "kt-level-08-module-23"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-179",
                moduleId = modId,
                orderIndex = 23,
                title = "SOLID Principles Applied to Kotlin",
                shortDescription = "Understand all five SOLID principles as practical Kotlin design guardrails before diving deep into each principle individually.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Define S, O, L, I, D accurately without architectural buzzword bloat.",
                    "Spot real Kotlin symptoms of violating SOLID (God ViewModels, brittle `when` switches, fat interfaces).",
                    "See how Modules 24–28 apply each SOLID principle in concrete Kotlin code.",
                ),
                introduction = "SOLID isn't academic trivia—every messy Android codebase with 2,000-line ViewModels, fragile `if-else` cascades, or untestable classes violates one or more of Robert Martin's five SOLID principles!",
                theory = """
                    Quick Engineering Map of **SOLID** in Kotlin:
                    - **S — Single Responsibility Principle**: A class should have one primary reason to change (don't mix SQL persistence + HTTP parsing + tax math in one class).
                    - **O — Open/Closed Principle**: Open for extension (plug in new strategies/plugins), closed for modifying stable core coordinators.
                    - **L — Liskov Substitution Principle**: Subtypes must honor parent behavioral promises—never surprise callers with `UnsupportedOperationException`!
                    - **I — Interface Segregation Principle**: Prefer small focused capability interfaces over 12-method 'God interfaces'.
                    - **D — Dependency Inversion Principle**: High-level business policy defines interfaces; low-level Room/Retrofit details implement them.
                """,
                definitions = listOf(
                    "SOLID" to "Acronym for Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, and Dependency Inversion.",
                ),
                syntax = """
                    // Idiomatic Kotlin SOLID at a glance:
                    interface TaxRule { fun taxFor(cents: Long): Long } // O + D + I
                    class InvoiceGenerator(private val taxRule: TaxRule) // S + D
                """,
                syntaxSymbols = listOf(
                    "InvoiceGenerator(taxRule)" to "Separates invoice orchestration (S) behind a small inverted abstraction (I, O, D).",
                ),
                codeTitle = "Spotting Non-SOLID Coupling vs Clean Kotlin Separation",
                filePath = "src/main/kotlin/level08/SolidOverview.kt",
                projectSetupNotes = "Standalone Kotlin file (`package level08`).",
                sourceCode = """
                    package level08

                    // Small segregated contracts (ISP & DIP):
                    interface LessonStorage { fun loadCompletedCount(): Int }
                    interface ProgressBadgeRule { fun badgeFor(completed: Int): String }

                    class StandardBadgeRule : ProgressBadgeRule {
                        override fun badgeFor(completed: Int): String = when {
                            completed >= 100 -> "Master"
                            completed >= 25 -> "Builder"
                            else -> "Starter"
                        }
                    }

                    class InMemoryLessonStorage(private val count: Int) : LessonStorage {
                        override fun loadCompletedCount(): Int = count
                    }

                    // Single-responsibility coordinator depending strictly on abstractions:
                    class LearnerSummaryUseCase(
                        private val storage: LessonStorage,
                        private val badgeRule: ProgressBadgeRule,
                    ) {
                        fun summary(): String {
                            val done = storage.loadCompletedCount()
                            return "Completed=${'$'}done | Tier=${'$'}{badgeRule.badgeFor(done)}"
                        }
                    }

                    fun main() {
                        val useCase = LearnerSummaryUseCase(InMemoryLessonStorage(130), StandardBadgeRule())
                        println(useCase.summary())
                    }
                """,
                lineByLine = listOf(
                    "`LessonStorage` (storage concern) and `ProgressBadgeRule` (business rule) stay cleanly separated (SRP + ISP).",
                    "`LearnerSummaryUseCase` depends strictly on interfaces rather than SQLite/Room directly (DIP).",
                    "New badge tiers or storage engines plug in with zero changes to `LearnerSummaryUseCase` (OCP).",
                ),
                expectedOutput = """
                    Completed=130 | Tier=Master
                """,
                androidExample = """
                    // Look at Android's official architecture guide:
                    // UI -> ViewModel (SRP: UI state) -> UseCase / Repository interface (DIP) -> Room/Network implementations!
                """,
                realWorldUseCase = "Modular Android Clean Architecture, maintainable multi-team codebases, and fast unit testing.",
                commonMistakes = listOf(
                    "Over-engineering simple 20-line scripts into 12 tiny interfaces unnecessarily—apply SOLID pragmatically where change or testing boundaries exist!",
                ),
                debuggingGuide = listOf(
                    "Next 5 modules (M24–M28) examine each SOLID letter deeply with concrete refactoring recipes and pitfalls.",
                ),
                exerciseTitle = "Identify Which SOLID Principle Fixes Each Symptom",
                exercisePrompt = "Write a custom `StrictBadgeRule : ProgressBadgeRule` returning `\"Gold\"` for `>= 50` and plug it into `LearnerSummaryUseCase` without editing `LearnerSummaryUseCase`.",
                exerciseStarterCode = """
                    // Implement StrictBadgeRule : ProgressBadgeRule
                """,
                exerciseHint = "Implement `badgeFor(completed)` returning `\"Gold\"` if `>= 50` else `\"Silver\"`.",
                exerciseSolution = """
                    class StrictBadgeRule : ProgressBadgeRule {
                        override fun badgeFor(completed: Int): String = if (completed >= 50) "Gold" else "Silver"
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "SOLID principles keep Kotlin systems modular, extensible, and effortlessly testable.",
                    "Apply SOLID pragmatically—separating responsibilities and inverting volatile I/O boundaries.",
                ),
                references = listOf("Clean Architecture — Robert C. Martin", "Android Architecture Guide"),
                topics = listOf(
                    "The 5 SOLID Guardrails" to "Concise mapping from S-O-L-I-D to idiomatic Kotlin interfaces and classes.",
                    "Pragmatic Modularization" to "Avoiding both monolithic God classes and pointless over-abstraction.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which SOLID principle prevents dumping Room SQL, JSON parsing, and UI formatting into one giant class?",
                        options = listOf("Liskov Substitution", "Single Responsibility Principle (SRP)", "Interface Segregation", "Covariance"),
                        correctIndices = setOf(1),
                        explanation = "SRP ensures each unit owns one cohesive responsibility.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which SOLID principle explains plugging `StrictBadgeRule` into `LearnerSummaryUseCase` without editing `LearnerSummaryUseCase`?",
                        options = listOf("Open/Closed Principle (OCP)", "Liskov", "Destructuring", "Inlining"),
                        correctIndices = setOf(0),
                        explanation = "OCP lets you extend behavior cleanly via new implementations without modifying existing orchestrators.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: SOLID requires wrapping every trivial 5-line helper function in its own interface even if there will only ever be one implementation.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Apply abstractions pragmatically around boundaries that vary or isolate I/O/testing.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `LearnerSummaryUseCase(InMemoryLessonStorage(130), StandardBadgeRule()).summary()` return?",
                        options = listOf("Completed=130 | Tier=Builder", "Completed=130 | Tier=Master", "Completed=130 | Tier=Starter", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`130 >= 100` matches `\"Master\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why can `LearnerSummaryUseCase` be unit-tested in milliseconds without an Android emulator?",
                        options = listOf(
                            "It depends on `LessonStorage` and `ProgressBadgeRule` interfaces rather than concrete Android database classes",
                            "It uses `GlobalScope`",
                            "It skips `init`",
                            "It uses `lateinit`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Dependency Inversion makes fast in-memory fakes effortless.",
                    ),
                ),
                previousLessonId = "kt-lesson-178",
                nextLessonId = "kt-lesson-180",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-08",
            orderIndex = 23,
            title = "SOLID Principles Applied to Kotlin",
            description = "Understand all five SOLID principles through concrete Kotlin abstractions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
