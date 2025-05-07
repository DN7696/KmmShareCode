package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.KeyGateway
import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity

fun interface IGetWeatherKeyUseCase : suspend () -> AppResult<String>

class GetWeatherKeyUseCase(
    private val keyGateway: KeyGateway
) : IGetWeatherKeyUseCase {
    override suspend fun invoke(): AppResult<String> {
        return keyGateway.getWeatherKey()
    }
}