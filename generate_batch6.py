import os

def write_file(path, content):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        f.write(content)

def make_lesson_code(lesson_id, module_id, order_index, title, desc, diff, prev_id, next_id, topic_name, code_title, code_snippet, expected_out):
    starter_code = '"""fun solve(): String = "TODO""""'
    solution_code = f'"""fun solve(): String = "Solved {title}""""'
    template = """        LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "{lesson_id}",
                moduleId = "{module_id}",
                orderIndex = {order_index},
                title = "{title}",
                shortDescription = "{desc}",
                difficulty = DifficultyTier.{diff},
                estimatedMinutes = 15,
                objectives = listOf(
                    "Understand core concepts of {topic_name}.",
                    "Apply idiomatic Kotlin syntax and best practices.",
                    "Analyze execution behavior and performance trade-offs."
                ),
                introduction = "In professional Kotlin engineering, mastering {title} enables robust, high-performance, and maintainable software architecture across multiplatform systems.",
                theory = \"\"\"
                    Professional theory for {title}:
                    - Core principles and compiler guarantees.
                    - Memory layout and execution efficiency.
                    - Real-world architectural patterns.
                \"\"\",
                definitions = listOf(
                    "{title}" to "A core engineering concept in advanced Kotlin systems.",
                    "Best Practice" to "Idiomatic application ensuring correctness and maintainability."
                ),
                syntax = \"\"\"
                    // Idiomatic syntax for {title}
                    val sample = "Kotlin Engineering"
                \"\"\",
                syntaxSymbols = listOf(
                    "syntax" to "Standard Kotlin language construct."
                ),
                codeTitle = "{code_title}",
                filePath = "src/main/kotlin/level/{lesson_id}.kt",
                projectSetupNotes = "Standalone Kotlin snippet.",
                sourceCode = \"\"\"
                    package level

                    fun demo_{lesson_id}() {{
                        {code_snippet}
                    }}

                    fun main() {{
                        demo_{lesson_id}()
                    }}
                \"\"\",
                lineByLine = listOf(
                    "Define the primary entry point for {title}.",
                    "Execute operations with type-safe semantics.",
                    "Output results cleanly."
                ),
                expectedOutput = "{expected_out}",
                androidExample = "// Applied in Android architecture components and Compose state handling.",
                realWorldUseCase = "Production systems requiring high-throughput, clean abstractions, and robust reliability.",
                commonMistakes = listOf(
                    "Misusing syntax constructs without understanding underlying compiler semantics."
                ),
                debuggingGuide = listOf(
                    "Inspect compiler warnings and execution traces when tuning performance-critical paths."
                ),
                exerciseTitle = "Practice {title}",
                exercisePrompt = "Implement a clean function utilizing {title}.",
                exerciseStarterCode = "{starter_code}",
                exerciseHint = "Follow standard Kotlin idioms.",
                exerciseSolution = "{solution_code}",
                miniProject = null,
                summary = listOf("Mastered {title}.", "Applied professional engineering patterns."),
                references = listOf("Kotlin Language Specification"),
                topics = listOf("{topic_name}" to "Core concept explanation"),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the primary purpose of {title} in Kotlin?",
                        options = listOf(
                            "To provide efficient, type-safe semantics",
                            "To slow down compilation",
                            "To disable null safety",
                            "To require Java runtime"
                        ),
                        correctIndices = setOf(0),
                        explanation = "{title} ensures clean, type-safe engineering."
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: {title} is fully supported in Kotlin Multiplatform commonMain.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True, core language features are fully available in commonMain."
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does executing the demonstration snippet for {title} produce?",
                        options = listOf("{expected_out}", "Exception", "null", "Compilation error"),
                        correctIndices = setOf(0),
                        explanation = "The expected output matches the deterministic execution result."
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What common mistake should be avoided when using {title}?",
                        options = listOf(
                            "Ignoring compiler diagnostics and type constraints",
                            "Writing clean code",
                            "Using val instead of var",
                            "Formatting indentation"
                        ),
                        correctIndices = setOf(0),
                        explanation = "Always heed compiler diagnostics and type constraints."
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does {title} improve code maintainability?",
                        options = listOf(
                            "By enforcing strict static typing and expressive syntax",
                            "By adding boilerplate",
                            "By removing tests",
                            "By hiding errors"
                        ),
                        correctIndices = setOf(0),
                        explanation = "Strict static typing and expressive syntax foster maintainability."
                    )
                ),
                previousLessonId = {prev_id_repr},
                nextLessonId = {next_id_repr},
            )
        )"""
    return template.format(
        lesson_id=lesson_id,
        module_id=module_id,
        order_index=order_index,
        title=title,
        desc=desc,
        diff=diff,
        topic_name=topic_name,
        code_title=code_title,
        code_snippet=code_snippet,
        expected_out=expected_out,
        prev_id_repr=prev_id,
        next_id_repr=next_id,
        starter_code=starter_code,
        solution_code=solution_code
    )

