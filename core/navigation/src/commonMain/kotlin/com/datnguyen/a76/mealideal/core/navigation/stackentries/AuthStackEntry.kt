package com.datnguyen.a76.mealideal.core.navigation.stackentries

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.ILoginScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.auth.IRegisterScreen
import com.datnguyen.a76.mealideal.core.navigation.stackhost.IAuthStackHost
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigator
import org.koin.compose.koinInject

@Composable
fun AuthStackEntry(
    component: IAuthStackHost,
    modifier: Modifier = Modifier,
) {
    val loginScreen: ILoginScreen = koinInject()
    val registerScreen: IRegisterScreen = koinInject()

    Children(
        stack = component.stackNavObservable,
        modifier = modifier,
        animation = stackAnimation(slide()),
    ) {
        when (val childController = it.instance) {
            is ILoginNavigator -> loginScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )

            is IRegisterNavigator -> registerScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}