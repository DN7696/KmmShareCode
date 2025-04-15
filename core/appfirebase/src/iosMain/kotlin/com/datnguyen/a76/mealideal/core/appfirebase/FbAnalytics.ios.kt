package com.datnguyen.a76.mealideal.core.appfirebase

class FbIosAnalytics: FbAnalytics {
//    private val analytics = FIRAnalytics.analytics()

    override fun logEvent(name: String, params: Map<String, Any>?) {
//        analytics.logEventWithName(
//            name,
//            parameters: params?.mapValues { it.value as? NSObject }
//        )
    }

    override fun setUserProperty(name: String, value: String?) {
//        analytics.setUserPropertyString(value, forName: name)
    }

    override fun setUserId(id: String?) {
//        analytics.setUserID(id)
    }
}