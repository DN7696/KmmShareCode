plugins {
    id("com.datnguyen.a76.mealideal.plugins.application")
    // Do not delete this moko plugin, need enable here and :resources
    alias(libs.plugins.moko)
    // Do not delete this sqldelight plugin, need enable here and :core:data
    alias(libs.plugins.sqldelight)
    alias(libs.plugins.cocoapods)
}

kotlin {
    sourceSets {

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

        commonMain.dependencies {
            // Limitation: Hiện tại cái này chưa đưa vào plugin được
            // Dòng viết ở đây nó = depend + generate Res behind the scene
            // import mealideal.composeapp.generated.resources.Res
            // import mealideal.composeapp.generated.resources.compose_multiplatform
            // Trong plugin ta mới chỉ đảm bảo được phần dependences thôi
            // implementation(libs.findLibrary("compose-components-resources").get())
            // THIẾU PHẦN GENERATE CODE -> chưa làm đc
            implementation(compose.components.resources)

            implementation(projects.composeAppGateway)

            implementation(projects.core.nativelib)
            implementation(projects.core.network)
            implementation(projects.core.database)
            implementation(projects.core.data)
            implementation(projects.core.domain)
            implementation(projects.core.presentation)
            implementation(projects.core.appdesign)
            implementation(projects.core.navigation)
            implementation(projects.core.ads)

            api(projects.core.resources)
            implementation(projects.feature.auth.presentation)
            implementation(projects.feature.auth.data)
            implementation(projects.feature.auth.domain)

            implementation(projects.feature.main.home.presentation)
            implementation(projects.feature.main.home.data)
            implementation(projects.feature.main.home.domain)

            implementation(projects.feature.main.setting.presentation)
            implementation(projects.feature.main.setting.data)
            implementation(projects.feature.main.setting.domain)

            implementation(projects.feature.main.metrics.data)
            implementation(projects.feature.main.metrics.datasource)
            implementation(projects.feature.main.metrics.domain)

            implementation(projects.feature.main.meal.data)
            implementation(projects.feature.main.meal.datasource)
            implementation(projects.feature.main.meal.domain)
            implementation(projects.feature.main.meal.presentation)

            implementation(projects.feature.main.history.data)
            implementation(projects.feature.main.history.domain)
            implementation(projects.feature.main.history.presentation)

            implementation(projects.feature.main.nutrition.data)
            implementation(projects.feature.main.nutrition.domain)
            implementation(projects.feature.main.nutrition.presentation)

            implementation(projects.feature.onboarding.data)
            implementation(projects.feature.onboarding.domain)
            implementation(projects.feature.onboarding.presentation)
        }
    }

    cocoapods {
        version = "1.0"
        summary = "Root app module for pod"
        homepage = "Root app pod"
        ios.deploymentTarget = "15.8"
        podfile = project.file("../iosApp/Podfile")
        framework {
            baseName = "composeApp"
            isStatic = true
        }

        // Limitation: KMM pod plugin dang chua work với multiple mopdule
        // nên việc tách 1 submodule :firebaseApp dùng riêng cho firebase pod này hiện k đc
        // https://docs.google.com/document/d/11HlzmprW8ZQIkDcQ6AOiKxUTpSk9c9FUHvuIvkHcNHE/edit?tab=t.0#heading=h.7g9guqawci37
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
    }
}


android {
    namespace = "com.datnguyen.a76.mealideal"
}
