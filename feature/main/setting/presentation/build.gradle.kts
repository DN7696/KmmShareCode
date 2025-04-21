plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.setting.presentation"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.feature.main.setting.data)
            implementation(projects.feature.main.setting.domain)

            implementation(projects.core.domain)
            implementation(projects.core.data)
            implementation(projects.core.resources)
            implementation(projects.core.navigation)

            implementation(projects.core.appdesign)
            implementation(projects.core.presentation)

            implementation(projects.feature.main.metrics.presentation)
            implementation(projects.feature.main.metrics.domain)
        }
    }
}