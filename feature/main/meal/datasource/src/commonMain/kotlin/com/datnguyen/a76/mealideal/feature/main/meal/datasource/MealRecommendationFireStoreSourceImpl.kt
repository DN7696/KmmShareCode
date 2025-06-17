package com.datnguyen.a76.mealideal.feature.main.meal.datasource

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationFireStoreDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

class MealRecommendationFireStoreSourceImpl: MealRecommendationFireStoreDataSource {

    override suspend fun getMealRecommendation(metricsHash: String): AppResult<MealRecommendation?> {
        return AppResult.Success(null)
    }

    override suspend fun saveRecommendation(
        metricsHash: String,
        mealRecommendation: MealRecommendation
    ): AppResult<String> {
        return AppResult.Success("")
    }
}