package lessons.lesson26.homeworks

fun main() {
    println("Задание 1")
    println(Status.entries)
    println(RealEstate.entries.map { it.title })
    Planet.entries.forEach { println("$it: ${it.distanceAu} а.е., ${it.massKg} кг") }

    println("\nЗадание 2")
    printRealEstateTitles()

    println("\nЗадание 3")
    println(runTest { println("Тест выполняется") })
    println(runTest { throw AssertionError("Ожидалось 2, получено 3") })
    println(runTest { throw IllegalStateException("Сервер недоступен") })

    println("\nЗадание 4")
    println(findPlanet { it.distanceAu > 5 })
    println(findPlanet { it.massKg < 1e24 })
    try {
        findPlanet { it.distanceAu > 100 }
    } catch (e: NoSuchElementException) {
        println(e.message)
    }
}
