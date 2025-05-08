package com.datnguyen.a76.mealideal.feature.onboarding.presentation.screen.country

import com.datnguyen.a76.mealideal.feature.onboarding.domain.model.Country

data class CountryScreenState(
    val countries: List<Country> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val selectedCountry: Country? = null
)