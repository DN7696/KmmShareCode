package com.datnguyen.a76.mealideal.firebasefeature

interface FbMessenger {
    suspend fun getToken(): String?
    suspend fun subscribeToTopic(topic: String)
    suspend fun unsubscribeFromTopic(topic: String)
}