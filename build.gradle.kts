import org.gradle.accessors.dm.LibrariesForLibs

val libx = the<LibrariesForLibs>()

val parentProjectDir = projectDir

plugins {
    alias(libs.plugins.kotlin) apply false
    alias(libs.plugins.detektd)
    alias(libs.plugins.update.dependencies)
    alias(libs.plugins.owasp.dependencies)
    alias(libs.plugins.pitest) apply false
}
subprojects {
    configurations.all {
        resolutionStrategy {
            eachDependency {
                requested.version?.contains("snapshot", true)?.let {
                    if (it) {
                        throw GradleException("Snapshot found: ${requested.name} ${requested.version}")
                    }
                }
            }
        }
    }

    apply {
        plugin("java")
        plugin(libx.plugins.kotlin.get().pluginId)
        plugin(libx.plugins.detektd.get().pluginId)
        plugin("jacoco")
        plugin(libx.plugins.update.dependencies.get().pluginId)
        plugin(libx.plugins.owasp.dependencies.get().pluginId)
        plugin(libx.plugins.pitest.get().pluginId)
        plugin(libx.plugins.javaTestFixtures.get().pluginId)
    }

    repositories {
        mavenCentral()
        mavenLocal()
    }

    detekt {
        config = files("$parentProjectDir/tools/detekt/detekt-config.yml")
        buildUponDefaultConfig = true
        source = files("src/main/kotlin", "src/test/kotlin", "src/test/gatling")

        reports {
            html.enabled = true
        }

        dependencies {
            detektPlugins(libx.detekt.formatting)
        }
    }

    configure<info.solidsoft.gradle.pitest.PitestPluginExtension> {
        junit5PluginVersion.set("0.15")
        targetClasses.set(listOf("com.stringconcat.*"))
        threads.set(4)
        failWhenNoMutations.set(false)
        timestampedReports.set(false)
        outputFormats.set(listOf("HTML"))
        avoidCallsTo.set(setOf("kotlin.jvm.internal"))
    }

    tasks {

        val check = named<DefaultTask>("check")

        val jacocoTestReport = named<JacocoReport>("jacocoTestReport")
        val jacocoTestCoverageVerification = named<JacocoCoverageVerification>("jacocoTestCoverageVerification")
        val dependencyUpdate =
            named<com.github.benmanes.gradle.versions.updates.DependencyUpdatesTask>("dependencyUpdates")

        dependencyUpdate {
            revision = "release"
            outputFormatter = "txt"
            checkForGradleUpdate = true
            outputDir = "$buildDir/reports/dependencies"
            reportfileName = "updates"
        }

        dependencyUpdate.configure {

            fun isNonStable(version: String): Boolean {
                val stableKeyword = listOf("RELEASE", "FINAL", "GA").any { version.toUpperCase().contains(it) }
                val regex = "^[0-9,.v-]+(-r)?$".toRegex()
                val isStable = stableKeyword || regex.matches(version)
                return isStable.not()
            }

            rejectVersionIf {
                isNonStable(candidate.version) && !isNonStable(currentVersion)
            }
        }

        check {
            finalizedBy(jacocoTestReport)
            finalizedBy(dependencyUpdate)
        }

        jacocoTestReport {
            dependsOn(check)
            finalizedBy(jacocoTestCoverageVerification)
        }

        jacocoTestCoverageVerification {
            dependsOn(jacocoTestReport)

            violationRules {

                rule {
                    excludes = listOf("application", "telnet", "mock-server")
                    limit {
                        minimum = BigDecimal("0.9")
                    }
                }
            }
        }

        val failOnWarning = project.properties["allWarningsAsErrors"] != null && project
            .properties["allWarningsAsErrors"] == "true"

        withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
            kotlinOptions {
                jvmTarget = JavaVersion.VERSION_17.toString()
                allWarningsAsErrors = failOnWarning
                freeCompilerArgs = listOf("-Xjvm-default=all-compatibility")
            }
        }

        withType<JavaCompile> {
            options.compilerArgs.add("-Xlint:all")
            targetCompatibility = JavaVersion.VERSION_17.toString()
        }

        withType<Test> {
            useJUnitPlatform()

            testLogging {
                events(
                    org.gradle.api.tasks.testing.logging.TestLogEvent.PASSED,
                    org.gradle.api.tasks.testing.logging.TestLogEvent.FAILED,
                    org.gradle.api.tasks.testing.logging.TestLogEvent.SKIPPED
                )
                showStandardStreams = true
                exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
            }

            systemProperties["pact.rootDir"] = "${rootProject.buildDir}/pacts"
        }
    }
}