package com.datnguyen.a76.mealideal.core.domain.result

import com.datnguyen.a76.mealideal.core.domain.result.AppResult.Error
import com.datnguyen.a76.mealideal.core.domain.result.AppResult.Loading
import com.datnguyen.a76.mealideal.core.domain.result.AppResult.Success

sealed class AppResult<T> {
    data class Success<T>(
        val data: T,
        var successDataType: SuccessDataType = SuccessDataType.FromApi
    ) : AppResult<T>()

    data class Error<T>(val errorEntity: ErrorEntity) : AppResult<T>()
    class Loading<T> : AppResult<T>()
}

fun <T, NewType> AppResult<T>.mapResultToType(
    mapper: (T) -> NewType
): AppResult<NewType> {
    return when (this) {
        is Loading -> Loading()
        is Error -> Error(this.errorEntity)
        is Success -> Success(mapper(this.data))
    }
}

fun <T> AppResult<T>.mapResultToSuccessData(): T? {
    return when (this) {
        is Success -> this.data
        else -> null
    }
}

fun <T> AppResult<T>.doOnSuccess(action: (Success<T>) -> Unit): AppResult<T> {
    if (this is Success) {
        action(this)
    }
    return this
}

suspend fun <T> AppResult<T>.returnOnSuccessOrElse(
    onSuccessValue: suspend (Success<T>) -> AppResult<T>,
    onElseValue: suspend () -> AppResult<T>
): AppResult<T> {
    return if (this is Success) {
        onSuccessValue(this)
    } else {
        onElseValue()
    }
}


suspend fun <T> AppResult<T>.doOnSuccessSuspend(action: suspend (Success<T>) -> Unit): AppResult<T> {
    if (this is Success) {
        action(this)
    }
    return this
}

fun <T> AppResult<T>.doOnError(action: (Error<T>) -> Unit): AppResult<T> {
    if (this is Error) {
        action(this)
    }
    return this
}

sealed class SuccessDataType {

    data object FromApi : SuccessDataType()

    data object InitDataForCheck : SuccessDataType()

    data class FromCaching(val hasApiCallFollowing: Boolean = true) : SuccessDataType()
}