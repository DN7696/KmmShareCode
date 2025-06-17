package com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData

interface MealRecommendationGateway {
    suspend fun getMealRecommendation(metrics: List<MetricData>): AppResult<MealRecommendation?>
}