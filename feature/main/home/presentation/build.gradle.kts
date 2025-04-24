plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.presentation")
}

android {
    namespace = "com.datnguyen.a76.mealideal.feature.main.home.presentation"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            // Limitation: Hiện tại cái này chưa đưa vào plugin được
            // Dòng viết ở đây nó = depend + generate Res behind the scene
            // import mealideal.composeapp.generated.resources.Res
            // import mealideal.composeapp.generated.resources.compose_multiplatform
            // Trong plugin ta mới chỉ đảm bảo được phần dependences thôi
            // implementation(libs.findLibrary("compose-components-resources").get())
            // THIẾU PHẦN GENERATE CODE -> chưa làm đc
            implementation(compose.components.resources)
            implementation(projects.core.appdesign)
            implementation(projects.core.navigation)

            implementation(projects.core.domain)
            implementation(projects.core.data)
            implementation(projects.core.presentation)
            implementation(projects.core.resources)

            implementation(projects.feature.main.home.data)
            implementation(projects.feature.main.home.domain)

            implementation(projects.feature.main.meal.presentation)
            implementation(projects.feature.main.meal.domain)

            implementation(projects.feature.main.history.presentation)
            implementation(projects.feature.main.history.domain)

            implementation(projects.feature.main.nutrition.presentation)

        }
    }
}