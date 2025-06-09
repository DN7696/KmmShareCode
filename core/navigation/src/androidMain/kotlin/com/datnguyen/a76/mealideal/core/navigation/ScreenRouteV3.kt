package com.datnguyen.a76.mealideal.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class ScreenRouteV3: NavKey {
    @Serializable
    data object Home: ScreenRouteV3()

    @Serializable
    data class Product(val id: String): ScreenRouteV3()
}