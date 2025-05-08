package com.datnguyen.a76.mealideal.feature.onboarding.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.CountryGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.Country

fun interface IGetCountriesUseCase : suspend () -> AppResult<List<Country>>

class GetCountriesUseCase(
    private val countryGateway: CountryGateway
) : IGetCountriesUseCase {
    override suspend fun invoke(): AppResult<List<Country>> {
        return countryGateway.getCountries()
    }
}