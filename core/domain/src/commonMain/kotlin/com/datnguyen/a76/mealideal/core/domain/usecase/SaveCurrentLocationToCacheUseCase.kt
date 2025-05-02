package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.LocationGateway
import com.datnguyen.a76.mealideal.core.domain.model.UserCoreLocation

fun interface ISaveCurrentLocationToCacheUseCase : (UserCoreLocation) -> Unit

class SaveCurrentLocationToCacheUseCase(
    private val locationGateway: LocationGateway
) : ISaveCurrentLocationToCacheUseCase {
    override fun invoke(userCoreLocation: UserCoreLocation) {
        return locationGateway.saveLatestLocationToCache(userCoreLocation)
    }
}