package com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.doOnError
import com.datnguyen.a76.mealideal.core.domain.result.doOnSuccessSuspend
import com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway.SettingGateway
import com.datnguyen.a76.mealideal.core.domain.model.AppThemeSetting
import com.datnguyen.a76.mealideal.feature.main.setting.domain.model.NotificationSettings

fun interface IUpdateAppSettingUseCase :
    suspend (AppThemeSetting?, NotificationSettings?, String?) -> AppResult<Unit>

class UpdateAppSettingUseCase(
    private val settingGateway: SettingGateway
) : IUpdateAppSettingUseCase {
    override suspend fun invoke(
        newTheme: AppThemeSetting?,
        newNotification: NotificationSettings?,
        newLanguage: String?
    ): AppResult<Unit> {
        var result: AppResult<Unit> = AppResult.Error(ErrorEntity.CommonError())
        settingGateway.getAppSetting().doOnSuccessSuspend {
            val newSetting = it.data.copy(
                theme = newTheme ?: it.data.theme,
                notifications = newNotification ?: it.data.notifications,
                language = newLanguage ?: it.data.language,
            )
            result = settingGateway.saveAppSetting(newSetting)
        }.doOnError {
            result = AppResult.Error(it.errorEntity)
        }
        return result
    }

}