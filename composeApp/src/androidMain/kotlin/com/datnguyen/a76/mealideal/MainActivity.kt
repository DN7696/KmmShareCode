package com.datnguyen.a76.mealideal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.arkivanov.decompose.defaultComponentContext
import com.datnguyen.a76.mealideal.core.navigation.DefaultAppStackHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.AppTheme)

        // Always create the root component outside Compose on the main thread
        val rootComponent = DefaultAppStackHost(defaultComponentContext())

        setContent {
            App(rootComponent)
        }
    }
}

