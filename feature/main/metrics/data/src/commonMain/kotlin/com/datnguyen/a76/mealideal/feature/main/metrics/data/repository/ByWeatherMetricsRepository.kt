package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.base.BaseMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.weather.WeatherMetrics
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class ByWeatherMetricsRepository(
    database: AppDatabase,
    json: Json,
    getCurrentUserUseCase: IGetCurrentUserUseCase
) : BaseMetricsRepository<WeatherMetrics>(database, json, getCurrentUserUseCase) {
    override val type: MetricType = MetricType.Weather

    override fun getDefaultValue(): WeatherMetrics = WeatherMetrics()

    override fun getSerializer(): KSerializer<WeatherMetrics> = WeatherMetrics.serializer()
}