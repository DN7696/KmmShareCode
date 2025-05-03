package com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.introduction

import com.arkivanov.decompose.ComponentContext
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IIntroductionNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IIntroductionNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigator
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigatorFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.OnboardingNavigator
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.permission.PermissionNavigator

class IntroductionNavigator(
    componentContext: ComponentContext,
    private val onGoToPermissionScreenAction: () -> Unit,
) : IIntroductionNavigator, ComponentContext by componentContext {
    override fun onGoToPermissionScreen() = onGoToPermissionScreenAction()
}

class IntroductionNavigatorFactory : IIntroductionNavigatorFactory {
    override fun getScreenNavigator(
        componentContext: ComponentContext,
        onGoToPermissionScreen: () -> Unit
    ): IIntroductionNavigator {
        return IntroductionNavigator(componentContext, onGoToPermissionScreen)
    }
}