package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import kotlinx.coroutines.flow.Flow

fun interface ISignUpWithEmailUseCase : suspend (String, String) -> AppResult<Boolean>

class SignUpWithEmailUseCase(
    private val authGateway: AuthGateway
) : ISignUpWithEmailUseCase {
    override suspend fun invoke(email: String, password: String): AppResult<Boolean> {
        return authGateway.signUpWithEmail(email, password)
    }
}