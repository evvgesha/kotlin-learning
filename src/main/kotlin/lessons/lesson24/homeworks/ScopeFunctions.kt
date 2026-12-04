package lessons.lesson24.homeworks

// Задание 1. Функция возвращает сумму чисел списка. Вариант с переменной
fun sumWithVariable(): Int {
    val numbers = listOf(1, 2, 3, 4, 5)
    println("Сумма списка: ${numbers.sum()}")
    return numbers.sum()
}

// Тот же результат без переменной через also
fun sumWithAlso(): Int {
    return listOf(1, 2, 3, 4, 5)
        .also { println("Сумма списка: ${it.sum()}") }
        .sum()
}

// Тот же результат без переменной через apply
fun sumWithApply(): Int {
    return listOf(1, 2, 3, 4, 5)
        .apply { println("Сумма списка: ${sum()}") }
        .sum()
}

// Задание 2. Изменяемый список: добавить два числа, напечатать длину, вернуть сумму. Вариант с переменной
fun sumWithVariables(): Int {
    val numbers = mutableListOf(1, 2, 3)
    numbers.add(4)
    numbers.add(5)
    println("Длина списка: ${numbers.size}")
    return numbers.sum()
}

// То же через with
fun sumWithWith(): Int {
    return with(mutableListOf(1, 2, 3)) {
        add(4)
        add(5)
        println("Длина списка: $size")
        sum()
    }
}

// То же через run
fun sumWithRun(): Int {
    return mutableListOf(1, 2, 3).run {
        add(4)
        add(5)
        println("Длина списка: $size")
        sum()
    }
}

// Задание 3. Сумма длин слов nullable-списка. Вариант через if / else
fun totalLengthOfWords(words: List<String>?): Int {
    if (words == null) {
        return 0
    }
    println("Список слов: $words")
    return words.sumOf { word -> word.length }
}

// Тот же результат через let и also
fun totalLengthOfWordsWithScope(words: List<String>?): Int {
    return words
        ?.also { println("Список слов: $it") }
        ?.let { list -> list.sumOf { word -> word.length } }
        ?: 0
}

// Задание 4. Новый UserConfig с переданным id и заполненными полями. Вариант через if / else
fun createUserConfig(id: Int, config: UserConfig?): UserConfig {
    val result = UserConfig(id)
    if (config != null) {
        result.lang = config.lang
        result.country = config.country
    }
    return result
}

// Тот же результат через scope функции: let и apply
fun createUserConfigWithScope(id: Int, config: UserConfig?): UserConfig {
    return config
        ?.let { source ->
            UserConfig(id).apply {
                lang = source.lang
                country = source.country
            }
        }
        ?: UserConfig(id)
}
