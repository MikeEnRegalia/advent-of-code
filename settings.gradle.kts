pluginManagement {
    val kotlinJvmVersion = providers.gradleProperty("kotlinJvmVersion").get()
    plugins {
        id("org.jetbrains.kotlin.jvm") version kotlinJvmVersion
    }
}

rootProject.name = "advent-of-code"

