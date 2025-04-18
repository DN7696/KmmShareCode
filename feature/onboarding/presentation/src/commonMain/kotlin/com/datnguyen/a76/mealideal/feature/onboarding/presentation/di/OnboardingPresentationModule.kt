package com.datnguyen.a76.mealideal.feature.onboarding.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IOnboardingScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.state.IOnboardingStateFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.OnboardingNavigatorFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.OnboardingScreen
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.OnboardingStateFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.OnboardingViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideOnboardingFeaturePresentationModule = module {
    viewModel {
        OnboardingViewModel(get(), get())
    }

    single<IOnboardingScreen> { OnboardingScreen() }
    single<IOnboardingNavigatorFactory> { OnboardingNavigatorFactory() }

    // KEEP SINGLE for notify from onboarding Flow and ob from RootStack
    single<IOnboardingStateFactory> {
        OnboardingStateFactory(get())
    }
}