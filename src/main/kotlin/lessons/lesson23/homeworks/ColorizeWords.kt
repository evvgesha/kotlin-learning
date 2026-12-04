package lessons.lesson23.homeworks

// Задание 6. Печать слов предложения разным цветом.
// Правило подбора цвета для каждого слова передаётся функцией (String) -> String
fun String.colorizeWords(colorPicker: (String) -> String) {
    split(" ").forEach { word ->
        print(colorPicker(word))
        print(" ")
    }
    println()
}

// Цвет слова зависит от его характеристик
fun String.colorByFeatures(): String {
    return when {
        isEmpty() -> this
        first().isUpperCase() -> colorize(Colors.RED)
        length < 3 -> colorize(Colors.GREEN)
        length > 6 -> colorize(Colors.YELLOW)
        length % 2 == 0 -> colorize(Colors.BLUE)
        else -> colorize(Colors.PURPLE)
    }
}

// Цвета выбираются по очереди из списка через счётчик
fun cycleColors(colors: List<String>): (String) -> String {
    if (colors.isEmpty()) {
        return { word -> word }
    }
    var counter = 0
    return { word ->
        val color = colors[counter]
        counter = (counter + 1) % colors.size
        word.colorize(color)
    }
}

// Цвета выбираются по очереди, а счётчиком управляет функция в изменяемой переменной:
// сначала инкремент, на краю списка - декремент, на нуле - снова инкремент
fun bouncingColors(colors: List<String>): (String) -> String {
    if (colors.isEmpty()) {
        return { word -> word }
    }
    if (colors.size == 1) {
        return { word -> word.colorize(colors[0]) }
    }
    var counter = 0
    var counterStep: (Int) -> Int = { it + 1 }
    return { word ->
        val color = colors[counter]
        counter = counterStep(counter)
        when {
            counter >= colors.lastIndex -> counterStep = { it - 1 }
            counter <= 0 -> counterStep = { it + 1 }
        }
        word.colorize(color)
    }
}
