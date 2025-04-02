package com.datnguyen.a76.mealideal.core.domain.extensions

fun Long.formattedCount(): String {
    val value = this.toDouble()
    return when {
        value < 10_000 -> this.toString()
        value < 1_000_000 -> "${(value / 1_000).format1Digit()}K"
        value < 1_000_000_000 -> "${(value / 1_000_000).format1Digit()}M"
        else -> "${(value / 1_000_000_000).format1Digit()}B"
    }
}

// Format 1 số thập phân, dùng được trong commonMain
fun Double.format1Digit(): String {
    val value = (this * 10).toInt() / 10.0
    return if (value % 1.0 == 0.0) {
        value.toInt().toString()
    } else {
        value.toString()
    }
}

// ✅ Random giờ upload: "7h", "23h", ...
fun randomUploadDate(): String = "${(1..24).random()}h"

// ✅ Ghép cặp số quốc tế: "84-123456789"
fun Pair<String, String>.getFormattedInternationalNumber(): String =
    "${this.first}-${this.second}".trim()