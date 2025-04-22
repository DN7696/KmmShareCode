package com.datnguyen.a76.mealideal.feature.main.setting.presentation.navigators

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigatorFactory

class SettingTabNavigator(componentContext: ComponentContext) : ISettingTabNavigator,
    ComponentContext by componentContext {}

class SettingTabNavigatorFactory : ISettingTabNavigatorFactory {
    override fun getScreenNavigator(componentContext: ComponentContext): ISettingTabNavigator {
        return SettingTabNavigator(componentContext)
    }
}