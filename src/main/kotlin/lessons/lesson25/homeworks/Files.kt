package lessons.lesson25.homeworks

import java.io.File

// Задача 1. Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!",
// а затем проверьте, существует ли файл. Реши задачу с использованием scope функции без создания переменной
fun createExampleFile() {
    File("workspace/task1/example.txt").apply {
        parentFile?.mkdirs()
        writeText("Hello, Kotlin!")
        if (exists()) {
            println("Файл $path существует")
        } else {
            println("Файл $path не найден")
        }
    }
}

// Задача 2. Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь
fun createTestDir() {
    File("workspace/task2/testDir").apply {
        mkdirs()
        if (isDirectory) {
            println("$path является директорией")
        } else {
            println("$path не является директорией")
        }
        println(absolutePath)
    }
}

// Задача 3. Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir
// с двумя вложенными поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории.
// Используй scope функции для минимизации создания переменных а так же метод file.resolve("myDir") для создания
// нового объекта File путём добавления к существующему пути ещё одной секции. И так же для других директорий
fun createStructure() {
    File("workspace/task3/structure")
        .apply { mkdirs() }
        .resolve("myDir")
        .apply {
            mkdir()
            resolve("subDir1").mkdir()
            resolve("subDir2").mkdir()
            if (resolve("subDir1").isDirectory && resolve("subDir2").isDirectory) {
                println("$path содержит subDir1 и subDir2")
            } else {
                println("Поддиректории не найдены, есть только: ${list()?.joinToString()}")
            }
        }
}

// Задача 4. Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов
// и директорий. Удалите директорию workspace/task4 со всем содержимым
fun createAndDeleteTemp() {
    File("workspace/task4").apply {
        resolve("temp").apply {
            resolve("dir1/dir2").mkdirs()
            resolve("file1.txt").createNewFile()
            resolve("dir1/file2.txt").createNewFile()
            resolve("dir1/dir2/file3.txt").createNewFile()
        }
        println("Содержимое $path: ${walk().map { it.name }.joinToString()}")
        deleteRecursively()
        println("$path существует после удаления: ${exists()}")
    }
}

// Задача 5. Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение),
// а затем прочитайте файл и выведите только значения
fun writeAndReadConfig() {
    File("workspace/task5/config/config.txt").apply {
        parentFile?.mkdirs()
        writeText("host=localhost\nport=8080\nuser=admin")
        readLines()
            .map { it.substringAfter("=") }
            .forEach { println(it) }
    }
}

// Задача 6. Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов
fun printWorkspace() {
    File("workspace").apply {
        walk()
            .filter { it.isDirectory }
            .forEach { println(it.path) }
        walk()
            .filter { it.isFile }
            .forEach { println(it.path) }
    }
}

// Задача 7. Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет,
// создайте его и запишите текст "This is a README file.". Проверьте текст в файле
fun createReadme() {
    File("workspace/task7/docs")
        .apply { mkdirs() }
        .resolve("readme.md")
        .apply {
            if (!exists()) {
                writeText("This is a README file.")
            }
            println("Текст в $path: ${readText()}")
        }
}

// Задача 8. Создайте файлы
// workspace/task8/data/1/4/prod/data14.mysql
// workspace/task8/data/2/3/prod/data23.mysql
// workspace/task8/data/5/2/prod/data52.mysql
// Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру директорий.
// Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй relativeTo
// от пути до файла, передавая в него путь до базовой директории (то-есть data). Полученный relative фрагмент можно
// присоединить к пути бэкапа через resolve и таким образом получить путь назначения копирования, например
// workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь
fun backupData() {
    val data = File("workspace/task8/data")
    val backup = File("workspace/task8/backup").apply { mkdirs() }

    listOf("1/4/prod/data14.mysql", "2/3/prod/data23.mysql", "5/2/prod/data52.mysql")
        .forEach { path ->
            data.resolve(path).apply {
                parentFile?.mkdirs()
                createNewFile()
            }
        }

    data.walk()
        .filter { it.isFile }
        .forEach { file ->
            val target = backup.resolve(file.relativeTo(data))
            file.copyTo(target, overwrite = true)
            println("${file.path} -> ${target.path}")
        }
}
