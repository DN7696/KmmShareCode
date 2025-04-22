package com.datnguyen.a76.mealideal.feature.main.setting.data.repository

import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway.SettingGateway
import com.datnguyen.a76.mealideal.feature.main.setting.domain.model.AppSettings
import com.datnguyen.a76.mealideal.feature.main.setting.domain.model.MetricSettings
import kotlinx.serialization.json.Json

class AppSettingRepository(defaultFactory: SettingsFactory) : SettingGateway {
    companion object {
        private const val APP_SETTING_KEY = "AppSettingRepository.APP_SETTING_KEY"
    }
    private val json = Json { ignoreUnknownKeys = true }
    private val localPreference = defaultFactory.create("app_settings")

    override suspend fun getAppSetting(): AppResult<AppSettings> {
        return try {
            val jsonString = localPreference.getStringOrNull(APP_SETTING_KEY)
            AppResult.Success(jsonString?.let {
                json.decodeFromString<AppSettings>(it)
            } ?: AppSettings())
        } catch (e: Exception) {
            AppResult.Success(AppSettings())
        }
    }

    override suspend fun saveAppSetting(appSettings: AppSettings): AppResult<Unit> {
        return try {
            val jsonString = json.encodeToString(appSettings)
            localPreference.putString(APP_SETTING_KEY, jsonString)
            AppResult.Success(Unit)
        } catch (e: Exception) {
            AppResult.Error(ErrorEntity.CommonError(message = "Failed to save app setting: ${e.message}"))
        }
    }

    override suspend fun getMetricSetting(): AppResult<MetricSettings> {
        TODO("Not yet implemented")
    }
}