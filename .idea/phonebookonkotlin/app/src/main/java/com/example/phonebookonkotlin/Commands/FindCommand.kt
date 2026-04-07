package Commands

data class FindCommand(val searchValue: String) : BaseCommand() {
    override fun isValid(): Boolean {
        return searchValue.isNotBlank()
    }
}