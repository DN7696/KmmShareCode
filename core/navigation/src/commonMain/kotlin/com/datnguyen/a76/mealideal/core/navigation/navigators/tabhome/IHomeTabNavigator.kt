package com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface IHomeTabNavigator : IAppNavigator {
    fun onGoToDetailPage()
}
interface IHomeDetailScreenNavigator : IAppNavigator

interface IHomeTabNavigatorFactory {
    fun getScreenNavigator(
        onGoToDetailPage: () -> Unit,
        componentContext: ComponentContext
    ): IHomeTabNavigator

    fun getDetailHomeScreenNavigator(
        componentContext: ComponentContext,
    ): IHomeDetailScreenNavigator
}