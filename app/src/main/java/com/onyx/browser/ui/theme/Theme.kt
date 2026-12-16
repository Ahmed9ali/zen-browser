package com.onyx.browser.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = OnyxPrimary,
    onPrimary = OnyxOnPrimary,
    primaryContainer = OnyxPrimaryVariant,
    onPrimaryContainer = OnyxOnPrimary,
    secondary = OnyxPrimary,
    onSecondary = OnyxOnPrimary,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkOutline,
    surfaceTint = Color.Transparent
)

private val AmoledColorScheme = darkColorScheme(
    primary = OnyxPrimary,
    onPrimary = OnyxOnPrimary,
    primaryContainer = OnyxPrimaryVariant,
    onPrimaryContainer = OnyxOnPrimary,
    secondary = OnyxPrimary,
    onSecondary = OnyxOnPrimary,
    background = AmoledBackground,
    onBackground = DarkTextPrimary,
    surface = AmoledSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = AmoledSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = AmoledOutline,
    surfaceTint = Color.Transparent
)

private val LightColorScheme = lightColorScheme(
    primary = OnyxPrimary,
    onPrimary = OnyxOnPrimary,
    primaryContainer = OnyxPrimaryVariant,
    onPrimaryContainer = OnyxOnPrimary,
    secondary = OnyxPrimary,
    onSecondary = OnyxOnPrimary,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = LightOutline,
    surfaceTint = Color.Transparent
)

/**
 * Material 3 Expressive app theme.
 *
 * Applies the Expressive corner system via [OnyxShapes] so every Material 3 component renders
 * with the Material 3 Expressive shape language.
 */
@Composable
fun OnyxTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isAmoled: Boolean = false,
    dynamicColor: Boolean = false,
    accentColor: Color? = null,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val effectiveAccent = accentColor ?: androidx.compose.runtime.remember(context) {
        try {
            Color(AccentColorManager.getAccentColor(context))
        } catch (_: Exception) {
            OnyxPrimary
        }
    }

    val baseScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        isAmoled && darkTheme -> AmoledColorScheme
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val colorScheme = baseScheme.copy(
        primary = effectiveAccent,
        secondary = effectiveAccent,
        primaryContainer = effectiveAccent.copy(alpha = 0.2f),
        surfaceTint = Color.Transparent
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = OnyxShapes,
        typography = OnyxTypography,
        content = content
    )
}
