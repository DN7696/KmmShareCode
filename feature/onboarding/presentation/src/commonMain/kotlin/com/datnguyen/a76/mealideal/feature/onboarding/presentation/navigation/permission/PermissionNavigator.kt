package com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.permission

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigatorFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.OnboardingNavigator

class PermissionNavigator(
    componentContext: ComponentContext,
    private val onGoToOnboardingAction: () -> Unit,
) : IPermissionNavigator, ComponentContext by componentContext {
    override fun onGoToOnboarding() = onGoToOnboardingAction()
}

class PermissionNavigatorFactory : IPermissionNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToOnboarding: () -> Unit
    ): IPermissionNavigator {
        return PermissionNavigator(componentContext, onGoToOnboarding)
    }
}