package com.datnguyen.a76.mealideal.feature.main.meal.domain.di


import com.datnguyen.a76.mealideal.feature.main.meal.domain.usecase.GetMealRecommendationUseCase
import com.datnguyen.a76.mealideal.feature.main.meal.domain.usecase.IGetMealRecommendationUseCase
import org.koin.dsl.module

val provideMealFeatureDomainModule = module {
    factory<IGetMealRecommendationUseCase> {
        GetMealRecommendationUseCase(get(), get())
    }
}