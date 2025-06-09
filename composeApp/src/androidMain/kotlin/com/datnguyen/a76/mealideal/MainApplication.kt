package com.datnguyen.a76.mealideal

import android.app.Application
import com.datnguyen.a76.mealideal.config.AppPublicConfig
import com.datnguyen.a76.mealideal.core.appfirebase.AndroidFbAnalytics
import com.datnguyen.a76.mealideal.core.appfirebase.AndroidFbAuth
import com.datnguyen.a76.mealideal.core.appfirebase.AndroidFbFireStore
import com.datnguyen.a76.mealideal.core.appfirebase.AndroidFbMessenger
import com.datnguyen.a76.mealideal.core.appfirebase.FbAnalytics
import com.datnguyen.a76.mealideal.core.appfirebase.FbAndroidCloudFunctions
import com.datnguyen.a76.mealideal.core.appfirebase.FbAuth
import com.datnguyen.a76.mealideal.core.appfirebase.FbCloudFunc
import com.datnguyen.a76.mealideal.core.appfirebase.FbFireStore
import com.datnguyen.a76.mealideal.core.appfirebase.FbMessenger
import com.datnguyen.a76.mealideal.core.appfirebase.FbRemoteConfig
import com.datnguyen.a76.mealideal.core.data.localsetting.EncryptedSettingsFactory
import com.datnguyen.a76.mealideal.core.data.localsetting.SettingsFactory
import com.datnguyen.a76.mealideal.core.data.utils.MokoResByNativeCall
import com.datnguyen.a76.mealideal.core.database.DatabaseDriver
import com.datnguyen.a76.mealideal.core.navigation.MyViewModel
import com.datnguyen.a76.mealideal.di.sharedPlatformKoinModules
import com.google.firebase.Firebase
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.initialize
//import dev.gitlive.firebase.initialize

import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.component.KoinComponent
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


class MainApplication : Application(), KoinComponent {

    override fun onCreate() {
        super.onCreate()

        Firebase.initialize(this)
        FirebaseCrashlytics.getInstance().isCrashlyticsCollectionEnabled = true
        FirebaseAnalytics.getInstance(this).setAnalyticsCollectionEnabled(true)
//        dev.gitlive.firebase.Firebase.initialize(this)

        val firebaseAppCheck = FirebaseAppCheck.getInstance()
        firebaseAppCheck.installAppCheckProviderFactory(
            if (AppPublicConfig.IS_DEBUG) {
                DebugAppCheckProviderFactory.getInstance()
            } else {
                PlayIntegrityAppCheckProviderFactory.getInstance()
            }
        )


        if (AppPublicConfig.IS_DEBUG.not()) {
            FirebaseAppCheck.getInstance().getAppCheckToken(false).addOnSuccessListener {
                println("AppCheck Success: ${it.token}")
            }.addOnCanceledListener {
                println("AppCheck Cancel:")
            }.addOnFailureListener {exception ->
                println("AppCheck Failed: ${exception.message}")
            }
        }

        startKoin {
            androidLogger()
            androidContext(this@MainApplication)
            modules(sharedPlatformKoinModules() + androidPlatformKoinModules)
        }
    }
}

private val androidPlatformKoinModules: List<Module>
    get() = listOf(
        androidFlatFormDataLayerModule,
        androidFlatFormFirebaseModule
    )

private val androidFlatFormDataLayerModule = module {
    factory<SettingsFactory> {
        SettingsFactory(androidContext())
    }
    factory<EncryptedSettingsFactory> {
        EncryptedSettingsFactory(androidContext())
    }
    factory<DatabaseDriver> {
        DatabaseDriver(androidContext())
    }
    factory<MokoResByNativeCall> {
        MokoResByNativeCall(androidContext())
    }
}

private val androidFlatFormFirebaseModule = module {
    factory<FbRemoteConfig> {
        FbRemoteConfig()
    }
    factory<FbMessenger> {
        AndroidFbMessenger()
    }
    factory<FbAuth> {
        AndroidFbAuth()
    }
    factory<FbAnalytics> {
        AndroidFbAnalytics()
    }
    factory<FbFireStore> {
        AndroidFbFireStore()
    }
    factory<FbCloudFunc> {
        FbAndroidCloudFunctions()
    }

    viewModel {
        MyViewModel()
    }
}