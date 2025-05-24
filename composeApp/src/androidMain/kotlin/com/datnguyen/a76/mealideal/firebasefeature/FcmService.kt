package com.datnguyen.a76.mealideal.firebasefeature

import com.datnguyen.a76.mealideal.showSimpleNotification
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class FcmService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        // 1. Từ notification payload
        val notificationTitle = message.notification?.title
        val notificationBody = message.notification?.body

        // 2. Từ data payload
        val dataTitle = message.data["title"]
        val dataBody = message.data["body"]
        val customData = message.data["custom_key"] // Các key tùy chỉnh khác

        // Kết hợp cả 2, ưu tiên notification trước
        val title = message.notification?.title ?: message.data["title"] ?: "Default Title"
        val body = message.notification?.body ?: message.data["body"] ?: "Default Message"
        println("android fcm: onMessageReceived - ${message.notification}")
        showSimpleNotification(
            this,
            title,
            body,
            isHighPriority = true
        )
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
//        println("android fcm: onNewToken")
        // Handle new token
        // save to storage
    }
}