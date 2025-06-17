package com.datnguyen.a76.mealideal.core.network

import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.core.network.interceptors.applyApiKeyInterceptor
import com.datnguyen.a76.mealideal.core.network.interceptors.applyResponseAuthInterceptor
import com.datnguyen.a76.mealideal.core.network.interceptors.applyRetryInterceptor
import com.datnguyen.a76.mealideal.core.network.utils.InstantSerializer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.contentType
import kotlinx.datetime.Instant
import kotlinx.serialization.modules.SerializersModule

expect val requestLogger: Logger

class HttpClientProvider(
    private val getCurrentUserUseCase: IGetCurrentUserUseCase,
    private val getAiKeyUseCase: IGetAiKeyUseCase
) {

    val httpClient: HttpClient = HttpClient {

        install(DefaultRequest) {
            // Default header
            header("Accept", "application/json")
            contentType(ContentType.Application.Json)
        }

        install(Logging) {
            logger = requestLogger
            level = LogLevel.ALL
        }

        install(ContentNegotiation) {
            json(json = Json {
                ignoreUnknownKeys = true
                useAlternativeNames = false
                serializersModule = SerializersModule {
                    contextual(Instant::class, InstantSerializer)
                }
            }, contentType = ContentType.Any)
        }

        install(HttpTimeout) {
            val timeout = 30000L
            connectTimeoutMillis = timeout
            requestTimeoutMillis = timeout
            socketTimeoutMillis = timeout
        }

//        applyApiKeyInterceptor(getCurrentUserUseCase, getAiKeyUseCase)
//        applyResponseAuthInterceptor()
//        applyRetryInterceptor()
    }
}