package com.datnguyen.a76.mealideal.feature.auth.domain

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthGateway {
    suspend fun loginSuspend(): AppResult<String>

    fun loginFlow(): Flow<AppResult<String>>

    suspend fun signInWithEmail(email: String, password: String): AppResult<User?>
    suspend fun signInWithGoogle(googleIdToken: String): AppResult<User?>
    suspend fun signUpWithEmail(email: String, password: String): AppResult<Boolean>
    suspend fun signOut(): AppResult<Unit>
    fun getCurrentUser(): AppResult<User?>
    suspend fun sendPasswordReset(email: String): AppResult<Unit>
}