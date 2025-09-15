project.base.archivesName.set("kitchen-usecase")

dependencies {
    // project
    implementation(project(":kitchen:domain"))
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
    testImplementation(testFixtures(project(":kitchen:domain")))

    testFixturesImplementation(testFixtures(project(":common:types")))
    testFixturesImplementation(testFixtures(project(":kitchen:domain")))
    testFixturesImplementation(libs.arrow)
}