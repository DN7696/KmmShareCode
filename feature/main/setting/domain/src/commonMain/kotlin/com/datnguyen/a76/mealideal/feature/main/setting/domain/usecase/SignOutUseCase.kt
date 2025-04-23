package com.datnguyen.a76.mealideal.feature.main.setting.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.doOnSuccess
import com.datnguyen.a76.mealideal.core.domain.usecase.IDeleteAiKeyUseCase
import com.datnguyen.a76.mealideal.feature.main.setting.domain.gateway.SignOutGateway

fun interface ISignOutUseCase : suspend () -> AppResult<Unit>

class SignOutUseCase(
    private val authGateway: SignOutGateway,
    private val deleteAiKeyUseCase: IDeleteAiKeyUseCase
) : ISignOutUseCase {
    override suspend fun invoke(): AppResult<Unit> {
        return authGateway.signOut().doOnSuccess {
            deleteAiKeyUseCase.invoke()
        }
    }
}