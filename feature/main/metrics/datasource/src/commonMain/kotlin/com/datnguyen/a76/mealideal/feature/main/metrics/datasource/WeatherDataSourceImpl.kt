package com.datnguyen.a76.mealideal.feature.main.metrics.datasource

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToSuccessData
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetWeatherKeyUseCase
import com.datnguyen.a76.mealideal.core.network.utils.safeApiCall
import com.datnguyen.a76.mealideal.feature.main.metrics.data.datasource.WeatherDataSource
import com.datnguyen.a76.mealideal.feature.main.metrics.data.model.WeatherApiResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class WeatherDataSourceImpl(
    private val httpClient: HttpClient,
    private val getWeatherKeyUseCase: IGetWeatherKeyUseCase,
): WeatherDataSource {
    override suspend fun getWeather(
        lat: Double,
        long: Double
    ): AppResult<WeatherApiResponse> {
        return safeApiCall<WeatherApiResponse> {
            val key = getWeatherKeyUseCase().mapResultToSuccessData()
            httpClient.get(urlString = "https://api.openweathermap.org/data/2.5/weather?lat=$lat&lon=$long&appid=$key")
        }
    }
}