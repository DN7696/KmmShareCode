package com.datnguyen.a76.mealideal.core.domain.exception

sealed class DomainErrorType {
    data object InvalidInputError : DomainErrorType()
}
