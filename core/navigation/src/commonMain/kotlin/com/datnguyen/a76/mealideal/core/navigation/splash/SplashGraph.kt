package com.datnguyen.a76.mealideal.core.navigation.splash

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import org.koin.compose.koinInject

fun NavGraphBuilder.splashGraph(
    rootNavController: NavController
) {
    composable<ScreenRouter.SplashRoute> {
        val splashScreen: ISplashScreen = koinInject()
        splashScreen.getScreen(
            onGoToAuthFlow = {
                rootNavController.navigate(ScreenRouter.AuthFlowEntryRoute)
            },
            onGoToOnboardingFlow = {
                rootNavController.navigate(ScreenRouter.OnboardingFlowEntryRoute)
            },
            onGoToMainFlow = {
                rootNavController.navigate(ScreenRouter.HomeWrapperFlowEntryRoute)
            }
        )
    }

}