package com.datnguyen.a76.mealideal.firebasefeature

import com.datnguyen.a76.mealideal.R
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.ktx.remoteConfigSettings
import com.google.firebase.remoteconfig.remoteConfig
import kotlinx.coroutines.tasks.await

class FbAndroidRemoteConfig: FbRemoteConfig {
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

    override suspend fun fetchAndActivate(forceFetchIgnoreCache: Boolean?): Boolean {
        return try {
            val fetchMinTime =
                if (forceFetchIgnoreCache == true) 0 else AppPublicConfig.REMOTE_CONFIG_MIN_INTERVAL_FETCH
            remoteConfig.fetch(fetchMinTime).await()
            remoteConfig.activate().await()
        } catch (e: Exception) {
            false
        }
    }

    override fun getString(key: String): String {
        return remoteConfig.getString(key)
    }

    override fun getBoolean(key: String): Boolean {
        return remoteConfig.getBoolean(key)
    }

    override fun getLong(key: String): Long {
        return remoteConfig.getLong(key)
    }

    override fun getDouble(key: String): Double {
        return remoteConfig.getDouble(key)
    }
}