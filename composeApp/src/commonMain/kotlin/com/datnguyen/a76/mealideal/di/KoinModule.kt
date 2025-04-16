package com.datnguyen.a76.mealideal.di

import com.datnguyen.a76.mealideal.core.data.di.provideCoreDataModule
import com.datnguyen.a76.mealideal.core.network.di.provideHttpClientModule
import com.datnguyen.a76.mealideal.feature.auth.data.di.provideAuthFeatureDataModule
import com.datnguyen.a76.mealideal.feature.auth.domain.di.provideAuthFeatureDomainModule
import com.datnguyen.a76.mealideal.feature.auth.presentation.di.provideAuthFeaturePresentationModule
import org.koin.dsl.module

fun sharedPlatformKoinModules() = listOf(
    appScopeModule,
    provideCoreDataModule,

    provideHttpClientModule,
    provideAuthFeaturePresentationModule,
    provideAuthFeatureDomainModule,
    provideAuthFeatureDataModule,
)


val appScopeModule = module {
}