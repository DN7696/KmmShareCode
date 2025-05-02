package com.datnguyen.a76.mealideal.core.database

import app.cash.sqldelight.db.SqlDriver
import com.datnguyen.a76.db.AppDatabase
import app.cash.sqldelight.driver.native.NativeSqliteDriver

actual class DatabaseDriver {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(
            AppDatabase.Schema,
            "app.db"
        )
    }
}