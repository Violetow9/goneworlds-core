plugins {
    id("io.papermc.paperweight.userdev")
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)

    api(project(":paper"))
    api(project(":daemon:common"))

    compileOnly(rootProject.libs.mythic.mobs)
    compileOnly(rootProject.libs.protocolib)
}

tasks.shadowJar {
    archiveFileName.set("core-daemon.jar")
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    mergeServiceFiles()
    relocate("com.google.protobuf", "com.goneworlds.lib.protobuf")
    relocate("com.rabbitmq", "com.goneworlds.lib.rabbitmq")
    relocate("com.github.benmanes.caffeine.cache", "com.goneworlds.lib.caffeine")
    relocate("fr.mrmicky.fastboard", "com.goneworlds.lib.fastboard")

    dependencies {
        exclude(dependency("com.comphenix.protocol:ProtocolLib"))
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