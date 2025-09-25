dependencies {
    api(project(":core-common"))
    api(project(":core-bukkit-api"))
    api(rootProject.libs.fastboard)
    api(rootProject.libs.adventure.platform.bukkit)

    implementation(rootProject.libs.paperspigot.api)
    implementation(rootProject.libs.mythic.mobs)

    testImplementation(rootProject.libs.paperspigot.api)
}