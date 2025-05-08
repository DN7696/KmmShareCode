package com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.permission

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigatorFactory

class PermissionNavigator(
    componentContext: ComponentContext,
    private val onGoToOnboardingAction: () -> Unit,
) : IPermissionNavigator, ComponentContext by componentContext {
    override fun onGoToCountry() = onGoToOnboardingAction()
}

class PermissionNavigatorFactory : IPermissionNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToCountry: () -> Unit
    ): IPermissionNavigator {
        return PermissionNavigator(componentContext, onGoToCountry)
    }
}