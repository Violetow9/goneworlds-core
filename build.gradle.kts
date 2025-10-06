plugins {
    id("java")
    id("java-library")
    id("com.gradleup.shadow") version "8.3.5"
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.18" apply false
}


allprojects {
    apply(plugin = "java")
    apply(plugin = "java-library")
    apply(plugin = "com.gradleup.shadow")

    group = "com.goneworlds"
    version = "0.1.0"

    val authorizationToken = System.getenv("GONE_TOKEN")

    repositories {
        mavenCentral()
        maven(url = "https://repo.papermc.io/repository/maven-public/")
        maven(url = "https://mvn.lumine.io/repository/maven-public/")
        maven(url = "https://repo.dmulloy2.net/repository/public/")
        maven("https://git.goneworlds.dev/api/packages/zen/maven") {
            credentials(HttpHeaderCredentials::class) {
                name = "Authorization"
                value = "token $authorizationToken"
            }

            authentication {
                create("header", HttpHeaderAuthentication::class)
            }
        }
    }

    dependencies {
        api(rootProject.libs.jetbrains.annotations)
        api(rootProject.libs.guava)
        api(rootProject.libs.gson)
        api(rootProject.libs.caffeine)
        api(rootProject.libs.slf4j)
        api(rootProject.libs.guice)
        api(rootProject.libs.amqp.client)
        api(rootProject.libs.proto)

        compileOnly(rootProject.libs.lombok)

        annotationProcessor(rootProject.libs.lombok)

        runtimeOnly("io.grpc:grpc-netty-shaded:1.57.0")
        runtimeOnly(rootProject.libs.logback)

        testImplementation(rootProject.libs.junit.jupiter.api)

        testCompileOnly(rootProject.libs.lombok)

        testAnnotationProcessor(rootProject.libs.lombok)

        testRuntimeOnly(rootProject.libs.junit.jupiter.engine)
    }

    java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(21)
        }
    }

    tasks.test {
        useJUnitPlatform()
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }

    tasks.processResources {
        filteringCharset = "UTF-8"

        filesMatching("plugin.yml") {
            expand(
                "version" to project.version
            )
        }
    }
}