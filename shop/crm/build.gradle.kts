project.base.archivesName.set("shop-crm")

plugins {
    alias(libs.plugins.spring.kotlin)
}

dependencies {
    // project
    implementation(project(":common:types"))
    implementation(project(":shop:domain"))
    implementation(project(":shop:usecase"))

    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)
    implementation(libs.arrow)

    // spring
    implementation(libs.spring.boot.starter.web)

    // swagger
    implementation(libs.swagger)

    // jackson
    implementation(libs.jackson.kotlin)

    //
    implementation(libs.resilience4j.circuitbreaker)
    implementation(libs.resilience4j.bulkhead)

    testImplementation(libs.kotest.junit)
    testImplementation(libs.kotest.arrow)
    testImplementation(libs.junit.engine)
    testImplementation(libs.junit.params)
    testImplementation(libs.pact.consumer)
    testImplementation(libs.wiremock)

    testImplementation(testFixtures(project(":common:types")))
    testImplementation(testFixtures(project(":shop:domain")))
    testImplementation(testFixtures(project(":shop:usecase")))

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":shop:domain")))
    testFixturesImplementation(testFixtures(project(":shop:usecase")))
    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.kotest.junit)
    testFixturesImplementation(libs.wiremock)
    testFixturesImplementation(libs.pact.consumer)
}