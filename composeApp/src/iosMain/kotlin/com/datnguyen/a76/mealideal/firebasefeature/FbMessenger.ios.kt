package com.datnguyen.a76.mealideal.firebasefeature

import kotlinx.coroutines.suspendCancellableCoroutine
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine
//import cocoapods.FirebaseMessaging.FIRMessaging
//import cocoapods.FirebaseMessaging.FIRMessagingDelegateProtocol
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSError
import platform.darwin.NSObject
import platform.UserNotifications.*
import platform.UIKit.UIApplication
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.UserNotifications.UNUserNotificationCenter

@OptIn(ExperimentalForeignApi::class)
class FbIosMessenger : FbMessenger {
//        private val messaging = FIRMessaging.messaging()
//    private var onMessageReceived: ((Map<String, Any>) -> Unit)? = null
//
//    init {
//        setupMessaging()
//        requestNotificationPermission()
//    }
//
//    private fun setupMessaging() {
//        messaging.setDelegate(object : NSObject(), FIRMessagingDelegateProtocol {
//            override fun messaging(messaging: FIRMessaging, didReceiveRegistrationToken: String?) {
//                println("Refreshed FCM token: $didReceiveRegistrationToken")
//                // Implement your token refresh logic here
//            }
//        })
//    }

    private fun requestNotificationPermission() {
        val center = UNUserNotificationCenter()
        val options = UNAuthorizationOptionAlert.or(
            UNAuthorizationOptionSound
        ).or(UNAuthorizationOptionBadge)

        center.requestAuthorizationWithOptions(
            options
        ) { granted, error ->
            if (granted) {
                println("Notification permission granted")
//                UIApplication.sharedApplication.registerForRemoteNotifications()
            } else {
                println("Notification permission denied: ${error?.localizedDescription}")
            }
        }
    }

    override suspend fun getToken(): String? = suspendCancellableCoroutine { continuation ->
//        messaging.tokenWithCompletion { token, error ->
//            if (error != null) {
//                println("Error fetching FCM registration token: ${error.localizedDescription}")
//                if (continuation.isActive) continuation.resume(null)
//            } else {
//                println("FCM registration token: $token")
//                if (continuation.isActive) continuation.resume(token)
//            }
//        }
    }

    override suspend fun subscribeToTopic(topic: String): Unit = suspendCoroutine { continuation ->
//        messaging.subscribeToTopic(topic) { error ->
//            if (error != null) {
//                println("Error subscribing to topic $topic: ${error.localizedDescription}")
//                continuation.resumeWithException(Exception("Failed to subscribe to topic $topic: ${error.localizedDescription}"))
//            } else {
//                println("Subscribed to topic: $topic")
//                continuation.resume(Unit)
//            }
//        }
    }

    override suspend fun unsubscribeFromTopic(topic: String): Unit = suspendCoroutine { continuation ->
//        messaging.unsubscribeFromTopic(topic) { error ->
//            if (error != null) {
//                println("Error unsubscribing from topic $topic: ${error.localizedDescription}")
//                continuation.resumeWithException(Exception("Failed to unsubscribe from topic $topic: ${error.localizedDescription}"))
//            } else {
//                println("Unsubscribed from topic: $topic")
//                continuation.resume(Unit)
//            }
//        }
    }

    // Method to handle incoming messages
//    fun handleRemoteMessage(userInfo: Map<String, Any>) {
//        onMessageReceived?.invoke(userInfo)
//    }
//
//    // Set callback for message handling
//    fun setMessageReceivedCallback(callback: (Map<String, Any>) -> Unit) {
//        onMessageReceived = callback
//    }

    // Method to show local notification
//    fun showLocalNotification(title: String, body: String) {
//        val center = UNUserNotificationCenter()
//        val content = UNMutableNotificationContent().apply {
//            this.title = title
//            this.body = body
//            this.sound = UNNotificationSound.defaultSound
//        }
//
//        val request = UNNotificationRequest.requestWithIdentifier(
//            "notification_",
//            content,
//            UNTimeIntervalNotificationTrigger.triggerWithTimeInterval(1.0, false)
//        )
//
//        center.addNotificationRequest(request) { error ->
//            error?.let {
//                println("Error showing notification: ${it.localizedDescription}")
//            }
//        }
//    }
//    override suspend fun getToken(): String? {
//        TODO("Not yet implemented")
//    }
//
//    override suspend fun subscribeToTopic(topic: String) {
//        TODO("Not yet implemented")
//    }
//
//    override suspend fun unsubscribeFromTopic(topic: String) {
//        TODO("Not yet implemented")
//    }
}