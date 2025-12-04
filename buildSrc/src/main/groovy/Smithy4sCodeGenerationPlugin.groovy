import org.gradle.api.Plugin
import org.gradle.api.Project

class Smithy4sCodeGenerationPlugin implements Plugin<Project> {
    @Override
    void apply(Project project) {
        Smithy4sCodeGenerationExtension extension =
                project.getExtensions().create("smithy4s", Smithy4sCodeGenerationExtension)

        project.getTasks().register('createSmithy4sDirs', task -> {
            task.doLast {
                if (!extension.resourceOutputDir.get().asFile.exists())
                    extension.resourceOutputDir.get().asFile.mkdir()

                if (!extension.outputDir.get().asFile.exists())
                    extension.outputDir.get().asFile.mkdir()
            }
        })

        project.getTasks().register('smithy4sGenerate', Smithy4sCodeGenerationTask, task -> {
            task.inputDir.convention(extension.inputDir)
            task.outputDir.convention(extension.outputDir)
            task.resourceOutputDir.convention(extension.resourceOutputDir)
            task.dependsOn('createSmithy4sDirs')
        })
    }
}
