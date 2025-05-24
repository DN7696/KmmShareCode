import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    // Dont use plugin common for this module -> setup normally
//    id("com.datnguyen.a76.mealideal.plugins.shared.data")
    alias(libs.plugins.moko)
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}


kotlin {
    sourceSets {
        commonMain.dependencies {
            @OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)
            implementation(compose.components.resources)
            api(libs.moko.resources)
            api(libs.moko.resources.compose)
            api(libs.compose.material3)
        }
    }

    androidTarget().apply {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries?.framework {
            baseName = "ShareResFrameWork"
            export(libs.moko.resources)
            export(libs.moko.resources.compose)
        }
    }
}

multiplatformResources {
    resourcesPackage.set("com.datnguyen.a76.mealideal.core.resources") // required
    resourcesClassName.set("SharedRes") // optional, default MR
//    resourcesVisibility.set(MRVisibility.Internal) // optional, default Public
    iosBaseLocalizationRegion.set("en") // optional, default "en"
    iosMinimalDeploymentTarget.set("11.0") // optional, default "9.0"

}

android {
    namespace = "com.datnguyen.a76.mealideal.core.resources"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    defaultConfig.targetSdk = libs.versions.android.targetSdk.get().toInt()

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("debug")
        }
        getByName("release") {
            isMinifyEnabled = false
        }

//        maybeCreate("stg").apply {
//            initWith(buildTypes.getByName("debug"))
//            matchingFallbacks += listOf("debug")
//        }
    }

    signingConfigs {
        getByName("debug") {
            storeFile = rootProject.file("debug.keystore")
            storePassword = "android"
            keyAlias = "AndroidDebugKey"
            keyPassword = "android"
        }
    }
}