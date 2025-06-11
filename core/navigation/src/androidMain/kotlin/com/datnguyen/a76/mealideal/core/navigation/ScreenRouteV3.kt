package com.datnguyen.a76.mealideal.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object ProductList: NavKey

@Serializable
data class ProductDetail(val id: String): NavKey

@Serializable
data class ProductReviews(val productId: String): NavKey