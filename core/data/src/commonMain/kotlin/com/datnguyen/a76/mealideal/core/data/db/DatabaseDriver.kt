package com.datnguyen.a76.mealideal.core.data.db

import app.cash.sqldelight.db.SqlDriver

expect class DatabaseDriver {
    fun createDriver(): SqlDriver
}