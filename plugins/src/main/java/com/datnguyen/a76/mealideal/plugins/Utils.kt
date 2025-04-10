package com.datnguyen.a76.mealideal.plugins

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.kotlin.dsl.getByType

/**
 * Input: project ':feature:auth:presentation'
 * Output expected: FeatureAuthPresentation
 */
fun formatProjectPathToPascalCase(input: String): String {
    val regex = Regex("project\\s*'(:[\\w:-]+)'")
    val matchResult = regex.find(input)

    val path = matchResult?.groups?.get(1)?.value ?: return ""

    return path
        .split(":")
        .filter { it.isNotBlank() }
        .joinToString("") { it.replaceFirstChar { c -> c.uppercaseChar() } }
}

fun androidPlatformConfig(target: Project, libs: VersionCatalog) {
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
//                maybeCreate("stg").apply {
//                    initWith(buildTypes.getByName("debug"))
//                    matchingFallbacks += listOf("debug")
//                }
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