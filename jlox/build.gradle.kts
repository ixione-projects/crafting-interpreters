plugins {
    java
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

application {
    mainClass = "dev.ixione.Main"
}
