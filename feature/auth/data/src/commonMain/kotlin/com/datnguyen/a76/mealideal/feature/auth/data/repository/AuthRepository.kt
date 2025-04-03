package com.datnguyen.a76.mealideal.feature.auth.data.repository

import com.datnguyen.a76.mealideal.core.data.utils.safeApiCall
import com.datnguyen.a76.mealideal.core.data.utils.safeApiCallFlow
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.domain.result.ErrorType
import com.datnguyen.a76.mealideal.feature.auth.domain.AuthGateway
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AuthRepository(
    private val httpClient: HttpClient
) : AuthGateway {

    override suspend fun loginSuspend(): AppResult<String> {
        return safeApiCall {
            httpClient.get(urlString = "https://ktor.io/docs/"){
//            parameter("key", "value")
//            header("key", "value")
//            contentType(ContentType.Application.Json)
//            setBody(body)
//            setRetryPolicy(RetryPolicy())
            }.toString()
        }
    }

    override fun loginFlow(): Flow<AppResult<String>> {
        return safeApiCallFlow {
            httpClient.get(urlString = "https://ktor.io/docs/").toString()
        }
    }
}