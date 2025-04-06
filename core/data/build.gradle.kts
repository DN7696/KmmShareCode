plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.data")
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.data"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
        }
        androidMain.dependencies {
            implementation(libs.androidx.security.crypto)
        }
    }
}
