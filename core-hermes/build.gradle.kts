repositories {
    maven(url = "https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    implementation(project(":core-common"))

    compileOnly(rootProject.libs.velocity.api)
    annotationProcessor(libs.velocity.api)
}

tasks.shadowJar {
    archiveFileName.set("core-hermes.jar")
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    mergeServiceFiles()
    relocate("com.google.protobuf", "com.goneworlds.lib.protobuf")
    relocate("io.grpc", "com.goneworlds.lib.grpc")
    relocate("com.rabbitmq", "com.goneworlds.lib.rabbitmq")
    relocate("com.github.benmanes.caffeine.cache", "com.goneworlds.lib.caffeine")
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