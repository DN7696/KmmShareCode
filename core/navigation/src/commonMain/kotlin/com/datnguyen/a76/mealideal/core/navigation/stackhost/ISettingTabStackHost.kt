package com.datnguyen.a76.mealideal.core.navigation.stackhost

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabsetting.ISettingTabNavigatorFactory
import kotlinx.serialization.Serializable
import org.koin.mp.KoinPlatform.getKoin

interface ISettingTabStackHost {
    val stackNavObservable: Value<ChildStack<*, IAppNavigator>>

    @Serializable
    sealed interface StackItem {
        @Serializable
        data object TabSettingInit : StackItem
    }
}

class DefaultSettingTabStackHost(
    componentContext: ComponentContext,
) : ISettingTabStackHost, ComponentContext by componentContext {

    // Push and pop Route here
    // Then stackNavObservable will be triggered
    private val stackNavSource = StackNavigation<ISettingTabStackHost.StackItem>()

    override val stackNavObservable: Value<ChildStack<*, IAppNavigator>> = childStack(
        key = "TabSettingStack",
        source = stackNavSource,
        serializer = ISettingTabStackHost.StackItem.serializer(),
        initialConfiguration = ISettingTabStackHost.StackItem.TabSettingInit,
        handleBackButton = true,
        childFactory = ::child,
    )

    private fun child(
        stackItem: ISettingTabStackHost.StackItem,
        componentContext: ComponentContext
    ): IAppNavigator {
        val settingTabNavigatorFactory = getKoin().get<ISettingTabNavigatorFactory>()

        return when (stackItem) {
            ISettingTabStackHost.StackItem.TabSettingInit -> settingTabNavigatorFactory.getScreenNavigator(
                componentContext = componentContext
            )
        }
    }
}