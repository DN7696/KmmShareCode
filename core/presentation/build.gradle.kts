plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.presentation"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
            implementation(projects.core.data)
            implementation(projects.core.appdesign)
            api(projects.core.ads)

            api(projects.core.resources)
            api(projects.config)
        }
    }
}