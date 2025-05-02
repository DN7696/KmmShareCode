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
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.health.HealthMetrics
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class ByHealthMetricsRepository(
    database: AppDatabase,
    json: Json,
    getCurrentUserUseCase: IGetCurrentUserUseCase
) : BaseMetricsRepository<HealthMetrics>(database, json, getCurrentUserUseCase) {
    override val type: MetricType = MetricType.Health

    override fun getDefaultValue(): HealthMetrics = HealthMetrics()

    override fun getSerializer(): KSerializer<HealthMetrics> = HealthMetrics.serializer()
}