package com.datnguyen.a76.mealideal.core.navigation.navigators.auth

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface IRegisterNavigator : IAppNavigator {
    fun onBackPressed()
    fun onGoToLogin()
}

interface IRegisterNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit,
        onGoToLogin: () -> Unit,
    ): IRegisterNavigator
}