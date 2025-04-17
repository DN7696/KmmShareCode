package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.doOnSuccess
import com.datnguyen.a76.mealideal.core.domain.usecase.DeleteAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IDeleteAiKeyUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import kotlinx.coroutines.flow.Flow

fun interface ISignOutUseCase : suspend () -> AppResult<Unit>

class SignOutUseCase(
    private val authGateway: AuthGateway,
    private val deleteAiKeyUseCase: IDeleteAiKeyUseCase
) : ISignOutUseCase {
    override suspend fun invoke(): AppResult<Unit> {
        val result = authGateway.signOut()
        result.doOnSuccess {
            deleteAiKeyUseCase.invoke()
        }
        return result
    }
}