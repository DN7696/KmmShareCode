package com.datnguyen.a76.mealideal.core.navigation.navigators.normal

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator

interface IListNavigator: IAppNavigator {
    fun fabClicked()
    fun onPostClicked(post: Any)
}

interface IListNavigatorFactory {
    fun getScreenNavigator(
        componentContext: ComponentContext,
        postClicked: (Any) -> Unit,
        createNewPostClicked:() -> Unit,
    ): IListNavigator
}