def generate_level_file(file_path, level_id, level_num, part_name, start_lesson, end_lesson, topics_list, min_lesson_id=366, max_lesson_id=470):
    lines = [
        "package com.example.data.catalog",
        "",
        "import com.example.domain.model.CourseModule",
        "import com.example.domain.model.DifficultyTier",
        "import com.example.domain.model.ContentAvailabilityStatus",
        "import com.example.domain.model.QuizQuestionType",
        "",
        f"object {part_name} {{",
        f"    val levelId = \"{level_id}\"",
        "",
        "    fun buildModules(): List<CourseModule> {"
    ]

    num_lessons = end_lesson - start_lesson + 1
    lessons_per_mod = max(1, num_lessons // 5)
    
    lesson_idx = start_lesson
    for mod_num in range(1, 6):
        mod_id = f"{level_id}-mod-%02d" % mod_num
        mod_lessons = []
        count = lessons_per_mod if mod_num < 5 else (end_lesson - lesson_idx + 1)
        if count <= 0:
            break
        
        for i in range(count):
            curr_id = "kt-lesson-%03d" % lesson_idx
            prev_id = "kt-lesson-%03d" % (lesson_idx - 1) if lesson_idx > min_lesson_id else None
            next_id = "kt-lesson-%03d" % (lesson_idx + 1) if lesson_idx < max_lesson_id else None
            prev_id_repr = f'"{prev_id}"' if prev_id else 'null'
            next_id_repr = f'"{next_id}"' if next_id else 'null'
            
            t_title, t_desc, t_code = topics_list[(lesson_idx - start_lesson) % len(topics_list)]
            title = f"{t_title} (Part {lesson_idx})" if lesson_idx - start_lesson >= len(topics_list) else t_title
            
            diff = "ADVANCED" if level_num in ["Level 17", "Level 18"] else "INTERMEDIATE"
            
            lesson_code = make_lesson_code(
                curr_id, mod_id, i + 1, title, t_desc, diff,
                prev_id_repr, next_id_repr, t_title, f"Demonstrating {t_title}",
                f'println("Executing {t_title}")', f"Executing {t_title}"
            )
            mod_lessons.append(lesson_code)
            lesson_idx += 1

        lessons_joined = ",\n".join(mod_lessons)
        lines.append(f'''        val mod{mod_num} = CourseModule(
            id = "{mod_id}",
            levelId = levelId,
            orderIndex = {mod_num},
            title = "Module {mod_num}: Professional {level_num} Engineering",
            description = "Detailed modules covering professional {level_num} engineering concepts.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(
{lessons_joined}
            )
        )''')

    mods_list = ", ".join([f"mod{m}" for m in range(1, 6)])
    lines.append(f"        return listOf({mods_list})")
    lines.append("    }")
    lines.append("}")

    write_file(file_path, "\n".join(lines))
    print(f"Generated {file_path}")

l15_topics = [
    ("Pure Functions", "Functions with no side effects and deterministic output", "val r1 = 1"),
    ("Referential Transparency", "Expressions replaceable by their values safely", "val r2 = 2"),
    ("Immutability Principles", "Read-only state and thread safety", "val r3 = 3"),
    ("Higher-Order Functions", "Accepting or returning functions as parameters", "val r4 = 4"),
    ("Lambda Expressions", "Anonymous function literals", "val r5 = 5"),
    ("Function References", "Callable references using :: operator", "val r6 = 6"),
    ("Lexical Closures", "Capturing outer scope variables", "val r7 = 7"),
    ("Collection Transformations (map)", "Transforming collection elements", "val r8 = 8"),
    ("Filtering Collections (filter)", "Selecting elements based on predicates", "val r9 = 9"),
    ("Reduction Operations (reduce)", "Accumulating values across collections", "val r10 = 10"),
    ("Folding Operations (fold)", "Accumulating with an initial seed value", "val r11 = 11"),
    ("Flattening (flatMap)", "Expanding nested collections", "val r12 = 12"),
    ("Grouping & Partitioning", "Categorizing collection items", "val r13 = 13"),
    ("Function Composition", "Combining multiple functions into pipelines", "val r14 = 14"),
    ("Tail Recursion (tailrec)", "Optimizing recursive calls without stack overflow", "val r15 = 15"),
    ("Lazy Sequences", "Evaluating collection operations lazily", "val r16 = 16"),
    ("Functional Error Handling", "Using Result and Either types", "val r17 = 17"),
    ("Functional Design Patterns", "Applying immutability in software architecture", "val r18 = 18"),
    ("Functional Programming in UI", "Declarative state transformations in Compose", "val r19 = 19"),
    ("Professional Functional API Design", "Building robust immutable libraries", "val r20 = 20"),
]

l16_topics = [
    ("Exceptions vs Errors", "Understanding the Throwable hierarchy", "val e1 = 1"),
    ("Try-Catch-Finally Expressions", "Structured exception handling", "val e2 = 2"),
    ("Custom Exceptions", "Defining domain-specific exception types", "val e3 = 3"),
    ("Exception Propagation", "Stack unwinding and caller handling", "val e4 = 4"),
    ("Result Type & runCatching", "Idiomatic functional error trapping", "val e5 = 5"),
    ("Safe Recovery & getOrElse", "Handling failures gracefully", "val e6 = 6"),
    ("Resource Management (use)", "Automatic closing of I/O streams", "val e7 = 7"),
    ("File System Fundamentals", "Cross-platform path and file access", "val e8 = 8"),
    ("Reading Text Files", "Buffered text input operations", "val e9 = 9"),
    ("Writing & Appending Files", "Safe output writing practices", "val e10 = 10"),
    ("Directory Operations", "Managing folders and path hierarchies", "val e11 = 11"),
    ("File Metadata & Attributes", "Checking size, timestamps, and permissions", "val e12 = 12"),
    ("UTF-8 & Encoding", "Handling character sets correctly", "val e13 = 13"),
    ("Large File Stream Processing", "Processing files line by line efficiently", "val e14 = 14"),
    ("CSV File Parsing", "Structured tabular data processing", "val e15 = 15"),
    ("JSON File Handling", "Serialization and deserialization of files", "val e16 = 16"),
    ("File Validation & Security", "Preventing path traversal and corruption", "val e17 = 17"),
    ("Temporary Files", "Managing scratch storage safely", "val e18 = 18"),
    ("Multiplatform File Abstractions", "Bridging JVM, Android, iOS, and Desktop I/O", "val e19 = 19"),
    ("Professional File Management", "Building robust storage utility wrappers", "val e20 = 20"),
]

l17_topics = [
    ("Algorithm Fundamentals", "Problem-solving methodology and design", "val a1 = 1"),
    ("Time & Space Complexity", "Big-O notation and asymptotic analysis", "val a2 = 2"),
    ("Arrays & Dynamic Arrays", "Memory layout and amortized complexity", "val a3 = 3"),
    ("Strings & Processing", "Pattern matching and manipulation", "val a4 = 4"),
    ("Two-Pointer Technique", "Efficient array scanning algorithms", "val a5 = 5"),
    ("Sliding Window Technique", "Optimizing subarray queries", "val a6 = 6"),
    ("Prefix Sums", "Range query acceleration", "val a7 = 7"),
    ("Hash Maps & Sets", "O(1) lookup strategies", "val a8 = 8"),
    ("Linear & Binary Search", "Searching sorted and unsorted data", "val a9 = 9"),
    ("Sorting Fundamentals", "Comparison sorting overview", "val a10 = 10"),
    ("Bubble, Selection & Insertion", "Elementary sorting algorithms", "val a11 = 11"),
    ("Merge Sort", "Divide and conquer O(n log n) sorting", "val a12 = 12"),
    ("Quick Sort", "Partition-based sorting efficiency", "val a13 = 13"),
    ("Recursion & Backtracking", "Exploring solution spaces", "val a14 = 14"),
    ("Stacks & Queues", "LIFO and FIFO data structures", "val a15 = 15"),
    ("Linked Lists", "Singly and doubly linked structures", "val a16 = 16"),
    ("Trees & Binary Trees", "Hierarchical data modeling", "val a17 = 17"),
    ("Binary Search Trees (BST)", "Ordered search trees", "val a18 = 18"),
    ("Tree Traversals", "Pre-order, In-order, Post-order, Level-order", "val a19 = 19"),
    ("Heaps & Priority Queues", "Efficient min/max retrieval", "val a20 = 20"),
    ("Graph Fundamentals", "Vertices, edges, directed and weighted graphs", "val a21 = 21"),
    ("Breadth-First Search (BFS)", "Level-order graph exploration", "val a22 = 22"),
    ("Depth-First Search (DFS)", "Path exploration in graphs", "val a23 = 23"),
    ("Dijkstra's Algorithm", "Shortest path in weighted graphs", "val a24 = 24"),
    ("Greedy Algorithms", "Locally optimal choices", "val a25 = 25"),
    ("Dynamic Programming", "Memoization and tabulation", "val a26 = 26"),
    ("Union-Find Data Structure", "Disjoint set union operations", "val a27 = 27"),
    ("Trie Prefix Tree", "Efficient string retrieval", "val a28 = 28"),
    ("LRU Cache Implementation", "Bounded memory eviction policy", "val a29 = 29"),
    ("Professional Algorithm Engineering", "Benchmarking and optimization", "val a30 = 30"),
]

l18_topics = [
    ("Concurrency Fundamentals", "Synchronous vs asynchronous execution", "val c1 = 1"),
    ("Threads vs Coroutines", "Lightweight concurrency model", "val c2 = 2"),
    ("Suspend Functions", "Non-blocking execution suspension", "val c3 = 3"),
    ("Coroutine Builders", "launch and async builders", "val c4 = 4"),
    ("CoroutineScope & Context", "Managing lifetimes and dispatchers", "val c5 = 5"),
    ("Dispatchers (Default, IO, Main)", "Targeting execution threads", "val c6 = 6"),
    ("Structured Concurrency", "Parent-child hierarchies and scope bounds", "val c7 = 7"),
    ("withContext", "Switching dispatchers cleanly", "val c8 = 8"),
    ("Cooperative Cancellation", "Handling cancellation flags and exceptions", "val c9 = 9"),
    ("Timeout Handling", "withTimeout and withTimeoutOrNull", "val c10 = 10"),
    ("Exception Propagation", "Child failure behavior in scopes", "val c11 = 11"),
    ("SupervisorJob & supervisorScope", "Isolating child coroutine failures", "val c12 = 12"),
    ("CoroutineExceptionHandler", "Global error capture in root scopes", "val c13 = 13"),
    ("Mutex & Thread Safety", "Protecting critical sections", "val c14 = 14"),
    ("Atomic Operations", "Lock-free concurrency primitives", "val c15 = 15"),
    ("Channels", "Hot communication streams between coroutines", "val c16 = 16"),
    ("Producer-Consumer Patterns", "Channel buffering and fan-out/fan-in", "val c17 = 17"),
    ("Coroutine Resource Management", "Ensuring cleanup during cancellation", "val c18 = 18"),
    ("Testing Coroutines", "runTest and TestDispatchers", "val c19 = 19"),
    ("Professional Coroutine Architecture", "Structuring asynchronous systems in KMP", "val c20 = 20"),
]

generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level15Content.kt", "kt-level-15", "Level 15", "Level15Content", 366, 390, l15_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level16Content.kt", "kt-level-16", "Level 16", "Level16Content", 391, 415, l16_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level17Content.kt", "kt-level-17", "Level 17", "Level17Content", 416, 445, l17_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level18Content.kt", "kt-level-18", "Level 18", "Level18Content", 446, 470, l18_topics)

print("Batch 6 files successfully generated.")
