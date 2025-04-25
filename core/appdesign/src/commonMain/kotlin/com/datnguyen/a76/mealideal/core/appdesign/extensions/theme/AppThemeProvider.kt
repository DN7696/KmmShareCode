package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

@Composable
fun AppThemeProvider(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalColors provides AppTheme.Colors,
        LocalTypography provides AppTheme.Typography,
        LocalShapes provides AppTheme.Shapes,
        content = {
            SystemAppearance(
                systemBarColor = AppTheme.Colors.background,
                content = content
            )
        }
    )
}

// CompositionLocal
val LocalColors = staticCompositionLocalOf { AppTheme.Colors }
val LocalTypography = staticCompositionLocalOf { AppTheme.Typography }
val LocalShapes = staticCompositionLocalOf { AppTheme.Shapes }
