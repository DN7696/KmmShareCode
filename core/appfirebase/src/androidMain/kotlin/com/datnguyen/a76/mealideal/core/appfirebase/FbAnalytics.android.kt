package com.datnguyen.a76.mealideal.core.appfirebase

import androidx.core.bundle.Bundle
import com.google.firebase.Firebase
import com.google.firebase.analytics.analytics

actual class FbAnalytics {
    private val analytics = Firebase.analytics

    actual fun logEvent(name: String, params: Map<String, Any>?) {
        val bundle = Bundle().apply {
            params?.forEach { (key, value) ->
                when (value) {
                    is String -> putString(key, value)
                    is Int -> putInt(key, value)
                    is Long -> putLong(key, value)
                    is Double -> putDouble(key, value)
                    is Boolean -> putBoolean(key, value)
                }
            }
        }
        analytics.logEvent(name, bundle)
    }

    actual fun setUserProperty(name: String, value: String?) {
        analytics.setUserProperty(name, value)
    }

    actual fun setUserId(id: String?) {
        analytics.setUserId(id)
    }
}