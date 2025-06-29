package com.datnguyen.a76.mealideal.core.appfirebase


import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

actual class FbCloudFunc {
//    private val functions = FIRFunctions.functions()

    actual suspend fun getOpenAIKey(): String? {
        return suspendCoroutine { continuation ->
//            functions.httpsCallable("getOpenAIKey").call { result, error ->
//                if (error != null) {
//                    continuation.resumeWithException(Exception(error.localizedDescription))
//                    return@call
//                }
//
//                val data = result?.data as? Map<*, *>
//                val apiKey = data?.get("apiKey") as? String
//
//                if (apiKey != null) {
//                    continuation.resume(apiKey)
//                } else {
//                    continuation.resumeWithException(Exception("Invalid response format"))
//                }
//            }
            continuation.resume("apiKey")
        }
    }
}