package com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface IPermissionNavigator : IAppNavigator {
    fun onGoToCountry()
}

interface IPermissionNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToCountry: () -> Unit
    ): IPermissionNavigator
}