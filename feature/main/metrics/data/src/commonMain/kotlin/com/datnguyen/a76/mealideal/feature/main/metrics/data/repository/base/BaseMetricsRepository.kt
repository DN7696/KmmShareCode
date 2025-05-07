package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.base

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.data.utils.safeDatabaseCall
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.mapResultToSuccessData
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import kotlinx.datetime.Clock
import kotlinx.serialization.json.Json

abstract class BaseMetricsRepository<T : MetricData>(
    private val database: AppDatabase,
    val json: Json = Json { ignoreUnknownKeys = true },
    private val getCurrentUserUseCase: IGetCurrentUserUseCase
) : MetricSourceGateway {

    override suspend fun collect(): AppResult<MetricData> {
        val userId = getCurrentUserUseCase().mapResultToSuccessData()?.uid
            ?: return AppResult.Error(ErrorEntity.AuthError)

        return safeDatabaseCall {
            val metric = database.userMetricsQueries.getMetricByType(userId, type.name)
                .executeAsOneOrNull()

            if (metric != null) {
//                json.decodeFromString<T>(metric.jsonData)
                json.decodeFromString(getSerializer(), metric.jsonData).apply {
                    updatedAt = metric.updatedAt
                }
            } else {
                getDefaultValue()
            }
        }
    }

    override suspend fun updateMetrics(newData: MetricData): AppResult<Unit> {
        val userId = getCurrentUserUseCase().mapResultToSuccessData()?.uid
            ?: return AppResult.Error(ErrorEntity.AuthError)

        return safeDatabaseCall {
            val metrics = newData as? T ?: return@safeDatabaseCall

            database.userMetricsQueries.insertOrReplaceMetric(
                userId = userId,
                metricType = type.name,
                jsonData = json.encodeToString(getSerializer(), metrics),
                updatedAt = Clock.System.now().toEpochMilliseconds()
            )
        }
    }

    protected abstract fun getDefaultValue(): T
    protected abstract fun getSerializer(): kotlinx.serialization.KSerializer<T>

}