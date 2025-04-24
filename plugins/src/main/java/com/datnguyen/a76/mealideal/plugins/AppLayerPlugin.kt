package com.datnguyen.a76.mealideal.plugins

import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.gradle.api.JavaVersion

class AppLayerPlugin : Plugin<Project> {

    companion object {
        private const val APP_ID = "com.datnguyen.a76.mealideal"
    }

    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply("com.android.application")
                apply("org.jetbrains.kotlin.multiplatform")
                apply("kotlin-kapt")
                apply("org.jetbrains.kotlin.plugin.compose")
                apply("org.jetbrains.compose")
                apply("org.jetbrains.kotlin.kapt")
                apply("org.jetbrains.kotlin.plugin.serialization")
                apply("com.google.firebase.crashlytics")
                apply("com.google.gms.google-services")
            }

            val kotlinExt = extensions.getByType<KotlinMultiplatformExtension>()
            val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

            kmmTargetConfig(kotlinExt)
            kmmSrcSetConfig(target, kotlinExt, libs)

            androidPlatformConfig(target, libs)

            // Debug dependencies only
            dependencies {
                add("debugImplementation", libs.findLibrary("compose-components-uiTooling").get())
            }

        }
    }

    @OptIn(ExperimentalKotlinGradlePluginApi::class)
    private fun kmmTargetConfig(kotlinExt: KotlinMultiplatformExtension) {

        // Android target
        kotlinExt.androidTarget().apply {
            compilerOptions {
                jvmTarget.set(JvmTarget.JVM_17)
            }
        }

        // Ios Target
        listOf(
            kotlinExt.iosX64(),
            kotlinExt.iosArm64(),
            kotlinExt.iosSimulatorArm64()
        ).forEach { iosTarget ->
            iosTarget.binaries?.framework {
                // Input: project ':feature:auth:presentation'
                // Output expected: FeatureAuthPresentation
                baseName = formatProjectPathToPascalCase(project.displayName)
            }
        }
    }

    private fun kmmSrcSetConfig(target: Project, kotlinExt: KotlinMultiplatformExtension, libs: VersionCatalog) {
        kotlinExt.sourceSets.apply {
            getByName("androidMain").apply {
                dependencies {
                    implementation(libs.findLibrary("androidx-activity-compose").get())
                    implementation(libs.findLibrary("androidx-ui-tooling-preview").get())

                    implementation(libs.findLibrary("kotlinx-coroutines-android").get())

                    implementation(libs.findLibrary("koin-android").get())
                    implementation(libs.findLibrary("koin-android-compose").get())
                    implementation(libs.findLibrary("activity-ktx").get())

                    implementation(target.dependencies.platform(libs.findLibrary("firebase-android-bom").get()))
                    implementation(libs.findLibrary("firebase-android-crashlytics-ktx").get())
                    implementation(libs.findLibrary("firebase-android-fcm").get())
                    implementation(libs.findLibrary("firebase-android-auth").get())
                    implementation(libs.findLibrary("firebase-android-firestore").get())
                    implementation(libs.findLibrary("firebase-android-functions").get())
                    implementation(libs.findLibrary("firebase-analytics-ktx").get())
                    implementation(libs.findLibrary("firebase-android-appcheck").get())
                    implementation(libs.findLibrary("firebase-android-appcheck-debug").get())
                    implementation(libs.findLibrary("firebase-android-google-auth").get())
                    implementation("com.google.android.gms:play-services-auth:20.7.0")

                    // Dung cho android 12, nhung co fallback cho lower ver
                    implementation("androidx.core:core-splashscreen:1.0.1")
                }
            }
            getByName("commonMain").apply {
                dependencies {
                    implementation(libs.findLibrary("compose-runtime").get())
                    implementation(libs.findLibrary("compose-foundation").get())
                    implementation(libs.findLibrary("compose-material").get())
                    implementation(libs.findLibrary("compose-ui").get())
                    implementation(libs.findLibrary("compose-components-resources").get())
                    implementation(libs.findLibrary("compose-components-uiToolingPreview").get())
                    implementation(libs.findLibrary("androidx-lifecycle-viewmodel").get())
                    implementation(libs.findLibrary("androidx-lifecycle-runtime-compose").get())

                    implementation(libs.findLibrary("kotlinx-coroutines-core").get())

                    implementation(libs.findLibrary("koin-core").get())
                    implementation(libs.findLibrary("koin-compose-multiplatform").get())
                    implementation(libs.findLibrary("koin-composeVM-multiplatform").get())

                    implementation(libs.findLibrary("coil3-compose").get())
                    implementation(libs.findLibrary("coil3-compose-core").get())
                    implementation(libs.findLibrary("coil3-network-ktor").get())
                    implementation(libs.findLibrary("coil3-mp").get())

                    implementation(libs.findLibrary("decompose").get())
                    implementation(libs.findLibrary("decompose-extensions-compose").get())

                    implementation(libs.findLibrary("moko-permission").get())
                    implementation(libs.findLibrary("moko-permission-compose").get())
                    implementation(libs.findLibrary("moko-permission-gallery").get())
                    implementation(libs.findLibrary("moko-permission-notification").get())
                    implementation(libs.findLibrary("moko-permission-storage").get())
                    implementation(libs.findLibrary("moko-permission-location").get())
//                    implementation(libs.findLibrary("gitlixve-firebase-kotlin-crashlytics").get())
//                    implementation(libs.findLibrary("gitlive-firebase-common").get())
//                    implementation(libs.findLibrary("gitlive-firebase-firestore").get())
//                    implementation(libs.findLibrary("gitlive-firebase-remote-config").get())
//                    implementation(libs.findLibrary("gitlive-firebase-auth").get())
//                    implementation(libs.findLibrary("gitlive-firebase-analytics").get())
//                    implementation(libs.findLibrary("gitlive-firebase-functions").get())
//                    implementation(libs.findLibrary("gitlive-firebase-messaging").get())
                }
            }
        }
    }

    private fun androidPlatformConfig(target: Project, libs: VersionCatalog) {
        with(target) {
            extensions.getByType<ApplicationExtension>().apply {
                compileSdk = libs.findVersion("android-compileSdk").get().displayName.toInt()
                defaultConfig {
                    applicationId = APP_ID
                    minSdk = libs.findVersion("android-minSdk").get().displayName.toInt()
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                    versionCode = libs.findVersion("android-versionCode").get().displayName.toInt()
                    versionName = libs.findVersion("android-versionName").get().displayName
                }
                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                }
                defaultConfig.targetSdk =
                    libs.findVersion("android-targetSdk").get().displayName.toInt()

                packaging {
                    resources {
                        excludes += "/META-INF/{AL2.0,LGPL2.1}"
                    }
                }

                signingConfigs {
                    getByName("debug") {
                        storeFile = rootProject.file("debug.keystore")
                        storePassword = "android"
                        keyAlias = "AndroidDebugKey"
                        keyPassword = "android"
                    }
                }

                buildTypes {
                    debug {
                        applicationIdSuffix = ".debug"
                        signingConfig = signingConfigs.getByName("debug")
                    }
//                    maybeCreate("stg").apply {
//                        initWith(buildTypes.getByName("debug"))
//                        matchingFallbacks += listOf("debug")
//                    }
                    release {
                        isMinifyEnabled = true
                        proguardFiles(
                            getDefaultProguardFile("proguard-android-optimize.txt"),
                            "proguard-rules.pro"
                        )
                    }
                }
            }
        }
    }
}