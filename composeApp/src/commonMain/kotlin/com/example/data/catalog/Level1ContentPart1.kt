package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level1ContentPart1 {

    fun buildModules1To5(): List<CourseModule> = listOf(
        module01(),
        module02(),
        module03(),
        module04(),
        module05(),
    )

    private fun module01(): CourseModule {
        val modId = "kt-level-01-module-01"
        val l1 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-001",
                moduleId = modId,
                orderIndex = 1,
                title = "What Is Kotlin & Why It Exists",
                shortDescription = "Understand Kotlin's origin at JetBrains, its design philosophy, and where it runs today.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Explain what Kotlin is and which platforms it targets.",
                    "Trace Kotlin's evolution from JetBrains in 2011 to Google's preferred Android language.",
                    "Identify the four core design goals: conciseness, safety, interoperability, and toolability.",
                ),
                introduction = "Every modern software ecosystem evolves when older tools accumulate boilerplate or safety traps. Kotlin was engineered by JetBrains to give JVM and Android developers a cleaner, safer, expressive language without sacrificing existing libraries.",
                theory = """
                    Kotlin is a statically typed, general-purpose programming language developed by JetBrains. Unveiled in 2011 and reaching 1.0 in February 2016, Kotlin was named after Kotlin Island near St. Petersburg.

                    In 2017 Google announced official Android support for Kotlin, and in 2019 declared Android development Kotlin-first. Today Kotlin compiles to JVM bytecode (Kotlin/JVM), JavaScript/Wasm, and native machine code (Kotlin/Native) for iOS and desktop via Kotlin Multiplatform.

                    Kotlin's core design goals are:
                    1. Conciseness: Eliminate repetitive getter/setter and boilerplate ceremony.
                    2. Safety: Catch null-pointer mistakes at compile time instead of crashing in production.
                    3. Interoperability: Call existing Java libraries and frameworks seamlessly in both directions.
                    4. Toolability: Fast IDE analysis, refactoring, and compiler diagnostics.
                """,
                definitions = listOf(
                    "Static Typing" to "Every variable and expression has a known type verified by the compiler before the program runs.",
                    "JVM Bytecode" to "Platform-independent intermediate instructions executed by the Java Virtual Machine.",
                    "Interoperability" to "Kotlin code can directly instantiate Java classes, implement Java interfaces, and be called from Java.",
                ),
                syntax = """
                    // Concise Kotlin data representation vs verbose boilerplate
                    data class CourseInfo(val name: String, val version: Double)
                """,
                syntaxSymbols = listOf(
                    "//" to "Starts a single-line comment ignored by the compiler.",
                    "data class" to "Generates equals(), hashCode(), toString(), and copy() automatically.",
                    "val" to "Declares a read-only property whose reference cannot be reassigned.",
                    ":" to "Separates a variable or property name from its data type.",
                ),
                codeTitle = "Kotlin Overview Demo",
                filePath = "src/main/kotlin/level01/IntroKotlin.kt",
                projectSetupNotes = "Standard Kotlin/JVM console file. No external dependencies required.",
                sourceCode = """
                    data class PlatformTarget(val name: String, val runtime: String)

                    fun main() {
                        val targets = listOf(
                            PlatformTarget("Android", "ART / JVM"),
                            PlatformTarget("Backend", "JVM"),
                            PlatformTarget("Multiplatform", "Native / Wasm")
                        )
                        for (target in targets) {
                            println("Kotlin runs on ${'$'}{target.name} (${'$'}{target.runtime})")
                        }
                    }
                """,
                lineByLine = listOf(
                    "Line 1 defines an immutable PlatformTarget data class holding a platform name and runtime.",
                    "Line 3 declares the main() entry point where program execution begins.",
                    "Lines 4–8 create an immutable list of three PlatformTarget instances.",
                    "Lines 9–11 loop through each target and print a formatted summary line.",
                ),
                expectedOutput = """
                    Kotlin runs on Android (ART / JVM)
                    Kotlin runs on Backend (JVM)
                    Kotlin runs on Multiplatform (Native / Wasm)
                """,
                androidExample = null,
                realWorldUseCase = "JetBrains IntelliJ plugins, Android flagship apps (Google, Netflix, Duolingo), Ktor backend microservices, and shared business logic in Kotlin Multiplatform apps.",
                commonMistakes = listOf(
                    "Assuming Kotlin replaces the JVM: on Android and backend servers, Kotlin compiles down to JVM bytecode and reuses the standard JVM ecosystem.",
                    "Thinking Kotlin is only for Android: Kotlin is widely used for backend services, CLI tooling, and cross-platform libraries.",
                ),
                debuggingGuide = listOf(
                    "If 'Unresolved reference: println' appears, verify the Kotlin standard library is configured in your project.",
                    "Verify your JDK version (11 or 17+) if the IDE reports bytecode target mismatches.",
                ),
                exerciseTitle = "List Your Target Platforms",
                exercisePrompt = "Modify the list to add a fourth PlatformTarget named \"Desktop\" with runtime \"JVM Compose\" and print all four.",
                exerciseStarterCode = """
                    data class PlatformTarget(val name: String, val runtime: String)

                    fun main() {
                        val targets = listOf(
                            PlatformTarget("Android", "ART / JVM")
                        )
                        // Add Desktop target and print each
                    }
                """,
                exerciseHint = "Add another PlatformTarget(...) inside listOf(...) separated by a comma.",
                exerciseSolution = """
                    data class PlatformTarget(val name: String, val runtime: String)

                    fun main() {
                        val targets = listOf(
                            PlatformTarget("Android", "ART / JVM"),
                            PlatformTarget("Desktop", "JVM Compose")
                        )
                        for (target in targets) {
                            println("${'$'}{target.name} -> ${'$'}{target.runtime}")
                        }
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin is a modern, statically typed language created by JetBrains.",
                    "Core pillars: conciseness, null safety, 100% Java interop, and multiplatform reach.",
                    "Kotlin/JVM compiles `.kt` source files into `.class` bytecode files.",
                ),
                references = listOf(
                    "Next Lesson: Kotlin vs Java & Compiler Architecture",
                    "Official Docs: kotlinlang.org/docs/home.html",
                ),
                topics = listOf(
                    "What is Kotlin?" to "Definition, static typing, and multi-target compilation.",
                    "History & Development" to "JetBrains 2011 announcement, 1.0 release, and Google Android adoption.",
                    "Design Goals & Use Cases" to "Conciseness, safety, Java interop, Android, backend, and KMP.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which company created and leads the development of Kotlin?",
                        options = listOf("Oracle", "JetBrains", "Microsoft", "Meta"),
                        correctIndices = setOf(1),
                        explanation = "JetBrains created Kotlin in 2011 and continues to steward the language.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select ALL core design goals of Kotlin:",
                        options = listOf("Compile-time null safety", "100% Java interoperability", "Manual memory pointers only", "Concise expressive syntax"),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "Kotlin prioritizes safety, Java interoperability, and conciseness rather than raw manual pointer arithmetic.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Kotlin can only be used to build Android applications.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Kotlin also targets JVM backends, Desktop, WebAssembly/JS, and iOS/Native via Kotlin Multiplatform.",
                    ),
                ),
                nextLessonId = "kt-lesson-002",
            )
        )

        val l2 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-002",
                moduleId = modId,
                orderIndex = 2,
                title = "Kotlin vs Java & Kotlin/JVM Compiler",
                shortDescription = "Compare Kotlin with Java and trace how kotlinc compiles source files to JVM bytecode.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 11,
                objectives = listOf(
                    "Contrast Kotlin features (null safety, data classes, type inference) with traditional Java.",
                    "Describe the stages of the Kotlin/JVM compilation pipeline.",
                    "Explain how Kotlin and Java files coexist inside a single module.",
                ),
                introduction = "Understanding how Kotlin compares to Java—and how both compile to the same JVM bytecode—demystifies why Kotlin can call Java libraries with zero performance penalty.",
                theory = """
                    Both Java and Kotlin compile into `.class` bytecode files executed by the JVM (or ART via DEX on Android). Because they share a common runtime format, a Kotlin file can call a Java class and vice versa inside the same project.

                    Key differences between Kotlin and Java:
                    • Null Safety: Java throws NullPointerException at runtime when a reference is null. Kotlin distinguishes nullable (`String?`) from non-null (`String`) types at compile time.
                    • Type Inference: Kotlin infers variable types (`val count = 10`) without forcing redundant declarations.
                    • Top-Level Functions: Kotlin does not force every helper function inside a utility class.
                    • Concise Models: A single `data class` line replaces dozens of lines of getters, `equals`, `hashCode`, and `toString`.

                    The `kotlinc` compiler parses `.kt` files into an AST, resolves types and nullability contracts, lowers Kotlin constructs (such as default arguments or lambdas), and emits standard JVM `.class` files packaged with `kotlin-stdlib`.
                """,
                definitions = listOf(
                    "kotlinc" to "The official Kotlin command-line compiler that transforms `.kt` files into `.class`/`.jar` artifacts.",
                    "kotlin-stdlib" to "The lightweight Kotlin standard library bundled with Kotlin applications providing collections, `println`, and core extensions.",
                    "Null Safety" to "Type-system rules preventing null dereference errors unless explicitly handled.",
                ),
                syntax = """
                    // Top-level function in Kotlin (no enclosing class required)
                    fun greetLearner(name: String): String = "Welcome, ${'$'}name"
                """,
                syntaxSymbols = listOf(
                    "fun" to "Keyword used to declare a Kotlin function.",
                    "=" to "Single-expression function body separator when a function returns one expression.",
                    "${'$'}name" to "String template interpolating the value of `name` directly into the text.",
                ),
                codeTitle = "Kotlin Compiler & Null-Safe Comparison",
                filePath = "src/main/kotlin/level01/KotlinVsJava.kt",
                projectSetupNotes = "Compile with `kotlinc KotlinVsJava.kt -include-runtime -d app.jar` or run directly in Android Studio / IntelliJ.",
                sourceCode = """
                    fun formatCourseBadge(title: String, levelCount: Int): String {
                        return "${'$'}title (${'$'}levelCount levels)"
                    }

                    fun main() {
                        val courseTitle: String = "Kotlin Mastery"
                        val optionalTag: String? = null
                        val tagLength = optionalTag?.length ?: 0

                        println(formatCourseBadge(courseTitle, 46))
                        println("Safe optional tag length: ${'$'}tagLength")
                    }
                """,
                lineByLine = listOf(
                    "Line 1–3 define a top-level function returning a formatted string without needing a class wrapper.",
                    "Line 6 declares a non-nullable String; the compiler guarantees it cannot hold null.",
                    "Line 7 declares a nullable String? explicitly permitted to hold null.",
                    "Line 8 uses safe-call (?.) and Elvis (?:) to compute 0 safely when optionalTag is null.",
                    "Lines 10–11 print both formatted results to standard output.",
                ),
                expectedOutput = """
                    Kotlin Mastery (46 levels)
                    Safe optional tag length: 0
                """,
                androidExample = null,
                realWorldUseCase = "Incremental Android migration: teams keep legacy Java repositories while writing all new Jetpack Compose screens and ViewModels in Kotlin inside the same Gradle module.",
                commonMistakes = listOf(
                    "Trying to assign null to a non-nullable `String` variable (use `String?` only when absence is valid).",
                    "Forgetting `-include-runtime` when packaging a standalone CLI `.jar` with `kotlinc`.",
                ),
                debuggingGuide = listOf(
                    "Compiler error 'Null can not be a value of a non-null type' means add `?` to the type or provide a non-null default.",
                    "If `java -jar app.jar` throws `NoClassDefFoundError: kotlin/jvm/internal/Intrinsics`, include `kotlin-stdlib` on the runtime classpath.",
                ),
                exerciseTitle = "Top-Level Helper Function",
                exercisePrompt = "Write a top-level function `describeVersion(version: String): String` and call it from `main()`.",
                exerciseStarterCode = """
                    fun describeVersion(version: String): String {
                        return "TODO"
                    }

                    fun main() {
                        println(describeVersion("2.0"))
                    }
                """,
                exerciseHint = "Return a string template like \"Running Kotlin ${'$'}version\".",
                exerciseSolution = """
                    fun describeVersion(version: String): String = "Running Kotlin ${'$'}version"

                    fun main() {
                        println(describeVersion("2.0"))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin compiles to JVM bytecode via `kotlinc`, enabling seamless Java interop.",
                    "Null safety, type inference, and top-level functions eliminate common Java boilerplate.",
                ),
                references = listOf(
                    "Next Module: Development Environment & Project Setup",
                ),
                topics = listOf(
                    "Kotlin vs Java" to "Nullability, type inference, top-level functions, and boilerplate reduction.",
                    "Kotlin Compiler & Kotlin/JVM" to "How `.kt` source becomes `.class` bytecode with `kotlin-stdlib`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What happens when you assign `null` to `val title: String`?",
                        codeSnippet = "val title: String = null",
                        options = listOf(
                            "It compiles and throws NullPointerException at runtime",
                            "It causes a compile-time error",
                            "Kotlin converts null to an empty string",
                            "It prints warning only",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Non-nullable `String` cannot hold `null`; the Kotlin compiler rejects this at compile time.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What bytecode target does Kotlin/JVM emit?",
                        options = listOf("Native x86 assembly", "JavaScript AST", "Standard JVM .class bytecode", "Swift SIL"),
                        correctIndices = setOf(2),
                        explanation = "Kotlin/JVM emits standard JVM `.class` files compatible with Java Virtual Machines.",
                    ),
                ),
                previousLessonId = "kt-lesson-001",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 1,
            title = "Introduction to Kotlin",
            description = "What Kotlin is, its history at JetBrains, design goals, Java comparison, and the Kotlin/JVM compilation model.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l1, l2),
        )
    }

    private fun module02(): CourseModule {
        val modId = "kt-level-01-module-02"
        val l3 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-003",
                moduleId = modId,
                orderIndex = 1,
                title = "Kotlin IDEs, Playground & CodeAssist Workflow",
                shortDescription = "Survey IntelliJ IDEA, Android Studio, Kotlin Playground, and on-device CodeAssist workflows.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Choose the right Kotlin environment for desktop JVM, Android, or quick browser practice.",
                    "Understand the role of Gradle in compiling and managing Kotlin projects.",
                ),
                introduction = "Before writing production code, engineers choose tools that give fast feedback, reliable refactoring, and clean dependency management.",
                theory = """
                    Kotlin developers commonly use four environments:
                    • IntelliJ IDEA: JetBrains' flagship IDE for pure Kotlin/JVM, backend Ktor, and Multiplatform libraries.
                    • Android Studio: Built on IntelliJ IDEA, adding Android SDK managers, Jetpack Compose Previews, Layout Inspector, and APK/AAB build tooling.
                    • Kotlin Playground (play.kotlinlang.org): Zero-setup browser sandbox ideal for testing small snippets and language syntax.
                    • CodeAssist on Android: Mobile-native development workflow using Gradle Kotlin DSL to build real Android apps directly from mobile or cloud environments.

                    Behind IntelliJ, Android Studio, and CodeAssist sits Gradle (`build.gradle.kts`), which downloads libraries, invokes `kotlinc`, runs unit tests, and packages outputs.
                """,
                definitions = listOf(
                    "IDE (Integrated Development Environment)" to "Software combining a code editor, compiler integration, debugger, and build tools.",
                    "Gradle Kotlin DSL" to "Build configuration written in typed Kotlin (`build.gradle.kts`) instead of Groovy.",
                ),
                syntax = """
                    // Example build.gradle.kts plugin declaration
                    plugins {
                        kotlin("jvm") version "2.0.0"
                    }
                """,
                syntaxSymbols = listOf(
                    "plugins { ... }" to "Gradle block enabling language or Android build capabilities.",
                    "build.gradle.kts" to "`.kts` stands for Kotlin Script used for type-safe build scripts.",
                ),
                codeTitle = "Environment Verification Program",
                filePath = "src/main/kotlin/level01/EnvironmentCheck.kt",
                projectSetupNotes = "Run inside IntelliJ IDEA, Kotlin Playground, or an Android JVM unit test.",
                sourceCode = """
                    fun main() {
                        val tool = "CodeMaster Kotlin Environment"
                        val jdkVersion = System.getProperty("java.version") ?: "Unknown"
                        println("Active Tool: ${'$'}tool")
                        println("JVM Runtime: ${'$'}jdkVersion")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 stores a descriptive environment label.",
                    "Line 3 queries the active JVM version from system properties safely.",
                    "Lines 4–5 print the environment details to verify execution works.",
                ),
                expectedOutput = """
                    Active Tool: CodeMaster Kotlin Environment
                    JVM Runtime: 17.0.x
                """,
                androidExample = "In Android Studio, `app/build.gradle.kts` configures `compileSdk`, `minSdk`, Compose compiler plugins, and Material 3 dependencies.",
                realWorldUseCase = "Every professional engineering team standardizes Gradle scripts so builds produce identical results on developer laptops and CI servers.",
                commonMistakes = listOf(
                    "Creating Kotlin files outside `src/main/kotlin` or `src/main/java` so the compiler skips them.",
                    "Editing build files without syncing Gradle afterward.",
                ),
                debuggingGuide = listOf(
                    "If the green Run gutter icon is missing next to `main()`, check that the file is inside a marked source root.",
                ),
                exerciseTitle = "Print Your Learning Setup",
                exercisePrompt = "Create variables for `ideName` and `goal` and print a formatted message.",
                exerciseStarterCode = """
                    fun main() {
                        val ideName = "Android Studio"
                        // Declare goal and print both
                    }
                """,
                exerciseHint = "Use `println(\"Using ${'$'}ideName to learn ${'$'}goal\")`.",
                exerciseSolution = """
                    fun main() {
                        val ideName = "Android Studio"
                        val goal = "Kotlin Engineering"
                        println("Using ${'$'}ideName to learn ${'$'}goal")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Use Kotlin Playground for quick experiments, IntelliJ IDEA for JVM/backend, and Android Studio / CodeAssist for Android apps.",
                    "Gradle (`build.gradle.kts`) orchestrates dependencies, compilation, and testing.",
                ),
                references = listOf("Next Lesson: Understanding Kotlin Project Structure"),
                topics = listOf(
                    "IDE & Playground Overview" to "IntelliJ IDEA, Android Studio, Kotlin Playground, and CodeAssist.",
                    "Gradle Toolchain" to "Role of `build.gradle.kts` in Kotlin builds.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which build tool orchestrates Kotlin compilation and dependencies in Android Studio and CodeAssist?",
                        options = listOf("Webpack", "Gradle", "CMake only", "CocoaPods"),
                        correctIndices = setOf(1),
                        explanation = "Gradle (configured with `build.gradle.kts`) is the standard build system for Kotlin and Android.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `.kts` files are written using Kotlin syntax.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. `.kts` stands for Kotlin Script.",
                    ),
                ),
                nextLessonId = "kt-lesson-004",
            )
        )

        val l4 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-004",
                moduleId = modId,
                orderIndex = 2,
                title = "Kotlin Project Structure & Creating Your First Project",
                shortDescription = "Navigate source roots, packages, Gradle files, and run your first structured Kotlin program.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Identify `settings.gradle.kts`, `build.gradle.kts`, and `src/main/kotlin` directories.",
                    "Organize files cleanly using `package` declarations.",
                ),
                introduction = "A clean project layout prevents spaghetti code as applications grow from 1 file to 500 files.",
                theory = """
                    A standard Kotlin or Android project follows strict conventions:
                    • `settings.gradle.kts`: Declares the root project name and included modules (e.g., `:app`).
                    • `build.gradle.kts`: Configures plugins, Kotlin version, SDK targets, and dependencies.
                    • `src/main/kotlin/` (or `src/main/java/` in Android templates): Holds production source code organized by reverse-domain packages like `com.example.academy`.
                    • `src/test/kotlin/`: Holds automated unit tests verifying behavior on the JVM.

                    Packages group related classes and functions and avoid name collisions across libraries.
                """,
                definitions = listOf(
                    "Package" to "A namespace declared at the top of a `.kt` file (e.g. `package com.example.basics`).",
                    "Source Set" to "A named folder group (`main`, `test`) compiled for a specific purpose.",
                ),
                syntax = """
                    package com.example.academy

                    fun main() {
                        println("Organized inside a package!")
                    }
                """,
                syntaxSymbols = listOf(
                    "package" to "Optional first non-comment line placing declarations into a namespace.",
                ),
                codeTitle = "Packaged Kotlin Entry File",
                filePath = "app/src/main/java/com/example/academy/FirstProjectDemo.kt",
                projectSetupNotes = "Place inside your `com.example.academy` source folder matching the package declaration.",
                sourceCode = """
                    package com.example.academy

                    fun buildWelcomeMessage(student: String): String {
                        return "Project ready! Welcome to CodeMaster Academy, ${'$'}student."
                    }

                    fun main() {
                        println(buildWelcomeMessage("Learner"))
                    }
                """,
                lineByLine = listOf(
                    "Line 1 assigns the file to the `com.example.academy` package.",
                    "Lines 3–5 define a reusable welcome message builder function.",
                    "Lines 7–9 invoke the builder inside `main()` and print the output.",
                ),
                expectedOutput = """
                    Project ready! Welcome to CodeMaster Academy, Learner.
                """,
                androidExample = "In Android projects, `app/src/main/java/com/example/MainActivity.kt` lives inside the `com.example` package declared in `app/build.gradle.kts` (`namespace`).",
                realWorldUseCase = "Modular apps separate `domain`, `data`, and `ui` into clear packages so teams can work in parallel without merge conflicts.",
                commonMistakes = listOf(
                    "Leaving duplicate `fun main()` functions inside the same file.",
                    "Mismatched package names making imports confusing across folders.",
                ),
                debuggingGuide = listOf(
                    "Check that `package` is always the very first statement at the top of the file (before `import`).",
                ),
                exerciseTitle = "Create a Packaged Greeter",
                exercisePrompt = "Declare package `com.example.practice` and print two lines describing your project.",
                exerciseStarterCode = """
                    // Add package declaration
                    fun main() {
                        // Print two project lines
                    }
                """,
                exerciseHint = "Put `package com.example.practice` on line 1 above `fun main()`.",
                exerciseSolution = """
                    package com.example.practice

                    fun main() {
                        println("Module: Practice")
                        println("Status: Ready")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Gradle scripts live at the root/module level; source files live under `src/main/...` and tests under `src/test/...`.",
                    "Packages organize code logically and prevent naming clashes.",
                ),
                references = listOf("Next Module: First Kotlin Program"),
                topics = listOf(
                    "Project Structure" to "Understanding Gradle scripts, `main`, and `test` source sets.",
                    "Packages & Running Programs" to "Using `package` namespaces cleanly.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Where do automated JVM unit tests belong in a standard Kotlin/Android project?",
                        options = listOf("src/main/res/", "src/test/java/ or src/test/kotlin/", "gradle/wrapper/", "build/outputs/"),
                        correctIndices = setOf(1),
                        explanation = "Unit tests live under `src/test/` so they run fast on the JVM without bundling into the release APK.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "What is wrong with this file header?",
                        codeSnippet = """
                            import kotlin.math.PI
                            package com.example.math
                        """,
                        options = listOf(
                            "Nothing is wrong",
                            "`package` must appear before `import` statements",
                            "`PI` cannot be imported",
                            "Semicolons are required after imports",
                        ),
                        correctIndices = setOf(1),
                        explanation = "In Kotlin, the `package` declaration must precede all `import` statements.",
                    ),
                ),
                previousLessonId = "kt-lesson-003",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 2,
            title = "Development Environment",
            description = "Understanding Kotlin IDEs, Playground, CodeAssist workflow, Gradle structure, and creating your first project.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l3, l4),
        )
    }

    private fun module03(): CourseModule {
        val modId = "kt-level-01-module-03"
        val l5 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-005",
                moduleId = modId,
                orderIndex = 1,
                title = "The main() Function, println() & print()",
                shortDescription = "Write executable Kotlin programs using main(), println(), and print().",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Explain why `fun main()` is the starting point of a Kotlin program.",
                    "Distinguish between `println()` (with newline) and `print()` (inline).",
                ),
                introduction = "Every executable Kotlin application needs a well-defined entry point where the runtime begins running your instructions sequentially from top to bottom.",
                theory = """
                    In Kotlin 1.3+, `fun main()` can be written with zero parameters when command-line arguments are not needed, or `fun main(args: Array<String>)` when reading CLI arguments.

                    Output functions:
                    • `println(message)` prints `message` to standard output and moves the cursor to a new line.
                    • `print(message)` prints `message` without adding a trailing newline, so subsequent output stays on the same line.
                    • Calling `println()` with no arguments prints a blank line.
                """,
                definitions = listOf(
                    "Entry Point" to "The `main()` function invoked first by the JVM when launching a Kotlin program.",
                    "Standard Output" to "The console stream where `print` and `println` write text.",
                ),
                syntax = """
                    fun main() {
                        print("Inline ")
                        println("Output")
                    }
                """,
                syntaxSymbols = listOf(
                    "()" to "Parameter list (empty for parameterless `main`) or function call arguments.",
                    "{ }" to "Curly braces enclosing the function body block.",
                ),
                codeTitle = "println vs print Execution Order",
                filePath = "src/main/kotlin/level01/FirstProgram.kt",
                projectSetupNotes = "Standalone Kotlin file.",
                sourceCode = """
                    fun main() {
                        print("Code")
                        print("Master ")
                        println("Academy")
                        println()
                        println("Step 1: Program starts at main()")
                        println("Step 2: Statements run top to bottom")
                    }
                """,
                lineByLine = listOf(
                    "Line 1 opens the `main()` entry point.",
                    "Lines 2–3 print \"Code\" and \"Master \" on the same line without newlines.",
                    "Line 4 prints \"Academy\" and moves to the next line.",
                    "Line 5 prints an empty separator line.",
                    "Lines 6–7 print two sequential step messages on separate lines.",
                ),
                expectedOutput = """
                    CodeMaster Academy

                    Step 1: Program starts at main()
                    Step 2: Statements run top to bottom
                """,
                androidExample = null,
                realWorldUseCase = "Logging structured CLI banners, progress steps, and build diagnostics in command-line developer tools.",
                commonMistakes = listOf(
                    "Misspelling `main` (e.g., `Main()`): Kotlin is case-sensitive, so the runtime will not detect `Main()` as the entry point.",
                    "Writing `println` calls outside any function at the top level of a `.kt` file.",
                ),
                debuggingGuide = listOf(
                    "If output appears mashed onto one line, replace `print(...)` with `println(...)`.",
                ),
                exerciseTitle = "Format a Two-Line Banner",
                exercisePrompt = "Use two `print()` calls and one `println()` call to output `Kotlin [Ready]` on line 1 and `Level 1` on line 2.",
                exerciseStarterCode = """
                    fun main() {
                        // Write print and println calls
                    }
                """,
                exerciseHint = "print(\"Kotlin \"); println(\"[Ready]\"); println(\"Level 1\")",
                exerciseSolution = """
                    fun main() {
                        print("Kotlin ")
                        println("[Ready]")
                        println("Level 1")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "`fun main()` is the execution entry point.",
                    "`println()` appends a newline; `print()` keeps the cursor on the current line.",
                ),
                references = listOf("Next Lesson: Comments, Statements & Expressions"),
                topics = listOf(
                    "main() & Entry Point" to "How Kotlin programs begin executing.",
                    "println() & print()" to "Controlling line breaks in console output.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What is the exact output of this code?",
                        codeSnippet = """
                            fun main() {
                                print("A")
                                print("B")
                                println("C")
                                print("D")
                            }
                        """,
                        options = listOf("A\nB\nC\nD", "ABC\nD", "AB\nCD", "ABCD"),
                        correctIndices = setOf(1),
                        explanation = "`print(\"A\")` and `print(\"B\")` stay on line 1, `println(\"C\")` finishes line 1 with a newline, and `print(\"D\")` appears on line 2.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `fun Main()` is treated identically to `fun main()` as a Kotlin entry point.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Kotlin is case-sensitive; the entry point must be lowercase `main`.",
                    ),
                ),
                nextLessonId = "kt-lesson-006",
            )
        )

        val l6 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-006",
                moduleId = modId,
                orderIndex = 2,
                title = "Comments, Statements & Expressions Preview",
                shortDescription = "Document code with single-line, multi-line, and KDoc comments and distinguish statements from expressions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 8,
                objectives = listOf(
                    "Write single-line (`//`), block (`/* */`), and KDoc (`/** */`) comments.",
                    "Recognize how expressions produce a value while statements perform an action.",
                ),
                introduction = "Readable code explains *why* an engineering decision was made. Comments allow you to annotate intent without changing compiled bytecode.",
                theory = """
                    Kotlin supports three comment styles:
                    1. Single-line comment: `// Everything after // on this line is ignored`
                    2. Multi-line block comment: `/* Spans multiple lines — and in Kotlin, block comments can even be nested! */`
                    3. KDoc documentation comment: `/** Documents functions, classes, and parameters for IDE tooltips. */`

                    Statements vs Expressions (Preview):
                    • A statement carries out an action (such as `println("Hi")` or assigning `x = 5`) and does not return a value you store in a variable.
                    • An expression evaluates to a value (such as `10 + 5` evaluating to `15`). In Kotlin, even `if` and `when` can act as expressions!
                """,
                definitions = listOf(
                    "KDoc" to "Kotlin's documentation comment format starting with `/**` and supporting tags like `@param` and `@return`.",
                    "Expression" to "A code construct that evaluates to a result value.",
                ),
                syntax = """
                    /** Calculates double of [value]. */
                    fun doubleOf(value: Int): Int = value * 2
                """,
                syntaxSymbols = listOf(
                    "/** ... */" to "KDoc documentation block.",
                    "/* ... */" to "Multi-line (nestable) comment block.",
                ),
                codeTitle = "Comments and Expressions Demo",
                filePath = "src/main/kotlin/level01/CommentsAndExpressions.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    /**
                     * Demonstrates comments and basic expressions.
                     */
                    fun main() {
                        // Expression: 7 + 3 evaluates to 10
                        val sum = 7 + 3

                        /*
                         * Block comment:
                         * /* Nested block comments are legal in Kotlin! */
                         */
                        println("Sum expression result: ${'$'}sum") // Statement: prints output
                    }
                """,
                lineByLine = listOf(
                    "Lines 1–3 attach a KDoc comment above `main()`.",
                    "Line 6 evaluates the arithmetic expression `7 + 3` and stores `10` in `sum`.",
                    "Lines 8–11 demonstrate a nested multi-line block comment.",
                    "Line 12 executes a `println` statement followed by an inline comment.",
                ),
                expectedOutput = """
                    Sum expression result: 10
                """,
                androidExample = null,
                realWorldUseCase = "Public SDK APIs and shared repository interfaces use KDoc comments so teammates immediately see contract documentation inside Android Studio tooltips.",
                commonMistakes = listOf(
                    "Leaving `/*` unclosed, which comments out the rest of the file and causes confusing syntax errors.",
                    "Writing noisy comments that merely repeat obvious code (`// add 1 to i`) instead of explaining intent.",
                ),
                debuggingGuide = listOf(
                    "Temporarily comment out a failing block with `/* ... */` to isolate which line triggers a compile error.",
                ),
                exerciseTitle = "Add KDoc and Inline Comments",
                exercisePrompt = "Document a function `square(n: Int): Int` with a KDoc comment and print `square(6)`.",
                exerciseStarterCode = """
                    fun square(n: Int): Int = n * n

                    fun main() {
                        println(square(6))
                    }
                """,
                exerciseHint = "Add `/** Returns the square of [n]. */` directly above `fun square`.",
                exerciseSolution = """
                    /** Returns the square of [n]. */
                    fun square(n: Int): Int = n * n

                    fun main() {
                        // Print 36
                        println(square(6))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin supports `//`, nestable `/* */`, and `/** */` KDoc comments.",
                    "Expressions evaluate to values; statements execute actions.",
                ),
                references = listOf("Next Module: Kotlin Syntax Fundamentals"),
                topics = listOf(
                    "Comments & KDoc" to "Single-line, nestable multi-line, and documentation comments.",
                    "Statements vs Expressions" to "Actions vs value-producing constructs.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Unlike Java, Kotlin allows nesting `/* ... */` block comments inside each other.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Kotlin explicitly supports nested multi-line block comments.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which comment delimiter is used for KDoc documentation?",
                        options = listOf("//", "/*", "/**", "#"),
                        correctIndices = setOf(2),
                        explanation = "`/** ... */` denotes a KDoc documentation comment.",
                    ),
                ),
                previousLessonId = "kt-lesson-005",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 3,
            title = "First Kotlin Program",
            description = "Writing and running your first Kotlin executable with main(), println(), print(), comments, and expressions.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l5, l6),
        )
    }

    private fun module04(): CourseModule {
        val modId = "kt-level-01-module-04"
        val l7 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-007",
                moduleId = modId,
                orderIndex = 1,
                title = "Identifiers, Keywords & Naming Conventions",
                shortDescription = "Master valid Kotlin identifiers, hard/soft keywords, and official camelCase & PascalCase conventions.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 9,
                objectives = listOf(
                    "Construct valid Kotlin identifiers and avoid reserved hard keywords.",
                    "Apply standard Kotlin naming conventions for packages, classes, functions, variables, and constants.",
                ),
                introduction = "Consistent naming makes unfamiliar codebases readable in seconds. Kotlin follows clear, community-wide naming rules enforced by style guides.",
                theory = """
                    Identifiers name your variables, functions, classes, and packages.
                    Rules for identifiers:
                    • Must start with a letter or underscore (`_`), followed by letters, digits, or underscores.
                    • Cannot contain spaces or start with a digit (e.g., `2ndPlace` is invalid).
                    • Cannot match hard keywords like `val`, `var`, `fun`, `class`, `if`, `when`, `return`, `object`.

                    Official Kotlin Naming Conventions:
                    • Packages: all lowercase, no underscores (`com.codemaster.academy`).
                    • Classes & Interfaces: `PascalCase` (`CourseModule`, `QuizEvaluator`).
                    • Functions & Variables: `camelCase` (`lessonTitle`, `calculateScore()`).
                    • Compile-time Constants (`const val`): `UPPER_SNAKE_CASE` (`MAX_LEVELS`).
                """,
                definitions = listOf(
                    "Hard Keyword" to "A word reserved exclusively by Kotlin syntax (`fun`, `val`, `when`, `return`) that cannot be used as a normal identifier.",
                    "camelCase" to "Capitalizing every word after the first (`studentScore`).",
                    "PascalCase" to "Capitalizing the first letter of every word (`StudentProfile`).",
                ),
                syntax = """
                    const val MAX_RETRY_COUNT = 3
                    val activeLessonTitle = "Kotlin Syntax"
                """,
                syntaxSymbols = listOf(
                    "camelCase" to "Used for variables, properties, and function names.",
                    "UPPER_SNAKE_CASE" to "Used for `const val` compile-time constants.",
                ),
                codeTitle = "Clean Naming Conventions",
                filePath = "src/main/kotlin/level01/NamingConventions.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    const val ACADEMY_NAME = "CodeMaster Academy"

                    class LessonInfo(val lessonTitle: String, val durationMinutes: Int)

                    fun formatDuration(minutes: Int): String = "${'$'}minutes min"

                    fun main() {
                        val currentLesson = LessonInfo("Identifiers & Naming", 9)
                        println("${'$'}ACADEMY_NAME: ${'$'}{currentLesson.lessonTitle} (${'$'}{formatDuration(currentLesson.durationMinutes)})")
                    }
                """,
                lineByLine = listOf(
                    "Line 1 declares a top-level constant using UPPER_SNAKE_CASE.",
                    "Line 3 declares a class in PascalCase with camelCase properties.",
                    "Line 5 declares a camelCase helper function.",
                    "Lines 7–10 instantiate LessonInfo and print the formatted output.",
                ),
                expectedOutput = """
                    CodeMaster Academy: Identifiers & Naming (9 min)
                """,
                androidExample = null,
                realWorldUseCase = "Kotlin lint tools (`ktlint`, Detekt) automatically flag improper casing in CI pull requests to keep large multi-developer repositories uniform.",
                commonMistakes = listOf(
                    "Starting variable names with numbers (`val 1stUser = \"Ali\"`).",
                    "Using single-letter names like `a`, `b`, `x` for business concepts instead of descriptive names.",
                ),
                debuggingGuide = listOf(
                    "If you ever need to call a Java method named `in` or `is` (which are Kotlin keywords), wrap the identifier in backticks: ``object.`in` ``.",
                ),
                exerciseTitle = "Fix Invalid Identifiers",
                exercisePrompt = "Fix the identifier names in the starter code to follow Kotlin rules and conventions.",
                exerciseStarterCode = """
                    fun main() {
                        // Fix: val 1st_score = 95
                        // Fix: val User_Name = "Sara"
                    }
                """,
                exerciseHint = "Use `firstScore` and `userName` in camelCase.",
                exerciseSolution = """
                    fun main() {
                        val firstScore = 95
                        val userName = "Sara"
                        println("${'$'}userName scored ${'$'}firstScore")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Identifiers begin with a letter or underscore and cannot match hard keywords.",
                    "Use `PascalCase` for classes, `camelCase` for functions/variables, and `UPPER_SNAKE_CASE` for constants.",
                ),
                references = listOf("Next Lesson: Whitespace, Semicolons & Formatting"),
                topics = listOf(
                    "Identifiers & Keywords" to "Valid naming rules and Kotlin hard keywords.",
                    "Naming Conventions" to "Standard casing for packages, classes, functions, and constants.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which variable identifier is VALID and follows Kotlin conventions?",
                        options = listOf("val 2ndLevel = 2", "val class = \"Kotlin\"", "val lessonNumber = 2", "val Lesson_Title = \"Intro\""),
                        correctIndices = setOf(2),
                        explanation = "`lessonNumber` starts with a letter, uses no keywords, and follows camelCase.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which casing style is recommended for Kotlin class names?",
                        options = listOf("snake_case", "PascalCase", "UPPER_SNAKE_CASE", "kebab-case"),
                        correctIndices = setOf(1),
                        explanation = "Classes and interfaces use `PascalCase` (e.g., `CourseModule`).",
                    ),
                ),
                nextLessonId = "kt-lesson-008",
            )
        )

        val l8 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-008",
                moduleId = modId,
                orderIndex = 2,
                title = "Whitespace, Semicolons, Case Sensitivity & Formatting",
                shortDescription = "Understand optional semicolons, indentation standards, case sensitivity, and Kotlin code style.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 7,
                objectives = listOf(
                    "Explain when semicolons are omitted vs required in Kotlin.",
                    "Recognize Kotlin's strict case sensitivity and 4-space indentation convention.",
                ),
                introduction = "Clean formatting removes visual noise so bugs stand out immediately. Kotlin eliminates mandatory semicolons while keeping strict rules about case sensitivity.",
                theory = """
                    • Optional Semicolons: Unlike Java or C++, Kotlin infers statement boundaries at line breaks. Semicolons are omitted at the end of lines and only needed if you place two statements on the same line (which is discouraged).
                    • Case Sensitivity: `userScore` and `userscore` are completely different identifiers. `String` (type) and `string` (not a built-in type) differ.
                    • Whitespace & Indentation: Extra blank lines and spaces inside expressions do not change meaning. Kotlin style uses 4 spaces per indentation level and opening braces `{` at the end of the header line.
                """,
                definitions = listOf(
                    "Case Sensitivity" to "Uppercase and lowercase letters are treated as distinct symbols by the compiler.",
                ),
                syntax = """
                    fun printStatus(active: Boolean) {
                        if (active) {
                            println("Active")
                        }
                    }
                """,
                syntaxSymbols = listOf(
                    "4 spaces" to "Standard indentation depth inside `{ ... }` blocks.",
                    ";" to "Optional statement separator—only required when putting multiple statements on one line.",
                ),
                codeTitle = "Idiomatic Formatting & Case Sensitivity",
                filePath = "src/main/kotlin/level01/FormattingDemo.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val levelName = "Kotlin Fundamentals"
                        val levelnumber = 1 // Distinct from levelNumber if declared
                        val levelNumber = 1

                        println("Level ${'$'}levelNumber: ${'$'}levelName")
                        println("Distinct lowercase identifier value: ${'$'}levelnumber")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 declares a camelCase string without a trailing semicolon.",
                    "Lines 3–4 show that `levelnumber` and `levelNumber` are treated as two distinct variables.",
                    "Lines 6–7 print both values cleanly.",
                ),
                expectedOutput = """
                    Level 1: Kotlin Fundamentals
                    Distinct lowercase identifier value: 1
                """,
                androidExample = null,
                realWorldUseCase = "Android Studio's Reformat Code shortcut (`Ctrl+Alt+L` / `Cmd+Option+L`) applies the official Kotlin style guide automatically.",
                commonMistakes = listOf(
                    "Writing `string` instead of `String` or `int` instead of `Int`—all Kotlin types start with an uppercase letter.",
                    "Adding Java-style semicolons at the end of every Kotlin line.",
                ),
                debuggingGuide = listOf(
                    "If the compiler says 'Unresolved reference: string', capitalize it to `String`.",
                ),
                exerciseTitle = "Reformat Compressed Code",
                exercisePrompt = "Rewrite the cramped single-line snippet into clean 4-space indented Kotlin without unnecessary semicolons.",
                exerciseStarterCode = """
                    fun main(){val a=10;val b=20;println(a+b);}
                """,
                exerciseHint = "Put each `val` and `println` on its own indented line and remove `;`.",
                exerciseSolution = """
                    fun main() {
                        val a = 10
                        val b = 20
                        println(a + b)
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Semicolons are optional at line endings in Kotlin.",
                    "Kotlin is strictly case-sensitive (`Int`, `String`, `Boolean`).",
                    "Use 4-space indentation for clean, idiomatic code.",
                ),
                references = listOf("Next Module: Variables (val, var & const val)"),
                topics = listOf(
                    "Semicolons & Whitespace" to "Why Kotlin omits line-ending semicolons.",
                    "Case Sensitivity & Formatting" to "Capitalized type names and 4-space indentation.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Every Kotlin statement must end with a semicolon `;` to compile.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(1),
                        explanation = "False. Kotlin treats newlines as statement terminators, so trailing semicolons are unnecessary.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Which line will fail to compile?",
                        codeSnippet = """
                            val score: int = 100
                            val grade: String = "A"
                        """,
                        options = listOf(
                            "Line 1 because `int` must be capitalized as `Int`",
                            "Line 2 because `String` needs single quotes",
                            "Both lines lack semicolons",
                            "Neither line has an error",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Kotlin is case-sensitive and uses capitalized `Int`, not Java's lowercase `int`.",
                    ),
                ),
                previousLessonId = "kt-lesson-007",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 4,
            title = "Kotlin Syntax Fundamentals",
            description = "Identifiers, hard keywords, naming conventions, optional semicolons, case sensitivity, and formatting rules.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l7, l8),
        )
    }

    private fun module05(): CourseModule {
        val modId = "kt-level-01-module-05"
        val l9 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-009",
                moduleId = modId,
                orderIndex = 1,
                title = "Variables: val vs var, Initialization & Reassignment",
                shortDescription = "Declare read-only references with val and mutable variables with var safely.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Choose `val` for read-only variables and `var` only when reassignment is required.",
                    "Initialize variables before reading them.",
                ),
                introduction = "Programs store and transform data in variables. Kotlin encourages immutability by making read-only references (`val`) effortless.",
                theory = """
                    Kotlin provides two variable keywords:
                    • `val` (value — read-only): Assigned once and cannot be reassigned afterward. Always prefer `val` by default because immutable references prevent accidental bugs.
                    • `var` (variable — mutable): Can be reassigned to new values of the same compatible type as many times as needed.

                    Kotlin requires every local variable to be initialized before it is read. You may separate declaration and initialization if you specify the type explicitly and guarantee initialization before first use.
                """,
                definitions = listOf(
                    "val" to "Read-only local variable or property reference that cannot be reassigned after initialization.",
                    "var" to "Mutable variable whose stored value can be reassigned.",
                    "Initialization" to "Assigning a variable's initial value before reading it.",
                ),
                syntax = """
                    val appName = "CodeMaster"
                    var completedLessons = 0
                    completedLessons = 1
                """,
                syntaxSymbols = listOf(
                    "val" to "Read-only binding (cannot be reassigned).",
                    "var" to "Mutable binding (can be reassigned).",
                    "=" to "Assignment operator storing the right-hand value into the left-hand variable.",
                ),
                codeTitle = "val vs var in Action",
                filePath = "src/main/kotlin/level01/VariablesDemo.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    fun main() {
                        val courseTitle = "Complete Kotlin"
                        var currentLesson = 1

                        println("Starting ${'$'}courseTitle at lesson ${'$'}currentLesson")

                        currentLesson = 2
                        println("Moved to lesson ${'$'}currentLesson")

                        val passingScore: Int
                        passingScore = 70
                        println("Passing threshold: ${'$'}passingScore%")
                    }
                """,
                lineByLine = listOf(
                    "Line 2 declares `courseTitle` with `val` because the course title does not change.",
                    "Line 3 declares `currentLesson` with `var` because progress advances.",
                    "Line 7 reassigns `currentLesson` to `2`.",
                    "Lines 10–11 demonstrate deferred initialization of a `val` with explicit `: Int` type.",
                ),
                expectedOutput = """
                    Starting Complete Kotlin at lesson 1
                    Moved to lesson 2
                    Passing threshold: 70%
                """,
                androidExample = null,
                realWorldUseCase = "In Jetpack Compose and ViewModel state, immutable `val` data classes reduce race conditions and unexpected UI state mutations.",
                commonMistakes = listOf(
                    "Attempting to reassign a `val` (`Val cannot be reassigned`).",
                    "Reading a variable before initializing it (`Variable 'x' must be initialized`).",
                ),
                debuggingGuide = listOf(
                    "If the compiler warns 'Variable is never modified, so it can be declared using val', switch `var` to `val`.",
                ),
                exerciseTitle = "Track Study Streak",
                exercisePrompt = "Declare a `val` for `studentName` and a `var` for `streakDays` starting at 1, then increment it to 2 and print both.",
                exerciseStarterCode = """
                    fun main() {
                        // Declare studentName and streakDays
                    }
                """,
                exerciseHint = "Use `val studentName = ...` and `var streakDays = 1; streakDays = 2`.",
                exerciseSolution = """
                    fun main() {
                        val studentName = "Aarav"
                        var streakDays = 1
                        streakDays = 2
                        println("${'$'}studentName streak: ${'$'}streakDays days")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Default to `val` for safety and clarity; use `var` only when state must be reassigned.",
                    "Variables must be initialized before they are read.",
                ),
                references = listOf("Next Lesson: Type Inference, Explicit Types & const val"),
                topics = listOf(
                    "val vs var" to "Immutable vs mutable variable bindings.",
                    "Initialization & Reassignment" to "Rules for assigning and updating variables.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why does this snippet fail to compile?",
                        codeSnippet = """
                            val points = 10
                            points = 20
                        """,
                        options = listOf(
                            "10 and 20 must be Strings",
                            "A `val` cannot be reassigned after initialization",
                            "Missing `var` on line 2",
                            "Nothing is wrong",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`points` was declared with `val` (read-only). Changing it to `var points = 10` permits reassignment.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In Kotlin, you should prefer `val` over `var` whenever a variable does not need reassignment.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True. Preferring `val` makes state flow predictable and prevents accidental mutations.",
                    ),
                ),
                nextLessonId = "kt-lesson-010",
            )
        )

        val l10 = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-010",
                moduleId = modId,
                orderIndex = 2,
                title = "Type Inference, Explicit Types & const val",
                shortDescription = "Understand how Kotlin infers types automatically, when to write explicit types, and how const val works.",
                difficulty = DifficultyTier.BEGINNER,
                estimatedMinutes = 10,
                objectives = listOf(
                    "Explain how Kotlin's compiler infers types at declaration time.",
                    "Distinguish runtime `val` from compile-time `const val`.",
                ),
                introduction = "Kotlin gives you the safety of strict static typing without forcing you to repeat obvious type names on every line.",
                theory = """
                    Type Inference:
                    When you write `val level = 1`, the compiler automatically infers `Int`. Once inferred, `level` stays `Int` forever—you cannot later assign `"One"` to `var level = 1`.

                    Explicit Types:
                    Write `: TypeName` when:
                    1. You declare a variable before initializing it (`val count: Int`).
                    2. You want a wider or narrower numeric type than the default (`val distance: Long = 100`, `val rating: Float = 4.5f`).
                    3. You want to document a public function or interface contract clearly.

                    `const val`:
                    `const val` defines a compile-time constant whose value is inlined directly by the compiler. It must be declared at top level or inside an `object`/`companion object`, and can only hold primitive types or `String`.
                """,
                definitions = listOf(
                    "Type Inference" to "The compiler automatically deducing a variable's static type from its initializer.",
                    "const val" to "A compile-time constant known before the program runs (top-level or inside an `object`).",
                ),
                syntax = """
                    const val MAX_QUIZ_ATTEMPTS = 5
                    val inferredInt = 42
                    val explicitLong: Long = 42
                """,
                syntaxSymbols = listOf(
                    "const val" to "Compile-time constant usable only at top-level or inside `object`.",
                    ": Long" to "Explicit type annotation overriding the default `Int` inference.",
                ),
                codeTitle = "Inference, Explicit Typing & Constants",
                filePath = "src/main/kotlin/level01/TypeInferenceDemo.kt",
                projectSetupNotes = "Standard Kotlin file.",
                sourceCode = """
                    const val PASSING_PERCENT = 70

                    fun main() {
                        val inferredModules = 10          // Inferred as Int
                        val inferredPi = 3.14159          // Inferred as Double
                        val explicitLong: Long = 10_000   // Explicit Long
                        val explicitDouble: Double = 5.0  // Explicit Double

                        println("Passing threshold: ${'$'}PASSING_PERCENT%")
                        println("Modules=${'$'}inferredModules, Pi=${'$'}inferredPi, Long=${'$'}explicitLong, Double=${'$'}explicitDouble")
                    }
                """,
                lineByLine = listOf(
                    "Line 1 defines a compile-time `const val` integer constant.",
                    "Lines 4–5 rely on type inference (`Int` and `Double`).",
                    "Lines 6–7 specify explicit `: Long` and `: Double` types.",
                    "Lines 9–10 print the constants and typed values.",
                ),
                expectedOutput = """
                    Passing threshold: 70%
                    Modules=10, Pi=3.14159, Long=10000, Double=5.0
                """,
                androidExample = "Navigation route constants (like `const val HOME = \"home\"`) use `const val` inside an `object AppRoutes` for zero runtime overhead.",
                realWorldUseCase = "API base paths, database table names, and route keys are declared as `const val` so annotations and compile-time checks can reference them.",
                commonMistakes = listOf(
                    "Putting `const val` inside `fun main()` — `const` is illegal on local variables inside functions.",
                    "Writing `val x: Double = 5` without `.0` — `5` is an `Int` literal unless typed or written `5.0` (actually `val x: Double = 5` is a compile error in Kotlin because Kotlin has no implicit widening!).",
                ),
                debuggingGuide = listOf(
                    "Error 'Modifier const is not applicable to local variable' -> move `const val` outside the function or use plain `val`.",
                ),
                exerciseTitle = "Declare Constant & Explicit Types",
                exercisePrompt = "Declare a top-level `const val APP_VERSION = \"1.0\"` and inside `main()` declare an explicit `Long` variable `totalBytes = 1024L`.",
                exerciseStarterCode = """
                    // Add const val APP_VERSION

                    fun main() {
                        // Add explicit Long and print both
                    }
                """,
                exerciseHint = "Put `const val APP_VERSION = \"1.0\"` above `fun main()`.",
                exerciseSolution = """
                    const val APP_VERSION = "1.0"

                    fun main() {
                        val totalBytes: Long = 1024L
                        println("v${'$'}APP_VERSION uses ${'$'}totalBytes bytes")
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Kotlin infers variable types automatically while preserving strict static typing.",
                    "Use explicit types when initializing later or choosing specific numeric widths (`Long`, `Float`).",
                    "`const val` creates compile-time constants at top-level or inside `object`.",
                ),
                references = listOf("Next Module: Kotlin Data Types"),
                topics = listOf(
                    "Type Inference & Explicit Types" to "When to let Kotlin infer vs annotate explicitly.",
                    "const val" to "Compile-time constants and placement rules.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "What type does Kotlin infer for `val ratio = 0.75`?",
                        options = listOf("Float", "Double", "Int", "String"),
                        correctIndices = setOf(1),
                        explanation = "Decimal literals without an `f` suffix are inferred as `Double`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.FIND_THE_ERROR,
                        question = "Why is `fun main() { const val TAX = 5 }` invalid?",
                        options = listOf(
                            "`TAX` must be lowercase",
                            "`const val` cannot be declared inside a function (local scope)",
                            "Integers cannot be `const`",
                            "It is valid",
                        ),
                        correctIndices = setOf(1),
                        explanation = "`const val` can only be declared at top level or inside an `object` / `companion object`.",
                    ),
                ),
                previousLessonId = "kt-lesson-009",
            )
        )

        return CourseModule(
            id = modId,
            levelId = "kt-level-01",
            orderIndex = 5,
            title = "Variables",
            description = "val vs var immutability, declaration, initialization, reassignment, type inference, explicit types, and const val.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(l9, l10),
        )
    }
}
