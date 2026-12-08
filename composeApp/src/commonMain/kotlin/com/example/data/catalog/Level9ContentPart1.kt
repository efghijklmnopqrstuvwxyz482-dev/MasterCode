package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level9ContentPart1 {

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
        val modId = "kt-level-09-module-01"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-187",
                moduleId = modId,
                orderIndex = 1,
                title = "Collection Fundamentals",
                shortDescription = "Understand why programs need structured collections, how Kotlin organizes its standard library vs custom data structures, and how memory layout drives speed.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Distinguish raw scalar variables from multi-element collections.",
                    "Compare Kotlin Standard Library APIs (`List`, `Set`, `Map`, `ArrayDeque`) against custom educational structures (`LinkedList`, `BST`, `Heap`).",
                    "Predict how contiguous vs linked memory organization affects CPU cache and latency.",
                    "Classify common problems into ordered sequences, unique membership sets, or key-value indexes.",
                ),
                introduction = """
                    Single variables work when a program tracks one username, one score, or one timeout. Real software, however, operates over collections of elements: active tasks in an app, unique tags on an article, user sessions keyed by token, or undo commands on a stack.
                    
                    Kotlin separates collection design into two worlds you will master throughout Level 9:
                    1. **Kotlin Standard Library Collections**: Battle-tested interfaces and factories (`List`, `MutableList`, `Set`, `MutableSet`, `Map`, `MutableMap`, `Sequence`, and `kotlin.collections.ArrayDeque`) that power 95% of everyday engineering.
                    2. **Custom Educational Data Structures**: Hand-built implementations (`CustomStack`, `CustomQueue`, `SinglyLinkedList`, `BinarySearchTree`, `MinHeap`, `Graph`) that reveal *why* standard APIs behave with specific Big O speed and memory guarantees.
                """,
                theory = """
                    **Why Choosing the Right Collection Matters**
                    Two programs solving the exact same problem can differ by 1,000x in runtime simply because one stores IDs in an unsorted `List` (`O(n)` membership check) while the other stores them in a `HashSet` (`O(1)` average membership check).

                    **Three Core Semantic Models**
                    • **Ordered Sequence (`List`)**: Elements occupy numbered positions `0..size - 1`; duplicates are allowed.
                    • **Unique Membership (`Set`)**: No duplicate elements are permitted; optimized for fast `contains` tests and set algebra.
                    • **Associative Dictionary (`Map`)**: Pairs unique keys with values for direct key-based lookup.

                    **Read-Only Interfaces vs Immutable Implementations**
                    In Kotlin, `List<T>`, `Set<T>`, and `Map<K, V>` expose *read-only* interfaces—their callers cannot invoke `add` or `remove`, which catches accidental mutations at compile time even when the backing runtime object may be a `MutableList` exposed safely through an immutable view.
                """,
                definitions = listOf(
                    "Collection" to "An object grouping zero or more elements (usually of a common type) with defined traversal, lookup, and storage semantics.",
                    "Data Structure" to "The concrete in-memory layout (contiguous array, linked nodes, hash buckets, or tree pointers) implementing a collection contract.",
                    "Read-Only View" to "A Kotlin interface (`List`, `Set`, `Map`) lacking mutator methods, preventing callers from altering contents through that reference.",
                    "Standard Library Collection" to "Prebuilt multiplatform/JVM collection types in `kotlin.collections` optimized for production workloads.",
                ),
                syntax = """
                    val orderedTasks: List<String> = listOf("Compile", "Test", "Deploy")
                    val uniqueTags: Set<String> = setOf("kotlin", "collections", "kotlin")
                    val roleById: Map<Int, String> = mapOf(101 to "Admin", 102 to "Reviewer")
                """,
                syntaxSymbols = listOf(
                    "listOf(...)" to "Creates a read-only ordered `List` preserving insertion order and allowing duplicates.",
                    "setOf(...)" to "Creates a read-only `Set` deduplicating equal elements automatically.",
                    "mapOf(k to v)" to "Creates a read-only `Map` associating unique keys with values.",
                    "to" to "Infix helper creating a `Pair(first, second)` for concise map initialization.",
                ),
                codeTitle = "Comparing List, Set, and Map Semantics",
                filePath = "src/main/kotlin/level09/m01/CollectionFundamentals.kt",
                projectSetupNotes = "Pure Kotlin file (`kotlin.collections` is auto-imported). Run `main()` with any Kotlin 1.9+ / 2.x compiler.",
                sourceCode = """
                    package level09.m01

                    data class EnrollmentRecord(val studentId: Int, val track: String)

                    fun main() {
                        val waitlist: List<Int> = listOf(101, 102, 101, 103)
                        val enrolledUnique: Set<Int> = waitlist.toSet()
                        val trackCatalog: Map<Int, EnrollmentRecord> = mapOf(
                            101 to EnrollmentRecord(101, "Android Core"),
                            102 to EnrollmentRecord(102, "Kotlin Multiplatform"),
                            103 to EnrollmentRecord(103, "Backend Ktor")
                        )

                        println("Waitlist size (allows duplicates): ${'$'}{waitlist.size} -> ${'$'}waitlist")
                        println("Unique student count: ${'$'}{enrolledUnique.size} -> ${'$'}enrolledUnique")
                        println("Lookup student 102: ${'$'}{trackCatalog[102]?.track}")
                        println("Contains 103 in Set: ${'$'}{103 in enrolledUnique}")
                    }
                """,
                lineByLine = listOf(
                    "Declare `EnrollmentRecord` as a value-focused `data class` suitable for storing inside collections.",
                    "Store ordered submissions inside `waitlist: List<Int>` where duplicate `101` remains preserved at index 0 and index 2.",
                    "Deduplicate automatically with `waitlist.toSet()`, shrinking the size from 4 elements to 3 unique IDs.",
                    "Associate each student ID to an `EnrollmentRecord` in `trackCatalog` for direct key lookup via `[102]`.",
                    "Check membership idiomatically using `in`, which resolves to `contains(103)` on `Set`.",
                ),
                expectedOutput = """
                    Waitlist size (allows duplicates): 4 -> [101, 102, 101, 103]
                    Unique student count: 3 -> [101, 102, 103]
                    Lookup student 102: Kotlin Multiplatform
                    Contains 103 in Set: true
                """,
                androidExample = """
                    // ViewModel exposing read-only List & Map snapshots in UiState
                    data class CatalogUiState(
                        val lessons: List<String> = emptyList(),
                        val selectedIds: Set<String> = emptySet(),
                        val progressById: Map<String, Int> = emptyMap(),
                    )
                """,
                realWorldUseCase = "A ticketing gateway keeps a FIFO `List` of webhook events to replay in order, a `Set` of processed event IDs for idempotency, and a `Map` of customer quotas keyed by account ID.",
                commonMistakes = listOf(
                    "Reaching for `MutableList` everywhere instead of choosing `Set` for membership tests or `Map` for keyed lookups.",
                    "Assuming `List<T>` guarantees deep immutability—if `T` has `var` fields or the caller holds the original `MutableList`, contents can change.",
                    "Replacing standard library `ArrayDeque` or `HashMap` with custom structures in production code where custom structures are meant for learning or specialized constraints.",
                ),
                debuggingGuide = listOf(
                    "Unexpected duplicate items? Verify whether your container is a `List` when a `Set` was intended.",
                    "Slow lookup inside a loop? Profile whether `.any { it.id == targetId }` is scanning a `List` repeatedly (`O(n^2)`) instead of indexing into a `Map` (`O(n)`).",
                ),
                exerciseTitle = "Select the Right Container",
                exercisePrompt = "Given raw event tags `listOf(\"ui\", \"compose\", \"ui\", \"state\", \"compose\")`, produce (1) the ordered list size, (2) a deduplicated set, and (3) a lookup map from tag name to its length.",
                exerciseStarterCode = """
                    fun main() {
                        val rawTags = listOf("ui", "compose", "ui", "state", "compose")
                        // TODO: print size, unique set, and tag-to-length map
                    }
                """,
                exerciseHint = "Use `.toSet()` for deduplication and `.associateWith { it.length }` to create the `Map<String, Int>`.",
                exerciseSolution = """
                    fun main() {
                        val rawTags = listOf("ui", "compose", "ui", "state", "compose")
                        val uniqueTags = rawTags.toSet()
                        val tagLengths = uniqueTags.associateWith { it.length }
                        println("Raw=${'$'}{rawTags.size}, Unique=${'$'}uniqueTags, Lengths=${'$'}tagLengths")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin collections split cleanly into `List` (indexed sequence), `Set` (uniqueness), and `Map` (key-value association).",
                    "Prefer Kotlin stdlib collections in production; write custom data structures to master internal mechanics and specialized algorithms.",
                    "Read-only interfaces protect public APIs from unwanted external mutation.",
                ),
                references = listOf(
                    "Kotlin Docs: Collections Overview (kotlinlang.org/docs/collections-overview.html)",
                    "Level 9 Goal: Bridge everyday Kotlin APIs with underlying Big-O algorithmic reasoning",
                ),
                topics = listOf(
                    "Stdlib vs Custom Data Structures" to "Understanding why both everyday stdlib containers and custom node structures matter.",
                    "List, Set & Map Semantics" to "Choosing sequence, uniqueness, or dictionary indexing based on access patterns.",
                    "Read-Only Contracts" to "Using `List`/`Set`/`Map` types to enforce API safety boundaries.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Kotlin collection type guarantees element uniqueness while supporting fast membership checks?",
                        options = listOf("List<T>", "Set<T>", "Array<T>", "Pair<A, B>"),
                        correctIndices = setOf(1),
                        explanation = "`Set<T>` enforces uniqueness (`equals`/`hashCode`) and avoids duplicate entries.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Declaring a parameter as `List<String>` means the underlying runtime instance can never be a `MutableList` held elsewhere.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `List<T>` is a read-only *interface*; a `MutableList` implements `List`, so its creator could still mutate it unless defensively copied with `.toList()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is printed by `println(listOf(\"A\", \"B\", \"A\").toSet().size)`?",
                        options = listOf("3", "2", "1", "Throws IllegalArgumentException"),
                        correctIndices = setOf(1),
                        explanation = "Converting to a `Set` removes the duplicate `\"A\"`, leaving 2 elements.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all valid reasons to learn custom data structures alongside Kotlin stdlib collections:",
                        options = listOf(
                            "Understand O(1) vs O(n) vs O(log n) cost under the hood",
                            "Build interview and systems problem-solving fluency",
                            "Kotlin stdlib has no `List` or `Map` implementations",
                            "Design specialized memory-bounded or tree/graph algorithms",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Kotlin stdlib provides rich Lists, Sets, and Maps; learning custom structures builds algorithmic mastery and supports specialized trees/graphs.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which expression checks if key `102` exists and fetches its record from `trackCatalog: Map<Int, EnrollmentRecord>` cleanly?",
                        options = listOf("trackCatalog[102]", "trackCatalog.first(102)", "trackCatalog.at(102)", "trackCatalog.getIndex(102)"),
                        correctIndices = setOf(0),
                        explanation = "Indexed access `map[key]` delegates to `get(key)` and returns a nullable value.",
                    ),
                ),
                previousLessonId = "kt-lesson-186",
                nextLessonId = "kt-lesson-188",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 1,
            title = "Collection Fundamentals",
            description = "Understand core collection models, read-only contracts, and how stdlib APIs relate to custom data structures.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-09-module-02"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-188",
                moduleId = modId,
                orderIndex = 2,
                title = "Collection Interfaces",
                shortDescription = "Navigate Kotlin's dual hierarchy splitting read-only `Collection<T>` from `MutableCollection<T>` and understand covariance on read-only types.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Trace the inheritance tree: `Iterable<T>` -> `Collection<T>` -> `List<T>` / `Set<T>`.",
                    "Compare read-only interfaces with `MutableIterable`, `MutableCollection`, `MutableList`, `MutableSet`, and `MutableMap`.",
                    "Explain why `List<out E>` is covariant while `MutableList<E>` is invariant.",
                    "Design APIs accepting `Collection<T>` so callers can pass either `List` or `Set` seamlessly.",
                ),
                introduction = """
                    Kotlin solved a classic Java API dilemma at the type-system level: Java's `java.util.List` exposes `add()` and `remove()` on every list—even unmodifiable ones that crash at runtime with `UnsupportedOperationException`.
                    
                    Kotlin divides its hierarchy cleanly into **read-only interfaces** (`Collection`, `List`, `Set`, `Map`) and **mutable interfaces** (`MutableCollection`, `MutableList`, `MutableSet`, `MutableMap`). Knowing this hierarchy lets you write flexible functions without sacrificing compile-time safety.
                """,
                theory = """
                    **The Dual Interface Hierarchy**
                    • `Iterable<out T>`: Root capability—yields an `Iterator<T>` for `for (x in items)` loops.
                    • `Collection<out E>`: Adds `size`, `isEmpty()`, `contains()`, and `containsAll()`. Notice `Map<K, out V>` does *not* inherit `Collection`; it offers `entries`, `keys`, and `values` views instead.
                    • `MutableCollection<E>`: Inherits `Collection<E>` plus `MutableIterable<E>`, adding `add`, `remove`, `addAll`, `retainAll`, `clear`.

                    **Why `out E` Variance Matters**
                    Because `Collection<out E>` only produces `E` values and never consumes them via `add(E)`, a `List<Dog>` is safely a `List<Animal>`. Conversely, `MutableList<E>` is invariant—passing a `MutableList<Dog>` where `MutableList<Animal>` is expected could insert a `Cat` into a dog-only list.
                """,
                definitions = listOf(
                    "Collection<out E>" to "Read-only base contract representing any finite sized group of elements supporting `size` and membership checks.",
                    "MutableCollection<E>" to "Invariant contract extending `Collection<E>` with structural mutation methods such as `add`, `remove`, and `clear`.",
                    "Covariance (`out E`)" to "Type-system property allowing a `List<SubType>` to be treated as a `List<SuperType>` safely because it cannot accept new inserts.",
                ),
                syntax = """
                    fun <T> summarize(items: Collection<T>): String =
                        "count=${'$'}{items.size}, empty=${'$'}{items.isEmpty()}"

                    fun <T> appendIfMissing(target: MutableCollection<T>, item: T): Boolean =
                        if (item !in target) target.add(item) else false
                """,
                syntaxSymbols = listOf(
                    "Collection<T>" to "Accepts any `List<T>` or `Set<T>` without tying the caller to a concrete container.",
                    "MutableCollection<T>" to "Accepts any mutable list or set when structural writes are genuinely needed.",
                    "out E" to "Declaration-site covariance modifier on read-only collection interfaces.",
                ),
                codeTitle = "Polymorphic Collection Functions & Variance Safety",
                filePath = "src/main/kotlin/level09/m02/CollectionInterfaces.kt",
                projectSetupNotes = "Standalone Kotlin file illustrating read-only covariance and shared `Collection` contracts.",
                sourceCode = """
                    package level09.m02

                    open class MediaAsset(val title: String)
                    class VideoAsset(title: String, val durationSec: Int) : MediaAsset(title)

                    fun printCatalog(assets: Collection<MediaAsset>) {
                        println("Assets (${'$'}{assets.size}): " + assets.joinToString { it.title })
                    }

                    fun addFallbackTitle(buffer: MutableCollection<String>, fallback: String) {
                        if (buffer.isEmpty()) buffer.add(fallback)
                    }

                    fun main() {
                        val videos: List<VideoAsset> = listOf(
                            VideoAsset("Collections Intro", 420),
                            VideoAsset("Generics Deep Dive", 610)
                        )
                        val uniqueTitles: Set<String> = setOf("Kotlin", "Compose")
                        val draftBuffer: MutableList<String> = mutableListOf()

                        // Covariant read-only passing: List<VideoAsset> -> Collection<MediaAsset>
                        printCatalog(videos)
                        println("Set size via Collection check: ${'$'}{uniqueTitles.isNotEmpty()}")

                        addFallbackTitle(draftBuffer, "Untitled Draft")
                        println("Mutable buffer after guard: ${'$'}draftBuffer")
                    }
                """,
                lineByLine = listOf(
                    "Define a tiny class hierarchy `VideoAsset : MediaAsset` to observe collection covariance.",
                    "`printCatalog` accepts `Collection<MediaAsset>`, so both `List<VideoAsset>` and `Set<MediaAsset>` work without copying.",
                    "`addFallbackTitle` requests `MutableCollection<String>`, clearly signaling in its signature that it mutates the passed collection.",
                    "Pass `videos` (`List<VideoAsset>`) to `printCatalog` directly thanks to `Collection<out E>`.",
                ),
                expectedOutput = """
                    Assets (2): Collections Intro, Generics Deep Dive
                    Set size via Collection check: true
                    Mutable buffer after guard: [Untitled Draft]
                """,
                androidExample = """
                    // Accept Collection<Lesson> so repositories can return List or Set seamlessly
                    fun countPublished(lessons: Collection<String>): Int = lessons.count { it.isNotBlank() }
                """,
                realWorldUseCase = "Shared domain validators accept `Collection<OrderItem>` rather than `List<OrderItem>` so callers holding a deduplicated `Set` never pay an extra `.toList()` allocation.",
                commonMistakes = listOf(
                    "Requesting `ArrayList<T>` or `MutableList<T>` in function parameters when only reading `size` and iterating.",
                    "Downcasting a `List<T>` blindly via `as MutableList<T>`—this breaks read-only wrappers created by `listOf(...)` (`UnsupportedOperationException`).",
                ),
                debuggingGuide = listOf(
                    "Compiler error `Type mismatch: inferred List<Sub> but MutableList<Base> was expected`? Change parameter to `List<Base>` if no mutation is required.",
                    "Runtime `UnsupportedOperationException` on `add`? A `listOf()` or `Collections.unmodifiableList()` was unsafe-cast to `MutableList`.",
                ),
                exerciseTitle = "Generalize a Parameter Type",
                exercisePrompt = "Refactor a function currently requiring `MutableList<Int>` so it works on both `listOf(10, 20)` and `setOf(10, 20)` and returns the count of elements greater than `threshold`.",
                exerciseStarterCode = """
                    fun countAbove(values: MutableList<Int>, threshold: Int): Int {
                        return values.count { it > threshold }
                    }
                """,
                exerciseHint = "Replace `MutableList<Int>` with the shared read-only super-interface `Collection<Int>` (or `Iterable<Int>`).",
                exerciseSolution = """
                    fun countAbove(values: Collection<Int>, threshold: Int): Int =
                        values.count { it > threshold }

                    fun main() {
                        println(countAbove(listOf(5, 15, 25), 10))
                        println(countAbove(setOf(5, 15, 25), 10))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`Iterable` -> `Collection` -> `List` / `Set` separates read-only contracts from `Mutable*` counterparts.",
                    "`Map<K, V>` sits beside `Collection` with `.keys`, `.values`, and `.entries`.",
                    "Read-only collections are covariant (`out E`), whereas mutable collections are invariant.",
                ),
                references = listOf(
                    "Kotlin Docs: Collection Types & Hierarchy",
                    "Effective Kotlin: Item on preferring read-only interfaces in signatures",
                ),
                topics = listOf(
                    "Read-Only vs Mutable Hierarchy" to "Tracing `Iterable`, `Collection`, `List`, `Set`, and `Mutable*` subinterfaces.",
                    "Map Independence" to "Why `Map<K, V>` is not a `Collection` and how its views bridge to `Set`/`Collection`.",
                    "Covariance Safety" to "Why `List<Child>` satisfies `List<Parent>` while `MutableList` forbids it.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which interface is the direct parent of both `List<T>` and `Set<T>`?",
                        options = listOf("Map<T, T>", "Collection<T>", "Sequence<T>", "Array<T>"),
                        correctIndices = setOf(1),
                        explanation = "Both `List<T>` and `Set<T>` extend `Collection<T>`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `Map<K, V>` directly extends `Collection<V>` in Kotlin.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `Map<K, V>` is a separate top-level interface that exposes `keys: Set<K>`, `values: Collection<V>`, and `entries: Set<Map.Entry<K, V>>`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why will `val animals: MutableList<Any> = mutableListOf<String>()` fail to compile?",
                        options = listOf(
                            "`MutableList` is invariant to prevent inserting an `Int` into a `MutableList<String>`",
                            "`String` does not extend `Any`",
                            "`mutableListOf` returns a `Set`",
                            "`MutableList` cannot hold `Any`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Mutable containers are invariant (`E`, not `out E`) to preserve heap type safety.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all interfaces that belong to Kotlin's *read-only* collection hierarchy:",
                        options = listOf("Iterable<T>", "Collection<T>", "MutableSet<T>", "Map.Entry<K, V>"),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`MutableSet<T>` provides `add`/`remove`; the other three are read-only interfaces.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which parameter type lets callers pass a `List<String>`, a `Set<String>`, or a `MutableSet<String>` while allowing `.size` without converting?",
                        options = listOf("Array<String>", "Collection<String>", "MutableList<String>", "Sequence<String>"),
                        correctIndices = setOf(1),
                        explanation = "`Collection<String>` defines `.size` and accepts `List`, `Set`, and their mutable subtypes.",
                    ),
                ),
                previousLessonId = "kt-lesson-187",
                nextLessonId = "kt-lesson-189",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 2,
            title = "Collection Interfaces",
            description = "Master the read-only vs mutable Kotlin collection hierarchy, Map views, and variance guarantees.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-09-module-03"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-189",
                moduleId = modId,
                orderIndex = 3,
                title = "Iterable and Iterator",
                shortDescription = "Understand the cursor contract powering `for` loops, `MutableIterator.remove()`, and bidirectional `ListIterator` traversal.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Explain how `for (x in items)` compiles down to `iterator()`, `hasNext()`, and `next()`.",
                    "Safely remove elements mid-traversal using `MutableIterator.remove()` without throwing `ConcurrentModificationException`.",
                    "Traverse lists forward and backward using `ListIterator`.",
                    "Contrast pull-based `Iterator` traversal against random index lookup.",
                ),
                introduction = """
                    Every time you write a `for (item in collection)` loop or call `.map {}` or `.filter {}`, Kotlin works through an `Iterator<T>` cursor behind the scenes. 
                    
                    Understanding `Iterable` and `Iterator` explains two critical skills: how to prune items from a mutable collection safely during iteration, and how any custom container can plug seamlessly into Kotlin's loop and collection-operator ecosystem.
                """,
                theory = """
                    **How `Iterator<T>` Works**
                    An `Iterator<T>` holds a stateful cursor positioned *between* elements:
                    • `hasNext(): Boolean` — checks whether another element remains without advancing.
                    • `next(): T` — advances the cursor and returns the traversed element (or throws `NoSuchElementException`).

                    **Why Mutating Directly Inside `for` Loops Crashes**
                    Standard `ArrayList` and `HashMap` maintain a modification counter (`modCount`). Removing via `list.remove(x)` while an active `Iterator` is advancing invalidates the iterator's expected counter, triggering `ConcurrentModificationException`. Calling `iterator.remove()` synchronizes the cursor and the underlying container safely.

                    **ListIterator**
                    Lists additionally offer `listIterator(index)`, supporting `hasPrevious()`, `previous()`, `nextIndex()`, and on mutable lists `set()`/`add()`.
                """,
                definitions = listOf(
                    "Iterable<T>" to "Interface with a single operator function `operator fun iterator(): Iterator<T>` enabling `for-in` loops.",
                    "Iterator<T>" to "Stateful forward-only cursor exposing `hasNext()` and `next()`.",
                    "MutableIterator<T>" to "Iterator extension adding safe in-loop deletion via `remove()`.",
                    "ConcurrentModificationException" to "Fail-fast exception thrown when a collection structure is modified outside the active iterator.",
                ),
                syntax = """
                    val iter = mutableItems.iterator()
                    while (iter.hasNext()) {
                        if (iter.next().isExpired) iter.remove()
                    }
                """,
                syntaxSymbols = listOf(
                    "iterator()" to "Creates a fresh cursor positioned before the first element.",
                    "hasNext()" to "Non-advancing check returning `true` while elements remain.",
                    "next()" to "Advances cursor and yields current element.",
                    "iter.remove()" to "Safely removes the last element returned by `next()`.",
                ),
                codeTitle = "Safe Pruning with MutableIterator & Reverse Walk with ListIterator",
                filePath = "src/main/kotlin/level09/m03/IteratorDemo.kt",
                projectSetupNotes = "Pure Kotlin script comparing `MutableIterator` vs bidirectional `ListIterator`.",
                sourceCode = """
                    package level09.m03

                    fun main() {
                        val sessions = mutableListOf("sess-ok-1", "expired-2", "sess-ok-3", "expired-4")

                        val cursor = sessions.iterator()
                        while (cursor.hasNext()) {
                            val token = cursor.next()
                            if (token.startsWith("expired-")) {
                                cursor.remove()
                            }
                        }
                        println("Active sessions: ${'$'}sessions")

                        val reversed = mutableListOf<String>()
                        val listCursor = sessions.listIterator(sessions.size)
                        while (listCursor.hasPrevious()) {
                            reversed.add(listCursor.previous())
                        }
                        println("Reverse walk: ${'$'}reversed")
                    }
                """,
                lineByLine = listOf(
                    "Create a `MutableList` containing valid and expired session tokens.",
                    "Acquire a `MutableIterator` via `sessions.iterator()`.",
                    "Loop while `cursor.hasNext()`; read `token = cursor.next()` before deciding to delete.",
                    "Invoke `cursor.remove()` instead of `sessions.remove(token)` so internal modification tracking stays synchronized.",
                    "Start a `listIterator(sessions.size)` at the tail and step backward using `hasPrevious()` / `previous()`.",
                ),
                expectedOutput = """
                    Active sessions: [sess-ok-1, sess-ok-3]
                    Reverse walk: [sess-ok-3, sess-ok-1]
                """,
                androidExample = """
                    // Snapshot pruning of stale cache entries inside an in-memory repository
                    fun pruneOlderThan(items: MutableList<Pair<String, Long>>, cutoffMs: Long) {
                        val it = items.iterator()
                        while (it.hasNext()) if (it.next().second < cutoffMs) it.remove()
                    }
                """,
                realWorldUseCase = "In-place eviction of expired timers, inactive network sockets, or stale cache keys where allocating a brand-new filtered list on every frame is undesirable.",
                commonMistakes = listOf(
                    "Calling `list.removeAt(i)` or `list.remove(x)` inside `for (x in list)` -> triggers `ConcurrentModificationException`.",
                    "Calling `cursor.remove()` twice after a single `cursor.next()` -> throws `IllegalStateException`.",
                    "Forgetting that `iterator()` is single-pass; once exhausted you must request a fresh `iterator()`.",
                ),
                debuggingGuide = listOf(
                    "`ConcurrentModificationException` in single-threaded code? Search for mutations (`add`/`remove`) inside a `for` loop on the same collection, or replace with `removeAll { predicate }`.",
                    "`NoSuchElementException` from `next()`? Always guard `next()` with `hasNext()`.",
                ),
                exerciseTitle = "Safe Filtering With MutableIterator",
                exercisePrompt = "Write `removeNegatives(numbers: MutableList<Int>)` using a `MutableIterator` (without `removeAll`) and verify `[3, -1, 0, -9, 7]` becomes `[3, 0, 7]`.",
                exerciseStarterCode = """
                    fun removeNegatives(numbers: MutableList<Int>) {
                        // TODO: iterate and remove negative numbers safely
                    }
                """,
                exerciseHint = "Call `val it = numbers.iterator()`, check `while (it.hasNext())`, and call `if (it.next() < 0) it.remove()`.",
                exerciseSolution = """
                    fun removeNegatives(numbers: MutableList<Int>) {
                        val it = numbers.iterator()
                        while (it.hasNext()) {
                            if (it.next() < 0) it.remove()
                        }
                    }

                    fun main() {
                        val data = mutableListOf(3, -1, 0, -9, 7)
                        removeNegatives(data)
                        println(data)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Every `for (x in c)` loop is powered by `c.iterator()` (`hasNext()` + `next()`).",
                    "Use `MutableIterator.remove()` (or Kotlin's `removeAll { ... }`) to delete items safely during traversal.",
                    "`ListIterator` adds backward movement (`hasPrevious()`/`previous()`) and cursor index awareness.",
                ),
                references = listOf(
                    "Kotlin Docs: Iterators (kotlinlang.org/docs/iterators.html)",
                ),
                topics = listOf(
                    "Iterator Protocol" to "How `hasNext()` and `next()` abstract traversal across arrays, linked nodes, and maps.",
                    "Safe Structural Removal" to "Avoiding `ConcurrentModificationException` via `MutableIterator.remove()`.",
                    "ListIterator" to "Bidirectional stepping from any starting index.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What exception occurs when calling `list.remove(item)` inside `for (item in list)` on an `ArrayList`?",
                        options = listOf(
                            "NullPointerException",
                            "ConcurrentModificationException",
                            "IndexOutOfBoundsException",
                            "StackOverflowError",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Modifying a `MutableList` directly during active `Iterator` traversal trips fail-fast `modCount` checks and throws `ConcurrentModificationException`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Once an `Iterator` reaches the end (`hasNext() == false`), you can reset it back to index 0 by calling `reset()`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Standard `Iterator` has no `reset()` method; call `collection.iterator()` again for a new pass.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val nums = mutableListOf(1, 2, 3, 4)` and `val it = nums.iterator(); it.next(); it.remove()`, what is `nums`?",
                        options = listOf("[2, 3, 4]", "[1, 3, 4]", "[1, 2, 3]", "Throws IllegalStateException"),
                        correctIndices = setOf(0),
                        explanation = "The first `it.next()` yields `1`, and `it.remove()` deletes `1`, leaving `[2, 3, 4]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which capabilities are added by `ListIterator<T>` over basic `Iterator<T>`?",
                        options = listOf(
                            "hasPrevious() and previous()",
                            "nextIndex() and previousIndex()",
                            "O(1) key-based lookup",
                            "Starting traversal from a specific index via listIterator(index)",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`ListIterator` supports bidirectional stepping, cursor indices, and starting offset.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which stdlib call internally delegates to `MutableIterator.remove()` cleanly in one line?",
                        options = listOf("list.removeAll { it < 0 }", "list.filter { it < 0 }", "list.distinct()", "list.takeWhile { it < 0 }"),
                        correctIndices = setOf(0),
                        explanation = "`removeAll { predicate }` iterates using `MutableIterator` and calls `remove()` for matching elements.",
                    ),
                ),
                previousLessonId = "kt-lesson-188",
                nextLessonId = "kt-lesson-190",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 3,
            title = "Iterable and Iterator",
            description = "Master cursor-based iteration, safe in-loop deletion, and bidirectional ListIterator traversal.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-09-module-04"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-190",
                moduleId = modId,
                orderIndex = 4,
                title = "List Interface",
                shortDescription = "Work fluently with Kotlin's read-only indexed `List<T>`, safe boundary reads (`getOrNull`, `getOrElse`), subList views, and structural equality.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Perform safe positional access (`getOrNull`, `getOrElse`, `firstOrNull`, `lastOrNull`) without risking `IndexOutOfBoundsException`.",
                    "Compare two `List` instances cleanly using Kotlin's structural `==` equality.",
                    "Understand `subList(fromIndex, toIndex)` as a live backed view rather than a detached copy.",
                    "Search positions using `indexOf`, `lastIndexOf`, and `binarySearch`.",
                ),
                introduction = """
                    `List<T>` is the workhorse of Kotlin applications: ordered elements indexed from `0` to `size - 1`, allowing duplicates and supporting random positional reads.
                    
                    While beginners reach straight for `list[i]`, production Kotlin leans heavily on boundary-safe APIs (`getOrNull`, `firstOrNull`, `elementAtOrElse`) and structural equality checks (`a == b`) that eliminate whole classes of off-by-one crashes.
                """,
                theory = """
                    **Structural Equality on Lists**
                    Two `List` objects are `==` when they have the same `size` and every pair of elements at index `i` is `==` (even if one is backed by an `ArrayList` and the other by `listOf(...)`).

                    **Safe vs Unsafe Accessors**
                    • `list[i]` / `list.first()` / `list.last()` — throw exceptions when out of bounds or empty.
                    • `list.getOrNull(i)` / `list.firstOrNull()` / `list.lastOrNull()` — return `null` instead of crashing.
                    • `list.getOrElse(i) { defaultValue }` — computes a fallback cleanly.

                    **View Semantics of `subList`**
                    `subList(1, 4)` returns a lightweight half-open `[1, 4)` window backed by the original list—not an independent copy! Use `.slice(1..3)` or `.subList(1, 4).toList()` when you want an isolated snapshot.
                """,
                definitions = listOf(
                    "List<E>" to "Read-only ordered collection allowing duplicates and `0`-based positional access.",
                    "Structural List Equality" to "Definition that `listA == listB` is true iff both are Lists of identical length with equal elements at every index.",
                    "Half-Open Range `[from, to)`" to "`subList(fromIndex, toIndex)` includes `fromIndex` and excludes `toIndex`.",
                ),
                syntax = """
                    val steps = listOf("Init", "Load", "Render", "Done")
                    val secondOrNull = steps.getOrNull(1)
                    val safeLast = steps.getOrElse(10) { "Fallback" }
                    val middleSlice = steps.slice(1..2)
                """,
                syntaxSymbols = listOf(
                    "getOrNull(idx)" to "Returns element at `idx` or `null` if out of range.",
                    "getOrElse(idx) { ... }" to "Returns element or computes fallback lambda when index is invalid.",
                    "slice(range)" to "Creates an independent copied `List` for an inclusive `IntRange` or index list.",
                    "indices" to "Property returning `0 until size` (`IntRange`) for safe loop bounds.",
                ),
                codeTitle = "Safe Indexed Reads, Slices & Equality",
                filePath = "src/main/kotlin/level09/m04/ListInterfaceDemo.kt",
                projectSetupNotes = "Pure Kotlin file showcasing `List<T>` read APIs and structural equality.",
                sourceCode = """
                    package level09.m04

                    fun main() {
                        val releases = listOf("1.0", "1.1", "1.2", "2.0")
                        val mirror = listOf("1.0", "1.1", "1.2", "2.0")

                        println("Structurally equal: ${'$'}{releases == mirror}")
                        println("Safe index 2: ${'$'}{releases.getOrNull(2)}")
                        println("Safe index 9: ${'$'}{releases.getOrNull(9)}")
                        println("Fallback: ${'$'}{releases.getOrElse(9) { "unreleased" }}")
                        println("Slice 1..2: ${'$'}{releases.slice(1..2)}")
                        println("Index of 1.2: ${'$'}{releases.indexOf("1.2")}")
                    }
                """,
                lineByLine = listOf(
                    "Construct two independent lists with identical ordered strings.",
                    "Verify Kotlin's structural `==` evaluates `true` across distinct list instances.",
                    "Use `getOrNull(2)` and `getOrNull(9)` to show non-crashing boundary handling.",
                    "Provide a computed default via `getOrElse(9) { ... }` and extract an independent slice `[1.1, 1.2]`.",
                ),
                expectedOutput = """
                    Structurally equal: true
                    Safe index 2: 1.2
                    Safe index 9: null
                    Fallback: unreleased
                    Slice 1..2: [1.1, 1.2]
                    Index of 1.2: 2
                """,
                androidExample = """
                    // Safe pager / carousel selection lookup inside Jetpack Compose state
                    val activeTab = uiState.tabs.getOrNull(selectedIndex) ?: uiState.tabs.firstOrNull()
                """,
                realWorldUseCase = "Breadcrumb navigation trails, wizard step sequences, pagination pages, and chart axis ticks where order and positional indexing are first-class requirements.",
                commonMistakes = listOf(
                    "Indexing `items[0]` on an empty list fetched from an API -> use `firstOrNull()` or check `isNotEmpty()`.",
                    "Mutating the backing list after exposing `subList(...)`, triggering `ConcurrentModificationException` on the view.",
                ),
                debuggingGuide = listOf(
                    "`IndexOutOfBoundsException: Index 3 out of bounds for length 3`? Remember valid indices are `0..list.lastIndex` (`size - 1`).",
                    "Unexpected `subList` updates? Copy with `.toList()` before mutating the source.",
                ),
                exerciseTitle = "Safe Window Reader",
                exercisePrompt = "Write `safePairAt(items: List<String>, index: Int): Pair<String, String>?` returning `items[index] to items[index + 1]` if both indices exist, otherwise `null`.",
                exerciseStarterCode = """
                    fun safePairAt(items: List<String>, index: Int): Pair<String, String>? {
                        // TODO
                        return null
                    }
                """,
                exerciseHint = "Fetch `val a = items.getOrNull(index) ?: return null` and `val b = items.getOrNull(index + 1) ?: return null`.",
                exerciseSolution = """
                    fun safePairAt(items: List<String>, index: Int): Pair<String, String>? {
                        val first = items.getOrNull(index) ?: return null
                        val second = items.getOrNull(index + 1) ?: return null
                        return first to second
                    }

                    fun main() {
                        val letters = listOf("A", "B", "C")
                        println(safePairAt(letters, 1))
                        println(safePairAt(letters, 2))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`List<T>` stores ordered, duplicate-capable elements with `0`-based indexing.",
                    "Prefer `getOrNull`, `getOrElse`, `firstOrNull`, and `slice` to avoid `IndexOutOfBoundsException`.",
                    "`List.equals` performs order-sensitive structural comparison.",
                ),
                references = listOf(
                    "Kotlin Docs: List-specific Operations (kotlinlang.org/docs/list-operations.html)",
                ),
                topics = listOf(
                    "Positional Safety" to "Replacing raw `list[i]` with `getOrNull`, `getOrElse`, and `lastIndex`.",
                    "Structural Equality" to "Comparing lists by size and per-index element equality.",
                    "Slices & SubList Views" to "Understanding independent `.slice(...)` vs backed `.subList(...)`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(10, 20).getOrElse(5) { -1 }` evaluate to?",
                        options = listOf("Throws IndexOutOfBoundsException", "null", "-1", "20"),
                        correctIndices = setOf(2),
                        explanation = "`getOrElse` invokes its fallback lambda `{ -1 }` whenever the index is out of bounds.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `listOf(1, 2) == listOf(2, 1)` evaluates to `true`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! List equality is order-sensitive (`Set` equality is order-insensitive).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which element range is included by `list.subList(1, 4)`?",
                        options = listOf(
                            "Indices 1, 2, 3, 4",
                            "Indices 1, 2, 3",
                            "Indices 0, 1, 2, 3",
                            "Indices 2, 3",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`fromIndex` (1) is inclusive and `toIndex` (4) is exclusive.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all methods that return `null` rather than throwing on an empty `List<String>`:",
                        options = listOf("firstOrNull()", "lastOrNull()", "getOrNull(0)", "first()"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`first()` throws `NoSuchElementException`; the `*OrNull` variants return `null` safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `list.slice(1..2)` safer than `list.subList(1, 3)` if the original list might be mutated later?",
                        options = listOf(
                            "`slice` returns a brand-new detached list copy, not a backed view",
                            "`slice` uses `O(1)` hashing",
                            "`subList` returns a `Set`",
                            "`slice` sorts the result automatically",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`subList` is a structural view bound to the original list's `modCount`, whereas `slice` copies selected elements.",
                    ),
                ),
                previousLessonId = "kt-lesson-189",
                nextLessonId = "kt-lesson-191",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 4,
            title = "List Interface",
            description = "Use safe indexed reads, slices, views, and structural equality on read-only Kotlin Lists.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-09-module-05"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-191",
                moduleId = modId,
                orderIndex = 5,
                title = "MutableList",
                shortDescription = "Perform in-place inserts, replacements, deletions, shuffles, and sorting using `MutableList<T>` while preserving clean ownership.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Insert, update, and remove items by index or value on a `MutableList<T>`.",
                    "Distinguish in-place mutators (`sort()`, `shuffle()`, `reverse()`) from non-mutating `sorted()` / `shuffled()` / `reversed()`.",
                    "Use `removeAll`, `retainAll`, and `removeAt` predictably.",
                    "Prevent aliasing bugs by returning `.toList()` snapshots from classes holding internal `MutableList` state.",
                ),
                introduction = """
                    Whenever a collection must grow, shrink, reorder, or overwrite elements in place—like an editable shopping cart, live playback queue, or undo buffer—Kotlin gives you `MutableList<T>`.
                    
                    Crucially, Kotlin names mutating vs non-mutating operations consistently: past-participle names (`sorted()`, `reversed()`) return *new* read-only lists, while imperative verbs (`sort()`, `reverse()`, `shuffle()`) mutate the `MutableList` in place and return `Unit`.
                """,
                theory = """
                    **Core Mutation APIs**
                    • `add(element)` / `add(index, element)` — appends at tail (`O(1)` amortized on `ArrayList`) or shifts tail elements (`O(n)`).
                    • `set(index, element)` / `list[index] = element` — overwrites an existing slot (`O(1)` on `ArrayList`).
                    • `remove(element)` / `removeAt(index)` — removes first match (`O(n)`) or slot (`O(n)` due to left shift, `O(1)` at tail).
                    • `removeAll { predicate }` / `retainAll { predicate }` — bulk conditional filtering in place.

                    **Encapsulating Mutable State (Defense Against Aliasing)**
                    Never expose an internal `private val _items = mutableListOf<T>()` directly as `val items: List<T> get() = _items` in multi-threaded or Compose code; returning `_items.toList()` snapshots prevents unexpected external observation or Compose skipping bugs!
                """,
                definitions = listOf(
                    "MutableList<E>" to "Ordered list supporting index-based updates, insertions, removals, and in-place reordering.",
                    "In-Place Operation" to "An algorithm (`sort()`, `reverse()`, `fill()`) updating elements inside the existing list without allocating a full duplicate list.",
                    "Defensive Copy" to "Returning `.toList()` when exposing private mutable list state so external readers receive an unaliased snapshot.",
                ),
                syntax = """
                    val playlist = mutableListOf("Track A", "Track B")
                    playlist.add(1, "Intro")       // insert at index 1
                    playlist[2] = "Track B (Remix)" // overwrite index 2
                    playlist.sort()                 // in-place alphabetical sort
                """,
                syntaxSymbols = listOf(
                    "list[i] = v" to "Operator syntax calling `set(i, v)` in place.",
                    "removeAt(i)" to "Removes element at index `i` and returns the removed value.",
                    "removeAll { ... }" to "Deletes every element matching the predicate in place.",
                    "sort() vs sorted()" to "`sort()` mutates `MutableList` returning `Unit`; `sorted()` allocates a new sorted `List`.",
                ),
                codeTitle = "Managing an Editable Queue with MutableList",
                filePath = "src/main/kotlin/level09/m05/MutableListDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing imperative edits, predicate pruning, and safe read-only snapshots.",
                sourceCode = """
                    package level09.m05

                    class TaskQueue {
                        private val _tasks = mutableListOf<String>()

                        fun enqueue(task: String) {
                            _tasks.add(task)
                        }

                        fun prioritize(index: Int, task: String) {
                            _tasks.add(index.coerceIn(0, _tasks.size), task)
                        }

                        fun completeFirst(): String? =
                            if (_tasks.isEmpty()) null else _tasks.removeAt(0)

                        fun dropMatching(prefix: String): Boolean =
                            _tasks.removeAll { it.startsWith(prefix) }

                        fun snapshot(): List<String> = _tasks.toList()
                    }

                    fun main() {
                        val queue = TaskQueue()
                        queue.enqueue("Sync DB")
                        queue.enqueue("TEMP:Warmup")
                        queue.enqueue("Render UI")
                        queue.prioritize(0, "Auth Refresh")
                        println("Queue: ${'$'}{queue.snapshot()}")

                        val finished = queue.completeFirst()
                        queue.dropMatching("TEMP:")
                        println("Completed: ${'$'}finished, Remaining: ${'$'}{queue.snapshot()}")
                    }
                """,
                lineByLine = listOf(
                    "Keep `_tasks` `private` inside `TaskQueue` so invariants are enforced exclusively by methods.",
                    "Guard insertion index with `coerceIn(0, _tasks.size)` to prevent invalid index crashes.",
                    "Use `removeAt(0)` inside an empty guard to pop the head safely.",
                    "Demonstrate bulk deletion with `removeAll { it.startsWith(prefix) }` and return an isolated `.toList()` copy from `snapshot()`.",
                ),
                expectedOutput = """
                    Queue: [Auth Refresh, Sync DB, TEMP:Warmup, Render UI]
                    Completed: Auth Refresh, Remaining: [Sync DB, Render UI]
                """,
                androidExample = """
                    // Updating immutable StateFlow via a mutable copy inside ViewModel
                    _uiState.update { state ->
                        val updated = state.draftSteps.toMutableList().apply { add(newStep) }
                        state.copy(draftSteps = updated)
                    }
                """,
                realWorldUseCase = "Play queue editing, drag-and-drop list reordering, and multi-item shopping cart editing before committing an immutable snapshot to UI state.",
                commonMistakes = listOf(
                    "Confusing `list.sorted()` (ignores return value if you forget to capture it!) with `list.sort()` (mutates in place).",
                    "Passing `MutableList<T>` in Compose parameters where Compose stability expects immutable snapshots.",
                ),
                debuggingGuide = listOf(
                    "List didn't sort after calling `myList.sorted()`? You discarded the new returned `List`—use `myList.sort()` on `MutableList` or capture `val s = myList.sorted()`.",
                    "`removeAt(0)` on an `ArrayList` repeatedly in a tight million-item loop? Switch to `kotlin.collections.ArrayDeque` for `O(1)` head removal.",
                ),
                exerciseTitle = "Swap & Prune Helper",
                exercisePrompt = "Write `swap(list: MutableList<String>, i: Int, j: Int)` swapping two elements safely if both indices are valid, returning `true` if swapped and `false` otherwise.",
                exerciseStarterCode = """
                    fun swap(list: MutableList<String>, i: Int, j: Int): Boolean {
                        // TODO
                        return false
                    }
                """,
                exerciseHint = "Check `if (i !in list.indices || j !in list.indices) return false` then swap with a temporary `val tmp = list[i]`.",
                exerciseSolution = """
                    fun swap(list: MutableList<String>, i: Int, j: Int): Boolean {
                        if (i !in list.indices || j !in list.indices) return false
                        val tmp = list[i]
                        list[i] = list[j]
                        list[j] = tmp
                        return true
                    }

                    fun main() {
                        val items = mutableListOf("First", "Second", "Third")
                        println("Swapped=${'$'}{swap(items, 0, 2)} -> ${'$'}items")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`MutableList` supports index overwrites, insertions, removals, and in-place sorting.",
                    "Imperative verbs (`sort()`, `shuffle()`) mutate in place; `-ed` forms (`sorted()`, `shuffled()`) return new lists.",
                    "Encapsulate `_items: MutableList` and publish `.toList()` snapshots.",
                ),
                references = listOf(
                    "Kotlin Docs: MutableList & Collection Write Operations",
                ),
                topics = listOf(
                    "In-Place Mutations" to "Using `add`, `set`, `removeAt`, `removeAll`, and `sort`.",
                    "Naming Conventions" to "Distinguishing mutating verbs (`sort`) from pure transforms (`sorted`).",
                    "Safe Encapsulation" to "Protecting internal `MutableList` state behind `.toList()` snapshots.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if you call `names.sorted()` on a `MutableList<String>` without assigning its result?",
                        options = listOf(
                            "`names` is sorted in place",
                            "`names` remains unchanged because `sorted()` returns a new `List`",
                            "Throws UnsupportedOperationException",
                            "`names` is reversed",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Past-participle `sorted()` leaves the receiver untouched and returns a newly allocated sorted `List`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `val x = mutableListOf(10, 20, 30); x.removeAt(1); println(x)` print?",
                        options = listOf("[20, 30]", "[10, 30]", "[10, 20]", "[10, 0, 30]"),
                        correctIndices = setOf(1),
                        explanation = "Index 1 (`20`) is removed and `30` shifts left to index 1.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `list[i] = value` requires `i` to already exist in `0 until list.size`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Operator `set` overwrites an existing slot and throws `IndexOutOfBoundsException` if `i == list.size`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all methods that mutate the receiver `MutableList` in place:",
                        options = listOf("sort()", "shuffle()", "reversed()", "removeAll { ... }"),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`reversed()` creates a new list without modifying the original; the others mutate in place.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why should a repository method return `_items.toList()` instead of `_items` directly?",
                        options = listOf(
                            "Prevents external callers or concurrent UI reads from observing mid-edit mutations",
                            "Makes random lookup O(log n)",
                            "Allows duplicates in a Set",
                            "Avoids using generics",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Defensive copying breaks aliasing between internal mutable buffers and external observers.",
                    ),
                ),
                previousLessonId = "kt-lesson-190",
                nextLessonId = "kt-lesson-192",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 5,
            title = "MutableList",
            description = "Perform in-place edits, distinguish sort vs sorted, and encapsulate mutable lists safely.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module06(): CourseModule {
        val modId = "kt-level-09-module-06"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-192",
                moduleId = modId,
                orderIndex = 6,
                title = "ArrayList",
                shortDescription = "Look inside `ArrayList`—Kotlin's default `mutableListOf()` backing store—dynamic array resizing, cache locality, and exact Big-O costs.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Explain how `ArrayList` stores elements inside a contiguous resizing array.",
                    "Compute why indexed reads (`list[i]`) are `O(1)` and tail `add()` is `O(1)` amortized.",
                    "Explain why front/middle insertion (`add(0, x)`) and `removeAt(0)` cost `O(n)`.",
                    "Pre-size large lists with `ArrayList<T>(expectedSize)` to eliminate resize reallocations.",
                ),
                introduction = """
                    In Kotlin on the JVM and standard implementations, calling `mutableListOf(...)` creates an `ArrayList`. Behind its simple interface sits one of computer science's most practical structures: a contiguous backing array that automatically grows whenever capacity runs out.
                    
                    Because elements sit side-by-side in memory, modern CPUs prefetch neighboring items into fast L1/L2 caches—making `ArrayList` outperform pointer-heavy structures on almost every sequential scan.
                """,
                theory = """
                    **Dynamic Array Growth Strategy**
                    An `ArrayList` tracks an internal backing array `elementData` (often initial capacity `10`) and a logical `size`:
                    • When `size < elementData.size`, appending at the end writes directly into `elementData[size++]` in `O(1)` time.
                    • When full, `ArrayList` allocates a new array ~`1.5x` larger (`old + (old shr 1)`), copies existing elements once (`O(n)`), and frees the old array. Across `n` appends, total copies sum to `< 2n`, giving **amortized `O(1)`** append cost!

                    **Concrete Big-O Cost Summary**
                    • `get(i)` / `set(i, v)`: **`O(1)`** (direct address arithmetic `base + i * pointerSize`).
                    • `add(v)` at end: **`O(1)` amortized**, **`O(n)` worst-case** on resize step.
                    • `add(0, v)` / `removeAt(0)`: **`O(n)`** because all `n` elements must shift by 1 slot.
                    • `contains(v)` / `indexOf(v)`: **`O(n)`** linear scan.
                """,
                definitions = listOf(
                    "ArrayList" to "Resizable contiguous-array implementation of `MutableList`, returned by `mutableListOf()` in Kotlin/JVM.",
                    "Amortized O(1)" to "Average constant cost per operation averaged over a long sequence even though rare resize steps take `O(n)`.",
                    "Capacity vs Size" to "`size` is the count of logical elements stored; `capacity` is the allocated backing array length.",
                ),
                syntax = """
                    val preallocated = ArrayList<String>(1_000) // avoids ~11 resize reallocations
                    val defaultBacked: MutableList<Int> = mutableListOf(1, 2, 3)
                """,
                syntaxSymbols = listOf(
                    "ArrayList<T>(initialCapacity)" to "Constructs an `ArrayList` pre-sized to avoid intermediate copies when count is known.",
                    "ensureCapacity(minCapacity)" to "JVM helper reserving backing capacity ahead of bulk `addAll` loops.",
                    "trimToSize()" to "Shrinks backing array down to `size` after bulk pruning.",
                ),
                codeTitle = "Pre-Sizing ArrayList & Observing Shift Costs",
                filePath = "src/main/kotlin/level09/m06/ArrayListInternals.kt",
                projectSetupNotes = "Pure Kotlin file comparing capacity sizing and positional cost characteristics.",
                sourceCode = """
                    package level09.m06

                    fun buildPreSizedLog(count: Int): List<String> {
                        val buffer = ArrayList<String>(count)
                        for (i in 0 until count) {
                            buffer.add("event-${'$'}i") // zero intermediate array reallocations
                        }
                        return buffer
                    }

                    fun main() {
                        val events = buildPreSizedLog(5)
                        println("Random O(1) read index 3: ${'$'}{events[3]}")

                        val mutable = events.toMutableList()
                        mutable.add(0, "PRIORITY-0") // O(n): shifts 5 existing elements right
                        println("After head insert: ${'$'}mutable")
                    }
                """,
                lineByLine = listOf(
                    "Instantiate `ArrayList<String>(count)` so the backing array fits all entries on first allocation.",
                    "Append `count` items sequentially with zero resize copies.",
                    "Read `events[3]` directly in constant `O(1)` time.",
                    "Demonstrate head insertion `add(0, ...)` and note the `O(n)` rightward element shift.",
                ),
                expectedOutput = """
                    Random O(1) read index 3: event-3
                    After head insert: [PRIORITY-0, event-0, event-1, event-2, event-3, event-4]
                """,
                androidExample = """
                    // Pre-size RecyclerView / LazyColumn mapped UI models when source count is known
                    val cards = ArrayList<LessonCardUi>(lessons.size).apply {
                        for (lesson in lessons) add(lesson.toCardUi())
                    }
                """,
                realWorldUseCase = "Mapping 10,000 database rows into UI models in a single pass with `ArrayList(rows.size)` avoids repeated array resizing and GC churn.",
                commonMistakes = listOf(
                    "Calling `list.add(0, item)` or `list.removeAt(0)` inside a loop over large datasets -> `O(n^2)` quadratic slowdown!",
                    "Using `ArrayList(n)` thinking `list[0]` is now valid—capacity is NOT `size` (`size` starts at `0`).",
                ),
                debuggingGuide = listOf(
                    "Profiler showing `Arrays.copyOf` hotspots? Pass an initial capacity `ArrayList(expectedSize)` or use `buildList(expectedSize) { ... }`.",
                    "UI frame drops on queue popping? Replace `arrayList.removeAt(0)` with `ArrayDeque.removeFirst()`.",
                ),
                exerciseTitle = "Preallocated Batch Mapper",
                exercisePrompt = "Write `squareAllPreSized(input: IntArray): List<Int>` returning an `ArrayList<Int>` pre-sized to `input.size` containing squared values.",
                exerciseStarterCode = """
                    fun squareAllPreSized(input: IntArray): List<Int> {
                        // TODO: allocate ArrayList with exact capacity and populate
                        return emptyList()
                    }
                """,
                exerciseHint = "Create `val out = ArrayList<Int>(input.size)`, loop over `input`, and `out.add(v * v)`.",
                exerciseSolution = """
                    fun squareAllPreSized(input: IntArray): List<Int> {
                        val out = ArrayList<Int>(input.size)
                        for (v in input) out.add(v * v)
                        return out
                    }

                    fun main() {
                        println(squareAllPreSized(intArrayOf(2, 4, 6)))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`ArrayList` backs `mutableListOf()` using a contiguous array with ~1.5x growth.",
                    "Random access (`O(1)`) and tail append (amortized `O(1)`) are fast; head/middle insert or delete is `O(n)`.",
                    "Pre-size with `ArrayList(capacity)` or `buildList(capacity)` when size is known.",
                ),
                references = listOf(
                    "Kotlin Stdlib: ArrayList & buildList(capacity)",
                ),
                topics = listOf(
                    "Contiguous Memory & Cache Locality" to "Why sequential `ArrayList` scans fly on modern CPUs.",
                    "Amortized Resizing" to "How `1.5x` growth achieves amortized `O(1)` append.",
                    "Pre-Sizing" to "Eliminating intermediate array allocations with initial capacity.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What concrete class is returned by `mutableListOf(1, 2, 3)` on Kotlin/JVM?",
                        options = listOf("java.util.LinkedList", "java.util.ArrayList", "kotlin.collections.ArrayDeque", "HashSet"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin's `mutableListOf()` creates an `ArrayList`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of `arrayList.removeAt(0)` on an `ArrayList` of `n` elements?",
                        options = listOf("O(1)", "O(log n)", "O(n)", "O(n log n)"),
                        correctIndices = setOf(2),
                        explanation = "Removing index 0 requires shifting all `n - 1` remaining elements one slot left -> `O(n)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `val list = ArrayList<Int>(50)` sets `list.size` to 50 filled with zeros.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `50` sets internal *capacity*, while `list.size` starts at `0`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which operations run in `O(1)` time (or amortized `O(1)`) on `ArrayList`?",
                        options = listOf(
                            "Reading `list[index]`",
                            "Overwriting `list[index] = value`",
                            "Appending at the end `list.add(value)`",
                            "Checking `list.contains(value)` on unsorted elements",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`contains` performs a linear `O(n)` scan; indexed access and tail append are `O(1)` (amortized).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When converting `100,000` records to a new `List`, how do you prevent `ArrayList` resize copies?",
                        options = listOf(
                            "Initialize with `ArrayList(records.size)` or `buildList(records.size)`",
                            "Switch to `LinkedList`",
                            "Call `trimToSize()` before adding",
                            "Sort the records first",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Specifying expected capacity allocates the final backing array once upfront.",
                    ),
                ),
                previousLessonId = "kt-lesson-191",
                nextLessonId = "kt-lesson-193",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 6,
            title = "ArrayList",
            description = "Understand contiguous resizing arrays, amortized O(1) append, O(n) shift trade-offs, and pre-sizing.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module07(): CourseModule {
        val modId = "kt-level-09-module-07"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-193",
                moduleId = modId,
                orderIndex = 7,
                title = "LinkedList and JVM Considerations",
                shortDescription = "Compare `java.util.LinkedList`'s JVM-only constraints and memory overhead against Kotlin Common's `ArrayDeque` and custom node structures.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Understand that `java.util.LinkedList` is JVM-specific and absent from Kotlin Common / Multiplatform stdlib.",
                    "Compare pointer-based node overhead and cache misses against `kotlin.collections.ArrayDeque`.",
                    "Know when `ArrayDeque` replaces `LinkedList` cleanly for FIFO queues, LIFO stacks, and head inserts.",
                    "Distinguish JVM interop `LinkedList` usage from our later custom educational SinglyLinkedList implementation.",
                ),
                introduction = """
                    Developers coming from Java often import `java.util.LinkedList` automatically whenever they need fast `addFirst()` or `removeFirst()`. In modern Kotlin, that reflex is usually a mistake for both portability and speed.
                    
                    First, `java.util.LinkedList` is **JVM-only**—it does not exist in `commonMain` Kotlin Multiplatform code. Second, on modern CPUs, pointer-chasing through heap-allocated doubly-linked nodes destroys cache locality and consumes ~3x–4x more memory per element than Kotlin's standard circular-buffer `kotlin.collections.ArrayDeque`.
                """,
                theory = """
                    **JVM-Only Limitation vs Kotlin Common Stdlib**
                    • `java.util.LinkedList<E>` lives in `java.util` and compiles **only on JVM/Android** (`kotlin.collections` provides no `LinkedList` class).
                    • `kotlin.collections.ArrayDeque<E>` ships inside the **common Kotlin standard library** (available on JVM, Android, Native/iOS, JS, and Wasm).

                    **Performance & Memory Reality Check**
                    • `java.util.LinkedList`: Allocates a heap `Node(item, next, prev)` object for every element (~32–40 bytes overhead per element plus GC pressure). Random `get(i)` is **`O(n)`**! Even sequential iteration jumps randomly across heap addresses (CPU cache misses).
                    • `kotlin.collections.ArrayDeque`: Uses a **circular contiguous array**. `addFirst`, `addLast`, `removeFirst`, `removeLast`, AND `get(i)` are all **`O(1)` amortized** with zero node wrapper allocations!

                    **When Would Linked Nodes Ever Be Used?**
                    Only when holding an active `ListIterator` in the middle of a massive list and doing constant `O(1)` mid-iterator splice/remove—or in educational exercises (`Module 35`) where building nodes teaches pointer mechanics for interviews and trees/graphs.
                """,
                definitions = listOf(
                    "java.util.LinkedList" to "JVM-only doubly-linked list implementing Java `List` and `Deque`; high per-node memory footprint and `O(n)` index access.",
                    "kotlin.collections.ArrayDeque" to "Kotlin's multiplatform circular-array double-ended queue delivering `O(1)` amortized head/tail operations and `O(1)` random access.",
                    "Cache Locality" to "Performance benefit when neighboring collection elements occupy adjacent memory bytes fetched together into CPU cache lines.",
                ),
                syntax = """
                    // Prefer Multiplatform Kotlin stdlib ArrayDeque over java.util.LinkedList:
                    val deque = ArrayDeque<String>()
                    deque.addFirst("Urgent")
                    deque.addLast("Standard")
                    val next = deque.removeFirst()

                    // JVM-only interop (not available in commonMain KMP):
                    // val jvmLinked = java.util.LinkedList<String>()
                """,
                syntaxSymbols = listOf(
                    "ArrayDeque<T>()" to "Multiplatform Kotlin `kotlin.collections.ArrayDeque` supporting fast ends & indexing.",
                    "addFirst / removeFirst" to "Amortized `O(1)` head enqueue/dequeue operations without pointer nodes.",
                    "java.util.LinkedList" to "JVM-only class; requires JVM target and suffers `O(n)` random indexing.",
                ),
                codeTitle = "Comparing Kotlin ArrayDeque vs JVM LinkedList Characteristics",
                filePath = "src/main/kotlin/level09/m07/ArrayDequeVsLinkedList.kt",
                projectSetupNotes = "Uses `kotlin.collections.ArrayDeque` for portability across all Kotlin targets while discussing JVM `java.util.LinkedList` interop.",
                sourceCode = """
                    package level09.m07

                    fun main() {
                        // Common Kotlin stdlib solution (JVM + Android + iOS + JS + Wasm)
                        val workQueue = ArrayDeque<String>()
                        workQueue.addLast("Job-1")
                        workQueue.addLast("Job-2")
                        workQueue.addFirst("Hotfix-0") // O(1) amortized, no node objects!

                        println("Front item O(1): ${'$'}{workQueue.first()}")
                        println("Random index [1] O(1): ${'$'}{workQueue[1]}")

                        while (workQueue.isNotEmpty()) {
                            println("Processed: ${'$'}{workQueue.removeFirst()}")
                        }

                        // JVM-specific note: java.util.LinkedList works ONLY on JVM targets
                        val jvmOnly = java.util.LinkedList(listOf("Legacy-A", "Legacy-B"))
                        println("JVM LinkedList (O(n) get(1)): ${'$'}{jvmOnly[1]}")
                    }
                """,
                lineByLine = listOf(
                    "Create `kotlin.collections.ArrayDeque<String>()`—zero `java.util` imports required for the core queue.",
                    "Enqueue normal work at the tail with `addLast` and inject urgent work at the head with `addFirst` in `O(1)`.",
                    "Demonstrate direct `O(1)` index lookup `workQueue[1]` (which would be `O(n)` on `LinkedList`).",
                    "Drain items via `removeFirst()` in FIFO order.",
                    "Show explicit `java.util.LinkedList` separately so you recognize its JVM-only dependency and `O(n)` `get(1)` trade-off.",
                ),
                expectedOutput = """
                    Front item O(1): Hotfix-0
                    Random index [1]: Job-1
                    Processed: Hotfix-0
                    Processed: Job-1
                    Processed: Job-2
                    JVM LinkedList (O(n) get(1)): Legacy-B
                """,
                androidExample = """
                    // Navigation backstack or recent undo buffer in ViewModel using multiplatform ArrayDeque
                    private val history = ArrayDeque<String>()
                    fun pushScreen(route: String) {
                        if (history.size >= 20) history.removeFirst()
                        history.addLast(route)
                    }
                """,
                realWorldUseCase = "Bounded sliding history buffers, BFS graph traversal queues, and work schedulers targeting Android + Kotlin Multiplatform without JVM-only dependencies.",
                commonMistakes = listOf(
                    "Writing `for (i in 0 until linkedList.size) sum += linkedList[i]` -> catastrophic `O(n^2)` loop because `LinkedList.get(i)` walks from head or tail every step!",
                    "Importing `java.util.LinkedList` into shared KMP domain modules -> breaks iOS/JS/Wasm compilation.",
                ),
                debuggingGuide = listOf(
                    "Unresolved reference `LinkedList` inside `commonMain`? Replace with `kotlin.collections.ArrayDeque`.",
                    "Slow `LinkedList` loop? Always iterate with `for (x in list)` (cursor) or switch to `ArrayList`/`ArrayDeque`.",
                ),
                exerciseTitle = "Porting LinkedList Queue to ArrayDeque",
                exercisePrompt = "Rewrite a queue snippet using `ArrayDeque<Int>` that maintains at most `limit = 3` most recent elements: adding `10, 20, 30, 40` evicts `10` cleanly.",
                exerciseStarterCode = """
                    fun recordRecent(events: List<Int>, limit: Int): List<Int> {
                        val window = ArrayDeque<Int>()
                        // TODO: maintain bounded window
                        return window.toList()
                    }
                """,
                exerciseHint = "Before `window.addLast(e)`, `if (window.size == limit) window.removeFirst()`.",
                exerciseSolution = """
                    fun recordRecent(events: List<Int>, limit: Int): List<Int> {
                        val window = ArrayDeque<Int>(limit)
                        for (e in events) {
                            if (window.size == limit) window.removeFirst()
                            window.addLast(e)
                        }
                        return window.toList()
                    }

                    fun main() {
                        println(recordRecent(listOf(10, 20, 30, 40), 3))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`java.util.LinkedList` is JVM-only, memory-heavy per node, and `O(n)` for random indexing.",
                    "`kotlin.collections.ArrayDeque` works in Common Kotlin with `O(1)` amortized front/back operations AND `O(1)` indexing.",
                    "Custom linked lists are best learned for pointer reasoning (covered in Module 35) rather than used via `java.util.LinkedList` in new Kotlin apps.",
                ),
                references = listOf(
                    "Kotlin Docs: ArrayDeque (kotlinlang.org/api/latest/jvm/stdlib/kotlin.collections/-array-deque/)",
                    "Josh Bloch quote on LinkedList vs ArrayDeque in real JVM workloads",
                ),
                topics = listOf(
                    "JVM-Only LinkedList Limitations" to "Missing KMP support, node allocation cost, and cache misses.",
                    "kotlin.collections.ArrayDeque" to "Circular-array design giving `O(1)` head, tail, and random index operations.",
                    "When Custom Nodes Matter" to "Understanding node structures educationally vs stdlib production choices.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Kotlin standard library class should normally replace `java.util.LinkedList` for queue/deque workloads?",
                        options = listOf("kotlin.collections.ArrayDeque", "HashSet", "IntArray", "Pair"),
                        correctIndices = setOf(0),
                        explanation = "`kotlin.collections.ArrayDeque` works across all KMP targets with lower memory overhead and faster cache locality.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `java.util.LinkedList` is available in Kotlin Multiplatform `commonMain` code.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `java.util.LinkedList` is a Java standard library class restricted to JVM/Android targets.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of calling `linkedList[n / 2]` on `java.util.LinkedList`?",
                        options = listOf("O(1)", "O(log n)", "O(n)", "O(1) amortized"),
                        correctIndices = setOf(2),
                        explanation = "`LinkedList` has no random-access array index and must traverse links step by step (`O(n)`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all advantages of `kotlin.collections.ArrayDeque` over `java.util.LinkedList`:",
                        options = listOf(
                            "Available in common Kotlin (multiplatform)",
                            "No wrapper `Node` object per element",
                            "O(1) random index read `deque[i]`",
                            "Automatically sorts elements on insert",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`ArrayDeque` preserves insertion order (not sorted) while delivering multiplatform support, contiguous storage, and `O(1)` indexing.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `for (i in 0 until linkedList.size) total += linkedList[i]` perform poorly?",
                        options = listOf(
                            "Each `linkedList[i]` re-walks nodes from the ends, turning the loop into O(n^2)",
                            "It throws ConcurrentModificationException",
                            "`linkedList.size` takes O(n) time",
                            "Kotlin forbids index operators on LinkedList",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Repeated `O(n)` index traversal inside an `n`-step loop causes `O(n^2)` time.",
                    ),
                ),
                previousLessonId = "kt-lesson-192",
                nextLessonId = "kt-lesson-194",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 7,
            title = "LinkedList and JVM Considerations",
            description = "Understand java.util.LinkedList JVM-only constraints vs multiplatform ArrayDeque and pointer trade-offs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module08(): CourseModule {
        val modId = "kt-level-09-module-08"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-194",
                moduleId = modId,
                orderIndex = 8,
                title = "Set Interface",
                shortDescription = "Model unique mathematical sets in Kotlin (`Set<T>` / `MutableSet<T>`), perform union/intersect/subtract operations, and enforce `equals`/`hashCode` contracts.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Explain Kotlin's `Set<T>` uniqueness guarantee and order-insensitive `==` equality.",
                    "Compute set `union`, `intersect`, and `subtract` cleanly with stdlib infix operators.",
                    "Understand why `MutableSet` requires stable `equals` and `hashCode` implementations on stored objects.",
                    "Choose `setOf()` (which preserves insertion order via `LinkedHashSet`) vs `hashSetOf()`.",
                ),
                introduction = """
                    Whenever duplicates have no meaning—user roles, visited graph nodes, feature flags, or granted permissions—modeling them as a `List` forces defensive deduplication everywhere. A `Set<T>` encodes uniqueness directly in the data structure.
                    
                    Kotlin enriches `Set<T>` with expressive mathematical operators (`union`, `intersect`, `subtract`) and defaults `setOf(...)` to `LinkedHashSet` so iteration order stays deterministic.
                """,
                theory = """
                    **Set Equality & Hashing Contract**
                    Two `Set` instances are equal (`setA == setB`) whenever they have the same size and every element in `setA` exists in `setB`, **regardless of iteration order**: `setOf(1, 2) == setOf(2, 1)` is `true`!

                    **Algebraic Set Operators**
                    • `a union b` (or `a + b`): All unique elements present in either `a` or `b`.
                    • `a intersect b`: Elements present in *both* `a` and `b`.
                    • `a subtract b` (or `a - b`): Elements in `a` that do *not* appear in `b`.

                    **Why `data class` Shines Inside Sets**
                    Custom classes without overridden `equals`/`hashCode` inherit reference identity from `Any`, causing two distinct `Tag("kt")` objects to be treated as different entries! Using `data class Tag(val name: String)` generates structural `equals` and `hashCode` automatically.
                """,
                definitions = listOf(
                    "Set<E>" to "Read-only collection guaranteeing no two elements satisfy `e1 == e2`.",
                    "union / intersect / subtract" to "Standard Kotlin infix functions returning new `Set` results for set algebra.",
                    "Mutable Key Hazard" to "Mutating a property used in `hashCode()` after inserting an element into a `Set` traps the element in the wrong hash bucket.",
                ),
                syntax = """
                    val required = setOf("CAMERA", "INTERNET", "AUDIO")
                    val granted = setOf("INTERNET", "AUDIO")
                    val missing = required subtract granted    // {"CAMERA"}
                    val active = required intersect granted    // {"INTERNET", "AUDIO"}
                """,
                syntaxSymbols = listOf(
                    "union" to "Infix operator producing all distinct elements from both collections.",
                    "intersect" to "Infix operator producing common elements.",
                    "subtract" to "Infix operator removing right-hand elements from left-hand set.",
                    "add(x): Boolean" to "On `MutableSet`, returns `true` only if `x` was newly inserted (not already present).",
                ),
                codeTitle = "Permission Reconciliation Using Set Algebra",
                filePath = "src/main/kotlin/level09/m08/SetAlgebraDemo.kt",
                projectSetupNotes = "Pure Kotlin file illustrating order-insensitive set equality and infix set algebra.",
                sourceCode = """
                    package level09.m08

                    data class FeatureFlag(val key: String)

                    fun main() {
                        val baseline = setOf(FeatureFlag("offline_mode"), FeatureFlag("dark_theme"))
                        val beta = setOf(FeatureFlag("dark_theme"), FeatureFlag("ai_search"))

                        val combined = baseline union beta
                        val shared = baseline intersect beta
                        val onlyBeta = beta subtract baseline

                        println("Equal regardless of order: ${'$'}{setOf(1, 2, 3) == setOf(3, 1, 2)}")
                        println("Union (${'$'}{combined.size}): ${'$'}{combined.map { it.key }}")
                        println("Intersect: ${'$'}{shared.map { it.key }}")
                        println("Only Beta: ${'$'}{onlyBeta.map { it.key }}")
                    }
                """,
                lineByLine = listOf(
                    "Model `FeatureFlag` as an immutable `data class` so `equals` and `hashCode` derive from `key`.",
                    "Define `baseline` and `beta` feature flag sets.",
                    "Compute `union`, `intersect`, and `subtract` cleanly using infix calls.",
                    "Verify order-insensitive equality on `setOf(1, 2, 3) == setOf(3, 1, 2)`.",
                ),
                expectedOutput = """
                    Equal regardless of order: true
                    Union (3): [offline_mode, dark_theme, ai_search]
                    Intersect: [dark_theme]
                    Only Beta: [ai_search]
                """,
                androidExample = """
                    // Compute newly granted vs revoked permissions cleanly in Activity/ViewModel
                    val newlyGranted = currentGranted subtract previousGranted
                    val revoked = previousGranted subtract currentGranted
                """,
                realWorldUseCase = "Permission diffing, search tag filtering, role-based access control checks, and syncing local vs remote IDs via `remoteIds subtract localIds`.",
                commonMistakes = listOf(
                    "Storing plain classes (without `data class` or `equals`/`hashCode`) in a `Set` and wondering why duplicates are not rejected.",
                    "Using `var` properties inside `data class` keys inserted into a `MutableSet` and mutating them later -> broken `contains` lookup!",
                ),
                debuggingGuide = listOf(
                    "`set.add(item)` succeeded twice for identical values? Check if the class lacks `equals`/`hashCode` overrides.",
                    "`set.contains(item)` returns `false` even though item prints inside `set`? A property participating in `hashCode` was mutated after insertion.",
                ),
                exerciseTitle = "Delta Sync Calculator",
                exercisePrompt = "Given `localIds = setOf(1, 2, 3, 4)` and `serverIds = setOf(3, 4, 5, 6)`, print `toDownload` (on server but not local) and `toDelete` (on local but not server).",
                exerciseStarterCode = """
                    fun main() {
                        val localIds = setOf(1, 2, 3, 4)
                        val serverIds = setOf(3, 4, 5, 6)
                        // TODO: compute toDownload and toDelete
                    }
                """,
                exerciseHint = "`serverIds subtract localIds` gives items to download; `localIds subtract serverIds` gives items to delete.",
                exerciseSolution = """
                    fun main() {
                        val localIds = setOf(1, 2, 3, 4)
                        val serverIds = setOf(3, 4, 5, 6)
                        val toDownload = serverIds subtract localIds
                        val toDelete = localIds subtract serverIds
                        println("Download=${'$'}toDownload, Delete=${'$'}toDelete")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`Set<T>` prevents duplicate values and checks equality independently of iteration order.",
                    "Infix `union`, `intersect`, and `subtract` express collection diffs concisely.",
                    "Always keep elements stored in hash-based sets immutable with proper `equals`/`hashCode`.",
                ),
                references = listOf(
                    "Kotlin Docs: Set-specific Operations (kotlinlang.org/docs/set-operations.html)",
                ),
                topics = listOf(
                    "Uniqueness & Equality" to "Order-insensitive structural set equality.",
                    "Set Algebra" to "Using `union`, `intersect`, and `subtract` for concise diffs.",
                    "Element Contracts" to "Why immutable `data class` values make safe `Set` elements.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `setOf(1, 2, 3) intersect setOf(3, 4, 1)` produce?",
                        options = listOf("[1, 2, 3, 4]", "[1, 3]", "[2]", "[4]"),
                        correctIndices = setOf(1),
                        explanation = "`intersect` keeps elements present in both sets: `{1, 3}`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `setOf(\"a\", \"b\") == setOf(\"b\", \"a\")` evaluates to `true`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Two sets are equal if they contain the exact same elements regardless of order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if `val s = mutableSetOf(\"kt\"); println(s.add(\"kt\"))` runs?",
                        options = listOf("Prints true", "Prints false", "Throws DuplicateKeyException", "Adds a second \"kt\""),
                        correctIndices = setOf(1),
                        explanation = "`MutableSet.add` returns `false` when an equal element is already present.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all practices that keep `Set<T>` lookup reliable:",
                        options = listOf(
                            "Use `data class` or explicitly implement `equals` + `hashCode` consistently",
                            "Keep fields contributing to `hashCode` immutable (`val`)",
                            "Mutate `hashCode` fields after insertion to re-index automatically",
                            "Use `union` / `subtract` for non-mutating set diffs",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Mutating `hashCode` fields after insertion corrupts bucket placement rather than re-indexing.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which operator computes elements in `required` missing from `available`?",
                        options = listOf(
                            "required subtract available",
                            "required union available",
                            "required intersect available",
                            "available subtract required",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`A subtract B` keeps items in `A` that are absent from `B`.",
                    ),
                ),
                previousLessonId = "kt-lesson-193",
                nextLessonId = "kt-lesson-195",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 8,
            title = "Set Interface",
            description = "Use Set uniqueness, order-insensitive equality, set algebra operators, and immutable hashable elements.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
