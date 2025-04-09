package com.datnguyen.a76.mealideal.core.navigation.stackhost

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.popTo
import com.arkivanov.decompose.router.stack.popToFirst
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.router.stack.pushToFront
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.ILoginNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.auth.IRegisterNavigatorFactory
import kotlinx.serialization.Serializable
import org.koin.mp.KoinPlatform.getKoin

interface IAuthStackHost {
    val stackNavObservable: Value<ChildStack<*, IAppNavigator>>

    @Serializable
    sealed interface StackItem {

        @Serializable
        data object Login : StackItem

        @Serializable
        data object Register : StackItem
    }
}

class DefaultAuthStackHost(
    componentContext: ComponentContext,
) : IAuthStackHost, ComponentContext by componentContext {

    // Push and pop Route here
    // Then stackNavObservable will be triggered
    private val stackNavSource = StackNavigation<IAuthStackHost.StackItem>()

    override val stackNavObservable: Value<ChildStack<*, IAppNavigator>> = childStack(
        key = "AuthFlowStack",
        source = stackNavSource,
        serializer = IAuthStackHost.StackItem.serializer(),
        initialConfiguration = IAuthStackHost.StackItem.Login,
        handleBackButton = true,
        childFactory = ::child,
    )

    private fun child(
        stackItem: IAuthStackHost.StackItem,
        componentContext: ComponentContext
    ): IAppNavigator {
        val loginScreenNavigatorFactory = getKoin().get<ILoginNavigatorFactory>()
        val registerScreenNavigatorFactory = getKoin().get<IRegisterNavigatorFactory>()

        return when (stackItem) {
            IAuthStackHost.StackItem.Login -> loginScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onFinished = {
                    stackNavSource.pop()
                },
                onGoToRegister = { stackNavSource.pushNew(IAuthStackHost.StackItem.Register) }
            )

            is IAuthStackHost.StackItem.Register -> registerScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onFinished = {
                    stackNavSource.pop()
                },
                onGoToLogin = { stackNavSource.popToFirst() }
            )
        }
    }
}