package lessons.lesson26.homeworks

// Создай Enum с типами жилой недвижимости для сайта аренды, включая человекопонятные названия этих типов
enum class RealEstate(val title: String) {
    ROOM("Комната"),
    APARTMENT("Квартира"),
    STUDIO("Студия"),
    HOUSE("Дом"),
    TOWNHOUSE("Таунхаус"),
    COTTAGE("Коттедж"),
}
