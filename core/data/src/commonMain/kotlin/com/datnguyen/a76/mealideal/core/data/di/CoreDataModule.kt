package com.datnguyen.a76.mealideal.core.data.di

import com.datnguyen.a76.mealideal.core.data.db.LocalDatabase
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import org.koin.dsl.module


val provideCoreDataModule = module {
    factory { LocalDatabase(get()) }
}
