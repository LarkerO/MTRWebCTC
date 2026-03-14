plugins {
    id("dev.architectury.loom") version "1.6.422" apply false
    id("base")
}

data class McTarget(
    val minecraftVersion: String,
    val forgeVersion: String,
    val fabricLoaderVersion: String,
    val fabricApiVersion: String,
    val javaVersion: Int
)

enum class LoaderType { FABRIC, FORGE }

data class LoaderProject(
    val name: String,
    val loader: LoaderType,
    val target: McTarget
)

val supportedTargets = mapOf(
    "1.16.5" to McTarget("1.16.5", "1.16.5-36.2.39", "0.14.23", "0.42.0+1.16", 8),
    "1.18.2" to McTarget("1.18.2", "1.18.2-40.2.21", "0.14.23", "0.76.0+1.18.2", 17),
    "1.20.1" to McTarget("1.20.1", "1.20.1-47.1.3", "0.15.10", "0.92.1+1.20.1", 17)
)

val loaderProjects = listOf(
    LoaderProject("fabric-1.16.5", LoaderType.FABRIC, supportedTargets.getValue("1.16.5")),
    LoaderProject("forge-1.16.5", LoaderType.FORGE, supportedTargets.getValue("1.16.5")),
    LoaderProject("fabric-1.18.2", LoaderType.FABRIC, supportedTargets.getValue("1.18.2")),
    LoaderProject("forge-1.18.2", LoaderType.FORGE, supportedTargets.getValue("1.18.2")),
    LoaderProject("fabric-1.20.1", LoaderType.FABRIC, supportedTargets.getValue("1.20.1")),
    LoaderProject("forge-1.20.1", LoaderType.FORGE, supportedTargets.getValue("1.20.1"))
)

allprojects {
    group = property("mavenGroup") as String
    version = property("modVersion") as String

    repositories {
        mavenLocal()
        maven("https://maven.architectury.dev/")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.minecraftforge.net/")
        mavenCentral()
    }
}

subprojects {
    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }
}

val targetBuildTasks = supportedTargets.mapValues { (version, _) ->
    tasks.register("buildTarget_${version.replace('.', '_')}") {
        group = "build"
        description = "Build Forge and Fabric variants for Minecraft $version"
        dependsOn(loaderProjects.filter { it.target.minecraftVersion == version }.map { ":${it.name}:build" })
    }
}

tasks.register("buildAllTargets") {
    group = "build"
    description = "Build every supported Minecraft/loader combination"
    dependsOn(targetBuildTasks.values)
}
