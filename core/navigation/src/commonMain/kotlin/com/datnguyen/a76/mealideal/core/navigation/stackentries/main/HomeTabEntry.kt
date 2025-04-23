package com.datnguyen.a76.mealideal.core.navigation.stackentries.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.datnguyen.a76.mealideal.core.navigation.AppStackHost
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.tabhome.IHomeTabScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeDetailScreenNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator
import org.koin.compose.koinInject

@Composable
fun tabHome(appStackHost: AppStackHost, modifier: Modifier = Modifier.fillMaxSize()) {
    val homeTabScreen: IHomeTabScreen = koinInject()

    Children(
        stack = appStackHost.homeTabStackHost.stackNavObservable,
        modifier = modifier,
        animation = stackAnimation(slide()),
    ) {
        when (val childController = it.instance) {
            is IHomeTabNavigator -> homeTabScreen.getScreen(
                navController = childController,
                modifier = modifier,
            )
            is IHomeDetailScreenNavigator -> homeTabScreen.getDetailScreen(
                navController = childController,
                modifier = modifier,
            )
        }
    }
}
