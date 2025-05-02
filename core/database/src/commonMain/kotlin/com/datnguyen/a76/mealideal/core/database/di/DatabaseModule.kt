package com.datnguyen.a76.mealideal.core.database.di

import com.datnguyen.a76.db.AppDatabase
import com.datnguyen.a76.mealideal.core.database.DatabaseDriver
import org.koin.dsl.module

val provideDatabaseModule = module {
    factory {
        val dbDriver = get<DatabaseDriver>()
        AppDatabase(dbDriver.createDriver())
    }
}
