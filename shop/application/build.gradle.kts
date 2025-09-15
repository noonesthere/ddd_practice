project.base.archivesName.set("shop-application")

plugins {
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.spring.dependency.management)
    alias(libs.plugins.spring.kotlin)
}

dependencies {

    // project
    implementation(project(":common:types"))
    implementation(project(":common:telnet"))
    implementation(project(":common:events"))
    implementation(project(":common:rest"))

    implementation(project(":shop:domain"))
    implementation(project(":shop:usecase"))
    implementation(project(":shop:in-memory-persistence"))
    implementation(project(":shop:postgres-persistence"))
    implementation(project(":shop:telnet"))
    implementation(project(":shop:payment"))
    implementation(project(":shop:crm"))
    implementation(project(":shop:rest"))

    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)

    // spring
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.starter.thymeleaf)
    implementation(libs.spring.boot.starter.logging)
    implementation(libs.spring.boot.starter.jdbc)
    implementation(libs.spring.boot.starter.amqp)

    // swagger
    implementation(libs.swagger)
    implementation(libs.swagger.ui)

    // jackson
    implementation(libs.jackson.kotlin)

    // arrow
    implementation(libs.arrow)

    // table
    implementation(libs.ascii.table)

    // logging
    implementation(libs.slf4j.api)

    // database
    implementation(libs.postgresql)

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
    testImplementation(testFixtures(project(":shop:domain")))
    testImplementation(testFixtures(project(":shop:usecase")))

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":shop:domain")))
    testFixturesImplementation(testFixtures(project(":shop:usecase")))
    testFixturesImplementation(testFixtures(project(":shop:payment")))
    testFixturesImplementation(project(":shop:in-memory-persistence"))
    testFixturesImplementation(project(":shop:postgres-persistence"))
    testFixturesImplementation(project(":common:events"))
    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.kotest.junit)
    testFixturesImplementation(libs.commons.net)
    testFixturesImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
    testFixturesImplementation(libs.spring.boot.starter.web)
    testFixturesImplementation(libs.spring.boot.starter.amqp)

}

tasks.build {
    dependsOn("bootJar")
}