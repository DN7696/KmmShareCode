package com.datnguyen.a76.mealideal.feature.onboarding.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.onboarding.IIntroductionScreen
import com.datnguyen.a76.mealideal.core.navigation.onboarding.IOnboardingScreen
import com.datnguyen.a76.mealideal.core.navigation.onboarding.IPermissionScreen
import com.datnguyen.a76.mealideal.core.navigation.onboarding.ISelectCountryScreen
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationOnboardingStateFactory
import com.datnguyen.a76.mealideal.core.presentation.di.viewModelHandler
import com.datnguyen.a76.mealideal.core.presentation.screenbase.DetailScreenData
import com.datnguyen.a76.mealideal.core.presentation.screenbase.FeedDetailViewModel
import com.datnguyen.a76.mealideal.core.presentation.screenbase.FeedItem
import com.datnguyen.a76.mealideal.core.presentation.screenbase.FeedRepository
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.OnboardingScreen
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.NavigationOnboardingStateFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.OnboardingViewModel
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.country.SelectCountryScreen
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.country.CountryScreenState
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.country.CountryViewModel
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.introduction.IntroductionScreen
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.permission.PermissionScreen
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.state.OnboardingSuccessDataState
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val provideOnboardingFeaturePresentationModule = module {
    viewModelHandler<OnboardingSuccessDataState>()
    viewModelHandler<CountryScreenState>()
    viewModel {
        OnboardingViewModel(get(), get(), get(), get(), get())
    }
    viewModel {
        CountryViewModel(get(), get())
    }

    viewModelHandler<DetailScreenData<FeedItem>>()
    factory {
        FeedRepository()
    }
    viewModel {
        FeedDetailViewModel(get(), get())
    }

    single<IOnboardingScreen> { OnboardingScreen() }
    single<IPermissionScreen> { PermissionScreen() }
    single<IIntroductionScreen> { IntroductionScreen() }
    single<ISelectCountryScreen> { SelectCountryScreen() }

    // KEEP SINGLE for notify from onboarding Flow and ob from RootStack
    single<INavigationOnboardingStateFactory> {
        NavigationOnboardingStateFactory(get())
    }
}