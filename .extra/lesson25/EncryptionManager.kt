package lessons.lesson25.homeworks

import java.io.File

class EncryptionManager(
    private val fileProcessor: FileProcessor,
    private val encryptor: Encryptor,
) {
    fun encryptFilesInDirectory(directory: File, backupDir: File, extension: String) {
        val files = fileProcessor.findFilesByExtension(extension, directory)
        fileProcessor.encryptFiles(files, encryptor)
        fileProcessor.moveToBackup(files, backupDir, directory)
        println("Зашифровано файлов: ${files.size}")
    }
}
