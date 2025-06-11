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

        androidMain.dependencies {
            // Nav compose ver 3 for android native test
            // Integrate to KMM when supported
            // Now kmm only supports ver 2
            implementation(libs.androidx.navigation3.runtime)
            implementation(libs.androidx.navigation3.ui)

            // Require target min 36
            implementation(libs.androidx.lifecycle.viewmodel.navigation3)
//            implementation(libs.androidx.material3.adaptive.navigation3)
//            implementation(libs.androidx.adaptive)
            implementation(libs.kotlinx.serialization.core)
        }
    }
}