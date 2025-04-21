package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.material.CheckboxColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme // Ensure AppTheme is imported

@Composable
fun AppThemeProvider(
    content: @Composable () -> Unit
) {
    // Retrieve the actual CheckboxColors instance within a Composable context
    val checkboxColors = AppTheme.checkboxColors

    CompositionLocalProvider(
        LocalColors provides AppTheme.Colors,
        LocalTypography provides AppTheme.Typography,
        LocalShapes provides AppTheme.Shapes,
        LocalAppCheckboxColors provides checkboxColors, // Provide the checkbox colors
        content = content
    )
}

// CompositionLocal
val LocalColors = staticCompositionLocalOf { AppTheme.Colors }
val LocalTypography = staticCompositionLocalOf { AppTheme.Typography }
val LocalShapes = staticCompositionLocalOf { AppTheme.Shapes }

// CompositionLocal for CheckboxColors
val LocalAppCheckboxColors = staticCompositionLocalOf<CheckboxColors> {
    // Provide a default or error if not supplied by the Provider
    error("No CheckboxColors provided. Did you forget to wrap your top-level content in AppThemeProvider?")
}

// Optional: Add an easy accessor like MaterialTheme
//val AppTheme.CheckboxColors:
//    @Composable
//    @ReadOnlyComposable
//    get() = LocalAppCheckboxColors.current