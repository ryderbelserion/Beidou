plugins {
    alias(libs.plugins.shadow)

    `java-library`

    application
}

rootProject.group = "com.ryderbelserion.beidou"
rootProject.description = "a discord bot"
rootProject.version = "1.4.2"

repositories {
    mavenCentral()

    maven("https://repo.crazycrew.us/releases/")
}

dependencies {
    implementation(libs.bundles.tinylog)
    implementation(libs.bundles.discord)
    implementation(libs.bundles.fusion)
    implementation(libs.postgres)
    //implementation(libs.sqlite) only needed for people who want to run sqlite
    implementation(libs.hikari)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

application {
    mainClass.set("com.ryderbelserion.discord.Main")
}

tasks {
    compileJava {
        options.encoding = Charsets.UTF_8.name()
        options.release.set(25)
    }

    processResources {
        filteringCharset = Charsets.UTF_8.name()

        duplicatesStrategy = DuplicatesStrategy.INCLUDE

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
        duplicatesStrategy = DuplicatesStrategy.INCLUDE

        manifest {
            attributes(
                "Main-Class" to "com.ryderbelserion.discord.Main",
                "Enable-Native-Access" to "ALL-UNNAMED",
                "Implementation-Version" to project.version
            )
        }

        archiveBaseName.set("${rootProject.name}-${rootProject.version}")
        archiveClassifier.set("")

        destinationDirectory.set(rootProject.layout.buildDirectory.dir("libs"))
    }
}