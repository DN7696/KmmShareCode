package com.datnguyen.a76.mealideal.core.navigation.navigators.normal

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import kotlinx.serialization.Serializable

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