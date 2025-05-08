package com.datnguyen.a76.mealideal

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.setSingletonImageLoaderFactory
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.AppImageLoader
import com.datnguyen.a76.mealideal.core.appdesign.extensions.extensions.appLocalImagePainter
import com.datnguyen.a76.mealideal.core.appdesign.extensions.theme.AppThemeProvider
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.KeyboardAwareScreen
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SafeArea
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackentries.RootStackEntry
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.getKoin
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App(appStackHost: AppStackHost) {
    val appViewModel: AppViewModel = koinViewModel()
    val isLoadingInitApp by appViewModel.isLoadingInitApp.collectAsState()
    if (isLoadingInitApp) {
        SplashScreen()
    } else {
        MainApp(appStackHost)
    }
}

@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = appLocalImagePainter(SharedRes.images.car_black),
            contentDescription = null,
            modifier = Modifier.size(200.dp)
        )
    }
}

@Composable
private fun MainApp(appStackHost: AppStackHost) {
    AppThemeProvider {
        setSingletonImageLoaderFactory { context ->
            AppImageLoader.createImageLoader(context)
        }
        KeyboardAwareScreen {
            SafeArea {
                RootStackEntry(
                    appStackHost = appStackHost,
                    authStateFactory = getKoin().get(),
                    onboardingStateFactory = getKoin().get(),
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }
}