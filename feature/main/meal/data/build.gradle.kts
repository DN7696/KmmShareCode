plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.data")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
            implementation(projects.core.data)
            implementation(projects.core.database)
            implementation(projects.feature.main.meal.domain)
            implementation(projects.feature.main.nutrition.domain)
        }
    }
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.meal.data"
}

