package com.datnguyen.a76.mealideal.core.domain.result

sealed class AppResult<out R> {
    data class Success<T>(val data: T, var successDataType: SuccessDataType = SuccessDataType.FromApi) : AppResult<T>()
    data class Error(val errorEntity: ErrorEntity) : AppResult<Nothing>()
    class Loading<T> : AppResult<T>()
}

sealed class SuccessDataType {

    data object FromApi: SuccessDataType()

    data object InitDataForCheck: SuccessDataType()

    data class FromCaching(val hasApiCallFollowing: Boolean = true): SuccessDataType()
}