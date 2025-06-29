plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
    alias(libs.plugins.cocoapods)
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.appfirebase"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.config)
            implementation(projects.core.appdesign)
            implementation(projects.core.resources)
//            implementation(projects.core.data)
        }

        androidMain.dependencies {
            implementation(dependencies.platform(libs.firebase.android.bom))
            implementation(libs.firebase.android.crashlytics.ktx)
            implementation(libs.firebase.config.ktx)
            implementation(libs.firebase.analytics.ktx)
            implementation(libs.firebase.android.fcm)
            implementation(libs.firebase.android.auth)
            implementation(libs.firebase.android.google.auth)
            implementation(libs.firebase.android.firestore)
            implementation(libs.firebase.android.functions)
        }
    }

    cocoapods {
        version = "1.0"
        summary = "Firebase module for pod"
        homepage = "Firebase pod"
        ios.deploymentTarget = "15.8"
        podfile = project.file("../../iosApp/Podfile")

        framework {
            baseName = "appfirebase"
            isStatic = false
        }
        pod("FirebaseCore") {
            version = "11.11.0"
            extraOpts += listOf("-compiler-option", "-fmodules")
            moduleName = "FirebaseCore"
        }
        pod("FirebaseAuth") {
            version = "11.11.0"
            extraOpts += listOf("-compiler-option", "-fmodules")
            moduleName = "FirebaseAuth"
        }
        pod("FirebaseCrashlytics") {
            version = "11.11.0"
            extraOpts += listOf("-compiler-option", "-fmodules")
            moduleName = "FirebaseCrashlytics"
        }
        pod("FirebaseAnalytics") {
            version = "11.11.0"
            extraOpts += listOf("-compiler-option", "-fmodules")
            moduleName = "FirebaseAnalytics"
        }
        pod("GoogleSignIn") {
            version = "8.0.0"
            extraOpts += listOf("-compiler-option", "-fmodules")
            moduleName = "GoogleSignIn"
        }

    }
}
