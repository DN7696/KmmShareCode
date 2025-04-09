package com.datnguyen.a76.mealideal.core.navigation.navigators.auth

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface ILoginNavigator : IAppNavigator {
    fun onBackPressed()
    fun onGoToRegister()
}

interface ILoginNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit,
        onGoToRegister: () -> Unit,
    ): ILoginNavigator
}