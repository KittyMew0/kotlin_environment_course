package Commands

data class AddPhoneCommand(val name: String, val phone: String) : BaseCommand() {
    override fun isValid(): Boolean {
        return name.isNotBlank() && isValidPhone(phone)
    }

    private fun isValidPhone(phone: String): Boolean {
        val phoneRegex = Regex("^[\\d\\+\\s\\-\\(\\)]{5,}$")
        return phoneRegex.matches(phone)
    }
}