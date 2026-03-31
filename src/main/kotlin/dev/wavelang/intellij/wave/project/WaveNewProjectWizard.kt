package dev.wavelang.intellij.wave.project

import com.intellij.ide.wizard.NewProjectWizardBaseStep
import com.intellij.ide.wizard.NewProjectWizardStep
import com.intellij.ide.wizard.language.LanguageGeneratorNewProjectWizard
import dev.wavelang.intellij.wave.WaveIcons
import javax.swing.Icon

class WaveNewProjectWizard : LanguageGeneratorNewProjectWizard {

    override val name: String = "Wave"

    override val icon: Icon = WaveIcons.FILE

    override fun createStep(parent: NewProjectWizardStep): NewProjectWizardStep {
        val base = NewProjectWizardBaseStep(parent)
        return WaveNewProjectWizardStep(base)
    }
}
