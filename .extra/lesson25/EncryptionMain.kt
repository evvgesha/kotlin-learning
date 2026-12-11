package lessons.lesson25.homeworks

import java.io.File

// Задача "Шифровальщик". Тестовые файлы разных типов на разных уровнях вложенности
fun main() {
    val source = File("workspace/encryption/source").apply { deleteRecursively() }
    val backup = File("workspace/encryption/backup").apply { deleteRecursively() }

    mapOf(
        "notes.txt" to "Hello, Kotlin! Привет, Котлин!",
        "docs/readme.txt" to "Secret plan: meet at 10:00",
        "docs/deep/level3/diary.txt" to "Сегодня изучали работу с файлами",
        "docs/config.json" to "{\"name\": \"app\"}",
        "images/logo.svg" to "<svg></svg>",
    ).forEach { (path, text) ->
        source.resolve(path).apply {
            parentFile?.mkdirs()
            writeText(text)
        }
    }

    EncryptionManager(FileProcessorImpl(), EncryptorImpl(3))
        .encryptFilesInDirectory(source, backup, "txt")

    println("Файлы в ${source.path}:")
    source.walk().filter { it.isFile }.forEach { println("  ${it.path}: ${it.readText()}") }
    println("Оригиналы в ${backup.path}:")
    backup.walk().filter { it.isFile }.forEach { println("  ${it.path}: ${it.readText()}") }
}
