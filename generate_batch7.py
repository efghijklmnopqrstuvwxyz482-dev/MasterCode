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

def generate_level_file(file_path, level_id, level_num, part_name, start_lesson, end_lesson, topics_list, min_lesson_id=471, max_lesson_id=570):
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
            
            diff = "ADVANCED" if level_num in ["Level 19", "Level 20", "Level 21", "Level 22"] else "INTERMEDIATE"
            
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

l19_topics = [
    ("Reactive Programming Basics", "Asynchronous data streams and observer pattern", "val f1 = 1"),
    ("Cold vs Hot Streams", "Understanding emission models and lazy execution", "val f2 = 2"),
    ("Kotlin Flow Fundamentals", "Asynchronous cold streams with coroutines", "val f3 = 3"),
    ("Flow Builders (flow, flowOf, asFlow)", "Creating data streams from various sources", "val f4 = 4"),
    ("Flow Collection (collect, collectLatest)", "Consuming stream emissions asynchronously", "val f5 = 5"),
    ("Flow Cancellation & Lifecycle", "Cooperative cancellation in reactive pipelines", "val f6 = 6"),
    ("Intermediate Operators (map, filter)", "Transforming and filtering flow elements", "val f7 = 7"),
    ("Advanced Operators (transform, take, drop)", "Controlling emission flow and shape", "val f8 = 8"),
    ("Lifecycle Hooks (onEach, onStart, onCompletion)", "Observing stream events and side effects", "val f9 = 9"),
    ("Error Handling (catch, retry)", "Resilient stream error recovery strategies", "val f10 = 10"),
    ("Flow Context & flowOn", "Switching dispatcher context for upstream emissions", "val f11 = 11"),
    ("Buffering & Conflation (buffer, conflate)", "Managing backpressure and slow consumers", "val f12 = 12"),
    ("Combining Flows (zip, combine, merge)", "Interleaving multiple asynchronous streams", "val f13 = 13"),
    ("Flattening Flows (flatMapConcat, flatMapMerge, flatMapLatest)", "Mapping emissions to inner flows", "val f14 = 14"),
    ("StateFlow Fundamentals", "Hot state-holder observable property stream", "val f15 = 15"),
    ("MutableStateFlow & State Updates", "Managing atomic UI state in ViewModels", "val f16 = 16"),
    ("SharedFlow Fundamentals", "Hot event stream with configurable replay and buffer", "val f17 = 17"),
    ("StateFlow vs SharedFlow vs LiveData", "Comparing reactive state and event primitives", "val f18 = 18"),
    ("Event Architecture with SharedFlow", "Handling one-shot UI navigation and snackbars", "val f19 = 19"),
    ("Flow Testing with Turbine", "Testing asynchronous flows with deterministic time", "val f20 = 20"),
    ("Flow with Room Database", "Reactive database queries via Flow and DAOs", "val f21 = 21"),
    ("Flow with Jetpack Compose", "Collecting flows using collectAsStateWithLifecycle", "val f22 = 22"),
    ("Lifecycle-Aware Collection in Android", "Preventing resource leaks during configuration changes", "val f23 = 23"),
    ("Backpressure & Performance", "Optimizing high-throughput reactive systems", "val f24 = 24"),
    ("Professional Reactive Architecture", "End-to-end reactive data layer design", "val f25 = 25"),
]

