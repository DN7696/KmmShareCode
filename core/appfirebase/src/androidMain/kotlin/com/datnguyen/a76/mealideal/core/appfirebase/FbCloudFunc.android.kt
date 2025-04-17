package com.datnguyen.a76.mealideal.core.appfirebase

import com.google.firebase.functions.ktx.functions
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await

class FbAndroidCloudFunctions : FbCloudFunc {
    private val functions = Firebase.functions

    override suspend fun getOpenAIKey(): String? {
        return try {
            val result = functions
                .getHttpsCallable("getOpenAIKey")
                .call()
                .await()

            val data = result.data as Map<*, *>
            data["apiKey"] as String
        } catch (e: Exception) {
            println("Failed to get OpenAI key: ${e.message}")
            null
        }
    }
}
