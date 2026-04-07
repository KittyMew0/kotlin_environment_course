package Commands

data class ShowCommand(val name: String) : BaseCommand() {
    override fun isValid(): Boolean {
        return name.isNotBlank()
    }
}