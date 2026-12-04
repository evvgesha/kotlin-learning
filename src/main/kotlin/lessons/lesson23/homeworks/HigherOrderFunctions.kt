package lessons.lesson23.homeworks

// Задание 1. Функция принимает булево значение и функцию (String) -> Unit, возвращает целое число
fun processFlag(flag: Boolean, onMessage: (String) -> Unit): Int {
    if (flag) {
        onMessage("Флаг включён")
        return 1
    }
    onMessage("Флаг выключен")
    return 0
}

// Задание 2. Функция-расширение целого числа, принимает функцию-расширение Int.(String) -> List<String>
fun Int.applyToString(transform: Int.(String) -> List<String>): List<String> {
    return transform("исходное число: $this")
}

// Задание 3. Функция с двумя дженериками, расширяющая первый дженерик.
// Принимает функцию-расширение T.() -> R и возвращает результат её вызова
fun <T, R> T.getWith(block: T.() -> R): R {
    return block()
}

// Задание 4. Функция принимает строку и возвращает функцию без аргументов, возвращающую эту строку
fun makeStringProvider(value: String): () -> String {
    return { value }
}

// Задание 5. Функция-расширение дженерика: ничего не принимает, возвращает функцию (String) -> T
fun <T> T.makeStringHandler(): (String) -> T {
    return { _ -> this }
}
