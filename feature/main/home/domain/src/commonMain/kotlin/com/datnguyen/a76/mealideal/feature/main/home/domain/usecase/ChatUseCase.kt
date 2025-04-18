package com.datnguyen.a76.mealideal.feature.main.home.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.main.home.domain.gateway.ChatGateway

fun interface IChatUseCase : suspend (String) -> AppResult<String>

class ChatUseCase(
    private val chatGateway: ChatGateway
) : IChatUseCase {
    override suspend fun invoke(chatMessage: String): AppResult<String> {
        return chatGateway.sendMessage(chatMessage)
    }
}