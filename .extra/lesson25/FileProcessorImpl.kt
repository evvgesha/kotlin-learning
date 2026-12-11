package lessons.lesson25.homeworks

import java.io.File

class FileProcessorImpl : FileProcessor {

    override fun findFilesByExtension(extension: String, directory: File): List<File> {
        return directory.walk()
            .filter { it.isFile && it.extension == extension }
            .toList()
    }

    // Зашифрованные данные записываются в новый файл рядом с исходным: notes.txt -> notes.txt.enc
    override fun encryptFiles(files: List<File>, encryptor: Encryptor) {
        files.forEach { file ->
            File(file.path + ".enc").writeText(encryptor.encrypt(file.readText()))
        }
    }

    override fun moveToBackup(files: List<File>, backupDir: File, base: File) {
        files.forEach { file ->
            val target = backupDir.resolve(file.relativeTo(base))
            file.copyTo(target, overwrite = true)
            file.delete()
        }
    }
}
