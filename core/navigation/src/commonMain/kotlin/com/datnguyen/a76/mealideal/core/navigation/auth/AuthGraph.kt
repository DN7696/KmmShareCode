package com.datnguyen.a76.mealideal.core.navigation.auth

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import org.koin.compose.koinInject

fun NavGraphBuilder.authGraph(
    rootNavController: NavController
) {
    composable<ScreenRouter.LoginRoute> {
        val loginScreen: ILoginScreen = koinInject()
        loginScreen.getScreen(rootNavController)
    }
    composable<ScreenRouter.RegisterRoute> {
        val registerScreen: IRegisterScreen = koinInject()
        registerScreen.getScreen(rootNavController)
    }
}