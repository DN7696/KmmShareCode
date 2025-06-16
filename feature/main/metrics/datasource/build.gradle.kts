plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.datasource")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.network)
            implementation(projects.core.domain)
            implementation(projects.core.data)

            implementation(projects.feature.main.metrics.domain)
            implementation(projects.feature.main.metrics.data)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.metrics.datasource"
}

