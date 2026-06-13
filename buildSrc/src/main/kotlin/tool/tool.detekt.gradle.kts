plugins { id("io.gitlab.arturbosch.detekt") }

val libs = versionCatalogs.find("libs")

dependencies {
    detektPlugins(libs.flatMap { it.findLibrary("detekt-formatting") }.get())
    detektPlugins(project(":custom-rules"))
}

detekt {
    version = libs.flatMap { it.findVersion("detekt") }.map { it.requiredVersion }.get()

    config.setFrom(files(rootProject.file("config/quality/detekt/detekt-config.yml")))
    source.setFrom(files(project.layout.projectDirectory.dir("src")))

    parallel = true
    buildUponDefaultConfig = true
    allRules = false
    autoCorrect = false
}

tasks.withType<io.gitlab.arturbosch.detekt.Detekt>().configureEach {
    reports {
        xml.required.set(true)
        html.required.set(false)
        sarif.required.set(false)
        txt.required.set(false)
        md.required.set(false)
    }
}
