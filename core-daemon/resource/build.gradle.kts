plugins {
    id("io.papermc.paperweight.userdev")
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)

    implementation(project(":core-bukkit"))
    compileOnly(rootProject.libs.protocolib)
}