package com.datnguyen.a76.mealideal

import androidx.compose.ui.window.ComposeUIViewController
import com.datnguyen.a76.mealideal.core.appfirebase.FbAnalytics
import com.datnguyen.a76.mealideal.core.appfirebase.FbAuth
import com.datnguyen.a76.mealideal.core.appfirebase.FbCloudFunc
import com.datnguyen.a76.mealideal.core.appfirebase.FbFireStore
import com.datnguyen.a76.mealideal.core.appfirebase.FbMessenger
import com.datnguyen.a76.mealideal.core.appfirebase.FbRemoteConfig
import com.datnguyen.a76.mealideal.core.appfirebase.FirebaseInit
import com.datnguyen.a76.mealideal.core.appfirebase.LoginGoogleView
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.database.DatabaseDriver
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
        FirebaseInit.init()
    }
) {

//    throw Exception("test crash firebase from ios")
    App()
}

private val iosPlatformKoinModules: List<Module>
    get() = listOf(
        iosFlatFormDataLayerModule,
        iosFlatFormFirebaseModule
    )

private val iosFlatFormDataLayerModule = module {
    factory<SettingsFactory> {
        SettingsFactory()
    }
    factory<EncryptedSettingsFactory> {
        EncryptedSettingsFactory()
    }
    factory<DatabaseDriver> {
        DatabaseDriver()
    }
    factory<MokoResByNativeCall> {
        MokoResByNativeCall()
    }
}

private val iosFlatFormFirebaseModule = module {
    factory<FbRemoteConfig> {
        FbRemoteConfig()
    }
    factory<FbMessenger> {
        FbMessenger()
    }
    factory<FbAuth> {
        FbAuth()
    }
    factory<FbAnalytics> {
        FbAnalytics()
    }
    factory<FbFireStore> {
        FbFireStore()
    }
    factory<FbCloudFunc> {
        FbCloudFunc()
    }

    factory<LoginGoogleView> {
        LoginGoogleView()
    }
}