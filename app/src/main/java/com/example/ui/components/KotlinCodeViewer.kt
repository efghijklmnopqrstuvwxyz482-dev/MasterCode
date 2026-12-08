package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CodeFontFamily
import com.example.ui.theme.LocalAcademyColors
import kotlinx.coroutines.delay

private val KOTLIN_KEYWORDS = setOf(
    "abstract", "actual", "annotation", "as", "break", "by", "catch", "class",
    "companion", "const", "constructor", "continue", "crossinline", "data", "do",
    "else", "enum", "expect", "false", "final", "finally", "for", "fun", "if",
    "import", "in", "infix", "init", "inline", "inner", "interface", "internal",
    "is", "lateinit", "noinline", "null", "object", "open", "operator", "out",
    "override", "package", "private", "protected", "public", "reified", "return",
    "sealed", "super", "suspend", "tailrec", "this", "throw", "true", "try",
    "typealias", "val", "var", "vararg", "when", "where", "while",
)

private val CODE_DEFAULT_COLOR = Color(0xFFE2E8F0)
private val CODE_KEYWORD_COLOR = Color(0xFFC084FC)
private val CODE_STRING_COLOR = Color(0xFF6EE7B7)
private val CODE_COMMENT_COLOR = Color(0xFF94A3B8)
private val CODE_TYPE_COLOR = Color(0xFF38BDF8)
private val CODE_NUMBER_COLOR = Color(0xFFFBBF24)
private val CODE_ANNOTATION_COLOR = Color(0xFFF472B6)

fun highlightKotlinCode(source: String): AnnotatedString {
    val trimmed = source.trimEnd()
    return buildAnnotatedString {
        append(trimmed)
        addStyle(SpanStyle(color = CODE_DEFAULT_COLOR), 0, trimmed.length)

        var i = 0
        val n = trimmed.length
        while (i < n) {
            val ch = trimmed[i]
            when {
                // Single-line comment
                ch == '/' && i + 1 < n && trimmed[i + 1] == '/' -> {
                    val end = trimmed.indexOf('\n', i).let { if (it == -1) n else it }
                    addStyle(
                        SpanStyle(color = CODE_COMMENT_COLOR, fontStyle = FontStyle.Italic),
                        i,
                        end,
                    )
                    i = end
                }
                // Block comment
                ch == '/' && i + 1 < n && trimmed[i + 1] == '*' -> {
                    val close = trimmed.indexOf("*/", i + 2)
                    val end = if (close == -1) n else close + 2
                    addStyle(
                        SpanStyle(color = CODE_COMMENT_COLOR, fontStyle = FontStyle.Italic),
                        i,
                        end,
                    )
                    i = end
                }
                // Triple-quoted raw string
                trimmed.startsWith("\"\"\"", i) -> {
                    val close = trimmed.indexOf("\"\"\"", i + 3)
                    val end = if (close == -1) n else close + 3
                    addStyle(SpanStyle(color = CODE_STRING_COLOR), i, end)
                    i = end
                }
                // Standard string literal
                ch == '"' -> {
                    var j = i + 1
                    while (j < n) {
                        if (trimmed[j] == '\\') {
                            j += 2
                        } else if (trimmed[j] == '"' || trimmed[j] == '\n') {
                            if (trimmed[j] == '"') j++
                            break
                        } else {
                            j++
                        }
                    }
                    addStyle(SpanStyle(color = CODE_STRING_COLOR), i, j.coerceAtMost(n))
                    i = j
                }
                // Char literal
                ch == '\'' -> {
                    var j = i + 1
                    while (j < n && trimmed[j] != '\n') {
                        if (trimmed[j] == '\\') {
                            j += 2
                        } else if (trimmed[j] == '\'') {
                            j++
                            break
                        } else {
                            j++
                        }
                    }
                    addStyle(SpanStyle(color = CODE_STRING_COLOR), i, j.coerceAtMost(n))
                    i = j
                }
                // Annotation
                ch == '@' -> {
                    var j = i + 1
                    while (j < n && (trimmed[j].isLetterOrDigit() || trimmed[j] == '_')) {
                        j++
                    }
                    addStyle(SpanStyle(color = CODE_ANNOTATION_COLOR), i, j)
                    i = j
                }
                // Numbers
                ch.isDigit() -> {
                    var j = i + 1
                    while (j < n && (trimmed[j].isLetterOrDigit() || trimmed[j] == '.' || trimmed[j] == '_')) {
                        j++
                    }
                    addStyle(SpanStyle(color = CODE_NUMBER_COLOR), i, j)
                    i = j
                }
                // Identifiers / Keywords / Types
                ch.isLetter() || ch == '_' -> {
                    var j = i + 1
                    while (j < n && (trimmed[j].isLetterOrDigit() || trimmed[j] == '_')) {
                        j++
                    }
                    val token = trimmed.substring(i, j)
                    when {
                        token in KOTLIN_KEYWORDS -> {
                            addStyle(
                                SpanStyle(color = CODE_KEYWORD_COLOR, fontWeight = FontWeight.SemiBold),
                                i,
                                j,
                            )
                        }
                        token.first().isUpperCase() -> {
                            addStyle(SpanStyle(color = CODE_TYPE_COLOR), i, j)
                        }
                    }
                    i = j
                }
                else -> i++
            }
        }
    }
}

