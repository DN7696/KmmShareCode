plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.nutrition.presentation"
}

kotlin {
    sourceSets {
        commonMain.dependencies {

            implementation(projects.core.domain)
            implementation(projects.core.data)
            implementation(projects.core.resources)

            implementation(projects.core.appdesign)
            implementation(projects.core.presentation)

            implementation(projects.feature.main.nutrition.domain)
        }
    }
}