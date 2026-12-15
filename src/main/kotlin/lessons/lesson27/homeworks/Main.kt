package lessons.lesson27.homeworks

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.Period
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

fun main() {
    // 1. Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
    val now = Instant.now()
    println(now)

    // 2. Создай дату своего дня рождения
    val birthday = LocalDate.of(2005, 3, 14)
    println(birthday)

    // 3. Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода
    val period = Period.between(birthday, LocalDate.now())
    println(period.years)

    // 5. Создай объекты дат и / или времени которые мы изучили и по очереди передай их в метод созданный выше. Не используй в них метод now()
    val date = LocalDate.of(2026, 12, 15)
    val time = LocalTime.of(17, 30, 45)
    val dateTime = LocalDateTime.of(date, time)
    val temporals = listOf(
        date,
        time,
        dateTime,
        ZonedDateTime.of(dateTime, ZoneId.of("Europe/Belgrade")),
        OffsetDateTime.of(dateTime, ZoneOffset.ofHours(3)),
        Instant.ofEpochSecond(1_800_000_000),
    )
    temporals.forEach { printFormatted(it) }
    temporals.forEach { printFormattedIso(it) }

    // 6
    LocalDate.of(1955, 6, 1).identifyGeneration()
    LocalDate.of(2003, 9, 20).identifyGeneration()
    LocalDate.of(1980, 1, 1).identifyGeneration()

    // 7. Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года. Создай форматтер, который форматирует дату в месяц и день
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)
    val formatter = DateTimeFormatter.ofPattern("MM-dd")

    // 8. Выведи первую отформатированную дату, прибавив к ней 10 дней
    println(date2023.plusDays(10).format(formatter))

    // 9. Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
    println(date2024.plusDays(10).format(formatter))
}
