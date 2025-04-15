package com.datnguyen.a76.mealideal.feature.auth.domain.usecases

import com.datnguyen.a76.mealideal.core.domain.exception.DomainErrorType.InvalidInputError
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import com.datnguyen.a76.mealideal.feature.auth.domain.model.User
import kotlinx.coroutines.flow.Flow

fun interface ISignInWithGoogleUseCase : suspend (String?) ->  AppResult<User?>

class SignInWithGoogleUseCase(
    private val authGateway: AuthGateway
) : ISignInWithGoogleUseCase {
    override suspend fun invoke(googleIdToken: String?): AppResult<User?> {
        if (googleIdToken.isNullOrBlank()) {
            return AppResult.Error(ErrorEntity.DomainSpecificError(domainErrorType = InvalidInputError))
        }
        return authGateway.signInWithGoogle(googleIdToken)
    }

}