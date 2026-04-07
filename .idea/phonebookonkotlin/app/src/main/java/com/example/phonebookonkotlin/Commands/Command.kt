package Commands

interface Command {
    fun isValid(): Boolean
}

sealed class BaseCommand : Command