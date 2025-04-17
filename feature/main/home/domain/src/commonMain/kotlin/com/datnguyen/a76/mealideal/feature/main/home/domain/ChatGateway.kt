package com.datnguyen.a76.mealideal.feature.main.home.domain

import com.datnguyen.a76.mealideal.core.domain.result.AppResult

interface ChatGateway {
    suspend fun sendMessage(message: String): AppResult<String>
}