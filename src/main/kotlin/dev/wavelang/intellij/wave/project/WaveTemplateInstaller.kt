package dev.wavelang.intellij.wave.project

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.util.zip.ZipInputStream

object WaveTemplateInstaller {

    fun install(kind: WaveTemplateKind, targetDir: Path) {
        val stream = javaClass.classLoader.getResourceAsStream(kind.zipResource)
            ?: error("Template resource not found: ${kind.zipResource}")

        val rootPrefix = "wave-basic/"

        stream.use { input ->
            ZipInputStream(input).use { zis ->
                while (true) {
                    val entry = zis.nextEntry ?: break

                    val trimmedName = entry.name.removePrefix(rootPrefix)
                    if (trimmedName.isEmpty()) {
                        zis.closeEntry()
                        continue
                    }

                    val outPath = targetDir.resolve(trimmedName).normalize()

                    // zip-slip 방지
                    if (!outPath.startsWith(targetDir)) {
                        zis.closeEntry()
                        error("Invalid zip entry: ${entry.name}")
                    }

                    if (entry.isDirectory) {
                        Files.createDirectories(outPath)
                    } else {
                        Files.createDirectories(outPath.parent)
                        Files.copy(zis, outPath, StandardCopyOption.REPLACE_EXISTING)
                    }

                    zis.closeEntry()
                }
            }
        }
    }
}
