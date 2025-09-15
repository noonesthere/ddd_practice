plugins {
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.spring.dependency.management)
    alias(libs.plugins.spring.kotlin)
}

dependencies {

    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)

    // spring
    implementation(libs.spring.boot.starter.web)

    // jackson
    implementation(libs.jackson.kotlin)

    // logging
    implementation(libs.slf4j.api)

    // test
    testImplementation(libs.kotest.junit)
    testImplementation(libs.junit.engine)
    testImplementation(libs.junit.params)
    testImplementation(libs.pact.provider)
    testImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
}

tasks.build {
    dependsOn("bootJar")
}

tasks.register<Copy>("copyPacts") {
    val srcDir = "${rootProject.buildDir}/pacts"
    val destDir = "${project.buildDir}/pacts"
    from(layout.buildDirectory.dir(srcDir))
    include("*.json")
    into(layout.buildDirectory.dir(destDir))
}

tasks.getByName("test") {
    dependsOn("copyPacts")
}