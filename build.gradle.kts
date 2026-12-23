plugins {
    kotlin("jvm") version "2.5.0"
    kotlin("plugin.allopen") version "2.5.0"

    // The following line allows to load io.gatling.gradle plugin and directly apply it
    id("io.gatling.gradle") version "3.17.0"
    id("org.owasp.dependencycheck") version "13.1.0"
}

dependencyCheck {
    formats = listOf("HTML", "SARIF")
    outputDirectory.set(layout.buildDirectory.dir("reports"))
    providers.gradleProperty("datafeed.url").orNull?.let {
        nvd.datafeedUrl = it
    }
}

gatling {
    enterprise.closureOf<Any> {
        // Enterprise Cloud (https://cloud.gatling.io/) configuration reference: https://docs.gatling.io/reference/integrations/build-tools/gradle-plugin/
    }
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

repositories {
    mavenCentral()
}

dependencies {
    gatling("org.postgresql:postgresql:42.7.15")

    gatling(platform("org.http4k:http4k-bom:6.61.0.0"))
    gatling("org.http4k:http4k-core")
    gatling("org.http4k:http4k-server-undertow")
    gatling("org.http4k:http4k-client-apache")
}