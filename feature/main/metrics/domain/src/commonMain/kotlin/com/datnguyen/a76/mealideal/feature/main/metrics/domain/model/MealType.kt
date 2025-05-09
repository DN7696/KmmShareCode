package com.datnguyen.a76.mealideal.feature.main.metrics.domain.model

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.toLocalDateTime

enum class MealType {
    BREAKFAST,
    LUNCH,
    DINNER,
    SNACK;

    companion object {
        fun getMealTypeFromTime(): MealType {
            val instant = Instant.fromEpochMilliseconds(Clock.System.now().toEpochMilliseconds())
            val localDateTime = instant.toLocalDateTime(kotlinx.datetime.TimeZone.currentSystemDefault())
            val hour = localDateTime.hour

            return when (hour) {
                in 5..9 -> BREAKFAST
                in 11..14 -> LUNCH
                in 15..17 -> SNACK
                in 18..21 -> DINNER
                else -> SNACK
            }
        }
    }
}