package com.datnguyen.a76.mealideal.feature.main.setting.presentation.state

import com.datnguyen.a76.mealideal.feature.main.setting.domain.model.AppSettings

data class SettingSuccessDataState(
    val appSettings: AppSettings,
    val showMenu: Boolean = false,
    val isLoggedOut: Boolean = false
)