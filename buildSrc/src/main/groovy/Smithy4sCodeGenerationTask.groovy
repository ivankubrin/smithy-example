import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.tasks.InputDirectory
import org.gradle.api.tasks.TaskAction
import os.Path
import smithy4s.codegen.Codegen$
import smithy4s.codegen.CodegenArgs

abstract class Smithy4sCodeGenerationTask extends DefaultTask {
    @InputDirectory
    abstract DirectoryProperty getInputDir()

    @InputDirectory
    abstract DirectoryProperty getOutputDir()

    @InputDirectory
    abstract DirectoryProperty getResourceOutputDir()

    @TaskAction
    def generate() {
        scala.collection.immutable.List<os.Path> specs =
                scala.collection.immutable.List$.MODULE$
                        .empty()
                        .prepended(new Path(inputDir.get().asFile.toPath()))

        Path output = new Path(outputDir.get().asFile.toPath())

        Path resourceOutput = new Path(resourceOutputDir.get().asFile.toPath())

        scala.collection.immutable.Set skip = scala.collection.immutable.Set$.MODULE$.empty()

        scala.Option<scala.collection.immutable.Set<String>> allowedNS = scala.Option$.MODULE$.empty()

        scala.Option<scala.collection.immutable.Set<String>> excludedNS = scala.Option$.MODULE$.empty()

        scala.collection.immutable.List<String> repositories = scala.collection.immutable.List$.MODULE$.empty()

        scala.collection.immutable.List<String> dependencies =
                scala.collection.immutable.List$.MODULE$
                        .empty()
                        .prepended("com.disneystreaming.alloy:alloy-core:0.3.31")

        scala.collection.immutable.List<String> transformers = scala.collection.immutable.List$.MODULE$.empty()

        scala.collection.immutable.List<os.Path> localJars = scala.collection.immutable.List$.MODULE$.empty()

        scala.Option<Path> smithyBuild = scala.Option$.MODULE$.empty()

        if (!resourceOutputDir.get().asFile.exists())
            resourceOutputDir.get().asFile.mkdirs()

        Codegen$.MODULE$.generateToDisk(
                new CodegenArgs(
                        specs,
                        output,
                        resourceOutput,
                        skip,
                        false,
                        allowedNS,
                        excludedNS,
                        repositories,
                        dependencies,
                        transformers,
                        localJars,
                        smithyBuild
                )
        )
        System.out.println("Генерация файлов успешно завершена.");
    }
}
