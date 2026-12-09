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
                introduction = "In professional Android and Kotlin engineering, mastering {title} enables robust, high-performance, and maintainable software architecture across modern mobile systems.",
                theory = \"\"\"
                    Professional theory for {title}:
                    - Core principles and Android SDK guarantees.
                    - Memory layout and execution efficiency.
                    - Real-world architectural patterns.
                \"\"\",
                definitions = listOf(
                    "{title}" to "A core engineering concept in professional Android development.",
                    "Best Practice" to "Idiomatic application ensuring correctness and maintainability."
                ),
                syntax = \"\"\"
                    // Idiomatic syntax for {title}
                    val sample = "Android Engineering"
                \"\"\",
                syntaxSymbols = listOf(
                    "syntax" to "Standard Android/Kotlin construct."
                ),
                codeTitle = "{code_title}",
                filePath = "src/main/kotlin/level/{lesson_id}.kt",
                projectSetupNotes = "Standalone Android snippet.",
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
                realWorldUseCase = "Production Android apps requiring high performance, clean abstractions, and robust reliability.",
                commonMistakes = listOf(
                    "Misusing SDK APIs without understanding lifecycle constraints."
                ),
                debuggingGuide = listOf(
                    "Inspect logcat and system diagnostics when tuning performance-critical paths."
                ),
                exerciseTitle = "Practice {title}",
                exercisePrompt = "Implement a clean function utilizing {title}.",
                exerciseStarterCode = "{starter_code}",
                exerciseHint = "Follow standard Android idioms.",
                exerciseSolution = "{solution_code}",
                miniProject = null,
                summary = listOf("Mastered {title}.", "Applied professional Android engineering patterns."),
                references = listOf("Android Developer Documentation"),
                topics = listOf("{topic_name}" to "Core concept explanation"),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What is the primary purpose of {title} in Android development?",
                        options = listOf(
                            "To provide efficient, type-safe semantics and robust architecture",
                            "To slow down compilation",
                            "To disable security checks",
                            "To require legacy XML layouts"
                        ),
                        correctIndices = setOf(0),
                        explanation = "{title} ensures clean, high-performance Android engineering."
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: {title} is fully supported in modern Android and Jetpack architectures.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True, core Android features are fully supported in modern workflows."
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
                            "Ignoring lifecycle constraints and thread boundaries",
                            "Writing clean code",
                            "Using val instead of var",
                            "Formatting indentation"
                        ),
                        correctIndices = setOf(0),
                        explanation = "Always heed lifecycle constraints and thread boundaries."
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "How does {title} improve app maintainability?",
                        options = listOf(
                            "By enforcing strict architectural separation and idiomatic APIs",
                            "By adding boilerplate",
                            "By removing tests",
                            "By hiding errors"
                        ),
                        correctIndices = setOf(0),
                        explanation = "Strict architectural separation and idiomatic APIs foster maintainability."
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

def generate_level_file(file_path, level_id, level_num, part_name, start_lesson, end_lesson, topics_list, min_lesson_id=571, max_lesson_id=675):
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
            
            diff = "INTERMEDIATE" if level_num in ["Level 23", "Level 24"] else "ADVANCED"
            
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

l23_topics = [
    ("Android Platform Architecture", "Linux kernel, HAL, runtime, framework, and app layers", "val ad1 = 1"),
    ("Android Development Environment", "Android Studio, SDK manager, and tools setup", "val ad2 = 2"),
    ("Virtual & Physical Devices", "AVD emulators and USB debugging configuration", "val ad3 = 3"),
    ("ADB Fundamentals", "Android Debug Bridge commands and device interaction", "val ad4 = 4"),
    ("Android Project Anatomy", "Directory structure of modern Android applications", "val ad5 = 5"),
    ("Gradle Build System", "Build phases, tasks, and dependency resolution", "val ad6 = 6"),
    ("Gradle Kotlin DSL", "Build scripts using build.gradle.kts and type-safe accessors", "val ad7 = 7"),
    ("Application ID & Namespace", "Package names, application IDs, and build variants", "val ad8 = 8"),
    ("SDK Versions (Min, Compile, Target)", "API level management and compatibility checks", "val ad9 = 9"),
    ("Android Resources", "Drawables, values, strings, layouts, and assets", "val ad10 = 10"),
    ("Resource Qualifiers", "Density, locale, night mode, and screen size alternatives", "val ad11 = 11"),
    ("Android Manifest", "Component declarations, permissions, and app metadata", "val ad12 = 12"),
    ("App Branding & Icons", "Adaptive launcher icons and theme styling", "val ad13 = 13"),
    ("Material Design in Android", "M3 color schemes, typography, and shape systems", "val ad14 = 14"),
    ("XML Layouts vs Jetpack Compose", "Transitioning from view-based UI to declarative UI", "val ad15 = 15"),
    ("Kotlin Android Coding Standards", "Idiomatic Kotlin patterns for mobile development", "val ad16 = 16"),
    ("Logging & Logcat", "Effective debugging with Android Log and filters", "val ad17 = 17"),
    ("Debugging Android Apps", "Breakpoints, expression evaluation, and layout inspection", "val ad18 = 18"),
    ("Building Debug & Release APKs", "Signing configurations and build variants", "val ad19 = 19"),
    ("AAB & Google Play Publishing", "Android App Bundles and delivery optimization", "val ad20 = 20"),
    ("Android App Testing", "Local unit tests and instrumented tests overview", "val ad21 = 21"),
    ("Project Organization", "Package structuring and modularization strategies", "val ad22 = 22"),
    ("Android Workflow Optimization", "Fast iteration and deployment practices", "val ad23 = 23"),
    ("First Android Project Case Study", "Building and running a starter app end-to-end", "val ad24 = 24"),
    ("Professional Android Setup", "Production-grade project initialization", "val ad25 = 25"),
]

