package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User

fun interface IGetCurrentUserUseCase : suspend () -> AppResult<User?>

class GetCurrentUserUseCaseUseCase(
    private val authGateway: AuthGateway
) : IGetCurrentUserUseCase {
    override suspend fun invoke(): AppResult<User?> {
        return authGateway.getCurrentUser()
    }
}