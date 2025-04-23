package com.datnguyen.a76.mealideal.core.navigation.stackhost

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.tabhome.IHomeTabNavigatorFactory
import kotlinx.serialization.Serializable
import org.koin.mp.KoinPlatform.getKoin

interface IHomeTabStackHost {
    val stackNavObservable: Value<ChildStack<*, IAppNavigator>>

    @Serializable
    sealed interface StackItem {
        @Serializable
        data object TabHomeInit : StackItem
        @Serializable
        data object HomeDetail : StackItem
    }
}

class DefaultHomeTabStackHost(
    componentContext: ComponentContext,
) : IHomeTabStackHost, ComponentContext by componentContext {

    // Push and pop Route here
    // Then stackNavObservable will be triggered
    private val stackNavSource = StackNavigation<IHomeTabStackHost.StackItem>()

    override val stackNavObservable: Value<ChildStack<*, IAppNavigator>> = childStack(
        key = "TabHomeStack",
        source = stackNavSource,
        serializer = IHomeTabStackHost.StackItem.serializer(),
        initialConfiguration = IHomeTabStackHost.StackItem.TabHomeInit,
        handleBackButton = true,
        childFactory = ::child,
    )

    private fun child(
        stackItem: IHomeTabStackHost.StackItem,
        componentContext: ComponentContext
    ): IAppNavigator {
        val homeTabNavigatorFactory = getKoin().get<IHomeTabNavigatorFactory>()

        return when (stackItem) {
            IHomeTabStackHost.StackItem.TabHomeInit -> homeTabNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onGoToDetailPage = {
                    stackNavSource.pushNew(IHomeTabStackHost.StackItem.HomeDetail)
                }
            )
            IHomeTabStackHost.StackItem.HomeDetail -> homeTabNavigatorFactory.getDetailHomeScreenNavigator(
                componentContext = componentContext
            )
        }
    }
}