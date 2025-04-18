package com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator

interface IOnboardingNavigator : IAppNavigator {
    fun onGoToMain()
}

interface IOnboardingNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToMain: () -> Unit
    ): IOnboardingNavigator
}