plugins {
    java
    application
}

fun JavaPluginExtension.jvmToolchain(version: Int) {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(version))
    }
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
    }

    test {
        java.setSrcDirs(listOf("src/java"))
    }

}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.run {
    standardInput = System.`in`
}

java {
    jvmToolchain(24)
}

application {
    mainClass = "dev.ixione.tool.GenerateAst"
}
