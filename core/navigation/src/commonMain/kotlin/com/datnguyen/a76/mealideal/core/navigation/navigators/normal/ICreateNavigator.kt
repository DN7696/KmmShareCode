package com.datnguyen.a76.mealideal.core.navigation.navigators.normal

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import kotlinx.serialization.Serializable

interface ICreateNavigator : IAppNavigator {
    fun onBackPressed()
}

interface ICreateNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit,
    ): ICreateNavigator
}