package com.datnguyen.a76.mealideal.core.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.DialogSceneStrategy
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.ui.SinglePaneSceneStrategy
import androidx.navigation3.ui.rememberSceneSetupNavEntryDecorator
import com.datnguyen.a76.mealideal.core.navigation.navScene.TwoPaneScene
import com.datnguyen.a76.mealideal.core.navigation.navScene.TwoPaneSceneStrategy
import com.datnguyen.a76.mealideal.core.navigation.screen.ProductDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.screen.ProductListScreen
import com.datnguyen.a76.mealideal.core.navigation.screen.ProductReviewsScreen

@Composable
fun MyAppComposeV3() {

    // Do not use this, can not save state
    // Create a back stack, specifying the key the app should start with
//    val backStack = remember { mutableStateListOf<ScreenRouteV3>(ScreenRouteV3.Home) }

    val backStack = rememberNavBackStack(ProductList)

    NavDisplay(
        backStack = backStack,
        // Chain strategies: TwoPane -> Dialog -> SinglePane (default)
        sceneStrategy = TwoPaneSceneStrategy<Any>() then
                DialogSceneStrategy<Any>() then
//                // SinglePaneSceneStrategy tự động fallback, k def cung dc
                SinglePaneSceneStrategy(),
        entryDecorators = listOf(
            rememberSceneSetupNavEntryDecorator(),
            rememberSavedStateNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<ProductList>( metadata = TwoPaneScene.twoPane() ) { key ->
                ProductListScreen(
                    onProductClick = { productId ->
                        backStack.removeIf { it is ProductDetail }
                        backStack.add(ProductDetail(productId))
                    }
                )
            }

            entry<ProductDetail>( metadata = TwoPaneScene.twoPane() ) { key ->
                ProductDetailScreen(
                    productId = key.id,
                    onBack = { backStack.removeLastOrNull() },
                    onNavigateToReviews = {
                        backStack.add(ProductReviews(key.id))
                    }
                )
            }

            entry<ProductReviews> { key ->
                ProductReviewsScreen(
                    productId = key.productId,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        },
        onBack = { count ->
            repeat(count) {
                if (backStack.isNotEmpty()) {
                    backStack.removeLastOrNull()
                }
            }
        }
    )
}