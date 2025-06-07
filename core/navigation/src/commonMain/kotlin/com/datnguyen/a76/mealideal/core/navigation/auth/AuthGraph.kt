package com.datnguyen.a76.mealideal.core.navigation.auth

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import org.koin.compose.koinInject

fun NavGraphBuilder.authGraph(
    authFlowNavController: NavController,
    rootNavController: NavController
) {

    val goToScreenInRoot: (ScreenRouter) -> Unit = {
        rootNavController.navigate(it)
    }

    val goToScreenInAuthFlow: (ScreenRouter) -> Unit = {
        authFlowNavController.navigate(it)
    }

    composable<ScreenRouter.LoginRoute> {
        val loginScreen: ILoginScreen = koinInject()
        loginScreen.getScreen(goToScreenInRoot, goToScreenInAuthFlow)
    }
    composable<ScreenRouter.RegisterRoute> {
        val registerScreen: IRegisterScreen = koinInject()
        registerScreen.getScreen(goToScreenInRoot, goToScreenInAuthFlow)
    }
}