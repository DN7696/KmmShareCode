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
            api(projects.core.database)
            api(projects.config)
            api(projects.core.appfirebase)
            api(projects.core.resources)
        }
    }
}
