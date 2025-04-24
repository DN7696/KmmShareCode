package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import android.app.Activity
import android.content.Context
import android.os.Build
import android.view.View
import android.view.WindowInsetsController
import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
actual fun SystemAppearance(
    statusBarColor: Color,
    navigationBarColor: Color?,
    useDarkStatusBarIcons: Boolean,
    useDarkNavigationBarIcons: Boolean?
) {

    val view = LocalView.current
    val context = LocalContext.current

    DisposableEffect(useDarkStatusBarIcons, useDarkNavigationBarIcons) {
        val window = (context as Activity).window
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.R) {
            // Android 11 (API 30) và cao hơn - sử dụng WindowInsetsController
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = useDarkStatusBarIcons
            if (useDarkNavigationBarIcons != null) {
                controller.isAppearanceLightNavigationBars = useDarkNavigationBarIcons
            }
        } else {
            // Android 11 (API 30) và thấp hơn - sử dụng phương thức cũ
            // Status bar
            @Suppress("DEPRECATION")
            if (useDarkStatusBarIcons) {
                window.decorView.systemUiVisibility = window.decorView.systemUiVisibility or
                        View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            } else {
                window.decorView.systemUiVisibility = window.decorView.systemUiVisibility and
                        View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()
            }

            // Navigation bar
            if (useDarkNavigationBarIcons != null) {
                @Suppress("DEPRECATION")
                if (useDarkNavigationBarIcons) {
                    window.decorView.systemUiVisibility = window.decorView.systemUiVisibility or
                            View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
                } else {
                    window.decorView.systemUiVisibility = window.decorView.systemUiVisibility and
                            View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR.inv()
                }
            }

            // Đặt màu cho status bar và navigation bar
            @Suppress("DEPRECATION")
            window.statusBarColor = statusBarColor.toArgb()
            if (navigationBarColor != null) {
                @Suppress("DEPRECATION")
                window.navigationBarColor = navigationBarColor.toArgb()
            }
        }

        onDispose {}
    }
}