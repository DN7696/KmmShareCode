package com.datnguyen.a76.mealideal.feature.main.history.domain.di


import com.datnguyen.a76.mealideal.feature.main.history.domain.usecase.GetMealHistoryUseCase
import com.datnguyen.a76.mealideal.feature.main.history.domain.usecase.IGetMealHistoryUseCase
import com.datnguyen.a76.mealideal.feature.main.meal.domain.usecase.GetMealRecommendationUseCase
import com.datnguyen.a76.mealideal.feature.main.meal.domain.usecase.IGetMealRecommendationUseCase
import org.koin.dsl.module

val provideMealHistoryFeatureDomainModule = module {
    factory<IGetMealHistoryUseCase> {
        GetMealHistoryUseCase(get())
    }
}