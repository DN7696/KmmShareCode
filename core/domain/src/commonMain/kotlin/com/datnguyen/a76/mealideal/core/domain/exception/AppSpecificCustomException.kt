package com.datnguyen.a76.mealideal.core.domain.exception



data class AppSpecificCustomException (
    override val message: String,
    val code: Int? = null,
): Exception(message)
