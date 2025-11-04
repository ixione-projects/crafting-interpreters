plugins {
    kotlin("jvm") version "2.2.0"
    application
}

group = "dev.ixione"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
}

sourceSets {
    main {
        java.setSrcDirs(listOf("src/java"))
        java.setExcludes(listOf("**/*Test.java"))

        kotlin.setSrcDirs(listOf("src/kotlin"))
        kotlin.setExcludes(listOf("**/*Test.kt"))
    }

    test {
        java.setSrcDirs(listOf("src/java"))
        kotlin.setSrcDirs(listOf("src/kotlin"))
    }
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()

    failOnNoDiscoveredTests = false
}

tasks.run {
    standardInput = System.`in`
}

kotlin {
    jvmToolchain(24)
}

application {
    mainClass = "dev.ixione.MainKt"
}
