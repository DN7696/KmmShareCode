package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.CheckboxColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppTheme

@Composable
fun AppThemeProvider(
    content: @Composable () -> Unit
) {
    val colors = AppTheme.Colors

    val statusBarColor = colors.primary
    // Xác định icon tối hay sáng dựa trên độ sáng màu nền status bar
    val useDarkIcons = statusBarColor.luminance() > 0.5f

    SystemAppearance(
        statusBarColor = statusBarColor,
        useDarkStatusBarIcons = useDarkIcons,
         navigationBarColor = statusBarColor,
         useDarkNavigationBarIcons = useDarkIcons
    )
    CompositionLocalProvider(
        LocalColors provides AppTheme.Colors,
        LocalTypography provides AppTheme.Typography,
        LocalShapes provides AppTheme.Shapes,
        content = content
    )
}

// CompositionLocal
val LocalColors = staticCompositionLocalOf { AppTheme.Colors }
val LocalTypography = staticCompositionLocalOf { AppTheme.Typography }
val LocalShapes = staticCompositionLocalOf { AppTheme.Shapes }
