package com.datnguyen.a76.mealideal.composeappgateway

interface FbMessengerGateway {
    suspend fun getToken(): String?
    suspend fun subscribeToTopic(topic: String)
    suspend fun unsubscribeFromTopic(topic: String)
}