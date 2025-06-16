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

class SharedDataSourcePlugin : Plugin<Project> {

    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply("com.android.library")
                apply("org.jetbrains.kotlin.multiplatform")
                apply("kotlin-kapt")
                apply("org.jetbrains.kotlin.kapt")
                apply("org.jetbrains.kotlin.plugin.serialization")
                apply("com.google.gms.google-services")
            }

            val kotlinExt = extensions.getByType<KotlinMultiplatformExtension>()
            val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

            kmmTargetConfig(kotlinExt)
            kmmSrcSetConfig(target, kotlinExt, libs)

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
            }
        }
    }

    private fun kmmSrcSetConfig(target: Project, kotlinExt: KotlinMultiplatformExtension, libs: VersionCatalog) {
        kotlinExt.sourceSets.apply {
            getByName("androidMain").apply {
                dependencies {
                    implementation(libs.findLibrary("ktor-client-okhttp").get())
                    implementation(libs.findLibrary("ktor-client-android").get())
                    implementation(libs.findLibrary("kotlinx-coroutines-android").get())

                    implementation(libs.findLibrary("koin-android").get())
                    implementation(libs.findLibrary("koin-android-compose").get())
                }
            }

//            // By default, we dont have iosMain
//            // Using maybeCreate (instead of getByName). it will create if it is not exist
//            maybeCreate("iosMain").apply {
//                dependencies {
//                    implementation(libs.findLibrary("ktor-client-darwin").get())
//                    implementation(libs.findLibrary("delight-native-driver").get())
//                }
//            }
            listOf(
                getByName("iosX64Main"),
                getByName("iosArm64Main"),
                getByName("iosSimulatorArm64Main")
            ).forEach { iosTarget ->
                with(iosTarget) {
                    dependencies {
                        implementation(libs.findLibrary("ktor-client-darwin").get())
                    }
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
                }
            }
        }
    }
}