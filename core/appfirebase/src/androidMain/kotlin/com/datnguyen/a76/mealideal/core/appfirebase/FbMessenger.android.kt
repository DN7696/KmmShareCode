package com.datnguyen.a76.mealideal.core.appfirebase

import com.google.firebase.Firebase
import com.google.firebase.messaging.messaging
import kotlinx.coroutines.tasks.await

class AndroidFbMessenger : FbMessenger {
    private val messaging = Firebase.messaging

    override suspend fun getToken(): String? =
        try {
            messaging.token.await()
        } catch (e: Exception) {
            null
        }

    override suspend fun subscribeToTopic(topic: String) {
        messaging.subscribeToTopic(topic).await()
    }

    override suspend fun unsubscribeFromTopic(topic: String) {
        messaging.unsubscribeFromTopic(topic).await()
    }
}