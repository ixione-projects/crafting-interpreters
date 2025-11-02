import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.api.tasks.testing.logging.TestLogEvent

plugins {
    id("java-application-convention")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events = setOf(TestLogEvent.FAILED)
        exceptionFormat = TestExceptionFormat.FULL
    }
}

tasks.jar {
    manifest {
        attributes(
            "Implementation-Title" to "jlox",
            "Implementation-Version" to project.version,
            "Main-Class" to "dev.ixione.Main"
        )
    }
}

tasks.run {
    standardInput = System.`in`
}

application {
    mainClass = "dev.ixione.Main"
}
