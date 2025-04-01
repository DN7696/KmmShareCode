package com.datnguyen.a76.mealideal

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform