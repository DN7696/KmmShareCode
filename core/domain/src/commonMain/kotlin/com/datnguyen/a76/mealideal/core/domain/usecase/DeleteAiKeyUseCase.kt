package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.KeyGateway

fun interface IDeleteAiKeyUseCase : () -> Unit

class DeleteAiKeyUseCase(
    private val keyGateway: KeyGateway
) : IDeleteAiKeyUseCase {
    override fun invoke() {
        return keyGateway.clearCurrentAiKey()
    }
}