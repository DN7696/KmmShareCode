package com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.setting.domain.model.AppSettings
import com.datnguyen.a76.mealideal.feature.main.setting.domain.model.MetricSettings

interface SettingGateway {
    suspend fun getAppSetting(): AppResult<AppSettings>
    suspend fun saveAppSetting(appSettings: AppSettings): AppResult<Unit>
    suspend fun getMetricSetting(): AppResult<MetricSettings>
}