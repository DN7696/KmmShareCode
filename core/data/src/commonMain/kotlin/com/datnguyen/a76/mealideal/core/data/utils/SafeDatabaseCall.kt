package com.datnguyen.a76.mealideal.core.data.utils

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

suspend fun <T> safeDatabaseCall(
    dispatcher: kotlinx.coroutines.CoroutineDispatcher = Dispatchers.IO,
    databaseCall: suspend () -> T
): AppResult<T> {
    return withContext(dispatcher) {
        try {
            AppResult.Success(databaseCall.invoke())
        } catch (e: Exception) {
            AppResult.Error(ErrorEntity.CommonError(message = e.message ?: ""))
        }
    }
}