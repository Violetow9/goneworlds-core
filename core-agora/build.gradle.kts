plugins {
    id("io.papermc.paperweight.userdev")
}

allprojects {
    dependencies {
        api(project(":core-bukkit"))
    }
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)

    implementation(project(":core-agora:common"))
    implementation(project(":core-agora:chat"))
    implementation(project(":core-agora:lobby-selector"))
    implementation(project(":core-agora:hero"))
    implementation(project(":core-agora:hero-selection"))
    implementation(project(":core-agora:queue"))
}

tasks.shadowJar {
    archiveFileName.set("core-agora.jar")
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
    group = "shadow"
    description = "Builds a shadow jar and copies it to the dev server"
    dependsOn("shadowJar")
    doLast {
        copy {
            from(tasks.shadowJar.get().archiveFile)
            into(file("data/plugins"))
        }
    }
}

