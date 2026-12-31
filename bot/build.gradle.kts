plugins {
    `java-plugin`

    application
}

rootProject.group = "com.ryderbelserion.beidou"
rootProject.description = "a discord bot"
rootProject.version = "1.5.0"

dependencies {
    implementation("ch.qos.logback:logback-classic:1.5.6")
    implementation(libs.bundles.database)
    implementation(libs.bundles.discord) {
        exclude(module = "opus-java")
        exclude(module = "tink")
    }

    api(libs.fusion.files)
    api(libs.tinker)
}

application {
    mainClass.set("Main")
}

tasks {
    processResources {
        inputs.properties(
            "version" to rootProject.version,
        )

        with(copySpec {
            include("*version.txt")
            from("src/main/resources") {
                expand(inputs.properties)
            }
        })
    }

    shadowJar {
        manifest {
            attributes(
                "Main-Class" to "Main",
                "Enable-Native-Access" to "ALL-UNNAMED",
                "Implementation-Version" to project.version
            )
        }

        archiveBaseName.set("${rootProject.name}-${rootProject.version}")
        archiveClassifier.set("")

        destinationDirectory.set(rootProject.layout.buildDirectory.dir("libs"))
    }
}