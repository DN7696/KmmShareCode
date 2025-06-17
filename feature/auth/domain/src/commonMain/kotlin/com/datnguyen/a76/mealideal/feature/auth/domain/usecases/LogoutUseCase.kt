package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import kotlinx.coroutines.flow.Flow

fun interface ILogoutUseCase : suspend () -> AppResult<Unit>

class LogoutUseCase(
    private val authGateway: AuthGateway
) : ILogoutUseCase {
    override suspend fun invoke(): AppResult<Unit> {
        return authGateway.signOut()
    }
}