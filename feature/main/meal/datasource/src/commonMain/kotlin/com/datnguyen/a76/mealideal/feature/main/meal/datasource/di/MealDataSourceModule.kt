package com.datnguyen.a76.mealideal.feature.main.meal.datasource.di


import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.data.repository.MealRecommendationRepository
import com.datnguyen.a76.mealideal.feature.main.meal.data.repository.MealRepository
import com.datnguyen.a76.mealideal.feature.main.meal.datasource.MealRecommendationDataSourceImpl
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealRecommendationGateway
import org.koin.dsl.module

val provideMealFeatureDataSourceModule = module {
    factory<MealRecommendationDataSource> {
        MealRecommendationDataSourceImpl(get(), get())
    }
}