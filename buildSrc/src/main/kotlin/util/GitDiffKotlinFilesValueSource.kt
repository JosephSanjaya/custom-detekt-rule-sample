package util

import org.gradle.api.provider.Property
import org.gradle.api.provider.ValueSource
import org.gradle.api.provider.ValueSourceParameters
import java.io.File

abstract class GitDiffKotlinFilesValueSource : ValueSource<List<String>, GitDiffKotlinFilesValueSource.Params> {
    interface Params : ValueSourceParameters {
        val repoRootPath: Property<String>
    }

    override fun obtain(): List<String> {
        val root = parameters.repoRootPath.get()
        val process = ProcessBuilder("sh", "-c", "git diff --name-only HEAD && git diff --cached --name-only")
            .directory(File(root))
            .start()
        val output = process.inputStream.bufferedReader().readText()
        process.waitFor()

        return output.lineSequence()
            .map { it.trim() }
            .filter { it.endsWith(".kt") || it.endsWith(".kts") }
            .map { "$root/$it" }
            .filter { File(it).exists() }
            .toList()
    }
}
