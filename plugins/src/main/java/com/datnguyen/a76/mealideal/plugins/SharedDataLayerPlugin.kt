package com.datnguyen.a76.mealideal.plugins

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.gradle.api.JavaVersion

class SharedDataLayerPlugin : Plugin<Project> {

    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply("com.android.library")
                apply("org.jetbrains.kotlin.multiplatform")
                apply("kotlin-kapt")
                apply("org.jetbrains.kotlin.kapt")
                apply("org.jetbrains.kotlin.plugin.serialization")
            }

            val kotlinExt = extensions.getByType<KotlinMultiplatformExtension>()
            val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

            kmmTargetConfig(kotlinExt)
            kmmSrcSetConfig(kotlinExt, libs)

            androidPlatformConfig(target, libs)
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
                freeCompilerArgs += listOf(
                    "-Xbinary=bundleId=com.datnguyen.a76.mealideal"
                )
            }
        }
    }

    private fun kmmSrcSetConfig(kotlinExt: KotlinMultiplatformExtension, libs: VersionCatalog) {
        kotlinExt.sourceSets.apply {
            getByName("androidMain").apply {
                dependencies {
                    implementation(libs.findLibrary("ktor-client-okhttp").get())
                    implementation(libs.findLibrary("ktor-client-android").get())
                    implementation(libs.findLibrary("kotlinx-coroutines-android").get())

                    implementation(libs.findLibrary("koin-android").get())
                    implementation(libs.findLibrary("koin-android-compose").get())
                    implementation(libs.findLibrary("delight-android-driver").get())

                    implementation(libs.findLibrary("androidx-security-crypto").get())
                }
            }

            // By default, we dont have iosMain
            // Using maybeCreate (instead of getByName). it will create if it is not exist
            maybeCreate("iosMain").apply {
                dependencies {
                    implementation(libs.findLibrary("ktor-client-darwin").get())
                    implementation(libs.findLibrary("delight-native-driver").get())
                }
            }
            getByName("commonMain").apply {
                dependencies {

                    implementation(libs.findLibrary("ktor-client-core").get())
                    implementation(libs.findLibrary("ktor-client-auth").get())
                    implementation(libs.findLibrary("ktor-client-logging-jvm").get())
                    implementation(libs.findLibrary("ktor-client-content-negotiation").get())
                    implementation(libs.findLibrary("ktor-serialization-kotlinx-json").get())
                    implementation(libs.findLibrary("kotlinx-coroutines-core").get())
                    implementation(libs.findLibrary("kotlinx-datetime").get())

                    implementation(libs.findLibrary("koin-core").get())
                    implementation(libs.findLibrary("koin-composeVM-multiplatform").get())

                    implementation(libs.findLibrary("delight-runtime").get())
                    implementation(libs.findLibrary("delight-coroutines").get())

                    implementation(libs.findLibrary("multiplatform-settings").get())
                    implementation(libs.findLibrary("multiplatform-settings-no-arg").get())
                    implementation(libs.findLibrary("multiplatform-settings-coroutines").get())
                }
            }
        }
    }

    private fun androidPlatformConfig(target: Project, libs: VersionCatalog) {
        with(target) {
            extensions.getByType<LibraryExtension>().apply {
                compileSdk = libs.findVersion("android-compileSdk").get().displayName.toInt()
                defaultConfig {
                    minSdk = libs.findVersion("android-minSdk").get().displayName.toInt()
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                    consumerProguardFiles("consumer-rules.pro")
                }
                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                }
                defaultConfig.targetSdk = libs.findVersion("android-targetSdk").get().displayName.toInt()

                packaging {
                    resources {
                        excludes += "/META-INF/{AL2.0,LGPL2.1}"
                    }
                }

                buildTypes {
                    debug {
                        signingConfig = signingConfigs.getByName("debug")
                    }
                    getByName("release").apply {
                        isMinifyEnabled = false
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
            }
        }
    }
}