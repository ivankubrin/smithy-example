import org.gradle.api.file.DirectoryProperty
import org.gradle.api.tasks.InputDirectory

abstract class Smithy4sCodeGenerationExtension {
    @InputDirectory
    abstract DirectoryProperty getInputDir()

    @InputDirectory
    abstract DirectoryProperty getOutputDir()

    @InputDirectory
    abstract DirectoryProperty getResourceOutputDir()
}
