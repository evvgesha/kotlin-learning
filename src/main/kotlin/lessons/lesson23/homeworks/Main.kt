package lessons.lesson23.homeworks

fun main() {
    println("=== Задание 1: processFlag ===")
    val onResult = processFlag(true) { message -> println("Сообщение: $message") }
    val offResult = processFlag(false) { message -> println("Сообщение: $message") }
    println("Результат: $onResult и $offResult")

    println("\n=== Задание 2: applyToString ===")
    val strings = 42.applyToString { text -> listOf("$this", text, "длина: ${text.length}") }
    println(strings)

    println("\n=== Задание 3: getWith ===")
    println("Kotlin".getWith { "$this — язык программирования, длина ${length}" })
    println(10.getWith { this * this })

    println("\n=== Задание 4: makeStringProvider ===")
    val provider = makeStringProvider("Строка из замыкания")
    println(provider())

    println("\n=== Задание 5: makeStringHandler ===")
    val handler: (String) -> Int = 7.makeStringHandler()
    println(handler("любая строка"))

    println("\n=== Задание 6: colorizeWords ===")
    val text = "Этот текст нужен для проверки окрашивания слов в консоли Kotlin"

    println("Цвет по характеристикам слова:")
    text.colorizeWords { word -> word.colorByFeatures() }

    println("Цвета по очереди через счётчик:")
    val colors = listOf(Colors.RED, Colors.GREEN, Colors.YELLOW, Colors.BLUE, Colors.PURPLE, Colors.CYAN)
    text.colorizeWords(cycleColors(colors))

    println("Цвета по очереди с функцией-счётчиком (инкремент/декремент):")
    text.colorizeWords(bouncingColors(colors))
}
