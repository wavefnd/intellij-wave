import org.jetbrains.intellij.platform.gradle.TestFrameworkType

plugins {
    id("java")
    alias(libs.plugins.kotlin)
    alias(libs.plugins.intelliJPlatform)
}

group = providers.gradleProperty("pluginGroup").get()
version = providers.gradleProperty("pluginVersion").get()

kotlin {
    jvmToolchain(21)
}

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    testImplementation(libs.junit)
    testImplementation(libs.opentest4j)

    intellijPlatform {
        intellijIdea(providers.gradleProperty("platformVersion"))

        bundledPlugins(
            providers.gradleProperty("platformBundledPlugins").map { raw ->
                raw.split(',').map(String::trim).filter(String::isNotEmpty)
            }
        )
        bundledModules(
            providers.gradleProperty("platformBundledModules").map { raw ->
                raw.split(',').map(String::trim).filter(String::isNotEmpty)
            }
        )
        plugins(
            providers.gradleProperty("platformPlugins").map { raw ->
                raw.split(',').map(String::trim).filter(String::isNotEmpty)
            }
        )

        testFramework(TestFrameworkType.Platform)
    }
}

intellijPlatform {
    // The plugin exposes no Settings configurable. Avoid starting a full IDE
    // just to generate an empty searchable-options index during CI packaging.
    buildSearchableOptions = false

    pluginConfiguration {
        name = providers.gradleProperty("pluginName")
        version = providers.gradleProperty("pluginVersion")
        description = providers.fileContents(layout.projectDirectory.file("README.md")).asText.map { readme ->
            val start = "<!-- Plugin description -->"
            val end = "<!-- Plugin description end -->"
            val lines = readme.lines()

            if (!lines.contains(start) || !lines.contains(end)) {
                throw GradleException("Plugin description section not found in README.md")
            }

            lines.subList(lines.indexOf(start) + 1, lines.indexOf(end)).joinToString("\n")
        }
        ideaVersion {
            sinceBuild = providers.gradleProperty("pluginSinceBuild")
        }
    }

    publishing {
        token = providers.environmentVariable("PUBLISH_TOKEN")
    }
}

tasks {
    wrapper {
        gradleVersion = providers.gradleProperty("gradleVersion").get()
    }
}
