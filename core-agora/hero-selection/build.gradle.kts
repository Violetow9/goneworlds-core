plugins {
    id("io.papermc.paperweight.userdev")
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)

    implementation(project(":core-agora:common"))
    implementation(project(":core-agora:hero"))
    implementation(project(":core-agora:queue"))
}