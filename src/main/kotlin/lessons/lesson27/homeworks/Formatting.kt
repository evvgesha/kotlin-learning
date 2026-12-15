package lessons.lesson27.homeworks

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

// 4. Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того, содержит ли аргумент время и часовой пояс. Temporal - это общий тип для разных классов даты-времени. В форматированном значении нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном объекте. Обработай в методе все типы дат, которые знаешь. Реализуй два варианта функции - с собственный форматированием и с форматами из ISO коллекции
fun printFormatted(temporal: Temporal) {
    val formatter = when (temporal) {
        is LocalDate -> DateTimeFormatter.ofPattern("dd.MM.yyyy")
        is LocalTime -> DateTimeFormatter.ofPattern("HH:mm:ss")
        is LocalDateTime -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")
        is ZonedDateTime -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss z")
        is OffsetDateTime -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss XXX")
        is Instant -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss z").withZone(ZoneOffset.UTC)
        else -> throw IllegalArgumentException("Неизвестный тип: ${temporal::class.simpleName}")
    }
    println(formatter.format(temporal))
}

fun printFormattedIso(temporal: Temporal) {
    val formatter = when (temporal) {
        is LocalDate -> DateTimeFormatter.ISO_LOCAL_DATE
        is LocalTime -> DateTimeFormatter.ISO_LOCAL_TIME
        is LocalDateTime -> DateTimeFormatter.ISO_LOCAL_DATE_TIME
        is ZonedDateTime -> DateTimeFormatter.ISO_ZONED_DATE_TIME
        is OffsetDateTime -> DateTimeFormatter.ISO_OFFSET_DATE_TIME
        is Instant -> DateTimeFormatter.ISO_INSTANT
        else -> throw IllegalArgumentException("Неизвестный тип: ${temporal::class.simpleName}")
    }
    println(formatter.format(temporal))
}
