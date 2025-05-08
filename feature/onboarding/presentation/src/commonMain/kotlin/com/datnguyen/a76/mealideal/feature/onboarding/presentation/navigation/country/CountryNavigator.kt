package com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.country

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.ICountryNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.ICountryNavigatorFactory

class CountryNavigator(
    componentContext: ComponentContext,
    private val onGoToOnboardingScreenAction: (String) -> Unit,
) : ICountryNavigator, ComponentContext by componentContext {
    override fun onGoToOnboardingScreen(countryName: String) = onGoToOnboardingScreenAction(countryName)
}

class CountryNavigatorFactory : ICountryNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToOnboardingScreen: (String) -> Unit
    ): ICountryNavigator {
        return CountryNavigator(componentContext, onGoToOnboardingScreen)
    }
}