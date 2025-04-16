package com.datnguyen.a76.mealideal.feature.auth.presentation

import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User

data class UserState(
    val users: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class AuthState {
    data object Initial : AuthState()
    data object Loading : AuthState()
    data class Success (val user: User) : AuthState()
    data class Error(val errorEntity: ErrorEntity) : AuthState()
}