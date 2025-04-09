package com.datnguyen.a76.mealideal

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import coil3.compose.setSingletonImageLoaderFactory
import com.datnguyen.a76.mealideal.core.appdesign.extensions.AppImageLoader
import com.datnguyen.a76.mealideal.core.navigation.navigators.stack.RootNavigator
import com.datnguyen.a76.mealideal.core.navigation.stackentries.RootStackEntry
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App(rootNavigator: RootNavigator) {
    MaterialTheme {
        setSingletonImageLoaderFactory { context ->
            AppImageLoader.createImageLoader(context)
        }

        RootStackEntry(
            component = rootNavigator,
            modifier = Modifier.fillMaxSize(),
        )
//        var showContent by remember { mutableStateOf(false) }
//        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
//            Button(onClick = { showContent = !showContent }) {
//                Text("Click me!")
//            }
//
//            AnimatedVisibility(showContent) {
//                val greeting = remember { Greeting().greet() }
//                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
//                    Text("Compose: $greeting")
//                    MyScreen()
//                }
//            }
//        }
    }
}