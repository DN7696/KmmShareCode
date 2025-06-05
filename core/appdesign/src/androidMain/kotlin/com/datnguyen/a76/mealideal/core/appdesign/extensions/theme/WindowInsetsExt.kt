package com.datnguyen.a76.mealideal.core.appdesign.extensions.theme

import android.app.Activity
import android.content.res.Configuration
import android.os.Build
import android.view.Surface
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

/**
 * Nếu có cutout như tai thỏ, camera node -> Scafford mặc định phải cal đc ci height của no trong
 * innerPadding
 *
 * Tuy nhiên có 1 vài case, 1 số device/android ver < 14 cái code này của google tính k chuẩn lắm
 *
 * Work around: nếu có cutout -> set padding 48 luôn
 * 48 la ok cho mọi loại cutout android hiện hành
 *
 * Chứ ý set top nếu device dọc, set trái/phải nếu device xoay ngang
 */
@Composable
fun getOrientationAndCutoutAwarePadding(basePadding: PaddingValues): PaddingValues {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current

    // Check if we need extra padding (Android 14 with insufficient insets)
    val needsExtraPadding = Build.VERSION.SDK_INT < 35 && hasInsetCutout()

    if (!needsExtraPadding) return basePadding

    val extraPadding = 48.dp

    return when (configuration.orientation) {
        Configuration.ORIENTATION_PORTRAIT -> {
            // Portrait: camera ở top
            PaddingValues(
                start = basePadding.calculateStartPadding(LayoutDirection.Ltr),
                top = extraPadding,
                end = basePadding.calculateEndPadding(LayoutDirection.Ltr),
                bottom = basePadding.calculateBottomPadding()
            )
        }
        Configuration.ORIENTATION_LANDSCAPE -> {
            // Landscape: camera có thể ở left hoặc right
            val rotation = (context as Activity).windowManager.defaultDisplay.rotation

            when (rotation) {
                Surface.ROTATION_90 -> {
                    // Camera ở left side
                    PaddingValues(
                        start = basePadding.calculateStartPadding(LayoutDirection.Ltr) + extraPadding,
                        top = basePadding.calculateTopPadding(),
                        end = basePadding.calculateEndPadding(LayoutDirection.Ltr),
                        bottom = basePadding.calculateBottomPadding()
                    )
                }
                Surface.ROTATION_270 -> {
                    // Camera ở right side
                    PaddingValues(
                        start = basePadding.calculateStartPadding(LayoutDirection.Ltr),
                        top = basePadding.calculateTopPadding(),
                        end = basePadding.calculateEndPadding(LayoutDirection.Ltr) + extraPadding,
                        bottom = basePadding.calculateBottomPadding()
                    )
                }
                else -> basePadding
            }
        }
        else -> basePadding
    }
}

@Composable
fun hasInsetCutout(): Boolean {
    val displayCutoutInsets = WindowInsets.displayCutout.asPaddingValues()

    return displayCutoutInsets.calculateTopPadding() > 0.dp ||
            displayCutoutInsets.calculateStartPadding(LayoutDirection.Ltr) > 0.dp ||
            displayCutoutInsets.calculateEndPadding(LayoutDirection.Ltr) > 0.dp ||
            displayCutoutInsets.calculateBottomPadding() > 0.dp
}
