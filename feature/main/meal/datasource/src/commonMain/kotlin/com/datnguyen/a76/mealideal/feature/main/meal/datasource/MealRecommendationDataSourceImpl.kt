package com.datnguyen.a76.mealideal.feature.main.meal.datasource

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import io.ktor.client.HttpClient

class MealRecommendationDataSourceImpl(
    private val httpClient: HttpClient,
) : MealRecommendationDataSource {
    override suspend fun getMealRecommendation(metrics: List<MetricData>): AppResult<MealRecommendation?> {
        TODO("Not yet implemented")
    }

    override suspend fun saveRecommendation(
        metrics: List<MetricData>,
        meal: Meal,
        score: Float
    ): AppResult<String> {
        TODO("Not yet implemented")
    }

}