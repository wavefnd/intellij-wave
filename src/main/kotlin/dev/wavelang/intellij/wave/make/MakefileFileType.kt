package dev.wavelang.intellij.wave.make

import com.intellij.openapi.fileTypes.LanguageFileType
import dev.wavelang.intellij.wave.WaveIcons
import javax.swing.Icon

class MakefileFileType : LanguageFileType(MakefileLanguage) {
    override fun getName(): String = "Wave Makefile"

    override fun getDescription(): String = "Makefile source"

    override fun getDefaultExtension(): String = "mk"

    override fun getIcon(): Icon = WaveIcons.MAKEFILE
}
