package com.datnguyen.a76.mealideal

import android.app.Activity
import android.content.ComponentCallbacks
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.arkivanov.decompose.defaultComponentContext
import com.datnguyen.a76.mealideal.core.navigation.DefaultAppStackHost

class MainActivity : ComponentActivity() {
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
        val rootComponent = DefaultAppStackHost(defaultComponentContext())

        setContent {
            AndroidRootCompose(rootComponent)
        }
    }
}

@Composable
private fun AndroidRootCompose(rootComponent: DefaultAppStackHost) {
    val context = LocalContext.current
    val currentConfiguration = LocalConfiguration.current

    DisposableEffect(Unit) {
        // Detect theme change -> recreate act để apply theme mới
        // Check des in SystemAppearance.android.kt also
        val callback = object : ComponentCallbacks {
            override fun onConfigurationChanged(newConfig: Configuration) {
                val newNightMode = newConfig.uiMode and Configuration.UI_MODE_NIGHT_MASK
                val currentNightMode = currentConfiguration.uiMode and Configuration.UI_MODE_NIGHT_MASK

                if (newNightMode != currentNightMode) {
                    // Theme đã thay đổi, recreate activity
                    (context as? Activity)?.recreate()
                }
            }

            override fun onLowMemory() {}
        }

        context.registerComponentCallbacks(callback)
        onDispose {
            context.unregisterComponentCallbacks(callback)
        }
    }

    App(rootComponent)
}

