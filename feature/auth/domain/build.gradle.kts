plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.domain")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
        }
    }
}