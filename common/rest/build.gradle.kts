project.base.archivesName.set("common-rest")

plugins {
    alias(libs.plugins.spring.kotlin)
}

dependencies {
    // kotlin
    implementation(libs.kotlin.jdk8)
    implementation(libs.arrow)

    // spring
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.started.hateoas)

    // jackson
    implementation(libs.jackson.kotlin)

    // tests

    testImplementation(libs.kotest.junit)
    testImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
    testImplementation(libs.spring.boot.starter.web)
    testImplementation(libs.spring.boot.started.hateoas)

    testFixturesImplementation(libs.spring.boot.starter.test) {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
    testFixturesImplementation(libs.spring.boot.starter.web)
    testFixturesImplementation(libs.arrow)
}
