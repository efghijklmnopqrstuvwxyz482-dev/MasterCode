package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

enum class ThemePreference {
    DARK,
    LIGHT,
    SYSTEM,
}

@Immutable
data class AcademyExtendedColors(
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val codeSurface: Color,
    val codeBorder: Color,
    val accentIndigo: Color,
    val accentViolet: Color,
    val accentSky: Color,
)

private val DarkExtendedColors = AcademyExtendedColors(
    success = Emerald400,
    successContainer = Emerald950,
    onSuccessContainer = Emerald400,
    warning = Amber400,
    codeSurface = Color(0xFF0A101F),
    codeBorder = CharcoalOutlineDark,
    accentIndigo = Indigo400,
    accentViolet = Violet400,
    accentSky = SkyBlue400,
)

private val LightExtendedColors = AcademyExtendedColors(
    success = Emerald700,
    successContainer = Color(0xFFD1FAE5),
    onSuccessContainer = Color(0xFF065F46),
    warning = Amber700,
    codeSurface = Color(0xFF0F172A),
    codeBorder = LightOutline,
    accentIndigo = Indigo600,
    accentViolet = Violet600,
    accentSky = SkyBlue600,
)

val LocalAcademyColors = staticCompositionLocalOf { DarkExtendedColors }

private val DarkColorScheme = darkColorScheme(
    primary = Indigo400,
    onPrimary = Color(0xFF0B1026),
    primaryContainer = Indigo900,
    onPrimaryContainer = Color(0xFFE0E7FF),
    secondary = Violet400,
    onSecondary = Color(0xFF1A0B3B),
    secondaryContainer = Violet900,
    onSecondaryContainer = Color(0xFFEDE9FE),
    tertiary = SkyBlue400,
    onTertiary = Color(0xFF042233),
    tertiaryContainer = SkyBlue950,
    onTertiaryContainer = Color(0xFFE0F2FE),
    background = Navy950,
    onBackground = TextPrimaryDark,
    surface = Navy900,
    onSurface = TextPrimaryDark,
    surfaceVariant = CharcoalNavy800,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainerLowest = Navy950,
    surfaceContainerLow = Navy900,
    surfaceContainer = CharcoalNavy850,
    surfaceContainerHigh = CharcoalNavy800,
    surfaceContainerHighest = CharcoalSlate700,
    outline = CharcoalOutlineDark,
    outlineVariant = CharcoalOutlineVariantDark,
    error = Coral400,
    onError = Color(0xFF450A0A),
)

private val LightColorScheme = lightColorScheme(
    primary = Indigo600,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0E7FF),
    onPrimaryContainer = Color(0xFF1E1B4B),
    secondary = Violet600,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEDE9FE),
    onSecondaryContainer = Color(0xFF2E1065),
    tertiary = SkyBlue600,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE0F2FE),
    onTertiaryContainer = Color(0xFF0C4A6E),
    background = LightBackground,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    surfaceContainerLowest = LightSurface,
    surfaceContainerLow = LightBackground,
    surfaceContainer = LightSurfaceContainer,
    surfaceContainerHigh = LightSurfaceContainerHigh,
    surfaceContainerHighest = Color(0xFFD5DFEF),
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    error = Coral700,
    onError = Color.White,
)

@Composable
fun CodeMasterAcademyTheme(
    themePreference: ThemePreference = ThemePreference.DARK,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themePreference) {
        ThemePreference.DARK -> true
        ThemePreference.LIGHT -> false
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
    }

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalAcademyColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = CodeMasterTypography,
            shapes = CodeMasterShapes,
            content = content,
        )
    }
}
