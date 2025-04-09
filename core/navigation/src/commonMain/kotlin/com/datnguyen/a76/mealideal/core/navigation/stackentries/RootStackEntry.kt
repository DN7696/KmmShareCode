package com.datnguyen.a76.mealideal.core.navigation.stackentries

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.datnguyen.a76.mealideal.core.navigation.navigators.stack.RootNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.ICreateNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IDetailNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IListNavigator
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.ICreateScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IDetailScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.IListScreen
import org.koin.compose.koinInject

@Composable
fun RootStackEntry(
    component: RootNavigator,
    modifier: Modifier = Modifier,
) {
    val listScreen: IListScreen = koinInject()
    val detailScreen: IDetailScreen = koinInject()
    val createScreen: ICreateScreen = koinInject()

    Children(
        stack = component.stackNavObservable,
        modifier = modifier,
        animation = stackAnimation(slide()),
    ) {
        when (val childController = it.instance) {
            is IDetailNavigator -> detailScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )

            is IListNavigator -> listScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )

            is ICreateNavigator -> createScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}