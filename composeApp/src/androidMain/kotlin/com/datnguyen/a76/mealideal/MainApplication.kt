package com.datnguyen.a76.mealideal

import android.app.Application
import com.datnguyen.a76.mealideal.core.data.db.DatabaseDriver
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.di.sharedPlatformKoinModules

import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.component.KoinComponent
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

class MainApplication : Application(), KoinComponent {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@MainApplication)
            modules(sharedPlatformKoinModules() + androidPlatformKoinModules)
        }
    }
}

private val androidPlatformKoinModules: List<Module>
    get() = listOf(
        androidFlatFormDataLayerModule
    )

private val androidFlatFormDataLayerModule = module {
    single<SettingsFactory> {
        SettingsFactory(androidContext())
    }
    single<EncryptedSettingsFactory> {
        EncryptedSettingsFactory(androidContext())
    }
    single<DatabaseDriver> {
        DatabaseDriver(androidContext())
    }
}