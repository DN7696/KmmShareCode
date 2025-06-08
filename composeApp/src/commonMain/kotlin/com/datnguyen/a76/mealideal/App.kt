package com.datnguyen.a76.mealideal

import androidx.compose.runtime.Composable
import coil3.compose.setSingletonImageLoaderFactory
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.AppImageLoader
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppThemeProvider
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.KeyboardAwareScreen
import com.datnguyen.a76.mealideal.core.navigation.appNavHost
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    AppThemeProvider {
        setSingletonImageLoaderFactory { context ->
            AppImageLoader.createImageLoader(context)
        }
        KeyboardAwareScreen {
            appNavHost()
        }
    }
}
