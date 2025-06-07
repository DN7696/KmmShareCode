plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.navigation"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.presentation)
            implementation(projects.core.domain)
//            implementation(projects.core.data)
            implementation(projects.core.resources)
            implementation(projects.core.appdesign)

            implementation(libs.navigation.compose)
            implementation(libs.compose.material3)
        }
    }
}