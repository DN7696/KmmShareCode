package com.datnguyen.a76.mealideal.core.network.exceptions

import io.ktor.client.statement.HttpResponse

class RedirectedResponseException(response: HttpResponse, s: String) : Throwable()