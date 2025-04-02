package com.datnguyen.a76.mealideal.core.nativelib

actual fun platform() = "Android"

actual fun weatherKey(): String {
    return "From Android : ${Secure().getWeatherKey()}"
}