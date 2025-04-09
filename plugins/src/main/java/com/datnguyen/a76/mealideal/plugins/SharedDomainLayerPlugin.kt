package com.datnguyen.a76.mealideal.plugins

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * - KHÔNG THÊ TẠO pure kotlin layer trong KMM
 *
 * Compile OK nhưng Runtime FAILED - NotFound
 * - Trong dự án Android thuần túy, khi bạn tạo một module Kotlin thuần, Gradle sẽ biên dịch nó thành các bytecode Java (.class) và đóng gói vào JAR. Khi ứng dụng Android của bạn chạy, runtime Android có thể tìm thấy và sử dụng các lớp trong module Kotlin đó mà không cần plugin Android Library.
 * - Tuy nhiên, trong KMM (Kotlin Multiplatform Mobile), cơ chế hoạt động hơi khác:
 *
 * KMM được thiết kế để chia sẻ code giữa nhiều platform (Android, iOS, JS, etc.)
 * Mỗi platform có cách riêng để đóng gói và sử dụng code
 *
 * Khi bạn không sử dụng plugin Android Library trong một module KMM, code của bạn sẽ được biên dịch nhưng có thể không được đóng gói đúng cách để Android runtime có thể tìm thấy khi chạy. Plugin Android Library giúp đảm bảo code được đóng gói thành một Android AAR (Android Archive) có thể được sử dụng bởi runtime Android.
 *
 * ---> Tức là trong android, kể cả k define appy AndroidLib thì lúc build mặc định nó vẫn dùng
 * Còn ở đây buộc phải define -> do đó tạm thời PluginDomain sẽ làm tương tự PluginData
 */
class SharedDomainLayerPlugin : Plugin<Project> {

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
            getByName("commonMain").apply {
                dependencies {

                    implementation(libs.findLibrary("kotlinx-coroutines-core").get())
                    implementation(libs.findLibrary("kotlinx-datetime").get())

                    implementation(libs.findLibrary("koin-core").get())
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
                    getByName("release").apply {
                        isMinifyEnabled = false
                    }
                    debug {
                        signingConfig = signingConfigs.getByName("debug")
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