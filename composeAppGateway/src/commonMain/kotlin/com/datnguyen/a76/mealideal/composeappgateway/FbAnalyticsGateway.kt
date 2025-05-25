package com.datnguyen.a76.mealideal.composeappgateway

interface FbAnalyticsGateway {
    fun logEvent(name: String, params: Map<String, Any>? = null)
    fun setUserProperty(name: String, value: String?)
    fun setUserId(id: String?)
}

object AnalyticsEvent {
    const val SCREEN_VIEW = "screen_view"
    const val LOGIN = "login"
    const val SIGN_UP = "sign_up"
    const val ADD_TO_CART = "add_to_cart"
    const val PURCHASE = "purchase"
    const val SEARCH = "search"
}

object AnalyticsParam {
    const val SCREEN_NAME = "screen_name"
    const val METHOD = "method"
    const val ITEM_ID = "item_id"
    const val ITEM_NAME = "item_name"
    const val PRICE = "price"
    const val QUANTITY = "quantity"
    const val SEARCH_TERM = "search_term"
}