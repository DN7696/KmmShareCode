package com.datnguyen.a76.mealideal.core.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class UserCoreLocation(
    var lat: Double? = null,
    var long: Double? = null,
    var name: String? = null
)
