package com.datnguyen.a76.mealideal.feature.main.metrics.data.mapper

import com.datnguyen.a76.mealideal.feature.main.metrics.data.model.WeatherApiResponse
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MealType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherCondition
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherSeason
import kotlinx.datetime.Clock

/**
 * OpenWeatherApi Temp = Kelvin
 * --> - 273.15 = C
 */
fun WeatherApiResponse.toWeatherMetrics(): WeatherMetrics {
    return WeatherMetrics(
        temperature = (main.temp - 273.15).toFloat(),
        humidity = main.humidity.toFloat(),
        weatherSeason = determineWeatherSeason(main.temp),
        weatherCondition = determineWeatherCondition(weather.firstOrNull()?.main),
        mealType = MealType.getMealTypeFromTime()
    )
}

private fun determineWeatherSeason(temperature: Double): WeatherSeason {
    return when {
        temperature >= 30 -> WeatherSeason.SUMMER
        temperature >= 25 -> WeatherSeason.SPRING
        temperature >= 20 -> WeatherSeason.AUTUMN
        else -> WeatherSeason.WINTER
    }
}

private fun determineWeatherCondition(weatherMain: String?): WeatherCondition? {
    return when (weatherMain?.lowercase()) {
        "clear" -> WeatherCondition.SUNNY
        "clouds" -> WeatherCondition.CLOUDY
        "rain", "drizzle" -> WeatherCondition.RAINY
        "snow" -> WeatherCondition.SNOWY
        "thunderstorm" -> WeatherCondition.STORMY
        "mist", "fog" -> WeatherCondition.FOGGY
        else -> null
    }
}