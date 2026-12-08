package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level9ContentPart5 {

    fun buildModules33To39(): List<CourseModule> = listOf(
        module33(),
        module34(),
        module35(),
        module36(),
        module37(),
        module38(),
        module39(),
    )

    private fun module33(): CourseModule {
        val modId = "kt-level-09-module-33"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-219",
                moduleId = modId,
                orderIndex = 33,
                title = "Queue Data Structure",
                shortDescription = "Master FIFO (First-In, First-Out) circular/two-pointer queues vs naive `removeAt(0)` traps, and build Practical Program 10: Custom Queue Implementation.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Explain FIFO (First-In, First-Out) queue operations: `enqueue`, `dequeue`, and `peek`.",
                    "See why naive `ArrayList.removeAt(0)` makes dequeue `O(n)` while a circular ring buffer or `ArrayDeque` achieves `O(1)` amortized.",
                    "Build Practical Program 10: Custom Queue Implementation backed by a dynamically resizing circular array.",
                ),
                introduction = """
                    Queues power print spoolers, network packet buffers, BFS shortest-path algorithms, and task dispatchers: the earliest element enqueued is always the first dequeued (**FIFO**).
                    
                    While a beginner might write `removeAt(0)` on an `ArrayList`, shifting millions of elements on every dequeue turns a queue into an `O(n^2)` bottleneck. Building a circular-array `CustomQueue<T>` shows you exactly how `kotlin.collections.ArrayDeque` achieves `O(1)` amortized `enqueue` and `dequeue`!
                """,
                theory = """
                    **Why Circular Buffers Beat `ArrayList.removeAt(0)`**
                    Instead of shifting elements left when removing the front item, keep two indices inside an array `elements`:
                    • `head` points to the current front slot.
                    • `tail` points to the next free write slot (`(head + count) % capacity`).
                    On `dequeue()`, read `elements[head]`, null out `elements[head] = null` (so GC isn't blocked!), advance `head = (head + 1) % capacity`, and decrement `count`—all in **`O(1)`**!
                    When `count == capacity`, allocate a `2x` larger array copying elements linearly from `head` in `O(n)` (`O(1)` amortized per `enqueue`).
                """,
                definitions = listOf(
                    "FIFO (First-In, First-Out)" to "Scheduling discipline removing elements strictly in arrival order.",
                    "Circular Buffer Queue" to "Array wrapping `head` and `tail` indices modulo `capacity` for `O(1)` dequeue without element shifting.",
                    "enqueue / dequeue / peek" to "Canonical queue operations: insert at tail, remove from head, read head.",
                ),
                syntax = """
                    val stdQueue = ArrayDeque<String>()
                    stdQueue.addLast("Job-1")
                    val nextJob = stdQueue.removeFirstOrNull()
                """,
                syntaxSymbols = listOf(
                    "(head + 1) % capacity" to "Circular index wraparound back to slot 0 cleanly.",
                    "removeFirstOrNull()" to "Idiomatic `ArrayDeque` stdlib FIFO dequeue returning `null` if empty.",
                ),
                codeTitle = "Practical Program 10 — Custom Queue Implementation",
                filePath = "src/main/kotlin/level09/m33/CustomQueueProgram.kt",
                projectSetupNotes = "Practical Program 10: educational auto-resizing circular array `CustomQueue<T>` avoiding `removeAt(0)` shifting.",
                sourceCode = """
                    package level09.m33

                    class CustomQueue<T>(initialCapacity: Int = 4) {
                        private var buffer = arrayOfNulls<Any?>(initialCapacity.coerceAtLeast(2))
                        private var head = 0
                        private var count = 0

                        val size: Int get() = count
                        fun isEmpty(): Boolean = count == 0

                        fun enqueue(item: T) {
                            if (count == buffer.size) grow()
                            val tail = (head + count) % buffer.size
                            buffer[tail] = item
                            count++
                        }

                        @Suppress("UNCHECKED_CAST")
                        fun dequeue(): T? {
                            if (count == 0) return null
                            val value = buffer[head] as T
                            buffer[head] = null // avoid retaining removed references
                            head = (head + 1) % buffer.size
                            count--
                            return value
                        }

                        @Suppress("UNCHECKED_CAST")
                        fun peek(): T? = if (count == 0) null else buffer[head] as T

                        private fun grow() {
                            val next = arrayOfNulls<Any?>(buffer.size * 2)
                            for (i in 0 until count) {
                                next[i] = buffer[(head + i) % buffer.size]
                            }
                            buffer = next
                            head = 0
                        }
                    }

                    fun main() {
                        val printSpooler = CustomQueue<String>(initialCapacity = 2)
                        printSpooler.enqueue("Invoice-101.pdf")
                        printSpooler.enqueue("Syllabus.pdf")
                        println("Next up (peek): ${'$'}{printSpooler.peek()}")
                        println("Printing: ${'$'}{printSpooler.dequeue()}")

                        // Wraps around and triggers resize seamlessly:
                        printSpooler.enqueue("Report.pdf")
                        printSpooler.enqueue("Badge.png")
                        while (!printSpooler.isEmpty()) {
                            println("Printing: ${'$'}{printSpooler.dequeue()}")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Allocate a backing `arrayOfNulls<Any?>` with `head` and `count` tracking occupied positions.",
                    "`enqueue` grows the buffer dynamically (`2x`) only when full, then writes at `(head + count) % buffer.size`.",
                    "`dequeue` reads `buffer[head]`, clears the slot to `null` (preventing loitering memory leaks!), and wraps `head` in `O(1)`.",
                    "`grow()` unwraps existing items linearly starting at `0` so circular order stays contiguous.",
                ),
                expectedOutput = """
                    Next up (peek): Invoice-101.pdf
                    Printing: Invoice-101.pdf
                    Printing: Syllabus.pdf
                    Printing: Report.pdf
                    Printing: Badge.png
                """,
                androidExample = """
                    // Offline analytics upload queue using stdlib ArrayDeque in production
                    val uploadQueue = ArrayDeque<String>()
                    uploadQueue.addLast("event_lesson_opened")
                    val nextEvent = uploadQueue.removeFirstOrNull()
                """,
                realWorldUseCase = "Practical Program 10 powers task schedulers, message brokers, breadth-first search queues, and bounded audio frame buffers.",
                commonMistakes = listOf(
                    "Forgetting `buffer[head] = null` on dequeue -> keeps popped objects alive until overwritten (memory leak!).",
                    "Using `ArrayList.removeAt(0)` for large queues instead of circular indexing (`O(n)` vs `O(1)`).",
                ),
                debuggingGuide = listOf(
                    "Items dequeued in wrong order after `grow()`? Verify `grow()` copies `(head + i) % buffer.size` into `next[i]` and resets `head = 0`!",
                ),
                exerciseTitle = "Queue To-List Snapshot Helper",
                exercisePrompt = "Add a non-destructive `toList(): List<T>` method inside `CustomQueue` preserving FIFO order without modifying `head` or `count`.",
                exerciseStarterCode = """
                    // Given buffer, head, count inside CustomQueue<T>:
                    // fun toList(): List<T> = TODO()
                """,
                exerciseHint = "Iterate `0 until count` and read `buffer[(head + i) % buffer.size] as T` via `List(count) { ... }`.",
                exerciseSolution = """
                    @Suppress("UNCHECKED_CAST")
                    fun <T> snapshotCircular(buffer: Array<Any?>, head: Int, count: Int): List<T> =
                        List(count) { i -> buffer[(head + i) % buffer.size] as T }

                    fun main() {
                        val buf = arrayOf<Any?>("C", null, "A", "B")
                        println(snapshotCircular<String>(buf, head = 2, count = 3))
                    }
                """,
                miniProject = "Practical Program 10 (Custom Queue Implementation): Add `clear()` resetting all slots to `null`, `head = 0`, `count = 0`, and implement `Iterable<T>`.",
                summary = listOf(
                    "FIFO queues dequeue elements strictly in arrival order.",
                    "Circular buffers achieve `O(1)` `dequeue` and amortized `O(1)` `enqueue` without shifting elements.",
                    "Always null out popped array slots so removed objects can be garbage collected.",
                ),
                references = listOf(
                    "Kotlin Docs: ArrayDeque Circular Array Internals",
                ),
                topics = listOf(
                    "FIFO Queue Discipline" to "`enqueue`, `dequeue`, and `peek` invariants.",
                    "Circular Array Mechanics" to "Modulo wraparound, zero-loitering `null` clears, and `2x` growth.",
                    "Practical Program 10" to "Implementing a resizing circular `CustomQueue<T>`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of `dequeue()` in our circular-array `CustomQueue`?",
                        options = listOf("O(1)", "O(log n)", "O(n)", "O(n^2)"),
                        correctIndices = setOf(0),
                        explanation = "Reading `buffer[head]` and advancing `head = (head + 1) % buffer.size` takes constant `O(1)` time with zero shifting.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `dequeue()` explicitly execute `buffer[head] = null` before advancing `head`?",
                        options = listOf(
                            "Prevents obsolete object references from remaining reachable in the backing array (memory leak)",
                            "Zeros out primitive integers",
                            "Sorts the remaining items",
                            "Prevents array resizing",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Clearing popped array slots prevents object loitering so the garbage collector can reclaim dequeued items immediately.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val q = CustomQueue<Int>(); q.enqueue(5); q.enqueue(8); q.dequeue(); q.enqueue(12)`, what does `q.peek()` return?",
                        options = listOf("5", "8", "12", "null"),
                        correctIndices = setOf(1),
                        explanation = "`5` was dequeued first; `8` is now at the front (`head`), with `12` behind it.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `ArrayList.removeAt(0)` is just as fast as `ArrayDeque.removeFirst()` for a queue holding 100,000 items.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! `ArrayList.removeAt(0)` shifts 99,999 references (`O(n)`), whereas `ArrayDeque.removeFirst()` simply wraps `head` in `O(1)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why must `grow()` copy elements using `(head + i) % buffer.size` instead of `buffer.copyOf()`?",
                        options = listOf(
                            "Logical order may wrap past the end of `buffer` back to index `0`; straight copy leaves a gap in the middle!",
                            "`copyOf` only works for `IntArray`",
                            "`buffer` is always sorted backward",
                            "`copyOf` deletes index `0`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Wrapped elements sit logically from `head..end` followed by `0..tail`, so unrolling `(head + i) % size` restores contiguous `0..count-1` order.",
                    ),
                ),
                previousLessonId = "kt-lesson-218",
                nextLessonId = "kt-lesson-220",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 33,
            title = "Queue Data Structure",
            description = "Master FIFO queues, circular buffer wraparound, and build Practical Program 10: Custom Queue Implementation.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module34(): CourseModule {
        val modId = "kt-level-09-module-34"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-220",
                moduleId = modId,
                orderIndex = 34,
                title = "Deque and ArrayDeque",
                shortDescription = "Use Kotlin's multiplatform `ArrayDeque<T>` as a unified double-ended queue supporting `O(1)` amortized front AND back operations.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 12,
                objectives = listOf(
                    "Perform `O(1)` amortized double-ended pushes/pops (`addFirst`, `addLast`, `removeFirstOrNull`, `removeLastOrNull`).",
                    "Use `ArrayDeque` cleanly for sliding window maximum, palindrome checks, and work-stealing buffers.",
                    "Know `ArrayDeque` implements `MutableList` in Kotlin, giving both deque ops AND `get(i)` in `O(1)`.",
                ),
                introduction = """
                    A **Deque** (Double-Ended Queue, pronounced *"deck"*) allows `O(1)` insertion and deletion at **both** front and back. Kotlin's `kotlin.collections.ArrayDeque<T>` builds this right into the multiplatform standard library—giving you a Stack, a Queue, AND a `MutableList` in one cache-friendly circular array!
                """,
                theory = """
                    **Why `ArrayDeque<T>` Is Kotlin's Swiss-Army Sequence**
                    • **As FIFO Queue**: `addLast` + `removeFirstOrNull`
                    • **As LIFO Stack**: `addLast` + `removeLastOrNull`
                    • **As Sliding Window**: Push candidates at `addLast`, evict expired front items with `removeFirst`, trim worse candidates from the back with `removeLast`!
                    • **Indexed `MutableList`**: Supports `deque[i]` in `O(1)` and safe nulls (`firstOrNull()`, `lastOrNull()`).
                """,
                definitions = listOf(
                    "Deque (Double-Ended Queue)" to "Linear collection supporting efficient `O(1)` insertions and removals at both head and tail.",
                    "Monotonic Deque" to "Deque pattern keeping elements sorted monotonically for `O(n)` sliding-window max/min problems.",
                ),
                syntax = """
                    val dq = ArrayDeque(listOf("B", "C"))
                    dq.addFirst("A") // [A, B, C]
                    dq.addLast("D")  // [A, B, C, D]
                """,
                syntaxSymbols = listOf(
                    "addFirst / addLast" to "Amortized `O(1)` prepending or appending.",
                    "removeFirstOrNull / removeLastOrNull" to "Non-throwing removals from either end.",
                ),
                codeTitle = "Double-Ended History & Sliding Window Max Using ArrayDeque",
                filePath = "src/main/kotlin/level09/m34/ArrayDequePatterns.kt",
                projectSetupNotes = "Pure Kotlin file solving bounded undo-history and `O(n)` sliding-window max via `kotlin.collections.ArrayDeque`.",
                sourceCode = """
                    package level09.m34

                    fun slidingWindowMax(nums: IntArray, k: Int): List<Int> {
                        if (k <= 0 || nums.isEmpty()) return emptyList()
                        val indices = ArrayDeque<Int>() // stores decreasing candidate indices
                        val result = ArrayList<Int>(nums.size - k + 1)

                        for (i in nums.indices) {
                            while (indices.isNotEmpty() && indices.first() <= i - k) {
                                indices.removeFirst() // out of left window edge
                            }
                            while (indices.isNotEmpty() && nums[indices.last()] <= nums[i]) {
                                indices.removeLast() // never can beat nums[i]
                            }
                            indices.addLast(i)
                            if (i >= k - 1) {
                                result.add(nums[indices.first()])
                            }
                        }
                        return result
                    }

                    fun main() {
                        val dq = ArrayDeque(listOf(2, 3))
                        dq.addFirst(1)
                        dq.addLast(4)
                        println("Deque: ${'$'}dq, poppedFirst=${'$'}{dq.removeFirstOrNull()}, poppedLast=${'$'}{dq.removeLastOrNull()}")

                        val maxes = slidingWindowMax(intArrayOf(1, 3, -1, -3, 5, 3, 6, 7), k = 3)
                        println("Sliding window max (k=3): ${'$'}maxes")
                    }
                """,
                lineByLine = listOf(
                    "Maintain candidate indices inside an `ArrayDeque<Int>` ordered from largest value (`first()`) to smallest (`last()`).",
                    "Drop expired indices that slid out left of `i - k` via `removeFirst()`.",
                    "Pop smaller trailing values via `removeLast()` before appending `i`, achieving **`O(n)` total** runtime across all windows!",
                    "Also demonstrate basic front/back ops on `ArrayDeque`.",
                ),
                expectedOutput = """
                    Deque: [1, 2, 3, 4], poppedFirst=1, poppedLast=4
                    Sliding window max (k=3): [3, 3, 5, 5, 6, 7]
                """,
                androidExample = """
                    // Bounded in-memory breadcrumb trail capping size in O(1) via removeFirst()
                    if (trail.size == maxBreadcrumbs) trail.removeFirst()
                    trail.addLast(eventName)
                """,
                realWorldUseCase = "Fixed-cap recent action logs, `O(n)` telemetry peak trackers, palindrome checkers, and work-stealing thread pools.",
                commonMistakes = listOf(
                    "Calling `removeFirst()` / `removeLast()` on empty `ArrayDeque` -> throws `NoSuchElementException`; prefer `removeFirstOrNull()` / `removeLastOrNull()` when uncertain.",
                    "Confusing `kotlin.collections.ArrayDeque` with `java.util.ArrayDeque` (Kotlin's own version implements `MutableList` and works across KMP!).",
                ),
                debuggingGuide = listOf(
                    "Unresolved `ArrayDeque` overload or missing `get(index)`? Check imports—ensure no accidental `import java.util.ArrayDeque` shadows `kotlin.collections.ArrayDeque`!",
                ),
                exerciseTitle = "Palindrome Checker Using ArrayDeque",
                exercisePrompt = "Check if a normalized string is a palindrome by populating an `ArrayDeque<Char>` and comparing `removeFirst()` with `removeLast()` while `size > 1`.",
                exerciseStarterCode = """
                    fun isPalindromeDeque(text: String): Boolean {
                        // TODO
                        return false
                    }
                """,
                exerciseHint = "Filter letters/digits lowercase into `ArrayDeque`, loop `while (dq.size > 1) if (dq.removeFirst() != dq.removeLast()) return false`.",
                exerciseSolution = """
                    fun isPalindromeDeque(text: String): Boolean {
                        val dq = ArrayDeque<Char>()
                        for (c in text.lowercase()) if (c.isLetterOrDigit()) dq.addLast(c)
                        while (dq.size > 1) {
                            if (dq.removeFirst() != dq.removeLast()) return false
                        }
                        return true
                    }

                    fun main() {
                        println(isPalindromeDeque("Race car!"))
                        println(isPalindromeDeque("Kotlin"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`kotlin.collections.ArrayDeque` delivers `O(1)` amortized front/back operations + `O(1)` indexed access.",
                    "Avoid importing `java.util.ArrayDeque` so code stays multiplatform and gains `MutableList` extensions.",
                    "Front + back pops unlock clean palindrome checks and `O(n)` monotonic sliding-window algorithms.",
                ),
                references = listOf(
                    "Kotlin Stdlib: kotlin.collections.ArrayDeque",
                ),
                topics = listOf(
                    "Unified Stack/Queue/List" to "Using `ArrayDeque` as a portable `MutableList` with `O(1)` ends.",
                    "Monotonic Deque" to "Solving sliding-window maximum in linear `O(n)` time.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which operations run in `O(1)` amortized time on `kotlin.collections.ArrayDeque`?",
                        options = listOf(
                            "addFirst, addLast, removeFirst, removeLast, and get(i)",
                            "Only addLast and removeLast",
                            "Inserting in the exact middle `add(size / 2, x)`",
                            "contains(x)",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Circular indexing makes both ends AND random `get(i)` constant time (`O(1)` amortized).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "After `val d = ArrayDeque<Int>(); d.addLast(10); d.addFirst(20); d.addLast(30); println(d)`, what prints?",
                        options = listOf("[10, 20, 30]", "[20, 10, 30]", "[30, 10, 20]", "[20, 30, 10]"),
                        correctIndices = setOf(1),
                        explanation = "`10` -> `[20, 10]` -> `[20, 10, 30]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `kotlin.collections.ArrayDeque<T>` implements `MutableList<T>`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Unlike `java.util.ArrayDeque`, Kotlin's `ArrayDeque` implements `AbstractMutableList<E>`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Why is `slidingWindowMax` `O(n)` despite nested `while` loops?",
                        options = listOf(
                            "Every index `i` is pushed to the deque at most once and popped at most once",
                            "Each `while` body can run at most `2n` total iterations across the entire loop",
                            "Because `ArrayDeque` is sorted via TimSort on every iteration",
                            "Total pop work amortizes to `O(1)` per element",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Amortized accounting proves each element enters and leaves the monotonic deque at most once -> `O(n)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why prefer `removeFirstOrNull()` over `removeFirst()` when reading from a queue that could be empty?",
                        options = listOf(
                            "`removeFirstOrNull()` returns `null` cleanly instead of throwing `NoSuchElementException`",
                            "`removeFirst()` returns `Unit`",
                            "`removeFirstOrNull()` doesn't remove the element",
                            "`removeFirst()` is O(n)",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Null-safe `removeFirstOrNull()` turns empty-queue checks into clean Elvis/safe-call handling.",
                    ),
                ),
                previousLessonId = "kt-lesson-219",
                nextLessonId = "kt-lesson-221",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 34,
            title = "Deque and ArrayDeque",
            description = "Use Kotlin's multiplatform ArrayDeque for O(1) double-ended operations and sliding-window patterns.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module35(): CourseModule {
        val modId = "kt-level-09-module-35"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-221",
                moduleId = modId,
                orderIndex = 35,
                title = "Linked List Implementation",
                shortDescription = "Build a pointer-based `SinglyLinkedList<T>` from scratch with `Node<T>`, head/tail pointers, in-place reversal, and Practical Program 11: Custom Singly Linked List Implementation.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Model linked nodes (`class Node<T>(var value: T, var next: Node<T>? = null)`) with `head`, `tail`, and `size` invariants.",
                    "Implement `prepend` (`O(1)`), tail `append` (`O(1)` using `tail`), `removeFirst` (`O(1)`), and `reverseInPlace` (`O(n)` time, `O(1)` space).",
                    "Build Practical Program 11: Custom Singly Linked List Implementation supporting `Iterable<T>`.",
                ),
                introduction = """
                    While `ArrayDeque` handles everyday queues in production Kotlin, understanding **linked node pointers** is non-negotiable for mastering trees, graphs, LRU caches, lock-free queues, and technical interviews.
                    
                    Building a custom `SinglyLinkedList<T>` trains your brain to trace pointer rewiring (`prev -> curr -> next`) safely without dropping references or losing `tail` updates.
                """,
                theory = """
                    **Anatomy of a Singly Linked List**
                    • `head`: points to node 0 (`null` if empty).
                    • `tail`: points to the last node (`null` if empty; keeping `tail` turns `append` from `O(n)` into **`O(1)`**!).
                    • **Empty/Single-Node Edge Case**: Whenever removing the *only* remaining node (`size == 1 -> 0`), you **must** set **both** `head = null` AND `tail = null`!

                    **Classic Three-Pointer In-Place Reversal (`O(n)` Time, `O(1)` Space)**
                    Maintain `prev = null`, `curr = head`. At each step:
                    1. `val next = curr.next` (save remainder before breaking link!)
                    2. `curr.next = prev` (flip pointer backward!)
                    3. `prev = curr; curr = next`
                    4. Swap `head` and `tail`!
                """,
                definitions = listOf(
                    "Singly Linked Node" to "Heap object containing a payload `value` and a single nullable reference `next` to the successor node.",
                    "Tail Pointer" to "Maintained reference to the final node making tail insertion `O(1)` instead of walking from `head`.",
                    "In-Place Pointer Reversal" to "Flipping every `next` link backward using three local pointer variables in `O(1)` auxiliary space.",
                ),
                syntax = """
                    private class Node<T>(var value: T, var next: Node<T>? = null)
                    fun prepend(value: T) {
                        head = Node(value, head)
                        if (tail == null) tail = head
                        size++
                    }
                """,
                syntaxSymbols = listOf(
                    "head / tail" to "Anchor pointers invariant: both `null` when empty, equal when `size == 1`.",
                    "curr.next = prev" to "Core pointer-reversal step after caching `val next = curr.next`.",
                ),
                codeTitle = "Practical Program 11 — Custom Singly Linked List Implementation",
                filePath = "src/main/kotlin/level09/m35/SinglyLinkedListProgram.kt",
                projectSetupNotes = "Practical Program 11: custom educational `SinglyLinkedList<T>` implementing `Iterable<T>` with `O(1)` `prepend`/`append`/`removeFirst` and `O(1)`-space reversal.",
                sourceCode = """
                    package level09.m35

                    class SinglyLinkedList<T> : Iterable<T> {
                        private class Node<T>(var value: T, var next: Node<T>? = null)

                        private var head: Node<T>? = null
                        private var tail: Node<T>? = null
                        var size: Int = 0
                            private set

                        fun isEmpty(): Boolean = size == 0

                        fun prepend(value: T) {
                            head = Node(value, head)
                            if (tail == null) tail = head
                            size++
                        }

                        fun append(value: T) {
                            val node = Node(value)
                            if (isEmpty()) {
                                head = node
                                tail = node
                            } else {
                                tail?.next = node
                                tail = node
                            }
                            size++
                        }

                        fun removeFirst(): T? {
                            val currentHead = head ?: return null
                            head = currentHead.next
                            if (head == null) tail = null // crucial when last element removed!
                            size--
                            return currentHead.value
                        }

                        fun reverseInPlace() {
                            var prev: Node<T>? = null
                            var curr = head
                            tail = head
                            while (curr != null) {
                                val savedNext = curr.next
                                curr.next = prev
                                prev = curr
                                curr = savedNext
                            }
                            head = prev
                        }

                        override fun iterator(): Iterator<T> = object : Iterator<T> {
                            private var cursor = head
                            override fun hasNext(): Boolean = cursor != null
                            override fun next(): T {
                                val node = cursor ?: throw NoSuchElementException()
                                cursor = node.next
                                return node.value
                            }
                        }
                    }

                    fun main() {
                        val list = SinglyLinkedList<Int>()
                        list.append(20)
                        list.append(30)
                        list.prepend(10)
                        println("Initial (${'$'}{list.size}): ${'$'}{list.toList()}")

                        list.reverseInPlace()
                        println("Reversed in place: ${'$'}{list.toList()}")
                        println("Removed first: ${'$'}{list.removeFirst()}, Remaining: ${'$'}{list.toList()}")
                    }
                """,
                lineByLine = listOf(
                    "Keep `Node` private inside `SinglyLinkedList` so callers cannot corrupt links directly.",
                    "`prepend` inserts ahead of `head` in `O(1)` and sets `tail` if the list was empty.",
                    "`append` links after `tail` in `O(1)` without traversing all nodes.",
                    "`removeFirst` clears `tail = null` whenever `head` becomes `null`.",
                    "`reverseInPlace` flips links with 3 pointers (`prev`, `curr`, `savedNext`) and updates `head` and `tail`.",
                ),
                expectedOutput = """
                    Initial (3): [10, 20, 30]
                    Reversed in place: [30, 20, 10]
                    Removed first: 30, Remaining: [20, 10]
                """,
                androidExample = """
                    // Use custom node chains for educational/algorithmic tasks or LRU cache buckets;
                    // for regular app lists keep ArrayList / ArrayDeque.
                """,
                realWorldUseCase = "Practical Program 11 builds pointer-manipulation mastery used directly in Binary Trees, Graph adjacency nodes, Git commit chains, and Fast/Slow cycle detection.",
                commonMistakes = listOf(
                    "Forgetting `if (head == null) tail = null` in `removeFirst()` when removing the last node -> subsequent `append()` links to a dead orphan node!",
                    "Overwriting `curr.next = prev` BEFORE saving `val savedNext = curr.next` -> drops the rest of the list!",
                ),
                debuggingGuide = listOf(
                    "List vanished after `append` following `removeFirst` on a 1-element list? Check that `removeFirst` resets `tail = null` when `head == null`.",
                ),
                exerciseTitle = "Middle Element via Slow & Fast Pointers",
                exercisePrompt = "Explain and write a helper returning the middle value in a single pass using two pointers (`slow` moves 1 step, `fast` moves 2 steps) on a `SinglyLinkedList` or `List`.",
                exerciseStarterCode = """
                    // Given Node(value, next) starting at head:
                    // Advance slow = slow.next, fast = fast.next.next while fast?.next != null
                """,
                exerciseHint = "When `fast` reaches the tail (`fast == null || fast?.next == null`), `slow` sits right at the midpoint!",
                exerciseSolution = """
                    class SLNode<T>(val value: T, var next: SLNode<T>? = null)

                    fun <T> findMiddle(head: SLNode<T>?): T? {
                        var slow = head
                        var fast = head
                        while (fast?.next != null) {
                            slow = slow?.next
                            fast = fast.next?.next
                        }
                        return slow?.value
                    }

                    fun main() {
                        val n = SLNode(1, SLNode(2, SLNode(3, SLNode(4, SLNode(5)))))
                        println("Middle = ${'$'}{findMiddle(n)}")
                    }
                """,
                miniProject = "Practical Program 11 (Custom Singly Linked List Implementation): Add `removeLast(): T?` (explaining why single links make `removeLast` `O(n)` unless doubly-linked!) and `contains(target: T): Boolean`.",
                summary = listOf(
                    "Maintaining both `head` and `tail` gives `O(1)` `prepend`, `append`, and `removeFirst`.",
                    "Always preserve `head == null <-> tail == null` invariants on boundary edits.",
                    "Three-pointer traversal reverses a linked list in `O(n)` time and `O(1)` extra space.",
                ),
                references = listOf(
                    "Classic Algorithms: Linked List Pointer Invariants & Floyd's Tortoise-Hare",
                ),
                topics = listOf(
                    "Head & Tail Invariants" to "Keeping `O(1)` ends synchronized on empty and single-node transitions.",
                    "In-Place Reversal" to "Rewiring `curr.next` safely without extra allocation.",
                    "Practical Program 11" to "Building an `Iterable` `SinglyLinkedList<T>`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of `removeLast()` on a *singly* linked list even when a `tail` pointer exists?",
                        options = listOf("O(1)", "O(log n)", "O(n)", "O(n log n)"),
                        correctIndices = setOf(2),
                        explanation = "A singly linked `tail` has no `prev` pointer, so finding the second-to-last node requires walking `O(n)` steps from `head`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What bug happens if `removeFirst()` updates `head = currentHead.next` when removing the *only* element without updating `tail`?",
                        options = listOf(
                            "`tail` still points to the removed node, breaking future `append()` calls",
                            "`head` becomes cyclic",
                            "`size` becomes negative automatically",
                            "`prepend` becomes O(n)",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Future `append` would attach onto the stale `tail` rather than resetting `head`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `reverseInPlace()` requires allocating a new `Node` for every element in the list.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Reversing reuses existing nodes by flipping `next` pointers in `O(1)` extra space.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which operations run in `O(1)` on `SinglyLinkedList` (with `head` and `tail` pointers)?",
                        options = listOf("prepend(value)", "append(value)", "removeFirst()", "get(index)"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Random index `get(index)` walks `index` hops from `head` (`O(n)`).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `reverseInPlace()`, why must `val savedNext = curr.next` run BEFORE `curr.next = prev`?",
                        options = listOf(
                            "Otherwise `curr.next` is overwritten with `prev` and the link to the remaining unreversed nodes is lost",
                            "Kotlin forbids assigning `var next` inside `while`",
                            "To sort nodes by value",
                            "To increment `size`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Saving `savedNext` preserves access to the rest of the forward chain before redirecting `curr.next` backward.",
                    ),
                ),
                previousLessonId = "kt-lesson-220",
                nextLessonId = "kt-lesson-222",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 35,
            title = "Linked List Implementation",
            description = "Build Practical Program 11: Custom Singly Linked List with head/tail invariants and O(1)-space reversal.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module36(): CourseModule {
        val modId = "kt-level-09-module-36"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-222",
                moduleId = modId,
                orderIndex = 36,
                title = "Binary Trees",
                shortDescription = "Model hierarchical data using `TreeNode<T>` and master the four classic traversals: Pre-order, In-order, Post-order, and Level-order (BFS).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Define tree terminology: root, leaf, parent/child, subtree, depth, height.",
                    "Implement recursive Pre-order (`root-L-R`), In-order (`L-root-R`), and Post-order (`L-R-root`) traversals.",
                    "Implement iterative Level-order (breadth-first) traversal using `ArrayDeque`.",
                    "Compute tree height and node count recursively.",
                ),
                introduction = """
                    Linear collections (`List`, `Stack`, `Queue`) link items one after another. **Trees** organize hierarchies recursively: file systems, Compose UI component trees, JSON DOMs, and compiler ASTs.
                    
                    In a **Binary Tree**, each node holds a value and up to *two* children (`left` and `right`). Knowing the four canonical traversal orders tells you how every node is visited for cloning, evaluation, or bottom-up deletion.
                """,
                theory = """
                    **The Four Classic Binary Tree Traversals**
                    1. **Pre-Order (`Node -> Left -> Right`)**: Visits parent *before* children—ideal for serializing or cloning tree structure!
                    2. **In-Order (`Left -> Node -> Right`)**: Visits left subtree, then node, then right subtree—yields **sorted ascending order** on Binary Search Trees!
                    3. **Post-Order (`Left -> Right -> Node`)**: Visits children *before* parent—ideal for evaluating expression trees or freeing child folders before parent!
                    4. **Level-Order (Breadth-First via `ArrayDeque`)**: Visits depth `0`, then depth `1`, then depth `2` top-to-bottom!
                """,
                definitions = listOf(
                    "Binary Tree" to "Hierarchical data structure where each node has at most two children (`left` and `right`).",
                    "Height of a Tree" to "Number of edges (or nodes by convention—always specify!) on the longest path from root down to a leaf.",
                    "DFS vs BFS Traversals" to "Pre/In/Post-order walk deep down branches (DFS); Level-order sweeps layer by layer via a queue (BFS).",
                ),
                syntax = """
                    class TreeNode<T>(
                        val value: T,
                        var left: TreeNode<T>? = null,
                        var right: TreeNode<T>? = null,
                    )
                """,
                syntaxSymbols = listOf(
                    "Pre / In / Post" to "Position of visiting `node.value` relative to `left` and `right` recursive calls.",
                    "Level-order Queue" to "`ArrayDeque<TreeNode<T>>` enqueuing children left-to-right per depth.",
                ),
                codeTitle = "All Four Binary Tree Traversals & Height Calculation",
                filePath = "src/main/kotlin/level09/m36/BinaryTreeTraversals.kt",
                projectSetupNotes = "Pure Kotlin binary tree node and traversal showcase.",
                sourceCode = """
                    package level09.m36

                    class TreeNode<T>(
                        val value: T,
                        var left: TreeNode<T>? = null,
                        var right: TreeNode<T>? = null,
                    )

                    fun <T> preOrder(node: TreeNode<T>?, out: MutableList<T> = mutableListOf()): List<T> {
                        if (node == null) return out
                        out.add(node.value)
                        preOrder(node.left, out)
                        preOrder(node.right, out)
                        return out
                    }

                    fun <T> inOrder(node: TreeNode<T>?, out: MutableList<T> = mutableListOf()): List<T> {
                        if (node == null) return out
                        inOrder(node.left, out)
                        out.add(node.value)
                        inOrder(node.right, out)
                        return out
                    }

                    fun <T> postOrder(node: TreeNode<T>?, out: MutableList<T> = mutableListOf()): List<T> {
                        if (node == null) return out
                        postOrder(node.left, out)
                        postOrder(node.right, out)
                        out.add(node.value)
                        return out
                    }

                    fun <T> levelOrder(root: TreeNode<T>?): List<List<T>> {
                        if (root == null) return emptyList()
                        val levels = mutableListOf<List<T>>()
                        val queue = ArrayDeque<TreeNode<T>>().apply { addLast(root) }
                        while (queue.isNotEmpty()) {
                            val width = queue.size
                            val current = ArrayList<T>(width)
                            repeat(width) {
                                val node = queue.removeFirst()
                                current.add(node.value)
                                node.left?.let { queue.addLast(it) }
                                node.right?.let { queue.addLast(it) }
                            }
                            levels.add(current)
                        }
                        return levels
                    }

                    fun <T> heightInNodes(node: TreeNode<T>?): Int =
                        if (node == null) 0 else 1 + maxOf(heightInNodes(node.left), heightInNodes(node.right))

                    fun main() {
                        val root = TreeNode(
                            "A",
                            left = TreeNode("B", TreeNode("D"), TreeNode("E")),
                            right = TreeNode("C", right = TreeNode("F"))
                        )
                        println("Pre-order  : ${'$'}{preOrder(root)}")
                        println("In-order   : ${'$'}{inOrder(root)}")
                        println("Post-order : ${'$'}{postOrder(root)}")
                        println("Level-order: ${'$'}{levelOrder(root)}")
                        println("Height (nodes): ${'$'}{heightInNodes(root)}")
                    }
                """,
                lineByLine = listOf(
                    "Build `TreeNode<T>` holding `value`, nullable `left`, and nullable `right`.",
                    "Implement `preOrder`, `inOrder`, and `postOrder` differing solely in when `out.add(node.value)` executes.",
                    "Implement `levelOrder` capturing `val width = queue.size` at each depth so levels group into nested lists cleanly.",
                    "Compute `heightInNodes` recursively as `1 + max(leftHeight, rightHeight)`.",
                ),
                expectedOutput = """
                    Pre-order  : [A, B, D, E, C, F]
                    In-order   : [D, B, E, A, C, F]
                    Post-order : [D, E, B, F, C, A]
                    Level-order: [[A], [B, C], [D, E, F]]
                    Height (nodes): 3
                """,
                androidExample = """
                    // Compose Layout / View hierarchies form trees traversed during measure, layout, and semantics lookup
                """,
                realWorldUseCase = "Compiler AST evaluation (Post-order), Compose UI semantics tree walks, expression calculators, and directory size summation (Post-order).",
                commonMistakes = listOf(
                    "Using `queue.size` directly inside `for (i in 0 until queue.size)` without snapshotting `val width = queue.size` -> mixes levels together as new children enqueue!",
                    "Forgetting the base case `if (node == null) return ...` causing NullPointerException or infinite recursion.",
                ),
                debuggingGuide = listOf(
                    "`levelOrder` grouped everything into one flat list instead of per-depth rows? Capture `val width = queue.size` before looping children.",
                ),
                exerciseTitle = "Binary Tree Leaf Counter",
                exercisePrompt = "Write `countLeaves(node: TreeNode<T>?): Int` returning the count of nodes whose `left == null && right == null`.",
                exerciseStarterCode = """
                    fun <T> countLeaves(node: TreeNode<T>?): Int = TODO()
                """,
                exerciseHint = "Return `0` if `node == null`, `1` if both children are `null`, else `countLeaves(node.left) + countLeaves(node.right)`.",
                exerciseSolution = """
                    fun <T> countLeaves(node: TreeNode<T>?): Int = when {
                        node == null -> 0
                        node.left == null && node.right == null -> 1
                        else -> countLeaves(node.left) + countLeaves(node.right)
                    }

                    fun main() {
                        val t = TreeNode(1, TreeNode(2), TreeNode(3, TreeNode(4)))
                        println("Leaves = ${'$'}{countLeaves(t)}")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Pre-order visits parent first; In-order visits Left-Parent-Right; Post-order visits children before parent.",
                    "Level-order (BFS) snapshots `queue.size` per layer inside an `ArrayDeque`.",
                    "Every binary tree traversal visits `n` nodes in `O(n)` time.",
                ),
                references = listOf(
                    "Data Structures & Algorithms: Tree Traversals & Height",
                ),
                topics = listOf(
                    "Tree Anatomy" to "Nodes, leaves, subtrees, height, and recursive structure.",
                    "Four Canonical Traversals" to "Pre-order, In-order, Post-order, and BFS Level-order.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which traversal visits all children *before* visiting their parent node (ideal for calculating directory sizes bottom-up)?",
                        options = listOf("Pre-order", "In-order", "Post-order", "Level-order"),
                        correctIndices = setOf(2),
                        explanation = "Post-order processes `left` and `right` subtrees completely before processing the parent.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "On `TreeNode(1, TreeNode(2), TreeNode(3))`, what does `preOrder` output?",
                        options = listOf("[2, 1, 3]", "[1, 2, 3]", "[2, 3, 1]", "[3, 2, 1]"),
                        correctIndices = setOf(1),
                        explanation = "Pre-order emits parent `1`, then left `2`, then right `3` -> `[1, 2, 3]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Level-order traversal naturally uses a FIFO `Queue` (`ArrayDeque`) rather than recursion.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! A FIFO queue expands all nodes at depth `d` before any node at depth `d + 1`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all depth-first traversals (DFS) of a binary tree:",
                        options = listOf("Pre-order", "In-order", "Post-order", "Level-order"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Level-order is breadth-first (BFS); Pre, In, and Post-order are depth-first.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `levelOrder` snapshot `val width = queue.size` before its inner `repeat(width)` loop?",
                        options = listOf(
                            "Separates current-depth nodes from newly enqueued next-depth children cleanly",
                            "Prevents queue resize",
                            "Sorts nodes inside each level",
                            "Makes memory usage O(1)",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Snapshotting `width` ensures only nodes belonging to the current level are added to `current` before moving to the next level.",
                    ),
                ),
                previousLessonId = "kt-lesson-221",
                nextLessonId = "kt-lesson-223",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 36,
            title = "Binary Trees",
            description = "Model hierarchical TreeNode structures and master Pre-order, In-order, Post-order, and Level-order traversals.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module37(): CourseModule {
        val modId = "kt-level-09-module-37"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-223",
                moduleId = modId,
                orderIndex = 37,
                title = "Binary Search Trees",
                shortDescription = "Enforce the BST ordering invariant (`left < node < right`), trace average `O(log n)` vs skewed `O(n)` height, and build Practical Program 12: Binary Search Tree Implementation.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "State and validate the strict Binary Search Tree (BST) invariant.",
                    "Implement BST `insert`, `contains`, `min`, and `inOrder` sorted traversal cleanly.",
                    "Implement BST `delete` handling all 3 cases (0 children, 1 child, 2 children via in-order successor).",
                    "Build Practical Program 12: Binary Search Tree Implementation and recognize why unbalanced sorted inserts degrade to `O(n)` (why AVL/Red-Black `TreeSet` balances!).",
                ),
                introduction = """
                    A **Binary Search Tree (BST)** turns binary tree links into an interactive search index: every node satisfies **all left descendants < node < all right descendants**.
                    
                    That ordering lets every comparison discard half the remaining tree (`O(log n)` when balanced) AND produces sorted values automatically via an in-order walk! Building one from scratch explains both how `TreeSet`/`TreeMap` work conceptually and why self-balancing matters when inputs arrive pre-sorted.
                """,
                theory = """
                    **The Global BST Invariant**
                    Every value in `node.left` subtree must be strictly less than `node.value`, and every value in `node.right` subtree strictly greater. (Warning: checking only immediate `node.left.value < node.value` isn't enough—you must check subtree bounds `[min, max]`!).

                    **Three Cases of `delete(target)`**
                    1. **Leaf (0 children)**: return `null` to parent.
                    2. **One child**: replace node with its single non-null child.
                    3. **Two children**: replace `node.value` with the **smallest value in `node.right`** (its in-order successor), then recursively delete that successor from `node.right`!

                    **Balanced vs Degenerate Height**
                    • Balanced tree (`[50, 25, 75, ...]`): height `~log2(n)` -> **`O(log n)`** lookup/insert/delete.
                    • Sorted input into an unbalanced BST (`1, 2, 3, 4, 5`): degenerates into a right-skewed chain of height `n` -> **`O(n)`**! Production `TreeSet` avoids this using Red-Black rotations.
                """,
                definitions = listOf(
                    "Binary Search Tree (BST)" to "Binary tree where for every node, all left-subtree keys are smaller and all right-subtree keys are larger.",
                    "In-Order Successor" to "The minimum node in a node's right subtree—used cleanly when deleting a 2-child BST node.",
                    "Skewed (Degenerate) BST" to "Unbalanced tree formed by sorted insertions, degrading `O(log n)` tree ops to `O(n)`.",
                ),
                syntax = """
                    fun contains(key: T): Boolean {
                        var curr = root
                        while (curr != null) {
                            curr = when {
                                key < curr.value -> curr.left
                                key > curr.value -> curr.right
                                else -> return true
                            }
                        }
                        return false
                    }
                """,
                syntaxSymbols = listOf(
                    "key.compareTo(curr.value)" to "Routes search strictly left (`< 0`), right (`> 0`), or hit (`== 0`).",
                    "minNode(node.right)" to "Walks `.left` pointers to find the in-order successor for 2-child deletion.",
                ),
                codeTitle = "Practical Program 12 — Binary Search Tree Implementation",
                filePath = "src/main/kotlin/level09/m37/BinarySearchTreeProgram.kt",
                projectSetupNotes = "Practical Program 12: generic `BinarySearchTree<T : Comparable<T>>` with insert, contains, delete (3 cases), and sorted inOrder.",
                sourceCode = """
                    package level09.m37

                    class BinarySearchTree<T : Comparable<T>> {
                        private class Node<T>(var value: T, var left: Node<T>? = null, var right: Node<T>? = null)

                        private var root: Node<T>? = null

                        fun insert(value: T) {
                            root = insertRec(root, value)
                        }

                        private fun insertRec(node: Node<T>?, value: T): Node<T> {
                            if (node == null) return Node(value)
                            when {
                                value < node.value -> node.left = insertRec(node.left, value)
                                value > node.value -> node.right = insertRec(node.right, value)
                            }
                            return node
                        }

                        fun contains(value: T): Boolean {
                            var curr = root
                            while (curr != null) {
                                curr = when {
                                    value < curr.value -> curr.left
                                    value > curr.value -> curr.right
                                    else -> return true
                                }
                            }
                            return false
                        }

                        fun remove(value: T) {
                            root = removeRec(root, value)
                        }

                        private fun removeRec(node: Node<T>?, value: T): Node<T>? {
                            if (node == null) return null
                            when {
                                value < node.value -> node.left = removeRec(node.left, value)
                                value > node.value -> node.right = removeRec(node.right, value)
                                else -> {
                                    if (node.left == null) return node.right
                                    if (node.right == null) return node.left
                                    val successor = findMin(node.right!!)
                                    node.value = successor.value
                                    node.right = removeRec(node.right, successor.value)
                                }
                            }
                            return node
                        }

                        private fun findMin(start: Node<T>): Node<T> {
                            var curr = start
                            while (curr.left != null) curr = curr.left!!
                            return curr
                        }

                        fun inOrderSorted(): List<T> {
                            val out = mutableListOf<T>()
                            fun walk(n: Node<T>?) {
                                if (n == null) return
                                walk(n.left)
                                out.add(n.value)
                                walk(n.right)
                            }
                            walk(root)
                            return out
                        }
                    }

                    fun main() {
                        val bst = BinarySearchTree<Int>()
                        listOf(50, 30, 70, 20, 40, 60, 80).forEach { bst.insert(it) }
                        println("Sorted in-order: ${'$'}{bst.inOrderSorted()}")
                        println("Contains 40=${'$'}{bst.contains(40)}, Contains 99=${'$'}{bst.contains(99)}")

                        bst.remove(50) // 2-child root deletion via in-order successor (60)
                        println("After removing 50: ${'$'}{bst.inOrderSorted()}")
                    }
                """,
                lineByLine = listOf(
                    "Constrain `T : Comparable<T>` so nodes compare cleanly.",
                    "Implement recursive `insertRec` skipping duplicates cleanly (`==` takes no action).",
                    "Write iterative `O(1)`-space `contains(value)` walking one branch per comparison.",
                    "Handle all 3 deletion cases in `removeRec`, pulling `findMin(node.right)` to replace a 2-child deleted node cleanly.",
                    "Verify removing root `50` keeps `[20, 30, 40, 60, 70, 80]` strictly sorted.",
                ),
                expectedOutput = """
                    Sorted in-order: [20, 30, 40, 50, 60, 70, 80]
                    Contains 40=true, Contains 99=false
                    After removing 50: [20, 30, 40, 60, 70, 80]
                """,
                androidExample = """
                    // In real Android JVM apps, prefer sortedSetOf() (self-balancing Red-Black TreeSet);
                    // use custom BSTs for interview mastery or specialized augmented trees (interval trees).
                """,
                realWorldUseCase = "Practical Program 12 teaches the core tree invariant behind database B-Trees, `TreeSet`/`TreeMap` sorted indexes, and range-sum segment trees.",
                commonMistakes = listOf(
                    "Validating a BST only by checking `node.left.val < node.val < node.right.val`—a deeper node in `node.left` could still exceed the root!",
                    "Deleting a 2-child node by discarding its `left` or `right` subtree instead of promoting its in-order successor.",
                ),
                debuggingGuide = listOf(
                    "`inOrderSorted()` didn't print ascending? Verify `insertRec` compares `value < node.value` -> `left` and `value > node.value` -> `right`.",
                ),
                exerciseTitle = "BST Range Bounds Validator",
                exercisePrompt = "Write `isValidBst` passing `(min: Int?, max: Int?)` down the recursion so every descendant stays strictly inside `(min, max)`.",
                exerciseStarterCode = """
                    class BstNode(val value: Int, var left: BstNode? = null, var right: BstNode? = null)
                    fun isValidBst(node: BstNode?, min: Int? = null, max: Int? = null): Boolean = TODO()
                """,
                exerciseHint = "Return `false` if `(min != null && node.value <= min) || (max != null && node.value >= max)`, then recurse left with `max = node.value` and right with `min = node.value`.",
                exerciseSolution = """
                    class BstNode(val value: Int, var left: BstNode? = null, var right: BstNode? = null)

                    fun isValidBst(node: BstNode?, min: Int? = null, max: Int? = null): Boolean {
                        if (node == null) return true
                        if (min != null && node.value <= min) return false
                        if (max != null && node.value >= max) return false
                        return isValidBst(node.left, min, node.value) && isValidBst(node.right, node.value, max)
                    }

                    fun main() {
                        val bad = BstNode(10, BstNode(5, right = BstNode(12)), BstNode(15))
                        println("Is valid BST: ${'$'}{isValidBst(bad)}")
                    }
                """,
                miniProject = "Practical Program 12 (Binary Search Tree Implementation): Add `min(): T?`, `max(): T?`, and `rangeQuery(low: T, high: T): List<T>` pruning branches outside `[low, high]`!",
                summary = listOf(
                    "BSTs enforce `left descendants < node < right descendants`, enabling `O(log n)` balanced lookup and sorted in-order traversal.",
                    "Deleting a 2-child node swaps in its right-subtree minimum (in-order successor).",
                    "Inserting pre-sorted items into an *unbalanced* BST degrades operations to `O(n)`—which is why production `TreeSet` balances automatically.",
                ),
                references = listOf(
                    "CLRS / Algorithms: Binary Search Trees & In-Order Successor Deletion",
                ),
                topics = listOf(
                    "BST Ordering Invariant" to "Subtree bounds `(min, max)` and `inOrder` sorted emission.",
                    "3-Case BST Deletion" to "Leaf, single-child, and 2-child successor replacement.",
                    "Practical Program 12" to "Full generic `BinarySearchTree<T>` implementation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which traversal produces all elements of a valid Binary Search Tree in ascending sorted order?",
                        options = listOf("Pre-order", "In-order", "Post-order", "Level-order"),
                        correctIndices = setOf(1),
                        explanation = "Because `left < node < right`, `inOrder` (`left -> node -> right`) always visits elements sorted ascending.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if you insert `1, 2, 3, 4, ..., 1000` sequentially into an *unbalanced* BST?",
                        options = listOf(
                            "Height remains 10 (`O(log n)`)",
                            "Tree degenerates into a right-skewed linked chain of height 1000 (`O(n)` lookup)",
                            "Duplicate rejection triggers",
                            "Tree auto-balances via hash buckets",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Every item is greater than the previous, appending strictly to `.right` (`O(n)` worst-case height).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: When deleting a BST node that has *two* children, its value can be replaced with the smallest value in its right subtree.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! The right-subtree minimum (in-order successor) preserves `all left < successor < remaining right` cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which operations take `O(h)` time in a BST of height `h`?",
                        options = listOf("insert", "contains", "remove", "min / max"),
                        correctIndices = setOf(0, 1, 2, 3),
                        explanation = "All four traverse a single root-to-leaf path (`O(h)`), which is `O(log n)` when balanced.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why is `if (min != null && node.value <= min) return false` needed in `isValidBst` instead of just checking `node.left.value < node.value`?",
                        options = listOf(
                            "Catches deep nodes in a left subtree whose values exceed an earlier ancestor",
                            "Prevents integer overflow",
                            "Counts total leaves",
                            "Handles null trees only",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Every ancestor imposes strict lower/upper bounds on its entire left/right subtrees.",
                    ),
                ),
                previousLessonId = "kt-lesson-222",
                nextLessonId = "kt-lesson-224",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 37,
            title = "Binary Search Trees",
            description = "Master BST invariants, 3-case deletion, balance trade-offs, and Practical Program 12: Binary Search Tree Implementation.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module38(): CourseModule {
        val modId = "kt-level-09-module-38"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-224",
                moduleId = modId,
                orderIndex = 38,
                title = "Heaps and Priority Queues",
                shortDescription = "Understand Binary Min-Heaps stored inside compact arrays (`O(log n)` push/pop, `O(1)` peek), build a portable Kotlin MinHeap, and compare JVM `PriorityQueue`.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Explain the Min-Heap invariant (`parent <= children`) and index formulas inside a flat array (`left = 2i + 1`, `right = 2i + 2`, `parent = (i - 1) / 2`).",
                    "Implement `siftUp` (`add` in `O(log n)`) and `siftDown` (`poll` in `O(log n)`).",
                    "Know `java.util.PriorityQueue` is JVM-only while a compact `MinHeap<T>` works identically across Android and KMP!",
                    "Remember iterating a `PriorityQueue` / Heap does NOT iterate in sorted order—only repeated `poll()` yields sorted output!",
                ),
                introduction = """
                    A FIFO `Queue` serves requests in arrival order. A **Priority Queue** always serves the *highest-priority* (or smallest-key) item next—crucial for Dijkstra's shortest path, hospital triage, task schedulers, and finding the Top-K largest elements in a huge stream!
                    
                    Instead of keeping everything sorted (`O(n)` insert into an array), a **Binary Heap** packs a complete binary tree into a plain array with zero node pointers, achieving **`O(1)` peek** and **`O(log n)` push/pop**!
                """,
                theory = """
                    **Zero-Pointer Tree Mapping in a Flat List**
                    For a node at 0-based index `i`:
                    • `parent = (i - 1) / 2`
                    • `leftChild = 2 * i + 1`
                    • `rightChild = 2 * i + 2`

                    **Core Heap Operations**
                    • `peek()`: returns `heap[0]` in **`O(1)`**.
                    • `offer(x)`: appends at tail and bubbles up (`siftUp`) while smaller than parent -> **`O(log n)`**.
                    • `poll()`: swaps `heap[0]` with last slot, shrinks tail, and bubbles down (`siftDown`) toward the smaller child -> **`O(log n)`**.

                    **JVM `PriorityQueue` vs Multiplatform Custom MinHeap**
                    `java.util.PriorityQueue` exists only on JVM/Android (and warning: its `.iterator()` emits raw heap-array order, NOT sorted order!). Writing a 35-line `MinHeap<T>` gives you a fast, zero-dependency, KMP-ready Priority Queue.
                """,
                definitions = listOf(
                    "Binary Min-Heap" to "Complete binary tree stored in an array where every parent's key is `<=` both children's keys, placing the minimum at index `0`.",
                    "siftUp / siftDown" to "Local parent-child swaps restoring the heap property in `O(log n)` height steps after insertion or root removal.",
                ),
                syntax = """
                    // JVM stdlib PriorityQueue (note: JVM-only):
                    val jvmPq = java.util.PriorityQueue<Int>()
                    // Portable KMP alternative: compact array-backed MinHeap<T>
                """,
                syntaxSymbols = listOf(
                    "2 * i + 1 / 2 * i + 2" to "Left and right child indices of node `i` inside flat heap array.",
                    "(i - 1) / 2" to "Parent index formula for `i > 0`.",
                    "peek() / poll()" to "`O(1)` read of min element vs `O(log n)` extraction.",
                ),
                codeTitle = "Portable Array-Backed MinHeap & Top-K Stream Tracker",
                filePath = "src/main/kotlin/level09/m38/MinHeapPriorityQueue.kt",
                projectSetupNotes = "Pure multiplatform Kotlin `MinHeap<T>` + note comparing `java.util.PriorityQueue`.",
                sourceCode = """
                    package level09.m38

                    class MinHeap<T>(private val comparator: Comparator<T>) {
                        private val data = mutableListOf<T>()

                        val size: Int get() = data.size
                        fun isEmpty(): Boolean = data.isEmpty()
                        fun peek(): T? = data.firstOrNull()

                        fun offer(item: T) {
                            data.add(item)
                            siftUp(data.lastIndex)
                        }

                        fun poll(): T? {
                            if (data.isEmpty()) return null
                            val min = data[0]
                            val last = data.removeAt(data.lastIndex)
                            if (data.isNotEmpty()) {
                                data[0] = last
                                siftDown(0)
                            }
                            return min
                        }

                        private fun siftUp(startIdx: Int) {
                            var child = startIdx
                            while (child > 0) {
                                val parent = (child - 1) / 2
                                if (comparator.compare(data[child], data[parent]) >= 0) break
                                swap(child, parent)
                                child = parent
                            }
                        }

                        private fun siftDown(startIdx: Int) {
                            var parent = startIdx
                            while (true) {
                                val left = 2 * parent + 1
                                val right = left + 1
                                var smallest = parent
                                if (left < data.size && comparator.compare(data[left], data[smallest]) < 0) smallest = left
                                if (right < data.size && comparator.compare(data[right], data[smallest]) < 0) smallest = right
                                if (smallest == parent) break
                                swap(parent, smallest)
                                parent = smallest
                            }
                        }

                        private fun swap(i: Int, j: Int) {
                            val tmp = data[i]; data[i] = data[j]; data[j] = tmp
                        }
                    }

                    fun topKLargest(stream: List<Int>, k: Int): List<Int> {
                        val minHeap = MinHeap<Int>(naturalOrder())
                        for (n in stream) {
                            minHeap.offer(n)
                            if (minHeap.size > k) minHeap.poll() // evict smallest -> keeps top k!
                        }
                        return buildList { while (!minHeap.isEmpty()) add(minHeap.poll()!!) }
                    }

                    fun main() {
                        val pq = MinHeap<Pair<Int, String>>(compareBy { it.first })
                        pq.offer(3 to "Low: Refresh cache")
                        pq.offer(1 to "Critical: Auth token expired")
                        pq.offer(2 to "Normal: Sync profile")

                        println("Next urgent (peek O(1)): ${'$'}{pq.peek()}")
                        while (!pq.isEmpty()) println("Dispatch: ${'$'}{pq.poll()}")

                        println("Top 3 largest from stream: ${'$'}{topKLargest(listOf(4, 99, 12, 42, 7, 150), k = 3)}")
                    }
                """,
                lineByLine = listOf(
                    "Store the complete binary heap inside a flat `mutableListOf<T>()` with zero `Node` wrappers.",
                    "`offer` appends at tail and runs `siftUp` comparing `(child - 1) / 2` in `O(log n)`.",
                    "`poll` returns `data[0]`, moves the last item to index `0`, and runs `siftDown` toward the smaller child.",
                    "Solve Top-K largest elements in `O(n log k)` using a size-capped Min-Heap!",
                ),
                expectedOutput = """
                    Next urgent (peek O(1)): (1, Critical: Auth token expired)
                    Dispatch: (1, Critical: Auth token expired)
                    Dispatch: (2, Normal: Sync profile)
                    Dispatch: (3, Low: Refresh cache)
                    Top 3 largest from stream: [42, 99, 150]
                """,
                androidExample = """
                    // Prioritize background job dispatch by urgency score using MinHeap or JVM PriorityQueue
                """,
                realWorldUseCase = "Dijkstra shortest paths, Top-K recommendation ranking (`O(n log k)`), job schedulers, and streaming median trackers.",
                commonMistakes = listOf(
                    "Iterating `for (x in priorityQueue)` expecting sorted order—internal heap array order is only partially ordered (`parent <= child`), NOT fully sorted!",
                    "Using a Max-Heap instead of a Min-Heap for Top-K largest (a size-K Min-Heap lets you evict the smallest survivor in `O(log k)`!).",
                ),
                debuggingGuide = listOf(
                    "`pq.toList()` came out unsorted? Drain via `while (!pq.isEmpty()) pq.poll()` to emit sorted order.",
                ),
                exerciseTitle = "Max-Heap Comparator Conversion",
                exercisePrompt = "Instantiate our `MinHeap<Int>` with a comparator so `poll()` extracts the *largest* integer first (`Max-Heap` behavior).",
                exerciseStarterCode = """
                    // Pass reverseOrder() comparator to MinHeap<Int>
                """,
                exerciseHint = "`MinHeap<Int>(reverseOrder())` flips the comparison so largest elements bubble to index `0`!",
                exerciseSolution = """
                    fun main() {
                        val maxHeap = MinHeap<Int>(reverseOrder())
                        listOf(10, 50, 20, 40).forEach { maxHeap.offer(it) }
                        while (!maxHeap.isEmpty()) print("${'$'}{maxHeap.poll()} ")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Binary Heaps map complete trees into flat arrays (`2i + 1`, `2i + 2`, `(i - 1) / 2`) with zero pointer nodes.",
                    "`peek()` is `O(1)`; `offer()` and `poll()` are `O(log n)`.",
                    "Top-K largest elements run in `O(n log k)` using a Min-Heap of capacity `k`.",
                ),
                references = listOf(
                    "CLRS Chapter 6: Heapsort & Priority Queues",
                ),
                topics = listOf(
                    "Heap Array Indexing" to "Parent/child index math and `siftUp`/`siftDown` invariants.",
                    "Top-K & Scheduling" to "Why Min-Heaps track Top-K largest in `O(n log k)`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "In a 0-indexed array representation of a binary heap, what are the child indices of node `i`?",
                        options = listOf("i + 1 and i + 2", "2 * i and 2 * i + 1", "2 * i + 1 and 2 * i + 2", "i / 2 and i / 2 + 1"),
                        correctIndices = setOf(2),
                        explanation = "With 0-based indexing, root is `0`, children are `1` (`2*0+1`) and `2` (`2*0+2`), giving `2i + 1` and `2i + 2`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the time complexity of `peek()` vs `poll()` on a Binary Heap of `n` elements?",
                        options = listOf("O(1) and O(1)", "O(1) and O(log n)", "O(log n) and O(n)", "O(n) and O(n log n)"),
                        correctIndices = setOf(1),
                        explanation = "`peek()` reads index `0` in `O(1)`, while `poll()` restores the heap property via `siftDown` in `O(log n)`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Calling `for (item in priorityQueue)` iterates elements in sorted priority order.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Heap array storage guarantees `parent <= child`, not sorted order across sibling subtrees.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select true statements comparing `java.util.PriorityQueue` and our custom `MinHeap<T>`:",
                        options = listOf(
                            "`java.util.PriorityQueue` is JVM-only",
                            "A custom array-backed `MinHeap` works across all Kotlin Multiplatform targets",
                            "Passing `reverseOrder()` turns a min-comparator heap into a max-heap",
                            "Both give `O(1)` contains(arbitraryValue)",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Searching an arbitrary non-min value in a heap takes `O(n)`—use a `HashMap` or `HashSet` if `O(1)` arbitrary lookup is needed.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `topKLargest(stream, k)` use a *Min-Heap* instead of a Max-Heap?",
                        options = listOf(
                            "The root is the smallest of the top K, so any larger incoming element replaces it in `O(log k)`",
                            "Max-Heap cannot hold `Int`",
                            "Min-Heap sorts the whole stream in `O(n)`",
                            "Max-Heap throws on `k = 3`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Keeping size `<= k` and popping the smallest root leaves the `k` largest elements behind in `O(n log k)`.",
                    ),
                ),
                previousLessonId = "kt-lesson-223",
                nextLessonId = "kt-lesson-225",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 38,
            title = "Heaps and Priority Queues",
            description = "Master array-backed Binary Min-Heaps, siftUp/siftDown, and Top-K priority queues across JVM & KMP.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module39(): CourseModule {
        val modId = "kt-level-09-module-39"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-225",
                moduleId = modId,
                orderIndex = 39,
                title = "Hash Tables",
                shortDescription = "Build a bucket-chaining hash table from scratch to demystify hash functions, modulo compression, collision handling, load factor, and automatic rehashing.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Explain the two steps of hashing: `hashCode()` generation + bucket compression `(hash and 0x7FFF_FFFF) % capacity`.",
                    "Implement collision resolution via Separate Chaining cleanly.",
                    "Compute Load Factor (`size / capacity`) and trigger `2x` table resizing + rehashing when crossing `0.75`.",
                    "Diagnose why breaking the `equals`/`hashCode` contract corrupts hash tables completely.",
                ),
                introduction = """
                    We used `HashSet` and `HashMap` to turn `O(n^2)` scans into `O(n)` lookups. Now let's pop the hood and build a minimal generic **Hash Table** ourselves!
                    
                    Once you implement bucket compression, collision chains, and automatic rehashing, you will never again forget why negative `hashCode()` values must be masked, why mutable keys break maps, and why load factor balances speed vs RAM.
                """,
                theory = """
                    **Anatomy of Separate Chaining**
                    1. Maintain an array of buckets: `Array<MutableList<Entry<K, V>>>`.
                    2. Handle negative `hashCode()` safely: `(key.hashCode() and 0x7FFF_FFFF) % buckets.size` (WARNING: `kotlin.math.abs(Int.MIN_VALUE)` stays negative! Always mask off the sign bit with `and 0x7FFF_FFFF`!).
                    3. Scan that single bucket's short list comparing `entry.key == key`.
                    4. When `size.toDouble() / buckets.size > 0.75`, allocate `2 * buckets.size` buckets and re-insert every existing `(key, value)` because their `% newCapacity` slot changes!
                """,
                definitions = listOf(
                    "Separate Chaining" to "Hash collision strategy where each table slot holds a small bucket list of entries hashing to that slot.",
                    "Load Factor (lambda)" to "`size / bucketCount`; keeping `lambda <= 0.75` guarantees short average chains (`O(1)`).",
                    "Rehashing" to "Allocating a larger bucket array and recomputing modulo bucket slots for all existing entries.",
                ),
                syntax = """
                    private fun bucketIndex(key: K, cap: Int): Int =
                        (key.hashCode() and 0x7FFF_FFFF) % cap
                """,
                syntaxSymbols = listOf(
                    "and 0x7FFF_FFFF" to "Clears sign bit safely even if `hashCode() == Int.MIN_VALUE`.",
                    "loadFactor > 0.75" to "Standard threshold triggering `rehash()` to keep average chain depth `< 1`.",
                ),
                codeTitle = "Custom Separate-Chaining HashTable With Auto-Rehash",
                filePath = "src/main/kotlin/level09/m39/CustomHashTable.kt",
                projectSetupNotes = "Pure educational Kotlin hash table implementing `put`, `get`, `remove`, and dynamic `rehash`.",
                sourceCode = """
                    package level09.m39

                    class OpenHashTable<K : Any, V>(initialCapacity: Int = 4) {
                        private data class Entry<K, V>(val key: K, var value: V)

                        private var buckets: Array<MutableList<Entry<K, V>>> =
                            Array(initialCapacity.coerceAtLeast(2)) { mutableListOf() }

                        var size: Int = 0
                            private set
                        var rehashCount: Int = 0
                            private set

                        private fun indexFor(key: K, capacity: Int = buckets.size): Int =
                            (key.hashCode() and 0x7FFF_FFFF) % capacity

                        fun put(key: K, value: V) {
                            if ((size + 1).toDouble() / buckets.size > 0.75) {
                                rehash(buckets.size * 2)
                            }
                            val bucket = buckets[indexFor(key)]
                            val existing = bucket.firstOrNull { it.key == key }
                            if (existing != null) {
                                existing.value = value
                            } else {
                                bucket.add(Entry(key, value))
                                size++
                            }
                        }

                        fun get(key: K): V? =
                            buckets[indexFor(key)].firstOrNull { it.key == key }?.value

                        fun remove(key: K): Boolean {
                            val bucket = buckets[indexFor(key)]
                            val removed = bucket.removeAll { it.key == key }
                            if (removed) size--
                            return removed
                        }

                        private fun rehash(newCapacity: Int) {
                            rehashCount++
                            val newBuckets = Array(newCapacity) { mutableListOf<Entry<K, V>>() }
                            for (bucket in buckets) {
                                for (entry in bucket) {
                                    newBuckets[indexFor(entry.key, newCapacity)].add(entry)
                                }
                            }
                            buckets = newBuckets
                        }

                        fun capacity(): Int = buckets.size
                    }

                    fun main() {
                        val table = OpenHashTable<String, Int>(initialCapacity = 4)
                        listOf("kt" to 1, "java" to 2, "rust" to 3, "go" to 4, "py" to 5)
                            .forEach { (k, v) -> table.put(k, v) }

                        table.put("kt", 99) // updates existing key without increasing size
                        println("Size=${'$'}{table.size}, Cap=${'$'}{table.capacity()}, Rehashes=${'$'}{table.rehashCount}")
                        println("get('kt')=${'$'}{table.get("kt")}, get('rust')=${'$'}{table.get("rust")}")
                        table.remove("go")
                        println("After remove('go'): size=${'$'}{table.size}, get('go')=${'$'}{table.get("go")}")
                    }
                """,
                lineByLine = listOf(
                    "Use `(key.hashCode() and 0x7FFF_FFFF) % capacity` so negative hashes never yield negative array indices.",
                    "Check load factor `> 0.75` before inserting a new key and trigger `rehash(buckets.size * 2)`.",
                    "On `put`, overwrite `existing.value` in place if `entry.key == key` matches.",
                    "During `rehash`, recompute bucket slots modulo `newCapacity` and migrate all entries cleanly.",
                ),
                expectedOutput = """
                    Size=5, Cap=8, Rehashes=1
                    get('kt')=99, get('rust')=3
                    After remove('go'): size=4, get('go')=null
                """,
                androidExample = """
                    // In real apps use hashMapOf() / mutableMapOf() / SparseArray (Android primitive int-keyed map);
                    // knowing bucket sizing explains why initialCapacity matters!
                """,
                realWorldUseCase = "Understanding hash tables explains database hash indexes, Redis dictionaries, compiler symbol tables, and why `Int` keys on Android can use `SparseArray` to skip boxing.",
                commonMistakes = listOf(
                    "Writing `abs(key.hashCode()) % cap` -> when `hashCode() == Int.MIN_VALUE`, `abs(Int.MIN_VALUE)` stays `Int.MIN_VALUE` (negative!) and crashes with `ArrayIndexOutOfBoundsException`!",
                    "Forgetting to re-compute `(hash and 0x7FFF_FFFF) % newCap` when resizing, leaving entries lost in old bucket indices.",
                ),
                debuggingGuide = listOf(
                    "Negative bucket index crash? Always mask sign bit via `and 0x7FFF_FFFF` instead of `abs(...)`.",
                ),
                exerciseTitle = "Broken HashCode Experiment",
                exercisePrompt = "Demonstrate what happens if `class BadKey(val id: Int)` overrides `equals` without overriding `hashCode` when placed inside `OpenHashTable`: two equal `BadKey(1)` objects land in different buckets!",
                exerciseStarterCode = """
                    class BadKey(val id: Int) {
                        override fun equals(other: Any?): Boolean = other is BadKey && other.id == id
                        // Missing override fun hashCode()!
                    }
                """,
                exerciseHint = "Insert `BadKey(1)` and try `table.get(BadKey(1))`—different identity `hashCode()` sends them to different buckets!",
                exerciseSolution = """
                    class BadKey(val id: Int) {
                        override fun equals(other: Any?): Boolean = other is BadKey && other.id == id
                    }

                    fun main() {
                        val map = hashMapOf<BadKey, String>()
                        map[BadKey(1)] = "Found"
                        println("Lookup with new BadKey(1): ${'$'}{map[BadKey(1)]}") // prints null!
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Hash tables combine `hashCode()` + sign-masked modulo compression + collision resolution + `0.75` load-factor rehashing.",
                    "Never use `abs(hashCode())`—use `hashCode() and 0x7FFF_FFFF`.",
                    "Overriding `equals` without matching `hashCode` breaks every hash-based container.",
                ),
                references = listOf(
                    "Effective Java / Kotlin: Equals & HashCode Contract",
                ),
                topics = listOf(
                    "Hash Compression & Chaining" to "Sign-bit masking (`0x7FFF_FFFF`) and bucket linked lists.",
                    "Load Factor & Rehashing" to "Doubling buckets cleanly at `> 0.75` occupancy.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why is `(hash and 0x7FFF_FFFF) % cap` safer than `abs(hash) % cap`?",
                        options = listOf(
                            "`abs(Int.MIN_VALUE)` overflows and remains negative (`Int.MIN_VALUE`), whereas `and 0x7FFF_FFFF` guarantees `>= 0`",
                            "`abs` only accepts `Double`",
                            "`and 0x7FFF_FFFF` doubles the capacity",
                            "`abs` throws ArithmeticException",
                        ),
                        correctIndices = setOf(0),
                        explanation = "In two's complement arithmetic, `-Int.MIN_VALUE == Int.MIN_VALUE`, making `abs(Int.MIN_VALUE)` still negative!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: When a hash table doubles its capacity, existing entries can simply be copied to the exact same bucket indices without recomputing modulo.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False! Since `% capacity` depends on the new table size, every entry's target bucket must be recomputed during rehash.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What happens if `class Key(val x: Int)` overrides `equals` cleanly, forgets `hashCode()`, and is put in a `HashMap`?",
                        options = listOf(
                            "Compile error",
                            "Two equal `Key(1)` instances may get different identity hash codes and fail lookup (`map[Key(1)] == null`)",
                            "HashMap automatically sorts keys",
                            "Load factor doubles",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Lookup checks only the bucket computed from `hashCode()`; mismatched hash codes prevent `equals` from even seeing the matching key.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which invariants keep `HashMap` / `OpenHashTable` operating at `O(1)` average complexity?",
                        options = listOf(
                            "Well-distributed `hashCode()` spreading keys evenly across buckets",
                            "Periodic rehashing keeping load factor bounded (e.g. `<= 0.75`)",
                            "Immutable fields used inside `equals`/`hashCode`",
                            "Keeping load factor above `10.0`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "A load factor of `10.0` averages 10 collisions per bucket, slowing lookups!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `OpenHashTable.put(key, value)`, why doesn't updating an existing key increment `size`?",
                        options = listOf(
                            "Dictionaries maintain unique keys—updating overwrites `existing.value` in place",
                            "Because values don't take memory",
                            "Because `rehash` increments `size`",
                            "Because `put` rejects existing keys",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Updating the mapped value for an existing key changes the value without adding a new entry.",
                    ),
                ),
                previousLessonId = "kt-lesson-224",
                nextLessonId = "kt-lesson-226",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-09",
            orderIndex = 39,
            title = "Hash Tables",
            description = "Build a separate-chaining hash table from scratch with sign-safe compression, load factor, and rehashing.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
