plugins {
    `kotlin-dsl`
    id("java-gradle-plugin")
}
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.0.21")
    implementation("com.android.tools.build:gradle:8.9.1")
    implementation(gradleApi())
}
repositories {
    gradlePluginPortal()
    google()
    mavenCentral()
}
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }
}
gradlePlugin {
    plugins {
        create("appPlugin") {
            id = "com.datnguyen.a76.mealideal.plugins.application"
            implementationClass = "com.datnguyen.a76.mealideal.plugins.AppLayerPlugin"
        }
        create("sharedPresentationPlugin") {
            id = "com.datnguyen.a76.mealideal.plugins.shared.presentation"
            implementationClass = "com.datnguyen.a76.mealideal.plugins.SharedPresentationLayerPlugin"
        }
        create("sharedDataPlugin") {
            id = "com.datnguyen.a76.mealideal.plugins.shared.data"
            implementationClass = "com.datnguyen.a76.mealideal.plugins.SharedDataLayerPlugin"
        }
        create("sharedDataSourcePlugin") {
            id = "com.datnguyen.a76.mealideal.plugins.shared.datasource"
            implementationClass = "com.datnguyen.a76.mealideal.plugins.SharedDataSourcePlugin"
        }
        create("sharedDomainPlugin") {
            id = "com.datnguyen.a76.mealideal.plugins.shared.domain"
            implementationClass = "com.datnguyen.a76.mealideal.plugins.SharedDomainLayerPlugin"
        }
//        create("demandModulePlugin") {
//            id = "com.datnguyen.a76.mealideal.plugins.demand.module"
//            implementationClass = "com.datnguyen.a76.mealideal.plugins.DemandModulePlugin"
//        }
    }
}
