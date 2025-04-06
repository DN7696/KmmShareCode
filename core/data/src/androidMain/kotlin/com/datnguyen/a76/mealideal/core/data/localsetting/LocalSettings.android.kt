package com.datnguyen.a76.mealideal.core.data.localsetting

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings

actual class SettingsFactory(private val context: Context) {
    actual fun create(name: String): Settings {
        return SharedPreferencesSettings(
            context.getSharedPreferences(name, Context.MODE_PRIVATE)
        )
    }
}

actual class EncryptedSettingsFactory(
    private val context: Context
) {
    actual fun create(name: String): Settings {
        val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)

        val encryptedPreferences = EncryptedSharedPreferences.create(
            "encrypted_$name",
            masterKeyAlias,
            context,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

        return SharedPreferencesSettings(encryptedPreferences)
    }
}