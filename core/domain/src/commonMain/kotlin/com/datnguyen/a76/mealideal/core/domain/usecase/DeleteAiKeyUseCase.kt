package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.AiKeyGateway
import com.datnguyen.a76.mealideal.core.domain.result.AppResult

fun interface IDeleteAiKeyUseCase : () -> Unit

class DeleteAiKeyUseCase(
    private val aiKeyGateway: AiKeyGateway
) : IDeleteAiKeyUseCase {
    override fun invoke() {
        return aiKeyGateway.clearCurrentKey()
    }
}