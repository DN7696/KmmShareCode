package com.datnguyen.a76.mealideal.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import com.datnguyen.a76.mealideal.core.network.di.provideHttpClientModule
import com.datnguyen.a76.mealideal.feature.auth.data.di.provideAuthFeatureDataModule
import com.datnguyen.a76.mealideal.feature.auth.domain.di.provideAuthFeatureDomainModule
import com.datnguyen.a76.mealideal.feature.auth.presentation.di.provideAuthFeaturePresentationModule

fun initKoin(config: KoinAppDeclaration? = null) =
    startKoin {
        config?.invoke(this)
        modules(
            provideHttpClientModule,

            provideAuthFeaturePresentationModule,
            provideAuthFeatureDomainModule,
            provideAuthFeatureDataModule
        )
    }