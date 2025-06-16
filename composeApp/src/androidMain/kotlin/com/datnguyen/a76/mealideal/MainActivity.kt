package com.datnguyen.a76.mealideal

import android.app.Activity
import android.content.ComponentCallbacks
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.datnguyen.a76.mealideal.core.ads.initAndroidAds
import com.datnguyen.a76.mealideal.core.navigation.MyAppComposeV3

/**
 * Xử lý theme changed
 *
 * - Case tắt app mở lại -> ok với code commonCompose trong SystemAppearance.android.kt
 * - Case không tắt app
 *     + App vẫn onResume -> work bằng themeCallback + recreate act ở đây để load theme mới
 *     + App ẩn trong bg -> không recreate được -> dùng biến check lastUiNightMode khi onResume -> recreate
 */
class MainActivity : ComponentActivity() {
    private var lastUiNightMode = 0
    // Vẫn giữ ComponentCallbacks để xử lý khi thay đổi theme trong khi ứng dụng đang chạy
    // Delay 1000s để moko kịp change by theme change -> reset act
    private val themeCallback = object : ComponentCallbacks {
        override fun onConfigurationChanged(newConfig: Configuration) {
            val newNightMode = newConfig.uiMode and Configuration.UI_MODE_NIGHT_MASK
            val currentNightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK

            if (newNightMode != currentNightMode) {
                Handler(Looper.getMainLooper()).postDelayed({
                    recreate()
                }, 1000)
            }
        }

        override fun onLowMemory() {}
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // API 31+ (Android 12+): Sử dụng SplashScreen API mới
            val splashScreen = installSplashScreen()
            super.onCreate(savedInstanceState)

//            // Có thể kiểm soát thời gian hiển thị splash
//            splashScreen.setKeepOnScreenCondition {
//                // Áp dụng logic tùy chỉnh nếu cần, ví dụ:
//                // Đây có thể là một state để đợi dữ liệu/khởi tạo xong
//                // Return false khi bạn muốn splash screen biến mất
//                false
//            }
        } else {
//            // API 30- (Android 11-): Sử dụng phương pháp splash truyền thống
            super.onCreate(savedInstanceState)
            setTheme(R.style.AppTheme)
        }

        // Always create the root component outside Compose on the main thread
        lastUiNightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK

        // Mean: "Hey Android, let my app use FULL screen và give me proper insets,
        // i will set padding by myself!"
        // Enabled automatically From android 15
        enableEdgeToEdge()

        initAndroidAds(this)

        setContent {
            App()

            // Code test compose v3 - only for android - does not support kmm
//            MyAppComposeV3()
        }
    }

    override fun onStart() {
        super.onStart()
        // Đăng ký callback khi app đang active
        applicationContext.registerComponentCallbacks(themeCallback)
    }

    override fun onResume() {
        super.onResume()

        // Kiểm tra nếu theme đã thay đổi khi app được mở lại từ background
        val currentNightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        if (lastUiNightMode != 0 && lastUiNightMode != currentNightMode) {
            // Theme đã thay đổi, delay một chút và recreate
            Handler(Looper.getMainLooper()).postDelayed({
                recreate()
            }, 100)
        }
    }

    override fun onStop() {
        // Lưu lại theme hiện tại khi ứng dụng bị dừng
        lastUiNightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        super.onStop()
    }

    override fun onDestroy() {
        // Hủy đăng ký callback
        applicationContext.unregisterComponentCallbacks(themeCallback)
        super.onDestroy()
    }
}
