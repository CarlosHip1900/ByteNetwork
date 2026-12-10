plugins {
    id("java")
    id("com.gradleup.shadow") version "9.3.1"
}

group = "com.carloship.craft.rpg"
version = "1.0-SNAPSHOT"

dependencies {
    implementation(project(":sdk"))
}


tasks.assemble {
    dependsOn(tasks.shadowJar)
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

tasks {
    jar {
        manifest {
            attributes["Main-Class"] = "com.carloship.craft.rpg.Main"
        }
    }
}

tasks.shadowJar {
    archiveClassifier.set("")
    archiveVersion.set("")
    archiveBaseName.set("server")

    destinationDirectory.set(file("C:/DevServers/ByteNetwork/rpg/"));

    from("spawn") {
        into("spawn")
    }
}


