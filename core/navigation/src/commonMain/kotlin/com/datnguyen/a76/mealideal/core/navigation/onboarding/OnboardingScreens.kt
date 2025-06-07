package com.datnguyen.a76.mealideal.core.navigation.onboarding

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.datnguyen.a76.mealideal.core.navigation.ScreenRouter

interface IOnboardingFLowScreen<in T> {
    @Composable
    fun getScreen(
        screenParams: T?,
        goToScreenInRoot: (ScreenRouter) -> Unit,
        goToScreenInOnboardingFlow: (ScreenRouter) -> Unit
    )
}

interface ISelectCountryScreen : IOnboardingFLowScreen<Nothing>
interface IIntroductionScreen : IOnboardingFLowScreen<Nothing>
interface IPermissionScreen : IOnboardingFLowScreen<Nothing>
interface IOnboardingScreen : IOnboardingFLowScreen<String>