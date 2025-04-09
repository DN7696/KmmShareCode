package com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface ISettingTabNavigator : IAppNavigator

interface ISettingTabNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext
    ): ISettingTabNavigator
}