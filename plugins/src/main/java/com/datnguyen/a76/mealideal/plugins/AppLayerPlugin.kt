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
            kmmSrcSetConfig(kotlinExt, libs)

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
                    implementation(libs.findLibrary("androidx-activity-compose").get())
                    implementation(libs.findLibrary("androidx-ui-tooling-preview").get())

                    implementation(libs.findLibrary("kotlinx-coroutines-android").get())

                    implementation(libs.findLibrary("koin-android").get())
                    implementation(libs.findLibrary("koin-android-compose").get())

                    implementation(libs.findLibrary("firebase-android-bom").get())
//                    implementation(libs.findLibrary("firebase-android-crashlytics-ktx").get())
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

                    implementation(libs.findLibrary("gitlive-firebase-kotlin-crashlytics").get())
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