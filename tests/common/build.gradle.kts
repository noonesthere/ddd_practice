project.base.archivesName.set("test-common")

dependencies {
    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)
    implementation(libs.testcontainers.core)
}