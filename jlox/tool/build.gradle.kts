plugins {
    id("java-application-convention")
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass = "dev.ixione.Main"
}
