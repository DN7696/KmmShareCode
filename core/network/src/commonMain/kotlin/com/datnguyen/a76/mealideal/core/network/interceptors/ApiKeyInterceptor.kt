package com.datnguyen.a76.mealideal.core.network.interceptors

import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetAiKeyUseCase
import com.datnguyen.a76.mealideal.core.domain.usecase.IGetCurrentUserUseCase
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.request
import io.ktor.client.request.takeFrom
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.HttpStatusCode.Companion.TooManyRequests

fun HttpClientConfig<*>.applyApiKeyInterceptor(
    getCurrentUserUseCase: IGetCurrentUserUseCase,
    getAiKeyUseCase: IGetAiKeyUseCase
) {
    HttpResponseValidator {
        handleResponseExceptionWithRequest { cause, request ->
            if (cause is ApiKeyException) {
                // Lấy API key mới từ Firebase Functions
                val newApiKey = try {

                    var isUserSignedIn = false
                    val useCheckRes = getCurrentUserUseCase()
                    if (useCheckRes is AppResult.Success && useCheckRes.data != null) {
                        isUserSignedIn = true
                    }

                    if (isUserSignedIn) {
                        val apiKeyRes = getAiKeyUseCase()
                        if (apiKeyRes !is AppResult.Success) {
                            throw Exception("User not authenticated")
                        } else {
                            apiKeyRes.data
                        }

                    } else {
                        throw Exception("User not authenticated")
                    }
                } catch (e: Exception) {
                    throw Exception("Failed to get API key: ${e.message}")
                }

                // Clone lại request cũ và gắn API key mới
                val newRequest = HttpRequestBuilder().apply {
                    takeFrom(request)
                    if (request.url.host.contains("api.openai.com")) {
                        headers.remove(HttpHeaders.Authorization)
                        headers.append(HttpHeaders.Authorization, "Bearer $newApiKey")
                    } else if (request.url.host.contains("api.anthropic.com")) {
                        headers.remove("x-api-key")
                        headers.append("x-api-key", newApiKey)
                        headers.append("anthropic-version", "2023-06-01")
                    }
                }

                // Gửi lại request với API key mới
                request.call.client.request(newRequest)
            }
        }

        validateResponse { response ->
            if (response.status == HttpStatusCode.Unauthorized || response.status == TooManyRequests) {
                // Nếu API key không hợp lệ -> ném lỗi để xử lý ở dưới
                throw ApiKeyException()
            }
        }
    }
}

class ApiKeyException : Exception("API key is invalid or expired")