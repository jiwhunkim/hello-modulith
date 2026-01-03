import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    id("buildlogic.spring-boot-conventions")
    id("buildlogic.spring-modulith-conventions")
}

val bootJar: BootJar by tasks
bootJar.enabled = false

dependencies {
    implementation(libs.bundles.jmolecules)
    testImplementation(libs.bundles.kotest)

    implementation("com.helloworld:domain")
}