@Composable
fun KotlinCodeViewer(
    code: String,
    title: String? = null,
    filePath: String? = null,
    showLineNumbers: Boolean = true,
    fontScale: Float = 1f,
    modifier: Modifier = Modifier,
) {
    val academyColors = LocalAcademyColors.current
    @Suppress("DEPRECATION")
    val clipboardManager = LocalClipboardManager.current
    var copied by remember(code) { mutableStateOf(false) }

    LaunchedEffect(copied) {
        if (copied) {
            delay(1800)
            copied = false
        }
    }

    val trimmedCode = remember(code) { code.trimEnd() }
    val highlighted = remember(trimmedCode) { highlightKotlinCode(trimmedCode) }
    val lineCount = remember(trimmedCode) { trimmedCode.lines().size.coerceAtLeast(1) }
    val codeFontSize = (13f * fontScale).sp
    val lineHeight = (20f * fontScale).sp

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("kotlin_code_viewer"),
        shape = RoundedCornerShape(12.dp),
        color = academyColors.codeSurface,
        border = BorderStroke(1.dp, academyColors.codeBorder),
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF111A2E))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Code,
                        contentDescription = null,
                        tint = academyColors.accentSky,
                        modifier = Modifier.size(16.dp),
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        Text(
                            text = title ?: "Kotlin",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (!filePath.isNullOrBlank()) {
                            Text(
                                text = filePath,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = CodeFontFamily,
                                ),
                                color = Color(0xFF94A3B8),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }

                TextButton(
                    onClick = {
                        clipboardManager.setText(AnnotatedString(trimmedCode))
                        copied = true
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("copy_code_button"),
                ) {
                    Icon(
                        imageVector = if (copied) Icons.Filled.Check else Icons.Filled.ContentCopy,
                        contentDescription = if (copied) "Copied code" else "Copy code",
                        tint = if (copied) academyColors.success else academyColors.accentSky,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (copied) "Copied" else "Copy",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (copied) academyColors.success else academyColors.accentSky,
                    )
                }
            }

            HorizontalDivider(color = academyColors.codeBorder)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(12.dp),
                verticalAlignment = Alignment.Top,
            ) {
                if (showLineNumbers) {
                    val lineNumbersText = remember(lineCount) {
                        (1..lineCount).joinToString("\n") { "%2d".format(it) }
                    }
                    Text(
                        text = lineNumbersText,
                        fontFamily = CodeFontFamily,
                        fontSize = codeFontSize,
                        lineHeight = lineHeight,
                        color = Color(0xFF64748B),
                        modifier = Modifier.padding(end = 12.dp),
                    )
                }
                Text(
                    text = highlighted,
                    fontFamily = CodeFontFamily,
                    fontSize = codeFontSize,
                    lineHeight = lineHeight,
                )
            }
        }
    }
}
