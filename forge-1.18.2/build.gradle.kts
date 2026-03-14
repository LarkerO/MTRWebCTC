plugins {
    `java-library`
}

dependencies {
    implementation(project(":common"))
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
    withSourcesJar()
}
