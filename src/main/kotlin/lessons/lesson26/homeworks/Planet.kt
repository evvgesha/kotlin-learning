package lessons.lesson26.homeworks

// Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты
enum class Planet(val distanceAu: Double, val massKg: Double) {
    MERCURY(0.39, 3.30e23),
    VENUS(0.72, 4.87e24),
    EARTH(1.00, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.22, 8.68e25),
    NEPTUNE(30.05, 1.02e26),
}
