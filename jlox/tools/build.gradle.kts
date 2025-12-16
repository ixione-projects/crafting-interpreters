plugins {
    id("java-application-convention")
}

tasks.test {
    enabled = false
}

application {
    mainClass = "dev.ixione.Main"
}
