plugins {
    alias(libs.plugins.gatling)
}

dependencies {
    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)

    // test
    gatlingImplementation(project(":tests:common"))
    gatlingImplementation(libs.testcontainers.core)
    gatlingImplementation(libs.rest.assured)
    gatlingImplementation(libs.rest.assured.kotlin)
    gatlingImplementation(libs.faker)
}

gatling {

    val dockerComposeFileProperty = "dockerComposeFile"
    val envFileProperty = "envFile"
    val startDockerProperty = "startDocker"
    val usersPerSecPropery = "usersPerSec"
    val durationProperty = "duration"
    val menuSizeProperty = "menuSize"

    val dockerComposeFile = System.getProperty(dockerComposeFileProperty,
        "${project.rootProject.rootDir}/tools/docker/docker-compose.yml")
    systemProperties[dockerComposeFileProperty] = dockerComposeFile

    val envFile = System.getProperty(envFileProperty,
        "${project.rootProject.rootDir}/tools/docker/env/performance.env")
    systemProperties[envFileProperty] = envFile

    val startDocker = System.getProperty(startDockerProperty, "true")
    systemProperties[startDockerProperty] = startDocker

    val usersPerSec = System.getProperty(usersPerSecPropery, "10.0")
    systemProperties[usersPerSecPropery] = usersPerSec

    val duration = System.getProperty(durationProperty, "PT10S")
    systemProperties[durationProperty] = duration

    val menuSize = System.getProperty(menuSizeProperty, "20")
    systemProperties[menuSizeProperty] = menuSize
}