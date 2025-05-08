package com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigatorFactory

class OnboardingNavigator(
    componentContext: ComponentContext,
    private val onGoToMainAction: () -> Unit,
    override val countryName: String
) : IOnboardingNavigator, ComponentContext by componentContext {
    override fun onGoToMain() = onGoToMainAction()
}

class OnboardingNavigatorFactory : IOnboardingNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToMain: () -> Unit,
        countryName: String
    ): IOnboardingNavigator {
        return OnboardingNavigator(componentContext, onGoToMain, countryName)
    }
}