package com.datnguyen.a76.mealideal.feature.main.home.presentation.navigators

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeDetailScreenNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigatorFactory

class HomeTabNavigatorFactory : IHomeTabNavigatorFactory {
    override fun getScreenNavigator(
        onGoToDetailPage: () -> Unit,
        componentContext: ComponentContext
    ): IHomeTabNavigator {
        return HomeTabNavigator(componentContext, onGoToDetailPage)
    }

    override fun getDetailHomeScreenNavigator(componentContext: ComponentContext): IHomeDetailScreenNavigator {
        return HomeDetailScreenNavigator(componentContext)
    }
}

class HomeTabNavigator(
    componentContext: ComponentContext,
    private val onGoToDetailScreenAction: () -> Unit,
) : IHomeTabNavigator,
    ComponentContext by componentContext {
    override fun onGoToDetailPage() = onGoToDetailScreenAction()
}

class HomeDetailScreenNavigator(componentContext: ComponentContext) : IHomeDetailScreenNavigator,
    ComponentContext by componentContext {}