l20_topics = [
    ("Kotlin Platform Architecture", "Overview of JVM, Native, JS and Wasm targets", "val j1 = 1"),
    ("Kotlin Compiler Pipeline", "From source code to intermediate representation and bytecode", "val j2 = 2"),
    ("JVM Architecture & Runtime", "Java Virtual Machine execution engine internals", "val j3 = 3"),
    ("Class Loading Hierarchy", "Bootstrap, extension, and application class loaders", "val j4 = 4"),
    ("Bytecode Inspection & javap", "Analyzing compiled JVM instructions", "val j5 = 5"),
    ("Kotlin Property Compilation", "Backing fields, getters, setters, and synthetic methods", "val j6 = 6"),
    ("Data Class Generated Methods", "Under-the-hood equals, hashCode, toString, and copy", "val j7 = 7"),
    ("Companion Object Internals", "Static field generation and instance holding", "val j8 = 8"),
    ("Inline Functions & Bytecode Expansion", "Eliminating lambda allocation overhead", "val j9 = 9"),
    ("Reified Type Parameters", "Preserving generic type information at runtime", "val j10 = 10"),
    ("Type Erasure & JVM Generics", "Handling generic type boundaries in bytecode", "val j11 = 11"),
    ("Boxing & Unboxing Primitives", "Performance costs of primitive wrapper allocations", "val j12 = 12"),
    ("JVM Memory Model (Stack & Heap)", "Memory allocation and object lifetimes", "val j13 = 13"),
    ("Garbage Collection Fundamentals", "Generational GC and pause-time optimization", "val j14 = 14"),
    ("Memory Leaks in JVM", "Common reference retention pitfalls", "val j15 = 15"),
    ("Strong, Weak & Soft References", "Managing cache lifetimes via Reference classes", "val j16 = 16"),
    ("JIT Compilation & Performance", "HotSpot profiling and machine code optimization", "val j17 = 17"),
    ("JVM Thread Synchronization", "Monitors, synchronized blocks, and volatile fields", "val j18 = 18"),
    ("Java Memory Model & Atomicity", "Happens-before relationships and atomic variables", "val j19 = 19"),
    ("Kotlin Reflection (KClass, KType)", "Runtime type introspection and metadata", "val j20 = 20"),
    ("Annotations & Retention Policies", "Source, binary, and runtime annotation processing", "val j21 = 21"),
    ("Java Interoperability Pitfalls", "Platform types, nullability checks, and SAM conversions", "val j22 = 22"),
    ("JVM Debugging & Bytecode Tracing", "Inspecting runtime execution stacks", "val j23 = 23"),
    ("Profiling & Benchmarking", "Measuring performance with JMH and profilers", "val j24 = 24"),
    ("Professional Kotlin/JVM Engineering", "Systems tuning and production hardening", "val j25 = 25"),
]

l21_topics = [
    ("Serialization Fundamentals", "Converting object graphs to transmission formats", "val s1 = 1"),
    ("JSON Data Format Architecture", "Objects, arrays, primitives, and schema design", "val s2 = 2"),
    ("kotlinx.serialization Introduction", "Compile-time plugin generation vs reflection", "val s3 = 3"),
    ("@Serializable & Basic Usage", "Annotating data classes for JSON serialization", "val s4 = 4"),
    ("Json Configuration & Formatter", "Configuring pretty printing and formatting rules", "val s5 = 5"),
    ("Encoding & Decoding Strings", "Json.encodeToString and Json.decodeFromString", "val s6 = 6"),
    ("Property Mapping & SerialName", "Custom JSON key naming and aliasing", "val s7 = 7"),
    ("Optional Properties & Default Values", "Handling missing fields with default values", "val s8 = 8"),
    ("Nullable Fields & Explicit Nulls", "Controlling null serialization in payloads", "val s9 = 9"),
    ("Handling Unknown Keys", "ignoreUnknownKeys configuration for schema evolution", "val s10 = 10"),
    ("Custom Serializers (KSerializer)", "Implementing custom serialization logic", "val s11 = 11"),
    ("Contextual & Polymorphic Serialization", "Serializing class hierarchies and interfaces", "val s12 = 12"),
    ("Sealed Class Serialization", "Type-safe polymorphic JSON payloads", "val s13 = 13"),
    ("SerializersModule & Registration", "Managing polymorphic serializers in registries", "val s14 = 14"),
    ("Inline Value Class Serialization", "Zero-cost wrapper serialization", "val s15 = 15"),
    ("Enum & Date/Time Serialization", "Custom formatting for dates and enums", "val s16 = 16"),
    ("API DTO vs Domain Models", "Separating data transfer objects from business logic", "val s17 = 17"),
    ("JSON Validation & Error Handling", "Catching malformed payload exceptions", "val s18 = 18"),
    ("Large JSON Documents & Streaming", "Efficient memory handling for large payloads", "val s19 = 19"),
    ("Backward & Forward Compatibility", "Evolving API contracts safely over time", "val s20 = 20"),
    ("Serialization with Ktor Client", "Automatic content negotiation in network calls", "val s21 = 21"),
    ("Serialization with Retrofit", "Integrating kotlinx.serialization with Retrofit", "val s22 = 22"),
    ("Offline JSON Storage & Caching", "Persisting serialized models locally", "val s23 = 23"),
    ("Configuration File Management", "Reading and writing app config files", "val s24 = 24"),
    ("Professional Serialization Architecture", "Robust multiplatform data exchange pipelines", "val s25 = 25"),
]

