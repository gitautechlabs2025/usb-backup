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
        // Add this fallback repository just in case Maven Central is down
        maven { url = uri("https://jitpack.io") } 
    }
}
rootProject.name = "usb-backup"
include(":app")