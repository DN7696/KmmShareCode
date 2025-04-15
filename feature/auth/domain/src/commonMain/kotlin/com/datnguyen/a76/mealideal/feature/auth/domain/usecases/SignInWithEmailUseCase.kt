package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User
import kotlinx.coroutines.flow.Flow

fun interface ISignInWithEmailUseCase : suspend (String, String) ->  AppResult<User?>

class SignInWithEmailUseCase(
    private val authGateway: AuthGateway
) : ISignInWithEmailUseCase {
    override suspend fun invoke(email: String, password: String): AppResult<User?> {
        return authGateway.signInWithEmail(email, password)
    }
}