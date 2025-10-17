plugins {
    kotlin("multiplatform") version "2.2.20"
}

group = "org.github.ilmat192"
// TODO: How can we specify version when releasing?
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    jvm()
}

dependencies {
    commonTestImplementation(kotlin("test"))
}