l22_topics = [
    ("Introduction to Domain-Specific Languages", "Internal vs external DSLs in Kotlin", "val d1 = 1"),
    ("Lambda with Receiver", "Understanding function types with receiver (A.() -> B)", "val d2 = 2"),
    ("Scope Functions in DSLs", "Using apply, run, with, also, and let in builders", "val d3 = 3"),
    ("Type-Safe Builders", "Constructing hierarchical trees cleanly", "val d4 = 4"),
    ("Nested DSL Structures", "Building compound object graphs safely", "val d5 = 5"),
    ("DSL Scope Control (@DslMarker)", "Preventing outer receiver implicit access errors", "val d6 = 6"),
    ("Custom Annotations for DSLs", "Targeting annotation processors and scopes", "val d7 = 7"),
    ("Kotlin Compiler Contracts", "Enabling smart casts and analyzer optimizations", "val d8 = 8"),
    ("Operator Overloading in DSLs", "Custom operator syntax for expressive APIs", "val d9 = 9"),
    ("Infix Functions for Readability", "Natural language syntax in custom APIs", "val d10 = 10"),
    ("Destructuring & Component Functions", "Unpacking DSL builder results", "val d11 = 11"),
    ("Property Delegation in DSLs", "Dynamic backing properties for configuration", "val d12 = 12"),
    ("Gradle Kotlin DSL Architecture", "Build script structuring and type-safe accessors", "val d13 = 13"),
    ("Compose UI DSL Concepts", "Declarative UI trees as internal DSLs", "val d14 = 14"),
    ("HTML Builder DSL Project", "Constructing HTML documents type-safely", "val d15 = 15"),
    ("Form Validation DSL Project", "Expressive validation rule definitions", "val d16 = 16"),
    ("SQL Query Builder DSL Project", "Type-safe database statement construction", "val d17 = 17"),
    ("Routing & Navigation DSL Project", "Defining clean endpoint and screen routes", "val d18 = 18"),
    ("Workflow Definition DSL", "Modeling state machines declaratively", "val d19 = 19"),
    ("Testing Custom DSLs", "Writing assertions and unit tests for builders", "val d20 = 20"),
    ("DSL Error Messages & Diagnostics", "Providing helpful compile-time feedback", "val d21 = 21"),
    ("DSL Performance Optimization", "Minimizing lambda allocation overhead", "val d22 = 22"),
    ("API Design Best Practices", "Balancing expressiveness and compile speed", "val d23 = 23"),
    ("Advanced DSL Composition", "Combining multiple mini-DSLs together", "val d24 = 24"),
    ("Professional Kotlin DSL Library", "Publishing clean internal DSL APIs", "val d25 = 25"),
]

generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level19Content.kt", "kt-level-19", "Level 19", "Level19Content", 471, 495, l19_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level20Content.kt", "kt-level-20", "Level 20", "Level20Content", 496, 520, l20_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level21Content.kt", "kt-level-21", "Level 21", "Level21Content", 521, 545, l21_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level22Content.kt", "kt-level-22", "Level 22", "Level22Content", 546, 570, l22_topics)

print("Batch 7 files successfully generated.")
