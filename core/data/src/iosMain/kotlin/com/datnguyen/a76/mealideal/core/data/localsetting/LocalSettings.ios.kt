package com.datnguyen.a76.mealideal.core.data.localsetting

import com.russhwolf.settings.ExperimentalSettingsImplementation
import com.russhwolf.settings.KeychainSettings
import com.russhwolf.settings.NSUserDefaultsSettings
import com.russhwolf.settings.Settings
import platform.Foundation.NSUserDefaults

actual class SettingsFactory {
    actual fun create(name: String): Settings {
        return NSUserDefaultsSettings(NSUserDefaults(suiteName = name))
    }
}

actual class EncryptedSettingsFactory {
    @OptIn(ExperimentalSettingsImplementation::class)
    actual fun create(name: String): Settings {
        return KeychainSettings(
            service = "encrypted_$name"
        )
    }
}