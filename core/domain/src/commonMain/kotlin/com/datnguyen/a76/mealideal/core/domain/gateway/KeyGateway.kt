package com.datnguyen.a76.mealideal.core.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult

interface KeyGateway {
    suspend fun getAiKey(): AppResult<String>
    fun clearCurrentAiKey()
    suspend fun getWeatherKey(): AppResult<String>
    fun clearCurrentWeatherKey()
}