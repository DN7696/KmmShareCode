package com.datnguyen.a76.mealideal.core.appfirebase

expect class FbRemoteConfig {
    suspend fun fetchAndActivate(forceFetchIgnoreCache: Boolean?): Boolean
    fun getString(key: String): String
    fun getBoolean(key: String): Boolean
    fun getLong(key: String): Long
    fun getDouble(key: String): Double
}