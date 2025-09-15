project.base.archivesName.set("kitchen-rest")

plugins {
    alias(libs.plugins.spring.kotlin)
}

dependencies {
    // project
    implementation(project(":common:types"))
    implementation(project(":common:rest"))
    implementation(project(":kitchen:domain"))
    implementation(project(":kitchen:usecase"))

    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlin.stdlib)
    implementation(libs.arrow)

    // spring
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.started.hateoas)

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
    testImplementation(testFixtures(project(":kitchen:domain")))
    testImplementation(testFixtures(project(":kitchen:usecase")))

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":common:rest")))
    testFixturesImplementation(testFixtures(project(":kitchen:domain")))
    testFixturesImplementation(testFixtures(project(":kitchen:usecase")))
    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.kotest.junit)
}