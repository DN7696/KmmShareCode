package com.datnguyen.a76.mealideal.feature.auth.domain.di

import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginSuspendUseCase
import org.koin.dsl.module

val provideAuthFeatureDomainModule = module {
    factory<ILoginFlowUseCase> {
        LoginFlowUseCase(get())
    }
    factory<ILoginSuspendUseCase> {
        LoginSuspendUseCase(get())
    }
}