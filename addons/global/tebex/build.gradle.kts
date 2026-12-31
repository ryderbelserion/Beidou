plugins {
    `java-plugin`
}

project.group = "com.ryderbelserion.tebex"
project.version = "1.0.0"

dependencies {
    compileOnlyApi(project(":beidou-bot"))

    implementation("io.tebex:tbx:1.0.1")
}

tasks {
    shadowJar {
        destinationDirectory.set(rootDir.resolve("beidou").resolve("extensions"))
    }
}