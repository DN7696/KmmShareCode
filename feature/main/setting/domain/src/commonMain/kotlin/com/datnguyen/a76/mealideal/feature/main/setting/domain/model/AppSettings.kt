package com.datnguyen.a76.mealideal.feature.main.setting.domain.model

import com.datnguyen.a76.mealideal.core.domain.model.AppThemeSetting
import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
    val theme: AppThemeSetting = AppThemeSetting.System,
    val language: String? = null,
    val notifications: NotificationSettings = NotificationSettings.On
)

enum class NotificationSettings {
    On, Off
}