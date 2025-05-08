package com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface ICountryNavigator : IAppNavigator {
    fun onGoToOnboardingScreen(countryName: String)
}

interface ICountryNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToOnboardingScreen: (String) -> Unit
    ): ICountryNavigator
}