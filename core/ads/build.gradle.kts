plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.ads"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.config)
        }

        androidMain.dependencies {
            implementation(libs.play.services.ads)
        }
    }
}
