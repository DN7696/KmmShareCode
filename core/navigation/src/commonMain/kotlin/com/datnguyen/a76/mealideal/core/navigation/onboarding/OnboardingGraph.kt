package com.datnguyen.a76.mealideal.core.navigation.onboarding

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import org.koin.compose.koinInject

fun NavGraphBuilder.onboardingGraph(
    rootNavController: NavController
) {
    composable<ScreenRouter.SelectCountryRoute> {
        val selectCountryScreen: ISelectCountryScreen = koinInject()
        selectCountryScreen.getScreen(null, rootNavController)
    }
    composable<ScreenRouter.IntroductionRoute> {
        val introductionScreen: IIntroductionScreen = koinInject()
        introductionScreen.getScreen(null, rootNavController)
    }
    composable<ScreenRouter.PermissionRoute> {
        val permissionScreen: IPermissionScreen = koinInject()
        permissionScreen.getScreen(null, rootNavController)
    }
    composable<ScreenRouter.OnboardingRoute> { backStackEntry ->
        val onboardingScreen: IOnboardingScreen = koinInject()
        val onboardingRouteData = backStackEntry.toRoute<ScreenRouter.OnboardingRoute>()

        onboardingScreen.getScreen(onboardingRouteData.countryName, rootNavController)
    }
}