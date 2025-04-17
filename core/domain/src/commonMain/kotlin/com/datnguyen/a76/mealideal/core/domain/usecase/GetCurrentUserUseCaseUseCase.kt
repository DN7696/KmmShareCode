package com.datnguyen.a76.mealideal.core.domain.usecase

import com.datnguyen.a76.mealideal.core.domain.gateway.CurrentUserGateway
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.model.User

fun interface IGetCurrentUserUseCase : () -> AppResult<User?>

class GetCurrentUserUseCaseUseCase(
    private val currentUserGateway: CurrentUserGateway
) : IGetCurrentUserUseCase {
    override fun invoke(): AppResult<User?> {
        return currentUserGateway.getCurrentUser()
    }
}