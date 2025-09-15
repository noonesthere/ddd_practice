project.base.archivesName.set("kitchen-domain")

dependencies {
    // project
    implementation(project(":common:types"))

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

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(libs.arrow)
    testFixturesImplementation(libs.faker)
}