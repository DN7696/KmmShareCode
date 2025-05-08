package com.datnguyen.a76.mealideal.feature.onboarding.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CountryModelResponse(
    val name: CountryModelName
)

@Serializable
data class CountryModelName(
    val common: String,
    val official: String,
)