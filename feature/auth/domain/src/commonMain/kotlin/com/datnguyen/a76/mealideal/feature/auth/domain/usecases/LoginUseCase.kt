package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User
import kotlinx.coroutines.flow.Flow

fun interface ILoginSuspendUseCase : suspend () -> AppResult<String>
fun interface ILoginFlowUseCase : () -> Flow<AppResult<String>>


class LoginSuspendUseCase(
    private val loginGateway: AuthGateway
) : ILoginSuspendUseCase {

    override suspend fun invoke(): AppResult<String> {
        return loginGateway.loginSuspend()
    }
}

class LoginFlowUseCase(
    private val loginGateway: AuthGateway
) : ILoginFlowUseCase {

    override fun invoke(): Flow<AppResult<String>> {
        return loginGateway.loginFlow()
    }
}