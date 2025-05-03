package com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigator

interface IPermissionNavigator : IAppNavigator {
    fun onGoToOnboarding()
}

interface IPermissionNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToOnboarding: () -> Unit
    ): IPermissionNavigator
}