package com.datnguyen.a76.mealideal.feature.onboarding.domain.di

import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.CheckOnboardedUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.GetCountriesUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.ICheckOnboardedUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.IGetCountriesUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.IOnboardingUseCase
import com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase.OnboardingUseCase
import org.koin.dsl.module

val provideOnboardingDomainModule = module {
    factory<IOnboardingUseCase> {
        OnboardingUseCase(get(), get(), get())
    }

    factory<ICheckOnboardedUseCase> {
        CheckOnboardedUseCase(get())
    }

    factory<IGetCountriesUseCase> {
        GetCountriesUseCase(get())
    }
}