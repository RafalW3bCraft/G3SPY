pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://artifact.bytedance.com/repository/Volcengine") {
            content { includeGroupByRegex("com\\.pico(\\..*)?") }
        }
    }
}
rootProject.name = "G3FamilyPlan"
include(":app")
