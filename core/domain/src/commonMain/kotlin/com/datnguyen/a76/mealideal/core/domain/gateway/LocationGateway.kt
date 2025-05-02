package com.datnguyen.a76.mealideal.core.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.model.UserCoreLocation

interface LocationGateway {
    fun saveLatestLocationToCache(userCoreLocation: UserCoreLocation)
    fun getLatestLocationFromCache(): UserCoreLocation?
}