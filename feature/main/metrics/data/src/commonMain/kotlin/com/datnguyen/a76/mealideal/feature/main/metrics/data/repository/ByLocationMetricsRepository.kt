package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentLocationFromCacheUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.base.BaseMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.location.LocationMetrics
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class ByLocationMetricsRepository(
    private val getCurrentLocationFromCacheUseCase: IGetCurrentLocationFromCacheUseCase,
    database: AppDatabase,
    json: Json,
    getCurrentUserUseCase: IGetCurrentUserUseCase
) : BaseMetricsRepository<LocationMetrics>(database, json, getCurrentUserUseCase) {
    override val type: MetricType = MetricType.Location

    override fun getDefaultValue(): LocationMetrics = LocationMetrics()

    override fun getSerializer(): KSerializer<LocationMetrics> = LocationMetrics.serializer()

    override suspend fun updateMetrics(newData: MetricData): AppResult<Unit> {
        val locationFromCache = getCurrentLocationFromCacheUseCase()
        var finalMetricToSaveToDb = newData
        val currentMetrics = finalMetricToSaveToDb as LocationMetrics
        if (finalMetricToSaveToDb.isMetricHasSetting()) {
            finalMetricToSaveToDb = LocationMetrics(
                country = currentMetrics.country,
                locationName = currentMetrics.locationName
                    ?: locationFromCache?.name,
                approximateLocation = currentMetrics.approximateLocation ?: locationFromCache?.name,
                latitude = currentMetrics.latitude,
                longitude = currentMetrics.longitude,
            )
        } else {
            locationFromCache?.let {
                finalMetricToSaveToDb = LocationMetrics(
                    country = currentMetrics.country,
                    locationName = locationFromCache.name,
                    latitude = locationFromCache.lat ?: 0.0,
                    longitude = locationFromCache.long ?: 0.0,
                )
            }
        }

        return super.updateMetrics(finalMetricToSaveToDb)
    }
}