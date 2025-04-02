package com.datnguyen.a76.mealideal.feature.auth.domain

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import kotlinx.coroutines.flow.Flow

interface AuthGateway {
    suspend fun loginSuspend(): AppResult<String>

    fun loginFlow(): Flow<AppResult<String>>
}