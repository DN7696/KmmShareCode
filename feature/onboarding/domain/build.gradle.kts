plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.domain")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.core.domain)
            api(projects.feature.main.metrics.domain)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.onboarding.domain"
}