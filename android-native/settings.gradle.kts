pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "CaelumNative"

// Keep command-line overrides from allowing a shared server build to fan out
// across every available CPU core.
gradle.startParameter.maxWorkerCount = minOf(gradle.startParameter.maxWorkerCount, 2)

include(":app")
include(":benchmark")
include(":baselineprofile")
