package com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface IIntroductionNavigator : IAppNavigator {
    fun onGoToPermissionScreen()
}

interface IIntroductionNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToPermissionScreen: () -> Unit
    ): IIntroductionNavigator
}