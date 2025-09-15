project.base.archivesName.set("shop-rest")

plugins {
    alias(libs.plugins.spring.kotlin)
}

dependencies {
    // project
    implementation(project(":common:types"))
    implementation(project(":common:rest"))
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

    // test
    testImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }

    testImplementation(libs.kotest.junit)
    testImplementation(libs.kotest.arrow)
    testImplementation(libs.junit.engine)
    testImplementation(libs.junit.params)

    testImplementation(testFixtures(project(":common:types")))
    testImplementation(testFixtures(project(":common:rest")))
    testImplementation(testFixtures(project(":shop:domain")))
    testImplementation(testFixtures(project(":shop:usecase")))

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":common:rest")))
    testFixturesImplementation(testFixtures(project(":shop:domain")))
    testFixturesImplementation(testFixtures(project(":shop:usecase")))
    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.kotest.junit)
}