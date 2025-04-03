package com.datnguyen.a76.mealideal.feature.auth.presentation

data class UserState(
    val users: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)