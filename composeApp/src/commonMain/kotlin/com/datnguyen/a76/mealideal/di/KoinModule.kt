package com.datnguyen.a76.mealideal.di

import com.datnguyen.a76.mealideal.splash.SplashViewModel
import com.datnguyen.a76.mealideal.splash.SplashScreen
import com.datnguyen.a76.mealideal.core.data.di.provideCoreDataModule
import com.datnguyen.a76.mealideal.core.database.di.provideDatabaseModule
import com.datnguyen.a76.mealideal.core.domain.di.provideCoreDomainModule
import com.datnguyen.a76.mealideal.core.navigation.homeWrapper.IHomeWrapperScreen
import com.datnguyen.a76.mealideal.core.navigation.splash.ISplashScreen
import com.datnguyen.a76.mealideal.core.network.di.provideHttpClientModule
import com.datnguyen.a76.mealideal.core.presentation.LocationViewModel
import com.datnguyen.a76.mealideal.core.presentation.di.coreViewModelModule
import com.datnguyen.a76.mealideal.core.presentation.di.viewModelHandler
import com.datnguyen.a76.mealideal.feature.auth.data.di.provideAuthFeatureDataModule
import com.datnguyen.a76.mealideal.feature.auth.domain.di.provideAuthFeatureDomainModule
import com.datnguyen.a76.mealideal.feature.auth.presentation.di.provideAuthFeaturePresentationModule
import com.datnguyen.a76.mealideal.feature.main.home.domain.di.provideHomeFeatureDomainModule
import com.datnguyen.a76.mealideal.feature.main.home.data.di.provideHomeFeatureDataModule
import com.datnguyen.a76.mealideal.feature.main.setting.data.di.provideSettingDataFeatureModule
import com.datnguyen.a76.mealideal.feature.main.setting.domain.di.provideSettingDomainFeatureModule
import com.datnguyen.a76.mealideal.feature.main.setting.presentation.di.provideSettingFeaturePresentationModule
import com.datnguyen.a76.mealideal.feature.main.home.presentation.di.provideHomeFeaturePresentationModule
import com.datnguyen.a76.mealideal.feature.main.meal.data.di.provideMealFeatureDataModule
import com.datnguyen.a76.mealideal.feature.main.meal.domain.di.provideMealFeatureDomainModule
import com.datnguyen.a76.mealideal.feature.main.history.domain.di.provideMealHistoryFeatureDomainModule
import com.datnguyen.a76.mealideal.feature.main.meal.datasource.di.provideMealFeatureDataSourceModule
import com.datnguyen.a76.mealideal.feature.main.metrics.data.di.provideMetricsDataModule
import com.datnguyen.a76.mealideal.feature.main.metrics.datasource.di.provideMetricsDataSourceModule
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.di.provideMetricsDomainModule
import com.datnguyen.a76.mealideal.feature.main.nutrition.data.di.provideNutritionDataModule
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.di.provideNutritionDomainModule
import com.datnguyen.a76.mealideal.feature.onboarding.data.di.provideOnboardingDataModule
import com.datnguyen.a76.mealideal.feature.onboarding.domain.di.provideOnboardingDomainModule
import com.datnguyen.a76.mealideal.feature.onboarding.presentation.di.provideOnboardingFeaturePresentationModule
import com.datnguyen.a76.mealideal.homeWrapper.HomeWrapperScreen
import com.datnguyen.a76.mealideal.splash.SplashScreenState
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun sharedPlatformKoinModules() = listOf(
    appScopeModule,
    coreViewModelModule,
    provideDatabaseModule,
    provideCoreDataModule,
    provideCoreDomainModule,

    provideHttpClientModule,
    provideAuthFeaturePresentationModule,
    provideAuthFeatureDomainModule,
    provideAuthFeatureDataModule,

    provideHomeFeatureDataModule,
    provideHomeFeatureDomainModule,
    provideHomeFeaturePresentationModule,

    provideMealFeatureDataModule,
    provideMealFeatureDataSourceModule,
    provideMealFeatureDomainModule,

    provideMealHistoryFeatureDomainModule,

    provideMetricsDataModule,
    provideMetricsDataSourceModule,
    provideMetricsDomainModule,

    provideOnboardingDomainModule,
    provideOnboardingDataModule,
    provideOnboardingFeaturePresentationModule,

    provideSettingDataFeatureModule,
    provideSettingDomainFeatureModule,
    provideSettingFeaturePresentationModule,

    provideNutritionDomainModule,
    provideNutritionDataModule
)


val appScopeModule = module {
    viewModelHandler<SplashScreenState>()
    viewModel {
        SplashViewModel(get(), get(), get(), get())
    }

    viewModel {
        LocationViewModel(get())
    }

    factory<IHomeWrapperScreen> { HomeWrapperScreen() }
    single<ISplashScreen> { SplashScreen() }
}