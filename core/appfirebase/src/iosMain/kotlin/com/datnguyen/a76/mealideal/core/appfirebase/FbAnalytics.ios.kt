package com.datnguyen.a76.mealideal.core.appfirebase

actual class FbAnalytics {
//    private val analytics = FIRAnalytics.analytics()

    actual fun logEvent(name: String, params: Map<String, Any>?) {
//        analytics.logEventWithName(
//            name,
//            parameters: params?.mapValues { it.value as? NSObject }
//        )
    }

    actual fun setUserProperty(name: String, value: String?) {
//        analytics.setUserPropertyString(value, forName: name)
    }

    actual fun setUserId(id: String?) {
//        analytics.setUserID(id)
    }
}