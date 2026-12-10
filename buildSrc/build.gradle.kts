plugins {
    `kotlin-dsl`
    kotlin("jvm") version "2.5.0"
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

dependencies {
    implementation(kotlin("gradle-plugin"))
    implementation("org.jlleitschuh.gradle:ktlint-gradle:15.0.1")
}
