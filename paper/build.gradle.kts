plugins {
    id("io.papermc.paperweight.userdev")
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)

    api(project(":common"))
    api(rootProject.libs.fastboard)
}