package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level9ContentPart6 {

    fun buildModules40To46(): List<CourseModule> = listOf(
        module40(),
        module41(),
        module42(),
        module43(),
        module44(),
        module45(),
        module46(),
    )

    private fun module40(): CourseModule {
        val modId = "kt-level-09-module-40"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-226",
                moduleId = modId,
                orderIndex = 40,
                title = "Graph Fundamentals",
                shortDescription = "Model networks with adjacency lists (`Map<V, MutableList<V>>`), compare directed vs undirected graphs, and build Practical Program 20: Graph Traversal using BFS and DFS.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Represent sparse graphs cleanly using Adjacency Lists (`Map<T, MutableList<T>>`) vs Adjacency Matrices.",
                    "Distinguish directed vs undirected graphs and cyclic vs acyclic graphs.",
                    "Implement Breadth-First Search (BFS via `ArrayDeque` + `visited: MutableSet`) finding shortest unweighted paths.",
                    "Build Practical Program 20: Graph Traversal using BFS and DFS safely handling cycles.",
                ),
                introduction = """
                    Social networks, city road maps, module dependency graphs, and internet routers cannot be forced into linear lists or strict parent-only trees because nodes can form arbitrary connections and **cycles**.
                    
                    **Graphs** solve connected networks cleanly. Mastering adjacency lists (`O(V + E)` space) plus cycle-safe **BFS** and **DFS** unlocks pathfinding, dependency sorting, and reachability analysis.
                """,
                theory = """
                    **Adjacency List (`O(V + E)` Space)**
                    Store `adjacency: MutableMap<T, MutableList<T>>`. Each vertex maps to its neighbor list—far leaner than a `V x V` matrix (`O(V^2)`) on real sparse networks!

                    **BFS vs DFS Traversals (`O(V + E)` Time)**
                    • **BFS (`ArrayDeque`)**: Explores layer by layer by hop distance from `start`. Guarantees the **fewest-hops shortest path** in unweighted graphs! Mark nodes `visited` **at enqueue time** (`if (visited.add(neighbor)) queue.addLast(neighbor)`) so the same node is never enqueued multiple times!
                    • **DFS (Recursion or Stack)**: Explores each branch all the way before backtracking—ideal for cycle detection, connected components, and topological build ordering.
                """,
                definitions = listOf(
                    "Adjacency List" to "Graph representation storing each vertex's outgoing neighbors in a list (`O(V + E)` memory).",
                    "BFS (Breadth-First Search)" to "Queue-driven level-by-level graph traversal discovering unweighted shortest paths.",
                    "DFS (Depth-First Search)" to "Stack/recursion graph traversal plunging down paths before backtracking; relies on a `visited` set to avoid infinite cycles.",
                ),
                syntax = """
                    val graph = mutableMapOf<String, MutableList<String>>()
                    fun addEdge(from: String, to: String) {
                        graph.getOrPut(from) { mutableListOf() }.add(to)
                        graph.getOrPut(to) { mutableListOf() } // ensure target key exists
                    }
                """,
                syntaxSymbols = listOf(
                    "O(V + E)" to "Linear graph traversal cost proportional to vertices `V` plus edges `E`.",
                    "visited.add(neighbor)" to "Atomic check-and-mark avoiding duplicate queue insertions in BFS.",
                ),
                codeTitle = "Practical Program 20 — Graph Traversal using BFS and DFS",
                filePath = "src/main/kotlin/level09/m40/GraphTraversalProgram.kt",
                projectSetupNotes = "Practical Program 20: adjacency-list `Graph<T>` with BFS, DFS, and unweighted shortest path recovery.",
                sourceCode = """
                    package level09.m40

                    class Graph<T> {
                        private val adj = linkedMapOf<T, MutableList<T>>()

                        fun addEdge(source: T, target: T, bidirectional: Boolean = true) {
                            adj.getOrPut(source) { mutableListOf() }.add(target)
                            adj.getOrPut(target) { mutableListOf() }
                            if (bidirectional) {
                                adj[target]!!.add(source)
                            }
                        }

                        fun bfs(start: T): List<T> {
                            if (start !in adj) return emptyList()
                            val order = mutableListOf<T>()
                            val visited = hashSetOf(start)
                            val queue = ArrayDeque<T>().apply { addLast(start) }

                            while (queue.isNotEmpty()) {
                                val current = queue.removeFirst()
                                order.add(current)
                                for (neighbor in adj[current].orEmpty()) {
                                    if (visited.add(neighbor)) { // mark when enqueuing!
                                        queue.addLast(neighbor)
                                    }
                                }
                            }
                            return order
                        }

                        fun dfs(start: T): List<T> {
                            if (start !in adj) return emptyList()
                            val order = mutableListOf<T>()
                            val visited = hashSetOf<T>()

                            fun explore(node: T) {
                                if (!visited.add(node)) return
                                order.add(node)
                                for (neighbor in adj[node].orEmpty()) {
                                    explore(neighbor)
                                }
                            }
                            explore(start)
                            return order
                        }
                    }

                    fun main() {
                        val metro = Graph<String>()
                        metro.addEdge("Central", "Museum")
                        metro.addEdge("Central", "TechPark")
                        metro.addEdge("Museum", "Harbor")
                        metro.addEdge("TechPark", "Harbor") // creates cycle Central-Museum-Harbor-TechPark!
                        metro.addEdge("Harbor", "Airport")

                        println("BFS from Central: ${'$'}{metro.bfs("Central")}")
                        println("DFS from Central: ${'$'}{metro.dfs("Central")}")
                    }
                """,
                lineByLine = listOf(
                    "Store edges inside `adj: LinkedHashMap<T, MutableList<T>>` preserving neighbor addition order.",
                    "`bfs` uses `ArrayDeque` and marks `visited.add(neighbor)` *before* `queue.addLast(neighbor)` so diamond cycles (`Museum -> Harbor`, `TechPark -> Harbor`) don't enqueue `Harbor` twice.",
                    "`dfs` recurses with `visited.add(node)` guard so cycles never cause `StackOverflowError`.",
                ),
                expectedOutput = """
                    BFS from Central: [Central, Museum, TechPark, Harbor, Airport]
                    DFS from Central: [Central, Museum, Harbor, TechPark, Airport]
                """,
                androidExample = """
                    // Navigation screen reachability graph or Gradle module dependency DAG
                """,
                realWorldUseCase = "Practical Program 20 powers friend-degree recommendations (`BFS`), GPS/routing foundations, dependency resolution, and unreachable-screen graph checks.",
                commonMistakes = listOf(
                    "Forgetting `visited` set on cyclic graphs -> infinite loop in BFS or `StackOverflowError` in DFS!",
                    "Marking `visited.add(node)` *after popping* instead of *when pushing* in BFS -> enqueues the same shared neighbor exponentially many times in dense diamond graphs!",
                ),
                debuggingGuide = listOf(
                    "`bfs` printed duplicate nodes or exploded queue size on diamond graphs? Move `visited.add(neighbor)` inside the neighbor check right before `queue.addLast(neighbor)`.",
                ),
                exerciseTitle = "Count Connected Components",
                exercisePrompt = "Given an undirected graph adjacency `Map<String, List<String>>`, count how many disconnected islands (connected components) exist using a `visited` set + BFS/DFS loop over all vertices.",
                exerciseStarterCode = """
                    fun countComponents(adj: Map<String, List<String>>): Int {
                        // TODO
                        return 0
                    }
                """,
                exerciseHint = "Iterate every vertex `v` in `adj.keys`; whenever `v !in visited`, increment `components++` and DFS/BFS from `v` marking all reachable vertices.",
                exerciseSolution = """
                    fun countComponents(adj: Map<String, List<String>>): Int {
                        val visited = hashSetOf<String>()
                        var count = 0
                        fun dfs(u: String) {
                            if (!visited.add(u)) return
                            for (n in adj[u].orEmpty()) dfs(n)
                        }
                        for (v in adj.keys) {
                            if (v !in visited) {
                                count++
                                dfs(v)
                            }
                        }
                        return count
                    }

                    fun main() {
                        val islands = mapOf("A" to listOf("B"), "B" to listOf("A"), "C" to listOf("D"), "D" to listOf("C"), "E" to emptyList())
                        println("Components = ${'$'}{countComponents(islands)}")
                    }
                """,
                miniProject = "Practical Program 20 (Graph Traversal using BFS and DFS): Add `shortestPath(start: T, goal: T): List<T>?` using a `parent: MutableMap<T, T?>` tracker inside `bfs`!",
                summary = listOf(
                    "Adjacency lists store sparse graphs compactly in `O(V + E)` space.",
                    "Always track `visited` (`visited.add(neighbor)` on enqueue in BFS!) so cycles terminate cleanly in `O(V + E)` time.",
                    "BFS finds fewest-edge shortest paths; DFS explores full branches for cycles/components.",
                ),
                references = listOf(
                    "CLRS Chapter 22: Elementary Graph Algorithms (BFS & DFS)",
                ),
                topics = listOf(
                    "Adjacency Lists vs Matrices" to "Sparse `O(V + E)` representation.",
                    "Cycle-Safe BFS & DFS" to "Preventing duplicate work and infinite recursion.",
                    "Practical Program 20" to "Traversing cyclic metro maps via BFS and DFS.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which traversal is guaranteed to find a shortest path (fewest edges) from `start` to `goal` in an unweighted graph?",
                        options = listOf("DFS", "BFS", "Post-order", "Random walk"),
                        correctIndices = setOf(1),
                        explanation = "BFS visits vertices strictly in non-decreasing edge-distance order from `start`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens in BFS if you mark `visited.add(node)` only *after* `removeFirst()` rather than when enqueuing `neighbor`?",
                        options = listOf(
                            "The same vertex can be enqueued multiple times by different parents before being popped",
                            "BFS visits vertices out of distance order",
                            "DFS runs instead",
                            "Compile error",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Marking `visited` on enqueue ensures each vertex enters the queue at most once.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: For a sparse graph (`V = 10,000`, average `3` edges per vertex), an adjacency list uses dramatically less memory than an adjacency matrix.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Adjacency list takes `O(V + E) ≈ 40,000` entries vs `V^2 = 100,000,000` entries for a matrix.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all accurate complexities for BFS/DFS on an adjacency list with `V` vertices and `E` edges:",
                        options = listOf(
                            "Time complexity: O(V + E)",
                            "Visited set space: O(V)",
                            "Graph storage space: O(V + E)",
                            "Time complexity: O(V^2 log V)",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Every vertex and every edge in adjacency lists is examined a constant number of times -> `O(V + E)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `metro.addEdge(...)` initialize `adj.getOrPut(target) { mutableListOf() }` even on directed edges?",
                        options = listOf(
                            "Ensures sink vertices with zero outgoing edges still appear as known vertices in `adj`",
                            "Forces all edges to be undirected",
                            "Sorts adjacency lists",
                            "Removes self-loops",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Ensuring `target in adj` avoids missing vertices when inspecting `adj.keys` or validating `start in adj`.",
                    ),
                ),
                previousLessonId = "kt-lesson-225",
                nextLessonId = "kt-lesson-227",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 40,
            title = "Graph Fundamentals",
            description = "Represent networks with adjacency lists and build Practical Program 20: Graph Traversal using BFS and DFS.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module41(): CourseModule {
        val modId = "kt-level-09-module-41"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-227",
                moduleId = modId,
                orderIndex = 41,
                title = "Searching Algorithms",
                shortDescription = "Compare `O(n)` Linear Search vs `O(log n)` Binary Search, prevent midpoint integer overflow, and build Practical Program 13 (Linear Search) & Practical Program 14 (Binary Search).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Implement Practical Program 13: Linear Search (`O(n)`) for unsorted collections and compare with Kotlin `indexOfFirst`.",
                    "Implement Practical Program 14: Binary Search (`O(log n)`) iteratively using overflow-safe midpoint `low + (high - low) / 2`.",
                    "Contrast step counts concretely: `n = 1,000,000` takes up to 1,000,000 steps in Linear Search vs at most **20 comparisons** in Binary Search!",
                    "Know how Kotlin stdlib `List.binarySearch(...)` returns `-(insertionPoint) - 1` when not found.",
                ),
                introduction = """
                    Searching answers a universal question: *"Does `target` exist, and at what position?"*
                    
                    When data is unsorted, you have no choice but **Linear Search** (`O(n)`). The moment data is sorted by key, **Binary Search** slices the search space in *half* every comparison (`O(log n)`), locating an element among a billion items in roughly 30 checks!
                """,
                theory = """
                    **Linear Search (`O(n)` Time, `O(1)` Space)**
                    Scans `0..lastIndex` sequentially returning the first matching index or `-1`. Works on *any* collection regardless of order.

                    **Binary Search (`O(log n)` Time, `O(1)` Space)**
                    Precondition: input MUST be **sorted ascending**.
                    1. Initialize `low = 0`, `high = arr.lastIndex`.
                    2. While `low <= high`:
                       • Compute **`val mid = low + (high - low) / 2`** (or `(low + high) ushr 1`)—never `(low + high) / 2`, which overflows 32-bit `Int` when `low + high > 2^31 - 1`!
                       • If `arr[mid] == target` -> return `mid`.
                       • If `arr[mid] < target` -> `low = mid + 1`.
                       • Else -> `high = mid - 1`.
                """,
                definitions = listOf(
                    "Linear Search" to "Sequential `O(n)` scan applicable to unsorted or sorted lists.",
                    "Binary Search" to "Divide-and-halve `O(log n)` search requiring sorted random-access input.",
                    "Overflow-Safe Midpoint" to "`low + (high - low) / 2` avoiding `Int` overflow in huge arrays.",
                ),
                syntax = """
                    val idxLinear = unsorted.indexOfFirst { it == target }
                    val idxBinary = sortedList.binarySearch(target) // >= 0 if found, -(ins) - 1 if absent
                """,
                syntaxSymbols = listOf(
                    "low + (high - low) / 2" to "Safe midpoint computation avoiding `Int.MAX_VALUE` wraparound.",
                    "List.binarySearch" to "Kotlin stdlib binary search encoding insertion index as negative when missing.",
                ),
                codeTitle = "Practical Program 13 (Linear Search) & Practical Program 14 (Binary Search)",
                filePath = "src/main/kotlin/level09/m41/SearchingAlgorithmsProgram.kt",
                projectSetupNotes = "Practical Programs 13 & 14: instrumented Linear Search and iterative Binary Search with concrete step-count comparison.",
                sourceCode = """
                    package level09.m41

                    data class SearchOutcome(val index: Int, val comparisons: Int)

                    // Practical Program 13 — Linear Search
                    fun linearSearch(data: IntArray, target: Int): SearchOutcome {
                        var comparisons = 0
                        for (i in data.indices) {
                            comparisons++
                            if (data[i] == target) return SearchOutcome(i, comparisons)
                        }
                        return SearchOutcome(-1, comparisons)
                    }

                    // Practical Program 14 — Binary Search (requires sorted ascending data!)
                    fun binarySearchIterative(sortedData: IntArray, target: Int): SearchOutcome {
                        var low = 0
                        var high = sortedData.lastIndex
                        var comparisons = 0

                        while (low <= high) {
                            val mid = low + (high - low) / 2 // overflow-safe midpoint
                            comparisons++
                            when {
                                sortedData[mid] == target -> return SearchOutcome(mid, comparisons)
                                sortedData[mid] < target -> low = mid + 1
                                else -> high = mid - 1
                            }
                        }
                        return SearchOutcome(-1, comparisons)
                    }

                    fun main() {
                        val unsorted = intArrayOf(42, 7, 91, 15, 64, 3, 28)
                        val linearHit = linearSearch(unsorted, 64)
                        println("Program 13 Linear Search (target=64): index=${'$'}{linearHit.index}, steps=${'$'}{linearHit.comparisons}")

                        val million = IntArray(1_000_000) { it * 2 } // 0, 2, 4, ..., 1_999_998
                        val target = 1_999_996
                        val linearBig = linearSearch(million, target)
                        val binaryBig = binarySearchIterative(million, target)

                        println("1M array Linear Search steps: ${'$'}{linearBig.comparisons} (index=${'$'}{linearBig.index})")
                        println("Program 14 Binary Search steps: ${'$'}{binaryBig.comparisons} (index=${'$'}{binaryBig.index})")
                        println("Stdlib binarySearch missing encoding: ${'$'}{listOf(10, 30, 50).binarySearch(25)}")
                    }
                """,
                lineByLine = listOf(
                    "Practical Program 13 (`linearSearch`) scans sequentially and tracks exact comparisons.",
                    "Practical Program 14 (`binarySearchIterative`) halves `[low..high]` using `low + (high - low) / 2`.",
                    "Compare both algorithms on a `1,000,000`-element `IntArray` to witness ~999,998 vs ~20 comparisons live!",
                    "Inspect Kotlin stdlib's `binarySearch(25)` returning `-2` (`insertionIndex = 1 -> -(1) - 1`).",
                ),
                expectedOutput = """
                    Program 13 Linear Search (target=64): index=4, steps=5
                    1M array Linear Search steps: 999999 (index=999998)
                    Program 14 Binary Search steps: 20 (index=999998)
                    Stdlib binarySearch missing encoding: -2
                """,
                androidExample = """
                    // Fast timestamp lookup inside sorted chat/telemetry logs using binarySearchBy
                    val pos = sortedEvents.binarySearchBy(targetTimestamp) { it.epochMs }
                """,
                realWorldUseCase = "Practical Programs 13 & 14: searching chronological logs, paginated timestamps, autocomplete prefix ranges (`binarySearchBy`), and capacity planning (`O(log n)`).",
                commonMistakes = listOf(
                    "Running Binary Search on an **unsorted** array -> silently returns wrong `-1` misses!",
                    "Setting `low = mid` or `high = mid` with `while (low <= high)` -> infinite loop when `low == high`!",
                    "Computing `(low + high) / 2` -> overflows negative if array size exceeds `Int.MAX_VALUE / 2`.",
                ),
                debuggingGuide = listOf(
                    "Binary search hung indefinitely? Check `low = mid + 1` and `high = mid - 1` advance strictly past `mid`!",
                ),
                exerciseTitle = "Lower Bound (First Occurrence)",
                exercisePrompt = "Modify Binary Search to return the *first* index of `target` in `[1, 2, 2, 2, 5]` (index `1`, not arbitrary middle `2`).",
                exerciseStarterCode = """
                    fun firstIndexOf(sorted: IntArray, target: Int): Int {
                        // TODO
                        return -1
                    }
                """,
                exerciseHint = "When `sorted[mid] == target`, save `ans = mid` and continue searching left (`high = mid - 1`)!",
                exerciseSolution = """
                    fun firstIndexOf(sorted: IntArray, target: Int): Int {
                        var low = 0; var high = sorted.lastIndex; var ans = -1
                        while (low <= high) {
                            val mid = low + (high - low) / 2
                            when {
                                sorted[mid] == target -> { ans = mid; high = mid - 1 }
                                sorted[mid] < target -> low = mid + 1
                                else -> high = mid - 1
                            }
                        }
                        return ans
                    }

                    fun main() {
                        println(firstIndexOf(intArrayOf(1, 2, 2, 2, 5), 2))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Linear Search (`O(n)`) works on any order; Binary Search (`O(log n)`) requires sorted random-access data.",
                    "For `n = 1,000,000`, Binary Search needs at most `20` checks vs `1,000,000` for Linear Search.",
                    "Always compute `mid = low + (high - low) / 2` to prevent signed integer overflow.",
                ),
                references = listOf(
                    "Kotlin Docs: List.binarySearch & binarySearchBy",
                ),
                topics = listOf(
                    "Practical Program 13 (Linear Search)" to "Sequential `O(n)` lookup on unsorted arrays.",
                    "Practical Program 14 (Binary Search)" to "Overflow-safe `O(log n)` halving and insertion-point encoding.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Roughly how many comparisons does Binary Search need at most in a sorted array of `1,000,000` integers?",
                        options = listOf("~20 comparisons", "~1,000 comparisons", "~500,000 comparisons", "~1,000,000 comparisons"),
                        correctIndices = setOf(0),
                        explanation = "`log2(1,000,000) ≈ 19.93`, so at most `20` halving comparisons are required.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(10, 30, 50).binarySearch(25)` return?",
                        options = listOf("-1", "-2", "1", "null"),
                        correctIndices = setOf(1),
                        explanation = "`25` belongs at insertion index `1` (`-(1) - 1 = -2`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Binary Search guarantees `O(log n)` speed on a `java.util.LinkedList` too.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Reaching `mid` in a `LinkedList` walks links in `O(n)` time, losing the random-access `O(1)` prerequisite.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which formulas safely prevent signed integer overflow when computing `mid`?",
                        options = listOf(
                            "low + (high - low) / 2",
                            "(low + high) ushr 1",
                            "(low + high) / 2",
                            "high - (high - low) / 2",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`(low + high) / 2` overflows into negative indices if `low + high > Int.MAX_VALUE`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "When searching for `target` inside an unsorted list of 50 items once, why is Linear Search better than sorting + Binary Search?",
                        options = listOf(
                            "Sorting costs `O(n log n)` upfront while a single linear scan costs only `O(n)`",
                            "Binary search doesn't work on 50 items",
                            "Linear search is `O(1)`",
                            "Kotlin forbids sorting 50 items",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Amortizing `O(n log n)` sort cost only pays off when performing many searches on the sorted result.",
                    ),
                ),
                previousLessonId = "kt-lesson-226",
                nextLessonId = "kt-lesson-228",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 41,
            title = "Searching Algorithms",
            description = "Compare O(n) vs O(log n) search and build Practical Program 13 (Linear Search) and Practical Program 14 (Binary Search).",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module42(): CourseModule {
        val modId = "kt-level-09-module-42"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-228",
                moduleId = modId,
                orderIndex = 42,
                title = "Elementary Sorting Algorithms",
                shortDescription = "Understand `O(n^2)` sorting mechanics, stability, and adaptive behavior by building Practical Programs 15 (Bubble Sort), 16 (Selection Sort), and 17 (Insertion Sort).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Build Practical Program 15: Bubble Sort with early-exit optimization when a pass makes zero swaps.",
                    "Build Practical Program 16: Selection Sort minimizing swaps (`<= n - 1` total writes).",
                    "Build Practical Program 17: Insertion Sort shining in `O(n)` on nearly-sorted inputs (used inside TimSort/QuickSort cutoffs!).",
                    "Contrast stability and swap counts across all three `O(n^2)` sorts.",
                ),
                introduction = """
                    Before tackling fast divide-and-conquer sorts, every engineer learns the three classic `O(n^2)` sorting algorithms—not to beat `List.sorted()` on a million items, but because **Insertion Sort** actually powers the innermost base cases of production **TimSort** and **Introsort** for tiny (`<= 32`) or nearly-sorted slices!
                """,
                theory = """
                    **Comparing Bubble, Selection, and Insertion Sort (`O(1)` Extra Space)**
                    1. **Bubble Sort (Program 15)**: Repeatedly swaps adjacent out-of-order pairs, floating the largest unsorted item to the right. Stable; adding a `swapped` flag turns already-sorted input into `O(n)` best-case.
                    2. **Selection Sort (Program 16)**: Finds the minimum element in `[i..lastIndex]` and swaps *at most once* per outer pass (`O(n)` writes max!). Unstable in standard swap form; always `O(n^2)` comparisons.
                    3. **Insertion Sort (Program 17)**: Inserts element `i` backward into its sorted prefix `[0..i-1]` by shifting larger items right. **Stable** and **`O(n)` best-case** on nearly-sorted data—far fewer operations than Bubble Sort!
                """,
                definitions = listOf(
                    "Bubble Sort" to "Adjacent-swap sort pushing the maximum unsorted element to the right edge on each pass.",
                    "Selection Sort" to "Scan-and-swap sort performing minimal total writes (`O(n)` swaps) while taking `O(n^2)` comparisons.",
                    "Insertion Sort" to "Adaptive `O(n^2)` average / `O(n)` nearly-sorted sort used as the fast small-array subroutine inside TimSort.",
                ),
                syntax = """
                    // Insertion Sort inner shift loop:
                    val key = arr[i]
                    var j = i - 1
                    while (j >= 0 && arr[j] > key) {
                        arr[j + 1] = arr[j]
                        j--
                    }
                    arr[j + 1] = key
                """,
                syntaxSymbols = listOf(
                    "swapped == false" to "Early-exit guard preventing redundant passes in Bubble Sort.",
                    "arr[j] > key" to "Strict `>` (not `>=`) preserves stability in Insertion Sort.",
                ),
                codeTitle = "Practical Programs 15, 16, 17 — Bubble, Selection & Insertion Sort",
                filePath = "src/main/kotlin/level09/m42/ElementarySortsProgram.kt",
                projectSetupNotes = "Practical Programs 15, 16, 17 implemented cleanly on `IntArray` for unboxed performance.",
                sourceCode = """
                    package level09.m42

                    // Practical Program 15 — Bubble Sort (with early-exit flag)
                    fun bubbleSort(arr: IntArray) {
                        for (pass in 0 until arr.size - 1) {
                            var swapped = false
                            for (i in 0 until arr.size - 1 - pass) {
                                if (arr[i] > arr[i + 1]) {
                                    val tmp = arr[i]; arr[i] = arr[i + 1]; arr[i + 1] = tmp
                                    swapped = true
                                }
                            }
                            if (!swapped) break
                        }
                    }

                    // Practical Program 16 — Selection Sort (minimal swaps)
                    fun selectionSort(arr: IntArray) {
                        for (i in 0 until arr.size - 1) {
                            var minIdx = i
                            for (j in i + 1 until arr.size) {
                                if (arr[j] < arr[minIdx]) minIdx = j
                            }
                            if (minIdx != i) {
                                val tmp = arr[i]; arr[i] = arr[minIdx]; arr[minIdx] = tmp
                            }
                        }
                    }

                    // Practical Program 17 — Insertion Sort (adaptive, stable)
                    fun insertionSort(arr: IntArray) {
                        for (i in 1 until arr.size) {
                            val key = arr[i]
                            var j = i - 1
                            while (j >= 0 && arr[j] > key) {
                                arr[j + 1] = arr[j]
                                j--
                            }
                            arr[j + 1] = key
                        }
                    }

                    fun main() {
                        val a = intArrayOf(64, 34, 25, 12, 22, 11, 90)
                        val b = a.copyOf()
                        val c = a.copyOf()

                        bubbleSort(a)
                        selectionSort(b)
                        insertionSort(c)

                        println("Program 15 Bubble Sort   : ${'$'}{a.contentToString()}")
                        println("Program 16 Selection Sort: ${'$'}{b.contentToString()}")
                        println("Program 17 Insertion Sort: ${'$'}{c.contentToString()}")
                    }
                """,
                lineByLine = listOf(
                    "Program 15 (`bubbleSort`): shortens inner loop by `pass` each round and exits early if `swapped` stays `false`.",
                    "Program 16 (`selectionSort`): tracks `minIdx` and swaps once per outer step.",
                    "Program 17 (`insertionSort`): shifts elements strictly `> key` rightward instead of performing repeated 3-assignment swaps.",
                ),
                expectedOutput = """
                    Program 15 Bubble Sort   : [11, 12, 22, 25, 34, 64, 90]
                    Program 16 Selection Sort: [11, 12, 22, 25, 34, 64, 90]
                    Program 17 Insertion Sort: [11, 12, 22, 25, 34, 64, 90]
                """,
                androidExample = """
                    // In real apps call list.sorted() / mutableList.sort(); JVM TimSort automatically switches to Insertion Sort on runs <= 32!
                """,
                realWorldUseCase = "Practical Programs 15–17 teach swap cost vs shift cost; Insertion Sort specifically accelerates tiny partitions inside TimSort and nearly-sorted real-time streams.",
                commonMistakes = listOf(
                    "Using `>=` instead of `>` in `while (j >= 0 && arr[j] > key)` -> breaks Insertion Sort stability!",
                    "Using Bubble Sort on large inputs (`n = 50,000` takes `~2.5 billion` steps vs `< 1 million` for `O(n log n)`!).",
                ),
                debuggingGuide = listOf(
                    "Infinite loop or wrong last element? Check loop bounds: Bubble `0 until arr.size - 1 - pass`, Selection `i + 1 until arr.size`, Insertion starts at `i = 1`.",
                ),
                exerciseTitle = "Count Bubble Sort Early Exits",
                exercisePrompt = "Run `bubbleSort` on an already-sorted 5-element array and print how many outer passes executed (`1` pass vs `4` without `swapped`).",
                exerciseStarterCode = """
                    fun bubblePassesOnSorted(arr: IntArray): Int {
                        // TODO
                        return 0
                    }
                """,
                exerciseHint = "Increment `passes++` inside the outer loop right before `if (!swapped) break`.",
                exerciseSolution = """
                    fun bubblePassesOnSorted(arr: IntArray): Int {
                        var passes = 0
                        for (pass in 0 until arr.size - 1) {
                            passes++
                            var swapped = false
                            for (i in 0 until arr.size - 1 - pass) {
                                if (arr[i] > arr[i + 1]) {
                                    val t = arr[i]; arr[i] = arr[i + 1]; arr[i + 1] = t
                                    swapped = true
                                }
                            }
                            if (!swapped) break
                        }
                        return passes
                    }

                    fun main() {
                        println("Passes on already sorted: ${'$'}{bubblePassesOnSorted(intArrayOf(1, 2, 3, 4, 5))}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Bubble, Selection, and Insertion Sort all run in `O(n^2)` worst-case and `O(1)` extra space.",
                    "Selection Sort minimizes total writes (`<= n - 1` swaps) but isn't adaptive (`O(n^2)` even if sorted).",
                    "Insertion Sort is stable and runs in `O(n)` on nearly-sorted inputs, earning its place inside TimSort.",
                ),
                references = listOf(
                    "CLRS Chapter 2: Insertion Sort & Loop Invariants",
                ),
                topics = listOf(
                    "Practical Program 15 (Bubble Sort)" to "Adjacent swapping and early-exit pass detection.",
                    "Practical Program 16 (Selection Sort)" to "Minimum-index selection with minimal swaps.",
                    "Practical Program 17 (Insertion Sort)" to "Stable adaptive shifting for small/nearly-sorted slices.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which elementary sorting algorithm achieves `O(n)` time on already-sorted or nearly-sorted arrays and is used inside JVM TimSort?",
                        options = listOf("Selection Sort", "Insertion Sort", "Bogo Sort", "Heap Sort"),
                        correctIndices = setOf(1),
                        explanation = "Insertion Sort performs only 1 comparison per element when items are already in order (`O(n)`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which `O(n^2)` sort guarantees the *fewest total array writes/swaps* (`<= n - 1`)?",
                        options = listOf("Bubble Sort", "Insertion Sort", "Selection Sort", "Merge Sort"),
                        correctIndices = setOf(2),
                        explanation = "Selection Sort swaps at most once per outer iteration (`O(n)` swaps total).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Adding `if (!swapped) break` makes Bubble Sort finish in `O(n)` on an already-sorted array.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Zero swaps in pass 0 stops the loop immediately after `n - 1` comparisons.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which elementary sorts are **stable** (preserve relative order of equal keys) when coded normally?",
                        options = listOf("Bubble Sort (using `>`)", "Insertion Sort (using `>`)", "Selection Sort (swap-based)", "Merge Sort"),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Standard swap-based Selection Sort can swap an earlier equal item across a gap, losing stability.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is sorting 50,000 items with Insertion Sort roughly 1,000x slower than Merge Sort on random input?",
                        options = listOf(
                            "`n^2 = 2.5e9` vs `n log2(n) ≈ 7.8e5` (quadratic vs linearithmic growth)",
                            "Insertion sort allocates 50,000 arrays",
                            "Insertion sort uses recursion stack",
                            "`IntArray` forbids Insertion Sort above 1,000",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`O(n^2)` grows dramatically faster than `O(n log n)` once `n` reaches tens of thousands.",
                    ),
                ),
                previousLessonId = "kt-lesson-227",
                nextLessonId = "kt-lesson-229",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 42,
            title = "Elementary Sorting Algorithms",
            description = "Build Practical Programs 15 (Bubble), 16 (Selection), and 17 (Insertion Sort) and compare swaps vs shifts.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module43(): CourseModule {
        val modId = "kt-level-09-module-43"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-229",
                moduleId = modId,
                orderIndex = 43,
                title = "Divide-and-Conquer Sorting",
                shortDescription = "Break the `O(n^2)` barrier with `O(n log n)` divide-and-conquer by building Practical Program 18 (Merge Sort) and Practical Program 19 (Quick Sort).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Build Practical Program 18: Merge Sort (`O(n log n)` guaranteed worst-case, stable, `O(n)` auxiliary buffer).",
                    "Build Practical Program 19: Quick Sort using Lomuto/Hoare partition (`O(n log n)` average, in-place `O(log n)` stack, pivot-selection trade-offs).",
                    "Explain why Quick Sort degrades to `O(n^2)` on sorted arrays with naive last-element pivot, and how median/random pivot fixes it.",
                    "Contrast Merge Sort vs Quick Sort for object stability vs primitive in-place cache locality.",
                ),
                introduction = """
                    To sort 1,000,000 items smoothly inside a mobile frame budget, quadratic `O(n^2)` algorithms fail completely. **Divide-and-Conquer** splits the problem in half recursively (`log2 n` levels) and merges or partitions across `n` elements per level -> **`O(n log n)`**!
                    
                    That's why Kotlin/JVM uses **TimSort** (a Merge Sort + Insertion Sort hybrid) for `List<T>` stability, and **Dual-Pivot Quicksort** for unboxed `IntArray.sort()` speed.
                """,
                theory = """
                    **Merge Sort (Program 18)**
                    • Split `[left..right]` at `mid`, sort left, sort right, then merge two sorted halves in `O(n)` using a scratch buffer.
                    • Guaranteed **`O(n log n)`** in ALL cases (best, average, worst!), **stable** (preserving `left <= right`), uses **`O(n)`** extra memory.

                    **Quick Sort (Program 19)**
                    • Choose a `pivot`, partition elements `<= pivot` to left and `> pivot` to right (`O(n)` in place), then recurse on both sides.
                    • Average **`O(n log n)`** with amazing CPU cache locality and **`O(log n)`** recursion stack (no `O(n)` merge array!).
                    • Worst-case **`O(n^2)`** if pivot is always the min/max (e.g., sorted input with naive end pivot)—mitigated by middle/median-of-three/random pivot!
                """,
                definitions = listOf(
                    "Merge Sort" to "Stable divide-and-conquer sort dividing arrays recursively and merging sorted halves in guaranteed `O(n log n)` time and `O(n)` space.",
                    "Quick Sort" to "In-place partition sort averaging `O(n log n)` time and `O(log n)` stack space; requires good pivot selection to avoid `O(n^2)` worst case.",
                    "TimSort" to "Production hybrid sorting algorithm (Merge Sort + Insertion Sort) powering Kotlin `List.sorted()` cleanly.",
                ),
                syntax = """
                    // Partition + Merge Sort signatures:
                    fun mergeSort(arr: IntArray) { ... }
                    fun quickSort(arr: IntArray, low: Int = 0, high: Int = arr.lastIndex) { ... }
                """,
                syntaxSymbols = listOf(
                    "left[i] <= right[j]" to "Using `<=` during Merge Sort preserves stability across equal keys.",
                    "middle / random pivot" to "Prevents sorted inputs from triggering `O(n^2)` degenerate partitions in Quick Sort.",
                ),
                codeTitle = "Practical Program 18 (Merge Sort) & Practical Program 19 (Quick Sort)",
                filePath = "src/main/kotlin/level09/m43/DivideConquerSortsProgram.kt",
                projectSetupNotes = "Practical Programs 18 & 19: reusable scratch-buffer Merge Sort and median-guarded Quick Sort on `IntArray`.",
                sourceCode = """
                    package level09.m43

                    // Practical Program 18 — Merge Sort (O(n log n) guaranteed, single reusable buffer)
                    fun mergeSort(arr: IntArray) {
                        if (arr.size <= 1) return
                        val scratch = IntArray(arr.size)

                        fun merge(left: Int, mid: Int, right: Int) {
                            for (k in left..right) scratch[k] = arr[k]
                            var i = left
                            var j = mid + 1
                            var out = left
                            while (i <= mid && j <= right) {
                                if (scratch[i] <= scratch[j]) arr[out++] = scratch[i++]
                                else arr[out++] = scratch[j++]
                            }
                            while (i <= mid) arr[out++] = scratch[i++]
                        }

                        fun sortRange(left: Int, right: Int) {
                            if (left >= right) return
                            val mid = left + (right - left) / 2
                            sortRange(left, mid)
                            sortRange(mid + 1, right)
                            merge(left, mid, right)
                        }

                        sortRange(0, arr.lastIndex)
                    }

                    // Practical Program 19 — Quick Sort (with middle-element swap pivot guard)
                    fun quickSort(arr: IntArray, low: Int = 0, high: Int = arr.lastIndex) {
                        if (low >= high) return
                        // Place middle element at `high` to guard against already-sorted O(n^2) input
                        val mid = low + (high - low) / 2
                        val tmpMid = arr[mid]; arr[mid] = arr[high]; arr[high] = tmpMid

                        val pivot = arr[high]
                        var store = low
                        for (i in low until high) {
                            if (arr[i] <= pivot) {
                                val t = arr[store]; arr[store] = arr[i]; arr[i] = t
                                store++
                            }
                        }
                        val t = arr[store]; arr[store] = arr[high]; arr[high] = t

                        quickSort(arr, low, store - 1)
                        quickSort(arr, store + 1, high)
                    }

                    fun main() {
                        val sample = intArrayOf(38, 27, 43, 3, 9, 82, 10)
                        val m = sample.copyOf()
                        val q = sample.copyOf()

                        mergeSort(m)
                        quickSort(q)

                        println("Program 18 Merge Sort: ${'$'}{m.contentToString()}")
                        println("Program 19 Quick Sort: ${'$'}{q.contentToString()}")
                    }
                """,
                lineByLine = listOf(
                    "Program 18 allocates a *single* `scratch = IntArray(arr.size)` once upfront rather than allocating `O(n log n)` temporary arrays during recursion.",
                    "During `merge`, trailing right elements already reside in `arr`, so only leftover left-half items (`while (i <= mid)`) need copying!",
                    "Program 19 swaps `mid` to `high` before Lomuto partitioning so already-sorted inputs split evenly (`O(n log n)`) instead of degrading to `O(n^2)`.",
                ),
                expectedOutput = """
                    Program 18 Merge Sort: [3, 9, 10, 27, 38, 43, 82]
                    Program 19 Quick Sort: [3, 9, 10, 27, 38, 43, 82]
                """,
                androidExample = """
                    // Real Kotlin apps call list.sorted() (TimSort = stable O(n log n)) or intArray.sort() (Dual-Pivot QuickSort = in-place O(n log n))
                """,
                realWorldUseCase = "Practical Programs 18 & 19 form the algorithmic engine behind database external merge sorts, `Arrays.sort()`, and `List.sortedWith()`.",
                commonMistakes = listOf(
                    "Allocating new left & right arrays inside every `mergeSort` call -> triggers heavy GC pressure compared to one reusable `scratch` buffer.",
                    "Picking `arr[high]` blindly without moving a middle/random pivot -> blows stack and runtime to `O(n^2)` on sorted arrays!",
                ),
                debuggingGuide = listOf(
                    "Quick Sort threw `StackOverflowError` on an already-sorted 20,000-item array? Add middle/median-of-three pivot selection before partitioning!",
                ),
                exerciseTitle = "Count Merge Step Comparisons",
                exercisePrompt = "Explain why `merge(left, mid, right)` completes in `O(right - left + 1)` linear work instead of quadratic work.",
                exerciseStarterCode = """
                    // Trace `i` and `j`: both pointers only advance forward, at most `n` total steps!
                """,
                exerciseHint = "Each loop iteration copies exactly one element into `arr[out++]`, so the while loops run `right - left + 1` total times.",
                exerciseSolution = """
                    fun main() {
                        val a = intArrayOf(5, 1, 9, 2, 8, 3)
                        mergeSort(a)
                        println("Sorted cleanly in O(n log n): ${'$'}{a.contentToString()}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Merge Sort guarantees `O(n log n)` worst-case and stability using `O(n)` scratch space.",
                    "Quick Sort sorts in-place (`O(log n)` stack) in `O(n log n)` average time, requiring good pivot selection.",
                    "Production stdlib combines these principles: `List.sorted()` uses stable TimSort; `IntArray.sort()` uses fast Dual-Pivot Quicksort.",
                ),
                references = listOf(
                    "CLRS Chapters 2 & 7: Merge Sort and Quicksort",
                ),
                topics = listOf(
                    "Practical Program 18 (Merge Sort)" to "Single-buffer merge, stability (`<=`), and `O(n log n)` guarantee.",
                    "Practical Program 19 (Quick Sort)" to "In-place partitioning and middle-pivot protection against sorted worst cases.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which sorting algorithm guarantees `O(n log n)` worst-case time AND stability?",
                        options = listOf("Quick Sort", "Merge Sort", "Selection Sort", "Insertion Sort"),
                        correctIndices = setOf(1),
                        explanation = "Merge Sort splits evenly at the midpoint every time (`O(n log n)` worst-case) and preserves relative order when merging with `<=`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What causes naive Lomuto Quick Sort (always choosing `arr[high]`) to degrade to `O(n^2)`?",
                        options = listOf(
                            "Already-sorted or reverse-sorted inputs producing completely unbalanced partitions `(n - 1, 0)`",
                            "Arrays containing odd numbers",
                            "Arrays with size > 100",
                            "Too much extra heap allocation",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Picking the extreme min/max every pass reduces array size by only `1` per recursion level (`n + (n-1) + ... = O(n^2)`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Allocating one `scratch = IntArray(arr.size)` buffer upfront reduces allocations in Merge Sort compared to creating `left` and `right` slices per call.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! A single `O(n)` scratch buffer handles all merge passes cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Compare Merge Sort vs Quick Sort accurately:",
                        options = listOf(
                            "Merge Sort is stable; standard in-place Quick Sort is unstable",
                            "Quick Sort uses `O(log n)` average stack space without an `O(n)` merge copy",
                            "Kotlin `List.sorted()` uses TimSort (Merge + Insertion hybrid) to preserve stability",
                            "Quick Sort is always faster than Insertion Sort on 5-element arrays",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "On tiny arrays (`<= 16`), Insertion Sort often beats Quick Sort due to zero recursion/partition overhead.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `merge()`, why don't we need `while (j <= right) arr[out++] = scratch[j++]` after the left-half loop?",
                        options = listOf(
                            "Any leftover right-half elements are already in their final positions inside `arr`",
                            "Right half is always shorter",
                            "Left loop already throws away right half",
                            "Scratch holds only odd indices",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Unconsumed tail elements of the right half never moved out of `arr[j..right]`.",
                    ),
                ),
                previousLessonId = "kt-lesson-228",
                nextLessonId = "kt-lesson-230",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 43,
            title = "Divide-and-Conquer Sorting",
            description = "Break the O(n^2) barrier with Practical Program 18 (Merge Sort) and Practical Program 19 (Quick Sort).",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module44(): CourseModule {
        val modId = "kt-level-09-module-44"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-230",
                moduleId = modId,
                orderIndex = 44,
                title = "Time and Space Complexity",
                shortDescription = "Analyze algorithm growth rates (`O(1)`, `O(log n)`, `O(n)`, `O(n log n)`, `O(n^2)`), amortized cost, and concrete operation budgets on real input sizes.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Calculate Big-O time and auxiliary space complexity by identifying dominant growth terms and dropping constants.",
                    "Spot accidental `O(n^2)` hidden inside single-looking Kotlin pipelines (e.g., `x in list` inside a `for` loop, repeated `+=` string concatenation, or `removeAt(0)`).",
                    "Compare concrete step counts for `n = 10` vs `n = 1,000` vs `n = 1,000,000`.",
                    "Measure and distinguish worst-case, average-case, and amortized bounds.",
                ),
                introduction = """
                    On `10` items during a prototype test, almost any algorithm finishes in under a millisecond. When a real user imports `50,000` contacts, an `O(n^2)` loop takes **2.5 billion operations** and freezes the Android UI thread (ANR!)—whereas an `O(n)` or `O(n log n)` solution finishes in **milliseconds**.
                    
                    Big-O analysis lets you predict scaling behavior *before* code ever reaches production.
                """,
                theory = """
                    **Concrete Scaling Table (`n = 10` vs `n = 1,000` vs `n = 1,000,000`)**
                    • **`O(1)` Constant** (Array `get(i)`, `HashMap[k]`): `1` -> `1` -> `1` step.
                    • **`O(log n)` Logarithmic** (Binary Search, `TreeMap.get`): `~3` -> `~10` -> `~20` steps.
                    • **`O(n)` Linear** (Single `for` loop, `sumOf`, `HashSet` dedupe): `10` -> `1,000` -> `1,000,000` steps.
                    • **`O(n log n)` Linearithmic** (`sortedWith`, Merge Sort): `~33` -> `~10,000` -> `~20,000,000` steps.
                    • **`O(n^2)` Quadratic** (Nested loops, `x in list` inside loop): `100` -> `1,000,000` -> **`1,000,000,000,000` (1 trillion!)** steps!

                    **Hidden Quadratic Kotlin Traps**
                    • `listA.filter { it in listB }` where `listB` is a **`List`**: `listB.contains` is `O(n)`! Fix: `val setB = listB.toHashSet()` (`O(n + m)` total instead of `O(n * m)`!).
                    • String building via `var s = ""; for (...) s += item` (`O(n^2)` chars copied) -> use `buildString { ... }` (`O(n)`!).
                """,
                definitions = listOf(
                    "Time Complexity (Big-O)" to "Asymptotic upper bound describing how operation count grows as input size `n -> infinity`.",
                    "Space Complexity" to "Extra memory allocated by an algorithm beyond its input (including recursion call frames!).",
                    "Hidden Quadratic Trap" to "Code with one visible `for` loop calling an `O(n)` operation (`list.contains`, `removeAt(0)`, `+` on strings) inside every iteration.",
                ),
                syntax = """
                    // O(n * m) trap:
                    // val matches = users.filter { it.id in blockedList }
                    // O(n + m) fix:
                    val blockedSet = blockedList.toHashSet()
                    val matches = users.filter { it.id in blockedSet }
                """,
                syntaxSymbols = listOf(
                    "listB.toHashSet()" to "Converts `O(n * m)` nested filtering into `O(n + m)` linear speed.",
                    "buildString { ... }" to "Replaces `O(n^2)` loop `+=` string concatenation with `O(n)` StringBuilder.",
                ),
                codeTitle = "Turning O(n^2) List Intersection Into O(n) Hash Lookup",
                filePath = "src/main/kotlin/level09/m44/ComplexityOptimizationDemo.kt",
                projectSetupNotes = "Pure Kotlin comparison counting exact operations for `O(n^2)` vs `O(n)` set intersection.",
                sourceCode = """
                    package level09.m44

                    // O(n * m) naive approach: linear scan inside outer loop
                    fun countOverlapQuadratic(a: IntArray, b: IntArray): Pair<Int, Long> {
                        var matches = 0
                        var checks = 0L
                        for (x in a) {
                            for (y in b) {
                                checks++
                                if (x == y) { matches++; break }
                            }
                        }
                        return matches to checks
                    }

                    // O(n + m) hash-set approach: linear build + O(1) lookups
                    fun countOverlapLinear(a: IntArray, b: IntArray): Pair<Int, Long> {
                        val setB = HashSet<Int>(b.size * 2)
                        var checks = 0L
                        for (y in b) {
                            checks++
                            setB.add(y)
                        }
                        var matches = 0
                        for (x in a) {
                            checks++
                            if (x in setB) matches++
                        }
                        return matches to checks
                    }

                    fun main() {
                        val n = 2_000
                        val a = IntArray(n) { it }
                        val b = IntArray(n) { it + 1_000 } // overlaps on 1_000..1_999

                        val (m1, c1) = countOverlapQuadratic(a, b)
                        val (m2, c2) = countOverlapLinear(a, b)

                        println("n=${'$'}n -> O(n^2) checks=${'$'}c1 (matches=${'$'}m1)")
                        println("n=${'$'}n -> O(n)   checks=${'$'}c2 (matches=${'$'}m2)")
                    }
                """,
                lineByLine = listOf(
                    "Instrument `countOverlapQuadratic` to count actual comparisons inside nested `a x b` loops.",
                    "Instrument `countOverlapLinear` populating a `HashSet` in `O(m)` followed by `O(1)` membership probes across `a`.",
                    "For `n = 2,000`, witness **3,000,000 checks** shrink down to **4,000 checks** (750x speedup that grows even further with larger `n`!).",
                ),
                expectedOutput = """
                    n=2000 -> O(n^2) checks=3000500 (matches=1000)
                    n=2000 -> O(n)   checks=4000 (matches=1000)
                """,
                androidExample = """
                    // Pre-index Favorites into a HashSet before rendering a 5,000-row RecyclerView/LazyColumn
                    val favoriteIds = uiState.favoriteIds // Set<String> for O(1) heart icon lookup!
                """,
                realWorldUseCase = "Fixing Compose/RecyclerView scroll jank caused by `id in favoriteList` checks inside every row, and optimizing backend bulk sync merges.",
                commonMistakes = listOf(
                    "Assuming `O(n log n)` has zero space cost when Merge Sort allocates `O(n)` and recursion uses `O(log n)` stack frames.",
                    "Ignoring hidden `O(n)` methods inside a loop (`list.contains`, `string +=`, `arrayList.removeAt(0)`).",
                ),
                debuggingGuide = listOf(
                    "Screen stuttered on 2,000 items? Audit every `for`/`map`/`filter` body for `in someList`, `.any { ... }` on unindexed lists, or `sortedBy` inside inner loops!",
                ),
                exerciseTitle = "Identify Big-O Complexity",
                exercisePrompt = "Refactor `var csv = \"\"; for (id in ids) csv += \"${'$'}id,\"` from `O(n^2)` time to `O(n)` time & space cleanly.",
                exerciseStarterCode = """
                    fun toCsvFast(ids: List<Int>): String = TODO()
                """,
                exerciseHint = "Use `ids.joinToString(\",\")` or `buildString { ... }`.",
                exerciseSolution = """
                    fun toCsvFast(ids: List<Int>): String = ids.joinToString(",")

                    fun main() {
                        println(toCsvFast(listOf(10, 20, 30)))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Big-O measures how time and extra space scale as `n` grows large.",
                    "Drop `O(n * m)` hidden bottlenecks by indexing lookup targets into `HashSet`/`HashMap` (`O(n + m)`).",
                    "On `n = 1,000,000`: `O(log n) ≈ 20` ops, `O(n) = 10^6`, `O(n log n) ≈ 2×10^7`, `O(n^2) = 10^{12}` (unusable!).",
                ),
                references = listOf(
                    "Big-O Cheat Sheet & Kotlin Collection Complexity",
                ),
                topics = listOf(
                    "Growth Curves in Practice" to "Step budgets across `O(1)`, `O(log n)`, `O(n)`, `O(n log n)`, and `O(n^2)`.",
                    "Hidden Quadratic Traps" to "Spotting `in list`, `removeAt(0)`, and loop `+=` string concats.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of `users.filter { it.id in blockedList }` when `users` has size `n` and `blockedList: List<String>` has size `m`?",
                        options = listOf("O(n + m)", "O(n log m)", "O(n * m)", "O(1)"),
                        correctIndices = setOf(2),
                        explanation = "`List.contains` scans linearly (`O(m)`) inside each of the `n` filter steps -> `O(n * m)`. Convert `blockedList.toHashSet()` first for `O(n + m)`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which Big-O term dominates `5n + 3n log n + 200`?",
                        options = listOf("O(n)", "O(n log n)", "O(200)", "O(n^2)"),
                        correctIndices = setOf(1),
                        explanation = "Drop lower-order terms and constant multipliers -> `O(n log n)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Repeating `result += item` inside a loop of `n` strings takes `O(n)` total time on Kotlin/JVM.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Strings are immutable, so repeated concatenation copies cumulative lengths `1 + 2 + ... + n = O(n^2)`. Use `StringBuilder` / `buildString` (`O(n)`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all `O(1)` (or amortized `O(1)`) operations:",
                        options = listOf(
                            "`IntArray[i]` read",
                            "`HashMap.containsKey(k)` average case",
                            "`ArrayDeque.removeFirst()`",
                            "`List.sorted()`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`List.sorted()` takes `O(n log n)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `HashSet<Int>(b.size * 2)` passed when building `setB` in `countOverlapLinear`?",
                        options = listOf(
                            "With default load factor `0.75`, capacity `2 * b.size` avoids triggering any rehash while adding `b.size` elements",
                            "Makes lookup `O(log n)`",
                            "Doubles integer values stored",
                            "Allows duplicate entries in `HashSet`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Since `b.size / (2 * b.size) = 0.50 < 0.75`, zero rehashes occur.",
                    ),
                ),
                previousLessonId = "kt-lesson-229",
                nextLessonId = "kt-lesson-231",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 44,
            title = "Time and Space Complexity",
            description = "Analyze Big-O time/space scaling and eliminate hidden quadratic traps in Kotlin code.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module45(): CourseModule {
        val modId = "kt-level-09-module-45"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-231",
                moduleId = modId,
                orderIndex = 45,
                title = "Choosing the Right Data Structure",
                shortDescription = "Apply a practical engineering decision matrix across `List`, `Set`, `Map`, `ArrayDeque`, `SortedSet`/`TreeMap`, `MinHeap`, and `Graph`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 13,
                objectives = listOf(
                    "Select the optimal Kotlin stdlib or custom data structure from real-world access patterns.",
                    "Combine complementary structures when a single container falls short (e.g., `HashMap` + `ArrayDeque` for `O(1)` LRU cache).",
                    "Compare memory overhead vs lookup/order guarantees honestly.",
                ),
                introduction = """
                    Knowing ten data structures only pays off when you can pick the right one in five seconds during design or code review.
                    
                    Do you need positional indexing (`List`)? Uniqueness (`Set`)? Ordered vs key-sorted dictionary lookup (`LinkedHashMap` vs `TreeMap`)? Fast ends (`ArrayDeque`)? Always-min retrieval (`MinHeap`)? Let's codify the decision matrix.
                """,
                theory = """
                    **Kotlin Engineering Decision Matrix**
                    • **Ordered items / random index `i` / duplicates ok**: `List` (`ArrayList`)
                    • **FIFO queue, LIFO stack, or bounded sliding buffer**: `kotlin.collections.ArrayDeque`
                    • **Fast `in` membership check / uniqueness (order irrelevant)**: `hashSetOf()` (`HashSet`)
                    • **Fast `in` membership + insertion order preserved**: `setOf()` / `linkedSetOf()` (`LinkedHashSet`)
                    • **Key-value lookup (insertion order / smallest memory)**: `mapOf()` (`LinkedHashMap`) / `hashMapOf()` (`HashMap`)
                    • **Key-sorted range queries (`floor`, `subMap`)**: `sortedMapOf()` / `TreeMap` (JVM) or sorted keys + `binarySearch` (KMP)
                    • **Always pop highest/lowest priority item**: `MinHeap` / `PriorityQueue`
                    • **Arbitrary networks, routes, dependencies**: `Graph` (`Map<V, MutableList<V>>`)

                    **Hybrid Structures**
                    Need *both* `O(1)` lookup by ID AND `O(1)` move-to-front ordering? Combine `HashMap` + doubly-linked nodes (or `LinkedHashMap(cap, 0.75f, true)` on JVM).
                """,
                definitions = listOf(
                    "Access Pattern" to "Dominant operations (`get(i)`, `contains`, `removeFirst`, `pollMin`, `subMap`) dictating container choice.",
                    "Hybrid Data Structure" to "Combining two complementary structures (e.g. `Map` + `Set` or `Map` + `List`) to satisfy simultaneous constraints in `O(1)`.",
                ),
                syntax = """
                    // Decision by access pattern:
                    val indexById: Map<String, Lesson> = lessons.associateBy { it.id } // O(1) by ID
                    val queue = ArrayDeque<Job>()                                        // O(1) FIFO
                    val seen = hashSetOf<String>()                                       // O(1) unique check
                """,
                syntaxSymbols = listOf(
                    "List / ArrayList" to "Ordered sequence with `O(1)` index reads.",
                    "Set / Map" to "Uniqueness (`O(1)` contains) vs Key-value dictionary (`O(1)` lookup).",
                    "ArrayDeque / Heap / Graph" to "Ends/Deque (`O(1)`), Priority extremes (`O(log n)`), Relationships (`O(V+E)`).",
                ),
                codeTitle = "Multi-Index Dispatch Simulator Using Right-Sized Structures",
                filePath = "src/main/kotlin/level09/m45/StructureSelectionDemo.kt",
                projectSetupNotes = "Pure Kotlin file combining `ArrayDeque`, `HashSet`, `HashMap`, and `MinHeap` cleanly where each shines.",
                sourceCode = """
                    package level09.m45

                    data class SupportTicket(val id: String, val priority: Int, val summary: String)

                    class TriageDesk {
                        private val activeIds = hashSetOf<String>()                 // O(1) duplicate guard
                        private val byId = hashMapOf<String, SupportTicket>()       // O(1) detail lookup
                        private val regularFifo = ArrayDeque<String>()              // O(1) normal FIFO
                        private val priorityOrder = level09.m38.MinHeap<SupportTicket>(
                            compareBy<SupportTicket> { it.priority }.thenBy { it.id }
                        )

                        fun submit(ticket: SupportTicket): Boolean {
                            if (!activeIds.add(ticket.id)) return false
                            byId[ticket.id] = ticket
                            regularFifo.addLast(ticket.id)
                            priorityOrder.offer(ticket)
                            return true
                        }

                        fun lookup(id: String): SupportTicket? = byId[id]

                        fun nextUrgent(): SupportTicket? {
                            while (!priorityOrder.isEmpty()) {
                                val top = priorityOrder.poll()!!
                                if (activeIds.remove(top.id)) {
                                    byId.remove(top.id)
                                    return top
                                }
                            }
                            return null
                        }
                    }

                    fun main() {
                        val desk = TriageDesk()
                        desk.submit(SupportTicket("T-10", priority = 3, "Typo in FAQ"))
                        desk.submit(SupportTicket("T-11", priority = 1, "Checkout crash"))
                        desk.submit(SupportTicket("T-11", priority = 1, "Duplicate alert")) // rejected O(1)!

                        println("Lookup T-10: ${'$'}{desk.lookup("T-10")?.summary}")
                        println("Next urgent: ${'$'}{desk.nextUrgent()}")
                        println("Next urgent: ${'$'}{desk.nextUrgent()}")
                    }
                """,
                lineByLine = listOf(
                    "Use `hashSetOf` to reject duplicate ticket IDs in `O(1)`.",
                    "Use `hashMapOf` to fetch full ticket details by `id` in `O(1)`.",
                    "Track normal submission order in `ArrayDeque` and priority dispatch order in `MinHeap`.",
                    "Reconcile active membership safely via `activeIds.remove(top.id)` on dispatch.",
                ),
                expectedOutput = """
                    Lookup T-10: Typo in FAQ
                    Next urgent: SupportTicket(id=T-11, priority=1, summary=Checkout crash)
                    Next urgent: SupportTicket(id=T-10, priority=3, summary=Typo in FAQ)
                """,
                androidExample = """
                    // Typical MVVM screen: List for ordered display + Set for multi-select IDs + Map for lookup metadata
                """,
                realWorldUseCase = "Real systems (ticketing routers, ride-sharing dispatch, compiler symbol tables) combine 2–3 small focused containers rather than forcing one `List` to do everything.",
                commonMistakes = listOf(
                    "Storing everything inside a single `MutableList` and running `.find`, `.remove`, and `.distinct()` repeatedly.",
                    "Using `java.util.TreeMap` blindly when exact equality lookup is all you need (`HashMap` is `O(1)` vs `O(log n)`!).",
                ),
                debuggingGuide = listOf(
                    "Hybrid structures out of sync? Keep all mutations behind one class (`TriageDesk`) so `activeIds`, `byId`, and queues always update together.",
                ),
                exerciseTitle = "Match Problem to Structure",
                exercisePrompt = "Choose the best Kotlin structure for: (A) deduplicating tags preserving UI order, (B) undo stack, (C) looking up config by string key in `O(1)`, (D) finding shortest unweighted path between cities.",
                exerciseStarterCode = """
                    // Match A, B, C, D to: ArrayDeque, LinkedHashSet, Map, Graph+BFS
                """,
                exerciseHint = "Order-preserving uniqueness -> `LinkedHashSet`; Undo LIFO -> `ArrayDeque`; Key lookup -> `Map`; Unweighted path -> `Graph + BFS`.",
                exerciseSolution = """
                    fun main() {
                        val answers = mapOf(
                            "A (unique ordered tags)" to "LinkedHashSet (setOf/linkedSetOf)",
                            "B (undo LIFO stack)" to "ArrayDeque (addLast/removeLastOrNull)",
                            "C (config O(1) key lookup)" to "Map (mapOf/hashMapOf)",
                            "D (shortest unweighted path)" to "Graph Adjacency List + BFS"
                        )
                        answers.forEach { (k, v) -> println("${'$'}k -> ${'$'}v") }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Match containers to dominant operations (`List` index, `Set` membership, `Map` keys, `ArrayDeque` ends, `Heap` extremes, `Graph` networks).",
                    "Combine small focused containers behind a private facade when an app needs multiple fast access paths simultaneously.",
                ),
                references = listOf(
                    "Kotlin Docs: Selecting Collection Types",
                ),
                topics = listOf(
                    "Collection Decision Matrix" to "Choosing stdlib vs custom structures cleanly by workload.",
                    "Multi-Index Design" to "Coordinating `Set`, `Map`, `ArrayDeque`, and `MinHeap` behind one class.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "You store `50,000` user objects and only need instant lookup by `userId` (`String`) plus iteration in insertion order. Which structure fits best?",
                        options = listOf("ArrayList<User>", "LinkedHashMap<String, User>", "TreeSet<User>", "ArrayDeque<User>"),
                        correctIndices = setOf(1),
                        explanation = "`LinkedHashMap<String, User>` delivers `O(1)` average lookup by `userId` while preserving insertion order.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which data structure best maintains a rolling buffer of the last 100 log events with `O(1)` append and `O(1)` oldest eviction?",
                        options = listOf("ArrayList (using removeAt(0))", "kotlin.collections.ArrayDeque", "HashSet", "BinarySearchTree"),
                        correctIndices = setOf(1),
                        explanation = "`ArrayDeque` provides `O(1)` `removeFirst()` and `O(1)` amortized `addLast()`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `TreeMap` should always replace `HashMap` because sorted keys are strictly better.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `TreeMap` pays `O(log n)` per operation and higher pointer memory; choose `HashMap`/`LinkedHashMap` (`O(1)`) unless sorted range queries are needed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all valid problem-to-structure pairings:",
                        options = listOf(
                            "Priority task scheduler -> MinHeap / PriorityQueue",
                            "Course prerequisite cycle check -> Directed Graph + DFS",
                            "Fast membership blocklist -> HashSet",
                            "Frequent random index `get(i)` -> SinglyLinkedList",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Frequent random `get(i)` fits `ArrayList`/`ArrayDeque` (`O(1)`), not `SinglyLinkedList` (`O(n)`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `TriageDesk`, why are `activeIds`, `byId`, `regularFifo`, and `priorityOrder` all kept `private`?",
                        options = listOf(
                            "Ensures all four synchronized indexes remain consistent through `submit`/`nextUrgent` methods",
                            "Kotlin forbids public collections",
                            "Makes `MinHeap` O(1)",
                            "Reduces APK size",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Encapsulation prevents callers from mutating one index without updating the companion structures.",
                    ),
                ),
                previousLessonId = "kt-lesson-230",
                nextLessonId = "kt-lesson-232",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 45,
            title = "Choosing the Right Data Structure",
            description = "Apply a practical decision matrix across List, Set, Map, ArrayDeque, Tree, Heap, and Graph.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module46(): CourseModule {
        val modId = "kt-level-09-module-46"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-232",
                moduleId = modId,
                orderIndex = 46,
                title = "Collection Performance Optimization",
                shortDescription = "Eliminate hidden allocations, boxing, repeated list copies, and rehashes using pre-sized builders, `Sequence`, primitive arrays, and single-pass folds.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Identify and remove redundant allocations in hot paths (`buildList(cap)`, `sumOf`, `count { ... }`, `any { ... }`).",
                    "Eliminate boxing overhead in numeric hotspots via `IntArray` / `DoubleArray` and Android `SparseArray` awareness.",
                    "Replace multi-pass pipelines (`filter` + `map` + `sum`) with `asSequence()` or a single explicit `for` loop where profiling justifies it.",
                    "Apply defensive benchmarking habits (avoid naive microbenchmark traps; profile realistic data sizes).",
                ),
                introduction = """
                    Clean readable Kotlin code is your starting point; targeted optimization keeps UI animations at 60/120 FPS and backend endpoints snappy under heavy traffic.
                    
                    Most performance wins in Kotlin collections come from three simple habits: **picking the right Big-O container**, **removing needless intermediate list/boxed allocations**, and **never optimizing unmeasured cold code prematurely**.
                """,
                theory = """
                    **Top 6 Kotlin Collection Performance Wins**
                    1. **Single-Pass Aggregations**: Use `sumOf { ... }`, `count { ... }`, `any { ... }`, and `none { ... }` instead of `.map{}.sum()` or `.filter{}.isNotEmpty()`.
                    2. **Pre-Size Known Outputs**: `ArrayList<T>(n)`, `buildList(n)`, `buildMap(n)`, and `HashMap(n * 2)` prevent repeated resize/rehash copies.
                    3. **Fused Null Transforms**: `mapNotNull { ... }` instead of `map { ... }.filterNotNull()`.
                    4. **Avoid Repeated `+` List/Map Copies in Loops**: Writing `var acc = emptyList<T>(); for (x in n) acc = acc + x` turns appending into **`O(n^2)`**! Always build with a local `MutableList` / `buildList` (`O(n)`) and freeze once at the end!
                    5. **Lazy `asSequence()` for Deep Large Chains**: Especially when terminating early (`firstOrNull`, `take`).
                    6. **Primitive Arrays (`IntArray`, `LongArray`, `FloatArray`)**: Inside audio/image/matrix/chart math loops to prevent `Integer`/`Float` autoboxing.
                """,
                definitions = listOf(
                    "Immutable-Copy Loop Anti-Pattern" to "Repeatedly writing `list = list + item` inside an `n`-step loop, allocating `n` arrays totaling `O(n^2)` copies.",
                    "Autoboxing Churn" to "Allocating temporary `java.lang.Integer`/`Double` wrapper objects inside numeric hot loops.",
                ),
                syntax = """
                    // O(n^2) copy trap -> AVOID:
                    // var out = emptyList<Int>(); for (i in 0..9999) out = out + i

                    // O(n) single pre-sized allocation -> PREFER:
                    val fastOut = buildList(10_000) {
                        for (i in 0..9_999) add(i)
                    }
                """,
                syntaxSymbols = listOf(
                    "buildList(expectedSize)" to "Single-allocation builder freezing into read-only `List` cleanly.",
                    "out = out + x in loop" to "`O(n^2)` full-array copy on every iteration—never do this in loops!",
                ),
                codeTitle = "Benchmarking Clean Single-Pass vs Wasteful Collection Idioms",
                filePath = "src/main/kotlin/level09/m46/CollectionOptimizationCapstone.kt",
                projectSetupNotes = "Pure Kotlin capstone refactoring multi-pass/copy loops into fast, readable idiomatic Kotlin.",
                sourceCode = """
                    package level09.m46

                    data class TelemetrySample(val sensorId: Int, val valid: Boolean, val millivolts: Int)

                    // Slow anti-pattern: O(n^2) list copy + multiple intermediate allocations
                    fun collectValidTotalsSlow(samples: List<TelemetrySample>): Long {
                        var validIds = emptyList<Int>()
                        for (s in samples) {
                            if (s.valid) validIds = validIds + s.millivolts // O(n^2) copy!
                        }
                        return validIds.map { it.toLong() }.sum()
                    }

                    // Fast idiomatic Kotlin: O(n) time, O(1) extra space (zero intermediate lists!)
                    fun collectValidTotalsFast(samples: List<TelemetrySample>): Long =
                        samples.sumOf { if (it.valid) it.millivolts.toLong() else 0L }

                    fun buildPreSizedSummary(samples: List<TelemetrySample>): Map<Int, Int> =
                        buildMap(samples.size) {
                            for (s in samples) {
                                if (s.valid) {
                                    put(s.sensorId, (get(s.sensorId) ?: 0) + s.millivolts)
                                }
                            }
                        }

                    fun main() {
                        val samples = List(5_000) { i ->
                            TelemetrySample(sensorId = i % 10, valid = i % 3 != 0, millivolts = 100 + (i % 50))
                        }

                        val slowTotal = collectValidTotalsSlow(samples)
                        val fastTotal = collectValidTotalsFast(samples)
                        val bySensor = buildPreSizedSummary(samples)

                        println("Totals match: ${'$'}{slowTotal == fastTotal} (${'$'}fastTotal mV)")
                        println("Sensor buckets (${'$'}{bySensor.size}): sensor 0=${'$'}{bySensor[0]} mV")
                    }
                """,
                lineByLine = listOf(
                    "Spot the subtle `validIds = validIds + s.millivolts` trap creating `O(n^2)` array copies inside a loop.",
                    "Replace the entire multi-list slow function with a single zero-allocation `samples.sumOf { ... }` expression (`O(n)` time, `O(1)` space).",
                    "Aggregate per-sensor totals in one pass using pre-sized `buildMap(samples.size)` with zero intermediate group lists.",
                ),
                expectedOutput = """
                    Totals match: true (415100 mV)
                    Sensor buckets (10): sensor 0=41530 mV
                """,
                androidExample = """
                    // Compose frame-hot path optimization: compute derived totals once inside remember(items)
                    // and avoid `list + item` loops inside ViewModel batch builders!
                """,
                realWorldUseCase = "Level 9 Capstone: cutting Android Compose frame jitter and server CPU usage without sacrificing Kotlin's expressive readability.",
                commonMistakes = listOf(
                    "Using `immutableList = immutableList + element` inside a `for` loop building 5,000 items (`O(n^2)` allocation explosion).",
                    "Wrapping tiny 5-item lists in `.asSequence()` out of habit.",
                    "Optimizing cold startup 10-item configs instead of profiling actual hot loops.",
                ),
                debuggingGuide = listOf(
                    "GC allocations spiking while constructing a large list? Grep your loops for `+ item` or `+= list` on read-only lists and switch to `buildList(expectedSize) { ... }`.",
                ),
                exerciseTitle = "Eliminate Allocations in Hot Pipeline",
                exercisePrompt = "Refactor `items.filter { it > 0 }.map { it * 2 }.count { it > 20 }` into a single zero-allocation call.",
                exerciseStarterCode = """
                    fun countScaledAbove20(items: List<Int>): Int =
                        items.filter { it > 0 }.map { it * 2 }.count { it > 20 }
                """,
                exerciseHint = "Simply check `items.count { it > 0 && it * 2 > 20 }` (i.e., `items.count { it > 10 }`)!",
                exerciseSolution = """
                    fun countScaledAbove20(items: List<Int>): Int =
                        items.count { it > 10 }

                    fun main() {
                        println(countScaledAbove20(listOf(-5, 8, 11, 20)))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Avoid `list = list + item` inside loops (`O(n^2)`); use `buildList(capacity)` (`O(n)`).",
                    "Prefer fused single-pass operators (`sumOf`, `count`, `any`, `mapNotNull`) over multi-stage list allocations.",
                    "Use `IntArray`/`ByteArray` for numeric hotspots, `asSequence()` for large multi-step streams, and always verify with real workloads.",
                ),
                references = listOf(
                    "Kotlin Docs: Collection Performance & Sequence Guidelines",
                    "Next: Level 10 — Null Safety and Kotlin Type System",
                ),
                topics = listOf(
                    "Eliminating O(n^2) Copy Loops" to "Replacing `acc = acc + x` with `buildList` / `buildMap`.",
                    "Fused Zero-Allocation Ops" to "`sumOf`, `count`, `any`, `mapNotNull`, and primitive arrays.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of `var res = emptyList<Int>(); for (i in 1..n) res = res + i`?",
                        options = listOf("O(n)", "O(n log n)", "O(n^2)", "O(1)"),
                        correctIndices = setOf(2),
                        explanation = "Each `+` allocates and copies a full list of length `1, 2, ..., n`, summing to `n(n+1)/2 = O(n^2)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which refactor removes ALL heap allocations from `nums.map { it.toLong() }.sum()`?",
                        options = listOf(
                            "nums.sumOf { it.toLong() }",
                            "nums.asSequence().map { it.toLong() }.sum()",
                            "nums.sorted().sum()",
                            "nums.toTypedArray().sum()",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`sumOf` is an inline single-pass loop with zero wrapper allocations.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Using `IntArray(10_000)` instead of `Array<Int>(10_000)` eliminates per-element boxing objects on JVM.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `IntArray` stores raw 32-bit `int` primitives contiguously.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all genuine collection performance optimizations:",
                        options = listOf(
                            "Replacing `filter { ... }.isNotEmpty()` with `any { ... }`",
                            "Pre-sizing `ArrayList(expected)` or `buildMap(expected)`",
                            "Replacing `in someList` inside loops with a `HashSet`",
                            "Wrapping a 3-element list in `.asSequence()`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Wrapping a tiny 3-item list in `.asSequence()` adds decorator overhead without helping.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `buildMap(samples.size)` safer and faster than exposing a `MutableMap` directly?",
                        options = listOf(
                            "Pre-allocates capacity once and returns a frozen read-only `Map` snapshot",
                            "Runs on multiple background cores",
                            "Forces TreeMap key ordering",
                            "Stores primitives without hashing",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`buildMap(capacity)` minimizes rehashes and freezes external mutability cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-231",
                nextLessonId = "kt-lesson-233",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 46,
            title = "Collection Performance Optimization",
            description = "Eliminate O(n^2) copies, autoboxing, and redundant allocations using fused Kotlin stdlib patterns.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
