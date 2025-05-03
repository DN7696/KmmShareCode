package com.datnguyen.a76.mealideal.core.data.repository

import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.domain.gateway.LocationGateway
import com.datnguyen.a76.mealideal.core.domain.model.UserCoreLocation
import kotlinx.serialization.json.Json

class LocationRepository(
    private val encryptedFactory: EncryptedSettingsFactory,
    private val json: Json,
): LocationGateway {
    companion object {
        private const val LOCATION_CACHE_KEY = "LocationRepository.LOCATION_CACHE_KEY"
    }
    private val secureSettings = encryptedFactory.create("secure_settings_location")

    override fun saveLatestLocationToCache(userCoreLocation: UserCoreLocation) {
        val jsonString = json.encodeToString(userCoreLocation)
        secureSettings.putString(LOCATION_CACHE_KEY, jsonString)
    }

    override fun getLatestLocationFromCache(): UserCoreLocation? {
        val jsonString = secureSettings.getStringOrNull(LOCATION_CACHE_KEY)
        return jsonString?.let {
            json.decodeFromString<UserCoreLocation>(it)
        }
    }
}