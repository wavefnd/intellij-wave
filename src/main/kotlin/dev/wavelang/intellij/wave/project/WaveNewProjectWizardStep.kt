package dev.wavelang.intellij.wave.project

import com.intellij.ide.wizard.AbstractNewProjectWizardStep
import com.intellij.ide.wizard.NewProjectWizardStep
import com.intellij.openapi.project.Project
import com.intellij.ui.dsl.builder.Panel
import java.nio.file.Files
import java.nio.file.Paths

class WaveNewProjectWizardStep(
    parent: NewProjectWizardStep
) : AbstractNewProjectWizardStep(parent) {

    override fun setupUI(builder: Panel) {
        super.setupUI(builder)

        builder.row("Template:") {
            label("Basic")
        }
    }

    override fun setupProject(project: Project) {
        super.setupProject(project)

        val dir = Paths.get(context.projectFileDirectory)
        Files.createDirectories(dir)
        WaveTemplateInstaller.install(WaveTemplateKind.BASIC, dir)
    }
}
