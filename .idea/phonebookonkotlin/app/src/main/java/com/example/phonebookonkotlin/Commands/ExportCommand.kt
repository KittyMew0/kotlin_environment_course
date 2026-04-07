package Commands

data class ExportCommand(val filePath: String) : BaseCommand() {
    override fun isValid(): Boolean {
        return filePath.isNotBlank() && (filePath.endsWith(".json", ignoreCase = true))
    }
}