l24_topics = [
    ("Android SDK Architecture", "Framework APIs and system service wrappers", "val c1 = 1"),
    ("Application Components Overview", "Activities, Services, BroadcastReceivers, and ContentProviders", "val c2 = 2"),
    ("Activity Fundamentals", "Creating and managing user interface screens", "val c3 = 3"),
    ("Activity Lifecycle", "States from onCreate to onDestroy and process death", "val c4 = 4"),
    ("Activity State Restoration", "Saving and restoring UI state across rotations", "val c5 = 5"),
    ("Intent Fundamentals", "Messaging objects for component communication", "val c6 = 6"),
    ("Explicit vs Implicit Intents", "Targeting specific components vs system action resolution", "val c7 = 7"),
    ("Intent Filters & Deep Links", "Handling incoming URLs and action intents", "val c8 = 8"),
    ("Activity Results API", "Modern launcher contracts for returning data", "val c9 = 9"),
    ("Services Fundamentals", "Executing background tasks without UI", "val c10 = 10"),
    ("Foreground Services & Notifications", "Running persistent background jobs safely", "val c11 = 11"),
    ("Broadcast Receivers", "Listening for system and app-wide broadcasts", "val c12 = 12"),
    ("Content Providers", "Sharing structured data across applications", "val c13 = 13"),
    ("Android Permissions Model", "Install-time normal permissions and runtime safety", "val c14 = 14"),
    ("Dangerous Permissions & Request Flow", "Runtime permission dialogs and rationale handling", "val c15 = 15"),
    ("App-Specific Storage", "Internal and external private app storage folders", "val c16 = 16"),
    ("Shared Media Storage & Photo Picker", "Accessing photos and documents without broad permissions", "val c17 = 17"),
    ("FileProvider & Secure Sharing", "Exposing local files via content URIs safely", "val c18 = 19"),
    ("Notification Channels", "Creating and managing notification priority categories", "val c19 = 19"),
    ("Background Execution Limits", "Modern Android power management and restrictions", "val c20 = 20"),
    ("Configuration Changes & Rotation", "Handling screen orientation changes gracefully", "val c21 = 21"),
    ("Process Lifecycle & LMK", "Low Memory Killer and background process priority", "val c22 = 22"),
    ("Application Context vs Activity Context", "Memory leak prevention and correct usage", "val c23 = 23"),
    ("Android Security Best Practices", "Data encryption and secure communication", "val c24 = 24"),
    ("Professional Component Architecture", "Robust multi-component app design", "val c25 = 25"),
]

