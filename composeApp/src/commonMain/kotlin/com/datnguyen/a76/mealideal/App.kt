package com.datnguyen.a76.mealideal

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import coil3.compose.setSingletonImageLoaderFactory
import com.datnguyen.a76.mealideal.core.appdesign.extensions.AppImageLoader
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.stackentries.RootStackEntry
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.getKoin

@Composable
@Preview
fun App(appStackHost: AppStackHost) {
    MaterialTheme {
        setSingletonImageLoaderFactory { context ->
            AppImageLoader.createImageLoader(context)
        }

        RootStackEntry(
            appStackHost = appStackHost,
            authStateFactory = getKoin().get(),
            modifier = Modifier.fillMaxSize(),
        )
    }
}
