@file:Suppress("UnstableApiUsage")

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
    }
}

rootProject.name = "TBMKit"

include(":app")
include(":tbmkit")
include(":tbmkit-core")
include(":tbmkit-controls")
include(":tbmkit-inputs")
include(":tbmkit-navigation")
include(":tbmkit-containers")
include(":tbmkit-presentation")
include(":tbmkit-indicators")
include(":tbmkit-graphics")
include(":tbmkit-effects")
include(":tbmkit-animations")
include(":tbmkit-icons")
include(":tbmkit-testing")
