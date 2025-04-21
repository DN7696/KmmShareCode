package com.datnguyen.a76.mealideal.feature.main.setting.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
    val theme: AppThemeSetting,
    val language: String,
    val notifications: NotificationSettings
)

enum class AppThemeSetting {
    Dark, Light
}

enum class NotificationSettings {
    On, Off
}