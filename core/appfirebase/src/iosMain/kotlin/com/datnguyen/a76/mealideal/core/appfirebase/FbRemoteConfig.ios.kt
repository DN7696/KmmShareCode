package com.datnguyen.a76.mealideal.core.appfirebase

actual class FbRemoteConfig {
//    private val remoteConfig = FIRRemoteConfig.remoteConfig()
//
//    init {
//        val settings = FIRRemoteConfigSettings()
//        settings.minimumFetchInterval = 3600.0
//        remoteConfig.configSettings = settings
//    }


    actual suspend fun fetchAndActivate(forceFetchIgnoreCache: Boolean?): Boolean {
        return try {
//            remoteConfig.fetchAndActivate()
            true
        } catch (e: Exception) {
            false
        }
    }

    actual fun getString(key: String): String {
        return ""
//        return remoteConfig.configValueForKey(key).stringValue ?: ""
    }

    actual fun getBoolean(key: String): Boolean {
        return false
//        return remoteConfig.configValueForKey(key).boolValue
    }

    actual fun getLong(key: String): Long {
        return 0
//        return remoteConfig.configValueForKey(key).numberValue.longValue
    }

    actual fun getDouble(key: String): Double {
        return 0.0
//        return remoteConfig.configValueForKey(key).numberValue.doubleValue
    }
}