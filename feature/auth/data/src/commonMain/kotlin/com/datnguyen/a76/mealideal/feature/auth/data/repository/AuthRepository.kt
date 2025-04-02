package com.datnguyen.a76.mealideal.feature.auth.data.repository

import com.datnguyen.a76.mealideal.core.domain.exception.DomainErrorType
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType
import com.datnguyen.a76.mealideal.core.network.interceptors.RetryPolicy
import com.datnguyen.a76.mealideal.core.network.interceptors.setRetryPolicy
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AuthRepository(
    private val httpClient: HttpClient
) : AuthGateway {

    override suspend fun loginSuspend(): AppResult<String> {
        return try {
            val res = httpClient.get(
                urlString = "https://ktor.io/docs/"
            ) {
//            parameter("key", "value")
//            header("key", "value")
//            contentType(ContentType.Application.Json)
//            setBody(body)
//            setRetryPolicy(RetryPolicy())
            }

            when (res.status.value) {
                200 -> AppResult.TypeSuccess(res.bodyAsText())
                else -> AppResult.TypeError(ErrorEntity.CommonError(errorType = ErrorType.NETWORK))
            }
        } catch (ex: Exception) {
            AppResult.TypeError(ErrorEntity.CommonError(errorType = ErrorType.NETWORK))
        }
    }

    override fun loginFlow(): Flow<AppResult<String>> {
        return flow {
            emit(
                try {
                    val res = httpClient.get(
                        urlString = "https://ktor.io/docs/"
                    )

                    when (res.status.value) {
                        200 -> AppResult.TypeSuccess(res.bodyAsText())
                        else -> AppResult.TypeError(ErrorEntity.CommonError(errorType = ErrorType.NETWORK))
                    }
                } catch (ex: Exception) {
                    AppResult.TypeError(ErrorEntity.CommonError(errorType = ErrorType.NETWORK))
                }
            )
        }
    }
}