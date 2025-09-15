project.base.archivesName.set("shop-payment")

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

    // test
    testImplementation(libs.kotest.junit)
    testImplementation(libs.kotest.arrow)
    testImplementation(libs.junit.engine)
    testImplementation(libs.junit.params)

    testImplementation(testFixtures(project(":common:types")))
    testImplementation(testFixtures(project(":shop:domain")))
}