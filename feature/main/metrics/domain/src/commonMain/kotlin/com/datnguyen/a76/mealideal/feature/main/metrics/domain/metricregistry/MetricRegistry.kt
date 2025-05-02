package com.datnguyen.a76.mealideal.feature.main.metrics.domain.metricregistry

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.gateway.MetricSourceGateway
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricData
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.coroutineScope

class MetricRegistry {
    private val metrics = mutableMapOf<MetricType, MetricSourceGateway>()

    fun register(metric: MetricSourceGateway) {
        metrics[metric.type] = metric
    }

    fun unregister(type: MetricType) {
        metrics.remove(type)
    }

    suspend fun collectAll(): List<AppResult<MetricData>> {
        return metrics.map { (_, metric) ->
            metric.collect()
        }
    }

    suspend fun collect(types: Set<MetricType>): List<AppResult<MetricData>> {
        return metrics.filterKeys { it in types }
            .map { (_, metric) ->
                metric.collect()
            }
    }

    suspend fun saveMetrics(newMetrics: List<MetricData>): AppResult<Unit> = coroutineScope {
        val saveOperations = newMetrics.mapNotNull { metric ->
            metrics[metric.type]?.let { gateway ->
                async(Dispatchers.IO) {
                    gateway.updateMetrics(metric)
                }
            }
        }

        return@coroutineScope try {
            saveOperations.awaitAll()
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(ErrorEntity.CommonError(message = e.message ?: ""))
        }
    }
}