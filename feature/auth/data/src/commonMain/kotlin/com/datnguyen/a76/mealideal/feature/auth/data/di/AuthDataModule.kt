package com.datnguyen.a76.mealideal.feature.auth.data.di

import com.datnguyen.a76.mealideal.feature.auth.data.repository.AuthRepository
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginSuspendUseCase
import org.koin.dsl.module

val provideAuthFeatureDataModule = module {
    factory<AuthGateway> {
        AuthRepository(get(), get(), get(), get(), get(), get(), get(), get(), get(), get())
    }
}