package com.datnguyen.a76.mealideal.feature.main.metrics.data.datasource

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.metrics.data.model.WeatherApiResponse

interface WeatherDataSource {
    suspend fun getWeather(lat: Double, long: Double): AppResult<WeatherApiResponse>
}