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
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition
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
        val x = getMetricsPromptUseCase(metrics)
        println("gargadrg ${getMealRecommendationPrompt(x)}")


//        return withContext(Dispatchers.IO) {
//            val metricsHash = MetricsHashUtil.calculateMetricsHash(metrics)
//            val now = Clock.System.now().toEpochMilliseconds()
//            val x = getMetricsPromptUseCase(metrics)
//            println("gargadrg ${getMealRecommendationPrompt(x)}")
//            database.mealRecommendationQueries.getRecommendationByMetricsHash(metricsHash, now)
//
//                .executeAsOneOrNull()
//                ?.let { row ->
//                    val nutrition = if (row.caloriesGoal != null) {
//                        Nutrition(
//                            caloriesGoal = row.caloriesGoal?.toInt(),
//                            caloriesConsumed = row.caloriesConsumed?.toInt(),
//                            proteinGoal = row.proteinGoal?.toInt(),
//                            proteinConsumed = row.proteinConsumed?.toInt(),
//                            carbsGoal = row.carbsGoal?.toInt(),
//                            carbsConsumed = row.carbsConsumed?.toInt(),
//                            fatGoal = row.fatGoal?.toInt(),
//                            fatConsumed = row.fatConsumed?.toInt()
//                        )
//                    } else null
//
//                    val keywords = try {
//                        row.keywordsJson?.let { json.decodeFromString<List<String>>(it) }
//                            ?: emptyList()
//                    } catch (e: Exception) {
//                        emptyList()
//                    }
//
//                    val meal = Meal(
//                        id = row.id,
//                        name = row.name,
//                        imageUrl = row.imageUrl,
//                        type = row.type?.let { MealType.valueOf(it) },
//                        description = row.description,
//                        matchReason = row.matchReason,
//                        nutrition = nutrition,
//                        keywords = keywords
//                    )
//
//                    val originalMetrics = try {
//                        json.decodeFromString<List<MetricData>>(row.rawMetrics)
//                    } catch (e: Exception) {
//                        emptyList()
//                    }
//
//                    AppResult.Success(MealRecommendation(
//                        id = row.recommendationId,
//                        meal = meal,
//                        metrics = originalMetrics,
//                        score = row.score?.toFloat() ?: 1.0f,
//                        createdAt = row.createdAt ?: 0,
//                        expiresAt = row.expiresAt
//                    ))
//                } ?: AppResult.Success(null)
        return AppResult.Success(
            MealRecommendation(
                meal = Meal(
                    imageUrl = "https://example.com/meal_image.jpg",
                    type = MealType.LUNCH,
                    name = "Cơm gà sốt nấm",
                    description = "Món cơm gà sốt nấm đậm đà, giàu protein và thơm ngon. Một bữa trưa lý tưởng cho ngày làm việc bận rộn.",
                    matchReason = "Phù hợp với mục tiêu tăng cơ, giảm mỡ của bạn",
                    nutrition = Nutrition(
                        caloriesGoal = 2000,
                        caloriesConsumed = 1350,
                        proteinGoal = 120,
                        proteinConsumed = 75,
                        carbsGoal = 250,
                        carbsConsumed = 180,
                        fatGoal = 60,
                        fatConsumed = 40
                    )
                ),
                metrics = emptyList()
            )
        )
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
