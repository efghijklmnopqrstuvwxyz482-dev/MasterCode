package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level9ContentPart2 {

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
        val modId = "kt-level-09-module-09"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-195",
                moduleId = modId,
                orderIndex = 9,
                title = "HashSet",
                shortDescription = "Achieve `O(1)` average membership checks using `HashSet`, understand bucket hashing and load factors, and build Practical Program 4: Duplicate Removal using Set.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Understand how `HashSet` hashes elements into buckets for `O(1)` average lookup, insert, and delete.",
                    "Explain why `HashSet` makes zero guarantees about iteration order.",
                    "Compare `hashSetOf()` (`HashSet`) vs `mutableSetOf()` (`LinkedHashSet`).",
                    "Build Practical Program 4: Duplicate Removal using Set across messy input streams.",
                ),
                introduction = """
                    Checking `x in largeList` scans elements one by one (`O(n)`). When you repeat that check across `n` inputs, runtime explodes into `O(n^2)`.
                    
                    `HashSet<T>` eliminates linear scanning by computing each element's `hashCode()` to jump directly to one memory bucket in **`O(1)` average time**—giving you lightning-fast deduplication and membership testing when insertion order isn't required.
                """,
                theory = """
                    **How HashSet Lookup Works Under the Hood**
                    1. Compute `hashCode()` of the candidate element `e`.
                    2. Map the hash to a bucket slot `bucket = spread(hash) and (capacity - 1)`.
                    3. Only compare `e == existing` for the tiny number of items inside that single bucket.
                    When `hashCode` distributes evenly and load factor stays below `0.75`, average bucket depth is `< 1`, yielding **`O(1)`** average `add`, `remove`, and `contains`!

                    **Load Factor & Worst Case**
                    • Default load factor `0.75` doubles capacity and rehashes once `size > capacity * 0.75`.
                    • Poor `hashCode()` returning a constant forces all items into one bucket (`O(n)` lookup, or `O(log n)` in balanced tree bins on modern JVM).

                    **HashSet vs LinkedHashSet Memory Footprint**
                    `hashSetOf(...)` returns a plain `HashSet` with no prev/next order links—slightly leaner in memory when element order doesn't matter.
                """,
                definitions = listOf(
                    "HashSet<E>" to "Unordered hash-table-backed `MutableSet` providing `O(1)` average lookup, insertion, and deletion.",
                    "Hash Collision" to "Two distinct elements mapping into the same bucket index, resolved via bucket chaining or tree bins.",
                    "Load Factor" to "Ratio `size / capacity` (default `0.75`) triggering internal table expansion and rehashing.",
                ),
                syntax = """
                    val fastLookup = hashSetOf("alpha", "beta", "gamma")
                    val added = fastLookup.add("beta") // false
                    val deduped: Set<Int> = hashSetOf(4, 1, 4, 2, 1)
                """,
                syntaxSymbols = listOf(
                    "hashSetOf(...)" to "Creates an unordered `HashSet` with minimal per-element overhead.",
                    "HashSet<T>(capacity)" to "Pre-sizes hash buckets to reduce rehashing passes.",
                    "HashSet(collection)" to "Deduplicates an existing collection in `O(n)` average time.",
                ),
                codeTitle = "Practical Program 4 — Duplicate Removal using Set",
                filePath = "src/main/kotlin/level09/m09/DuplicateRemovalProgram.kt",
                projectSetupNotes = "Practical Program 4: demonstrates unordered O(1) HashSet vs order-preserving deduplication across dirty imports.",
                sourceCode = """
                    package level09.m09

                    data class DeduplicationReport(
                        val originalCount: Int,
                        val uniqueCount: Int,
                        val duplicatesRemoved: Int,
                        val uniqueEmails: List<String>,
                    )

                    fun deduplicateNormalizedEmails(rawEmails: List<String>): DeduplicationReport {
                        val seen = hashSetOf<String>()
                        val cleanOrdered = mutableListOf<String>()

                        for (raw in rawEmails) {
                            val normalized = raw.trim().lowercase()
                            if (normalized.isNotEmpty() && seen.add(normalized)) {
                                cleanOrdered.add(normalized)
                            }
                        }

                        return DeduplicationReport(
                            originalCount = rawEmails.size,
                            uniqueCount = cleanOrdered.size,
                            duplicatesRemoved = rawEmails.size - cleanOrdered.size,
                            uniqueEmails = cleanOrdered,
                        )
                    }

                    fun main() {
                        val incoming = listOf(
                            " Ada@Example.com ",
                            "grace@example.com",
                            "ada@example.com",
                            "linus@example.com",
                            "GRACE@EXAMPLE.COM",
                            "margaret@example.com"
                        )
                        val report = deduplicateNormalizedEmails(incoming)
                        println("Original=${'$'}{report.originalCount}, Unique=${'$'}{report.uniqueCount}, Removed=${'$'}{report.duplicatesRemoved}")
                        println("Clean emails: ${'$'}{report.uniqueEmails}")
                    }
                """,
                lineByLine = listOf(
                    "Define `DeduplicationReport` summarizing total inputs, unique survivors, and dropped count.",
                    "Use `seen = hashSetOf<String>()` for `O(1)` duplicate detection without retaining extra node links in the seen tracker.",
                    "Normalize whitespace and casing (`trim().lowercase()`) before testing `seen.add(normalized)`.",
                    "Only append to `cleanOrdered` when `seen.add(...)` returns `true` (first occurrence).",
                    "Return summary metrics and clean ordered survivors in a single `O(n)` pass.",
                ),
                expectedOutput = """
                    Original=6, Unique=4, Removed=2
                    Clean emails: [ada@example.com, grace@example.com, linus@example.com, margaret@example.com]
                """,
                androidExample = """
                    // O(1) blocked-user filter before rendering comments in Compose LazyColumn
                    val blockedIds = hashSetOf("user-91", "user-44")
                    val visibleComments = allComments.filterNot { it.authorId in blockedIds }
                """,
                realWorldUseCase = "Practical Program 4 pattern powers CSV import cleaners, push-notification recipient deduplicators, and Graph/BFS `visited` sets.",
                commonMistakes = listOf(
                    "Relying on `HashSet` iteration order in UI tests—element order depends on hash codes and capacity and can shift after additions.",
                    "Checking `if (!seen.contains(x)) seen.add(x)` instead of the cleaner single lookup `if (seen.add(x))`.",
                ),
                debuggingGuide = listOf(
                    "Flaky test asserting `HashSet.toList()` order? Switch to `linkedSetOf` (`mutableSetOf`) or sort explicitly before asserting.",
                    "Slow `HashSet` with custom class keys? Inspect `hashCode()` to ensure distinct fields contribute properly.",
                ),
                exerciseTitle = "Find All Duplicate Elements",
                exercisePrompt = "Write `findDuplicates(nums: List<Int>): Set<Int>` using two `hashSetOf()` sets to return only numbers appearing more than once.",
                exerciseStarterCode = """
                    fun findDuplicates(nums: List<Int>): Set<Int> {
                        // TODO
                        return emptySet()
                    }
                """,
                exerciseHint = "`val seen = hashSetOf<Int>(); val dups = hashSetOf<Int>()` — if `!seen.add(n)` then `dups.add(n)`.",
                exerciseSolution = """
                    fun findDuplicates(nums: List<Int>): Set<Int> {
                        val seen = hashSetOf<Int>()
                        val dups = hashSetOf<Int>()
                        for (n in nums) {
                            if (!seen.add(n)) dups.add(n)
                        }
                        return dups
                    }

                    fun main() {
                        println(findDuplicates(listOf(1, 2, 3, 2, 4, 3, 5)))
                    }
                """,
                miniProject = "Practical Program 4 (Duplicate Removal using Set): Extend `deduplicateNormalizedEmails` to also emit the list of rejected duplicate inputs paired with their occurrence count.",
                summary = listOf(
                    "`HashSet` delivers `O(1)` average `add`, `remove`, and `contains` with no guaranteed iteration order.",
                    "`seen.add(x)` tests and inserts in a single hash lookup.",
                    "Pre-size large `HashSet` instances and always keep element `hashCode` stable.",
                ),
                references = listOf(
                    "Kotlin Docs: hashSetOf & HashSet Behavior",
                ),
                topics = listOf(
                    "Hash Buckets & Load Factor" to "How `hashCode()` drives `O(1)` average membership lookup.",
                    "Unordered Semantics" to "Why `HashSet` offers no positional or insertion-order stability.",
                    "Practical Program 4" to "Single-pass `O(n)` duplicate removal using `HashSet`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the average time complexity of `contains` on a `HashSet` with a good `hashCode()`?",
                        options = listOf("O(1)", "O(log n)", "O(n)", "O(n^2)"),
                        correctIndices = setOf(0),
                        explanation = "Direct bucket indexing yields `O(1)` average membership lookup.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `hashSetOf(\"z\", \"a\", \"m\")` is guaranteed to iterate in insertion order `z, a, m`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `HashSet` order depends on internal bucket slots; use `linkedSetOf` / `mutableSetOf` for insertion order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `val s = hashSetOf(1, 2); println(s.add(2))`, what is printed?",
                        options = listOf("true", "false", "2", "1"),
                        correctIndices = setOf(1),
                        explanation = "`2` already exists in `s`, so `add(2)` returns `false`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which properties hold for a custom `data class User(val id: Int)` stored in a `HashSet`?",
                        options = listOf(
                            "Equal objects must return equal `hashCode()`",
                            "`hashCode` properties should remain immutable while stored",
                            "Unequal objects are forbidden from ever having the same `hashCode()`",
                            "`hashCode()` buckets speed up `contains` checks",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Hash collisions (unequal objects sharing a hash code) are legal and handled via bucket checks, though rarer collisions keep lookup `O(1)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `deduplicateNormalizedEmails` check `if (seen.add(normalized))` instead of `!seen.contains(normalized)` + `seen.add(normalized)`?",
                        options = listOf(
                            "Performs one hash lookup instead of two and reads cleaner",
                            "Avoids normalizing whitespace",
                            "Sorts elements alphabetically",
                            "Works only on `HashSet<Int>`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`MutableSet.add` returns `true` iff the item wasn't already present, combining check + insert into one step.",
                    ),
                ),
                previousLessonId = "kt-lesson-194",
                nextLessonId = "kt-lesson-196",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 9,
            title = "HashSet",
            description = "Use HashSet for O(1) average lookup and build Practical Program 4: Duplicate Removal using Set.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module10(): CourseModule {
        val modId = "kt-level-09-module-10"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-196",
                moduleId = modId,
                orderIndex = 10,
                title = "LinkedHashSet",
                shortDescription = "Preserve deterministic insertion order alongside `O(1)` hash lookup using `LinkedHashSet`—the default implementation behind `setOf()` and `mutableSetOf()`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Explain how `LinkedHashSet` pairs a hash table with a doubly-linked insertion chain.",
                    "Know that Kotlin's `setOf(...)`, `mutableSetOf(...)`, and `linkedSetOf(...)` all return `LinkedHashSet` on JVM.",
                    "Understand what happens when a duplicate is re-inserted into `LinkedHashSet` (order does NOT move).",
                    "Choose between `hashSetOf()` and `linkedSetOf()` cleanly.",
                ),
                introduction = """
                    Many beginners are surprised that `println(setOf("C", "A", "B"))` consistently prints `[C, A, B]` in Kotlin. Unlike a raw `HashSet`, Kotlin's `setOf()` and `mutableSetOf()` default to **`LinkedHashSet`** so iteration stays deterministic across runs and platforms.
                    
                    `LinkedHashSet` combines two structures internally: hash buckets for `O(1)` average `contains`, plus hidden `before`/`after` pointers threading items in exact insertion order.
                """,
                theory = """
                    **How LinkedHashSet Preserves Order**
                    Each entry stored in `LinkedHashSet` sits inside a hash bucket *and* belongs to an ordered doubly-linked list maintained from oldest inserted element to newest:
                    • `add(x)`: If `x` is new, appends it to the tail of the order chain (`O(1)`). If `x` is already present, `add(x)` returns `false` and **leaves its original position unchanged**.
                    • `remove(x)`: Unlinks the node cleanly in `O(1)` without breaking chain order.

                    **When to Pick LinkedHashSet vs HashSet**
                    • Pick **`mutableSetOf()` / `linkedSetOf()`** (default) whenever deterministic UI rendering, logging, or `toList()` ordering matters (e.g., `list.distinct()` uses a `LinkedHashSet` internally!).
                    • Pick **`hashSetOf()`** strictly in tight memory-sensitive lookups where element order is completely irrelevant.
                """,
                definitions = listOf(
                    "LinkedHashSet<E>" to "A `HashSet` subclass maintaining a doubly-linked chain across all entries to guarantee insertion-order iteration.",
                    "linkedSetOf(...)" to "Explicit Kotlin stdlib factory returning a `LinkedHashSet` (same backing class as `mutableSetOf(...)`).",
                ),
                syntax = """
                    val tags = linkedSetOf("kotlin", "compose", "kotlin", "room")
                    println(tags) // [kotlin, compose, room] — order preserved!
                """,
                syntaxSymbols = listOf(
                    "linkedSetOf(...)" to "Explicitly documents that insertion order is required.",
                    "mutableSetOf(...)" to "Also creates a `LinkedHashSet` on Kotlin/JVM.",
                    "distinct()" to "Stdlib extension internally using a `HashSet` while emitting items in first-seen order.",
                ),
                codeTitle = "Deterministic Search History with LinkedHashSet",
                filePath = "src/main/kotlin/level09/m10/LinkedHashSetDemo.kt",
                projectSetupNotes = "Pure Kotlin file showing order retention and move-to-front refresh pattern.",
                sourceCode = """
                    package level09.m10

                    fun main() {
                        val recentTopics = linkedSetOf("Variables", "Functions", "Classes")
                        val reAdded = recentTopics.add("Variables") // false; keeps position 0!
                        println("After duplicate add (reAdded=${'$'}reAdded): ${'$'}recentTopics")

                        // Explicit move-to-end when refreshing recency:
                        recentTopics.remove("Variables")
                        recentTopics.add("Variables")
                        println("After remove+add refresh: ${'$'}recentTopics")
                    }
                """,
                lineByLine = listOf(
                    "Populate `linkedSetOf` with three ordered topics.",
                    "Re-add `\"Variables\"`; observe `add` returns `false` and keeps `Variables` at the front.",
                    "Remove `\"Variables\"` first and re-add to move it cleanly to the end in `O(1)`.",
                ),
                expectedOutput = """
                    After duplicate add (reAdded=false): [Variables, Functions, Classes]
                    After remove+add refresh: [Functions, Classes, Variables]
                """,
                androidExample = """
                    // Preserve user tag selection order in UI filter chips without duplicates
                    val selectedFilters = linkedSetOf<String>()
                """,
                realWorldUseCase = "Breadcrumb filter bars, deduplicating search queries while preserving most-recent order, and deterministic serialization outputs.",
                commonMistakes = listOf(
                    "Expecting `linkedSet.add(existing)` to move `existing` to the end—you must `remove(existing)` first if you want recency reordering.",
                ),
                debuggingGuide = listOf(
                    "Item stayed at its old position after `set.add(item)`? Call `set.remove(item); set.add(item)`.",
                ),
                exerciseTitle = "Keep First Seen Deduplicator",
                exercisePrompt = "Write `dedupePreserveOrder(items: List<String>): List<String>` using `linkedSetOf()` directly (without calling `.distinct()`).",
                exerciseStarterCode = """
                    fun dedupePreserveOrder(items: List<String>): List<String> {
                        // TODO
                        return emptyList()
                    }
                """,
                exerciseHint = "Create `val set = linkedSetOf<String>(); set.addAll(items); return set.toList()`.",
                exerciseSolution = """
                    fun dedupePreserveOrder(items: List<String>): List<String> {
                        val set = linkedSetOf<String>()
                        set.addAll(items)
                        return set.toList()
                    }

                    fun main() {
                        println(dedupePreserveOrder(listOf("b", "a", "b", "c", "a")))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`LinkedHashSet` merges `O(1)` hash lookup with insertion-order iteration.",
                    "`setOf()`, `mutableSetOf()`, and `linkedSetOf()` share `LinkedHashSet` semantics in Kotlin.",
                    "Re-adding an already present element leaves its existing position intact.",
                ),
                references = listOf(
                    "Kotlin Docs: Set & LinkedHashSet Defaults",
                ),
                topics = listOf(
                    "Hash + Linked Chain Architecture" to "How `LinkedHashSet` tracks insertion order in `O(1)` per insert/delete.",
                    "Kotlin Default Choice" to "Why `setOf()` and `mutableSetOf()` return `LinkedHashSet`.",
                    "Reinsertion Semantics" to "Why duplicates don't shift position automatically.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which concrete implementation does `mutableSetOf(1, 2, 3)` create on Kotlin/JVM?",
                        options = listOf("HashSet", "LinkedHashSet", "TreeSet", "ArrayList"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin's `mutableSetOf()` returns a `LinkedHashSet` to preserve insertion order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints for `val s = linkedSetOf(10, 20, 30); s.add(10); println(s)`?",
                        options = listOf("[20, 30, 10]", "[10, 20, 30]", "[10, 20, 30, 10]", "Throws IllegalStateException"),
                        correctIndices = setOf(1),
                        explanation = "`10` is already in the set, so `add(10)` returns `false` and leaves `[10, 20, 30]` untouched.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `LinkedHashSet.contains(x)` runs in `O(n)` because of the linked list.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `contains(x)` uses the internal hash table (`O(1)` average); the linked list is only walked during iteration.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "When should you prefer `linkedSetOf()` / `mutableSetOf()` over `hashSetOf()`?",
                        options = listOf(
                            "When UI chip display order should match selection order",
                            "When golden snapshot tests expect repeatable print order",
                            "When elements must always stay sorted alphabetically",
                            "When `O(1)` membership lookup + deterministic order are both helpful",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Alphabetical/comparator sorting requires a `SortedSet`/`TreeSet` or explicit `.sorted()`, not `LinkedHashSet`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How do you move an existing item `x` to the tail of a `LinkedHashSet`?",
                        options = listOf("s.remove(x); s.add(x)", "s.add(x)", "s.set(0, x)", "s.sort()"),
                        correctIndices = setOf(0),
                        explanation = "Removing first unlinks `x` from its old position so `add(x)` appends it at the tail.",
                    ),
                ),
                previousLessonId = "kt-lesson-195",
                nextLessonId = "kt-lesson-197",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 10,
            title = "LinkedHashSet",
            description = "Preserve insertion order with O(1) hash lookup using LinkedHashSet and linkedSetOf().",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module11(): CourseModule {
        val modId = "kt-level-09-module-11"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-197",
                moduleId = modId,
                orderIndex = 11,
                title = "SortedSet and TreeSet",
                shortDescription = "Maintain elements in continuous sorted order (`O(log n)`) via `sortedSetOf()`, `TreeSet` range queries, and understand JVM vs multiplatform tradeoffs.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Maintain dynamically sorted unique elements via Kotlin's `sortedSetOf(...)` (backed by `java.util.TreeSet` on JVM).",
                    "Supply a custom `Comparator` to `sortedSetOf(comparator, ...)`.",
                    "Use `TreeSet` / `NavigableSet` range queries (`first()`, `last()`, `higher()`, `lower()`, `subSet()`).",
                    "Know the JVM-specific nature of `sortedSetOf` / `TreeSet` and when `.toSet().sorted()` is preferable in pure KMP.",
                ),
                introduction = """
                    Hash-based sets optimize equality checks (`O(1)`), not ordering. Whenever your domain needs elements kept *continuously sorted* under streaming insertions—like leaderboards, event timestamps, or autocomplete prefixes—you need a balanced search tree (`SortedSet` / `TreeSet`).
                    
                    Because `java.util.TreeSet` is a Red-Black Tree on the JVM, Kotlin exposes `sortedSetOf(...)` inside `kotlin.collections` for JVM targets while relying on `.distinct().sorted()` for portable KMP code when streaming range queries aren't needed.
                """,
                theory = """
                    **Red-Black Tree Complexity (`TreeSet`)**
                    • `add`, `remove`, `contains`: **`O(log n)`** (tree height remains balanced at `<= 2 * log2(n + 1)`).
                    • `first()` / `last()`: **`O(log n)`** min and max extraction.
                    • Ordered iteration (`for (x in sortedSet)`): **`O(n)`** in ascending comparator order!

                    **Equality via `compareTo` vs `equals`!**
                    CRITICAL TRAP: `TreeSet` checks uniqueness using **`compareTo == 0`** (or `Comparator.compare == 0`), *not* `equals`! If a comparator compares only by `score`, adding a second player with the *same score* gets rejected as a duplicate unless you tie-break by `id` (`compareBy<Player> { it.score }.thenBy { it.id }`).

                    **JVM Scope Note**
                    `sortedSetOf(...)` and `java.util.TreeSet` compile under Kotlin/JVM and Android; in pure KMP `commonMain`, maintain a sorted list or custom BST (covered in Module 37).
                """,
                definitions = listOf(
                    "SortedSet / TreeSet" to "Balanced Red-Black tree set maintaining elements in natural or `Comparator` order with `O(log n)` operations.",
                    "Comparator Tie-Breaker" to "Secondary `.thenBy { it.id }` comparison preventing distinct items with equal primary fields from colliding as duplicates.",
                    "NavigableSet" to "JVM `SortedSet` extension supporting `ceiling`, `floor`, `higher`, `lower`, and range `subSet` queries.",
                ),
                syntax = """
                    val sorted = sortedSetOf(42, 10, 25, 10) // [10, 25, 42]
                    val custom = sortedSetOf(compareBy<Player> { -it.score }.thenBy { it.name })
                """,
                syntaxSymbols = listOf(
                    "sortedSetOf(...)" to "JVM Kotlin factory returning a `java.util.TreeSet`.",
                    "compareBy { ... }.thenBy { ... }" to "Multi-field comparator avoiding accidental equality collisions.",
                    "subSet(from, to)" to "Returns range `[from, to)` view in sorted order.",
                ),
                codeTitle = "Ranked Leaderboard & Range Lookup Using SortedSet",
                filePath = "src/main/kotlin/level09/m11/SortedSetDemo.kt",
                projectSetupNotes = "Kotlin/JVM file showcasing `sortedSetOf` with tie-broken comparator and `NavigableSet` range queries.",
                sourceCode = """
                    package level09.m11

                    data class PlayerScore(val id: String, val score: Int)

                    fun main() {
                        val byScoreDesc = compareByDescending<PlayerScore> { it.score }
                            .thenBy { it.id } // Crucial tie-breaker so equal scores don't collide!

                        val leaderboard = sortedSetOf(
                            byScoreDesc,
                            PlayerScore("ada", 950),
                            PlayerScore("grace", 950),
                            PlayerScore("linus", 880)
                        )

                        println("Sorted leaderboard (${'$'}{leaderboard.size}):")
                        leaderboard.forEach { println("  ${'$'}{it.id}: ${'$'}{it.score}") }
                        println("Top player: ${'$'}{leaderboard.first()}")

                        // NavigableSet range query on integer timestamps
                        val timestamps = java.util.TreeSet(listOf(100, 250, 400, 650, 900))
                        println("Window [200..700): ${'$'}{timestamps.subSet(200, 700)}")
                        println("Next timestamp > 250: ${'$'}{timestamps.higher(250)}")
                    }
                """,
                lineByLine = listOf(
                    "Chain `compareByDescending` with `.thenBy { it.id }` so two players scoring `950` remain distinct in the tree.",
                    "Initialize `sortedSetOf(byScoreDesc, ...)` (returns `TreeSet` on JVM).",
                    "Verify both `950`-score entries survive and sort alphabetically (`ada` before `grace`), followed by `linus`.",
                    "Use `TreeSet` directly to invoke `subSet(200, 700)` and `higher(250)` in `O(log n)` time.",
                ),
                expectedOutput = """
                    Sorted leaderboard (3):
                      ada: 950
                      grace: 950
                      linus: 880
                    Top player: PlayerScore(id=ada, score=950)
                    Window [200..700): [250, 400, 650]
                    Next timestamp > 250: 400
                """,
                androidExample = """
                    // Alphabetical sticky-section headers built cleanly on Android JVM
                    val sectionLetters = sortedSetOf<Char>().apply {
                        contacts.forEach { add(it.name.first().uppercaseChar()) }
                    }
                """,
                realWorldUseCase = "Event scheduling timelines (`higher`/`ceiling` next alarm lookup), real-time sliding leaderboards, and sorted index ranges.",
                commonMistakes = listOf(
                    "Forgetting `.thenBy { it.id }` in a custom `TreeSet` comparator -> silently drops items whose primary sort key ties!",
                    "Putting non-`Comparable` objects into `sortedSetOf()` without a `Comparator` -> throws `ClassCastException`.",
                    "Assuming `sortedSetOf()` works in KMP `commonMain` without JVM -> keep portable code using `.distinct().sorted()`.",
                ),
                debuggingGuide = listOf(
                    "Item disappeared when inserted into `sortedSetOf`? Check whether `comparator.compare(new, existing) == 0`.",
                    "`ClassCastException: cannot be cast to Comparable`? Implement `Comparable<T>` or supply a `Comparator`.",
                ),
                exerciseTitle = "Scheduled Slots Finder",
                exercisePrompt = "Using `java.util.TreeSet`, store meeting start minutes `listOf(540, 600, 720, 900)` and find the earliest meeting at or after `minute = 615`.",
                exerciseStarterCode = """
                    fun nextMeetingMinute(slots: List<Int>, minute: Int): Int? {
                        // TODO: use TreeSet.ceiling
                        return null
                    }
                """,
                exerciseHint = "`val tree = java.util.TreeSet(slots); return tree.ceiling(minute)`.",
                exerciseSolution = """
                    fun nextMeetingMinute(slots: List<Int>, minute: Int): Int? {
                        val tree = java.util.TreeSet(slots)
                        return tree.ceiling(minute)
                    }

                    fun main() {
                        println(nextMeetingMinute(listOf(540, 600, 720, 900), 615))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`sortedSetOf` / `TreeSet` stores unique elements in balanced Red-Black tree order (`O(log n)` lookup/insert).",
                    "Uniqueness in `TreeSet` relies on `compare == 0`—always add a unique tie-breaker to custom comparators.",
                    "`TreeSet` and `sortedSetOf` are JVM-specific; in common Kotlin, sort snapshots or build a custom BST.",
                ),
                references = listOf(
                    "Kotlin JVM Stdlib: sortedSetOf",
                    "Java NavigableSet / TreeSet documentation",
                ),
                topics = listOf(
                    "Balanced Trees & O(log n)" to "Sorted insertion, removal, and ceiling/floor/subSet queries.",
                    "Comparator Uniqueness Trap" to "Why equal comparison scores collide unless tie-broken.",
                    "JVM Scope" to "Recognizing `TreeSet` / `sortedSetOf` as JVM tools vs KMP `.sorted()`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of `add` and `contains` on a balanced `TreeSet` of `n` elements?",
                        options = listOf("O(1)", "O(log n)", "O(n)", "O(n log n)"),
                        correctIndices = setOf(1),
                        explanation = "A balanced Red-Black tree keeps height `O(log n)` for search, insertion, and deletion.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "If `TreeSet` uses `compareBy<User> { it.age }`, what happens when you add `User(\"A\", 25)` then `User(\"B\", 25)`?",
                        options = listOf(
                            "Both are kept",
                            "`User(\"B\", 25)` is NOT added because `compare == 0` treats them as equal",
                            "Throws IllegalArgumentException",
                            "`User(\"A\", 25)` is duplicated",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`TreeSet` uses comparator equality (`0`) to enforce set uniqueness; add `.thenBy { it.name }` to distinguish ties.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `sortedSetOf` is part of the `commonMain` Kotlin standard library on iOS and JS too.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `sortedSetOf` wraps `java.util.TreeSet` and is available on Kotlin/JVM (including Android).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all `TreeSet` (`NavigableSet`) queries that execute in `O(log n)` without scanning the full set:",
                        options = listOf("first() / last()", "higher(x) / lower(x)", "ceiling(x) / floor(x)", "randomShuffle()"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Balanced BST pointers let min/max and nearest-neighbor queries jump down a single tree path in `O(log n)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Which change fixes `sortedSetOf(Player(\"a\", 10), Player(\"b\", 10))` if `Player` didn't implement `Comparable`?",
                        options = listOf(
                            "Pass a `Comparator` as first argument: `sortedSetOf(compareBy<Player> { it.score }.thenBy { it.id }, ...)`",
                            "Convert `Player` to `data class` only",
                            "Call `Player.hashCode()`",
                            "Use `hashSetOf` instead",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`data class` does not implement `Comparable`; a `TreeSet` needs either `Comparable` or an explicit `Comparator`.",
                    ),
                ),
                previousLessonId = "kt-lesson-196",
                nextLessonId = "kt-lesson-198",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 11,
            title = "SortedSet and TreeSet",
            description = "Maintain sorted unique sets with O(log n) Red-Black trees, range queries, and tie-breaker comparators.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module12(): CourseModule {
        val modId = "kt-level-09-module-12"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-198",
                moduleId = modId,
                orderIndex = 12,
                title = "Map Interface",
                shortDescription = "Associate unique keys with values cleanly using `Map<K, V>`, safe fallback reads (`getOrElse`, `getOrDefault`), and build Practical Program 2: Contact Book using Map.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Model dictionary lookups cleanly with `Map<K, V>` and `mapOf(k to v)`.",
                    "Safely handle missing keys using `map[k]`, `getValue`, `getOrDefault`, and `getOrElse`.",
                    "Inspect `.keys`, `.values`, and destructured `.entries` (`for ((k, v) in map)`).",
                    "Build Practical Program 2: Contact Book using Map supporting lookup, prefix search, and fallback labels.",
                ),
                introduction = """
                    Whenever you find yourself scanning a `List<Contact>` just to locate the one entry matching a phone number or email, you are missing a `Map<K, V>`.
                    
                    A `Map<K, V>` stores unique keys paired with associated values. In Kotlin, maps aren't subclasses of `Collection` because every entry holds *two* values (`key` and `value`), unlocking crystal-clear indexing syntax (`contacts["Ada"]`) and destructured loops (`for ((name, phone) in contacts)`).
                """,
                theory = """
                    **Creating & Reading a Map**
                    • `mapOf("US" to "+1", "IN" to "+91")` — creates a read-only `LinkedHashMap` preserving insertion order.
                    • `map[key]` — returns `V?` (`null` if missing).
                    • `map.getOrDefault(key, fallback)` / `map.getOrElse(key) { ... }` — returns fallback without storing anything new.
                    • `map.getValue(key)` — throws `NoSuchElementException` unless present (or invokes `withDefault` lambda if attached).

                    **Three Collection Views of a Map**
                    • `map.keys` (`Set<K>`) — unique keys.
                    • `map.values` (`Collection<V>`) — values (duplicates allowed!).
                    • `map.entries` (`Set<Map.Entry<K, V>>`) — key-value pairs destructurable directly in `for ((k, v) in map)`.

                    **Equality**
                    Two maps are `==` if they contain identical key-value pairs regardless of entry order.
                """,
                definitions = listOf(
                    "Map<K, V>" to "Associative key-value dictionary guaranteeing unique keys (`equals`/`hashCode`), each mapped to at most one value.",
                    "Entry Destructuring" to "Syntax `for ((key, value) in map)` extracting `component1()` and `component2()` cleanly.",
                    "withDefault" to "Wraps a `Map` so `getValue(missingKey)` computes a fallback instead of throwing `NoSuchElementException`.",
                ),
                syntax = """
                    val codes = mapOf(200 to "OK", 404 to "Not Found")
                    val message = codes.getOrElse(500) { "Unknown Status" }
                    for ((code, label) in codes) println("${'$'}code -> ${'$'}label")
                """,
                syntaxSymbols = listOf(
                    "k to v" to "Creates a `Pair(k, v)` passed into `mapOf(...)`.",
                    "map[key]" to "Nullable index read (`V?`).",
                    "getOrElse(k) { ... }" to "Computes fallback `V` only when `k` is absent or maps to `null`.",
                    "containsKey / containsValue" to "Tests presence (`in map` checks `containsKey`!).",
                ),
                codeTitle = "Practical Program 2 — Contact Book using Map",
                filePath = "src/main/kotlin/level09/m12/ContactBookProgram.kt",
                projectSetupNotes = "Practical Program 2: Read-only & safe lookup Contact Book indexed by normalized contact name.",
                sourceCode = """
                    package level09.m12

                    data class Contact(val name: String, val phone: String, val email: String)

                    class ContactBook(entries: List<Contact>) {
                        private val byName: Map<String, Contact> =
                            entries.associateBy { it.name.lowercase() }

                        fun findByName(name: String): Contact? = byName[name.trim().lowercase()]

                        fun phoneOrFallback(name: String): String =
                            findByName(name)?.phone ?: "No phone on file"

                        fun searchByPrefix(prefix: String): List<Contact> {
                            val clean = prefix.trim().lowercase()
                            return byName.entries
                                .filter { (key, _) -> key.startsWith(clean) }
                                .map { (_, contact) -> contact }
                        }

                        fun printDirectory() {
                            for ((_, contact) in byName) {
                                println("${'$'}{contact.name} | ${'$'}{contact.phone} | ${'$'}{contact.email}")
                            }
                        }
                    }

                    fun main() {
                        val book = ContactBook(
                            listOf(
                                Contact("Ada Lovelace", "+44-20-7946-0001", "ada@calc.org"),
                                Contact("Alan Turing", "+44-20-7946-0002", "alan@bletchley.org"),
                                Contact("Grace Hopper", "+1-202-555-0147", "grace@navy.mil")
                            )
                        )
                        book.printDirectory()
                        println("Lookup Ada: ${'$'}{book.findByName("  ADA LOVELACE ")?.email}")
                        println("Unknown phone: ${'$'}{book.phoneOrFallback("Linus")}")
                        println("Prefix 'al': ${'$'}{book.searchByPrefix("al").map { it.name }}")
                    }
                """,
                lineByLine = listOf(
                    "Define `Contact` domain record.",
                    "Index `entries` once using `associateBy { it.name.lowercase() }` so exact name lookup becomes `O(1)` average.",
                    "Provide normalized lookup `findByName` returning `Contact?` and `phoneOrFallback` using Elvis `?:`.",
                    "Filter `.entries` cleanly with destructuring `(key, _)` for prefix search.",
                    "Print full directory iterating `(key, contact)` pairs cleanly.",
                ),
                expectedOutput = """
                    Ada Lovelace | +44-20-7946-0001 | ada@calc.org
                    Alan Turing | +44-20-7946-0002 | alan@bletchley.org
                    Grace Hopper | +1-202-555-0147 | grace@navy.mil
                    Lookup Ada: ada@calc.org
                    Unknown phone: No phone on file
                    Prefix 'al': [Alan Turing]
                """,
                androidExample = """
                    // O(1) badge lookup in LazyColumn instead of searching a list per row
                    val badgeByLessonId: Map<String, String> = badges.associateBy({ it.lessonId }, { it.label })
                """,
                realWorldUseCase = "Practical Program 2 models in-memory address books, HTTP status dictionaries, localization translation tables, and joining datasets by foreign ID in `O(n)` instead of `O(n^2)`.",
                commonMistakes = listOf(
                    "Writing `\"Ada\" in map` thinking it searches values—`in` checks `containsKey`, not `containsValue`!",
                    "Using `associateBy` with duplicate keys without realizing later entries silently overwrite earlier ones.",
                ),
                debuggingGuide = listOf(
                    "Expected 5 contacts in `byName`, found 4? Two contacts produced the same normalized key and the later one replaced the earlier one.",
                    "Null returned by `map[key]` even though key exists? Check trailing spaces or casing mismatch (`trim().lowercase()`).",
                ),
                exerciseTitle = "Safe Language Greeting Lookup",
                exercisePrompt = "Given `greetings = mapOf(\"en\" to \"Hello\", \"es\" to \"Hola\", \"hi\" to \"Namaste\")`, write `greet(code: String)` returning the greeting or `\"Hi there!\"` if unknown.",
                exerciseStarterCode = """
                    val greetings = mapOf("en" to "Hello", "es" to "Hola", "hi" to "Namaste")
                    fun greet(code: String): String = TODO()
                """,
                exerciseHint = "Use `greetings.getOrElse(code.lowercase()) { \"Hi there!\" }`.",
                exerciseSolution = """
                    val greetings = mapOf("en" to "Hello", "es" to "Hola", "hi" to "Namaste")
                    fun greet(code: String): String = greetings.getOrElse(code.lowercase()) { "Hi there!" }

                    fun main() {
                        println(greet("HI"))
                        println(greet("fr"))
                    }
                """,
                miniProject = "Practical Program 2 (Contact Book using Map): Extend `ContactBook` to support grouping contacts by first letter (`Map<Char, List<Contact>>`) for A–Z section headers.",
                summary = listOf(
                    "`Map<K, V>` associates unique keys with values for `O(1)` hash lookup.",
                    "Prefer `map[key]` + `?:`, `getOrDefault`, or `getOrElse` over unsafe `getValue` unless missing keys are invariant bugs.",
                    "`in map` checks keys; destructuring `for ((k, v) in map)` keeps traversal clean.",
                ),
                references = listOf(
                    "Kotlin Docs: Map-specific Operations (kotlinlang.org/docs/map-operations.html)",
                ),
                topics = listOf(
                    "Map Indexing & Safe Reads" to "Handling missing keys gracefully with `V?` and `getOrElse`.",
                    "Keys, Values & Entries" to "Destructuring map views cleanly.",
                    "Practical Program 2" to "Building a normalized `ContactBook` index with `associateBy`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What does `\"US\" in mapOf(\"US\" to 1, \"IN\" to 91)` check?",
                        options = listOf("containsValue(\"US\")", "containsKey(\"US\")", "Key length", "Throws type error"),
                        correctIndices = setOf(1),
                        explanation = "`in` on a `Map` translates to `containsKey`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints for `println(mapOf(\"a\" to 1, \"a\" to 2)[\"a\"])`?",
                        options = listOf("1", "2", "[1, 2]", "Throws IllegalArgumentException"),
                        correctIndices = setOf(1),
                        explanation = "Duplicate keys in `mapOf` retain the last value assigned (`2`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Two `Map` objects containing the exact same key-value entries in different insertion orders are equal (`==`).",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Map equality compares key-value pair membership regardless of entry order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all safe ways to read a possibly missing key from `scores: Map<String, Int>` without throwing an exception:",
                        options = listOf(
                            "scores[\"alice\"] ?: 0",
                            "scores.getOrDefault(\"alice\", 0)",
                            "scores.getOrElse(\"alice\") { 0 }",
                            "scores.getValue(\"alice\")",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`getValue` throws `NoSuchElementException` on a standard map when the key is absent.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `ContactBook`, why did `entries.associateBy { it.name.lowercase() }` improve `findByName`?",
                        options = listOf(
                            "Turns O(n) list scans into O(1) average dictionary lookup",
                            "Sorts contacts alphabetically",
                            "Allows duplicate names as separate entries",
                            "Deletes contacts automatically",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Pre-indexing by normalized key turns repeated searches into `O(1)` average map lookups.",
                    ),
                ),
                previousLessonId = "kt-lesson-197",
                nextLessonId = "kt-lesson-199",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 12,
            title = "Map Interface",
            description = "Master Map lookups, views, safe fallbacks, and build Practical Program 2: Contact Book using Map.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module13(): CourseModule {
        val modId = "kt-level-09-module-13"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-199",
                moduleId = modId,
                orderIndex = 13,
                title = "HashMap",
                shortDescription = "Master `HashMap` bucket lookups, atomic update idioms (`getOrPut`, `merge`), immutable key rules, and build Practical Program 6: Word Frequency Counter.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Explain `HashMap` `O(1)` average `put`/`get`/`remove` internals via key `hashCode()` and `equals()`.",
                    "Write clean `O(n)` frequency counters and bucket accumulators using `getOrPut` or `(counts[k] ?: 0) + 1`.",
                    "Compare `hashMapOf()` (`HashMap`) vs `mutableMapOf()` (`LinkedHashMap`).",
                    "Build Practical Program 6: Word Frequency Counter normalizing punctuation and ranking top terms.",
                ),
                introduction = """
                    `HashMap<K, V>` is one of the highest-leverage tools in algorithm design and backend engineering. Converting `O(n^2)` nested array comparisons into `O(n)` single-pass indexing almost always comes down to a `HashMap`.
                    
                    In Kotlin, `hashMapOf()` allocates a lean `HashMap` without `LinkedHashMap` ordering pointers—ideal for high-throughput counting, grouping, and memoization caches.
                """,
                theory = """
                    **How HashMap Stores Key-Value Buckets**
                    Keys determine bucket index via `key.hashCode()`. Each bucket stores `(key, value)` pairs; `equals` resolves collisions within the same bucket.
                    • Average `get`, `put`, `remove`: **`O(1)`**
                    • Worst-case bucket collision: **`O(n)`** (`O(log n)` treeified bins on JVM 8+ for `Comparable` keys).

                    **Concise Idioms Replacing Verbose Java Boilerplate**
                    • Accumulating into a counter: `counts[word] = (counts[word] ?: 0) + 1`
                    • Lazy list creation per key: `buckets.getOrPut(key) { mutableListOf() }.add(item)`
                    Notice `getOrPut` returns the existing value if non-null, or computes & inserts the lambda value once!

                    **Key Immutability Contract**
                    Never use a mutable class whose `hashCode()` can change as a `HashMap` key (`data class Key(var name: String)` is dangerous!). Use `val` fields exclusively for map keys.
                """,
                definitions = listOf(
                    "HashMap<K, V>" to "Unordered hash-table implementation of `MutableMap` offering `O(1)` average key operations.",
                    "getOrPut(key) { default }" to "Kotlin extension returning the mapped value if present, or computing, inserting, and returning `default`.",
                    "Bucket Treeification" to "JVM 8+ optimization converting overloaded single hash buckets into Red-Black trees (`O(log n)`) once collision count exceeds threshold 8.",
                ),
                syntax = """
                    val counts = hashMapOf<String, Int>()
                    counts["kotlin"] = (counts["kotlin"] ?: 0) + 1

                    val groups = hashMapOf<Char, MutableList<String>>()
                    groups.getOrPut('k') { mutableListOf() }.add("kotlin")
                """,
                syntaxSymbols = listOf(
                    "hashMapOf<K, V>()" to "Allocates a bare `HashMap` (unordered, minimal link overhead).",
                    "getOrPut(k) { ... }" to "Avoids double lookup when building `MutableMap<K, MutableList<V>>` indexes.",
                    "(map[k] ?: 0) + 1" to "Null-safe counter increment across all Kotlin platforms.",
                ),
                codeTitle = "Practical Program 6 — Word Frequency Counter",
                filePath = "src/main/kotlin/level09/m13/WordFrequencyProgram.kt",
                projectSetupNotes = "Practical Program 6: single-pass HashMap word counter + top-k frequency ranking.",
                sourceCode = """
                    package level09.m13

                    fun countWordFrequencies(text: String): Map<String, Int> {
                        val counts = hashMapOf<String, Int>()
                        val words = text.lowercase()
                            .split(Regex("[^a-z0-9']+"))
                            .filter { it.isNotBlank() }

                        for (word in words) {
                            counts[word] = (counts[word] ?: 0) + 1
                        }
                        return counts
                    }

                    fun main() {
                        val article =
                            "Kotlin makes collections clean. Kotlin HashMap lookup is fast, " +
                                "and Kotlin sequences avoid extra copies when pipelines grow!"

                        val frequencies = countWordFrequencies(article)
                        val ranked = frequencies.entries
                            .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key })

                        println("Distinct words: ${'$'}{frequencies.size}")
                        ranked.take(5).forEach { (word, count) ->
                            println("  ${'$'}word -> ${'$'}count")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Lowercase input and tokenize alphanumeric/apostrophe words via `Regex(\"[^a-z0-9']+\")`.",
                    "Filter out blank edge tokens created by trailing punctuation.",
                    "Update `counts[word]` in a single pass using `(counts[word] ?: 0) + 1` in `O(1)` average time per word.",
                    "Sort entries descending by count and ascending alphabetically on ties.",
                    "Print distinct word count and top 5 words.",
                ),
                expectedOutput = """
                    Distinct words: 16
                    Top 5:
                      kotlin -> 3
                      and -> 1
                      avoid -> 1
                      clean -> 1
                      collections -> 1
                """,
                androidExample = """
                    // In-memory decoded bitmap/metadata lookup cache keyed by asset ID
                    private val thumbnailCache = hashMapOf<String, ByteArray>()
                """,
                realWorldUseCase = "Practical Program 6 powers search indexing, log error aggregation, two-sum/anagram interview problems, and request rate-limit counters.",
                commonMistakes = listOf(
                    "Forgetting to ignore punctuation (`\"Kotlin.\"` vs `\"kotlin\"` counted as separate words).",
                    "Mutating a key's `var` property after `map[key] = value`, rendering the entry unreachable by `map[key]`.",
                ),
                debuggingGuide = listOf(
                    "`getOrPut(k) { ... }` didn't trigger for an entry mapped explicitly to `null`? Remember `getOrPut` treats a `null` value as absent for non-null defaults—avoid nullable values unless intended.",
                    "Unexpected output order from `hashMapOf()`? Sort `.entries` before displaying UI rankings.",
                ),
                exerciseTitle = "Group Strings by Anagram Signature",
                exercisePrompt = "Write `groupAnagrams(words: List<String>): List<List<String>>` using a `hashMapOf<String, MutableList<String>>()` keyed by sorted characters.",
                exerciseStarterCode = """
                    fun groupAnagrams(words: List<String>): List<List<String>> {
                        // TODO
                        return emptyList()
                    }
                """,
                exerciseHint = "Compute `val sig = w.toCharArray().sorted().joinToString(\"\")` and call `buckets.getOrPut(sig) { mutableListOf() }.add(w)`.",
                exerciseSolution = """
                    fun groupAnagrams(words: List<String>): List<List<String>> {
                        val buckets = hashMapOf<String, MutableList<String>>()
                        for (w in words) {
                            val sig = w.toCharArray().sorted().joinToString("")
                            buckets.getOrPut(sig) { mutableListOf() }.add(w)
                        }
                        return buckets.values.toList()
                    }

                    fun main() {
                        println(groupAnagrams(listOf("eat", "tea", "tan", "ate", "nat", "bat")))
                    }
                """,
                miniProject = "Practical Program 6 (Word Frequency Counter): Add a stop-word `HashSet` (`setOf(\"the\", \"and\", \"is\", \"of\")`) so noise words are skipped in `O(1)` before updating frequencies.",
                summary = listOf(
                    "`HashMap` delivers `O(1)` average `get`/`put`/`remove` without ordering overhead.",
                    "Use `(map[k] ?: 0) + 1` for counters and `getOrPut(k) { mutableListOf() }` for multi-value bucketing.",
                    "Keys must provide consistent, immutable `equals` and `hashCode`.",
                ),
                references = listOf(
                    "Kotlin Docs: getOrPut & MutableMap Idioms",
                ),
                topics = listOf(
                    "HashMap Buckets & O(1) Lookup" to "Fast unordered hashing vs linked ordering.",
                    "Counting & Bucketing Idioms" to "Clean `getOrPut` and null-safe increment expressions.",
                    "Practical Program 6" to "Building a normalized, ranked Word Frequency Counter.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the average time complexity of counting `n` words using `counts[word] = (counts[word] ?: 0) + 1` on a `HashMap`?",
                        options = listOf("O(1)", "O(n)", "O(n log n)", "O(n^2)"),
                        correctIndices = setOf(1),
                        explanation = "Each of the `n` lookups/updates averages `O(1)`, giving `O(n)` total.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints for `val m = hashMapOf<String, MutableList<Int>>(); m.getOrPut(\"a\") { mutableListOf() }.add(1); m.getOrPut(\"a\") { mutableListOf() }.add(2); println(m[\"a\"])`?",
                        options = listOf("[2]", "[1, 2]", "[1]", "null"),
                        correctIndices = setOf(1),
                        explanation = "The second `getOrPut` finds the existing list `[1]` without running the default lambda and appends `2`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `hashMapOf()` guarantees iteration in key insertion order.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `HashMap` does not track insertion order; use `mutableMapOf()` / `linkedMapOf()` for that.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which choices are safe as `HashMap` keys?",
                        options = listOf(
                            "String",
                            "Int",
                            "Immutable `data class Coordinate(val x: Int, val y: Int)`",
                            "Mutable `data class Draft(var title: String)` whose `title` gets edited later",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Mutating a field used in `hashCode` while stored inside a `HashMap` orphans the entry in the wrong bucket.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `WordFrequencyProgram` attach `.thenBy { it.key }` after `compareByDescending { it.value }`?",
                        options = listOf(
                            "Breaks count ties alphabetically so output is deterministic even from an unordered HashMap",
                            "Removes words with count 1",
                            "Halves memory allocation",
                            "Avoids lowercase normalization",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Since `HashMap` iteration order is arbitrary, tie-breaking ensures reproducible output for equal-frequency words.",
                    ),
                ),
                previousLessonId = "kt-lesson-198",
                nextLessonId = "kt-lesson-200",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 13,
            title = "HashMap",
            description = "Master HashMap O(1) lookup, getOrPut bucketing, key immutability, and build Practical Program 6: Word Frequency Counter.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module14(): CourseModule {
        val modId = "kt-level-09-module-14"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-200",
                moduleId = modId,
                orderIndex = 14,
                title = "LinkedHashMap",
                shortDescription = "Maintain deterministic key-insertion order via `LinkedHashMap` (`mapOf()` / `mutableMapOf()`) and understand how JVM `accessOrder = true` enables LRU caches.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Know that Kotlin's `mapOf()`, `mutableMapOf()`, and `linkedMapOf()` return `LinkedHashMap` on JVM.",
                    "Contrast insertion-order retention (`accessOrder = false`) vs overwriting an existing key (order stays fixed).",
                    "See how JVM `LinkedHashMap(capacity, 0.75f, true)` models a compact LRU (Least Recently Used) eviction cache.",
                ),
                introduction = """
                    Just like `setOf()` wraps `LinkedHashSet`, Kotlin's `mapOf()` and `mutableMapOf()` return **`LinkedHashMap`** by default so JSON fields, HTTP headers, and table columns iterate in predictable order.
                    
                    Beyond deterministic iteration, JVM's `LinkedHashMap` also supports an access-order mode (`accessOrder = true`) that turns `get(key)` into a recency bump—forming the foundation for simple in-memory LRU caches.
                """,
                theory = """
                    **Insertion Order Rules**
                    • Inserting a *new* key appends it to the doubly-linked entry tail (`O(1)`).
                    • Overwriting an *existing* key (`map[existingKey] = newVal`) updates the value **in place without shifting its order position**.
                    • Calling `remove(key)` + `put(key, val)` moves an entry to the tail explicitly.

                    **JVM Access-Order LRU Mode (`java.util.LinkedHashMap`)**
                    Passing `accessOrder = true` to the 3-arg `java.util.LinkedHashMap(initialCapacity, loadFactor, true)` constructor moves any touched key (via `get` or `put`) to the tail, leaving the least-recently-used entry at `entries.first()`—easy to evict when exceeding max capacity! (Note: this constructor & `removeEldestEntry` are JVM-specific; in KMP `commonMain`, maintain a `HashMap` + `ArrayDeque`.)
                """,
                definitions = listOf(
                    "LinkedHashMap<K, V>" to "Hash map whose entries also form a doubly-linked list preserving insertion order (or access order on JVM).",
                    "LRU Cache" to "Least Recently Used cache that evicts the item untouched for the longest duration when capacity is full.",
                ),
                syntax = """
                    val orderedHeaders = linkedMapOf("Accept" to "application/json", "Authorization" to "Bearer ...")
                    orderedHeaders["Accept"] = "text/plain" // keeps "Accept" at position 0
                """,
                syntaxSymbols = listOf(
                    "linkedMapOf(...)" to "Explicitly constructs an insertion-ordered `LinkedHashMap`.",
                    "mutableMapOf(...)" to "Also constructs a `LinkedHashMap` in Kotlin.",
                    "accessOrder = true" to "JVM `java.util.LinkedHashMap` option sorting entries from least-recent to most-recent access.",
                ),
                codeTitle = "Deterministic Map Updates & Compact LRU Cache",
                filePath = "src/main/kotlin/level09/m14/LinkedHashMapDemo.kt",
                projectSetupNotes = "Combines portable `linkedMapOf` behavior with a JVM `LinkedHashMap` `removeEldestEntry` LRU cache demonstration.",
                sourceCode = """
                    package level09.m14

                    class JvmLruCache<K, V>(private val maxEntries: Int) :
                        java.util.LinkedHashMap<K, V>(maxEntries + 1, 0.75f, true) {
                        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<K, V>?): Boolean =
                            size > maxEntries
                    }

                    fun main() {
                        val settings = linkedMapOf("theme" to "Dark", "lang" to "en", "font" to "14sp")
                        settings["theme"] = "AMOLED"
                        println("Order preserved after overwrite: ${'$'}{settings.keys}")

                        val cache = JvmLruCache<String, Int>(maxEntries = 2)
                        cache["A"] = 1
                        cache["B"] = 2
                        cache["A"] // touches A -> B becomes eldest!
                        cache["C"] = 3 // evicts B cleanly
                        println("LRU cache after touching A then inserting C: ${'$'}cache")
                    }
                """,
                lineByLine = listOf(
                    "Subclass `java.util.LinkedHashMap` with `accessOrder = true` and override `removeEldestEntry` when `size > maxEntries`.",
                    "Verify that overwriting `settings[\"theme\"]` in `linkedMapOf` keeps `\"theme\"` first.",
                    "Insert `A` and `B` into capacity-2 LRU cache, read `A` so `B` becomes stale, then insert `C`.",
                    "Observe `B` evicted while `A` and `C` stay cached.",
                ),
                expectedOutput = """
                    Order preserved after overwrite: [theme, lang, font]
                    LRU cache after touching A then inserting C: {A=1, C=3}
                """,
                androidExample = """
                    // android.util.LruCache on Android or LinkedHashMap on JVM preserves recency in O(1)
                    // Prefer androidx.collection.LruCache for multiplatform Compose / Android caching!
                """,
                realWorldUseCase = "Ordered configuration serialization, preserving column order in CSV exporters, and bounded in-memory caches.",
                commonMistakes = listOf(
                    "Using `mutableMapOf` expecting an overwrite `map[existing] = newVal` to move `existing` to the end—it keeps its original slot.",
                    "Iterating an `accessOrder = true` cache inside a helper while also calling `.get()` -> throws `ConcurrentModificationException` because `get()` mutates link order!",
                ),
                debuggingGuide = listOf(
                    "Got `ConcurrentModificationException` while printing/reading an access-ordered `LinkedHashMap`? Calling `get` mutates link order; snapshot `.entries.toList()` or avoid `get` inside `for` loops.",
                ),
                exerciseTitle = "Refreshable Recency Map",
                exercisePrompt = "Using standard `linkedMapOf`, write `touchEntry(map: LinkedHashMap<String, Int>, key: String, value: Int)` so re-touching an existing key moves it to the last position.",
                exerciseStarterCode = """
                    fun touchEntry(map: LinkedHashMap<String, Int>, key: String, value: Int) {
                        // TODO
                    }
                """,
                exerciseHint = "Call `map.remove(key)` before `map[key] = value`.",
                exerciseSolution = """
                    fun touchEntry(map: LinkedHashMap<String, Int>, key: String, value: Int) {
                        map.remove(key)
                        map[key] = value
                    }

                    fun main() {
                        val m = linkedMapOf("x" to 1, "y" to 2)
                        touchEntry(m, "x", 99)
                        println(m)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`mapOf()` and `mutableMapOf()` default to `LinkedHashMap` preserving key-insertion order.",
                    "Updating an existing key leaves its link position intact unless removed first.",
                    "JVM `LinkedHashMap(cap, 0.75f, true)` supports `O(1)` LRU tracking via `removeEldestEntry`.",
                ),
                references = listOf(
                    "Kotlin Docs: linkedMapOf & Map Ordering",
                ),
                topics = listOf(
                    "Insertion Order Persistence" to "Why Kotlin maps maintain predictable iteration order out of the box.",
                    "Overwrite Stability" to "Why re-putting an existing key preserves original slot order.",
                    "LRU Cache Mechanics" to "Access-order links and eldest eviction on JVM.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What concrete `Map` class is created by `mutableMapOf(\"a\" to 1)` on Kotlin/JVM?",
                        options = listOf("HashMap", "LinkedHashMap", "TreeMap", "ConcurrentHashMap"),
                        correctIndices = setOf(1),
                        explanation = "Kotlin's `mutableMapOf()` returns `LinkedHashMap` for deterministic insertion order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `val m = linkedMapOf(\"a\" to 1, \"b\" to 2); m[\"a\"] = 9; println(m.keys)`, what prints?",
                        options = listOf("[b, a]", "[a, b]", "[a, b, a]", "Depends on hashCode"),
                        correctIndices = setOf(1),
                        explanation = "Updating an existing key's value does not move its insertion-order slot.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `JvmLruCache` (`accessOrder = true`), reading an entry via `cache[k]` mutates the internal doubly-linked list.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Every read moves the touched entry to the most-recently-used tail.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which statements describe `LinkedHashMap` accurately?",
                        options = listOf(
                            "O(1) average key lookup",
                            "Slightly higher memory per entry than `HashMap` due to before/after pointers",
                            "Always keeps keys sorted alphabetically",
                            "Default backing class for Kotlin `mapOf()` and `mutableMapOf()`",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`LinkedHashMap` preserves insertion/access order, not sorted comparator order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `remove(key)` needed before `map[key] = newVal` when using normal insertion-order `LinkedHashMap` as a recency list?",
                        options = listOf(
                            "Because `put` alone updates the value in-place without moving the key to the tail",
                            "Because `LinkedHashMap` forbids updating existing keys",
                            "Because `remove` shrinks hash capacity",
                            "Because `put` throws an exception on duplicates",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Removing first unlinks the key so re-insertion appends it cleanly at the tail.",
                    ),
                ),
                previousLessonId = "kt-lesson-199",
                nextLessonId = "kt-lesson-201",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 14,
            title = "LinkedHashMap",
            description = "Preserve entry insertion order with LinkedHashMap and explore access-order LRU eviction mechanics.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module15(): CourseModule {
        val modId = "kt-level-09-module-15"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-201",
                moduleId = modId,
                orderIndex = 15,
                title = "SortedMap and TreeMap",
                shortDescription = "Maintain keys in sorted `O(log n)` order via `sortedMapOf()`, leverage `TreeMap` range/ceiling lookups, and handle JVM vs KMP portability.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 14,
                objectives = listOf(
                    "Build key-sorted dictionaries using `sortedMapOf()` and custom `Comparator`s.",
                    "Query floor/ceiling/subMap key intervals in `O(log n)` time using `java.util.TreeMap`.",
                    "Convert any `Map` cleanly to a sorted snapshot via `toSortedMap()` on JVM or `.entries.sortedBy { it.key }` in common KMP.",
                ),
                introduction = """
                    Whenever map *keys* must be queried by range—price brackets, date buckets, IP ranges, or alphabetical indexes—hash maps fall short because hashes scatter keys unpredictably.
                    
                    Kotlin's `sortedMapOf()` (backed by `java.util.TreeMap` on JVM/Android) arranges entries in a balanced Red-Black tree ordered by key, unlocking `O(log n)` ordered navigation alongside exact key lookups.
                """,
                theory = """
                    **SortedMap / TreeMap Mechanics**
                    • Every `get`, `put`, `remove`, and `containsKey` descends a balanced tree in **`O(log n)`**.
                    • `firstKey()`, `lastKey()`, `floorEntry(k)`, `ceilingEntry(k)`, and `subMap(fromKey, toKey)` give fast interval lookup that would require scanning `O(n)` keys in a `HashMap`.

                    **JVM Scope & Portable Alternatives**
                    Just like `TreeSet`, `sortedMapOf(...)` and `toSortedMap()` are JVM/Android stdlib APIs backed by `java.util.TreeMap`. In multiplatform `commonMain`, maintain a `Map` and render sorted views with `map.entries.sortedBy { it.key }`, or build binary search on a sorted key array.
                """,
                definitions = listOf(
                    "SortedMap / TreeMap" to "Red-Black tree-backed `MutableMap` keeping keys continuously sorted in natural or `Comparator` order.",
                    "floorEntry(key)" to "Returns the entry for the greatest key `<= key` in `O(log n)`, ideal for bracket/tier tables.",
                    "subMap(from, to)" to "Returns a live key-range view covering `[from, to)`.",
                ),
                syntax = """
                    val sortedByCode = sortedMapOf("FR" to "France", "BR" to "Brazil", "JP" to "Japan")
                    val existing = hashMapOf(30 to "Warm", 10 to "Cold")
                    val snapshot = existing.toSortedMap() // {10=Cold, 30=Warm}
                """,
                syntaxSymbols = listOf(
                    "sortedMapOf(...)" to "Creates an empty or populated JVM `TreeMap` sorted by natural key order or comparator.",
                    "toSortedMap()" to "Copies an existing `Map` into a key-sorted `SortedMap` (JVM).",
                    "floorEntry(k)" to "`TreeMap` / `NavigableMap` query finding largest key `<= k`.",
                ),
                codeTitle = "Shipping Tier Lookup & Version Map Using TreeMap",
                filePath = "src/main/kotlin/level09/m15/TreeMapTierLookup.kt",
                projectSetupNotes = "Kotlin/JVM file demonstrating `sortedMapOf` and `TreeMap.floorEntry` for bracket pricing.",
                sourceCode = """
                    package level09.m15

                    fun main() {
                        val pricingBrackets = java.util.TreeMap<Int, String>().apply {
                            put(0, "Standard ($5)")
                            put(50, "Discounted ($2)")
                            put(100, "Free Express ($0)")
                        }

                        for (cartDollars in listOf(20, 50, 85, 140)) {
                            val tier = pricingBrackets.floorEntry(cartDollars)
                            println("Cart $${'$'}cartDollars -> ${'$'}{tier?.value} (threshold $${'$'}{tier?.key})")
                        }

                        val caseInsensitive = sortedMapOf(String.CASE_INSENSITIVE_ORDER, "zeta" to 3, "Alpha" to 1)
                        println("Case-insensitive sorted keys: ${'$'}{caseInsensitive.keys}")
                    }
                """,
                lineByLine = listOf(
                    "Populate a `java.util.TreeMap<Int, String>` with cart threshold amounts mapped to shipping labels.",
                    "Query `pricingBrackets.floorEntry(cartDollars)` to find the highest threshold `<= cartDollars` in `O(log n)`.",
                    "Construct a `sortedMapOf` with `String.CASE_INSENSITIVE_ORDER` comparator.",
                ),
                expectedOutput = """
                    Cart $20 -> Standard ($5) (threshold $0)
                    Cart $50 -> Discounted ($2) (threshold $50)
                    Cart $85 -> Discounted ($2) (threshold $50)
                    Cart $140 -> Free Express ($0) (threshold $100)
                    Case-insensitive sorted keys: [Alpha, zeta]
                """,
                androidExample = """
                    // Group daily health logs sorted chronologically by LocalDate (JVM / Java Time)
                    val sortedByDay = logsByDate.toSortedMap()
                """,
                realWorldUseCase = "Tax/shipping tier lookup (`floorEntry`), time-series sensor windows (`subMap`), and deterministic signature verification where request parameters must sort alphabetically by key.",
                commonMistakes = listOf(
                    "Expecting `sortedMapOf()` to sort by *values*—it sorts exclusively by **keys**! To sort by values, sort `.entries.sortedBy { it.value }`.",
                    "Supplying `String.CASE_INSENSITIVE_ORDER` and expecting `\"alpha\"` and `\"Alpha\"` to stay separate—they compare as `0` (equal key!).",
                ),
                debuggingGuide = listOf(
                    "`NullPointerException` inserting a `null` key into `TreeMap`? Unlike `HashMap`, `TreeMap` compares keys and rejects `null` keys unless using a null-safe comparator.",
                ),
                exerciseTitle = "Letter Grade Lookup via FloorEntry",
                exercisePrompt = "Build a `TreeMap<Int, String>` mapping `0 to \"F\", 60 to \"D\", 70 to \"C\", 80 to \"B\", 90 to \"A\"` and return the letter grade for `75` and `92`.",
                exerciseStarterCode = """
                    fun gradeFor(score: Int): String {
                        // TODO
                        return "F"
                    }
                """,
                exerciseHint = "Look up `gradeScale.floorEntry(score)?.value ?: \"F\"`.",
                exerciseSolution = """
                    private val gradeScale = java.util.TreeMap(
                        mapOf(0 to "F", 60 to "D", 70 to "C", 80 to "B", 90 to "A")
                    )

                    fun gradeFor(score: Int): String = gradeScale.floorEntry(score)?.value ?: "F"

                    fun main() {
                        println("75 -> ${'$'}{gradeFor(75)}, 92 -> ${'$'}{gradeFor(92)}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`sortedMapOf` / `TreeMap` keeps map keys sorted (`O(log n)` lookup/insert) via a Red-Black tree.",
                    "`floorEntry`, `ceilingEntry`, and `subMap` enable range lookups impossible in hash maps.",
                    "`TreeMap` is JVM-specific and sorts strictly by keys, not values.",
                ),
                references = listOf(
                    "Kotlin JVM Stdlib: sortedMapOf & toSortedMap",
                ),
                topics = listOf(
                    "Key-Sorted Trees" to "`O(log n)` balanced ordering by map keys.",
                    "Range & Floor Queries" to "Using `TreeMap.floorEntry` and `subMap` for interval problems.",
                    "Sorting Keys vs Sorting Values" to "Why `SortedMap` handles key order while value sorting uses `.entries.sortedBy`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What property determines entry order inside a `SortedMap` / `TreeMap`?",
                        options = listOf("Insertion order", "Sorted order of its keys", "Sorted order of its values", "Key hashCode"),
                        correctIndices = setOf(1),
                        explanation = "`SortedMap` maintains a Red-Black tree ordered by its keys.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val m = java.util.TreeMap(mapOf(0 to \"F\", 70 to \"C\", 90 to \"A\"))`, what does `m.floorEntry(85)?.value` return?",
                        options = listOf("A", "C", "F", "null"),
                        correctIndices = setOf(1),
                        explanation = "`floorEntry(85)` finds the greatest key `<= 85`, which is `70 -> \"C\"`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `sortedMapOf()` keeps keys continuously sorted even as new entries are inserted later.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Every `put` places the key into its balanced tree position (`O(log n)`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which methods provide `O(log n)` nearest-key navigation on `java.util.TreeMap`?",
                        options = listOf("floorEntry(k)", "ceilingEntry(k)", "firstKey() / lastKey()", "getOrPutValueSort()"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`NavigableMap` / `TreeMap` supports floor, ceiling, first, and last in `O(log n)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How do you sort a `Map<String, Int>` by *value* descending in portable common Kotlin?",
                        options = listOf(
                            "map.entries.sortedByDescending { it.value }",
                            "map.toSortedMap()",
                            "sortedMapOf(map)",
                            "map.keys.sorted()",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`toSortedMap()` only sorts keys; sorting `.entries` works by value across all Kotlin platforms.",
                    ),
                ),
                previousLessonId = "kt-lesson-200",
                nextLessonId = "kt-lesson-202",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 15,
            title = "SortedMap and TreeMap",
            description = "Maintain key-sorted dictionaries with O(log n) Red-Black trees and floor/ceiling range lookups.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module16(): CourseModule {
        val modId = "kt-level-09-module-16"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-202",
                moduleId = modId,
                orderIndex = 16,
                title = "Mutable and Immutable Collections",
                shortDescription = "Design safe boundaries between internal `MutableMap`/`MutableList` state and public read-only snapshots, and build Practical Program 3: Product Inventory using MutableMap.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Differentiate Kotlin read-only collection interfaces, defensive `.toList()`/`.toMap()` copies, and `kotlinx.collections.immutable` concepts.",
                    "Write atomic state mutations inside domain managers without leaking mutable handles.",
                    "Compare operator `+` / `-` on read-only maps vs `+=` / `-=` on mutable maps.",
                    "Build Practical Program 3: Product Inventory using MutableMap supporting stock restock, checkout decrement, and out-of-stock alerts.",
                ),
                introduction = """
                    A subtle bug haunts many Kotlin apps: a class stores `private val _inventory = mutableMapOf(...)` and exposes `val inventory: Map<String, Item> get() = _inventory`. It looks read-only—yet external callers holding that `Map` reference still witness mutations mid-iteration or trick Jetpack Compose into thinking nothing changed!
                    
                    Mastering the boundary between internal mutability and external snapshot immutability makes state predictable, testable, and Compose-friendly.
                """,
                theory = """
                    **Read-Only View vs True Snapshot**
                    • `val view: Map<K, V> = _mutableMap` is a *live view*: reading `view` later sees future edits to `_mutableMap`, and an unsafe `(view as MutableMap)` cast succeeds!
                    • `fun snapshot(): Map<K, V> = _mutableMap.toMap()` returns an *isolated copy* immune to later mutations on `_mutableMap`.

                    **Map Mutation Operators**
                    On `MutableMap<K, V>`:
                    • `map[k] = v` / `map.remove(k)` / `map.clear()`
                    • `map += ("SKU-9" to item)` (adds/replaces in place) vs `val next = readOnlyMap + ("SKU-9" to item)` (allocates a *new* map!).

                    **When Immutable Copies Pay Off**
                    In ViewModel `StateFlow<UiState>`, always create a new copy (`toMap()` / `toList()` / `map + pair`) or keep value objects immutable (`data class` with `val`s) so `StateFlow` structural `equals` detects changes reliably!
                """,
                definitions = listOf(
                    "Read-Only Reference" to "Compile-time interface hiding mutators without guaranteeing the underlying object isn't mutated elsewhere.",
                    "Snapshot Copy" to "Independent copy produced by `.toList()`, `.toSet()`, or `.toMap()` isolating readers from subsequent edits.",
                    "Unidirectional Mutation" to "Pattern keeping all `MutableMap`/`MutableList` writes inside private domain methods while exposing clean snapshots.",
                ),
                syntax = """
                    private val _stock = mutableMapOf<String, Int>()
                    fun restock(sku: String, qty: Int) {
                        _stock[sku] = (_stock[sku] ?: 0) + qty
                    }
                    fun snapshot(): Map<String, Int> = _stock.toMap()
                """,
                syntaxSymbols = listOf(
                    "toMap() / toList()" to "Creates an isolated shallow copy disconnecting future mutations.",
                    "readOnlyMap + (k to v)" to "Returns a new `Map` with `(k, v)` added/updated without altering `readOnlyMap`.",
                    "mutableMap += (k to v)" to "Mutates `mutableMap` in place (warning: avoid `var x = mutableMapOf()` with `+=` ambiguity!).",
                ),
                codeTitle = "Practical Program 3 — Product Inventory using MutableMap",
                filePath = "src/main/kotlin/level09/m16/ProductInventoryProgram.kt",
                projectSetupNotes = "Practical Program 3: MutableMap inventory controller publishing unaliased read-only snapshots.",
                sourceCode = """
                    package level09.m16

                    data class InventoryItem(
                        val sku: String,
                        val name: String,
                        val priceCents: Long,
                        val quantity: Int,
                    )

                    class ProductInventory {
                        private val _items = mutableMapOf<String, InventoryItem>()

                        fun registerProduct(sku: String, name: String, priceCents: Long, initialQty: Int) {
                            require(initialQty >= 0) { "Initial stock cannot be negative" }
                            _items[sku] = InventoryItem(sku, name, priceCents, initialQty)
                        }

                        fun restock(sku: String, addedQty: Int): Boolean {
                            if (addedQty <= 0) return false
                            val current = _items[sku] ?: return false
                            _items[sku] = current.copy(quantity = current.quantity + addedQty)
                            return true
                        }

                        fun purchase(sku: String, qty: Int): Boolean {
                            if (qty <= 0) return false
                            val current = _items[sku] ?: return false
                            if (current.quantity < qty) return false
                            _items[sku] = current.copy(quantity = current.quantity - qty)
                            return true
                        }

                        fun lowStockItems(threshold: Int = 3): List<InventoryItem> =
                            _items.values.filter { it.quantity <= threshold }

                        fun snapshot(): Map<String, InventoryItem> = _items.toMap()
                    }

                    fun main() {
                        val inventory = ProductInventory()
                        inventory.registerProduct("KB-01", "Mechanical Keyboard", 12_900L, 4)
                        inventory.registerProduct("MS-02", "Wireless Mouse", 5_900L, 2)

                        val initialView = inventory.snapshot()
                        inventory.purchase("KB-01", 2)
                        inventory.restock("MS-02", 5)

                        println("Old snapshot KB-01 qty: ${'$'}{initialView["KB-01"]?.quantity}")
                        println("Live snapshot KB-01 qty: ${'$'}{inventory.snapshot()["KB-01"]?.quantity}")
                        println("Low stock (<=3): ${'$'}{inventory.lowStockItems().map { "${'$'}{it.sku}=${'$'}{it.quantity}" }}")
                    }
                """,
                lineByLine = listOf(
                    "Model `InventoryItem` completely with `val` fields so item edits go through `.copy(...)`.",
                    "Encapsulate `_items` privately inside `ProductInventory`.",
                    "`restock` and `purchase` validate inputs, reject negative stock cleanly, and write immutable `.copy(...)` entries back into `_items`.",
                    "`snapshot()` uses `_items.toMap()` so `initialView` stays frozen at quantity `4` even after later `purchase` calls!",
                ),
                expectedOutput = """
                    Old snapshot KB-01 qty: 4
                    Live snapshot KB-01 qty: 2
                    Low stock (<=3): [KB-01=2]
                """,
                androidExample = """
                    // StateFlow + Snapshot safety: UI always collects distinct snapshot maps
                    _uiState.update { it.copy(inventory = repository.snapshot()) }
                """,
                realWorldUseCase = "Practical Program 3 models point-of-sale stock managers, feature flag registries, and optimistic UI carts where prior snapshots must stay consistent for diffing/undo.",
                commonMistakes = listOf(
                    "Writing `val items: Map<String, InventoryItem> = _items` and assuming `items` never changes after being read into Compose/StateFlow.",
                    "Combining `var m = mutableMapOf(...)` with `m += k to v`, causing compiler ambiguity between `plusAssign` mutation and `m = m + pair` reassignment!",
                ),
                debuggingGuide = listOf(
                    "`StateFlow` ignored an update when an item was added to `_items`? Both old and new `UiState` pointed to the exact same `_items` reference, so `oldState == newState` evaluated `true`! Fix by returning `_items.toMap()`.",
                ),
                exerciseTitle = "Freeze & Remove Helper",
                exercisePrompt = "Write `removeKeyImmutable(source: Map<String, Int>, keyToDrop: String): Map<String, Int>` returning a new map without `keyToDrop`, leaving `source` unmodified.",
                exerciseStarterCode = """
                    fun removeKeyImmutable(source: Map<String, Int>, keyToDrop: String): Map<String, Int> {
                        // TODO
                        return source
                    }
                """,
                exerciseHint = "Simply return `source - keyToDrop`.",
                exerciseSolution = """
                    fun removeKeyImmutable(source: Map<String, Int>, keyToDrop: String): Map<String, Int> =
                        source - keyToDrop

                    fun main() {
                        val original = mapOf("a" to 1, "b" to 2)
                        println("Original=${'$'}original, Updated=${'$'}{removeKeyImmutable(original, "a")}")
                    }
                """,
                miniProject = "Practical Program 3 (Product Inventory using MutableMap): Add `totalInventoryValueCents(): Long` and `discontinue(sku: String)` to `ProductInventory`.",
                summary = listOf(
                    "Read-only `List`/`Set`/`Map` types hide mutators at compile time, while `.toList()`/`.toMap()` isolate readers at runtime.",
                    "StateFlow & Jetpack Compose require unaliased snapshots + immutable item properties for reliable change detection.",
                    "Prefer `val` references for `MutableMap` instances so `+=` always mutates cleanly without reassignment ambiguity.",
                ),
                references = listOf(
                    "Kotlin Docs: Collections Overview — Read-only vs Mutable",
                ),
                topics = listOf(
                    "Read-Only vs Snapshot Immutability" to "Preventing live aliasing leaks across StateFlow and UI boundaries.",
                    "Plus/Minus vs In-Place Mutators" to "Choosing `map + pair` (new map) vs `mutableMap[k] = v`.",
                    "Practical Program 3" to "Building a safe, snapshot-backed `ProductInventory` manager.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why can `StateFlow` miss an update if a ViewModel stores `_items: MutableMap` and puts the same `_items` reference into consecutive `UiState` copies?",
                        options = listOf(
                            "Both states hold the same reference, so `old == new` returns `true` and `StateFlow` conflates the emission",
                            "`StateFlow` forbids `Map` types",
                            "`MutableMap` clears automatically",
                            "Kotlin copies maps automatically on `data class copy()`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Sharing the same mutable instance causes `oldState.items == newState.items` to evaluate `true` (`equals` compares the object with itself).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What prints for `val a = mapOf(\"x\" to 1); val b = a + (\"y\" to 2); println(a.size)`?",
                        options = listOf("2", "1", "0", "Compile error"),
                        correctIndices = setOf(1),
                        explanation = "`+` returns a new map `b` without changing `a`, so `a.size` remains `1`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Returning `_items.toMap()` creates a shallow snapshot detached from future edits to `_items`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Future puts/removes on `_items` will not alter the returned copy (and immutable `val` entries prevent entry mutation).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all practices that make `ProductInventory` thread-safe and bug-resistant at its API boundary:",
                        options = listOf(
                            "Keep `_items` `private`",
                            "Model `InventoryItem` fields with `val` and update via `.copy(...)`",
                            "Return `_items.toMap()` from `snapshot()`",
                            "Expose `val items: MutableMap<String, InventoryItem> = _items` publicly",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Exposing a public `MutableMap` breaks encapsulation and allows unvalidated negative quantities.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why should `var map = mutableMapOf(\"a\" to 1)` followed by `map += \"b\" to 2` be avoided?",
                        options = listOf(
                            "`+=` becomes ambiguous between `MutableMap.plusAssign` and `map = map.plus(...)`",
                            "`mutableMapOf` cannot contain strings",
                            "`+=` deletes existing keys",
                            "`to` only works with `val`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "The Kotlin compiler rejects `+=` when both mutating `plusAssign` and reassignable `var` `plus` apply.",
                    ),
                ),
                previousLessonId = "kt-lesson-201",
                nextLessonId = "kt-lesson-203",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 16,
            title = "Mutable and Immutable Collections",
            description = "Isolate mutable internals behind clean snapshots and build Practical Program 3: Product Inventory using MutableMap.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
