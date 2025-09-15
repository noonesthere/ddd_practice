plugins {
    alias(libs.plugins.allure)
}

allure {
    adapter {
        version.set(libs.versions.allureCli)
        allureJavaVersion.set(libs.versions.allureJava)

        frameworks {
            junit5 {
                enabled.set(false)
            }
        }
    }
}

configurations {
    all {
        exclude(group = "org.springframework.boot", module = "spring-boot-starter-logging")
    }
}

dependencies {

    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)
    implementation(libs.arrow)

    // test
    testImplementation(libs.kotest.junit)
    testImplementation(libs.kotest.arrow)
    testImplementation(libs.junit.engine)
    testImplementation(libs.junit.params)
    testImplementation(libs.testcontainers.core)
    testImplementation(project(":tests:common"))

    testImplementation(libs.kbdd)
    testImplementation(libs.rest.assured)
    testImplementation(libs.jackson.kotlin)
    testImplementation(libs.jackson.databind)
    testImplementation(libs.jfix.corounit.allure)
    testImplementation(libs.jfix.corounit.engine)
    testImplementation(libs.koin)
    testImplementation(libs.commons.net)
    testImplementation(testFixtures(project(":shop:application")))

    testFixturesImplementation(libs.faker)
    testFixturesImplementation(testFixtures(project(":shop:application")))
    testFixturesImplementation(libs.kbdd)
    testFixturesImplementation(libs.commons.net)
}

tasks.withType<Test> {
    val dockerComposeFileProperty = "dockerComposeFile"
    val envFileProperty = "envFile"
    val startDockerProperty = "startDocker"

    val dockerComposeFile = System.getProperty(dockerComposeFileProperty,
        "${project.rootProject.rootDir}/tools/docker/docker-compose.yml")
    systemProperty(dockerComposeFileProperty, dockerComposeFile)

    val envFile = System.getProperty(envFileProperty,
        "${project.rootProject.rootDir}/tools/docker/env/e2e.env")
    systemProperty(envFileProperty, envFile)

    val startDocker = System.getProperty(startDockerProperty, "true")
    systemProperty(startDockerProperty, startDocker)
}