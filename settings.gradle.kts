pluginManagement {
	repositories {
		maven { url = uri("https://repo.spring.io/snapshot") }
		gradlePluginPortal()
	}
	includeBuild("build-logic")
}

rootProject.name = "hello-modulith"

includeBuild("app")
includeBuild("data")
includeBuild("domain")
includeBuild("application")
