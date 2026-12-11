package lessons.lesson25.homeworks

// Сдвиг букв на shift позиций по кругу в своём алфавите, остальные символы не меняются
class EncryptorImpl(private val shift: Int) : Encryptor {

    private val alphabets = listOf(
        "abcdefghijklmnopqrstuvwxyz",
        "ABCDEFGHIJKLMNOPQRSTUVWXYZ",
        "абвгдеёжзийклмнопрстуфхцчшщъыьэюя",
        "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ",
    )

    override fun encrypt(content: String): String {
        return content.map { char ->
            val alphabet = alphabets.find { it.contains(char) }
            if (alphabet == null) {
                char
            } else {
                alphabet[(alphabet.indexOf(char) + shift) % alphabet.length]
            }
        }.joinToString("")
    }
}
