package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
expect fun SystemAppearance(
    statusBarColor: Color,
    navigationBarColor: Color? = null,
    useDarkStatusBarIcons: Boolean,
    useDarkNavigationBarIcons: Boolean? = null
)