package com.datnguyen.a76.mealideal.feature.main.meal.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealRecommendationGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.usecase.IGetMetricsPromptUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.utils.MetricsHashUtil
import dev.icerock.moko.resources.format
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.datetime.Clock
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.days
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class MealRecommendationRepository(
    private val mealRecommendationDataSource: MealRecommendationDataSource,
    private val database: AppDatabase,
    private val mealGateway: MealGateway,
    private val getMetricsPromptUseCase: IGetMetricsPromptUseCase,
    private val mokoResByNativeCall: MokoResByNativeCall
) : MealRecommendationGateway {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getMealRecommendation(metrics: List<MetricData>): AppResult<MealRecommendation?> {


        //
        val metricPrompt = getMetricsPromptUseCase(metrics)
        val finalPrompt = getMealRecommendationPrompt(metricPrompt)
        return mealRecommendationDataSource.getMealRecommendation(finalPrompt)
    }


    @OptIn(ExperimentalUuidApi::class)
    override suspend fun saveRecommendation(
        metrics: List<MetricData>,
        meal: Meal,
        score: Float
    ): AppResult<String> {
        return withContext(Dispatchers.IO) {
            // Save meal first
            val mealId = mealGateway.saveMeal(meal)

            // Calculate metrics hash
            val metricsHash = MetricsHashUtil.calculateMetricsHash(metrics)

            // Serialize metrics to JSON
            val rawMetrics = json.encodeToString(metrics)

            // Get current time
            val now = Clock.System.now()
            val nowMs = now.toEpochMilliseconds()

            // Set expiration (24 hours from now)
            val expiresAt = now.plus(1.days).toEpochMilliseconds()

            // Create recommendation ID
            val recommendationId = Uuid.random().toString()

            // Save recommendation
            database.mealRecommendationQueries.insertRecommendation(
                id = recommendationId,
                metricsHash = metricsHash,
                rawMetrics = rawMetrics,
                mealId = mealId,
                score = score.toDouble(),
                createdAt = nowMs,
                expiresAt = expiresAt
            )

            AppResult.Success(recommendationId)
        }
    }

    suspend fun processChatGptResponse(response: String): Meal? {
        return try {
            val cleanedResponse = response.trim()
                .replace("```json", "")
                .replace("```", "")

            val mealResponse = Json.decodeFromString<Meal>(cleanedResponse)

            Meal(
                name = mealResponse.name,
                type = try {
                    MealType.valueOf(mealResponse.type.toString())
                } catch (e: Exception) {
                    MealType.LUNCH
                },
                imageUrl = mealResponse.imageUrl,
                description = mealResponse.description,
                matchReason = mealResponse.matchReason
            )
        } catch (e: Exception) {
            null
        }
    }

    private fun getMealRecommendationPrompt(metricPrompts: List<String>): String {
        val userInfo = metricPrompts.joinToString("-")
        return mokoResByNativeCall.getString(
            SharedRes.strings.final_structured_prompt.format(
                userInfo
            )
        )
    }
}
