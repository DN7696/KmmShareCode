package com.datnguyen.a76.mealideal.feature.auth.data.di

import com.datnguyen.a76.mealideal.feature.auth.data.repository.AuthRepository
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import org.koin.dsl.module

val provideAuthFeatureDataModule = module {
    factory<AuthGateway> {
        AuthRepository(get(), get(), get(), get(), get(), get(), get(), get())
    }
}