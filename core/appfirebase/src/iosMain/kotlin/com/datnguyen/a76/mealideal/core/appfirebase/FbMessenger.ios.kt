package com.datnguyen.a76.mealideal.core.appfirebase

class FbIosMessenger: FbMessenger {
//    private val messaging = FIRMessaging.messaging()

    override suspend fun getToken(): String? =
        try {
//            messaging.FCMToken
            ""
        } catch (e: Exception) {
            null
        }

    override suspend fun subscribeToTopic(topic: String) {
//        messaging.subscribeToTopic(topic)
    }

    override suspend fun unsubscribeFromTopic(topic: String) {
//        messaging.unsubscribeFromTopic(topic)
    }
}