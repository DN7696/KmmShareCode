package com.datnguyen.a76.mealideal.feature.main.home.domain.di

import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.ChatUseCase
import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.IChatUseCase
import org.koin.dsl.module

val provideHomeFeatureDomainModule = module {
    factory<IChatUseCase> {
        ChatUseCase(get())
    }
}