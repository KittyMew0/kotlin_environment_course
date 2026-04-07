package MainMenuShow
import Commands.*

class CommandParser {
    fun readCommand(input: String): Command {
        val trimmedInput = input.trim()

        when {
            trimmedInput.equals("exit", ignoreCase = true) -> return ExitCommand

            trimmedInput.equals("help", ignoreCase = true) -> return HelpCommand

            trimmedInput.startsWith("show ", ignoreCase = true) -> {
                val name = trimmedInput.substring(5).trim()
                return ShowCommand(name)
            }

            trimmedInput.startsWith("find ", ignoreCase = true) -> {
                val searchValue = trimmedInput.substring(5).trim()
                return FindCommand(searchValue)
            }

            trimmedInput.startsWith("add ", ignoreCase = true) -> {
                return parseAddCommand(trimmedInput)
            }

            else -> {
                return HelpCommand
            }
        }
    }

    private fun parseAddCommand(input: String): Command {
        val withoutAdd = input.substring(4).trim()

        val phoneIndex = withoutAdd.lowercase().lastIndexOf("phone")
        val emailIndex = withoutAdd.lowercase().lastIndexOf("email")

        return when {
            phoneIndex > emailIndex && phoneIndex != -1 -> {
                val name = withoutAdd.substring(0, phoneIndex).trim()
                val phone = withoutAdd.substring(phoneIndex + 5).trim()
                AddPhoneCommand(name, phone)
            }

            emailIndex > phoneIndex && emailIndex != -1 -> {
                val name = withoutAdd.substring(0, emailIndex).trim()
                val email = withoutAdd.substring(emailIndex + 5).trim()
                AddEmailCommand(name, email)
            }

            else -> {
                AddPhoneCommand("", "")
            }
        }
    }
}