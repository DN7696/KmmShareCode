package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import com.datnguyen.a76.mealideal.core.domain.model.User
import com.datnguyen.a76.mealideal.core.domain.result.doOnSuccess
import com.datnguyen.a76.mealideal.core.domain.result.doOnSuccessSuspend
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase

fun interface ISignInWithEmailUseCase : suspend (String, String) ->  AppResult<User?>

class SignInWithEmailUseCase(
    private val authGateway: AuthGateway,
    private val getAiKeyUseCase: IGetAiKeyUseCase
) : ISignInWithEmailUseCase {
    override suspend fun invoke(email: String, password: String): AppResult<User?> {
        return authGateway.signInWithEmail(email, password).doOnSuccessSuspend {
            getAiKeyUseCase.invoke()
        }
    }
}