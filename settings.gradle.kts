rootProject.name = "Mealideal"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

includeBuild("plugins")

include(":composeApp")
include(":composeAppGateway")
include(":config")

include(":core:nativelib")
include(":core:data")
include(":core:domain")
include(":core:presentation")
include(":core:network")
include(":core:database")
include(":core:resources")
include(":core:appdesign")
include(":core:navigation")
include(":core:ads")

include(":feature:onboarding:presentation")
include(":feature:onboarding:domain")
include(":feature:onboarding:data")

include(":feature:main:home:presentation")
include(":feature:main:home:domain")
include(":feature:main:home:data")

include(":feature:main:metrics:domain")
include(":feature:main:metrics:data")
include(":feature:main:metrics:datasource")
include(":feature:main:metrics:presentation")

include(":feature:main:history:domain")
include(":feature:main:history:data")
include(":feature:main:history:presentation")

include(":feature:main:meal:domain")
include(":feature:main:meal:data")
include(":feature:main:meal:datasource")
include(":feature:main:meal:presentation")

include(":feature:main:nutrition:domain")
include(":feature:main:nutrition:data")
include(":feature:main:nutrition:presentation")

include(":feature:main:setting:presentation")
include(":feature:main:setting:domain")
include(":feature:main:setting:data")

include(":feature:auth:presentation")
include(":feature:auth:domain")
include(":feature:auth:data")
