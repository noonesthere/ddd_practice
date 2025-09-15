dependencies {

    // logging
    implementation(libs.slf4j.api)

    // test
    testImplementation(libs.testng)
    testImplementation(libs.commons.net)
}

tasks{
    withType<Test> {
        useTestNG()
    }
}