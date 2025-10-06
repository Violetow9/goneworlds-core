plugins {
    id("io.papermc.paperweight.userdev")
}

dependencies {
    paperweight.paperDevBundle(rootProject.libs.versions.paperspigot)
    
    implementation(project(":core-agora:hero"))
}