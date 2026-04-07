package Commands

data class AddEmailCommand(val name: String, val email: String) : BaseCommand() {
    override fun isValid(): Boolean {
        return name.isNotBlank() && isValidEmail(email)
    }

    private fun isValidEmail(email: String): Boolean {
        val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return emailRegex.matches(email)
    }
}