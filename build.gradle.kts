plugins {
    kotlin("jvm") version "2.3.20-Beta2"
    id("com.gradleup.shadow") version "8.3.0"
    id("xyz.jpenilla.run-paper") version "2.3.1"
}

group = "io.github.baltikaa9"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") // Репозиторий Paper
}

dependencies {
    compileOnly("io.papermc.paper", "paper-api", "1.21.8-R0.1-SNAPSHOT") // Используем Paper API версии 1.21.8
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8") // Стандартная библиотека Kotlin
}

tasks {
    runServer {
        minecraftVersion("1.21.8")
    }
}

tasks.processResources {
    val props = mapOf("version" to version)
    inputs.properties(props)
    filesMatching("plugin.yml") {
        expand(props)
    }
}
