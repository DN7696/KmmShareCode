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
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.ICountryScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IIntroductionScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IOnboardingScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IPermissionScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.ICountryNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IIntroductionNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigator
import com.datnguyen.a76.mealideal.core.navigation.stackhost.IOnBoardingStackHost
import org.koin.compose.koinInject

@Composable
fun OnboardingStackEntry(
    component: IOnBoardingStackHost,
    modifier: Modifier = Modifier,
) {
    val onboardingScreen: IOnboardingScreen = koinInject()
    val permissionScreen: IPermissionScreen = koinInject()
    val introductionScreen: IIntroductionScreen = koinInject()
    val countryScreen: ICountryScreen = koinInject()

    Children(
        stack = component.stackNavObservable,
        modifier = modifier,
        animation = stackAnimation(slide()),
    ) {
        when (val childController = it.instance) {
            is IOnboardingNavigator -> onboardingScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )
            is IIntroductionNavigator -> introductionScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )
            is IPermissionNavigator -> permissionScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )
            is ICountryNavigator -> countryScreen.getScreen(
                navController = childController,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}