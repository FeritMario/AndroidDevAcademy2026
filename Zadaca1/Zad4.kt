fun process(input: String): String {
    return input.trim().lowercase()
}

fun isValid(username: String): Boolean {
    if (username.isBlank()) return false
    if (username.length !in 5..15) return false
    if (!username[0].isLetter()) return false
    if (username.contains(" ")) return false
    if (!username.all { it.isLetterOrDigit() || it == '_' }) return false

    return true
}

fun main() {
    println("Enter username:")
    val input = readln()

    val processed = process(input)
    val valid = isValid(processed)

    println("Processed: $processed")
    println("Valid: $valid")
}