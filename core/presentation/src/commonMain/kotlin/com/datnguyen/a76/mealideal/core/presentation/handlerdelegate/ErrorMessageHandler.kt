package com.datnguyen.a76.mealideal.core.presentation.handlerdelegate

import com.datnguyen.a76.mealideal.core.domain.exception.DomainErrorType
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType
import com.datnguyen.a76.mealideal.core.resources.SharedRes
import dev.icerock.moko.resources.StringResource

interface ErrorMessageHandler {
    fun getErrorMessage(error: ErrorEntity?): StringResource
}

class ErrorMessageHandlerImpl : ErrorMessageHandler {
    override fun getErrorMessage(error: ErrorEntity?): StringResource {
        if (error == null) return SharedRes.strings.error_common

        return when (error) {
            is ErrorEntity.NetworkError -> SharedRes.strings.error_network
            is ErrorEntity.ServerError -> SharedRes.strings.error_server
            is ErrorEntity.AuthError -> SharedRes.strings.error_auth
            is ErrorEntity.NotFoundError -> SharedRes.strings.error_no_data
            is ErrorEntity.TimeoutError -> SharedRes.strings.error_timeout
            is ErrorEntity.CommonError -> {
                when (error.errorType) {
                    ErrorType.NETWORK -> SharedRes.strings.error_network
                    ErrorType.SERVER -> SharedRes.strings.error_server
                    ErrorType.AUTH -> SharedRes.strings.error_auth
                    ErrorType.TIMEOUT -> SharedRes.strings.error_timeout
                    else -> SharedRes.strings.error_common
                }
            }

            is ErrorEntity.DomainSpecificError -> when (error.domainErrorType) {
                DomainErrorType.InvalidInputError -> SharedRes.strings.error_input
                else -> SharedRes.strings.error_common
            }
        }
    }
}