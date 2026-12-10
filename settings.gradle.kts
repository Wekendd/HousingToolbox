pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10.1"
    id("dev.kikugie.loom-back-compat") version "0.4.3"
}

stonecutter {
    kotlinController = true

    create(rootProject) {
        version("26.1.x", "26.1")
        version("26.2.x", "26.2")
        version("26.3.x", "26.3")
        version("26.4.x", "26.4")
        vcsVersion = "26.3.x"
    }
}

rootProject.name = "HousingToolbox"