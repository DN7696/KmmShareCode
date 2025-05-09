package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.data.utils.safeApiCall
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToSuccessData
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToType
import com.datnguyen.a76.mealideal.core.domain.result.returnOnSuccessOrElse
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetWeatherKeyUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.data.mapper.toWeatherMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.data.model.WeatherApiResponse
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.base.BaseMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import kotlinx.datetime.Clock
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class ByWeatherMetricsRepository(
    private val httpClient: HttpClient,
    private val getWeatherKeyUseCase: IGetWeatherKeyUseCase,
    private val getLocationFromCacheUseCase: IGetCurrentLocationFromCacheUseCase,
    database: AppDatabase,
    json: Json,
    getCurrentUserUseCase: IGetCurrentUserUseCase
) : BaseMetricsRepository<WeatherMetrics>(database, json, getCurrentUserUseCase) {
    override val type: MetricType = MetricType.Weather

    override fun getDefaultValue(): WeatherMetrics = WeatherMetrics()

    override fun getSerializer(): KSerializer<WeatherMetrics> = WeatherMetrics.serializer()

    override suspend fun collect(): AppResult<MetricData> {
        val weatherFromDb = super.collect()

        val invokeGetWeatherDataFromApi: suspend (Double, Double) -> AppResult<MetricData> = { lat, lng ->
            val apiWeatherRes = safeApiCall<WeatherApiResponse> {
                val key = getWeatherKeyUseCase().mapResultToSuccessData()
                httpClient.get(urlString = "https://api.openweathermap.org/data/2.5/weather?lat=$lat&lon=$lng&appid=$key")
            }

            val newMetricsWithLatestWeather =
                apiWeatherRes.mapResultToType { it.toWeatherMetrics() }

            // Save back to db
            newMetricsWithLatestWeather.mapResultToSuccessData()?.let {
                updateMetrics(it)
            }

            newMetricsWithLatestWeather.mapResultToType { it }
        }

        return weatherFromDb.returnOnSuccessOrElse(
            onSuccessValue = { dataFromDb ->
                val latestTimeUpdateWeather = dataFromDb.data.updatedAt

                // Nếu thời gian cập nhật là null hoặc đã quá 30 phút
                if (latestTimeUpdateWeather == null ||
                    Clock.System.now()
                        .toEpochMilliseconds() - latestTimeUpdateWeather > 30 * 60 * 1000
                ) {
                    val locationFromCache = getLocationFromCacheUseCase()
                    if (locationFromCache?.lat != null && locationFromCache.long != null) {
                        invokeGetWeatherDataFromApi(locationFromCache.lat!!, locationFromCache.long!!)
                    } else {
                        dataFromDb
                    }
                } else {
                    dataFromDb
                }
            },
            onElseValue = {
                val locationFromCache = getLocationFromCacheUseCase()
                if (locationFromCache?.lat != null && locationFromCache.long != null) {
                    invokeGetWeatherDataFromApi(locationFromCache.lat!!, locationFromCache.long!!)
                } else {
                    AppResult.Success(LocationMetrics())
                }
            }
        )
    }

    override suspend fun updateMetrics(newData: MetricData): AppResult<Unit> {
        if (newData.isMetricHasSetting())
            return super.updateMetrics(newData)

        val locationFromCache = getLocationFromCacheUseCase()
        if (locationFromCache?.lat != null && locationFromCache.long != null) {
            val apiWeatherRes = safeApiCall<WeatherApiResponse> {
                val key = getWeatherKeyUseCase().mapResultToSuccessData()
                httpClient.get(urlString = "https://api.openweathermap.org/data/2.5/weather?lat=${locationFromCache.lat}&lon=${locationFromCache.long}&appid=$key")
            }

            val newMetricsWithLatestWeather =
                apiWeatherRes.mapResultToType { it.toWeatherMetrics() }

            // Save back to db
            newMetricsWithLatestWeather.mapResultToSuccessData()?.let {
                super.updateMetrics(it)
            }

            return newMetricsWithLatestWeather.mapResultToType { }
        }

        return AppResult.Success(Unit)
    }
}