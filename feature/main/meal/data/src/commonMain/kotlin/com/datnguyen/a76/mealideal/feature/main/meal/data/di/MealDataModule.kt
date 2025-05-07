package com.datnguyen.a76.mealideal.feature.main.meal.data.di


import com.datnguyen.a76.mealideal.feature.main.meal.data.repository.MealRecommendationRepository
import com.datnguyen.a76.mealideal.feature.main.meal.data.repository.MealRepository
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealRecommendationGateway
import org.koin.dsl.module

val provideMealFeatureDataModule = module {
    factory<MealGateway> {
        MealRepository(get(), get(), get(), get())
    }
    factory<MealRecommendationGateway> {
        MealRecommendationRepository(get(), get(), get(), get(), get())
    }
}