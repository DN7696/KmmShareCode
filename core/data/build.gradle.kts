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
            api(projects.composeAppGateway)

            api(projects.core.database)
            api(projects.config)
            api(projects.core.resources)
            api(projects.core.network)

            api(libs.compass.core)
            api(libs.compass.geocoder)
            api(libs.compass.geocoder.mobile)
            api(libs.compass.geolocation)
            api(libs.compass.geolocation.mobile)
        }
    }
}
