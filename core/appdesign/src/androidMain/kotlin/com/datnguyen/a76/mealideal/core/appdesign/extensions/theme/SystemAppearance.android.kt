package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Build
import android.telecom.Call.Details.can
import android.util.Log
import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat

/**
 * Handle ở đây là static way -> change theme tắt app mở lại thì ok
 *
 * Nhưng nếu đang mở app mà change theme -> moko sẽ k kịp update color -> error
 *
 * Riêng với android phải listen config change và recreate act lại trong AndroidRootCompose
 *
 * Ios không bị issue này
 */
@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
actual fun SystemAppearance(
    systemBarColor: Color,
    content: @Composable () -> Unit
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        Log.d("WindowInsets", "Original: $innerPadding")
        Log.d("WindowInsets", "Orientation: ${LocalConfiguration.current.orientation}")
        Log.d("WindowInsets", "Has cutout: ${hasInsetCutout()}")

        val adjustedPadding = getOrientationAndCutoutAwarePadding(innerPadding)
        Log.d("WindowInsets", "Adjusted: $adjustedPadding")

        Box(modifier = Modifier.background(systemBarColor).padding(adjustedPadding)) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                HandleSystemBarForAndroidBellow15(
                    systemBarColor,
                    content
                )
            } else {
                HandleSystemBarForAndroidFrom15(
                    systemBarColor,
                    content
                )
            }
        }
    }
}

/**
 * Api mới từ android 15
 *
 * Ta phải handle riêng biệt 2 phần
 *
 * 1. Để vẽ màu bg -> dùng drawColorBackgroundForSystemBarsInAndroidFrom15
 * 2. để cho icon dark/light -> dùng isAppearanceLightStatusBars/isAppearanceLightNavigationBars
 *
 */
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
private fun HandleSystemBarForAndroidFrom15(
    systemBarColor: Color,
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    val context = LocalContext.current

    // Ob biến này để detect case change theme trong khi app đang mở+ ket hop code trong AndroidRootCompose
    val currentThemeMode = isSystemInDarkTheme()

    // Code handle icon dark/light adaptive
    DisposableEffect(currentThemeMode, systemBarColor) {
        val window = (context as Activity).window
        // Xác định icon tối hay sáng dựa trên độ sáng màu nền status bar
        val useDarkIcons = systemBarColor.luminance() > 0.5f

        val wic = WindowInsetsControllerCompat(window, view)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        wic.isAppearanceLightStatusBars = useDarkIcons
        wic.isAppearanceLightNavigationBars = useDarkIcons

        onDispose {}
    }

    // Code ve color bg = modifier ext
//     Update: tu khi chuyen qua Edge to Edge
//     Commit ae2cc77f thi khong can code draw bg drawColorBackgroundForSystemBarsInAndroidFrom15() nay nua
//    vi bg se co color cua screen (dang full screen)
    // Nhuwng van keep code mau cua icon ben tren
//    Box(
//        modifier = Modifier.drawColorBackgroundForSystemBarsInAndroidFrom15(
//            systemBarColor = systemBarColor
//        )
//    ) {
//        content()
//    }

    content()
}

/**
 * Cách này sẽ apply cho <15
 * 1. Thực chất func này work với cả >=15, ít nhất là tới 16 latest tại time test vẫn work. Tuy nhiên
 * nó đã deprecated từ 15 -> ta sẽ dùng api mới cho >=15
 *
 * 2. Cách này sẽ apply đồng thời cả bg color và icon color luôn
 *
 * 3. Còn với handle từ 15 ta sẽ có 2 logic riêng biệt (check handleSystemBarForAndroidFrom15)
 * - 1 logic handle màu bg
 * - 1 logic handle icon dark hay light
 */
@SuppressLint("LocalContextConfigurationRead")
@Composable
private fun HandleSystemBarForAndroidBellow15(
    systemBarColor: Color,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    // Ob biến này để detect case change theme trong khi app đang mở + ket hop code trong AndroidRootCompose
    val currentThemeMode = isSystemInDarkTheme()

    DisposableEffect(currentThemeMode, systemBarColor) {
        val window = (context as Activity).window
        // Xác định icon tối hay sáng dựa trên độ sáng màu nền status bar

        val useDarkIcons = systemBarColor.luminance() > 0.5f

        @Suppress("DEPRECATION")
        if (useDarkIcons) {
            window.decorView.systemUiVisibility = window.decorView.systemUiVisibility or
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        } else {
            window.decorView.systemUiVisibility = window.decorView.systemUiVisibility and
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()
        }

        // Navigation bar
        @Suppress("DEPRECATION")
        if (useDarkIcons) {
            window.decorView.systemUiVisibility = window.decorView.systemUiVisibility or
                    View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        } else {
            window.decorView.systemUiVisibility = window.decorView.systemUiVisibility and
                    View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR.inv()
        }

        // Đặt màu cho status bar và navigation bar
        @Suppress("DEPRECATION")
        window.statusBarColor = systemBarColor.toArgb()
        @Suppress("DEPRECATION")
        window.navigationBarColor = systemBarColor.toArgb()

        onDispose {}
    }

    content()
}

/**
 * Với Android >=15 thì dùng fun này để vẽ màu bg cho statusBar/navi bar
 * Note: chỉ là màu của bg
 * Còn icon nằm trên đó dark hay light thì phải là code trong
 *
 * Update: tu khi chuyen qua Edge to Edge
 * Commit ae2cc77f thi khong can code draw bg nay nua
 * vi bg se co color cua screen (dang full screen)
 */
private fun Modifier.drawColorBackgroundForSystemBarsInAndroidFrom15(
    systemBarColor: Color
): Modifier = composed {
    val statusBarHeight = WindowInsets.statusBars.getTop(LocalDensity.current)
    val navBarHeight = WindowInsets.navigationBars.getBottom(LocalDensity.current)

    this.drawWithContent {
        // Vẽ content chính
        drawContent()

        // Vẽ status bar background
        drawRect(
            color = systemBarColor,
            topLeft = Offset(0f, 0f),
            size = Size(size.width, statusBarHeight.toFloat())
        )

        // Vẽ navigation bar background
        drawRect(
            color = systemBarColor,
            topLeft = Offset(0f, size.height - navBarHeight),
            size = Size(size.width, navBarHeight.toFloat())
        )
    }
}

