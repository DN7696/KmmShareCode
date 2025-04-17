package com.datnguyen.a76.mealideal.core.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult

interface AiKeyGateway {
    suspend fun getKey(): AppResult<String>
    fun clearCurrentKey()
}