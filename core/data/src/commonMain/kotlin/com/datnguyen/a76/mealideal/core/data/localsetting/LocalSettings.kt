package com.datnguyen.a76.mealideal.core.data.localsetting

import com.russhwolf.settings.Settings

expect class SettingsFactory {
    fun create(name: String): Settings
}

expect class EncryptedSettingsFactory {
    fun create(name: String): Settings
}
