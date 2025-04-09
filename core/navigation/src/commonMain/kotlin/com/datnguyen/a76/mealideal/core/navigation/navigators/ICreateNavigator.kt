package com.datnguyen.a76.mealideal.core.navigation.navigators

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface ICreateNavigator : IAppNavigator {
    fun onBackPressed()
}

interface ICreateNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit,
    ): ICreateNavigator
}