package com.datnguyen.a76.mealideal.feature.main.meal.datasource

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationLocalDbDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.utils.MetricsHashUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.datetime.Clock
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.days
import kotlin.uuid.Uuid

class MealRecommendationLocalDbDataSourceImpl(
    private val database: AppDatabase,
    private val mealGateway: MealGateway,
) : MealRecommendationLocalDbDataSource {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getMealRecommendation(metricsHash: String): AppResult<MealRecommendation?> {
        return AppResult.Success(null)
    }

    override suspend fun saveRecommendation(
        metricsHash: String,
        mealRecommendation: MealRecommendation
    ): AppResult<String> {
        return AppResult.Success("")
//        return withContext(Dispatchers.IO) {
//            // Save meal first
//            val mealId = mealGateway.saveMeal(meal)
//
//            // Calculate metrics hash
//            val metricsHash = MetricsHashUtil.calculateMetricsHash(metrics)
//
//            // Serialize metrics to JSON
//            val rawMetrics = json.encodeToString(metrics)
//
//            // Get current time
//            val now = Clock.System.now()
//            val nowMs = now.toEpochMilliseconds()
//
//            // Set expiration (24 hours from now)
//            val expiresAt = now.plus(1.days).toEpochMilliseconds()
//
//            // Create recommendation ID
//            val recommendationId = Uuid.random().toString()
//
//            // Save recommendation
//            database.mealRecommendationQueries.insertRecommendation(
//                id = recommendationId,
//                metricsHash = metricsHash,
//                rawMetrics = rawMetrics,
//                mealId = mealId,
//                score = score.toDouble(),
//                createdAt = nowMs,
//                expiresAt = expiresAt
//            )
//
//            AppResult.Success(recommendationId)
//        }
    }
}