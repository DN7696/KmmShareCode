package com.datnguyen.a76.mealideal.core.network.interceptors

import com.datnguyen.a76.mealideal.core.domain.exception.RefreshTokenException
import io.ktor.client.HttpClientConfig
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.http.HttpStatusCode
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.request.request
import io.ktor.client.request.takeFrom

fun HttpClientConfig<*>.applyResponseAuthInterceptor() {

    HttpResponseValidator {
        validateResponse { response ->
            if (response.status == HttpStatusCode.Unauthorized) {
                // Nếu token hết hạn -> ném lỗi để xử lý ở dưới
                throw RefreshTokenException()
            }
        }

        handleResponseExceptionWithRequest { cause, request ->
            if (cause is RefreshTokenException) {
                // Gọi API refresh token ở đây
//                refreshAuthToken()

                // Lấy lại token mới
                val newToken = "call new token here"
                // Clone lại request cũ và gắn token mới
                val newRequest = HttpRequestBuilder().apply {
                    takeFrom(request)
                    headers.remove("Authorization")
                    headers.append("Authorization", "Bearer $newToken")
                }

                // Gửi lại request với token mới
                request.call.client.request(newRequest)
            }
        }
    }
}