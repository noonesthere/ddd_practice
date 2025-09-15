project.base.archivesName.set("shop-usecase")

dependencies {
    // project
    implementation(project(":shop:domain"))
    implementation(project(":common:types"))
    implementation(project(":common:events"))

    // logging
    implementation(libs.slf4j.api)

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

    testImplementation(testFixtures(project(":common:types")))
    testImplementation(testFixtures(project(":shop:domain")))

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":shop:domain")))
    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.kotest.junit)
}