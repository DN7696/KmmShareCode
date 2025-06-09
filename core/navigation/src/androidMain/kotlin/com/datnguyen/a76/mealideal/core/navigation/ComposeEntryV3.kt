package com.datnguyen.a76.mealideal.core.navigation

import com.datnguyen.a76.mealideal.core.navigation.MyViewModel
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouteV3
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.ui.rememberSceneSetupNavEntryDecorator
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MyAppComposeV3() {

    // Do not use this, can not save state
    // Create a back stack, specifying the key the app should start with
//    val backStack = remember { mutableStateListOf<ScreenRouteV3>(ScreenRouteV3.Home) }

    val backStack = rememberNavBackStack<ScreenRouteV3>(ScreenRouteV3.Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSceneSetupNavEntryDecorator(),
            rememberSavedStateNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<ScreenRouteV3.Home> {
                val vm: MyViewModel = koinViewModel<MyViewModel>()
                HomeScreen(backStack)
            }
            entry<ScreenRouteV3.Product> { key ->
                val vm: MyViewModel = koinViewModel<MyViewModel>()
                ProductScreen(backStack, key)
            }
        }
    )
}

@Composable
private fun HomeScreen(backStack: NavBackStack) {
    Box(modifier = Modifier.padding(48.dp)) {
        Button(onClick = {
            backStack.add(ScreenRouteV3.Product("123"))
        }) {
            Text("Home - Click to navigate to Product")
        }
    }
}

@Composable
private fun ProductScreen(backStack: NavBackStack, key: Any) {
    Box(modifier = Modifier.padding(48.dp)) {
        Button(onClick = {
        }) {
            Text("Product ${(key as ScreenRouteV3.Product).id} ")
        }
    }
}

