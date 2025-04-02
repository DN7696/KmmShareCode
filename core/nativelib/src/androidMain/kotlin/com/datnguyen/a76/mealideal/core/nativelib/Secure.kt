package com.datnguyen.a76.mealideal.core.nativelib

class Secure {

    external fun getWeatherKey(): String

    companion object {
        init {
            System.loadLibrary("nativelib")
        }
    }
}