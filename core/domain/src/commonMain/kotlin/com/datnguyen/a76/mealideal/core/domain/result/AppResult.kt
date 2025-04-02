package com.datnguyen.a76.mealideal.core.domain.result

sealed class AppResult<out R> {
    data class TypeSuccess<T>(val data: T, var successDataType: SuccessDataType = SuccessDataType.FromApi) : AppResult<T>()

    data class TypeError(val errorEntity: ErrorEntity) : AppResult<Nothing>()
}

sealed class SuccessDataType {

    data object FromApi: SuccessDataType()

    data object InitDataForCheck: SuccessDataType()

    data class FromCaching(val hasApiCallFollowing: Boolean = true): SuccessDataType()
}