package com.datnguyen.a76.mealideal.core.domain.result

enum class ErrorType {
    NETWORK,
    TIMEOUT,
    UNKNOWN,
    IO,
    NOTE_APP_NOT_RETRY,
    SERVER,
    AUTH,
}