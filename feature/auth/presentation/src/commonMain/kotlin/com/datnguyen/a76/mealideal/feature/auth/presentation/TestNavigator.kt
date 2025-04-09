package com.datnguyen.a76.mealideal.feature.auth.presentation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.operator.map
import com.arkivanov.decompose.value.update
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.arkivanov.essenty.instancekeeper.getOrCreate
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.ICreateNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.ICreateNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IDetailNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IDetailNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IListNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IListNavigatorFactory
import kotlinx.serialization.Serializable

class DefaultDetailNavigator(
    componentContext: ComponentContext,
    private val inputPostParam: Any,
    private val onFinished: () -> Unit,
) : IDetailNavigator, ComponentContext by componentContext {
    override fun getPostInitParam(): Any {
        return inputPostParam
    }
    override fun onBackPressed() = onFinished()
}

class DetailNavigatorFactory: IDetailNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        post: Any,
        onFinished: () -> Unit
    ): IDetailNavigator {
        return DefaultDetailNavigator(componentContext, post, onFinished)
    }
}

class DefaultListNavigator(
    componentContext: ComponentContext,
    private val postClicked: (Any) -> Unit,
    private val createNewPostClicked:() -> Unit,
) : IListNavigator, ComponentContext by componentContext {

    override fun fabClicked() = createNewPostClicked()

    override fun onPostClicked(post: Any) = postClicked(post)
}

class ListNavigatorFactory: IListNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        postClicked: (Any) -> Unit,
        createNewPostClicked: () -> Unit
    ): IListNavigator {
        return DefaultListNavigator(componentContext, postClicked, createNewPostClicked)
    }
}

class CreateNavigatorFactory: ICreateNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onFinished: () -> Unit
    ): ICreateNavigator {
        return DefaultCreateNavigator(componentContext, onFinished)
    }
}

class DefaultCreateNavigator(
    componentContext: ComponentContext,
    private val onFinished: () -> Unit,
) : ICreateNavigator, ComponentContext by componentContext {
    override fun onBackPressed() = onFinished()
}