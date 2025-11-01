plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
}

// sourceSets {
//     main {
//         java.setSrcDirs(listOf("src/java"))
//         java.setExcludes(listOf("**/*Test.java"))
//
//         kotlin.setSrcDirs(listOf("src/kotlin"))
//         kotlin.setExcludes(listOf("**/*Test.kt"))
//     }
//
//     test {
//         java.setSrcDirs(listOf("src/java"))
//         kotlin.setSrcDirs(listOf("src/kotlin"))
//     }
// }

kotlin {
    jvmToolchain(24)
}
