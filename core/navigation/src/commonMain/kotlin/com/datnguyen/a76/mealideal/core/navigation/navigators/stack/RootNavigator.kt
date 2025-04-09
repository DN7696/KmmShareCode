package com.datnguyen.a76.mealideal.core.navigation.navigators.stack

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.common.AnySerializer
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.ICreateNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IDetailNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.normal.IListNavigatorFactory
import kotlinx.serialization.Serializable
import org.koin.mp.KoinPlatform.getKoin

interface RootNavigator {
    val stackNavObservable: Value<ChildStack<*, IAppNavigator>>

    @Serializable
    sealed interface StackItem {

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

class DefaultRootNavigator(
    componentContext: ComponentContext,
) : RootNavigator, ComponentContext by componentContext {

    // Push and pop Route here
    // Then stackNavObservable will be triggered
    private val stackNavSource = StackNavigation<RootNavigator.StackItem>()

    override val stackNavObservable: Value<ChildStack<*, IAppNavigator>> = childStack(
        source = stackNavSource,
        serializer = RootNavigator.StackItem.serializer(),
        initialConfiguration = RootNavigator.StackItem.List,
        handleBackButton = true,
        childFactory = ::child,
    )

    private fun child(
        stackItem: RootNavigator.StackItem,
        componentContext: ComponentContext
    ): IAppNavigator {
        val listScreenNavigatorFactory = getKoin().get<IListNavigatorFactory>()
        val detailScreenNavigatorFactory = getKoin().get<IDetailNavigatorFactory>()
        val createScreenNavigatorFactory = getKoin().get<ICreateNavigatorFactory>()

        return when (stackItem) {
            RootNavigator.StackItem.List -> listScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                postClicked = { post ->
                    stackNavSource.pushNew(RootNavigator.StackItem.Detail(post))
                },
                createNewPostClicked = { stackNavSource.pushNew(RootNavigator.StackItem.Create) }
            )

            is RootNavigator.StackItem.Detail -> detailScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                post = stackItem.post,
                onFinished = {
                    stackNavSource.pop()
                },
            )

            RootNavigator.StackItem.Create -> createScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onFinished = { stackNavSource.pop() },
            )
        }
    }
}