package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.KeyGateway
import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity

fun interface IGetAiKeyUseCase : suspend () -> AppResult<String>

class GetAiKeyUseCase(
    private val keyGateway: KeyGateway,
    private val getCurrentUserUseCase: IGetCurrentUserUseCase,
) : IGetAiKeyUseCase {
    override suspend fun invoke(): AppResult<String> {
        return when (val user: AppResult<User?> = getCurrentUserUseCase()) {
            is AppResult.Error<User?> -> AppResult.Error(ErrorEntity.AuthError)
            is AppResult.Success<User?> -> {
                if (user.data != null) {
                    keyGateway.getAiKey()
                } else {
                    AppResult.Error(ErrorEntity.AuthError)
                }
            }
            else -> AppResult.Loading()
        }
    }
}