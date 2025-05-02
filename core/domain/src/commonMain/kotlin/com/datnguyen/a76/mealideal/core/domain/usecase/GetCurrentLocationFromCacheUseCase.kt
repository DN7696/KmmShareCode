package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.LocationGateway
import com.datnguyen.a76.mealideal.core.domain.model.UserCoreLocation

fun interface IGetCurrentLocationFromCacheUseCase : () -> UserCoreLocation?

class GetCurrentLocationFromCacheUseCase(
    private val locationGateway: LocationGateway
) : IGetCurrentLocationFromCacheUseCase {
    override fun invoke(): UserCoreLocation? {
        return locationGateway.getLatestLocationFromCache()
    }
}