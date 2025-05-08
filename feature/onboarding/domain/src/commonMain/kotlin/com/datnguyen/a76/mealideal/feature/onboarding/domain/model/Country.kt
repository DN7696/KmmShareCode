package com.datnguyen.a76.mealideal.feature.onboarding.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Country(
    val name: CountryName,
)

@Serializable
data class CountryName(
    @SerialName("en")
    val commonName: String,
    @SerialName("vi")
    val viName: String,
)
