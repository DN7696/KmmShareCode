plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.datasource")
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.network"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
        }
    }
}