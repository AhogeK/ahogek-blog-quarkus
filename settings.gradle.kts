pluginManagement {
    val quarkusPluginVersion: String = settings.providers.gradleProperty("quarkusPluginVersion").get()
    val quarkusPluginId: String = settings.providers.gradleProperty("quarkusPluginId").get()
    repositories {
        mavenCentral()
        gradlePluginPortal()
        mavenLocal()
    }
    plugins {
        id(quarkusPluginId) version quarkusPluginVersion
    }
}
rootProject.name="ahogek-blog-quarkus"
