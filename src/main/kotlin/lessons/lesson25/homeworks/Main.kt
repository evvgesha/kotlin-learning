package lessons.lesson25.homeworks

fun main() {
    println("Задача 1")
    createExampleFile()

    println("\nЗадача 2")
    createTestDir()

    println("\nЗадача 3")
    createStructure()

    println("\nЗадача 4")
    createAndDeleteTemp()

    println("\nЗадача 5")
    writeAndReadConfig()

    println("\nЗадача 7")
    createReadme()

    println("\nЗадача 8")
    backupData()

    // Задача 6 запускается последней, чтобы в workspace уже были файлы всех задач
    println("\nЗадача 6")
    printWorkspace()
}
