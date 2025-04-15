package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway

fun interface ISendPasswordResetUseCase : suspend (String) -> AppResult<Unit>

class SendPasswordResetUseCase(
    private val authGateway: AuthGateway
) : ISendPasswordResetUseCase {
    override suspend fun invoke(email: String): AppResult<Unit> {
        return authGateway.sendPasswordReset(email)
    }
}