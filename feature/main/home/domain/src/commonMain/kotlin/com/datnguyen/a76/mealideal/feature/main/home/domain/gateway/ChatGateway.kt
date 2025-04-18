package com.datnguyen.a76.mealideal.feature.main.home.domain.gateway

import com.datnguyen.a76.mealideal.core.domain.result.AppResult

interface ChatGateway {
    suspend fun sendMessage(message: String): AppResult<String>
}