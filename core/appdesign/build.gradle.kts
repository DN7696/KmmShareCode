plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.appdesign"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.core.resources)
            implementation(projects.core.domain)
            implementation(libs.accompanist.systemuicontroller)
        }
    }
}