l25_topics = [
    ("Introduction to Jetpack Compose", "Modern declarative UI toolkit for Android", "val jc1 = 1"),
    ("Imperative vs Declarative UI", "Comparing view-based mutation with reactive re-rendering", "val jc2 = 2"),
    ("Composable Functions & Annotation", "Writing reusable UI building blocks with @Composable", "val jc3 = 3"),
    ("Compose Compiler & Runtime", "Under-the-hood tree generation and slot table", "val jc4 = 4"),
    ("Composition & Recomposition", "Smart skipping and recomposition triggers", "val jc5 = 5"),
    ("State in Compose", "remember and mutableStateOf reactive state holders", "val jc6 = 6"),
    ("State Hoisting & UDF", "Lifting state up and flowing events down", "val jc7 = 7"),
    ("RememberSaveable & Configuration Changes", "Preserving UI state across process death and rotation", "val jc8 = 8"),
    ("Side Effects (LaunchedEffect, DisposableEffect)", "Handling coroutines and cleanup in UI lifecycle", "val jc9 = 9"),
    ("DerivedStateOf & SnapshotFlow", "Optimizing frequent state changes and conversions", "val jc10 = 10"),
    ("Layout Fundamentals (Row, Column, Box)", "Core layout containers and alignment rules", "val jc11 = 11"),
    ("Modifiers & Modifier Ordering", "Chaining styling, sizing, and interaction behavior", "val jc12 = 12"),
    ("Lazy Lists & Grids (LazyColumn, LazyRow)", "Efficient scrolling lists for large datasets", "val jc13 = 13"),
    ("Material 3 Theming", "Customizing MaterialTheme, colors, typography, and shapes", "val jc14 = 14"),
    ("Basic Components (Button, TextField, Card)", "Standard Material 3 interactive widgets", "val jc15 = 15"),
    ("Dialogs, Snackbars & Bottom Sheets", "Overlays and contextual feedback components", "val jc16 = 16"),
    ("Scaffold & TopAppBar", "Structuring standard screen layouts and FABs", "val jc17 = 17"),
    ("Image Loading & Coil", "Displaying local and network images asynchronously", "val jc18 = 18"),
    ("Adaptive Layouts & Window Size Classes", "Building responsive UIs for phones, foldables, and tablets", "val jc19 = 19"),
    ("Accessibility & Semantics", "TalkBack support, content descriptions, and touch targets", "val jc20 = 20"),
    ("Compose Animations", "AnimatedVisibility, animate*AsState, and transitions", "val jc21 = 21"),
    ("Canvas Drawing & Custom Graphics", "Rendering custom shapes and charts imperatively", "val jc22 = 22"),
    ("Pointer Input & Gesture Handling", "Detecting taps, drags, scrolls, and transformations", "val jc23 = 23"),
    ("Compose UI Testing", "Writing unit and UI tests with ComposeTestRule", "val jc24 = 24"),
    ("Performance Optimization & Inspection", "Debugging recomposition counts with Layout Inspector", "val jc25 = 25"),
    ("Custom Layouts & Measurement", "Writing custom layout modifiers and measurables", "val jc26 = 26"),
    ("Reusable UI Architecture", "Designing modular and testable component libraries", "val jc27 = 27"),
    ("State Management Patterns", "Integrating ViewModels with Jetpack Compose", "val jc28 = 28"),
    ("Cross-Platform UI Considerations", "Sharing Compose UI between Android, Desktop, and iOS", "val jc29 = 29"),
    ("Professional Compose Architecture", "End-to-end production UI implementation", "val jc30 = 30"),
]

l26_topics = [
    ("Navigation Fundamentals", "Single-activity architecture and screen routing", "val n1 = 1"),
    ("Navigation Compose", "Type-safe navigation routing in Jetpack Compose", "val n2 = 2"),
    ("NavHost & NavController", "Managing navigation graphs and backstack state", "val n3 = 3"),
    ("Navigation Arguments & Query Parameters", "Passing parameters securely between screens", "val n4 = 4"),
    ("Saved State Handle", "Preserving argument state across process recreation", "val n5 = 5"),
    ("Back Stack Management", "Popping, clearing, and inclusive backstack control", "val n6 = 6"),
    ("Deep Links in Compose Navigation", "Opening specific screens from external URIs", "val n7 = 7"),
    ("Nested Navigation Graphs", "Structuring complex multi-section app flows", "val n8 = 8"),
    ("Bottom Navigation & Navigation Rails", "Ergonomic top-level screen switching", "val n9 = 9"),
    ("Conditional Navigation (Auth Flows)", "Guarding screens behind authentication state", "val n10 = 10"),
    ("Multiple Back Stacks", "Preserving tab states during bottom navigation switching", "val n11 = 11"),
    ("Navigation Testing", "Testing nav graph transitions and arguments", "val n12 = 12"),
    ("UI State Management Architecture", "Modeling loading, success, error, and empty states", "val n13 = 13"),
    ("ViewModel Integration", "Holding UI state and executing business logic safely", "val n14 = 14"),
    ("Unidirectional Data Flow (UDF)", "State down, events up architectural pattern", "val n15 = 15"),
    ("Component-Based UI Architecture", "Decoupling screens into atomic, testable widgets", "val n16 = 16"),
    ("Feature-Based Package Organization", "Scaling project structure across large engineering teams", "val n17 = 17"),
    ("Shared Multiplatform Navigation", "Balancing Android Navigation with KMP navigation", "val n18 = 18"),
    ("Responsive Navigation Patterns", "Adapting navigation UI for compact and expanded windows", "val n19 = 19"),
    ("Navigation Best Practices", "Avoiding common anti-patterns in screen routing", "val n20 = 20"),
    ("Handling One-Shot UI Events", "Preventing duplicate event delivery during navigation", "val n21 = 21"),
    ("Saved State Integration in ViewModels", "Restoring state seamlessly after process death", "val n22 = 22"),
    ("Modular Navigation Architecture", "Decoupling navigation routes across feature modules", "val n23 = 23"),
    ("Advanced Navigation Transitions", "Custom enter and exit animations between screens", "val n24 = 24"),
    ("Professional Navigation Architecture", "Production-grade multi-screen app design", "val n25 = 25"),
]

generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level23Content.kt", "kt-level-23", "Level 23", "Level23Content", 571, 595, l23_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level24Content.kt", "kt-level-24", "Level 24", "Level24Content", 596, 620, l24_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level25Content.kt", "kt-level-25", "Level 25", "Level25Content", 621, 650, l25_topics)
generate_level_file("composeApp/src/commonMain/kotlin/com/example/data/catalog/Level26Content.kt", "kt-level-26", "Level 26", "Level26Content", 651, 675, l26_topics)

print("Batch 8 files successfully generated.")
