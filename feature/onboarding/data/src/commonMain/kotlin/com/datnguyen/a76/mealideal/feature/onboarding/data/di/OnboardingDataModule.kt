package com.datnguyen.a76.mealideal.feature.onboarding.data.di

import com.datnguyen.a76.mealideal.feature.onboarding.data.repository.CountryRepository
import com.datnguyen.a76.mealideal.feature.onboarding.data.repository.OnboardingRepository
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.CountryGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.OnboardingGateway
import org.koin.dsl.module

val provideOnboardingDataModule = module {
    factory<OnboardingGateway> {
        OnboardingRepository(get())
    }
    factory<CountryGateway> {
        CountryRepository(get())
    }
}