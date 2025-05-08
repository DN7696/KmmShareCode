package com.datnguyen.a76.mealideal.feature.onboarding.data.repository

import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import com.datnguyen.a76.mealideal.feature.onboarding.domain.gateway.CountryGateway
import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.Country
import kotlinx.serialization.json.Json

class CountryRepository(
    private val mokoResByNativeCall: MokoResByNativeCall
): CountryGateway {
    override suspend fun getCountries(): AppResult<List<Country>> {
        val json = Json { ignoreUnknownKeys = true }
        val countriesJson = mokoResByNativeCall.getFileAsText(SharedRes.files.countries_json)
        val countries = json.decodeFromString<List<Country>>(
            countriesJson
        )
        SharedRes.files.countries_json
        return AppResult.Success(countries)
    }
}