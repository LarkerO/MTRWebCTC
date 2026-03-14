plugins {
    base
}

allprojects {
    group = "cn.bg7qvu.mtrwebctc"
    version = "0.1.0-SNAPSHOT"

    repositories {
        mavenCentral()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.minecraftforge.net/")
        maven("https://maven.architectury.dev/")
        maven("https://maven.shedaniel.me/")
        maven("https://jitpack.io")
    }
}

val targetProjects = listOf(
    ":fabric-1.16.5", ":forge-1.16.5",
    ":fabric-1.18.2", ":forge-1.18.2",
    ":fabric-1.20.1", ":forge-1.20.1"
)

tasks.register("buildAllTargets") {
    dependsOn(targetProjects.map { "$it:build" })
}
