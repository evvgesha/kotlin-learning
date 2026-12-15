package lessons.lesson26.homeworks

// Задание 2
// Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости в порядке возрастания длины названия enum
fun printRealEstateTitles() {
    RealEstate.entries
        .sortedBy { it.name.length }
        .forEach { println(it.title) }
}

// Задание 3
// Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения и возвращает Enum со статусом прохождения теста в зависимости от того как выполнится принятая лямбда:
// если без исключений - PASSED
// если будет AssertionError - FAILED
// прочие исключения  - BROKEN
fun runTest(test: () -> Unit): Status {
    return try {
        test()
        Status.PASSED
    } catch (e: AssertionError) {
        Status.FAILED
    } catch (e: Exception) {
        Status.BROKEN
    }
}

// Задание 4
// Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда должна принимать планету и возвращать булево значение. Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех планет по какому-либо признаку (расстояние или вес). Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если список пустой
fun findPlanet(filter: (Planet) -> Boolean): Planet {
    return Planet.entries
        .filter(filter)
        .firstOrNull()
        ?: throw NoSuchElementException("Подходящая планета не найдена")
}
