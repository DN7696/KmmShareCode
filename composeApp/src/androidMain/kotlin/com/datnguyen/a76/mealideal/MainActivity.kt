package com.datnguyen.a76.mealideal

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
            App(rootComponent)
        }
    }
}

