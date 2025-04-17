package com.datnguyen.a76.mealideal.core.navigation.stackhost

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.domain.AnySerializer
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.ICreateNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.IDetailNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.IListNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.main.IMainWrapperNavigator
import kotlinx.serialization.Serializable
import org.koin.mp.KoinPlatform.getKoin

interface IRootStackHost {
    val stackNavObservable: Value<ChildStack<*, IAppNavigator>>

    @Serializable
    sealed interface StackItem {

        @Serializable
        data object MainWrapper : StackItem

        @Serializable
        data object List : StackItem

        @Serializable
        data object Create : StackItem

        @Serializable
        data class Detail(
            // Want to push Post As navigation's param
            // But this :navigation does not know what is Post ? It was located in :feature
            // Use Any instead
            // With Any, should have AnySerializer as custom for Serializable
            // This custom convert via String Json
            @Serializable(with = AnySerializer::class)
            val post: Any
        ) : StackItem
    }
}

class DefaultRootStackHost(
    componentContext: ComponentContext,
) : IRootStackHost, ComponentContext by componentContext {

    // Push and pop Route here
    // Then stackNavObservable will be triggered
    private val stackNavSource = StackNavigation<IRootStackHost.StackItem>()

    override val stackNavObservable: Value<ChildStack<*, IAppNavigator>> = childStack(
        key = "RootStack",
        source = stackNavSource,
        serializer = IRootStackHost.StackItem.serializer(),
        initialConfiguration = IRootStackHost.StackItem.MainWrapper,
        handleBackButton = true,
        childFactory = ::child,
    )

    private fun child(
        stackItem: IRootStackHost.StackItem,
        componentContext: ComponentContext
    ): IAppNavigator {
        val listScreenNavigatorFactory = getKoin().get<IListNavigatorFactory>()
        val detailScreenNavigatorFactory = getKoin().get<IDetailNavigatorFactory>()
        val createScreenNavigatorFactory = getKoin().get<ICreateNavigatorFactory>()

        return when (stackItem) {
            is IRootStackHost.StackItem.MainWrapper -> IMainWrapperNavigator

            IRootStackHost.StackItem.List -> listScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                postClicked = { post ->
                    stackNavSource.pushNew(IRootStackHost.StackItem.Detail(post))
                },
                createNewPostClicked = { stackNavSource.pushNew(IRootStackHost.StackItem.Create) }
            )

            is IRootStackHost.StackItem.Detail -> detailScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                post = stackItem.post,
                onFinished = {
                    stackNavSource.pop()
                },
            )

            is IRootStackHost.StackItem.Create -> createScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onFinished = { stackNavSource.pop() },
            )
        }
    }
}