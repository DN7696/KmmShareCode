plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.data")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.network)
            implementation(projects.core.domain)
            implementation(projects.core.data)

            implementation(projects.feature.main.home.domain)
            implementation(projects.feature.main.metrics.domain)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.home.data"
}

