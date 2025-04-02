package com.datnguyen.a76.mealideal.core.network

import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.Logger

actual val requestLogger: Logger
    get() = Logger.ANDROID