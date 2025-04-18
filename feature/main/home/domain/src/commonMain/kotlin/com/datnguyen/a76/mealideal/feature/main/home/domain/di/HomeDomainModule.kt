package com.datnguyen.a76.mealideal.feature.main.home.domain.di

import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.ChatUseCase
import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.GetMealRecommendationUseCase
import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.IChatUseCase
import com.datnguyen.a76.mealideal.feature.main.home.domain.usecase.IGetMealRecommendationUseCase
import org.koin.dsl.module

val provideHomeFeatureDomainModule = module {
    factory<IChatUseCase> {
        ChatUseCase(get())
    }
    factory<IGetMealRecommendationUseCase> {
        GetMealRecommendationUseCase(get(), get())
    }
}