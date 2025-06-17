package com.datnguyen.a76.mealideal.feature.main.meal.data.datasource

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

interface MealRecommendationFireStoreDataSource {
    suspend fun getMealRecommendation(metricsHash: String): AppResult<MealRecommendation?>
    suspend fun saveRecommendation(
        metricsHash: String,
        mealRecommendation: MealRecommendation
    ): AppResult<String>
}