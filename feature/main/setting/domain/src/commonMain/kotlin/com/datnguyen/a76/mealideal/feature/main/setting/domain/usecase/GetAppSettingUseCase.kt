package com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway.SettingGateway
import com.datnguyen.a76.mealideal.feature.main.setting.domain.model.AppSettings

fun interface IGetAppSettingUseCase : suspend () -> AppResult<AppSettings>

class GetAppSettingUseCase(
    private val settingGateway: SettingGateway
) : IGetAppSettingUseCase {
    override suspend fun invoke(): AppResult<AppSettings> {
        return settingGateway.getAppSetting()
    }
}