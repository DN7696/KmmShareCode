package com.datnguyen.a76.mealideal

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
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
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.ApplicationLifecycle
import com.datnguyen.a76.mealideal.composeappgateway.FbAnalyticsGateway
import com.datnguyen.a76.mealideal.composeappgateway.FbAuthGateway
import com.datnguyen.a76.mealideal.composeappgateway.FbCloudFuncGateway
import com.datnguyen.a76.mealideal.composeappgateway.FbFireStoreGateway
import com.datnguyen.a76.mealideal.composeappgateway.FbMessengerGateway
import com.datnguyen.a76.mealideal.composeappgateway.FbRemoteConfigGateway
import com.datnguyen.a76.mealideal.firebasefeature.FbAnalytics
import com.datnguyen.a76.mealideal.firebasefeature.FbAuth
import com.datnguyen.a76.mealideal.firebasefeature.FbCloudFunc
import com.datnguyen.a76.mealideal.firebasefeature.FbFireStore
import com.datnguyen.a76.mealideal.firebasefeature.FbIosAnalytics
import com.datnguyen.a76.mealideal.firebasefeature.FbIosAuth
import com.datnguyen.a76.mealideal.firebasefeature.FbIosCloudFunctions
import com.datnguyen.a76.mealideal.firebasefeature.FbIosFireStore
import com.datnguyen.a76.mealideal.firebasefeature.FbIosMessenger
import com.datnguyen.a76.mealideal.firebasefeature.FbMessenger
import com.datnguyen.a76.mealideal.firebasefeature.FbIosRemoteConfig
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.database.DatabaseDriver
import com.datnguyen.a76.mealideal.di.sharedPlatformKoinModules
import com.datnguyen.a76.mealideal.firebasefeature.FirebaseInit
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
    factory<FbRemoteConfigGateway> {
        FbIosRemoteConfig()
    }
    factory<FbAuthGateway> {
        FbIosAuth()
    }
    factory<FbMessengerGateway> {
        FbIosMessenger()
    }
    factory<FbAnalyticsGateway> {
        FbIosAnalytics()
    }
    factory<FbFireStoreGateway> {
        FbIosFireStore()
    }
    factory<FbCloudFuncGateway> {
        FbIosCloudFunctions()
    }
}