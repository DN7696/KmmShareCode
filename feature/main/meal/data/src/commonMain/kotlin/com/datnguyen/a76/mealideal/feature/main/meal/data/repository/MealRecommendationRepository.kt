package com.datnguyen.a76.mealideal.feature.main.meal.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.gateway.MealRecommendationGateway
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.Meal
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealRecommendation
import com.datnguyen.a76.mealideal.feature.main.meal.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.utils.MetricsHashUtil
import com.datnguyen.a76.mealideal.feature.main.nutrition.domain.model.Nutrition
import io.ktor.client.HttpClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.plus
import kotlinx.serialization.json.Json
import kotlin.time.Duration
import kotlin.time.Duration.Companion.days
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class MealRecommendationRepository(
    private val httpClient: HttpClient,
    private val database: AppDatabase,
    private val mealGateway: MealGateway
) : MealRecommendationGateway {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getMealRecommendation(metrics: List<MetricData>): AppResult<MealRecommendation?> {

        return withContext(Dispatchers.IO) {
            val metricsHash = MetricsHashUtil.calculateMetricsHash(metrics)
            val now = Clock.System.now().toEpochMilliseconds()

            database.mealRecommendationQueries.getRecommendationByMetricsHash(metricsHash, now)
                .executeAsOneOrNull()
                ?.let { row ->
                    val nutrition = if (row.caloriesGoal != null) {
                        Nutrition(
                            caloriesGoal = row.caloriesGoal?.toInt(),
                            caloriesConsumed = row.caloriesConsumed?.toInt(),
                            proteinGoal = row.proteinGoal?.toInt(),
                            proteinConsumed = row.proteinConsumed?.toInt(),
                            carbsGoal = row.carbsGoal?.toInt(),
                            carbsConsumed = row.carbsConsumed?.toInt(),
                            fatGoal = row.fatGoal?.toInt(),
                            fatConsumed = row.fatConsumed?.toInt()
                        )
                    } else null

                    val keywords = try {
                        row.keywordsJson?.let { json.decodeFromString<List<String>>(it) }
                            ?: emptyList()
                    } catch (e: Exception) {
                        emptyList()
                    }

                    val meal = Meal(
                        id = row.id,
                        name = row.name,
                        imageUrl = row.imageUrl,
                        type = row.type?.let { MealType.valueOf(it) },
                        description = row.description,
                        matchReason = row.matchReason,
                        nutrition = nutrition,
                        keywords = keywords
                    )

                    val originalMetrics = try {
                        json.decodeFromString<List<MetricData>>(row.rawMetrics)
                    } catch (e: Exception) {
                        emptyList()
                    }

                    AppResult.Success(MealRecommendation(
                        id = row.recommendationId,
                        meal = meal,
                        metrics = originalMetrics,
                        score = row.score?.toFloat() ?: 1.0f,
                        createdAt = row.createdAt ?: 0,
                        expiresAt = row.expiresAt
                    ))
                } ?: AppResult.Success(null)
//            return AppResult.Success(
//                Meal(
//                    imageUrl = "https://example.com/meal_image.jpg",
//                    type = MealType.LUNCH,
//                    name = "Cơm gà sốt nấm",
//                    description = "Món cơm gà sốt nấm đậm đà, giàu protein và thơm ngon. Một bữa trưa lý tưởng cho ngày làm việc bận rộn.",
//                    matchReason = "Phù hợp với mục tiêu tăng cơ, giảm mỡ của bạn",
//                    nutrition = Nutrition(
//                        caloriesGoal = 2000,
//                        caloriesConsumed = 1350,
//                        proteinGoal = 120,
//                        proteinConsumed = 75,
//                        carbsGoal = 250,
//                        carbsConsumed = 180,
//                        fatGoal = 60,
//                        fatConsumed = 40
//                    )
//                )
//            )
        }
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
            val expiresAt =  now.plus(1.days).toEpochMilliseconds()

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

    fun createStructuredPrompt(): String {
        return """
    Dựa trên thông tin dinh dưỡng sau đây của người dùng:
    - Giới tính: Nam
- Bị tiểu duong
- Là người việt nam
- Ở khu vực miền trung việt nam
- Hiện tại dang la mùa dong
- Đang la buổi tối
    
    Hãy đề xuất một món ăn phù hợp. 
    
    QUAN TRỌNG: Trả về kết quả CHÍNH XÁC theo định dạng JSON như sau:
    {
        "name": "Tên món ăn",
        "type": "BREAKFAST|LUNCH|DINNER|SNACK",
        "imageUrl": "URL hình ảnh (để trống nếu không có)",
        "description": "Mô tả ngắn gọn về món ăn",
        "calories": 123,
        "protein": 45,
        "carbs": 67,
        "fat": 89,
        "matchReason": "Lý do tại sao món ăn này phù hợp (Không cần nói lý do về địa lý hay vị trí của họ)"
    }
    
    CHỈ TRẢ VỀ JSON, không kèm theo text nào khác.
    """
    }

}

//class MealRecommendationService(
//    private val chatGptService: ChatGptService,
//    private val googlePlacesApi: GooglePlacesApi,
//    private val mealCacheDao: MealCacheDao
//) {
//
//    suspend fun getMealRecommendation(
//        metrics: List<MetricData>,
//        location: MetricData.Location? = null,
//        maxDistanceKm: Double = 5.0
//    ): Meal {
//        // BƯỚC 1: Lấy gợi ý món ăn từ ChatGPT (không quan tâm location)
//        val metricsHash = calculateMetricsHash(metrics)
//
//        // Kiểm tra cache
//        val cachedMeals = mealCacheDao.getMealsByMetricsHash(metricsHash)
//        val candidateMeals = if (cachedMeals.isNotEmpty()) {
//            cachedMeals.map { it.toDomainModel() }
//        } else {
//            // Yêu cầu ChatGPT trả về NHIỀU món ăn thay vì một món
//            val prompt = createMultipleMealsPrompt(metrics, 3) // Yêu cầu 3-5 món
//            val response = chatGptService.getCompletion(prompt)
//            val meals = processMultipleMealsResponse(response)
//
//            // Cache lại các món đề xuất
////            cacheMeals(meals, metricsHash)
//
//            meals
//        }
//
//        // Nếu không có location, trả về món đầu tiên từ danh sách
//        if (location == null) {
//            return candidateMeals.first()
//        }
//
//        // BƯỚC 2: Filter và rank dựa trên location
//        return findBestMealByLocation(candidateMeals, location, maxDistanceKm)
//    }
//
//    private fun createMultipleMealsPrompt(metrics: List<MetricData>, count: Int): String {
//        return """
//        Dựa trên thông tin dinh dưỡng sau đây của người dùng:
//       - Giới tính: Nam
//- Bị tiểu duong
//- Là người việt nam
//- Ở khu vực miền trung việt nam
//- Hiện tại dang la mùa dong
//- Đang la buổi tối
//
//        Hãy đề xuất $count món ăn phù hợp.
//
//        QUAN TRỌNG: Trả về kết quả CHÍNH XÁC theo định dạng JSON với mảng các món ăn như sau:
//        {
//          "meals": [
//            {
//              "name": "Tên món ăn 1",
//              "type": "BREAKFAST|LUNCH|DINNER|SNACK",
//              "description": "Mô tả ngắn gọn",
//              "calories": 123,
//              "protein": 45,
//              "carbs": 67,
//              "fat": 89,
//              "matchReason": "Lý do phù hợp",
//              "keywords": ["từ khóa 1", "từ khóa 2"]
//            },
//            {
//              "name": "Tên món ăn 2",
//              // các trường tương tự
//            }
//          ]
//        }
//
//        QUAN TRỌNG: Đảm bảo thêm trường "keywords" chứa 3-5 từ khóa tìm kiếm món ăn (ví dụ: "cơm gà", "salad", "quán ăn Việt").
//        CHỈ TRẢ VỀ JSON, không kèm theo text nào khác.
//        """
//    }
//
//    private suspend fun findBestMealByLocation(
//        meals: List<Meal>,
//        location: MetricData.Location,
//        maxDistanceKm: Double
//    ): Meal {
//        val rankedMeals = mutableListOf<Pair<Meal, PlaceResult?>>()
//
//        for (meal in meals) {
//            // Tạo query từ tên món + keywords
//            val searchQuery = "${meal.name} ${meal.keywords.joinToString(" ")}"
//
//            // Tìm kiếm nhà hàng gần đó phục vụ món này
//            val nearbyPlaces = googlePlacesApi.searchNearbyPlaces(
//                location = location,
//                query = searchQuery,
//                radiusInMeters = (maxDistanceKm * 1000).toInt(),
//                type = "restaurant" // hoặc "food"
//            )
//
//            // Tìm nhà hàng gần nhất trong danh sách
//            val nearestPlace = nearbyPlaces.minByOrNull {
//                location.distanceTo(it.location)
//            }
//
//            rankedMeals.add(Pair(meal, nearestPlace))
//        }
//
//        // Sắp xếp theo ưu tiên:
//        // 1. Có nhà hàng phục vụ món đó
//        // 2. Khoảng cách gần nhất
//        val sortedMeals = rankedMeals.sortedWith(compareBy(
//            // Ưu tiên những món có nhà hàng phục vụ
//            { it.second == null },
//            // Sau đó sắp xếp theo khoảng cách
//            { pair ->
//                pair.second?.let { place ->
//                    location.distanceTo(place.location)
//                } ?: Double.MAX_VALUE
//            }
//        ))
//
//        // Lấy món đầu tiên sau khi sắp xếp
//        val bestPair = sortedMeals.firstOrNull() ?: return meals.first()
//
//        // Nếu tìm thấy nhà hàng phục vụ món này, bổ sung thông tin
//        return if (bestPair.second != null) {
//            val place = bestPair.second!!
//            bestPair.first.copy(
//                restaurantName = place.name,
//                restaurantAddress = place.address,
//                restaurantDistance = location.distanceTo(place.location),
//                restaurantRating = place.rating
//            )
//        } else {
//            // Không tìm thấy nhà hàng nào, trả về món gốc
//            bestPair.first
//        }
//    }
//
//
//    private fun processMultipleMealsResponse(response: String): List<Meal> {
//        return try {
//            val cleanedResponse = response.trim()
//                .replace("```json", "")
//                .replace("```", "")
//
//            val jsonObject = Json.parseToJsonElement(cleanedResponse).jsonObject
//            val mealResponse = Json.decodeFromString<Meal>(cleanedResponse)
//            val mealsArray = mealResponse["meals"]?.jsonArray ?: return emptyList()
//
//            mealsArray.mapIndexed { index, element ->
//                val mealJson = element.jsonObject
//                Meal(
//                    type = try {
//                        MealType.valueOf(mealJson["type"]?.jsonPrimitive?.content ?: "LUNCH")
//                    } catch (e: Exception) { MealType.LUNCH },
//                    description = mealJson["description"]?.jsonPrimitive?.content ?: "",
//                    calories = mealJson["calories"]?.jsonPrimitive?.int ?: 0,
//                    protein = mealJson["protein"]?.jsonPrimitive?.int ?: 0,
//                    carbs = mealJson["carbs"]?.jsonPrimitive?.int ?: 0,
//                    fat = mealJson["fat"]?.jsonPrimitive?.int ?: 0,
//                    matchReason = mealJson["matchReason"]?.jsonPrimitive?.content ?: "",
//                    keywords = mealJson["keywords"]?.jsonArray?.map { it.jsonPrimitive.content } ?: emptyList()
//                )
//            }
//        } catch (e: Exception) {
////            Log.e("MealRepo", "Error parsing multiple meals: ${e.message}")
//            emptyList()
//        }
//    }
//
//    /**
//     * Tạo hash từ danh sách MetricData
//     */
//    fun calculateMetricsHash(metrics: List<MetricData>): String {
//        // Tạo chuỗi đặc trưng từ các metric
//        val hashBuilder = StringBuilder()
//
//        // Xử lý từng loại metric và thêm vào builder
//        metrics.forEach { metric ->
//            when (metric) {
//                is MetricData.Age -> {
//                    hashBuilder.append("age:")
//                    hashBuilder.append(metric.ageGroup?.name ?: "null")
//                    hashBuilder.append("|")
//                    hashBuilder.append(metric.isExactAge)
//                    hashBuilder.append(";")
//                }
//                is MetricData.Gender -> {
//                    hashBuilder.append("gender:")
//                    hashBuilder.append(metric.value?.name ?: "null")
//                    hashBuilder.append(";")
//                }
//                is MetricData.Location -> {
//                    hashBuilder.append("location:")
//                    hashBuilder.append(metric.country ?: "null")
//                    hashBuilder.append("|")
//                    hashBuilder.append(metric.region ?: "null")
//                    hashBuilder.append("|")
//                    hashBuilder.append(metric.usePreciseLocation)
//                    hashBuilder.append(";")
//                }
//                is MetricData.Health -> {
//                    hashBuilder.append("health:")
//                    metric.conditions.joinTo(hashBuilder, ",") { it.name }
//                    hashBuilder.append(";")
//                }
//                is MetricData.Weather -> {
//                    hashBuilder.append("weather:")
//                    hashBuilder.append(roundToNearest(metric.temperature ?: 0f, 2))
//                    hashBuilder.append("|")
//                    hashBuilder.append(roundToNearest(metric.humidity ?: 0f, 5))
//                    hashBuilder.append(";")
//                }
//                is MetricData.EatingHistory -> {
//                    hashBuilder.append("eating:")
//                    hashBuilder.append("pref-")
//                    metric.preferences.joinTo(hashBuilder, ",") { it.name }
//                    hashBuilder.append("|")
//                    hashBuilder.append("alg-")
//                    metric.allergies.joinTo(hashBuilder, ",") { it.name }
//                    hashBuilder.append(";")
//                }
//                is MetricData.Hobbies -> {
//                    hashBuilder.append("hobbies:")
//                    metric.activities.joinTo(hashBuilder, ",") { it.name }
//                    hashBuilder.append(";")
//                }
//            }
//        }
//
//        // Tạo MD5 hash từ chuỗi
//        return md5(hashBuilder.toString())
//    }
//
//    /**
//     * Tạo MD5 hash từ chuỗi
//     */
//    @OptIn(ExperimentalStdlibApi::class)
//    private fun md5(inputToHash: String): String {
//        val md5 = MD5()
//        val hashBytes = md5.digest(inputToHash.encodeToByteArray())
//
//        // Chuyển byte array thành hex string
//        return hashBytes.joinToString("") { byte -> byte.toHexString() }
//    }
//
//    /**
//     * Làm tròn số Int đến bội số gần nhất
//     */
//    fun roundToNearest(value: Int, nearestTo: Int): Int {
//        if (nearestTo <= 0) return value
//        val remainder = value % nearestTo
//        val halfNearestTo = nearestTo / 2
//
//        return if (remainder >= halfNearestTo) {
//            value + (nearestTo - remainder)
//        } else {
//            value - remainder
//        }
//    }
//
//    /**
//     * Làm tròn số Float đến bội số gần nhất
//     */
//    fun roundToNearest(value: Float, nearestTo: Int): Float {
//        if (nearestTo <= 0) return value
//        val divided = value / nearestTo
//        val rounded = kotlin.math.round(divided)
//        return rounded * nearestTo
//    }
//
//    /**
//     * Làm tròn số Float đến số chữ số thập phân xác định
//     */
//    fun roundToDecimals(value: Float, decimals: Int): Float {
//        val factor = 10.0f.pow(decimals)
//        return kotlin.math.round(value * factor) / factor
//    }
//
//    /**
//     * Làm tròn số Double đến bội số gần nhất
//     */
//    fun roundToNearest(value: Double, nearestTo: Int): Double {
//        if (nearestTo <= 0) return value
//        val divided = value / nearestTo
//        val rounded = kotlin.math.round(divided)
//        return rounded * nearestTo
//    }
//
//    /**
//     * Làm tròn số Double đến số chữ số thập phân xác định
//     */
//    fun roundToDecimals(value: Double, decimals: Int): Double {
//        val factor = 10.0.pow(decimals)
//        return kotlin.math.round(value * factor) / factor
//    }
//}
