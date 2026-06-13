plugins { id("io.gitlab.arturbosch.detekt") }

val libs = versionCatalogs.find("libs")

dependencies {
    detektPlugins(libs.flatMap { it.findLibrary("detekt-formatting") }.get())
}

val repoRootPath = rootProject.projectDir.absolutePath

val changedKotlinFiles = providers.of(util.GitDiffKotlinFilesValueSource::class) {
    parameters.repoRootPath.set(repoRootPath)
}

tasks.register<io.gitlab.arturbosch.detekt.Detekt>("detektAutoFormatDiff") {
    group = "verification"
    description = "Run detekt autoCorrect on files changed in the current git diff."

    autoCorrect = true
    config.setFrom(rootProject.layout.projectDirectory.file("config/quality/detekt/detekt-config.yml"))
    buildUponDefaultConfig = true
    parallel = true

    source(changedKotlinFiles)
}
