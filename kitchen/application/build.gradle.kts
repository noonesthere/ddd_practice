project.base.archivesName.set("kitchen-application")
plugins {
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.spring.dependency.management)
    alias(libs.plugins.spring.kotlin)
}

dependencies {

    // project
    implementation(project(":common:types"))
    implementation(project(":common:events"))
    implementation(project(":common:rest"))

    implementation(project(":kitchen:domain"))
    implementation(project(":kitchen:usecase"))
    implementation(project(":kitchen:persistence"))
    implementation(project(":kitchen:rest"))

    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)

    // spring
    implementation(libs.spring.boot.starter.web)

    implementation(libs.spring.boot.starter.logging)
    implementation(libs.spring.boot.started.hateoas)
    implementation(libs.spring.boot.starter.amqp)

    // swagger
    implementation(libs.swagger)
    implementation(libs.swagger.ui)

    // jackson
    implementation(libs.jackson.kotlin)

    // arrow
    implementation(libs.arrow)

    // logging
    implementation(libs.slf4j.api)

    // REST
    implementation(libs.hal.explorer)

    // test
    testImplementation(libs.kotest.junit)
    testImplementation(libs.kotest.arrow)
    testImplementation(libs.junit.engine)
    testImplementation(libs.junit.params)
    testImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
    testImplementation(libs.arch.unit)
    testImplementation(libs.commons.net)
    testImplementation(libs.testcontainers.rabbit)
    testImplementation(libs.spring.rabbit.test)

    testImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(project(":common:events"))
    testFixturesImplementation(project(":kitchen:domain"))
    testFixturesImplementation(project(":kitchen:usecase"))

    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.kotest.junit)
    testFixturesImplementation(libs.commons.net)
    testFixturesImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
    testFixturesImplementation(libs.spring.boot.starter.web)
    testFixturesImplementation(libs.testcontainers.rabbit)
    testFixturesImplementation(libs.spring.rabbit.test)
    testFixturesImplementation(libs.spring.boot.starter.amqp)

}

tasks.build {
    dependsOn("bootJar")
}