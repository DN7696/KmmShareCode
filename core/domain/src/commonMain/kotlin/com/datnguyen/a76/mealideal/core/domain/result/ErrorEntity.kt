package com.datnguyen.a76.mealideal.core.domain.result

import com.datnguyen.a76.mealideal.core.domain.exception.DomainErrorType

sealed class ErrorEntity {

    data class CommonError(
        val code: Int? = null,
        var message: String = "",
        val errorType: ErrorType
    ): ErrorEntity()
    data class DomainSpecificError(val domainErrorType: DomainErrorType? = null): ErrorEntity()
}
