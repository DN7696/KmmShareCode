package com.datnguyen.a76.mealideal.core.navigation.navigators

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface IDetailNavigator: IAppNavigator {
    fun getPostInitParam(): Any
    fun onBackPressed()
}

interface IDetailNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        post: Any,
        onFinished: () -> Unit,
    ): IDetailNavigator
}