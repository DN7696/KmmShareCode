plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.domain")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.core.domain)
            implementation(projects.feature.main.meal.domain)
            implementation(projects.feature.main.history.domain)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.home.domain"
}