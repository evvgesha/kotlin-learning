package lessons.lesson24.homeworks

fun main() {
    println("=== Задание 1: сумма чисел списка ===")
    println("С переменной: ${sumWithVariable()}")
    println("Через also: ${sumWithAlso()}")
    println("Через apply: ${sumWithApply()}")

    println("\n=== Задание 2: изменяемый список чисел ===")
    println("С переменной: ${sumWithVariables()}")
    println("Через with: ${sumWithWith()}")
    println("Через run: ${sumWithRun()}")

    println("\n=== Задание 3: сумма длин слов ===")
    val words = listOf("Kotlin", "scope", "функции")
    println("if / else: ${totalLengthOfWords(words)}")
    println("let и also: ${totalLengthOfWordsWithScope(words)}")
    println("null через if / else: ${totalLengthOfWords(null)}")
    println("null через let и also: ${totalLengthOfWordsWithScope(null)}")

    println("\n=== Задание 4: UserConfig ===")
    val source = UserConfig(10).apply {
        lang = "ru"
        country = "Serbia"
    }
    val viaIf = createUserConfig(20, source)
    val viaScope = createUserConfigWithScope(30, source)
    println("if / else: id=${viaIf.id}, lang=${viaIf.lang}, country=${viaIf.country}")
    println("scope функции: id=${viaScope.id}, lang=${viaScope.lang}, country=${viaScope.country}")
    val emptyConfig = createUserConfigWithScope(40, null)
    println("Без исходного объекта: id=${emptyConfig.id}, lang='${emptyConfig.lang}', country='${emptyConfig.country}'")
}
