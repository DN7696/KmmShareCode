package com.datnguyen.a76.mealideal.core.network.utils

import com.datnguyen.a76.mealideal.core.domain.exception.AppSpecificCustomException
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import kotlinx.io.IOException
import kotlinx.serialization.json.Json

suspend inline fun <reified T> safeApiCall(
    defaultDispatcher: CoroutineDispatcher? = null,
    crossinline apiCall: suspend () -> HttpResponse
): AppResult<T> {
    return try {
        val json = Json { ignoreUnknownKeys = true }
        val response = withContext(defaultDispatcher ?: Dispatchers.IO) {
            json.decodeFromString<T>(apiCall().bodyAsText())
        }
        when (response) {
            is HttpResponse -> {
                when (response.status.value) {
                    in 200..299 -> AppResult.Success(response as T)
                    401 -> AppResult.Error(ErrorEntity.AuthError)
                    404 -> AppResult.Error(ErrorEntity.NotFoundError)
                    in 500..599 -> AppResult.Error(ErrorEntity.ServerError)
                    else -> AppResult.Error(ErrorEntity.CommonError(errorType = ErrorType.NETWORK))
                }
            }

            else -> AppResult.Success(response)
        }
    } catch (e: Exception) {
        when (e) {
            is AppSpecificCustomException -> AppResult.Error(
                ErrorEntity.CommonError(
                    code = e.code,
                    message = e.message,
                    errorType = ErrorType.UNKNOWN
                )
            )

            is IOException -> AppResult.Error(ErrorEntity.NetworkError)
            is HttpRequestTimeoutException -> AppResult.Error(ErrorEntity.TimeoutError)
            else -> AppResult.Error(
                ErrorEntity.CommonError(
                    errorType = ErrorType.UNKNOWN,
                    message = e.message ?: ""
                )
            )
        }
    }
}

/**
 * IMPORTANT: Inorder to catch ex and convert to AppResult Error then Ui Layer can receiver, we need
 * 1. Emit() in catch block
 * 2. Let catch{} before flowOn()
 */
inline fun <reified T> safeApiCallFlow(
    defaultDispatcher: CoroutineDispatcher? = null,
    crossinline apiCall: suspend () -> HttpResponse
): Flow<AppResult<T>> = flow {
    emit(AppResult.Loading())
    emit(safeApiCall<T>(defaultDispatcher) { apiCall() })
}.flowOn(defaultDispatcher ?: Dispatchers.Main)