package com.datnguyen.a76.mealideal

import androidx.compose.ui.window.ComposeUIViewController
import com.datnguyen.a76.mealideal.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}