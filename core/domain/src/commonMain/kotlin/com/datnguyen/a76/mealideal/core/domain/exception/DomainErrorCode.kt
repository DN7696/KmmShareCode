package com.datnguyen.a76.mealideal.core.domain.exception

sealed class DomainErrorType {
    data object InvalidInputError : DomainErrorType()
    data object EventLimitReachedError : DomainErrorType()
    data object EventLimitInButtonConfigReachedError : DomainErrorType()
}
