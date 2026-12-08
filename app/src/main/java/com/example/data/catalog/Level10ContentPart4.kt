package com.example.data.catalog

import com.example.domain.model.ContentAvailabilityStatus
import com.example.domain.model.CourseModule
import com.example.domain.model.DifficultyTier
import com.example.domain.model.QuizQuestionType

internal object Level10ContentPart4 {

    fun buildModules24To30(): List<CourseModule> = listOf(
        module24(),
        module25(),
        module26(),
        module27(),
        module28(),
        module29(),
        module30(),
    )

    private fun module24(): CourseModule {
        val modId = "kt-level-10-module-24"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-256",
                moduleId = modId,
                orderIndex = 24,
                title = "Safe Collection Operations",
                shortDescription = "Master Kotlin's null-safe query operators (`firstOrNull`, `singleOrNull`, `elementAtOrNull`, `maxByOrNull`, `firstNotNullOfOrNull`) and build Practical Program 6: Null-Safe Shopping Cart.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Replace exception-throwing collection selectors (`first()`, `single()`, `last()`) with `*OrNull` variants.",
                    "Distinguish `firstOrNull()` (multiple items allowed) from `singleOrNull()` (returns `null` if empty OR if `> 1` elements match!).",
                    "Use `firstNotNullOfOrNull` and `mapNotNull` to combine search + null filtering cleanly.",
                    "Build Practical Program 6: Null-Safe Shopping Cart handling optional coupons, nullable item discounts, and empty carts gracefully.",
                ),
                introduction = """
                    Many beginners eliminate `NullPointerException` only to get bitten next by **`NoSuchElementException`** from `.first()`, `.last()`, or `.single()` on empty lists!
                    
                    Kotlin pairs almost every positional or search operator with a safe **`*OrNull`** twin so absent matches compose naturally with `?.` and `?:`.
                """,
                theory = """
                    **Null-Safe Query Toolkit**
                    • `firstOrNull { ... }` / `lastOrNull { ... }`: Returns first/last matching element or `null` (never throws!).
                    • `singleOrNull { ... }`: Strict uniqueness check—returns the matching element ONLY if **exactly 1** match exists (`null` if `0` OR `2+` matches!). Compare with `single()`, which throws on 0 OR 2+!
                    • `elementAtOrNull(i)` / `getOrNull(i)`: Non-throwing positional access.
                    • `firstNotNullOfOrNull { transform }`: Runs `transform`, returns the very first non-null transformed result, or `null`.
                """,
                definitions = listOf(
                    "firstOrNull vs singleOrNull" to "`firstOrNull` picks match #1 even if multiple match; `singleOrNull` returns `null` unless there is strictly 1 match.",
                    "firstNotNullOfOrNull" to "Short-circuiting transform-and-pick returning the first non-null result without running remaining elements.",
                ),
                syntax = """
                    val activeCoupon = coupons.firstOrNull { it.code == entered && it.valid }
                    val uniqueMatch = users.singleOrNull { it.email.equals(input, ignoreCase = true) }
                """,
                syntaxSymbols = listOf(
                    "firstOrNull { ... }" to "Zero-crash alternative to `.first { ... }`.",
                    "singleOrNull { ... }" to "Returns `null` both when missing AND when ambiguous (`>= 2`).",
                    "firstNotNullOfOrNull { ... }" to "Finds first non-null transformation lazily.",
                ),
                codeTitle = "Practical Program 6 — Null-Safe Shopping Cart",
                filePath = "src/main/kotlin/level10/m24/NullSafeShoppingCartProgram.kt",
                projectSetupNotes = "Practical Program 6: safe cart pricing with optional line overrides, lookup coupons, and safe `*OrNull` queries.",
                sourceCode = """
                    package level10.m24

                    data class SafeCartItem(
                        val sku: String,
                        val title: String,
                        val unitPriceCents: Long,
                        val quantity: Int,
                        val overrideDiscountCents: Long? = null,
                    )

                    data class Coupon(val code: String, val discountPercent: Int, val minSubtotalCents: Long?)

                    data class SafeCartReceipt(
                        val itemCount: Int,
                        val subtotalCents: Long,
                        val appliedCouponCode: String?,
                        val grandTotalCents: Long,
                        val topLineTitle: String?,
                    )

                    fun buildSafeReceipt(
                        items: List<SafeCartItem>?,
                        coupons: List<Coupon>?,
                        enteredCode: String?,
                    ): SafeCartReceipt {
                        val validItems = items.orEmpty().filter { it.quantity > 0 && it.unitPriceCents >= 0L }
                        val subtotal = validItems.sumOf { line ->
                            val rawLine = line.unitPriceCents * line.quantity
                            val lineDiscount = (line.overrideDiscountCents ?: 0L).coerceIn(0L, rawLine)
                            rawLine - lineDiscount
                        }

                        val normalizedCode = enteredCode?.trim()?.uppercase()
                        val matchingCoupon = normalizedCode?.let { code ->
                            coupons.orEmpty().firstOrNull { c ->
                                c.code.equals(code, ignoreCase = true) &&
                                    subtotal >= (c.minSubtotalCents ?: 0L)
                            }
                        }

                        val couponCut = matchingCoupon?.let { (subtotal * it.discountPercent.coerceIn(0, 80)) / 100L } ?: 0L
                        val topTitle = validItems.maxByOrNull { it.unitPriceCents * it.quantity }?.title

                        return SafeCartReceipt(
                            itemCount = validItems.sumOf { it.quantity },
                            subtotalCents = subtotal,
                            appliedCouponCode = matchingCoupon?.code,
                            grandTotalCents = (subtotal - couponCut).coerceAtLeast(0L),
                            topLineTitle = topTitle,
                        )
                    }

                    fun main() {
                        val coupons = listOf(Coupon("KOTLIN20", 20, minSubtotalCents = 3_000L))
                        val cart = listOf(
                            SafeCartItem("BK-1", "Kotlin In Depth", 4_500L, 1, overrideDiscountCents = 500L),
                            SafeCartItem("MK-2", "Sticker Pack", 600L, 2, overrideDiscountCents = null)
                        )

                        println("With coupon : ${'$'}{buildSafeReceipt(cart, coupons, " kotlin20 ")}")
                        println("Empty cart  : ${'$'}{buildSafeReceipt(null, coupons, "KOTLIN20")}")
                        println("singleOrNull duplicate check: ${'$'}{listOf("A", "A").singleOrNull()}")
                    }
                """,
                lineByLine = listOf(
                    "Guard nullable `items` with `.orEmpty()` and drop zero/negative quantities cleanly.",
                    "Subtract clamped nullable `overrideDiscountCents ?: 0L` safely per line item.",
                    "Match optional coupon via `normalizedCode?.let { ... firstOrNull { ... } }` honoring nullable `minSubtotalCents ?: 0L`.",
                    "Use `maxByOrNull` for `topLineTitle` (returns `null` safely on empty carts) and show `singleOrNull()` returning `null` on duplicates.",
                ),
                expectedOutput = """
                    With coupon : SafeCartReceipt(itemCount=3, subtotalCents=5200, appliedCouponCode=KOTLIN20, grandTotalCents=4160, topLineTitle=Kotlin In Depth)
                    Empty cart  : SafeCartReceipt(itemCount=0, subtotalCents=0, appliedCouponCode=null, grandTotalCents=0, topLineTitle=null)
                    singleOrNull duplicate check: null
                """,
                androidExample = """
                    // Safe Deep-Link lesson selection in ViewModel
                    val targetLesson = lessons.firstOrNull { it.id == requestedId } ?: lessons.firstOrNull()
                """,
                realWorldUseCase = "Practical Program 6 ensures checkout carts never crash on missing coupons, zero items, or incomplete backend fields.",
                commonMistakes = listOf(
                    "Calling `.first { ... }` when a search filter yields 0 results -> `NoSuchElementException` crash!",
                    "Using `.singleOrNull()` thinking it works like `.firstOrNull()`—if 2 matching records accidentally exist, `.singleOrNull()` silently returns `null`!",
                ),
                debuggingGuide = listOf(
                    "Got `null` from `.singleOrNull()` even though items matched? At least *two* items matched the predicate (`size > 1`), not zero!",
                ),
                exerciseTitle = "Find First Valid Token",
                exercisePrompt = "Use `firstNotNullOfOrNull` on `listOf(\"  \", null, \"  tok-99  \", \"tok-00\")` to return the first non-blank trimmed token (`\"tok-99\"`).",
                exerciseStarterCode = """
                    fun firstToken(candidates: List<String?>): String? = TODO()
                """,
                exerciseHint = "Call `candidates.firstNotNullOfOrNull { it?.trim()?.takeIf { t -> t.isNotEmpty() } }`.",
                exerciseSolution = """
                    fun firstToken(candidates: List<String?>): String? =
                        candidates.firstNotNullOfOrNull { it?.trim()?.takeIf { s -> s.isNotEmpty() } }

                    fun main() {
                        println(firstToken(listOf("  ", null, "  tok-99  ", "tok-00")))
                    }
                """,
                miniProject = "Practical Program 6 (Null-Safe Shopping Cart): Support picking the highest-savings valid coupon across a list of candidate codes using `mapNotNull` + `maxByOrNull`!",
                summary = listOf(
                    "Prefer `*OrNull` (`firstOrNull`, `lastOrNull`, `getOrNull`, `maxByOrNull`, `firstNotNullOfOrNull`) whenever empty or absent states are valid.",
                    "Use `singleOrNull()` specifically when duplicates (`>= 2` matches) must reject to `null`.",
                ),
                references = listOf(
                    "Kotlin Docs: Retrieving Single Elements (*OrNull)",
                ),
                topics = listOf(
                    "Non-Throwing Selectors" to "`firstOrNull`, `singleOrNull`, `elementAtOrNull`, and `firstNotNullOfOrNull`.",
                    "Practical Program 6" to "Building a zero-NPE `NullSafeShoppingCartProgram`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "What does `listOf(10, 20, 20).singleOrNull { it == 20 }` return?",
                        options = listOf("20", "null (because 2 elements matched!)", "Throws IllegalArgumentException", "10"),
                        correctIndices = setOf(1),
                        explanation = "`singleOrNull` returns non-null strictly when **exactly one** element matches; `0` or `>= 2` matches return `null`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which call avoids `NoSuchElementException` on empty lists?",
                        options = listOf("items.first()", "items.maxBy { it.price }", "items.firstOrNull()", "items.single()"),
                        correctIndices = setOf(2),
                        explanation = "`firstOrNull()` safely returns `null` when the collection is empty.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `firstNotNullOfOrNull` short-circuits and stops transforming elements once the first non-null result is produced.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Remaining elements after the first non-null match are never visited.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all null-safe collection selectors:",
                        options = listOf("elementAtOrNull(index)", "lastOrNull()", "maxByOrNull { ... }", "reduce { a, b -> a + b }"),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "`reduce` throws on empty lists (`reduceOrNull` is the safe variant).",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `NullSafeShoppingCartProgram`, why wrap `items` with `.orEmpty()` before `.filter`?",
                        options = listOf(
                            "Allows nullable `items: List<SafeCartItem>?` to pass through uniformly as an empty list if `null`",
                            "Sorts items by price",
                            "Mutates `items` in place",
                            "Converts `List` to `Set`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "`.orEmpty()` replaces `null` with `emptyList()` cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-255",
                nextLessonId = "kt-lesson-257",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 24,
            title = "Safe Collection Operations",
            description = "Use *OrNull selectors cleanly in Practical Program 6: Null-Safe Shopping Cart.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module25(): CourseModule {
        val modId = "kt-level-10-module-25"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-257",
                moduleId = modId,
                orderIndex = 25,
                title = "let with Nullable Values",
                shortDescription = "Use `x?.let { ... }` idiomatically to bridge nullable objects into non-null functions, avoid nested `let` readability traps, and build Practical Program 5: Optional Address Management.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Use `nullableVal?.let { nonNull -> ... }` cleanly for passing optional values into non-null APIs or running side-effect blocks only when non-null.",
                    "Spot the **`?.let { ... } ?: run { ... }` subtle bug**: if the `let` lambda itself can return `null`, the `?:` fallback ALSO runs unexpectedly!",
                    "Avoid nesting 3+ `?.let` blocks when `?: return` flat guards read 10x cleaner.",
                    "Build Practical Program 5: Optional Address Management formatting shipping labels cleanly.",
                ),
                introduction = """
                    One of Kotlin's most iconic idioms is `user?.let { sendWelcomeEmail(it) }`: execute a block *only* if `user` is non-null, with an immutable non-null snapshot inside the lambda.
                    
                    However, two traps catch intermediate developers off guard: nesting `a?.let { b?.let { ... } }` into pyramids, and chaining `?.let { returnsNullable() } ?: default` without realizing the `?:` runs whenever the *lambda* returns `null`, even if `a` wasn't `null`!
                """,
                theory = """
                    **When `?.let` Is Great vs Overused**
                    • **Great**: Passing a nullable value to a function expecting non-null (`userId?.let { analytics.setUserId(it) }`), or transforming/formatting an optional property (`promo?.let { "Code: ${'$'}it" }`).
                    • **Overused**: Writing `val name = x?.let { it.name } ?: "Guest"` when `x?.name ?: "Guest"` is simpler, OR nesting multiple `?.let` calls instead of using `if (a != null && b != null)` or `?: return`!

                    **The `?.let { ... } ?: run { ... }` Subtle Bug**
                    Suppose `nullableToken?.let { findUser(it) } ?: createGuest()`. If `nullableToken` IS non-null, `findUser` runs—and if `findUser` returns **`null`**, `createGuest()` runs *too*! When an `if / else` is clearer for mutually exclusive branches, prefer `if (token != null) ... else ...`!
                """,
                definitions = listOf(
                    "Safe `let` Idiom" to "`value?.let { nonNull -> ... }` executing the inline block strictly when `value != null`, binding an immutable local snapshot `nonNull`.",
                    "`let` + Elvis Double-Null Trap" to "Surprising evaluation of RHS `?:` when LHS `obj?.let { block }` returns `null` from inside `block`, even though `obj != null`.",
                ),
                syntax = """
                    optionalAddress?.let { addr ->
                        println("Ship to ${'$'}{addr.city}")
                    }
                """,
                syntaxSymbols = listOf(
                    "x?.let { safe -> ... }" to "Captures non-null `x` cleanly even for `var` properties and custom getters.",
                    "if (x != null) ... else ..." to "Preferred over `?.let { nullableResult } ?: ...` when branches are side-effectful.",
                ),
                codeTitle = "Practical Program 5 — Optional Address Management",
                filePath = "src/main/kotlin/level10/m25/OptionalAddressManagementProgram.kt",
                projectSetupNotes = "Practical Program 5: clean formatting & validation of optional billing/shipping addresses using `?.let` and flat null guards.",
                sourceCode = """
                    package level10.m25

                    data class PostalAddress(
                        val street: String,
                        val apartment: String? = null,
                        val city: String,
                        val postalCode: String?,
                        val deliveryNotes: String? = null,
                    )

                    data class CustomerDirectoryEntry(
                        val customerName: String,
                        val primaryAddress: PostalAddress?,
                        val secondaryAddress: PostalAddress?,
                    )

                    fun formatShippingLabel(address: PostalAddress): String = buildString {
                        append(address.street.trim())
                        address.apartment?.trim()?.takeIf { it.isNotEmpty() }?.let { apt ->
                            append(", ${'$'}apt")
                        }
                        append("\n${'$'}{address.city.trim()}")
                        address.postalCode?.trim()?.takeIf { it.isNotEmpty() }?.let { zip ->
                            append(" ${'$'}zip")
                        }
                        address.deliveryNotes?.trim()?.takeIf { it.isNotEmpty() }?.let { note ->
                            append("\nNote: ${'$'}note")
                        }
                    }

                    fun resolveDeliveryLabel(entry: CustomerDirectoryEntry): String {
                        val chosen = entry.primaryAddress ?: entry.secondaryAddress
                            ?: return "${'$'}{entry.customerName}: Digital delivery only (no physical address)"
                        return "${'$'}{entry.customerName}\n${'$'}{formatShippingLabel(chosen)}"
                    }

                    fun main() {
                        val alice = CustomerDirectoryEntry(
                            "Alice",
                            primaryAddress = PostalAddress("221B Baker St", "Apt 4", "London", "NW1 6XE", "Ring bell twice"),
                            secondaryAddress = null
                        )
                        val bob = CustomerDirectoryEntry(
                            "Bob",
                            primaryAddress = null,
                            secondaryAddress = PostalAddress("742 Evergreen Terrace", null, "Springfield", null)
                        )
                        val digitalOnly = CustomerDirectoryEntry("Cara", null, null)

                        println(resolveDeliveryLabel(alice))
                        println("---")
                        println(resolveDeliveryLabel(bob))
                        println("---")
                        println(resolveDeliveryLabel(digitalOnly))
                    }
                """,
                lineByLine = listOf(
                    "Use `buildString` + clean single-level `?.let { ... }` hooks inside `formatShippingLabel` to append optional `apartment`, `postalCode`, and `deliveryNotes` only when non-blank.",
                    "Resolve fallback address cleanly in one flat guard: `entry.primaryAddress ?: entry.secondaryAddress ?: return ...`.",
                    "Confirm zero nested `let` pyramids anywhere in the implementation.",
                ),
                expectedOutput = """
                    Alice
                    221B Baker St, Apt 4
                    London NW1 6XE
                    Note: Ring bell twice
                    ---
                    Bob
                    742 Evergreen Terrace
                    Springfield
                    ---
                    Cara: Digital delivery only (no physical address)
                """,
                androidExample = """
                    // Deep-link / Navigation launch side effect cleanly scoped with ?.let
                    selectedLessonId?.let { id -> analytics.trackLessonOpened(id) }
                """,
                realWorldUseCase = "Practical Program 5 mirrors shipping/checkout address formatters, invoice PDF generators, and optional analytics taggers.",
                commonMistakes = listOf(
                    "Nesting 3 `?.let` blocks: `a?.let { x -> b?.let { y -> ... } }` -> replace with `if (a != null && b != null)` or `val x = a ?: return; val y = b ?: return`!",
                    "Using `a?.let { doSideEffect(it) } ?: fallbackSideEffect()` when `doSideEffect` returns a nullable value (so `fallbackSideEffect` could accidentally run in BOTH cases!).",
                ),
                debuggingGuide = listOf(
                    "Else branch ran *after* `?.let` body already executed? Because the `?.let` lambda returned `null`! Replace `?.let { ... } ?: ...` with explicit `if (x != null) ... else ...`.",
                ),
                exerciseTitle = "Un-nest Pyramid of let",
                exercisePrompt = "Flatten `user?.let { u -> u.email?.let { e -> if (e.contains(\"@\")) \"Send:${'$'}e\" else null } } ?: \"Invalid\"` into flat `?: return` guards.",
                exerciseStarterCode = """
                    data class SimpleUser(val email: String?)
                    fun emailBanner(user: SimpleUser?): String {
                        // TODO: flat guards, zero nested `let`
                        return ""
                    }
                """,
                exerciseHint = "`val email = user?.email?.takeIf { '@' in it } ?: return \"Invalid\"; return \"Send:${'$'}email\"`.",
                exerciseSolution = """
                    data class SimpleUser(val email: String?)
                    fun emailBanner(user: SimpleUser?): String {
                        val email = user?.email?.trim()?.takeIf { '@' in it } ?: return "Invalid"
                        return "Send:${'$'}email"
                    }

                    fun main() {
                        println(emailBanner(SimpleUser("ada@kotlin.org")))
                        println(emailBanner(SimpleUser(null)))
                    }
                """,
                miniProject = "Practical Program 5 (Optional Address Management): Add country-specific postal code validation and an option to validate billing vs shipping address equivalence cleanly.",
                summary = listOf(
                    "`x?.let { ... }` captures an immutable non-null value and runs only when `x != null`.",
                    "Prefer `if (x != null) ... else ...` over `x?.let { ... } ?: ...` if the `let` block can return `null`.",
                    "Flatten multi-variable null checks using `val a = ... ?: return` instead of nesting multiple `?.let` blocks.",
                ),
                references = listOf(
                    "Kotlin Docs: Scope Functions (`let` with Nullables)",
                ),
                topics = listOf(
                    "`?.let` Best Practices & Traps" to "When to use `?.let`, flattening pyramids, and the double-null Elvis trap.",
                    "Practical Program 5" to "Clean `OptionalAddressManagementProgram` shipping label formatter.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "Given `val name: String? = \"Ada\"; val res = name?.let { null } ?: \"Fallback\"`, what is `res`?",
                        options = listOf("\"Ada\"", "null", "\"Fallback\"", "Compile error"),
                        correctIndices = setOf(2),
                        explanation = "Even though `name != null`, the `let` block returned `null`, triggering `?: \"Fallback\"`!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which refactor removes nested `a?.let { b?.let { combine(a, b) } }` cleanly?",
                        options = listOf(
                            "if (a != null && b != null) combine(a, b) else null",
                            "a!!.let { b!!.let { combine(a, b) } }",
                            "a?.also { b?.let { combine(a, b) } }",
                            "Nesting 3 levels instead of 2",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Plain `if (a != null && b != null)` smart-casts local `val`s cleanly with zero extra lambda nesting.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `obj?.let { println(it) }` is useful on a `var` property because `it` snapshots the property safely for the lambda.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Evaluating `obj` once into `it` prevents concurrent TOCTOU changes mid-block.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all clean uses of `?.let`:",
                        options = listOf(
                            "Passing nullable value into a function taking non-null parameter: `token?.let { auth.attach(it) }`",
                            "Conditionally appending optional strings inside `buildString`",
                            "Replacing simple `x?.name ?: \"Guest\"` with `x?.let { it.name } ?: \"Guest\"`",
                            "Capturing a custom-getter nullable value once",
                        ),
                        correctIndices = setOf(0, 1, 3),
                        explanation = "`x?.name ?: \"Guest\"` needs no `.let` wrapper!",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `OptionalAddressManagementProgram`, why does `entry.primaryAddress ?: entry.secondaryAddress ?: return ...` work cleanly?",
                        options = listOf(
                            "Chains multiple fallback nullables left-to-right and exits early with `Nothing` only if *both* are `null`",
                            "Merges fields of both addresses",
                            "Throws if `primaryAddress` is null",
                            "Requires `primaryAddress` to be `var`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Chained Elvis tries `primaryAddress`, falls back to `secondaryAddress`, and returns early only when both are absent.",
                    ),
                ),
                previousLessonId = "kt-lesson-256",
                nextLessonId = "kt-lesson-258",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 25,
            title = "let with Nullable Values",
            description = "Master safe ?.let patterns without nested pyramids in Practical Program 5: Optional Address Management.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module26(): CourseModule {
        val modId = "kt-level-10-module-26"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-258",
                moduleId = modId,
                orderIndex = 26,
                title = "Null Safety in Data Models",
                shortDescription = "Eliminate 'impossible invalid states' by replacing bundles of nullable fields with `sealed interface` states, and build Practical Program 3 (Safe API Response Model) & Practical Program 8 (User Authentication State).",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Apply Domain Modeling mantra: **'Make illegal states unrepresentable'** using sealed interfaces instead of half-null bags of properties.",
                    "Build Practical Program 3: Safe API Response Model (`ApiResult<out T : Any>`) eliminating `data != null && error == null` ambiguity.",
                    "Build Practical Program 8: User Authentication State (`AuthState`: `Unauthenticated`, `Authenticating`, `Authenticated`, `SessionExpired`).",
                ),
                introduction = """
                    A classic data-modeling bug looks like this:
                    ```kotlin
                    data class ApiResponse<T>(val isLoading: Boolean, val data: T?, val error: String?)
                    ```
                    Every screen reading that model now has to wonder: *"What if `isLoading == true` AND `data != null` AND `error != null`? Which one wins?!"*
                    
                    Replacing ambiguous nullable flags with **mutually exclusive `sealed interface` state models** turns runtime guesswork into compile-time guarantees!
                """,
                theory = """
                    **Why "Bag of Nullables" Fails vs Sealed Modeling**
                    • **Ambiguous model** (`isLoading: Boolean, user: User?, error: String?`): allows `2 * 2 * 2 = 8` state combinations when only `3–4` actually exist!
                    • **Sealed model (`ApiResult<out T : Any>` & `AuthState`)**:
                      - `Loading` carries *no* error or bogus half-null fields.
                      - `Success(val data: T)` guarantees `data` is **non-null** (`T : Any`!).
                      - `Error(val message: String, val code: Int?)` guarantees `message` is present!

                    Every consumer writes an exhaustive `when (state)` with zero defensive `!!` or speculative null checks.
                """,
                definitions = listOf(
                    "Bag-of-Nullables Anti-Pattern" to "Struct containing multiple optional fields (`data?`, `error?`, `loading`) whose mutually exclusive combinations aren't enforced by the compiler.",
                    "Unrepresentable Invalid States" to "Modeling states via a `sealed interface` where each branch holds strictly the exact non-null data valid for that phase.",
                ),
                syntax = """
                    sealed interface AuthState {
                        data object Unauthenticated : AuthState
                        data class Authenticated(val userId: String, val email: String) : AuthState
                        data class Failed(val reason: String) : AuthState
                    }
                """,
                syntaxSymbols = listOf(
                    "sealed interface Result<out T : Any>" to "Covariant non-null generic outcome hierarchy.",
                    "when (state)" to "Compiler enforces every valid state branch is handled explicitly.",
                ),
                codeTitle = "Practical Program 3 (Safe API Response Model) & Practical Program 8 (User Authentication State)",
                filePath = "src/main/kotlin/level10/m26/NullSafeDataModelsProgram.kt",
                projectSetupNotes = "Practical Programs 3 & 8: replaces nullable DTO flags with clean sealed domain state models.",
                sourceCode = """
                    package level10.m26

                    // Practical Program 3 — Safe API Response Model
                    sealed interface ApiResponse<out T : Any> {
                        data object Loading : ApiResponse<Nothing>
                        data class Success<out T : Any>(val data: T, val cachedAtEpochMs: Long? = null) : ApiResponse<T>
                        data class HttpError(val statusCode: Int, val message: String) : ApiResponse<Nothing>
                        data class NetworkFailure(val reason: String) : ApiResponse<Nothing>
                    }

                    // Practical Program 8 — User Authentication State
                    data class VerifiedSession(
                        val userId: String,
                        val displayName: String,
                        val avatarUrl: String?, // truly optional field stays nullable!
                    )

                    sealed interface AuthState {
                        data object SignedOut : AuthState
                        data class SigningIn(val provider: String) : AuthState
                        data class SignedIn(val session: VerifiedSession) : AuthState
                        data class AuthError(val message: String, val recoverable: Boolean) : AuthState
                    }

                    fun <T : Any> renderApiBanner(response: ApiResponse<T>): String = when (response) {
                        ApiResponse.Loading -> "Loading..."
                        is ApiResponse.Success -> "Ready: ${'$'}{response.data}"
                        is ApiResponse.HttpError -> "HTTP ${'$'}{response.statusCode}: ${'$'}{response.message}"
                        is ApiResponse.NetworkFailure -> "Offline/Error: ${'$'}{response.reason}"
                    }

                    fun renderAuthHeader(state: AuthState): String = when (state) {
                        AuthState.SignedOut -> "Welcome Guest — Sign in to sync progress"
                        is AuthState.SigningIn -> "Connecting with ${'$'}{state.provider}..."
                        is AuthState.SignedIn -> "Signed in as ${'$'}{state.session.displayName} (avatar=${'$'}{state.session.avatarUrl ?: "default-initials"})"
                        is AuthState.AuthError -> "Sign-in paused: ${'$'}{state.message} (retry=${'$'}{state.recoverable})"
                    }

                    fun main() {
                        val apiOk: ApiResponse<String> = ApiResponse.Success("Loaded 262 lessons")
                        val apiFail: ApiResponse<String> = ApiResponse.HttpError(401, "Token expired")
                        println("Program 3 -> ${'$'}{renderApiBanner(apiOk)}")
                        println("Program 3 -> ${'$'}{renderApiBanner(apiFail)}")

                        val signedOut = AuthState.SignedOut
                        val signedIn = AuthState.SignedIn(VerifiedSession("u-7", "Ada Lovelace", avatarUrl = null))
                        println("Program 8 -> ${'$'}{renderAuthHeader(signedOut)}")
                        println("Program 8 -> ${'$'}{renderAuthHeader(signedIn)}")
                    }
                """,
                lineByLine = listOf(
                    "Program 3 (`ApiResponse<out T : Any>`): uses `Nothing` cleanly on `Loading`, `HttpError`, and `NetworkFailure` so every `ApiResponse` subtype widens silently to `ApiResponse<YourModel>`!",
                    "Program 8 (`AuthState`): keeps `SignedOut` and `SigningIn` free of nullable `user?`, while keeping genuinely optional `avatarUrl: String?` inside `VerifiedSession`.",
                    "Exhaustive `when` expressions handle every branch cleanly with zero null assertions.",
                ),
                expectedOutput = """
                    Program 3 -> Ready: Loaded 262 lessons
                    Program 3 -> HTTP 401: Token expired
                    Program 8 -> Welcome Guest — Sign in to sync progress
                    Program 8 -> Signed in as Ada Lovelace (avatar=default-initials)
                """,
                androidExample = """
                    // Mirrors CodeMaster Academy's own LessonUiState sealed modeling (Loading / Content / Error)!
                """,
                realWorldUseCase = "Practical Programs 3 & 8 power nearly every modern Android ViewModel `StateFlow<UiState>` and Retrofit/Ktor domain adapter.",
                commonMistakes = listOf(
                    "Keeping `data class AuthUiState(val isSignedIn: Boolean, val user: User?, val error: String?)` where `isSignedIn == true && user == null` is accidentally possible!",
                    "Forgetting `<out T : Any>` covariance on `ApiResponse`, causing `ApiResponse.Loading : ApiResponse<Nothing>` not to satisfy `ApiResponse<User>`.",
                ),
                debuggingGuide = listOf(
                    "`Type mismatch: Required ApiResponse<User>, found ApiResponse<Nothing>`? Add `out` variance (`sealed interface ApiResponse<out T : Any>`).",
                ),
                exerciseTitle = "Convert Ambiguous Nullable State to Sealed",
                exercisePrompt = "Convert `data class DownloadBox(val downloading: Boolean, val fileUrl: String?, val errorMsg: String?)` into a clean `sealed interface DownloadState`.",
                exerciseStarterCode = """
                    // TODO: sealed interface DownloadState with Idle, InProgress, Completed, Failed
                """,
                exerciseHint = "Keep `url: String` non-null only on `Completed`, and `reason: String` non-null only on `Failed`.",
                exerciseSolution = """
                    sealed interface DownloadState {
                        data object Idle : DownloadState
                        data class InProgress(val percent: Int) : DownloadState
                        data class Completed(val fileUrl: String) : DownloadState
                        data class Failed(val reason: String) : DownloadState
                    }

                    fun main() {
                        val s: DownloadState = DownloadState.Completed("https://cdn.example.com/kit.zip")
                        println(s)
                    }
                """,
                miniProject = "Practical Programs 3 & 8: Combine both models with a `.mapSuccess { ... }` helper transforming `ApiResponse<RawDto>` cleanly into `AuthState`.",
                summary = listOf(
                    "Replace ambiguous bags of nullable properties with `sealed interface` state hierarchies.",
                    "Combine `out T : Any` with `Nothing` branches so `Loading` and `Error` objects reuse cleanly across all types.",
                    "Keep nullable properties (`avatarUrl: String?`) strictly for fields that are genuinely optional within a valid state.",
                ),
                references = listOf(
                    "Android Architecture Guide: UI State Modeling with Sealed Classes",
                ),
                topics = listOf(
                    "Sealed State Modeling" to "Eliminating impossible nullable flag combinations.",
                    "Practical Programs 3 & 8" to "`ApiResponse<out T : Any>` and `AuthState` modeling.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `sealed interface ApiResponse<out T : Any>` declare `data object Loading : ApiResponse<Nothing>` with `out T`?",
                        options = listOf(
                            "Covariance makes `ApiResponse<Nothing>` a subtype of every `ApiResponse<YourType>` cleanly without extra type arguments",
                            "Prevents `Loading` from inheriting `Any`",
                            "Allows `Success(null)`",
                            "Makes `when` optional",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Covariance (`out T`) + bottom type `Nothing` lets a single `Loading` object represent loading for any payload `T`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "What bug does `AuthState` (`SignedOut` / `SignedIn(session: VerifiedSession)`) prevent compared to `data class State(val isLoggedIn: Boolean, val session: VerifiedSession?)`?",
                        options = listOf(
                            "Prevents the illegal state `isLoggedIn = true` with `session = null`",
                            "Makes `VerifiedSession` mutable",
                            "Eliminates equality checks",
                            "Forces `avatarUrl` to be non-null",
                        ),
                        correctIndices = setOf(0),
                        explanation = "State-specific non-null fields make inconsistent flag+null combinations impossible to construct.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: In `SignedIn(VerifiedSession)`, `avatarUrl: String?` remains nullable appropriately because a signed-in user may genuinely lack a custom avatar photo.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Genuine domain optionality stays `T?`; mutually exclusive phases use sealed subtypes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all advantages of sealed domain models over nullable multi-flag classes:",
                        options = listOf(
                            "Exhaustive compile-time `when` checks without silent omissions",
                            "Each branch carries strictly non-null relevant fields",
                            "Automatic smart casting inside `when` branches",
                            "Eliminates the need for `data class`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Sealed models work hand-in-hand with `data class` and `data object` branches.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why doesn't `when (state)` inside `renderAuthHeader` need an `else` branch?",
                        options = listOf(
                            "`AuthState` is a `sealed interface`, so the compiler knows all 4 subtypes statically",
                            "`else` is illegal with `sealed interface`",
                            "`renderAuthHeader` returns `Unit`",
                            "`AuthState` is an `enum class`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Sealed hierarchies permit exhaustive `when` verification by the Kotlin compiler.",
                    ),
                ),
                previousLessonId = "kt-lesson-257",
                nextLessonId = "kt-lesson-259",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 26,
            title = "Null Safety in Data Models",
            description = "Replace ambiguous nullable flags with sealed models in Practical Programs 3 (Safe API Response) and 8 (Auth State).",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module27(): CourseModule {
        val modId = "kt-level-10-module-27"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-259",
                moduleId = modId,
                orderIndex = 27,
                title = "Null Safety in Android Applications",
                shortDescription = "Handle Compose `collectAsStateWithLifecycle()`, ViewModel nullable navigation args, Room nullable query `Flow<Entity?>`, and build Practical Program 9: Null-Safe Database Mapping.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Model Android Room entity-to-domain mappers handling nullable SQLite columns safely without crashing Compose UI.",
                    "Handle optional `SavedStateHandle` navigation arguments and Room `Flow<Entity?>` emissions when rows are deleted or absent.",
                    "Build Practical Program 9: Null-Safe Database Mapping converting nullable Room entities cleanly into strict domain models.",
                ),
                introduction = """
                    Real Android apps bridge external I/O boundaries constantly: Room SQLite tables where legacy migrations added nullable columns, `Flow<LessonEntity?>` returning `null` if a row isn't found, `SavedStateHandle["lessonId"]`, and Jetpack Compose state slots.
                    
                    Keeping nullability checks cleanly at the **Repository / Mapper boundary** ensures your Compose UI receives reliable domain models (`Lesson`, not `LessonEntity?`)!
                """,
                theory = """
                    **Android Null-Safety Hotspots**
                    1. **Room `Flow<Entity?>` & Nullable Columns**: A query `SELECT * FROM lessons WHERE id = :id` returns `Flow<Entity?>` (`null` if missing). Map `.map { entity -> entity?.toDomainOrNull() }` so Compose renders an empty/error state instead of crashing!
                    2. **`SavedStateHandle.get<String>("arg")`**: Always nullable—unwrap with `checkNotNull` if strictly mandatory by navigation contract, or emit an error `UiState` cleanly.
                    3. **Compose Local Captures**: `val snackbar = uiState.errorMessage` captured once before `if (snackbar != null)` avoids `var`/delegated smart-cast errors!
                """,
                definitions = listOf(
                    "Entity-to-Domain Mapper" to "Translation boundary validating nullable Room/SQLite rows and defaulting missing columns before domain/UI layers consume them.",
                    "Nullable Room Query Return" to "DAO return type `Entity?` or `Flow<Entity?>` indicating zero rows matched the `WHERE` filter.",
                ),
                syntax = """
                    // DAO emission mapped safely at repository boundary:
                    fun observeItem(id: String): Flow<DomainItem?> =
                        dao.observeRow(id).map { row -> row?.toDomainOrNull() }
                """,
                syntaxSymbols = listOf(
                    "row?.toDomainOrNull()" to "Handles absent DB row (`null`) AND corrupt incomplete row cleanly.",
                    "SavedStateHandle.get<T>(key)" to "Nullable bundle getter guarded at ViewModel init.",
                ),
                codeTitle = "Practical Program 9 — Null-Safe Database Mapping",
                filePath = "src/main/kotlin/level10/m27/NullSafeDatabaseMappingProgram.kt",
                projectSetupNotes = "Practical Program 9: simulates Room Entity rows with nullable migrated columns mapped cleanly to strict domain records.",
                sourceCode = """
                    package level10.m27

                    // Simulated Room @Entity after schema migrations (nullable columns possible!)
                    data class ProgressEntity(
                        val lessonId: String?,
                        val isCompleted: Boolean?,
                        val quizBestPct: Int?,
                        val updatedAtEpochMs: Long?,
                        val userNotes: String?,
                    )

                    // Strict Domain Model consumed safely by ViewModel & Compose UI
                    data class LessonProgressDomain(
                        val lessonId: String,
                        val isCompleted: Boolean,
                        val quizBestPct: Int,
                        val updatedAtEpochMs: Long,
                        val userNotes: String?, // optional UI note allowed
                    )

                    fun ProgressEntity.toDomainOrNull(): LessonProgressDomain? {
                        val safeId = lessonId?.trim()?.takeIf { it.isNotEmpty() } ?: return null
                        return LessonProgressDomain(
                            lessonId = safeId,
                            isCompleted = isCompleted ?: false,
                            quizBestPct = (quizBestPct ?: 0).coerceIn(0, 100),
                            updatedAtEpochMs = (updatedAtEpochMs ?: 0L).coerceAtLeast(0L),
                            userNotes = userNotes?.trim()?.takeIf { it.isNotEmpty() },
                        )
                    }

                    fun mapDatabaseRows(rows: List<ProgressEntity?>?): List<LessonProgressDomain> =
                        rows.orEmpty()
                            .filterNotNull()
                            .mapNotNull { it.toDomainOrNull() }

                    fun main() {
                        val dbRows: List<ProgressEntity?> = listOf(
                            ProgressEntity("kt-lesson-259", true, 105, 1733600000L, "  Review Room nulls  "),
                            ProgressEntity("kt-lesson-001", null, null, null, "   "),
                            ProgressEntity(null, true, 80, 100L, "Corrupt missing PK"),
                            null
                        )

                        val domainRows = mapDatabaseRows(dbRows)
                        println("Mapped ${'$'}{domainRows.size} clean domain rows:")
                        domainRows.forEach { println("  ${'$'}it") }
                    }
                """,
                lineByLine = listOf(
                    "Represent legacy SQLite migrated rows with nullable properties (`ProgressEntity`).",
                    "Write `ProgressEntity.toDomainOrNull()` rejecting corrupt rows lacking a primary key `lessonId`, while safely defaulting nullable booleans/ints/timestamps.",
                    "Normalize blank `userNotes` cleanly to `null` so Compose doesn't render empty note boxes.",
                    "Batch-map nullable query snapshots via `.orEmpty().filterNotNull().mapNotNull { it.toDomainOrNull() }`.",
                ),
                expectedOutput = """
                    Mapped 2 clean domain rows:
                      LessonProgressDomain(lessonId=kt-lesson-259, isCompleted=true, quizBestPct=100, updatedAtEpochMs=1733600000, userNotes=Review Room nulls)
                      LessonProgressDomain(lessonId=kt-lesson-001, isCompleted=false, quizBestPct=0, updatedAtEpochMs=0, userNotes=null)
                """,
                androidExample = """
                    // Drop directly into RepositoryImpl: dao.observeAll().map { entities -> mapDatabaseRows(entities) }
                """,
                realWorldUseCase = "Practical Program 9 matches production Room Repository mappers handling partial SQLite migrations cleanly without crashing Compose screens.",
                commonMistakes = listOf(
                    "Passing raw `@Entity` classes directly to Compose UI screens—leaks Room nullable columns and DB annotations into every `@Composable`!",
                    "Using `entity.quizBestPct!!` assuming a column won't be null after an ALTER TABLE migration.",
                ),
                debuggingGuide = listOf(
                    "UI displayed blank note card for whitespace-only DB text? Add `?.trim()?.takeIf { it.isNotEmpty() }` in the entity-to-domain mapper.",
                ),
                exerciseTitle = "Single Row Flow Lookup Guard",
                exercisePrompt = "Write `mapSingleRow(row: ProgressEntity?): LessonProgressDomain?` that preserves `null` when missing and logs nothing corrupt.",
                exerciseStarterCode = """
                    fun mapSingleRow(row: ProgressEntity?): LessonProgressDomain? = TODO()
                """,
                exerciseHint = "Simply `row?.toDomainOrNull()`!",
                exerciseSolution = """
                    fun mapSingleRow(row: ProgressEntity?): LessonProgressDomain? = row?.toDomainOrNull()

                    fun main() {
                        println(mapSingleRow(null))
                        println(mapSingleRow(ProgressEntity("kt-lesson-259", true, 90, 1L, null)))
                    }
                """,
                miniProject = "Practical Program 9 (Null-Safe Database Mapping): Add a `LessonProgressDomain.toEntity()` reverse mapper and verify round-trip fidelity on valid domain rows.",
                summary = listOf(
                    "Keep Room entity nullability encapsulated inside Repository mappers (`toDomainOrNull()`).",
                    "Sanitize blank optional text columns (`trim().takeIf { isNotEmpty() }`) once at the mapper boundary.",
                    "Domain & Compose layers operate cleanly on strict non-null guarantees.",
                ),
                references = listOf(
                    "Android Guide: Data Layer & Entity-to-Domain Mapping",
                ),
                topics = listOf(
                    "Android Null-Safety Boundaries" to "Room queries, `SavedStateHandle`, and Compose UI states.",
                    "Practical Program 9" to "Complete `NullSafeDatabaseMappingProgram`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Where should nullable Room columns (`isCompleted: Boolean?`, `quizBestPct: Int?`) be defaulted or rejected?",
                        options = listOf(
                            "Inside every `@Composable` Text element using `!!`",
                            "Once at the Repository / Entity-to-Domain mapper boundary",
                            "Inside `MainActivity.onCreate`",
                            "Inside SQLite `ORDER BY`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Normalizing once at the Repository mapper keeps ViewModels and Compose screens simple and non-null.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `NullSafeDatabaseMappingProgram`, what happens to `ProgressEntity(null, true, 80, 100L, \"note\")` inside `mapDatabaseRows`?",
                        options = listOf(
                            "Assigned synthetic id `\"\"`",
                            "Skipped cleanly (`toDomainOrNull()` returns `null`, filtered out by `mapNotNull`)",
                            "Throws NullPointerException",
                            "Throws IllegalArgumentException",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Missing primary key `lessonId` causes `toDomainOrNull()` to return `null`, which `mapNotNull` drops safely.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: A Room DAO query returning `Flow<ProgressEntity?>` can emit `null` if the requested row ID is deleted or absent.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Nullable `Entity?` in `Flow<Entity?>` signals zero matching rows cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all practices preventing null crashes in Android Compose apps:",
                        options = listOf(
                            "Separate Room `@Entity` from strict Domain models",
                            "Guard `SavedStateHandle.get<String>(...)` on ViewModel initialization",
                            "Clamp nullable numbers and sanitize blank strings in mappers",
                            "Use `!!` across `MutableState` reads inside Composables",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Mappers, guarded nav args, and state sanitization keep UI resilient without `!!`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `userNotes?.trim()?.takeIf { it.isNotEmpty() }` improve UI rendering?",
                        options = listOf(
                            "Converts whitespace-only strings (`\"   \"`) to `null` so Compose can check `if (notes != null)` reliably",
                            "Uppercases user notes",
                            "Rejects notes longer than 10 chars",
                            "Encrypts notes in SQLite",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Collapsing blank text to `null` gives the UI one single absent check instead of `notes != null && notes.isNotBlank()` everywhere.",
                    ),
                ),
                previousLessonId = "kt-lesson-258",
                nextLessonId = "kt-lesson-260",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 27,
            title = "Null Safety in Android Applications",
            description = "Harden Room queries, SavedStateHandle, and Compose states with Practical Program 9: Null-Safe Database Mapping.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module28(): CourseModule {
        val modId = "kt-level-10-module-28"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-260",
                moduleId = modId,
                orderIndex = 28,
                title = "API Response Nullability",
                shortDescription = "Defend against missing JSON keys, explicit JSON `null` values, wrong primitive types, and build Practical Program 7: Safe JSON Parsing.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Explain why external JSON/REST payloads routinely violate docs (missing fields, explicit `null`, strings where ints are expected).",
                    "Differentiate explicit JSON `null` vs omitted optional keys when designing DTOs (`val status: String? = null`).",
                    "Write defensive DTO-to-Domain converters returning typed `ParseResult` or dropping broken records without crashing the app.",
                    "Build Practical Program 7: Safe JSON Parsing parsing raw token maps safely into typed catalog entries.",
                ),
                introduction = """
                    Backend schemas evolve, partial error responses omit nested blocks, and legacy endpoints return `null` inside arrays. Never trust external JSON blindly—even when Kotlin declares a DTO property non-null, unsafe reflection libraries (like raw Gson!) can silently inject `null` into a non-null `val String`!
                    
                    (Unlike Gson, Kotlin-native `kotlinx.serialization` respects Kotlin non-null types strictly and requires defaults or `?` cleanly.) Building a defensive **DTO-to-Domain parser** protects every screen downstream.
                """,
                theory = """
                    **Two Golden Rules for Network DTOs**
                    1. **Keep DTOs Defensive (`String? = null`, `List<ItemDto?>? = null`)**: Never leak raw network DTOs into UI Composables; parse/validate DTOs into clean Domain models immediately upon receipt!
                    2. **Use `kotlinx.serialization` Semantics (or Strict Checkers)**: Reflection-based Java serializers can bypass Kotlin constructors and put `null` inside non-null `val id: String`—causing a shocking NPE on a *non-nullable* Kotlin property! Always guard critical network DTOs or use Kotlin-aware serializers (`kotlinx.serialization` / Moshi Kotlin).
                """,
                definitions = listOf(
                    "Reflection Serializer Null Leak" to "Hazard in Java reflection mappers (e.g., Gson) populating `null` into Kotlin non-null `String` fields via `Unsafe.allocateInstance`.",
                    "Anti-Corruption Mapper" to "Adapter translating untrusted nullable JSON DTOs into validated, strictly typed Domain objects.",
                ),
                syntax = """
                    // Anti-corruption DTO -> Domain mapper:
                    fun ArticleDto.toDomainOrNull(): Article? {
                        val validId = id?.trim()?.takeIf { it.isNotEmpty() } ?: return null
                        val validTitle = title?.trim()?.takeIf { it.isNotEmpty() } ?: return null
                        return Article(validId, validTitle, views = (views as? Number)?.toInt()?.coerceAtLeast(0) ?: 0)
                    }
                """,
                syntaxSymbols = listOf(
                    "(raw[\"x\"] as? Number)?.toInt()" to "Handles JSON `Int`/`Long`/`Double` safely without `ClassCastException`.",
                    "coerceAtLeast(0)" to "Guards against negative counts in corrupt server responses.",
                ),
                codeTitle = "Practical Program 7 — Safe JSON Parsing",
                filePath = "src/main/kotlin/level10/m28/SafeJsonParsingProgram.kt",
                projectSetupNotes = "Practical Program 7: pure-Kotlin structural JSON-object parser (`Map<String, Any?>`) handling missing keys, `null`s, wrong types, and nested optional metadata.",
                sourceCode = """
                    package level10.m28

                    data class ParsedCatalogItem(
                        val id: String,
                        val title: String,
                        val priceCents: Long,
                        val tags: List<String>,
                        val authorName: String,
                    )

                    sealed interface JsonItemParseResult {
                        data class Ok(val item: ParsedCatalogItem) : JsonItemParseResult
                        data class Rejected(val reason: String) : JsonItemParseResult
                    }

                    fun parseCatalogJsonObject(raw: Map<String, Any?>?): JsonItemParseResult {
                        if (raw == null) return JsonItemParseResult.Rejected("Root object was null")

                        val id = (raw["id"] as? String)?.trim()?.takeIf { it.isNotEmpty() }
                            ?: return JsonItemParseResult.Rejected("Missing/blank 'id'")

                        val title = (raw["title"] as? String)?.trim()?.takeIf { it.isNotEmpty() }
                            ?: return JsonItemParseResult.Rejected("Missing/blank 'title' for ${'$'}id")

                        // Handle Number OR numeric String safely
                        val priceCents: Long = when (val p = raw["priceCents"]) {
                            is Number -> p.toLong()
                            is String -> p.trim().toLongOrNull() ?: -1L
                            else -> -1L
                        }
                        if (priceCents < 0L) {
                            return JsonItemParseResult.Rejected("Invalid negative/non-numeric 'priceCents' for ${'$'}id")
                        }

                        val rawTags = raw["tags"] as? List<*>
                        val cleanTags = rawTags.orEmpty()
                            .filterIsInstance<String>()
                            .map { it.trim().lowercase() }
                            .filter { it.isNotEmpty() }
                            .distinct()

                        val authorObj = raw["author"] as? Map<*, *>
                        val authorName = (authorObj?.get("name") as? String)?.trim()?.takeIf { it.isNotEmpty() }
                            ?: "Unknown Author"

                        return JsonItemParseResult.Ok(
                            ParsedCatalogItem(id, title, priceCents, cleanTags, authorName)
                        )
                    }

                    fun main() {
                        val validPayload: Map<String, Any?> = mapOf(
                            "id" to "course-kt-10",
                            "title" to "  Null Safety Mastery  ",
                            "priceCents" to 0,
                            "tags" to listOf("Kotlin", null, 123, "  types "),
                            "author" to mapOf("name" to "Ada")
                        )
                        val partialBad: Map<String, Any?> = mapOf(
                            "id" to "course-bad",
                            "title" to "No Price",
                            "priceCents" to "invalid"
                        )

                        println("1. Valid   : ${'$'}{parseCatalogJsonObject(validPayload)}")
                        println("2. Corrupt : ${'$'}{parseCatalogJsonObject(partialBad)}")
                        println("3. Null    : ${'$'}{parseCatalogJsonObject(null)}")
                    }
                """,
                lineByLine = listOf(
                    "Guard root `raw == null` immediately.",
                    "Extract `id` and `title` safely via `(raw[...] as? String)?.trim()?.takeIf { it.isNotEmpty() }`.",
                    "Support `priceCents` arriving as any `Number` OR numeric `String`, rejecting missing or negative values cleanly.",
                    "Safely unwrap `raw[\"tags\"] as? List<*>` using `.orEmpty().filterIsInstance<String>()` to survive mixed/null JSON arrays!",
                    "Inspect optional nested `author` map via `as? Map<*, *>` defaulting cleanly to `\"Unknown Author\"`.",
                ),
                expectedOutput = """
                    1. Valid   : Ok(item=ParsedCatalogItem(id=course-kt-10, title=Null Safety Mastery, priceCents=0, tags=[kotlin, types], authorName=Ada))
                    2. Corrupt : Rejected(reason=Invalid negative/non-numeric 'priceCents' for course-bad)
                    3. Null    : Rejected(reason=Root object was null)
                """,
                androidExample = """
                    // In real networking apps pair Retrofit/Ktor + kotlinx.serialization (coercing defaults + explicit Optionals)
                    // followed by a DTO.toDomainOrNull() mapper like Practical Program 7!
                """,
                realWorldUseCase = "Practical Program 7 models resilient API parsers surviving partial server outages, mixed array types, and schema migrations.",
                commonMistakes = listOf(
                    "Using Java reflection serializers (Gson) on `data class User(val name: String)` without defaults/checks -> Gson injects `null` silently when JSON has `{\"name\": null}`!",
                    "Writing `raw[\"tags\"] as List<String>` -> crashes with `ClassCastException` on `[null]` or missing `\"tags\"`!",
                ),
                debuggingGuide = listOf(
                    "Mystery NPE on a *non-null* Kotlin `val` deserialized from JSON? You used Gson or similar Java reflection without null enforcement—switch to `kotlinx.serialization` or make DTO fields nullable + validate in `toDomainOrNull()`.",
                ),
                exerciseTitle = "Resilient Batch JSON Filter",
                exercisePrompt = "Process a `List<Map<String, Any?>?>` using `parseCatalogJsonObject` and return `(validItems, rejectionReasons)` in one pass.",
                exerciseStarterCode = """
                    fun parseCatalogBatch(rawItems: List<Map<String, Any?>?>?): Pair<List<ParsedCatalogItem>, List<String>> {
                        // TODO
                        return emptyList<ParsedCatalogItem>() to emptyList()
                    }
                """,
                exerciseHint = "Iterate `rawItems.orEmpty()` and partition `JsonItemParseResult.Ok` vs `Rejected` cleanly.",
                exerciseSolution = """
                    fun parseCatalogBatch(rawItems: List<Map<String, Any?>?>?): Pair<List<ParsedCatalogItem>, List<String>> {
                        val valid = mutableListOf<ParsedCatalogItem>()
                        val rejected = mutableListOf<String>()
                        for (raw in rawItems.orEmpty()) {
                            when (val res = parseCatalogJsonObject(raw)) {
                                is JsonItemParseResult.Ok -> valid.add(res.item)
                                is JsonItemParseResult.Rejected -> rejected.add(res.reason)
                            }
                        }
                        return valid to rejected
                    }

                    fun main() {
                        val batch = listOf(
                            mapOf("id" to "1", "title" to "Kotlin", "priceCents" to 100),
                            mapOf("id" to "2", "title" to "")
                        )
                        println(parseCatalogBatch(batch))
                    }
                """,
                miniProject = "Practical Program 7 (Safe JSON Parsing): Support parsing `raw[\"tags\"]` even if a legacy backend sends a comma-separated `String` (`\"kotlin,android\"`) OR a `List<*>`!",
                summary = listOf(
                    "Treat external JSON DTOs defensively as untrusted nullable inputs.",
                    "Prefer `kotlinx.serialization` over Java reflection serializers so non-null Kotlin contracts aren't silently bypassed.",
                    "Convert DTOs to clean non-null Domain models at the repository boundary.",
                ),
                references = listOf(
                    "Kotlin Docs: kotlinx.serialization & Coercing Null/Default Values",
                ),
                topics = listOf(
                    "Untrusted API Boundaries" to "Reflection serializer risks vs `kotlinx.serialization` & defensive mappers.",
                    "Practical Program 7" to "Resilient `SafeJsonParsingProgram` handling missing, null, and mixed-type JSON fields.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "How can a Kotlin `data class User(val name: String)` ever hold `null` inside `name` on JVM?",
                        options = listOf(
                            "Never possible on JVM",
                            "Unsafe Java reflection deserializers (like raw Gson) allocate via `sun.misc.Unsafe` bypassing Kotlin constructor checks",
                            "Using `?.` on `User`",
                            "Calling `copy()`",
                        ),
                        correctIndices = setOf(1),
                        explanation = "Unsafe Java reflection skips Kotlin's constructor parameter checks; `kotlinx.serialization` prevents this.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_OUTPUT_PREDICTION,
                        question = "In `SafeJsonParsingProgram`, if `raw[\"tags\"]` is `listOf(\"Kotlin\", null, 123, \"  types \")`, what does `cleanTags` contain?",
                        options = listOf(
                            "Throws ClassCastException",
                            "[\"kotlin\", \"null\", \"123\", \"types\"]",
                            "[\"kotlin\", \"types\"]",
                            "emptyList()",
                        ),
                        correctIndices = setOf(2),
                        explanation = "`filterIsInstance<String>()` skips `null` and `123` safely, leaving lowercase trimmed `[\"kotlin\", \"types\"]`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: Keeping network DTO fields nullable (`String?`) and mapping them into strict Domain classes isolates UI code from API quirks.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Anti-corruption mappers turn messy external payloads into clean internal guarantees once.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Which tools in `SafeJsonParsingProgram` prevent crashes on untrusted JSON maps?",
                        options = listOf(
                            "Safe cast `as? String` and `as? List<*>`",
                            "`filterIsInstance<String>()` filtering out non-string/null items",
                            "Checking `priceCents < 0L` after safe `Number` / `toLongOrNull` conversion",
                            "Direct `raw[\"tags\"]!! as List<String>`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Using `!!` and unchecked `as List<String>` crashes on unexpected API changes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why return `JsonItemParseResult.Ok / Rejected` instead of throwing an exception on the first bad item in a list of 50 items?",
                        options = listOf(
                            "Lets valid items succeed while reporting diagnostics on individual corrupt records without aborting the entire feed",
                            "Kotlin forbids exceptions in `map`",
                            "Makes JSON parsing O(1)",
                            "Allows duplicate IDs",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Per-item resilient parsing prevents one malformed record from breaking an entire screen.",
                    ),
                ),
                previousLessonId = "kt-lesson-259",
                nextLessonId = "kt-lesson-261",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 28,
            title = "API Response Nullability",
            description = "Defend apps against missing/null/corrupt JSON fields in Practical Program 7: Safe JSON Parsing.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module29(): CourseModule {
        val modId = "kt-level-10-module-29"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-261",
                moduleId = modId,
                orderIndex = 29,
                title = "Null Safety Best Practices",
                shortDescription = "Consolidate team-wide null-safety standards (`val` over `var`, avoid `lateinit` abuse, prefer non-null defaults, zero `!!`), and build Practical Program 10: Robust Form Validation.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 15,
                objectives = listOf(
                    "Compare `lateinit var` vs `by lazy` vs nullable `var` (when `lateinit` risks `UninitializedPropertyAccessException`, and why it fails on primitives `Int`!).",
                    "Adopt the 7 Golden Null-Safety Rules for production Kotlin teams.",
                    "Build Practical Program 10: Robust Form Validation validating registration inputs cleanly without `!!` or NPEs.",
                ),
                introduction = """
                    Writing null-safe Kotlin isn't just avoiding compiler errors—it's choosing defaults, `by lazy`, `sealed` states, and flat guards so your code reads effortlessly while keeping production NPEs near **0.00%**.
                    
                    Let's distill every lesson in Level 10 into concrete team standards and put them together in **Practical Program 10: Robust Form Validation**.
                """,
                theory = """
                    **`lateinit var` vs `by lazy` vs Nullable `var`**
                    • **`by lazy { ... }`**: Thread-safe, immutable (`val`), works with primitives (`Int`), and guarantees initialization on first read—preferred for almost all deferred properties!
                    • **`lateinit var`**: Useful ONLY for framework-injected non-null properties (Android `Activity` fields before `onCreate`, DI `@Inject`, or JUnit `@Before`). **Forbidden** on primitives (`Int`, `Boolean`) and throws `UninitializedPropertyAccessException` if read early (`::prop.isInitialized` checks it).

                    **The 7 Golden Null-Safety Rules**
                    1. Default to non-null `T` (`emptyList()`, `""`, sealed state) unless `null` carries distinct domain meaning.
                    2. Zero `!!` in production UI/domain code—replace with `?:`, `?.let`, or `checkNotNull` with clear context.
                    3. Push nullability checking to I/O boundaries (Java interop, Room, JSON, Forms).
                    4. Use `toIntOrNull()`, `as?`, `*OrNull()` instead of exception-throwing variants.
                    5. Snapshot mutable `var` properties into local `val` instead of fighting smart casts.
                    6. Constrain generics (`<T : Any>`) when stored payloads must never be `null`.
                    7. Prefer `by lazy` over `lateinit var` wherever initialization logic is self-contained.
                """,
                definitions = listOf(
                    "lateinit var" to "Non-null mutable property initialized after construction (non-primitive only); throws `UninitializedPropertyAccessException` if read beforehand.",
                    "by lazy" to "Thread-safe deferred initializer on `val` properties supporting both objects and primitives safely.",
                ),
                syntax = """
                    val compiledRegex: Regex by lazy { Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}${'$'}") }
                    // Avoid: lateinit var user: User when `val user: User? = null` or constructor injection works!
                """,
                syntaxSymbols = listOf(
                    "by lazy { ... }" to "Zero-NPE immutable lazy initialization.",
                    "::prop.isInitialized" to "Reflection-style guard checking `lateinit` status cleanly inside same lexical scope.",
                ),
                codeTitle = "Practical Program 10 — Robust Form Validation",
                filePath = "src/main/kotlin/level10/m29/RobustFormValidationProgram.kt",
                projectSetupNotes = "Practical Program 10: complete multi-field registration form validator with zero `!!`, typed field errors, and sealed outcome.",
                sourceCode = """
                    package level10.m29

                    data class RegistrationDraft(
                        val fullName: String? = null,
                        val email: String? = null,
                        val ageInput: String? = null,
                        val password: String? = null,
                        val confirmPassword: String? = null,
                        val acceptedTerms: Boolean? = null,
                    )

                    data class ValidRegistration(
                        val fullName: String,
                        val email: String,
                        val age: Int,
                        val password: String,
                    )

                    sealed interface FormValidationResult {
                        data class Valid(val payload: ValidRegistration) : FormValidationResult
                        data class Invalid(val fieldErrors: Map<String, String>) : FormValidationResult
                    }

                    object RegistrationValidator {
                        private val emailPattern by lazy {
                            Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}${'$'}")
                        }

                        fun validate(draft: RegistrationDraft?): FormValidationResult {
                            if (draft == null) {
                                return FormValidationResult.Invalid(mapOf("form" to "Form cannot be empty"))
                            }

                            val errors = linkedMapOf<String, String>()

                            val cleanName = draft.fullName?.trim()?.takeIf { it.length >= 2 }
                            if (cleanName == null) errors["fullName"] = "Enter at least 2 characters"

                            val cleanEmail = draft.email?.trim()?.lowercase()?.takeIf { emailPattern.matches(it) }
                            if (cleanEmail == null) errors["email"] = "Enter a valid email address"

                            val age = draft.ageInput?.trim()?.toIntOrNull()?.takeIf { it in 13..120 }
                            if (age == null) errors["age"] = "Age must be between 13 and 120"

                            val pw = draft.password?.takeIf { it.length >= 8 }
                            if (pw == null) {
                                errors["password"] = "Password must be at least 8 characters"
                            } else if (draft.confirmPassword != pw) {
                                errors["confirmPassword"] = "Passwords do not match"
                            }

                            if (draft.acceptedTerms != true) {
                                errors["acceptedTerms"] = "Please accept the terms of service"
                            }

                            return if (errors.isEmpty() && cleanName != null && cleanEmail != null && age != null && pw != null) {
                                FormValidationResult.Valid(ValidRegistration(cleanName, cleanEmail, age, pw))
                            } else {
                                FormValidationResult.Invalid(errors.toMap())
                            }
                        }
                    }

                    fun main() {
                        val validDraft = RegistrationDraft(
                            fullName = " Ada Lovelace ",
                            email = "ADA@Academy.Org ",
                            ageInput = " 29 ",
                            password = "kotlin-null-safe",
                            confirmPassword = "kotlin-null-safe",
                            acceptedTerms = true
                        )
                        val badDraft = RegistrationDraft(fullName = "A", email = "bad@", ageInput = "10", acceptedTerms = null)

                        println("Valid form : ${'$'}{RegistrationValidator.validate(validDraft)}")
                        println("Bad form   : ${'$'}{RegistrationValidator.validate(badDraft)}")
                        println("Null form  : ${'$'}{RegistrationValidator.validate(null)}")
                    }
                """,
                lineByLine = listOf(
                    "Use `by lazy` for regex initialization safely inside `RegistrationValidator`.",
                    "Accept nullable `RegistrationDraft?` and validate every optional field without a single `!!` or exception.",
                    "Test explicit boolean equality `draft.acceptedTerms != true` cleanly handles `false` AND `null` in one condition!",
                    "Return structured `FormValidationResult.Valid` or `Invalid` map keyed by field name for inline UI error messages.",
                ),
                expectedOutput = """
                    Valid form : Valid(payload=ValidRegistration(fullName=Ada Lovelace, email=ada@academy.org, age=29, password=kotlin-null-safe))
                    Bad form   : Invalid(fieldErrors={fullName=Enter at least 2 characters, email=Enter a valid email address, age=Age must be between 13 and 120, password=Password must be at least 8 characters, acceptedTerms=Please accept the terms of service})
                    Null form  : Invalid(fieldErrors={form=Form cannot be empty})
                """,
                androidExample = """
                    // Drop directly into Compose ViewModel: val result = RegistrationValidator.validate(uiState.draft)
                """,
                realWorldUseCase = "Practical Program 10 models production signup/checkout forms returning exact per-field validation feedback cleanly.",
                commonMistakes = listOf(
                    "Checking `if (!draft.acceptedTerms)` on a `Boolean?` -> compile error! Always check `draft.acceptedTerms != true` or `draft.acceptedTerms == true` on `Boolean?`.",
                    "Using `lateinit var` in domain classes where nullable `T?` or `by lazy` avoids `UninitializedPropertyAccessException`.",
                ),
                debuggingGuide = listOf(
                    "`UninitializedPropertyAccessException` on `lateinit var`? Switch to nullable `var prop: T? = null` or `val prop by lazy { ... }` unless injected by framework.",
                ),
                exerciseTitle = "Boolean? Safe Guard",
                exercisePrompt = "Explain why `val flag: Boolean? = null; if (flag == true)` compiles and evaluates `false`, whereas `if (flag)` fails to compile.",
                exerciseStarterCode = """
                    fun isConfirmed(flag: Boolean?): Boolean = TODO()
                """,
                exerciseHint = "Kotlin requires strict non-null `Boolean` inside `if (...)`, so write `flag == true`.",
                exerciseSolution = """
                    fun isConfirmed(flag: Boolean?): Boolean = flag == true

                    fun main() {
                        println("null -> ${'$'}{isConfirmed(null)}, false -> ${'$'}{isConfirmed(false)}, true -> ${'$'}{isConfirmed(true)}")
                    }
                """,
                miniProject = "Practical Program 10 (Robust Form Validation): Add password strength checks (at least 1 digit & 1 uppercase character) and expose a helper returning per-field `String?` error text directly for Compose `OutlinedTextField(supportingText = ...)`.",
                summary = listOf(
                    "Prefer `val` + non-null defaults + `by lazy` over `lateinit var` and nullable fields where applicable.",
                    "On `Boolean?`, compare `flag == true` or `flag != true` cleanly.",
                    "Validate forms at boundaries once and construct strictly typed domain outputs.",
                ),
                references = listOf(
                    "Kotlin Docs: Coding Conventions & Null Safety Best Practices",
                ),
                topics = listOf(
                    "`by lazy` vs `lateinit`" to "Preventing `UninitializedPropertyAccessException`.",
                    "Golden Null Rules & `Boolean?`" to "Writing `== true` on nullable booleans cleanly.",
                    "Practical Program 10" to "End-to-end `RobustFormValidationProgram`.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Which condition compiles cleanly and evaluates `false` when `accepted: Boolean?` is `null` or `false`?",
                        options = listOf("if (accepted)", "if (!accepted)", "if (accepted == true)", "if (accepted ?: true)"),
                        correctIndices = setOf(2),
                        explanation = "Kotlin requires strict non-null `Boolean` for `if (x)`, making `accepted == true` the clean idiom for `Boolean?`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "Why does `lateinit var count: Int` fail to compile?",
                        options = listOf(
                            "`lateinit` is forbidden on nullable types AND on primitive types (`Int`, `Double`, `Boolean`, etc.)",
                            "`Int` must be `val`",
                            "`lateinit` requires `private`",
                            "`lateinit` works only on `String`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Primitive fields have no `null` sentinel value in bytecode to detect uninitialized state.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `by lazy { ... }` works with both primitive `Int` and object `Regex` types while preventing `UninitializedPropertyAccessException`.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! `lazy` supports all non-null and nullable types cleanly.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all practices recommended for production Kotlin teams:",
                        options = listOf(
                            "Zero `!!` in app/UI code",
                            "Use `emptyList()` instead of nullable `List<T>?` in UI state",
                            "Push null validation to JSON/DB/Form boundaries",
                            "Make every DTO & domain field `lateinit var`",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Spreading `lateinit var` trades compile-time null checks for runtime `UninitializedPropertyAccessException` crashes.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "In `RegistrationValidator.validate(draft)`, why return `errors.toMap()` instead of `errors`?",
                        options = listOf(
                            "Returns an unaliased read-only snapshot `Map<String, String>` preventing external mutation",
                            "Sorts error keys alphabetically",
                            "Removes blank messages",
                            "Converts keys to `Int`",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Defensive copying cleanly isolates internal mutable builders from callers.",
                    ),
                ),
                previousLessonId = "kt-lesson-260",
                nextLessonId = "kt-lesson-262",
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 29,
            title = "Null Safety Best Practices",
            description = "Consolidate lateinit vs lazy, Boolean? checks, and build Practical Program 10: Robust Form Validation.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }

    private fun module30(): CourseModule {
        val modId = "kt-level-10-module-30"
        val lesson = LessonContentBuilder.build(
            AuthoredLessonSpec(
                id = "kt-lesson-262",
                moduleId = modId,
                orderIndex = 30,
                title = "Designing Null-Safe Kotlin APIs",
                shortDescription = "Capstone synthesis: design ergonomic, null-safe public libraries combining `sealed` outcomes, non-null generics `<T : Any>`, `Result`, explicit annotations, and zero NPE guarantees.",
                difficulty = DifficultyTier.INTERMEDIATE,
                estimatedMinutes = 16,
                objectives = listOf(
                    "Choose cleanly among the 4 return-type strategies for absence/failure: `T?` (simple expected absence), `emptyList()` (collections), `Result<T>` (single error channel), and `sealed interface` (rich domain states).",
                    "Design fluent Kotlin APIs with named parameters, sensible non-null defaults, and strict invariants.",
                    "Synthesize Level 7–10 mastery into production-ready Kotlin modules ready for Level 11+.",
                ),
                introduction = """
                    You've mastered Kotlin's entire type system—from `Nothing`, `Unit`, `Any`, and `Any?` to smart-cast data-flow analysis, platform boundaries, and sealed data modeling.
                    
                    For the Level 10 Capstone, let's bring everything together as an API architect: choosing the *exact* return-type contract so callers using your library write clean, safe Kotlin effortlessly without fighting nulls or catching surprises!
                """,
                theory = """
                    **The API Architect's Return-Type Guide**
                    1. **`T?` (Nullable Return)**: Best when *not found* is the ONLY non-value case and callers need zero explanation (`findUserById(id): User?`, `toIntOrNull()`).
                    2. **`List<T>` / `Set<T>` (`emptyList()`)**: Collections should almost *never* be `List<T>?`—empty already expresses 0 items!
                    3. **`Result<T>`**: Good when callers want success `T` OR an arbitrary `Throwable` with `getOrElse` / `fold`.
                    4. **`sealed interface Outcome`**: **Gold Standard** for business use cases (`CheckoutResult.Authorized`, `OutOfStock(sku)`, `PaymentDeclined(reason)`)—rich context, non-null per branch, exhaustive `when`!

                    **Public API Checklist**
                    • Explicit return types on all public functions (`explicitApi()` friendly!).
                    • `<T : Any>` on generic stores/wrappers forbidding `null` payloads.
                    • Zero `!!` or leaked `T!` Java platform types anywhere in public signatures.
                """,
                definitions = listOf(
                    "Return-Type Contract" to "Deliberate choice among `T?`, `emptyList()`, `Result<T>`, and `sealed interface` communicating exact success/absence/failure semantics.",
                    "Exhaustive Domain Outcome" to "Sealed hierarchy encoding domain-specific failure payloads with compiler-verified caller handling.",
                ),
                syntax = """
                    sealed interface LookupOutcome<out T : Any> {
                        data class Found<out T : Any>(val item: T) : LookupOutcome<T>
                        data object NotFound : LookupOutcome<Nothing>
                        data class InvalidInput(val field: String, val reason: String) : LookupOutcome<Nothing>
                    }
                """,
                syntaxSymbols = listOf(
                    "T? vs emptyList()" to "Scalar lookup absence vs zero-element collection.",
                    "sealed interface Outcome<out T : Any>" to "Rich, non-null, exhaustive business return contract.",
                ),
                codeTitle = "Level 10 Capstone — Designing a Null-Safe Catalog Query API",
                filePath = "src/main/kotlin/level10/m30/NullSafeApiDesignCapstone.kt",
                projectSetupNotes = "Pure Kotlin Level 10 Capstone uniting `sealed interface`, `<T : Any>`, `Nothing`, safe parsing, and immutable collections.",
                sourceCode = """
                    package level10.m30

                    data class CourseSummary(val id: String, val title: String, val level: Int)

                    sealed interface CatalogQueryResult<out T : Any> {
                        data class Found<out T : Any>(val value: T) : CatalogQueryResult<T>
                        data class NotFound(val searchedId: String) : CatalogQueryResult<Nothing>
                        data class InvalidQuery(val reason: String) : CatalogQueryResult<Nothing>
                    }

                    class NullSafeCatalogApi<T : Any>(
                        items: List<T>,
                        private val idSelector: (T) -> String,
                        private val tagSelector: (T) -> Set<String> = { emptySet() },
                    ) {
                        // O(1) immutable snapshot index keyed by trimmed lowercase ID
                        private val indexById: Map<String, T> = items.associateBy { idSelector(it).trim().lowercase() }

                        // Explicit return type: sealed outcome for rich caller handling
                        fun findStrict(rawId: String?): CatalogQueryResult<T> {
                            val cleanId = rawId?.trim()?.lowercase()?.takeIf { it.isNotEmpty() }
                                ?: return CatalogQueryResult.InvalidQuery("Course ID must not be null or blank")

                            val hit = indexById[cleanId]
                                ?: return CatalogQueryResult.NotFound(cleanId)

                            return CatalogQueryResult.Found(hit)
                        }

                        // Explicit return type: simple nullable T? when caller only wants present/absent
                        fun findOrNull(rawId: String?): T? =
                            rawId?.trim()?.lowercase()?.takeIf { it.isNotEmpty() }?.let { indexById[it] }

                        // Collections never return List<T>?: return emptyList() when tag matches nothing
                        fun filterByTag(rawTag: String?): List<T> {
                            val cleanTag = rawTag?.trim()?.lowercase()?.takeIf { it.isNotEmpty() } ?: return emptyList()
                            return indexById.values.filter { item ->
                                tagSelector(item).any { it.equals(cleanTag, ignoreCase = true) }
                            }
                        }
                    }

                    fun main() {
                        val api = NullSafeCatalogApi(
                            items = listOf(
                                CourseSummary("kt-09", "Collections & DSA", 9),
                                CourseSummary("kt-10", "Null Safety & Types", 10)
                            ),
                            idSelector = { it.id },
                            tagSelector = { setOf("kotlin", "level-${'$'}{it.level}") }
                        )

                        listOf(" KT-10 ", "   ", null, "kt-99").forEach { query ->
                            val outcome = when (val res = api.findStrict(query)) {
                                is CatalogQueryResult.Found -> "FOUND: ${'$'}{res.value.title}"
                                is CatalogQueryResult.NotFound -> "NOT_FOUND: ${'$'}{res.searchedId}"
                                is CatalogQueryResult.InvalidQuery -> "INVALID: ${'$'}{res.reason}"
                            }
                            println("findStrict('${'$'}query') -> ${'$'}outcome")
                        }

                        println("findOrNull('kt-09') : ${'$'}{api.findOrNull("kt-09")?.title}")
                        println("filterByTag(null)   : ${'$'}{api.filterByTag(null)}")
                        println("filterByTag('kotlin'): ${'$'}{api.filterByTag("kotlin").map { it.id }}")
                    }
                """,
                lineByLine = listOf(
                    "Constrain `NullSafeCatalogApi<T : Any>` and `CatalogQueryResult<out T : Any>` so null items are rejected at compile time.",
                    "Offer both `findStrict(rawId: String?)` returning a rich `sealed` outcome AND `findOrNull(rawId: String?): T?` for simple lookups.",
                    "Ensure `filterByTag(rawTag: String?): List<T>` returns non-null `emptyList()` on null/blank/missing tags.",
                    "Demonstrate exhaustive `when (val res = api.findStrict(query))` handling valid, missing, null, and blank queries with zero NPE risk.",
                ),
                expectedOutput = """
                    findStrict(' KT-10 ') -> FOUND: Null Safety & Types
                    findStrict('   ') -> INVALID: Course ID must not be null or blank
                    findStrict('null') -> INVALID: Course ID must not be null or blank
                    findStrict('kt-99') -> NOT_FOUND: kt-99
                    findOrNull('kt-09') : Collections & DSA
                    filterByTag(null)   : []
                    filterByTag('kotlin'): [kt-09, kt-10]
                """,
                androidExample = """
                    // Production UseCase / Repository interface combining clean sealed outcomes + non-null Collections
                """,
                realWorldUseCase = "Level 10 Capstone: showcases how modern Android, KMP, and Ktor SDKs eliminate null bugs by design.",
                commonMistakes = listOf(
                    "Returning `List<Course>?` when returning `emptyList()` handles absence cleanly.",
                    "Using `Boolean` or `null` when callers actually need to know *why* lookup failed (`InvalidQuery` vs `NotFound`).",
                ),
                debuggingGuide = listOf(
                    "If callers of your API keep writing defensive `?.` chains or `!!` assertions, audit your return types—replace `Any`/`List?`/flag-bags with `<T : Any>`, `emptyList()`, or `sealed interface`.",
                ),
                exerciseTitle = "Extend NullSafeCatalogApi With Batch Lookup",
                exercisePrompt = "Add `findMany(ids: List<String?>?): List<T>` reusing `findOrNull` and `mapNotNull` so null batches, null elements, and missing IDs are all handled smoothly.",
                exerciseStarterCode = """
                    fun <T : Any> NullSafeCatalogApi<T>.findMany(ids: List<String?>?): List<T> = TODO()
                """,
                exerciseHint = "Return `ids.orEmpty().mapNotNull { findOrNull(it) }`.",
                exerciseSolution = """
                    fun <T : Any> NullSafeCatalogApi<T>.findMany(ids: List<String?>?): List<T> =
                        ids.orEmpty().mapNotNull { findOrNull(it) }

                    fun main() {
                        val api = NullSafeCatalogApi(
                            items = listOf(CourseSummary("kt-09", "Collections", 9)),
                            idSelector = { it.id }
                        )
                        println(api.findMany(listOf("kt-09", null, "missing")))
                    }
                """,
                miniProject = null,
                summary = listOf(
                    "Choose `T?` for simple expected absence, `emptyList()` for collections, `Result<T>` for throwable capture, and `sealed interface` for rich domain outcomes.",
                    "Use `<T : Any>`, explicit public return annotations, zero `!!`, and isolated boundary mappers.",
                    "Congratulations—you have completed Level 10 and Batch 4 (Advanced OOP, Collections & DSA, and Kotlin Null Safety / Type System)!",
                ),
                references = listOf(
                    "Kotlin Docs: Coding Conventions, Null Safety & Explicit API Mode",
                    "Next Batch Preview: Level 11 — Advanced Kotlin (Operators, Infix, Value Classes)",
                ),
                topics = listOf(
                    "API Contract Selection" to "`T?`, `emptyList()`, `Result<T>`, vs `sealed interface`.",
                    "Level 10 Capstone" to "Architecting a complete null-safe query SDK.",
                ),
                quizQuestions = listOf(
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When should a Kotlin API return `List<Course>` (returning `emptyList()`) instead of `List<Course>?`?",
                        options = listOf(
                            "Almost always—`emptyList()` already represents zero matching items without forcing null checks",
                            "Never; `null` saves memory",
                            "Only when `List` has > 10 items",
                            "Only on Android",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Returning `emptyList()` prevents callers from needing both `== null` and `isEmpty()` checks.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.SINGLE_CHOICE_MCQ,
                        question = "When is a `sealed interface Outcome` clearly superior to returning plain `T?`?",
                        options = listOf(
                            "When callers must distinguish different failure reasons (`InvalidInput` vs `NotFound` vs `Unauthorized`)",
                            "When the only failure mode is simple absence (`Map.get`)",
                            "When returning a single `Int` count",
                            "When `Outcome` has no fields",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Plain `null` conveys only one reason (`absent`), whereas sealed types carry distinct typed states and error metadata.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.TRUE_FALSE,
                        question = "True or False: `findOrNull(null)` and `filterByTag(null)` in `NullSafeCatalogApi` both handle `null` inputs gracefully without throwing exceptions.",
                        options = listOf("True", "False"),
                        correctIndices = setOf(0),
                        explanation = "True! Both return safe empty representations (`null` and `emptyList()`) on null/blank arguments.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.MULTIPLE_CHOICE,
                        question = "Select all hallmarks of a well-designed null-safe Kotlin API:",
                        options = listOf(
                            "Explicit public return types preventing platform-type `T!` leaks",
                            "`<T : Any>` bounds when containers disallow `null`",
                            "Sealed domain outcomes for multi-reason failure handling",
                            "Requiring callers to write `!!` to unwrap every property",
                        ),
                        correctIndices = setOf(0, 1, 2),
                        explanation = "Good APIs eliminate caller need for `!!`.",
                    ),
                    QuizQuestionSpec(
                        type = QuizQuestionType.CODE_UNDERSTANDING,
                        question = "Why does `NullSafeCatalogApi` also provide `findStrict` alongside `findOrNull`?",
                        options = listOf(
                            "UI/use-case callers needing validation errors use `findStrict`, while simple filter callers enjoy concise `findOrNull`",
                            "`findOrNull` throws on `null`",
                            "`findStrict` converts items to `String`",
                            "Kotlin requires two methods per class",
                        ),
                        correctIndices = setOf(0),
                        explanation = "Offering both strict diagnostic outcome and concise `OrNull` lookup serves distinct caller ergonomics cleanly.",
                    ),
                ),
                previousLessonId = "kt-lesson-261",
                nextLessonId = null,
            ),
        )
        return CourseModule(
            id = modId,
            levelId = "kt-level-10",
            orderIndex = 30,
            title = "Designing Null-Safe Kotlin APIs",
            description = "Level 10 Capstone: architect production APIs combining sealed outcomes, <T : Any>, emptyList(), and zero NPEs.",
            status = ContentAvailabilityStatus.ACTIVE,
            lessons = listOf(lesson),
        )
    }
}
