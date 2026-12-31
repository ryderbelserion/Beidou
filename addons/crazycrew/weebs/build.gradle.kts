plugins {
    `java-plugin`
}

project.group = "com.badbones69.weebs"
project.version = "1.0.0"

dependencies {
    //compileOnlyApi(project(":beidou-bot"))
}

tasks {
    shadowJar {
        destinationDirectory.set(rootDir.resolve("beidou").resolve("extensions"))
    }
}