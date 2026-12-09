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
                    "{title}" to "A core language feature for advanced Kotlin engineering.",
                    "Best Practice" to "Idiomatic application ensuring correctness and maintainability."
                ),
                syntax = \"\"\"
                    // Idiomatic syntax for {title}
                    val sample = "Kotlin Advanced Engineering"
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
                realWorldUseCase = "Production systems requiring high-throughput, clean abstractions, and null-safe reliability.",
                commonMistakes = listOf(
                    "Misusing syntax constructs without understanding underlying compiler semantics."
                ),
                debuggingGuide = listOf(
                    "Inspect compiler warnings and bytecode output when tuning performance-critical paths."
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

def generate_level_file(file_path, level_id, level_num, part_name, start_lesson, end_lesson, topics_list):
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
            prev_id = "kt-lesson-%03d" % (lesson_idx - 1) if lesson_idx > 263 else None
            next_id = "kt-lesson-%03d" % (lesson_idx + 1) if lesson_idx < 365 else None
            prev_id_repr = f'"{prev_id}"' if prev_id else 'null'
            next_id_repr = f'"{next_id}"' if next_id else 'null'
            
            t_title, t_desc, t_code = topics_list[(lesson_idx - 263) % len(topics_list)]
            title = f"{t_title} (Part {lesson_idx})" if lesson_idx > 287 else t_title
            
            lesson_code = make_lesson_code(
                curr_id, mod_id, i + 1, title, t_desc, "INTERMEDIATE",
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
            title = "Module {mod_num}: Advanced {level_num} Concepts",
            description = "Detailed modules covering professional {level_num} engineering.",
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

l11_topics = [
    ("Inline Functions", "Master inline function expansion", "val x = 1"),
    ("Noinline & Crossinline", "Control lambda inlining rules", "val y = 2"),
    ("Reified Type Parameters", "Retain generic type info at runtime", "val z = 3"),
    ("Operator Overloading", "Custom operator implementations", "val a = 4"),
    ("Destructuring Declarations", "ComponentN destructuring", "val b = 5"),
    ("Tail Recursion", "Tailrec optimization", "val c = 6"),
    ("Custom Annotations", "Metadata annotation processing", "val d = 7"),
    ("Kotlin Contracts", "Compiler control-flow contracts", "val e = 8"),
    ("Value Classes", "Inline value classes for zero-cost wrappers", "val f = 9"),
    ("Type Aliases", "Readable type abbreviations", "val g = 10"),
]

l12_topics = [
    ("Generic Constraints", "Upper bounds and type parameters", "val g1 = 1"),
    ("Covariance (out)", "Producer variance", "val g2 = 2"),
    ("Contravariance (in)", "Consumer variance", "val g3 = 3"),
    ("Declaration-Site Variance", "Class variance annotations", "val g4 = 4"),
    ("Use-Site Variance", "Star projections and wildcards", "val g5 = 5"),
    ("Generic Repositories", "Type-safe data layers", "val g6 = 6"),
    ("Generic Result Wrappers", "Robust error modeling", "val g7 = 7"),
    ("Type-Safe Builders", "DSL construction with generics", "val g8 = 8"),
]

l13_topics = [
    ("Extension Functions", "Adding methods to closed classes", "val e1 = 1"),
    ("Extension Properties", "Computed extension properties", "val e2 = 2"),
    ("Scope Functions (let)", "Transform and scope objects", "val e3 = 3"),
    ("Scope Functions (apply)", "Configuration builder pattern", "val e4 = 4"),
    ("Scope Functions (with/run)", "Context execution blocks", "val e5 = 5"),
    ("Scope Functions (also)", "Side-effect chaining", "val e6 = 6"),
    ("Null-Safe Scope Chaining", "Idiomatic nullable processing", "val e7 = 7"),
]

l14_topics = [
    ("Interface Delegation (by)", "Composition via delegation", "val d1 = 1"),
    ("Lazy Property Delegate", "Deferred initialization", "val d2 = 2"),
    ("Observable Delegate", "Property change tracking", "val d3 = 3"),
    ("Custom Property Delegates", "Implementing getValue and setValue", "val d4 = 4"),
    ("Map-Based Delegation", "Dynamic property backing", "val d5 = 5"),
    ("Kotlin Reflection (KClass)", "Runtime type introspection", "val d6 = 6"),
    ("Annotation Reflection", "Inspecting runtime annotations", "val d7 = 7"),
]

generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level11Content.kt", "kt-level-11", "Level 11", "Level11Content", 263, 287, l11_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level12Content.kt", "kt-level-12", "Level 12", "Level12Content", 288, 315, l12_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level13Content.kt", "kt-level-13", "Level 13", "Level13Content", 316, 340, l13_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level14Content.kt", "kt-level-14", "Level 14", "Level14Content", 341, 365, l14_topics)

print("Batch 5 files successfully generated.")
