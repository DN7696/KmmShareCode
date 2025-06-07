package com.datnguyen.a76.mealideal.core.navigation.onboarding

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter
import com.datnguyen.a76.mealideal.core.navigation.auth.ILoginScreen
import org.koin.compose.koinInject

fun NavGraphBuilder.onboardingGraph(
    onboardingFlowNavController: NavController,
    rootNavController: NavController
) {
    val goToScreenInRoot: (ScreenRouter) -> Unit = {
        rootNavController.navigate(it)
    }

    val goToScreenInOnBoardingFlow: (ScreenRouter) -> Unit = {
        onboardingFlowNavController.navigate(it)
    }

    composable<ScreenRouter.SelectCountryRoute> {
        val selectCountryScreen: ISelectCountryScreen = koinInject()
        selectCountryScreen.getScreen(null, goToScreenInRoot, goToScreenInOnBoardingFlow)
    }
    composable<ScreenRouter.IntroductionRoute> {
        val introductionScreen: IIntroductionScreen = koinInject()
        introductionScreen.getScreen(null, goToScreenInRoot, goToScreenInOnBoardingFlow)
    }
    composable<ScreenRouter.PermissionRoute> {
        val permissionScreen: IPermissionScreen = koinInject()
        permissionScreen.getScreen(null, goToScreenInRoot, goToScreenInOnBoardingFlow)
    }
    composable<ScreenRouter.OnboardingRoute> { backStackEntry ->
        val onboardingScreen: IOnboardingScreen = koinInject()
        val selectedCountryFromRoute = backStackEntry.toRoute<String>()

        onboardingScreen.getScreen(selectedCountryFromRoute, goToScreenInRoot, goToScreenInOnBoardingFlow)
    }
}