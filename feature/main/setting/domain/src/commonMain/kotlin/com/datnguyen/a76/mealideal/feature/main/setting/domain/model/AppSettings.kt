package com.datnguyen.a76.mealideal.feature.main.setting.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
    val theme: AppTheme,
    val language: String,
    val notifications: NotificationSettings
)

enum class AppTheme {
    Dark, Light
}

enum class NotificationSettings {
    On, Off
}