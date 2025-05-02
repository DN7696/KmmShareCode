package com.datnguyen.a76.mealideal.feature.main.metrics.data.repository

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.main.metrics.data.repository.base.BaseMetricsRepository
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.MetricType
import com.datnguyen.a76.mealideal.feature.main.metrics.domain.model.gender.GenderMetrics
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class ByGenderMetricsRepository(
    database: AppDatabase,
    json: Json,
    getCurrentUserUseCase: IGetCurrentUserUseCase
) : BaseMetricsRepository<GenderMetrics>(database, json, getCurrentUserUseCase) {
    override val type: MetricType = MetricType.Gender

    override fun getDefaultValue(): GenderMetrics = GenderMetrics()

    override fun getSerializer(): KSerializer<GenderMetrics> = GenderMetrics.serializer()
}