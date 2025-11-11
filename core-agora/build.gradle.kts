plugins {
    id("io.papermc.paperweight.userdev")
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)
    api(project(":core-bukkit"))
}

tasks.shadowJar {
    archiveFileName.set("core-agora.jar")
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    mergeServiceFiles()
    relocate("com.google.protobuf", "com.goneworlds.lib.protobuf")

    dependencies {
        exclude(dependency("com.comphenix.protocol:ProtocolLib"))
        exclude(dependency("io.lumine:Mythic-Dist"))
    }

    manifest {
        attributes["paperweight-mappings-namespace"] = "mojang"
    }
}

tasks.register("shadowJarDev") {
    group = "build"
    description = "Builds a shadow jar and copies it to the dev server"
    dependsOn("shadowJar")
    doLast {
        copy {
            from(tasks.shadowJar.get().archiveFile)
            into(file("data/plugins"))
        }
    }
}

