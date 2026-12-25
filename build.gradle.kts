import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    groovy
    `kotlin-dsl`
    id("com.vanniktech.maven.publish") version "0.37.0" apply false
}

group = "io.github.toapuro.modmetagradle"
version = "1.0.0"
description = "Gradle plugin that generates mods.toml for Minecraft Forge and NeoForge mods"

println("Version: $version")

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    testImplementation(kotlin("test"))

    implementation("com.electronwill.night-config:toml:3.6.0")
}

tasks.test {
    useJUnitPlatform()
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
        freeCompilerArgs.add("-Xjdk-release=17")
    }
}

// Common classes are bundled into each platform jar
tasks.jar {
    enabled = false
}
