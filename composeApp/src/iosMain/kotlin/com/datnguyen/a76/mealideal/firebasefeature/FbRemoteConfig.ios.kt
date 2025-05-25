package com.datnguyen.a76.mealideal.firebasefeature

class FbIosRemoteConfig: FbRemoteConfig {
//    private val remoteConfig = FIRRemoteConfig.remoteConfig()
//
//    init {
//        val settings = FIRRemoteConfigSettings()
//        settings.minimumFetchInterval = 3600.0
//        remoteConfig.configSettings = settings
//    }


    override suspend fun fetchAndActivate(forceFetchIgnoreCache: Boolean?): Boolean {
        return try {
//            remoteConfig.fetchAndActivate()
            true
        } catch (e: Exception) {
            false
        }
    }

    override fun getString(key: String): String {
        return ""
//        return remoteConfig.configValueForKey(key).stringValue ?: ""
    }

    override fun getBoolean(key: String): Boolean {
        return false
//        return remoteConfig.configValueForKey(key).boolValue
    }

    override fun getLong(key: String): Long {
        return 0
//        return remoteConfig.configValueForKey(key).numberValue.longValue
    }

    override fun getDouble(key: String): Double {
        return 0.0
//        return remoteConfig.configValueForKey(key).numberValue.doubleValue
    }
}