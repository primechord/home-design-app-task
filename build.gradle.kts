plugins {
    kotlin("jvm") version "2.4.10"
    kotlin("plugin.serialization") version "2.4.10"
}

group = "com.github.primechord"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:6.1.3")
    testImplementation("com.codeborne:selenide:7.19.1")
    testRuntimeOnly("org.slf4j:slf4j-simple:2.0.20")

    testImplementation("com.squareup.retrofit2:retrofit:3.0.0")
    testImplementation("com.jakewharton.retrofit:retrofit2-kotlinx-serialization-converter:1.0.0")
    testImplementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")

    testRuntimeOnly("org.junit.platform:junit-platform-engine")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
    systemProperty("file.encoding", "UTF-8")
    systemProperty("selenide.headless", "false")

    systemProperty("PLANNER_API_KEY", project.findProperty("PLANNER_API_KEY"))
    systemProperty("PLANNER_EMAIL", project.findProperty("PLANNER_EMAIL"))
    systemProperty("PLANNER_PASSWORD", project.findProperty("PLANNER_PASSWORD"))
}
