package com.datnguyen.a76.mealideal.core.navigation.stackhost

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pushNew
import com.arkivanov.decompose.value.Value
import com.datnguyen.a76.mealideal.core.navigation.IAppNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.ICountryNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IIntroductionNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigatorFactory
import kotlinx.serialization.Serializable
import org.koin.mp.KoinPlatform.getKoin

interface IOnBoardingStackHost {
    val stackNavObservable: Value<ChildStack<*, IAppNavigator>>

    @Serializable
    sealed interface StackItem {

        @Serializable
        data class Onboarding(val countryName: String) : StackItem

        @Serializable
        data object Introduction : StackItem

        @Serializable
        data object Permission : StackItem

        @Serializable
        data object Country : StackItem
    }
}

class DefaultOnboardingStackHost(
    componentContext: ComponentContext,
) : IOnBoardingStackHost, ComponentContext by componentContext {

    // Push and pop Route here
    // Then stackNavObservable will be triggered
    private val stackNavSource = StackNavigation<IOnBoardingStackHost.StackItem>()

    override val stackNavObservable: Value<ChildStack<*, IAppNavigator>> = childStack(
        key = "OnboardingFlowStack",
        source = stackNavSource,
        serializer = IOnBoardingStackHost.StackItem.serializer(),
        initialConfiguration = IOnBoardingStackHost.StackItem.Permission,
        handleBackButton = true,
        childFactory = ::child,
    )

    private fun child(
        stackItem: IOnBoardingStackHost.StackItem,
        componentContext: ComponentContext
    ): IAppNavigator {
        val onBoardingScreenNavigatorFactory = getKoin().get<IOnboardingNavigatorFactory>()
        val permissionScreenNavigatorFactory = getKoin().get<IPermissionNavigatorFactory>()
        val introductionScreenNavigatorFactory = getKoin().get<IIntroductionNavigatorFactory>()
        val countryScreenNavigatorFactory = getKoin().get<ICountryNavigatorFactory>()

        return when (stackItem) {
            is IOnBoardingStackHost.StackItem.Onboarding -> onBoardingScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onGoToMain = {  },
                countryName = stackItem.countryName
            )
            IOnBoardingStackHost.StackItem.Permission -> permissionScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onGoToCountry = {
                    stackNavSource.pushNew(IOnBoardingStackHost.StackItem.Country)
                }
            )
            IOnBoardingStackHost.StackItem.Introduction -> introductionScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onGoToPermissionScreen = {
                    stackNavSource.pushNew(IOnBoardingStackHost.StackItem.Permission)
                }
            )
            IOnBoardingStackHost.StackItem.Country -> countryScreenNavigatorFactory.getScreenNavigator(
                componentContext = componentContext,
                onGoToOnboardingScreen = { countryName ->
                    stackNavSource.pushNew(IOnBoardingStackHost.StackItem.Onboarding(countryName))
                }
            )
        }
    }
}