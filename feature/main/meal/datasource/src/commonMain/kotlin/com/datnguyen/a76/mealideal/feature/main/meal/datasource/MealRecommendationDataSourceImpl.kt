package com.datnguyen.a76.mealideal.feature.main.meal.datasource

import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToSuccessData
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.network.requestLogger
import com.datnguyen.a76.mealideal.core.network.utils.InstantSerializer
import com.datnguyen.a76.mealideal.core.network.utils.safeApiCall
import com.datnguyen.a76.mealideal.feature.main.meal.data.datasource.MealRecommendationDataSource
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpHeaders.ContentType
import io.ktor.http.contentType
import io.ktor.http.headers
import io.ktor.serialization.kotlinx.json.json
import kotlinx.datetime.Instant
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.modules.SerializersModule

class MealRecommendationDataSourceImpl(
    private val httpClient: HttpClient,
    private val getAiKeyUseCase: IGetAiKeyUseCase
) : MealRecommendationDataSource {

    override suspend fun getMealRecommendation(prompt: String): AppResult<MealRecommendation?> {
        return AppResult.Success(mockMealRecommendations.random())
        safeApiCall<String> {
            val x = "https://api-inference.huggingface.co/models/distilgpt2"
            httpClient.post(x) {
                header(HttpHeaders.Authorization, "Bearer ${AppPublicConfig.AI_KEY}")

                val jsonBody = buildJsonObject {
                    put("inputs", prompt)
                }
                setBody(jsonBody)
            }
        }

        return AppResult.Success(null)
    }

    override suspend fun saveRecommendation(
        metrics: List<MetricData>,
        meal: Meal,
        score: Float
    ): AppResult<String> {
        TODO("Not yet implemented")
    }

    private val mockMealRecommendations = listOf(
        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/top-view-table-full-food_23-2149209253.jpg?semt=ais_hybrid&w=740",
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
        ),

        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/delicious-vietnamese-food-including-pho-ga-noodles-spring-rolls-white-table_181624-34062.jpg?w=740",
                type = MealType.BREAKFAST,
                name = "Phở gà",
                description = "Phở gà nóng hổi với nước dùng thanh ngọt, thịt gà mềm và bánh phở dai. Bữa sáng Việt Nam truyền thống.",
                matchReason = "Cung cấp năng lượng khởi động cho ngày mới",
                nutrition = Nutrition(
                    caloriesGoal = 2000,
                    caloriesConsumed = 420,
                    proteinGoal = 120,
                    proteinConsumed = 28,
                    carbsGoal = 250,
                    carbsConsumed = 65,
                    fatGoal = 60,
                    fatConsumed = 8
                )
            ),
            metrics = emptyList()
        ),

        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/grilled-fish-vegetables_1339-2487.jpg?w=740",
                type = MealType.DINNER,
                name = "Cá nướng rau củ",
                description = "Cá phi lê nướng với rau củ tươi ngon, ít dầu mỡ. Bữa tối nhẹ nhàng và bổ dưỡng cho sức khỏe.",
                matchReason = "Giàu omega-3, ít calo, phù hợp bữa tối healthy",
                nutrition = Nutrition(
                    caloriesGoal = 2000,
                    caloriesConsumed = 1680,
                    proteinGoal = 120,
                    proteinConsumed = 95,
                    carbsGoal = 250,
                    carbsConsumed = 195,
                    fatGoal = 60,
                    fatConsumed = 45
                )
            ),
            metrics = emptyList()
        ),

        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/fresh-fruit-salad-bowl_23-2148262459.jpg?w=740",
                type = MealType.SNACK,
                name = "Salad trái cây sữa chua",
                description = "Hỗn hợp trái cây tươi với sữa chua Hy Lạp, hạt chia và mật ong. Món ăn vặt bổ dưỡng và giải khát.",
                matchReason = "Cung cấp vitamin, chất xơ và probiotics tốt cho tiêu hóa",
                nutrition = Nutrition(
                    caloriesGoal = 2000,
                    caloriesConsumed = 850,
                    proteinGoal = 120,
                    proteinConsumed = 42,
                    carbsGoal = 250,
                    carbsConsumed = 125,
                    fatGoal = 60,
                    fatConsumed = 18
                )
            ),
            metrics = emptyList()
        ),

        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/traditional-vietnamese-soup-pho-bo-with-herbs-meat-rice-noodles_2829-10406.jpg?w=740",
                type = MealType.LUNCH,
                name = "Bún bò Huế",
                description = "Bún bò Huế cay nồng với nước dùng đậm đà, thịt bò và chả. Hương vị miền Trung đặc trưng đầy thơm ngon.",
                matchReason = "Bổ sung collagen từ xương, tốt cho khớp xương",
                nutrition = Nutrition(
                    caloriesGoal = 2000,
                    caloriesConsumed = 1420,
                    proteinGoal = 120,
                    proteinConsumed = 78,
                    carbsGoal = 250,
                    carbsConsumed = 185,
                    fatGoal = 60,
                    fatConsumed = 38
                )
            ),
            metrics = emptyList()
        ),

        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/quinoa-bowl-with-vegetables_23-2148262891.jpg?w=740",
                type = MealType.DINNER,
                name = "Quinoa bowl rau củ",
                description = "Tô quinoa với rau củ nướng, alpaca, cà chua bi và sốt tahini. Bữa tối clean eating hoàn hảo.",
                matchReason = "Siêu thực phẩm quinoa, giàu protein thực vật",
                nutrition = Nutrition(
                    caloriesGoal = 2000,
                    caloriesConsumed = 1750,
                    proteinGoal = 120,
                    proteinConsumed = 88,
                    carbsGoal = 250,
                    carbsConsumed = 210,
                    fatGoal = 60,
                    fatConsumed = 42
                )
            ),
            metrics = emptyList()
        ),

        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/pancakes-with-berries_1339-2089.jpg?w=740",
                type = MealType.BREAKFAST,
                name = "Bánh pancake yến mạch",
                description = "Bánh pancake yến mạch với quả mọng tươi và mật ong. Bữa sáng giàu chất xơ và vitamin tự nhiên.",
                matchReason = "Cung cấp năng lượng từ carb phức hợp, no lâu",
                nutrition = Nutrition(
                    caloriesGoal = 2000,
                    caloriesConsumed = 380,
                    proteinGoal = 120,
                    proteinConsumed = 15,
                    carbsGoal = 250,
                    carbsConsumed = 68,
                    fatGoal = 60,
                    fatConsumed = 12
                )
            ),
            metrics = emptyList()
        ),

        MealRecommendation(
            meal = Meal(
                imageUrl = "https://img.freepik.com/free-photo/smoothie-bowl-with-fruits_23-2148262847.jpg?w=740",
                type = MealType.SNACK,
                name = "Smoothie bowl bơ chuối",
                description = "Smoothie bowl từ bơ, chuối, dâu tây và granola. Món ăn vặt bổ dưỡng và Instagram-able.",
                matchReason = "Chứa chất béo lành mạnh từ bơ và protein từ hạt",
                nutrition = Nutrition(
                    caloriesGoal = 2000,
                    caloriesConsumed = 920,
                    proteinGoal = 120,
                    proteinConsumed = 48,
                    carbsGoal = 250,
                    carbsConsumed = 135,
                    fatGoal = 60,
                    fatConsumed = 28
                )
            ),
            metrics = emptyList()
        )
    )
}