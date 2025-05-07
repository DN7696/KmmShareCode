package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.KeyGateway

fun interface IDeleteWeatherKeyUseCase : () -> Unit

class DeleteWeatherKeyUseCase(
    private val keyGateway: KeyGateway
) : IDeleteWeatherKeyUseCase {
    override fun invoke() {
        return keyGateway.clearCurrentWeatherKey()
    }
}