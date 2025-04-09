package com.datnguyen.a76.mealideal

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.ApplicationLifecycle
import com.datnguyen.a76.mealideal.core.data.db.DatabaseDriver
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.navigation.navigators.stack.DefaultRootNavigator
import com.datnguyen.a76.mealideal.di.sharedPlatformKoinModules
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module

fun MainViewController() = ComposeUIViewController(
    configure = {
        startKoin {
            modules(sharedPlatformKoinModules() + iosPlatformKoinModules)
        }
    }
) {
    val rootComponent = remember {
        DefaultRootNavigator(DefaultComponentContext(ApplicationLifecycle()))
    }
    App(rootNavigator = rootComponent)
}

private val iosPlatformKoinModules: List<Module>
    get() = listOf(
        iosFlatFormDataLayerModule
    )

private val iosFlatFormDataLayerModule = module {
    single<SettingsFactory> {
        SettingsFactory()
    }
    single<EncryptedSettingsFactory> {
        EncryptedSettingsFactory()
    }
    single<DatabaseDriver> {
        DatabaseDriver()
    }
}