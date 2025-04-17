plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.data")
    alias(libs.plugins.google.services)
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.appfirebase"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.config)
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

        iosMain.dependencies {

        }
    }
}