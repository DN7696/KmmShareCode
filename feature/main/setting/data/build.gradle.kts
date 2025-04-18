plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.data")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.network)
            implementation(projects.core.domain)
            implementation(projects.core.data)

            implementation(projects.feature.main.setting.domain)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.setting.data"
}

