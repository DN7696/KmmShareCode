package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.SideEffect
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
actual fun SystemAppearance(
    statusBarColor: Color,
    navigationBarColor: Color?,
    useDarkStatusBarIcons: Boolean,
    useDarkNavigationBarIcons: Boolean?
) {
    val systemUiController = rememberSystemUiController()

    SideEffect {
        systemUiController.setStatusBarColor(
            color = statusBarColor,
            darkIcons = useDarkStatusBarIcons
        )
        if (navigationBarColor != null && useDarkNavigationBarIcons != null) {
            systemUiController.setNavigationBarColor(
                color = navigationBarColor,
                darkIcons = useDarkNavigationBarIcons
            )
        }
    }
}