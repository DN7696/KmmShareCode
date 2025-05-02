package com.datnguyen.a76.mealideal

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.ApplicationLifecycle
import com.datnguyen.a76.mealideal.core.appfirebase.FbAnalytics
import com.datnguyen.a76.mealideal.core.appfirebase.FbAuth
import com.datnguyen.a76.mealideal.core.appfirebase.FbCloudFunc
import com.datnguyen.a76.mealideal.core.appfirebase.FbFireStore
import com.datnguyen.a76.mealideal.core.appfirebase.FbIosAnalytics
import com.datnguyen.a76.mealideal.core.appfirebase.FbIosAuth
import com.datnguyen.a76.mealideal.core.appfirebase.FbIosCloudFunctions
import com.datnguyen.a76.mealideal.core.appfirebase.FbIosFireStore
import com.datnguyen.a76.mealideal.core.appfirebase.FbIosMessenger
import com.datnguyen.a76.mealideal.core.appfirebase.FbMessenger
import com.datnguyen.a76.mealideal.core.appfirebase.FbRemoteConfig
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.database.DatabaseDriver
import com.datnguyen.a76.mealideal.core.navigation.DefaultAppStackHost
import com.datnguyen.a76.mealideal.di.sharedPlatformKoinModules
//import dev.gitlive.firebase.Firebase
//import dev.gitlive.firebase.crashlytics.crashlytics
//import dev.gitlive.firebase.initialize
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
        DefaultAppStackHost(DefaultComponentContext(ApplicationLifecycle()))
    }
//    throw Exception("test crash firebase from ios")
    App(appStackHost = rootComponent)
}

private val iosPlatformKoinModules: List<Module>
    get() = listOf(
        iosFlatFormDataLayerModule,
        iosFlatFormFirebaseModule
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

private val iosFlatFormFirebaseModule = module {
    single<FbRemoteConfig> {
        FbRemoteConfig()
    }
    single<FbAuth> {
        FbIosAuth()
    }
    single<FbMessenger> {
        FbIosMessenger()
    }
    single<FbAnalytics> {
        FbIosAnalytics()
    }
    single<FbFireStore> {
        FbIosFireStore()
    }
    single<FbCloudFunc> {
        FbIosCloudFunctions()
    }
}