fun main() {

    val ime = "Mario"
    val prezime = "Hardi"

    var email: String? = null

    var age: Int? = 25

    println("Duljina emaila: ${email?.length ?: "Email nije unesen"}")

    email = "mario.hardi@gmail.com"

    println("Novi email: $email")
    println("Duljina emaila: ${email.length}")
}