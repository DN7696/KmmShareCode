package com.datnguyen.a76.mealideal.feature.onboarding.presentation.di

import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.ICountryScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IIntroductionScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IOnboardingScreen
import com.datnguyen.a76.mealideal.core.navigation.detailscreens.onboarding.IPermissionScreen
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.ICountryNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IIntroductionNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IOnboardingNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.onboarding.IPermissionNavigatorFactory
import com.datnguyen.a76.mealideal.core.navigation.state.INavigationOnboardingStateFactory
import com.datnguyen.a76.mealideal.core.presentation.di.viewModelHandler
import com.datnguyen.a76.mealideal.core.presentation.screenbase.DetailScreenData
import com.datnguyen.a76.mealideal.core.presentation.screenbase.FeedDetailViewModel
import com.datnguyen.a76.mealideal.core.presentation.screenbase.FeedItem
import com.datnguyen.a76.mealideal.core.presentation.screenbase.FeedRepository
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.OnboardingNavigatorFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.OnboardingScreen
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.NavigationOnboardingStateFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.country.CountryNavigatorFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.introduction.IntroductionNavigatorFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.navigation.permission.PermissionNavigatorFactory
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.OnboardingViewModel
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.country.CountryScreen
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
    single<IOnboardingNavigatorFactory> { OnboardingNavigatorFactory() }

    single<IPermissionScreen> { PermissionScreen() }
    single<IPermissionNavigatorFactory> { PermissionNavigatorFactory() }

    single<IIntroductionScreen> { IntroductionScreen() }
    single<IIntroductionNavigatorFactory> { IntroductionNavigatorFactory() }

    single<ICountryScreen> { CountryScreen() }
    single<ICountryNavigatorFactory> { CountryNavigatorFactory() }

    // KEEP SINGLE for notify from onboarding Flow and ob from RootStack
    single<INavigationOnboardingStateFactory> {
        NavigationOnboardingStateFactory(get())
    }
}