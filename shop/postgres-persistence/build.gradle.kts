project.base.archivesName.set("shop-postgres-persistence")

plugins {
    alias(libs.plugins.spring.kotlin)
}

dependencies {
    // project
    implementation(project(":common:types"))
    implementation(project(":common:events"))
    implementation(project(":shop:domain"))
    implementation(project(":shop:usecase"))

    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)
    implementation(libs.arrow)

    // database
    implementation(libs.spring.boot.starter.jdbc)
    implementation(libs.liquibase)
    implementation(libs.postgresql)

    // test
    testImplementation(libs.kotest.junit)
    testImplementation(libs.kotest.arrow)
    testImplementation(libs.junit.engine)
    testImplementation(libs.junit.params)
    testImplementation(libs.testcontainers.postgresql)

    // test
    testImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }

    testImplementation(testFixtures(project(":common:types")))
    testImplementation(testFixtures(project(":shop:domain")))

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":common:events")))
    testFixturesImplementation(testFixtures(project(":shop:domain")))
    testFixturesImplementation(libs.testcontainers.postgresql)
    testFixturesImplementation(libs.spring.boot.starter.jdbc)
    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.kotest.junit)
    testFixturesImplementation(libs.liquibase)
}