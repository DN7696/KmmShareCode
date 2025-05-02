package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.base.BaseMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.age.AgeMetrics
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class ByAgeMetricsRepository(
    database: AppDatabase,
    json: Json,
    getCurrentUserUseCase: IGetCurrentUserUseCase
) : BaseMetricsRepository<AgeMetrics>(database, json, getCurrentUserUseCase) {
    override val type: MetricType = MetricType.Age

    override fun getDefaultValue(): AgeMetrics = AgeMetrics()

    override fun getSerializer(): KSerializer<AgeMetrics> = AgeMetrics.serializer()
}