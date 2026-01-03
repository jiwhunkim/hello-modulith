plugins {
    id("buildlogic.kotlin-conventions")
    id("buildlogic.kotlin-logging-conventions")
    id("buildlogic.test-conventions")
}



dependencies {
    implementation(libs.bundles.jmolecules)
    testImplementation(libs.bundles.kotest)
}
