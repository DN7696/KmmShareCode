package com.datnguyen.a76.mealideal.feature.main.meal.datasource.di


import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationAiDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationFireStoreDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationLocalDbDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.datasource.MealRecommendationAiDataSourceImpl
import com.datnguyen.a76.mealideal.feature.main.meal.datasource.MealRecommendationFireStoreSourceImpl
import com.datnguyen.a76.mealideal.feature.main.meal.datasource.MealRecommendationLocalDbDataSourceImpl
import org.koin.dsl.module

val provideMealFeatureDataSourceModule = module {
    factory<MealRecommendationAiDataSource> {
        MealRecommendationAiDataSourceImpl(get(), get())
    }
    factory<MealRecommendationFireStoreDataSource> {
        MealRecommendationFireStoreSourceImpl()
    }
    factory<MealRecommendationLocalDbDataSource> {
        MealRecommendationLocalDbDataSourceImpl(get(), get())
    }
}