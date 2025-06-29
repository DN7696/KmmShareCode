package com.datnguyen.a76.mealideal.core.appfirebase

expect class FbMessenger {
    suspend fun getToken(): String?
    suspend fun subscribeToTopic(topic: String)
    suspend fun unsubscribeFromTopic(topic: String)
}