dependencies {
    api(project(":core-common"))
    api(rootProject.libs.fastboard)

    implementation(rootProject.libs.paperspigot.api)
    implementation(rootProject.libs.mythic.mobs)

    testImplementation(rootProject.libs.paperspigot.api)
}