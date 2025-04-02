package com.datnguyen.a76.mealideal.core.network.interceptors

import com.datnguyen.a76.mealideal.core.network.exceptions.RedirectedResponseException
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.util.*
import kotlinx.coroutines.delay
import kotlinx.io.IOException
import kotlin.math.min
import kotlin.math.pow

data class RetryPolicy(
    val firstTimeRetry: Long = 500L,
    val maxRetryCount: Int = 3,
    val timeout: Long = 10_000L
)

val RetryPolicyKey = AttributeKey<RetryPolicy>("RetryPolicy")

fun HttpRequestBuilder.setRetryPolicy(policy: RetryPolicy) {
    attributes.put(RetryPolicyKey, policy)
}

//val response = httpClient.get("https://your.api/endpoint") {
//    setRetryPolicy(
//        RetryPolicy(
//            firstTimeRetry = 500,
//            maxRetryCount = 3,
//            timeout = 10000
//        )
//    )
//}

fun HttpClientConfig<*>.applyRetryInterceptor() {
    HttpResponseValidator {
        handleResponseExceptionWithRequest { cause, request ->
            val policy = request.attributes.getOrNull(RetryPolicyKey) ?: RetryPolicy()
            var retryCount = 0
            var totalRetryTime = 0L
            var delayMs = policy.firstTimeRetry

            while (retryCount < policy.maxRetryCount && totalRetryTime < policy.timeout) {
                if (!shouldRetry(cause)) throw cause

                retryCount++
                delayMs = min(policy.firstTimeRetry * 2.0.pow(retryCount).toLong(), policy.timeout - totalRetryTime)
                totalRetryTime += delayMs

                if (totalRetryTime >= policy.timeout) break

                delay(delayMs)

                // Re-send request
                val newRequest = HttpRequestBuilder().apply {
                    takeFrom(request)
                }

                val response = request.call.client.request(newRequest)
                if (response.status.isSuccess()) {
                    throw RedirectedResponseException(response, "Retried successfully")
                }
            }

            throw cause
        }
    }
}

private fun shouldRetry(cause: Throwable): Boolean {
    return cause is IOException || cause.message?.contains("timeout", true) == true
}