package com.datnguyen.a76.mealideal

import com.datnguyen.a76.mealideal.core.nativelib.weatherKey

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}! with key = ${weatherKey()}"
    }
}