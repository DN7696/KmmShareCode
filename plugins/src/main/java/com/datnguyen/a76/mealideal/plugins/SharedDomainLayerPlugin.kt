package com.datnguyen.a76.mealideal.plugins

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class SharedDomainLayerPlugin : Plugin<Project> {

    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply("org.jetbrains.kotlin.multiplatform")
                apply("kotlin-kapt")
                apply("java-library")
                apply("org.jetbrains.kotlin.kapt")
                apply("org.jetbrains.kotlin.plugin.serialization")
            }

            val kotlinExt = extensions.getByType<KotlinMultiplatformExtension>()
            val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

            kmmTargetConfig(kotlinExt)
            kmmSrcSetConfig(kotlinExt, libs)
        }
    }

    /**
     * Thêm target jvm() as a pure kotlin layer
     *
     * Mục đich là chỉ có jvm() cho domain
     *
     * TUy nhiên trong KMM hơi đặc biệt, vẫn cần khai báo ios Target để
     * khi build ios nó tìm thấy
     * Còn về măt logic thì nó k đúng lắm
     *
     * Note: Chỉ cần ios thôi. Còn android không cần
     */
    @OptIn(ExperimentalKotlinGradlePluginApi::class)
    private fun kmmTargetConfig(kotlinExt: KotlinMultiplatformExtension) {
        kotlinExt.jvm()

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

    private fun kmmSrcSetConfig(kotlinExt: KotlinMultiplatformExtension, libs: VersionCatalog) {
        kotlinExt.sourceSets.apply {
            getByName("commonMain") {
                dependencies {

                    implementation(libs.findLibrary("kotlinx-coroutines-core").get())
                    implementation(libs.findLibrary("kotlinx-datetime").get())

                    implementation(libs.findLibrary("koin-core").get())
                }
            }
        }
    }
}