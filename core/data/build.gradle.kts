plugins {
    id("com.datnguyen.a76.mealideal.plugins.shared.data")
    alias(libs.plugins.sqldelight)
}

android {
    namespace = "com.datnguyen.a76.mealideal.core.data"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
            api(projects.config)
            api(projects.core.appfirebase)
        }
    }
}

sqldelight {
    databases {
        create("AppDatabase") {
            // CAN NOT == namespace of this module
            packageName.set("com.datnguyen.a76.db")
            verifyMigrations.set(true)
            version = 2
            schemaOutputDirectory.set(file("src/commonMain/sqldelight/databases"))
            migrationOutputDirectory.set(file("src/commonMain/sqldelight/migrations"))
        }
    }
}
