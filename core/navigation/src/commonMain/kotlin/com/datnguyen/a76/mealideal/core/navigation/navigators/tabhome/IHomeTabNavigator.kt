package com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface IHomeTabNavigator : IAppNavigator

interface IHomeTabNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext
    ): IHomeTabNavigator
}