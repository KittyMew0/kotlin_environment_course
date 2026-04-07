data class Person(
    val name: String,
    val phones: MutableList<String> = mutableListOf(),
    val emails: MutableList<String> = mutableListOf()
) {
    fun addPhone(phone: String): Boolean {
        return if (!phones.contains(phone)) {
            phones.add(phone)
            true
        } else false
    }

    fun addEmail(email: String): Boolean {
        return if (!emails.contains(email)) {
            emails.add(email)
            true
        } else false
    }

    fun hasPhone(phone: String): Boolean = phones.contains(phone)
    fun hasEmail(email: String): Boolean = emails.contains(email)

    override fun toString(): String {
        val phoneStr = if (phones.isNotEmpty()) "Телефоны: ${phones.joinToString(", ")}" else "Телефоны: нет"
        val emailStr = if (emails.isNotEmpty()) "Email: ${emails.joinToString(", ")}" else "Email: нет"
        return "$name\n  $phoneStr\n  $emailStr"
    }
}