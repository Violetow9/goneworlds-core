plugins {
    id("io.papermc.paperweight.userdev")
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)

    api(project(":core-common"))
    api(rootProject.libs.fastboard)

    implementation(rootProject.libs.mythic.mobs)
}