package com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.Country

interface CountryGateway {
    suspend fun getCountries(): AppResult<List<Country>>
}