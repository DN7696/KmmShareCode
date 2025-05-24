package com.datnguyen.a76.mealideal.firebasefeature

import com.datnguyen.a76.mealideal.R
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.ktx.remoteConfigSettings
import com.google.firebase.remoteconfig.remoteConfig
import kotlinx.coroutines.tasks.await

actual class FbRemoteConfig {
    private val remoteConfig = Firebase.remoteConfig

    init {
        val configSettings = remoteConfigSettings {

            minimumFetchIntervalInSeconds = AppPublicConfig.REMOTE_CONFIG_MIN_INTERVAL_FETCH
            fetchTimeoutInSeconds = 60
        }
        remoteConfig.setConfigSettingsAsync(configSettings)

        // Set default values
        remoteConfig.setDefaultsAsync(R.xml.remote_config_defaults)
    }

    actual suspend fun fetchAndActivate(forceFetchIgnoreCache: Boolean?): Boolean {
        return try {
            val fetchMinTime =
                if (forceFetchIgnoreCache == true) 0 else AppPublicConfig.REMOTE_CONFIG_MIN_INTERVAL_FETCH
            remoteConfig.fetch(fetchMinTime).await()
            remoteConfig.activate().await()
        } catch (e: Exception) {
            false
        }
    }

    actual fun getString(key: String): String {
        return remoteConfig.getString(key)
    }

    actual fun getBoolean(key: String): Boolean {
        return remoteConfig.getBoolean(key)
    }

    actual fun getLong(key: String): Long {
        return remoteConfig.getLong(key)
    }

    actual fun getDouble(key: String): Double {
        return remoteConfig.getDouble(key)
    }
}